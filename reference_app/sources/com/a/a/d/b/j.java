package com.a.a.d.b;

public class j extends Exception {
    public j(Error error) {
        super(error);
        if (error == null) {
            throw new NullPointerException("The causing error must not be null");
        }
    }

    /* renamed from: a */
    public Error getCause() {
        return (Error) super.getCause();
    }
}
