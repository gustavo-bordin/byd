package com.a.a.d.b.b;

import com.a.a.d.c;
import com.a.a.j.e;
import com.a.a.j.h;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

class j {
    private final e<c, String> a = new e<>(1000);

    j() {
    }

    public String a(c cVar) {
        String b;
        synchronized (this.a) {
            b = this.a.b(cVar);
        }
        if (b != null) {
            return b;
        }
        try {
            MessageDigest instance = MessageDigest.getInstance("SHA-256");
            cVar.a(instance);
            b = h.a(instance.digest());
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        } catch (NoSuchAlgorithmException e2) {
            e2.printStackTrace();
        }
        synchronized (this.a) {
            this.a.b(cVar, b);
        }
        return b;
    }
}
