package com.a.a.d.b;

import com.a.a.d.c;
import java.security.MessageDigest;

class k implements c {
    private final String a;
    private final c b;

    public k(String str, c cVar) {
        this.a = str;
        this.b = cVar;
    }

    public void a(MessageDigest messageDigest) {
        messageDigest.update(this.a.getBytes("UTF-8"));
        this.b.a(messageDigest);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        k kVar = (k) obj;
        return this.a.equals(kVar.a) && this.b.equals(kVar.b);
    }

    public int hashCode() {
        return (31 * this.a.hashCode()) + this.b.hashCode();
    }
}
