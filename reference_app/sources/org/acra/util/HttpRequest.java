package org.acra.util;

import android.content.Context;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLEncoder;
import java.security.KeyManagementException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableKeyException;
import java.util.Map;
import org.acra.ACRA;
import org.acra.ACRAConstants;
import org.acra.log.ACRALog;
import org.acra.sender.HttpSender;
import org.apache.http.auth.UsernamePasswordCredentials;
import org.apache.http.client.HttpClient;
import org.apache.http.client.HttpRequestRetryHandler;
import org.apache.http.client.methods.HttpEntityEnclosingRequestBase;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpPut;
import org.apache.http.conn.scheme.PlainSocketFactory;
import org.apache.http.conn.scheme.Scheme;
import org.apache.http.conn.scheme.SchemeRegistry;
import org.apache.http.conn.ssl.SSLSocketFactory;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.auth.BasicScheme;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.impl.conn.SingleClientConnManager;
import org.apache.http.params.BasicHttpParams;
import org.apache.http.params.HttpConnectionParams;
import org.apache.http.params.HttpParams;
import org.apache.http.protocol.HttpContext;

public final class HttpRequest {
    private int connectionTimeOut = ACRAConstants.DEFAULT_CONNECTION_TIMEOUT;
    private Map<String, String> headers;
    private String login;
    private int maxNrRetries = 3;
    private String password;
    private int socketTimeOut = ACRAConstants.DEFAULT_CONNECTION_TIMEOUT;

    private static class SocketTimeOutRetryHandler implements HttpRequestRetryHandler {
        private final HttpParams httpParams;
        private final int maxNrRetries;

        private SocketTimeOutRetryHandler(HttpParams httpParams2, int i) {
            this.httpParams = httpParams2;
            this.maxNrRetries = i;
        }

        public boolean retryRequest(IOException iOException, int i, HttpContext httpContext) {
            if (!(iOException instanceof SocketTimeoutException)) {
                return false;
            }
            if (i > this.maxNrRetries) {
                ACRALog aCRALog = ACRA.log;
                String str = ACRA.LOG_TAG;
                aCRALog.d(str, "SocketTimeOut but exceeded max number of retries : " + this.maxNrRetries);
                return false;
            } else if (this.httpParams != null) {
                int soTimeout = HttpConnectionParams.getSoTimeout(this.httpParams) * 2;
                HttpConnectionParams.setSoTimeout(this.httpParams, soTimeout);
                ACRALog aCRALog2 = ACRA.log;
                String str2 = ACRA.LOG_TAG;
                aCRALog2.d(str2, "SocketTimeOut - increasing time out to " + soTimeout + " millis and trying again");
                return true;
            } else {
                ACRA.log.d(ACRA.LOG_TAG, "SocketTimeOut - no HttpParams, cannot increase time out. Trying again with current settings");
                return true;
            }
        }
    }

    private UsernamePasswordCredentials getCredentials() {
        if (this.login == null && this.password == null) {
            return null;
        }
        return new UsernamePasswordCredentials(this.login, this.password);
    }

    private HttpClient getHttpClient(Context context) {
        Scheme scheme;
        BasicHttpParams basicHttpParams = new BasicHttpParams();
        basicHttpParams.setParameter("http.protocol.cookie-policy", "rfc2109");
        HttpConnectionParams.setConnectionTimeout(basicHttpParams, this.connectionTimeOut);
        HttpConnectionParams.setSoTimeout(basicHttpParams, this.socketTimeOut);
        HttpConnectionParams.setSocketBufferSize(basicHttpParams, 8192);
        SchemeRegistry schemeRegistry = new SchemeRegistry();
        schemeRegistry.register(new Scheme("http", new PlainSocketFactory(), 80));
        if (ACRA.getConfig().disableSSLCertValidation()) {
            scheme = new Scheme("https", new FakeSocketFactory(), 443);
        } else {
            if (ACRA.getConfig().keyStore() != null) {
                try {
                    SSLSocketFactory sSLSocketFactory = new SSLSocketFactory(ACRA.getConfig().keyStore());
                    sSLSocketFactory.setHostnameVerifier(SSLSocketFactory.STRICT_HOSTNAME_VERIFIER);
                    schemeRegistry.register(new Scheme("https", sSLSocketFactory, 443));
                } catch (KeyManagementException unused) {
                    scheme = new Scheme("https", SSLSocketFactory.getSocketFactory(), 443);
                } catch (UnrecoverableKeyException unused2) {
                    scheme = new Scheme("https", SSLSocketFactory.getSocketFactory(), 443);
                } catch (NoSuchAlgorithmException unused3) {
                    scheme = new Scheme("https", SSLSocketFactory.getSocketFactory(), 443);
                } catch (KeyStoreException unused4) {
                    scheme = new Scheme("https", SSLSocketFactory.getSocketFactory(), 443);
                }
            } else {
                schemeRegistry.register(new Scheme("https", ACRA.getConfig().getHttpSocketFactoryFactory().create(context), 443));
            }
            DefaultHttpClient defaultHttpClient = new DefaultHttpClient(new SingleClientConnManager(basicHttpParams, schemeRegistry), basicHttpParams);
            defaultHttpClient.setHttpRequestRetryHandler(new SocketTimeOutRetryHandler(basicHttpParams, this.maxNrRetries));
            return defaultHttpClient;
        }
        schemeRegistry.register(scheme);
        DefaultHttpClient defaultHttpClient2 = new DefaultHttpClient(new SingleClientConnManager(basicHttpParams, schemeRegistry), basicHttpParams);
        defaultHttpClient2.setHttpRequestRetryHandler(new SocketTimeOutRetryHandler(basicHttpParams, this.maxNrRetries));
        return defaultHttpClient2;
    }

    private HttpEntityEnclosingRequestBase getHttpRequest(URL url, HttpSender.Method method, String str, HttpSender.Type type) {
        HttpPut httpPut;
        switch (method) {
            case POST:
                httpPut = new HttpPost(url.toString());
                break;
            case PUT:
                httpPut = new HttpPut(url.toString());
                break;
            default:
                throw new UnsupportedOperationException("Unknown method: " + method.name());
        }
        UsernamePasswordCredentials credentials = getCredentials();
        if (credentials != null) {
            httpPut.addHeader(BasicScheme.authenticate(credentials, "UTF-8", false));
        }
        httpPut.setHeader("User-Agent", "Android");
        httpPut.setHeader("Accept", "text/html,application/xml,application/json,application/xhtml+xml,text/html;q=0.9,text/plain;q=0.8,image/png,*/*;q=0.5");
        httpPut.setHeader("Content-Type", type.getContentType());
        if (this.headers != null) {
            for (String next : this.headers.keySet()) {
                httpPut.setHeader(next, this.headers.get(next));
            }
        }
        httpPut.setEntity(new StringEntity(str, "UTF-8"));
        return httpPut;
    }

    public static String getParamsAsFormString(Map<?, ?> map) {
        StringBuilder sb = new StringBuilder();
        for (Object next : map.keySet()) {
            if (sb.length() != 0) {
                sb.append('&');
            }
            Object obj = map.get(next);
            if (obj == null) {
                obj = "";
            }
            sb.append(URLEncoder.encode(next.toString(), "UTF-8"));
            sb.append('=');
            sb.append(URLEncoder.encode(obj.toString(), "UTF-8"));
        }
        return sb.toString();
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x008d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void send(android.content.Context r2, java.net.URL r3, org.acra.sender.HttpSender.Method r4, java.lang.String r5, org.acra.sender.HttpSender.Type r6) {
        /*
            r1 = this;
            org.apache.http.client.HttpClient r2 = r1.getHttpClient(r2)
            org.apache.http.client.methods.HttpEntityEnclosingRequestBase r1 = r1.getHttpRequest(r3, r4, r5, r6)
            org.acra.log.ACRALog r4 = org.acra.ACRA.log
            java.lang.String r5 = org.acra.ACRA.LOG_TAG
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r0 = "Sending request to "
            r6.append(r0)
            r6.append(r3)
            java.lang.String r3 = r6.toString()
            r4.d(r5, r3)
            r3 = 0
            org.apache.http.protocol.BasicHttpContext r4 = new org.apache.http.protocol.BasicHttpContext     // Catch:{ all -> 0x0089 }
            r4.<init>()     // Catch:{ all -> 0x0089 }
            org.apache.http.HttpResponse r1 = r2.execute(r1, r4)     // Catch:{ all -> 0x0089 }
            if (r1 == 0) goto L_0x007f
            org.apache.http.StatusLine r2 = r1.getStatusLine()     // Catch:{ all -> 0x007d }
            if (r2 == 0) goto L_0x0075
            org.apache.http.StatusLine r2 = r1.getStatusLine()     // Catch:{ all -> 0x007d }
            int r2 = r2.getStatusCode()     // Catch:{ all -> 0x007d }
            java.lang.String r2 = java.lang.Integer.toString(r2)     // Catch:{ all -> 0x007d }
            java.lang.String r3 = "409"
            boolean r3 = r2.equals(r3)     // Catch:{ all -> 0x007d }
            if (r3 != 0) goto L_0x0075
            java.lang.String r3 = "403"
            boolean r3 = r2.equals(r3)     // Catch:{ all -> 0x007d }
            if (r3 != 0) goto L_0x0075
            java.lang.String r3 = "4"
            boolean r3 = r2.startsWith(r3)     // Catch:{ all -> 0x007d }
            if (r3 != 0) goto L_0x005e
            java.lang.String r3 = "5"
            boolean r3 = r2.startsWith(r3)     // Catch:{ all -> 0x007d }
            if (r3 == 0) goto L_0x0075
        L_0x005e:
            java.io.IOException r3 = new java.io.IOException     // Catch:{ all -> 0x007d }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x007d }
            r4.<init>()     // Catch:{ all -> 0x007d }
            java.lang.String r5 = "Host returned error code "
            r4.append(r5)     // Catch:{ all -> 0x007d }
            r4.append(r2)     // Catch:{ all -> 0x007d }
            java.lang.String r2 = r4.toString()     // Catch:{ all -> 0x007d }
            r3.<init>(r2)     // Catch:{ all -> 0x007d }
            throw r3     // Catch:{ all -> 0x007d }
        L_0x0075:
            org.apache.http.HttpEntity r2 = r1.getEntity()     // Catch:{ all -> 0x007d }
            org.apache.http.util.EntityUtils.toString(r2)     // Catch:{ all -> 0x007d }
            goto L_0x007f
        L_0x007d:
            r2 = move-exception
            goto L_0x008b
        L_0x007f:
            if (r1 == 0) goto L_0x0088
            org.apache.http.HttpEntity r1 = r1.getEntity()
            r1.consumeContent()
        L_0x0088:
            return
        L_0x0089:
            r2 = move-exception
            r1 = r3
        L_0x008b:
            if (r1 == 0) goto L_0x0094
            org.apache.http.HttpEntity r1 = r1.getEntity()
            r1.consumeContent()
        L_0x0094:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.acra.util.HttpRequest.send(android.content.Context, java.net.URL, org.acra.sender.HttpSender$Method, java.lang.String, org.acra.sender.HttpSender$Type):void");
    }

    public void setConnectionTimeOut(int i) {
        this.connectionTimeOut = i;
    }

    public void setHeaders(Map<String, String> map) {
        this.headers = map;
    }

    public void setLogin(String str) {
        this.login = str;
    }

    public void setMaxNrRetries(int i) {
        this.maxNrRetries = i;
    }

    public void setPassword(String str) {
        this.password = str;
    }

    public void setSocketTimeOut(int i) {
        this.socketTimeOut = i;
    }
}
