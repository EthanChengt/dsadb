package c.c.a;

import android.content.Context;
import android.os.Handler;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class r3 extends Thread implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public DataOutputStream f1921b;

    /* renamed from: c, reason: collision with root package name */
    public DataInputStream f1922c;
    public DataInputStream d;
    public Process e;
    public Context i;
    public ArrayList<Byte> f = new ArrayList<>();
    public boolean g = false;
    public boolean h = false;
    public Handler j = new Handler();

    public r3(Context context) {
        this.i = context;
        try {
            this.e = Runtime.getRuntime().exec("/system/bin/sh");
            this.f1921b = new DataOutputStream(this.e.getOutputStream());
            this.f1922c = new DataInputStream(this.e.getInputStream());
            this.d = new DataInputStream(this.e.getErrorStream());
        } catch (IOException e) {
            e.printStackTrace();
        }
        start();
        e();
    }

    public r3(Context context, boolean z) {
        this.i = context;
        try {
            this.e = Runtime.getRuntime().exec("/system/bin/sh");
            this.f1921b = new DataOutputStream(this.e.getOutputStream());
            this.f1922c = new DataInputStream(this.e.getInputStream());
            this.d = new DataInputStream(this.e.getErrorStream());
        } catch (IOException e) {
            e.printStackTrace();
        }
        start();
        if (z) {
            e();
        }
    }

    public native void a();

    public final native void b();

    public native void c(String str);

    public native void d();

    public native void e();

    @Override // java.lang.Thread, java.lang.Runnable
    public native void run();
}
