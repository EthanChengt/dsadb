package c.c.a;

import android.os.Build;
import android.widget.Toast;
import com.didjdk.adbhelper.FastbootActivity;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.ByteBuffer;
import java.util.Objects;

/* loaded from: classes.dex */
public final /* synthetic */ class e0 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FastbootActivity f1825b;

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        byte[] bArr;
        final FastbootActivity fastbootActivity = this.f1825b;
        Objects.requireNonNull(fastbootActivity);
        try {
            ServerSocket serverSocket = new ServerSocket(5007);
            while (fastbootActivity.d0) {
                Socket accept = serverSocket.accept();
                if (!fastbootActivity.d0) {
                    break;
                }
                fastbootActivity.Z = accept.getInputStream();
                fastbootActivity.a0 = accept.getOutputStream();
                byte[] bArr2 = new byte[4];
                if (fastbootActivity.Z.read(bArr2) == 4) {
                    fastbootActivity.a0.write(bArr2);
                    fastbootActivity.a0.flush();
                }
                byte[] bArr3 = new byte[8];
                int i2 = Build.VERSION.SDK_INT < 21 ? 16384 : 1048576;
                while (fastbootActivity.Z.read(bArr3) > -1) {
                    int i3 = (int) ByteBuffer.wrap(bArr3).getLong();
                    String str = "";
                    int i4 = 0;
                    while (i4 < i3) {
                        byte[] bArr4 = new byte[i2];
                        int min = Math.min(i3 - i4, i2);
                        for (int i5 = 0; i5 < min; i5 += fastbootActivity.Z.read(bArr4, i5, min - i5)) {
                        }
                        i4 += min;
                        v3 v3Var = fastbootActivity.Y;
                        if (v3Var != null) {
                            int i6 = 0;
                            while (true) {
                                if (i6 >= min) {
                                    i = min;
                                    bArr = bArr4;
                                    break;
                                }
                                int i7 = i6;
                                i = min;
                                bArr = bArr4;
                                int bulkTransfer = v3Var.f1946a.bulkTransfer(v3Var.f1947b, bArr4, i7, min - i6, 1000);
                                i6 = i7 + bulkTransfer;
                                if (bulkTransfer < 0) {
                                    break;
                                }
                                min = i;
                                bArr4 = bArr;
                            }
                            if (fastbootActivity.M && fastbootActivity.K != null) {
                                final int i8 = (i4 * 100) / i3;
                                StringBuilder sb = new StringBuilder();
                                sb.append(i4 / 1024);
                                sb.append("KB/");
                                sb.append(i3 / 1024);
                                sb.append("KB (");
                                sb.append(i8 - 1);
                                sb.append("%)");
                                final String sb2 = sb.toString();
                                fastbootActivity.runOnUiThread(new Runnable() { // from class: c.c.a.q0
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        FastbootActivity fastbootActivity2 = FastbootActivity.this;
                                        int i9 = i8;
                                        String str2 = sb2;
                                        fastbootActivity2.K.setProgress(i9);
                                        fastbootActivity2.L.setText(str2);
                                    }
                                });
                            }
                        } else {
                            i = min;
                            bArr = bArr4;
                        }
                        if (i4 <= i && i3 <= 64) {
                            str = new String(bArr, 0, i);
                        }
                    }
                    fastbootActivity.M = false;
                    if (str.matches("download:.+")) {
                        try {
                            fastbootActivity.runOnUiThread(new Runnable() { // from class: c.c.a.c0
                                @Override // java.lang.Runnable
                                public final void run() {
                                    FastbootActivity fastbootActivity2 = FastbootActivity.this;
                                    fastbootActivity2.K.setVisibility(0);
                                    fastbootActivity2.K.setMax(100);
                                    fastbootActivity2.K.setProgress(0);
                                    fastbootActivity2.L.setText("--/--");
                                }
                            });
                            fastbootActivity.M = true;
                        } catch (Exception unused) {
                        }
                    }
                    if (fastbootActivity.Y != null) {
                        byte[] bArr5 = new byte[64];
                        while (true) {
                            v3 v3Var2 = fastbootActivity.Y;
                            int bulkTransfer2 = v3Var2.f1946a.bulkTransfer(v3Var2.f1948c, bArr5, 64, 1000);
                            if (bulkTransfer2 > -1) {
                                fastbootActivity.E(bArr5, bulkTransfer2);
                            }
                        }
                    } else {
                        byte[] bytes = "FAILno device".getBytes();
                        fastbootActivity.E(bytes, bytes.length);
                    }
                }
                accept.close();
            }
            serverSocket.close();
        } catch (Exception e) {
            e.toString();
            fastbootActivity.runOnUiThread(new Runnable() { // from class: c.c.a.h0
                @Override // java.lang.Runnable
                public final void run() {
                    Toast.makeText(FastbootActivity.this.getApplicationContext(), e.toString(), 1).show();
                }
            });
            e.printStackTrace();
        }
    }
}
