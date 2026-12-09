package c.c.a;

import android.os.Handler;
import com.didjdk.adbhelper.RemoteActivity;
import java.io.IOException;
import java.net.Socket;
import java.nio.ByteBuffer;
import java.util.Objects;

/* loaded from: classes.dex */
public class p3 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ RemoteActivity f1909b;

    public p3(RemoteActivity remoteActivity) {
        this.f1909b = remoteActivity;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            Thread.sleep(500L);
            this.f1909b.H = new Socket("127.0.0.1", 5005).getInputStream();
            this.f1909b.H.read(new byte[1]);
            this.f1909b.I = new Socket("127.0.0.1", 5005).getOutputStream();
            RemoteActivity remoteActivity = this.f1909b;
            remoteActivity.J = new c.c.a.y3.j.a(remoteActivity.I);
            RemoteActivity remoteActivity2 = this.f1909b;
            if (remoteActivity2.x) {
                c.c.a.y3.j.a aVar = remoteActivity2.J;
                Objects.requireNonNull(aVar);
                aVar.a(new byte[]{10, (byte) 0});
            }
            RemoteActivity remoteActivity3 = this.f1909b;
            remoteActivity3.R.setMessageSender(remoteActivity3.J);
            this.f1909b.H.read(new byte[64]);
            byte[] bArr = new byte[4];
            ByteBuffer wrap = ByteBuffer.wrap(bArr);
            this.f1909b.H.read(bArr);
            this.f1909b.F = wrap.getShort();
            this.f1909b.G = wrap.getShort();
            this.f1909b.runOnUiThread(new Runnable() { // from class: c.c.a.i1
                @Override // java.lang.Runnable
                public final void run() {
                    final p3 p3Var = p3.this;
                    p3Var.f1909b.S.setText(p3Var.f1909b.F + "X" + p3Var.f1909b.G);
                    new Handler().postDelayed(new Runnable() { // from class: c.c.a.j1
                        @Override // java.lang.Runnable
                        public final void run() {
                            p3.this.f1909b.S.setVisibility(8);
                        }
                    }, 2000L);
                    p3Var.f1909b.T.setVisibility(8);
                }
            });
            RemoteActivity remoteActivity4 = this.f1909b;
            if (remoteActivity4.B < 21) {
                remoteActivity4.z(remoteActivity4.F, remoteActivity4.G, remoteActivity4.Q);
                Objects.requireNonNull(this.f1909b);
                RemoteActivity remoteActivity5 = this.f1909b;
                remoteActivity5.P.c(remoteActivity5.H);
                return;
            }
            remoteActivity4.z(remoteActivity4.F, remoteActivity4.G, remoteActivity4.Q);
            RemoteActivity remoteActivity6 = this.f1909b;
            remoteActivity6.P.b(remoteActivity6.F, remoteActivity6.G);
            RemoteActivity remoteActivity7 = this.f1909b;
            remoteActivity7.P.d(remoteActivity7.H);
        } catch (IOException | InterruptedException e) {
            this.f1909b.runOnUiThread(new Runnable() { // from class: c.c.a.k1
                @Override // java.lang.Runnable
                public final void run() {
                    p3 p3Var = p3.this;
                    Exception exc = e;
                    p3Var.f1909b.S.setVisibility(0);
                    p3Var.f1909b.S.setText(exc.getMessage());
                }
            });
        }
    }
}
