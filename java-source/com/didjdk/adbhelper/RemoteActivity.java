package com.didjdk.adbhelper;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.MediaCodec;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import c.c.a.r3;
import c.c.a.y2;
import c.c.a.y3.h;
import c.c.a.y3.j.a;
import com.didjdk.adbhelper.RemoteActivity;
import com.didjdk.adbhelper.view.ControlView;
import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Objects;

/* loaded from: classes.dex */
public class RemoteActivity extends y2 {
    public static final /* synthetic */ int V = 0;
    public int B;
    public int F;
    public int G;
    public InputStream H;
    public OutputStream I;
    public a J;
    public r3 K;
    public r3 L;
    public StringBuilder M;
    public h P;
    public SurfaceView Q;
    public ControlView R;
    public TextView S;
    public ProgressBar T;
    public ImageView U;
    public String q;
    public String r;
    public int s;
    public int t;
    public String u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;
    public boolean A = false;
    public final String C = c.a.a.a.a.j();
    public final String D = c.a.a.a.a.j();
    public boolean E = false;
    public boolean N = false;
    public boolean O = false;

    public final void A() {
        if (!this.A) {
            h hVar = this.P;
            hVar.f2169b = true;
            MediaCodec mediaCodec = hVar.f;
            if (mediaCodec != null) {
                mediaCodec.release();
            }
        }
        this.K.d();
        this.N = false;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        x();
    }

    @Override // c.c.a.y2, b.b.c.j, b.m.b.e, androidx.activity.ComponentActivity, b.h.b.g, android.app.Activity
    public native void onCreate(Bundle bundle);

    @Override // b.m.b.e, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.O) {
            return;
        }
        this.O = true;
        this.T.setVisibility(0);
        toString();
        if (!this.A) {
            this.P = new h(this, this.Q);
            this.M = new StringBuilder();
            r3 r3Var = new r3(this);
            this.K = r3Var;
            r3Var.j = new Handler(new Handler.Callback() { // from class: c.c.a.u1
                @Override // android.os.Handler.Callback
                public final boolean handleMessage(Message message) {
                    RemoteActivity remoteActivity = RemoteActivity.this;
                    remoteActivity.M.append((String) message.obj);
                    if (remoteActivity.M.toString().contains(remoteActivity.C)) {
                        if (remoteActivity.s < 0) {
                            int width = remoteActivity.R.getWidth();
                            int height = remoteActivity.R.getHeight();
                            float floatExtra = remoteActivity.getIntent().getFloatExtra("aspectRatio", 0.0f);
                            float f = width;
                            if (floatExtra >= height / f) {
                                remoteActivity.s = height;
                            } else {
                                remoteActivity.s = (int) (f * floatExtra);
                            }
                        }
                        String q = c.a.a.a.a.q(c.a.a.a.a.e("shell CLASSPATH="), remoteActivity.r, "/scrcpy_server.apk app_process ./ com.genymobile.scrcpy.Server");
                        remoteActivity.K.c(remoteActivity.q + q + " 1.18 INFO " + Math.max(remoteActivity.s, 0) + " " + remoteActivity.u + " 0 -1 true - true true 0 false " + remoteActivity.z + " - - false");
                        StringBuilder sb = remoteActivity.M;
                        sb.delete(0, sb.length());
                    }
                    if (remoteActivity.M.toString().contains("[server]") && !remoteActivity.N && remoteActivity.O) {
                        remoteActivity.N = true;
                        new Thread(new p3(remoteActivity)).start();
                        StringBuilder sb2 = remoteActivity.M;
                        sb2.delete(0, sb2.length());
                    }
                    if (remoteActivity.M.toString().contains("videoSize:")) {
                        int parseInt = Integer.parseInt(remoteActivity.M.toString().split("videoSize:")[1].split("x")[0]);
                        if (remoteActivity.M.toString().contains("consumeRotationChange") && parseInt == remoteActivity.G) {
                            if (remoteActivity.getResources().getConfiguration().orientation == 1) {
                                remoteActivity.setRequestedOrientation(0);
                            }
                            if (remoteActivity.getResources().getConfiguration().orientation == 2) {
                                remoteActivity.setRequestedOrientation(1);
                            }
                        }
                        StringBuilder sb3 = remoteActivity.M;
                        sb3.delete(0, sb3.length());
                    }
                    return false;
                }
            });
            r3 r3Var2 = this.K;
            StringBuilder sb = new StringBuilder();
            sb.append(this.q);
            sb.append(" forward tcp:5005 localabstract:scrcpy;echo ");
            c.a.a.a.a.g(sb, this.C, r3Var2);
            return;
        }
        ControlView controlView = this.R;
        controlView.i = true;
        controlView.j = this;
        this.T.setVisibility(8);
        String q = c.a.a.a.a.q(new StringBuilder(), this.r, "/screencap.png");
        final String str = getCacheDir().getAbsolutePath() + "/tmp/screenshot.png";
        StringBuilder sb2 = new StringBuilder();
        c.a.a.a.a.h(sb2, this.q, "shell screencap -p ", q, ";");
        c.a.a.a.a.h(sb2, this.q, "pull ", q, " ");
        sb2.append(str);
        sb2.append(";echo ");
        sb2.append(this.D);
        final String sb3 = sb2.toString();
        this.M = new StringBuilder();
        this.L = new r3(this);
        r3 r3Var3 = new r3(this);
        this.K = r3Var3;
        r3Var3.j = new Handler(new Handler.Callback() { // from class: c.c.a.p1
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                Bitmap decodeFile;
                RemoteActivity remoteActivity = RemoteActivity.this;
                String str2 = str;
                String str3 = sb3;
                remoteActivity.M.append((String) message.obj);
                if (remoteActivity.M.toString().contains(remoteActivity.D)) {
                    c.b.a.h d = c.b.a.b.f(remoteActivity).l().y(new File(str2)).n(true).d(c.b.a.m.u.k.f1438a);
                    Objects.requireNonNull(d);
                    d.l(c.b.a.m.w.g.i.f1659b, Boolean.TRUE).i(remoteActivity.U.getDrawable()).x(remoteActivity.U);
                    remoteActivity.K.c(str3);
                    StringBuilder sb4 = remoteActivity.M;
                    sb4.delete(0, sb4.length());
                    if (!remoteActivity.E && (decodeFile = BitmapFactory.decodeFile(str2)) != null) {
                        remoteActivity.E = true;
                        remoteActivity.z(decodeFile.getWidth(), decodeFile.getHeight(), remoteActivity.U);
                        decodeFile.getWidth();
                        decodeFile.getHeight();
                    }
                }
                return false;
            }
        });
        this.K.c(sb3);
    }

    @Override // b.b.c.j, b.m.b.e, androidx.activity.ComponentActivity, b.h.b.g, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("fullScreen", this.w);
    }

    @Override // b.b.c.j, b.m.b.e, android.app.Activity
    public void onStop() {
        this.O = false;
        toString();
        A();
        super.onStop();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (this.w) {
            getWindow().getDecorView().setSystemUiVisibility(5894);
        }
    }

    public final void x() {
        final c.c.a.a4.h hVar = new c.c.a.a4.h(this);
        hVar.e(getString(R.string.ah));
        hVar.b(getString(R.string.aq));
        hVar.c(getString(R.string.eg));
        hVar.e.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.s1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c.c.a.y3.j.a aVar;
                RemoteActivity remoteActivity = RemoteActivity.this;
                c.c.a.a4.h hVar2 = hVar;
                Objects.requireNonNull(remoteActivity);
                hVar2.f1795a.dismiss();
                remoteActivity.O = false;
                if (!remoteActivity.A && (aVar = remoteActivity.J) != null && remoteActivity.x) {
                    aVar.a(new byte[]{10, (byte) 2});
                }
                remoteActivity.f.a();
                remoteActivity.A();
            }
        });
        hVar.f1795a.show();
    }

    public final void y(int i) {
        a aVar = this.J;
        if (aVar != null && !this.A) {
            aVar.b(0, i, 0, 0);
            this.J.b(1, i, 0, 0);
        } else if (this.A) {
            this.L.c(this.q + "shell input keyevent " + i);
        }
    }

    public final void z(int i, int i2, final View view) {
        int width = this.R.getWidth();
        int height = this.R.getHeight();
        if (!this.v) {
            this.R.c(i, i2, width, height);
            return;
        }
        final ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        float f = i2;
        float f2 = i;
        float f3 = f / f2;
        float f4 = height;
        float f5 = width;
        if (f3 >= f4 / f5) {
            layoutParams.height = height;
            layoutParams.width = (int) ((f2 / f) * f4);
        } else {
            layoutParams.width = width;
            layoutParams.height = (int) (f5 * f3);
        }
        this.R.c(i, i2, layoutParams.width, layoutParams.height);
        runOnUiThread(new Runnable() { // from class: c.c.a.m1
            @Override // java.lang.Runnable
            public final void run() {
                View view2 = view;
                ViewGroup.LayoutParams layoutParams2 = layoutParams;
                int i3 = RemoteActivity.V;
                view2.setLayoutParams(layoutParams2);
            }
        });
    }
}
