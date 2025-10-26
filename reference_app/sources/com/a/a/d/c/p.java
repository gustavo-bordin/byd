package com.a.a.d.c;

import android.net.Uri;
import android.text.TextUtils;
import com.a.a.d.a.c;
import java.io.File;

public class p<T> implements l<String, T> {
    private final l<Uri, T> a;

    public p(l<Uri, T> lVar) {
        this.a = lVar;
    }

    private static Uri a(String str) {
        return Uri.fromFile(new File(str));
    }

    public c<T> a(String str, int i, int i2) {
        Uri uri;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!str.startsWith("/")) {
            Uri parse = Uri.parse(str);
            if (parse.getScheme() != null) {
                uri = parse;
                return this.a.a(uri, i, i2);
            }
        }
        uri = a(str);
        return this.a.a(uri, i, i2);
    }
}
