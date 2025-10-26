package com.b.a;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;

public class d {
    public static final int[] a = {0, 1, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 255, 0, 48, 33, 48, 9, 6, 5, 43, 14, 3, 2, 26, 5, 0, 4, 20};
    public static byte[] b = new byte[a.length];
    private KeyPair c;
    private b d;

    static {
        for (int i = 0; i < b.length; i++) {
            b[i] = (byte) a[i];
        }
    }

    public static d a(b bVar) {
        d dVar = new d();
        KeyPairGenerator instance = KeyPairGenerator.getInstance("RSA");
        instance.initialize(2048);
        dVar.c = instance.genKeyPair();
        dVar.d = bVar;
        return dVar;
    }

    public static d a(b bVar, File file, File file2) {
        d dVar = new d();
        byte[] bArr = new byte[((int) file.length())];
        byte[] bArr2 = new byte[((int) file2.length())];
        FileInputStream fileInputStream = new FileInputStream(file);
        FileInputStream fileInputStream2 = new FileInputStream(file2);
        fileInputStream.read(bArr);
        fileInputStream2.read(bArr2);
        fileInputStream.close();
        fileInputStream2.close();
        KeyFactory instance = KeyFactory.getInstance("RSA");
        dVar.c = new KeyPair(instance.generatePublic(new X509EncodedKeySpec(bArr2)), instance.generatePrivate(new PKCS8EncodedKeySpec(bArr)));
        dVar.d = bVar;
        return dVar;
    }

    private static byte[] a(RSAPublicKey rSAPublicKey) {
        BigInteger bit = BigInteger.ZERO.setBit(32);
        BigInteger modulus = rSAPublicKey.getModulus();
        BigInteger modPow = BigInteger.ZERO.setBit(2048).modPow(BigInteger.valueOf(2), modulus);
        BigInteger modInverse = modulus.remainder(bit).modInverse(bit);
        int[] iArr = new int[64];
        int[] iArr2 = new int[64];
        BigInteger bigInteger = modulus;
        int i = 0;
        while (i < 64) {
            BigInteger[] divideAndRemainder = modPow.divideAndRemainder(bit);
            BigInteger bigInteger2 = divideAndRemainder[0];
            iArr2[i] = divideAndRemainder[1].intValue();
            BigInteger[] divideAndRemainder2 = bigInteger.divideAndRemainder(bit);
            bigInteger = divideAndRemainder2[0];
            iArr[i] = divideAndRemainder2[1].intValue();
            i++;
            modPow = bigInteger2;
        }
        ByteBuffer order = ByteBuffer.allocate(524).order(ByteOrder.LITTLE_ENDIAN);
        order.putInt(64);
        order.putInt(modInverse.negate().intValue());
        for (int putInt : iArr) {
            order.putInt(putInt);
        }
        for (int putInt2 : iArr2) {
            order.putInt(putInt2);
        }
        order.putInt(rSAPublicKey.getPublicExponent().intValue());
        return order.array();
    }

    public void a(File file, File file2) {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        FileOutputStream fileOutputStream2 = new FileOutputStream(file2);
        fileOutputStream.write(this.c.getPrivate().getEncoded());
        fileOutputStream2.write(this.c.getPublic().getEncoded());
        fileOutputStream.close();
        fileOutputStream2.close();
    }

    public byte[] a() {
        byte[] a2 = a((RSAPublicKey) this.c.getPublic());
        StringBuilder sb = new StringBuilder(720);
        sb.append(this.d.a(a2));
        sb.append(" unknown@unknown");
        sb.append(0);
        return sb.toString().getBytes("UTF-8");
    }

    public byte[] a(byte[] bArr) {
        Cipher instance = Cipher.getInstance("RSA/ECB/NoPadding");
        instance.init(1, this.c.getPrivate());
        instance.update(b);
        return instance.doFinal(bArr);
    }
}
