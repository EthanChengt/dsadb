package c.c.a;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Objects;

/* loaded from: classes.dex */
public class t3 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v3 f1935b;

    public t3(v3 v3Var) {
        this.f1935b = v3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f1935b.e = new ServerSocket(5008);
            v3 v3Var = this.f1935b;
            Objects.requireNonNull(v3Var);
            new Thread(new s3(v3Var)).start();
            Socket accept = this.f1935b.e.accept();
            this.f1935b.f = accept.getInputStream();
            this.f1935b.g = accept.getOutputStream();
            v3 v3Var2 = this.f1935b;
            Objects.requireNonNull(v3Var2);
            new Thread(new u3(v3Var2)).start();
            while (!this.f1935b.j) {
                Thread.sleep(10L);
                if (this.f1935b.f.available() > 0) {
                    v3.a(this.f1935b);
                }
            }
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }
}
