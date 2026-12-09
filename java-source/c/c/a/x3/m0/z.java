package c.c.a.x3.m0;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.app.AlertController;
import androidx.core.content.FileProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import b.b.c.i;
import c.c.a.a4.c;
import c.c.a.r3;
import c.c.a.x3.g0;
import c.c.a.x3.m0.z;
import com.didjdk.adbhelper.R;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public class z extends g0 {
    public RecyclerView A0;
    public List<y> B0;
    public x C0;
    public String X;
    public String Y;
    public r3 Z;
    public StringBuilder a0;
    public String p0;
    public TextView t0;
    public c.c.a.a4.k u0;
    public c.c.a.a4.e v0;
    public c.c.a.a4.k w0;
    public View z0;
    public final String b0 = c.a.a.a.a.j();
    public final String c0 = c.a.a.a.a.j();
    public final String d0 = c.a.a.a.a.j();
    public final String e0 = c.a.a.a.a.j();
    public final String f0 = c.a.a.a.a.j();
    public final String g0 = c.a.a.a.a.j();
    public final String h0 = c.a.a.a.a.j();
    public final String i0 = c.a.a.a.a.j();
    public final String j0 = c.a.a.a.a.j();
    public final String k0 = c.a.a.a.a.j();
    public final String l0 = c.a.a.a.a.j();
    public final String m0 = c.a.a.a.a.j();
    public final String n0 = c.a.a.a.a.j();
    public boolean o0 = false;
    public boolean q0 = true;
    public boolean r0 = false;
    public boolean s0 = false;
    public ArrayList<b> x0 = new ArrayList<>();
    public ArrayList<b> y0 = new ArrayList<>();

    public class a implements Handler.Callback {
        public a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v13, types: [int] */
        /* JADX WARN: Type inference failed for: r4v16 */
        /* JADX WARN: Type inference failed for: r4v40 */
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            final z zVar = z.this;
            zVar.a0.append((String) message.obj);
            if (zVar.a0.toString().contains(zVar.b0)) {
                if (zVar.s0) {
                    zVar.B0.get(0).f2133c = zVar.y(R.string.em);
                    zVar.C0.f210a.b();
                }
                String[] split = zVar.a0.toString().split("\n");
                for (int i = 0; i < split.length; i++) {
                    if (i > 0 && split[i].contains(zVar.b0) && split[i - 1].trim().matches("\\d{2,}")) {
                        zVar.r0 = true;
                        if (zVar.s0) {
                            zVar.q0 = false;
                            y yVar = zVar.B0.get(0);
                            yVar.e = true;
                            zVar.q0 = true;
                            yVar.f2133c = zVar.y(R.string.em);
                            zVar.C0.f210a.b();
                        }
                    }
                }
                StringBuilder sb = zVar.a0;
                sb.delete(0, zVar.b0.length() + sb.lastIndexOf(zVar.b0));
            }
            if (zVar.a0.toString().contains(zVar.c0)) {
                String sb2 = zVar.a0.toString();
                zVar.Y = sb2;
                Iterator<b> it = zVar.x0.iterator();
                while (it.hasNext()) {
                    b next = it.next();
                    if (sb2.contains(next.f2137c)) {
                        zVar.y0.add(next);
                    }
                }
                StringBuilder sb3 = zVar.a0;
                sb3.delete(0, sb3.length());
            }
            if (zVar.a0.toString().contains(zVar.d0)) {
                zVar.u0.f1804a.dismiss();
                if (new File(zVar.X).exists()) {
                    final c.c.a.a4.h hVar = new c.c.a.a4.h(zVar.h());
                    hVar.e(zVar.y(R.string.ep));
                    String y = zVar.y(R.string.aq);
                    hVar.g.setVisibility(0);
                    hVar.g.setText(y);
                    hVar.g.setOnClickListener(new c.c.a.a4.i(hVar));
                    hVar.b(zVar.y(R.string.g5));
                    hVar.f.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.x3.m0.l
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            z zVar2 = z.this;
                            c.c.a.a4.h hVar2 = hVar;
                            String str = b.s.j.a(zVar2.h()).getString("screencap_path", zVar2.h().getExternalCacheDir().getAbsolutePath()) + "/screenshot_" + new SimpleDateFormat("yyyyMMddHHmmss").format(new Date()) + ".png";
                            r3 r3Var = zVar2.Z;
                            StringBuilder e = c.a.a.a.a.e("mv ");
                            e.append(zVar2.X);
                            e.append(" ");
                            e.append(str);
                            e.append(" > /dev/null 2>&1");
                            r3Var.c(e.toString());
                            b.s.m.H(zVar2.h(), zVar2.y(R.string.g8) + str);
                            hVar2.f1795a.dismiss();
                        }
                    });
                    hVar.c(zVar.y(R.string.ej));
                    hVar.e.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.x3.m0.k
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            z zVar2 = z.this;
                            c.c.a.a4.h hVar2 = hVar;
                            Objects.requireNonNull(zVar2);
                            Uri b2 = FileProvider.a(zVar2.h(), "com.didjdk.adbhelper.fileprovider").b(new File(zVar2.h().getCacheDir(), "tmp/screenshot.png"));
                            Intent intent = new Intent("android.intent.action.VIEW");
                            intent.setDataAndType(b2, "image/*");
                            intent.addFlags(1);
                            zVar2.h().startActivity(intent);
                            hVar2.f1795a.dismiss();
                        }
                    });
                    hVar.f1795a.show();
                }
                StringBuilder sb4 = zVar.a0;
                sb4.delete(0, sb4.length());
            }
            if (zVar.a0.toString().contains(zVar.e0)) {
                String[] split2 = zVar.a0.toString().split("\n");
                if (split2[split2.length - 2].trim().matches(".+:.+")) {
                    String str = split2[split2.length - 2].trim().split(":")[1];
                } else {
                    b.s.m.H(zVar.h(), zVar.y(R.string.bx));
                }
                StringBuilder sb5 = zVar.a0;
                sb5.delete(0, sb5.length());
            }
            if (zVar.a0.toString().contains(zVar.h0)) {
                c.c.a.a4.k kVar = zVar.w0;
                if (kVar != null) {
                    kVar.f1804a.dismiss();
                }
                float[] fArr = {1.0f, 1.0f, 1.0f};
                int i2 = 0;
                for (String str2 : zVar.a0.toString().split("\n")) {
                    if (i2 < 3) {
                        try {
                            fArr[i2] = Float.parseFloat(str2.trim());
                            i2++;
                        } catch (Exception unused) {
                        }
                    }
                }
                b.b.c.i a2 = new i.a(zVar.h()).a();
                a2.getWindow().setBackgroundDrawableResource(R.color.f3);
                View inflate = View.inflate(zVar.h(), R.layout.ar, null);
                EditText editText = (EditText) inflate.findViewById(R.id.re);
                StringBuilder e = c.a.a.a.a.e("");
                e.append(fArr[0]);
                editText.setText(e.toString());
                EditText editText2 = (EditText) inflate.findViewById(R.id.pi);
                StringBuilder e2 = c.a.a.a.a.e("");
                e2.append(fArr[1]);
                editText2.setText(e2.toString());
                EditText editText3 = (EditText) inflate.findViewById(R.id.bi);
                StringBuilder e3 = c.a.a.a.a.e("");
                e3.append(fArr[2]);
                editText3.setText(e3.toString());
                SeekBar seekBar = (SeekBar) inflate.findViewById(R.id.mq);
                seekBar.setProgress((int) (fArr[0] * 20.0f));
                seekBar.setOnSeekBarChangeListener(new a0(zVar, editText));
                SeekBar seekBar2 = (SeekBar) inflate.findViewById(R.id.mp);
                seekBar2.setProgress((int) (fArr[1] * 20.0f));
                seekBar2.setOnSeekBarChangeListener(new b0(zVar, editText2));
                SeekBar seekBar3 = (SeekBar) inflate.findViewById(R.id.mo);
                seekBar3.setProgress((int) (fArr[2] * 20.0f));
                seekBar3.setOnSeekBarChangeListener(new c0(zVar, editText3));
                ((Button) inflate.findViewById(R.id.jn)).setOnClickListener(new d0(zVar, editText, editText2, editText3, a2));
                ((Button) inflate.findViewById(R.id.jk)).setOnClickListener(new e0(zVar, a2));
                AlertController alertController = a2.d;
                alertController.h = inflate;
                alertController.i = 0;
                alertController.n = false;
                a2.show();
                StringBuilder sb6 = zVar.a0;
                sb6.delete(0, sb6.length());
            }
            if (zVar.a0.toString().contains(zVar.m0)) {
                c.c.a.a4.k kVar2 = zVar.w0;
                if (kVar2 != null) {
                    kVar2.f1804a.dismiss();
                }
                String trim = zVar.a0.toString().split("\n")[Math.max(0, r2.length - 2)].trim();
                if (trim.equals("device_default") || trim.equals("enabled") || trim.equals("disabled")) {
                    final ?? r4 = trim.equals("enabled");
                    if (trim.equals("disabled")) {
                        r4 = 2;
                    }
                    i.a aVar = new i.a(zVar.h());
                    final String[] strArr = {"设备默认设置", "已启用", "已禁用"};
                    final String[] strArr2 = {"device_default", "enabled", "disabled"};
                    DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: c.c.a.x3.m0.q
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i3) {
                            z zVar2 = z.this;
                            int i4 = r4;
                            String[] strArr3 = strArr2;
                            String[] strArr4 = strArr;
                            Objects.requireNonNull(zVar2);
                            if (i3 != i4) {
                                zVar2.Z.c(zVar2.W + "shell settings put global cached_apps_freezer " + strArr3[i3] + ";echo " + zVar2.n0);
                                b.s.m.H(zVar2.k(), strArr4[i3]);
                            }
                            dialogInterface.dismiss();
                        }
                    };
                    AlertController.b bVar = aVar.f303a;
                    bVar.l = strArr;
                    bVar.n = onClickListener;
                    bVar.s = r4;
                    bVar.r = true;
                    bVar.d = "暂停执行缓存的应用";
                    aVar.a().show();
                } else {
                    b.s.m.H(zVar.k(), "该设备可能不支持墓碑模式");
                }
                StringBuilder sb7 = zVar.a0;
                sb7.delete(0, sb7.length());
            }
            if (zVar.a0.toString().contains(zVar.j0)) {
                String str3 = "";
                String str4 = str3;
                for (String str5 : zVar.a0.toString().split("\n")) {
                    if (str5.trim().matches("Physical size:.+")) {
                        str3 = str5.replace("Physical size", "当前分辨率");
                    } else if (str5.trim().matches("Override size:.+")) {
                        StringBuilder e4 = c.a.a.a.a.e("\n");
                        e4.append(str5.replace("Override size", "当前分辨率"));
                        str4 = e4.toString();
                        str3 = str3.replace("当前分辨率", "物理分辨率");
                    }
                }
                c.c.a.a4.e eVar = zVar.v0;
                if (eVar != null) {
                    eVar.d.setText(str3 + str4);
                }
                StringBuilder sb8 = zVar.a0;
                sb8.delete(0, sb8.length());
            }
            if (zVar.a0.toString().contains(zVar.i0)) {
                b.s.m.H(zVar.h(), "操作完成");
                StringBuilder sb9 = zVar.a0;
                sb9.delete(0, sb9.length());
            }
            if (zVar.a0.toString().contains(zVar.k0)) {
                b.s.m.H(zVar.h(), "操作完成");
                StringBuilder sb10 = zVar.a0;
                sb10.delete(0, sb10.length());
            }
            if (zVar.a0.toString().contains(zVar.l0)) {
                b.s.m.H(zVar.h(), "操作完成");
                StringBuilder sb11 = zVar.a0;
                sb11.delete(0, sb11.length());
            }
            if (zVar.a0.toString().contains(zVar.n0)) {
                StringBuilder sb12 = zVar.a0;
                sb12.delete(0, sb12.length());
            }
            if (zVar.a0.toString().contains(zVar.f0)) {
                zVar.o0 = true;
            }
            if (zVar.o0) {
                zVar.t0.append(((String) message.obj).replace(zVar.f0, "").replace(zVar.g0, ""));
                if (zVar.a0.toString().contains(zVar.g0)) {
                    zVar.o0 = false;
                    StringBuilder sb13 = zVar.a0;
                    sb13.delete(0, sb13.length());
                }
            }
            return false;
        }
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public int f2135a;

        /* renamed from: b, reason: collision with root package name */
        public String f2136b;

        /* renamed from: c, reason: collision with root package name */
        public String f2137c;
        public String d;

        public b(String str, String str2, int i, String str3) {
            this.f2137c = str;
            this.f2136b = str2;
            this.f2135a = i;
            this.d = str3;
        }
    }

    @Override // c.c.a.x3.g0
    public void H0() {
        super.H0();
        this.x0.add(new b("moe.shizuku.privileged.api", "Shizuku", R.mipmap.k, "sh /storage/emulated/0/Android/data/moe.shizuku.privileged.api/start.sh"));
        this.x0.add(new b("com.catchingnow.icebox", "冰箱", R.mipmap.f, "sh /sdcard/Android/data/com.catchingnow.icebox/files/start.sh"));
        this.x0.add(new b("me.piebridge.brevent", "黑域", R.mipmap.i, "sh /data/data/me.piebridge.brevent/brevent.sh"));
        this.x0.add(new b("web1n.stopapp", "小黑屋", R.mipmap.l, "sh /storage/emulated/0/Android/data/web1n.stopapp/files/starter.sh"));
        this.x0.add(new b("com.web1n.permissiondog", "权限狗", R.mipmap.h, "sh /storage/emulated/0/Android/data/com.web1n.permissiondog/files/starter.sh"));
        this.x0.add(new b("com.modosa.apkinstaller", "安装狮", R.mipmap.d, "dpm set-device-owner com.modosa.apkinstaller/.receiver.AdminReceiver"));
        this.x0.add(new b("com.omarea.vtools", "Scene5", R.mipmap.j, "sh /data/user/0/com.omarea.vtools/files/up.sh"));
        Collections.sort(this.x0, new f0(this));
        this.X = h().getCacheDir() + "/tmp/screenshot.png";
        this.a0 = new StringBuilder();
        r3 r3Var = new r3(h());
        this.Z = r3Var;
        r3Var.h = true;
        r3Var.j = new Handler(new a());
        r3 r3Var2 = this.Z;
        StringBuilder sb = new StringBuilder();
        sb.append(this.W);
        sb.append("shell getprop service.adb.tcp.port;echo ");
        sb.append(this.b0);
        sb.append(";");
        sb.append(this.W);
        sb.append("shell pm list packages;echo ");
        c.a.a.a.a.g(sb, this.c0, r3Var2);
    }

    @Override // androidx.fragment.app.Fragment
    public void I(Context context) {
        super.I(context);
    }

    public final void J0(String str, final int i) {
        final c.c.a.a4.h hVar = new c.c.a.a4.h(h());
        hVar.f1796b.setVisibility(0);
        hVar.f1796b.setText(str);
        hVar.b(y(R.string.aq));
        hVar.c(y(R.string.eg));
        hVar.e.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.x3.m0.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Handler handler;
                Runnable runnable;
                final z zVar = z.this;
                int i2 = i;
                c.c.a.a4.h hVar2 = hVar;
                Objects.requireNonNull(zVar);
                if (i2 == 0) {
                    zVar.Z.c(zVar.W + "usb");
                    new Handler().postDelayed(new Runnable() { // from class: c.c.a.x3.m0.n
                        @Override // java.lang.Runnable
                        public final void run() {
                            z.this.G0().f.a();
                        }
                    }, 2000L);
                    zVar.q0 = false;
                    throw null;
                }
                if (i2 != 1) {
                    if (i2 == 2) {
                        zVar.Z.c(zVar.W + "reboot");
                        handler = new Handler();
                        runnable = new Runnable() { // from class: c.c.a.x3.m0.t
                            @Override // java.lang.Runnable
                            public final void run() {
                                z.this.G0().f.a();
                            }
                        };
                    } else if (i2 == 3) {
                        zVar.Z.c(zVar.W + "reboot recovery");
                        handler = new Handler();
                        runnable = new Runnable() { // from class: c.c.a.x3.m0.g
                            @Override // java.lang.Runnable
                            public final void run() {
                                z.this.G0().f.a();
                            }
                        };
                    } else {
                        if (i2 != 4) {
                            throw new IllegalStateException(c.a.a.a.a.l("Unexpected value: ", i2));
                        }
                        zVar.Z.c(zVar.W + "reboot bootloader");
                        handler = new Handler();
                        runnable = new Runnable() { // from class: c.c.a.x3.m0.r
                            @Override // java.lang.Runnable
                            public final void run() {
                                z.this.G0().f.a();
                            }
                        };
                    }
                    handler.postDelayed(runnable, 2000L);
                } else {
                    r3 r3Var = zVar.Z;
                    StringBuilder sb = new StringBuilder();
                    sb.append(zVar.W);
                    sb.append("shell wm density ");
                    sb.append(zVar.p0);
                    sb.append(";");
                    sb.append(zVar.W);
                    sb.append("shell wm density;echo ");
                    c.a.a.a.a.g(sb, zVar.e0, r3Var);
                }
                hVar2.f1795a.dismiss();
            }
        });
        hVar.f1795a.show();
    }

    @Override // androidx.fragment.app.Fragment
    public View P(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.be, viewGroup, false);
        this.z0 = inflate;
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.ln);
        this.A0 = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(k()));
        this.B0 = new ArrayList();
        x xVar = new x(k(), this.B0);
        this.C0 = xVar;
        this.A0.setAdapter(xVar);
        final y yVar = new y("无线ADB调试");
        yVar.f2131a = R.drawable.et;
        yVar.d = true;
        boolean z = this.r0 || !G0().v;
        yVar.e = z;
        yVar.f2133c = z ? "已打开" : "未开启";
        yVar.g = new CompoundButton.OnCheckedChangeListener() { // from class: c.c.a.x3.m0.a
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                final z zVar = z.this;
                y yVar2 = yVar;
                Objects.requireNonNull(zVar);
                if (z2 && zVar.q0) {
                    r3 r3Var = zVar.Z;
                    if (r3Var != null) {
                        r3Var.c(zVar.W + "tcpip 5555");
                        new Handler().postDelayed(new Runnable() { // from class: c.c.a.x3.m0.o
                            @Override // java.lang.Runnable
                            public final void run() {
                                z.this.G0().f.a();
                            }
                        }, 2000L);
                        return;
                    }
                    return;
                }
                if (z2 || !zVar.q0) {
                    return;
                }
                String y = zVar.y(R.string.ae);
                zVar.q0 = false;
                yVar2.e = true;
                zVar.C0.f210a.b();
                zVar.q0 = true;
                zVar.J0(y, 0);
            }
        };
        y yVar2 = new y("屏幕截图");
        yVar2.f2131a = R.drawable.c3;
        yVar2.f2133c = "一键获取屏幕截图";
        yVar2.f = new View.OnClickListener() { // from class: c.c.a.x3.m0.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                z zVar = z.this;
                String q = c.a.a.a.a.q(new StringBuilder(), zVar.G0().t, "/screencap.png");
                r3 r3Var = zVar.Z;
                StringBuilder sb = new StringBuilder();
                c.a.a.a.a.h(sb, zVar.W, "shell screencap -p ", q, ";");
                c.a.a.a.a.h(sb, zVar.W, "pull ", q, " ");
                sb.append(zVar.X);
                sb.append(";echo ");
                sb.append(zVar.d0);
                r3Var.c(sb.toString());
                c.c.a.a4.k kVar = new c.c.a.a4.k(zVar.h());
                zVar.u0 = kVar;
                String y = zVar.y(R.string.gc);
                kVar.f1805b.setVisibility(0);
                kVar.f1805b.setText(y);
                zVar.u0.f1804a.show();
            }
        };
        this.B0.add(yVar);
        this.B0.add(yVar2);
        this.B0.add(new y("高级重启", "重启到其他模式", R.drawable.aw, new View.OnClickListener() { // from class: c.c.a.x3.m0.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final z zVar = z.this;
                final c.c.a.a4.g gVar = new c.c.a.a4.g(zVar.h());
                gVar.f(zVar.y(R.string.a6));
                final ArrayList arrayList = new ArrayList();
                arrayList.add(new c.c.a.a4.d("正常重启"));
                arrayList.add(new c.c.a.a4.d(zVar.y(R.string.fp)));
                arrayList.add(new c.c.a.a4.d(zVar.y(R.string.fo)));
                c.c.a.a4.c cVar = new c.c.a.a4.c(zVar.h(), arrayList, new c.a() { // from class: c.c.a.x3.m0.s
                    @Override // c.c.a.a4.c.a
                    public final void a(int i) {
                        z zVar2 = z.this;
                        List list = arrayList;
                        c.c.a.a4.g gVar2 = gVar;
                        zVar2.J0(zVar2.y(R.string.h4) + ((c.c.a.a4.d) list.get(i)).f1783b + zVar2.y(R.string.i5), i + 2);
                        gVar2.f1793b.dismiss();
                    }
                });
                gVar.d = cVar;
                gVar.f.setAdapter(cVar);
                gVar.g();
            }
        }));
        this.B0.add(new y("激活应用", "激活需要adb权限的应用", R.drawable.al, new View.OnClickListener() { // from class: c.c.a.x3.m0.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final z zVar = z.this;
                if (zVar.y0.size() < 1) {
                    b.s.m.H(zVar.h(), "没有可激活的应用");
                    return;
                }
                final c.c.a.a4.g gVar = new c.c.a.a4.g(zVar.h());
                gVar.f(zVar.y(R.string.a4));
                ArrayList arrayList = new ArrayList();
                Iterator<z.b> it = zVar.y0.iterator();
                while (it.hasNext()) {
                    z.b next = it.next();
                    arrayList.add(new c.c.a.a4.d(next.f2136b, next.f2135a));
                }
                c.c.a.a4.c cVar = new c.c.a.a4.c(zVar.h(), arrayList, new c.a() { // from class: c.c.a.x3.m0.f
                    @Override // c.c.a.a4.c.a
                    public final void a(int i) {
                        z zVar2 = z.this;
                        c.c.a.a4.g gVar2 = gVar;
                        r3 r3Var = zVar2.Z;
                        StringBuilder e = c.a.a.a.a.e("echo ");
                        e.append(zVar2.f0);
                        e.append(";");
                        e.append(zVar2.W);
                        e.append("shell ");
                        e.append(zVar2.y0.get(i).d);
                        e.append(" 2>&1;echo ");
                        c.a.a.a.a.g(e, zVar2.g0, r3Var);
                        String str = zVar2.y0.get(i).d;
                        i.a aVar = new i.a(zVar2.h());
                        View inflate2 = View.inflate(zVar2.h(), R.layout.b1, null);
                        TextView textView = (TextView) inflate2.findViewById(R.id.q8);
                        zVar2.t0 = textView;
                        textView.setText(str + "\n\n");
                        aVar.f303a.o = inflate2;
                        aVar.f(R.string.c4);
                        aVar.b(R.string.b2, null);
                        aVar.h();
                        gVar2.f1793b.dismiss();
                    }
                });
                gVar.d = cVar;
                gVar.f.setAdapter(cVar);
                gVar.g();
            }
        }));
        this.B0.add(new y("修改DPI", "修改屏幕密度", R.drawable.cz, new View.OnClickListener() { // from class: c.c.a.x3.m0.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final z zVar = z.this;
                final c.c.a.a4.e eVar = new c.c.a.a4.e(zVar.h());
                eVar.f1787c.setVisibility(0);
                eVar.f1787c.setText("请输入DPI数值");
                eVar.g.setInputType(2);
                eVar.b(zVar.y(R.string.aq));
                eVar.c(zVar.y(R.string.eg));
                eVar.i.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.x3.m0.u
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        z zVar2 = z.this;
                        c.c.a.a4.e eVar2 = eVar;
                        Objects.requireNonNull(zVar2);
                        if (eVar2.g.getText().toString().isEmpty()) {
                            return;
                        }
                        zVar2.p0 = eVar2.g.getText().toString();
                        eVar2.f1786b.dismiss();
                        zVar2.J0(zVar2.y(R.string.ag), 1);
                    }
                });
                eVar.e();
            }
        }));
        this.B0.add(new y("修改分辨率", "调整屏幕分辨率大小", R.drawable.as, new View.OnClickListener() { // from class: c.c.a.x3.m0.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final z zVar = z.this;
                c.c.a.a4.e eVar = new c.c.a.a4.e(zVar.h());
                zVar.v0 = eVar;
                eVar.f1787c.setVisibility(0);
                eVar.f1787c.setText("修改分辨率");
                zVar.v0.d.setVisibility(0);
                zVar.v0.d.setText("");
                zVar.v0.e.setHint("屏幕宽度");
                zVar.v0.g.setInputType(2);
                zVar.v0.f.setVisibility(0);
                zVar.v0.f.setHint("屏幕长度");
                zVar.v0.h.setInputType(2);
                zVar.v0.b(zVar.y(R.string.aq));
                zVar.v0.c(zVar.y(R.string.eg));
                zVar.v0.i.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.x3.m0.v
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        z zVar2 = z.this;
                        String obj = zVar2.v0.g.getText().toString();
                        String obj2 = zVar2.v0.h.getText().toString();
                        if (obj.isEmpty() || obj2.isEmpty()) {
                            return;
                        }
                        r3 r3Var = zVar2.Z;
                        StringBuilder sb = new StringBuilder();
                        c.a.a.a.a.h(sb, zVar2.W, "shell wm size ", obj, "x");
                        sb.append(obj2);
                        sb.append(";echo ");
                        c.a.a.a.a.g(sb, zVar2.k0, r3Var);
                        zVar2.v0.f1786b.dismiss();
                    }
                });
                r3 r3Var = zVar.Z;
                StringBuilder sb = new StringBuilder();
                sb.append(zVar.W);
                sb.append("shell wm size;echo ");
                c.a.a.a.a.g(sb, zVar.j0, r3Var);
                zVar.v0.e();
            }
        }));
        this.B0.add(new y("动画调整", "调整系统动画缩放", R.drawable.ak, new View.OnClickListener() { // from class: c.c.a.x3.m0.w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                z zVar = z.this;
                zVar.Z.c(zVar.W + "shell settings get global window_animation_scale;" + zVar.W + "shell settings get global transition_animation_scale;" + zVar.W + "shell settings get global animator_duration_scale;echo " + zVar.h0);
                c.c.a.a4.k kVar = new c.c.a.a4.k(zVar.k());
                zVar.w0 = kVar;
                kVar.f1804a.show();
            }
        }));
        this.B0.add(new y("熄屏待机", "可以在不锁屏的情况下熄灭屏幕", R.drawable.at, new View.OnClickListener() { // from class: c.c.a.x3.m0.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final z zVar = z.this;
                final c.c.a.a4.g gVar = new c.c.a.a4.g(zVar.h());
                gVar.f1794c.setVisibility(0);
                gVar.f1794c.setText("请选择操作");
                ArrayList arrayList = new ArrayList();
                arrayList.add(new c.c.a.a4.d("熄灭屏幕"));
                arrayList.add(new c.c.a.a4.d("点亮屏幕"));
                c.c.a.a4.c cVar = new c.c.a.a4.c(zVar.h(), arrayList, new c.a() { // from class: c.c.a.x3.m0.i
                    @Override // c.c.a.a4.c.a
                    public final void a(int i) {
                        z zVar2 = z.this;
                        c.c.a.a4.g gVar2 = gVar;
                        Objects.requireNonNull(zVar2);
                        StringBuilder sb = new StringBuilder();
                        sb.append("shell CLASSPATH=");
                        String q = c.a.a.a.a.q(sb, zVar2.G0().t, "/scrcpy_server.apk app_process ./ com.genymobile.scrcpy.Server");
                        r3 r3Var = zVar2.Z;
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(zVar2.W);
                        sb2.append(q);
                        sb2.append(" spm ");
                        sb2.append(i * 2);
                        sb2.append(" 2>&1;echo ");
                        c.a.a.a.a.g(sb2, zVar2.l0, r3Var);
                        gVar2.f1793b.dismiss();
                    }
                });
                gVar.d = cVar;
                gVar.f.setAdapter(cVar);
                gVar.g();
            }
        }));
        this.B0.add(new y("墓碑模式", "暂停执行缓存的应用", R.drawable.ax, new View.OnClickListener() { // from class: c.c.a.x3.m0.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                z zVar = z.this;
                zVar.Z.c(zVar.W + "shell settings get global cached_apps_freezer;echo " + zVar.m0);
            }
        }));
        this.C0.f210a.b();
        this.s0 = true;
        G0().H.f1888a.set(1, this);
        if (G0().z == 1) {
            H0();
        }
        return this.z0;
    }
}
