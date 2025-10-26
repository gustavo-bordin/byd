package com.a.a.d.a;

import android.text.TextUtils;
import android.util.Log;
import com.a.a.d.c.d;
import com.a.a.i;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;

public class f implements c<InputStream> {
    private static final b a = new a();
    private final d b;
    private final b c;
    private HttpURLConnection d;
    private InputStream e;
    private volatile boolean f;

    private static class a implements b {
        private a() {
        }

        public HttpURLConnection a(URL url) {
            return (HttpURLConnection) url.openConnection();
        }
    }

    interface b {
        HttpURLConnection a(URL url);
    }

    public f(d dVar) {
        this(dVar, a);
    }

    f(d dVar, b bVar) {
        this.b = dVar;
        this.c = bVar;
    }

    private InputStream a(HttpURLConnection httpURLConnection) {
        InputStream inputStream;
        if (TextUtils.isEmpty(httpURLConnection.getContentEncoding())) {
            inputStream = com.a.a.j.b.a(httpURLConnection.getInputStream(), (long) httpURLConnection.getContentLength());
        } else {
            if (Log.isLoggable("HttpUrlFetcher", 3)) {
                Log.d("HttpUrlFetcher", "Got non empty content encoding: " + httpURLConnection.getContentEncoding());
            }
            inputStream = httpURLConnection.getInputStream();
        }
        this.e = inputStream;
        return this.e;
    }

    private InputStream a(URL url, int i, URL url2, Map<String, String> map) {
        if (i >= 5) {
            throw new IOException("Too many (> 5) redirects!");
        }
        if (url2 != null) {
            try {
                if (url.toURI().equals(url2.toURI())) {
                    throw new IOException("In re-direct loop");
                }
            } catch (URISyntaxException unused) {
            }
        }
        this.d = this.c.a(url);
        for (Map.Entry next : map.entrySet()) {
            this.d.addRequestProperty((String) next.getKey(), (String) next.getValue());
        }
        this.d.setConnectTimeout(2500);
        this.d.setReadTimeout(2500);
        this.d.setUseCaches(false);
        this.d.setDoInput(true);
        this.d.connect();
        if (this.f) {
            return null;
        }
        int responseCode = this.d.getResponseCode();
        int i2 = responseCode / 100;
        if (i2 == 2) {
            return a(this.d);
        }
        if (i2 == 3) {
            String headerField = this.d.getHeaderField("Location");
            if (!TextUtils.isEmpty(headerField)) {
                return a(new URL(url, headerField), i + 1, url, map);
            }
            throw new IOException("Received empty or null redirect url");
        } else if (responseCode == -1) {
            throw new IOException("Unable to retrieve response code from HttpUrlConnection.");
        } else {
            throw new IOException("Request failed " + responseCode + ": " + this.d.getResponseMessage());
        }
    }

    public void a() {
        if (this.e != null) {
            try {
                this.e.close();
            } catch (IOException unused) {
            }
        }
        if (this.d != null) {
            this.d.disconnect();
        }
    }

    /* renamed from: b */
    public InputStream a(i iVar) {
        return a(this.b.a(), 0, (URL) null, this.b.b());
    }

    public String b() {
        return this.b.c();
    }

    public void c() {
        this.f = true;
    }
}
