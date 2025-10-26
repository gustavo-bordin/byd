package br.com.rory.electro.database.migrations;

import android.database.sqlite.SQLiteDatabase;
import br.com.rory.electro.database.c;
import com.rory.electro.p000native.NativeLoader;

public class Version6 implements c {
    static {
        NativeLoader.classesInit0(409);
    }

    public native void onUpgrade(SQLiteDatabase sQLiteDatabase);
}
