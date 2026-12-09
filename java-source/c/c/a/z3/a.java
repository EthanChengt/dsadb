package c.c.a.z3;

import android.content.Context;
import java.nio.charset.StandardCharsets;
import javax.crypto.Cipher;

/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public final Cipher f2182a = Cipher.getInstance(new String("AES/CFB/NoPadding".getBytes(), StandardCharsets.UTF_8));

    /* renamed from: b, reason: collision with root package name */
    public int f2183b;

    public a(int i) {
        this.f2183b = i;
    }

    public native String a(String str);

    public native void b(Context context);
}
