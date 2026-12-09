package b.s;

import android.animation.ObjectAnimator;
import android.animation.TypeConverter;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Path;
import android.graphics.PointF;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.util.Base64;
import android.util.Property;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.TextView;
import android.widget.Toast;
import androidx.recyclerview.widget.RecyclerView;
import c.b.a.m.w.c.w;
import c.c.a.r3;
import c.c.a.x3.k0.t;
import c.c.a.x3.k0.v;
import com.bumptech.glide.load.ImageHeaderParser;
import com.didjdk.adbhelper.R;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public final class m {
    public static boolean A(int i, int i2) {
        return i != Integer.MIN_VALUE && i2 != Integer.MIN_VALUE && i <= 512 && i2 <= 384;
    }

    public static Interpolator B(Context context, int i) {
        if (Build.VERSION.SDK_INT >= 21) {
            return AnimationUtils.loadInterpolator(context, i);
        }
        XmlResourceParser xmlResourceParser = null;
        try {
            try {
                if (i == 17563663) {
                    return new b.n.a.a.a();
                }
                if (i == 17563661) {
                    return new b.n.a.a.b();
                }
                if (i == 17563662) {
                    return new b.n.a.a.c();
                }
                XmlResourceParser animation = context.getResources().getAnimation(i);
                context.getResources();
                context.getTheme();
                Interpolator i2 = i(context, animation);
                animation.close();
                return i2;
            } catch (IOException e) {
                Resources.NotFoundException notFoundException = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(i));
                notFoundException.initCause(e);
                throw notFoundException;
            } catch (XmlPullParserException e2) {
                Resources.NotFoundException notFoundException2 = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(i));
                notFoundException2.initCause(e2);
                throw notFoundException2;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                xmlResourceParser.close();
            }
            throw th;
        }
    }

    public static void C(Context context) {
        File file = new File(context.getCacheDir(), "tmp");
        if (!file.isDirectory()) {
            file.delete();
        }
        if (file.exists()) {
            return;
        }
        file.mkdir();
    }

    public static <T> ObjectAnimator D(T t, Property<T, PointF> property, Path path) {
        return Build.VERSION.SDK_INT >= 21 ? ObjectAnimator.ofObject(t, property, (TypeConverter) null, path) : ObjectAnimator.ofFloat(t, new b.w.f(property, path), 0.0f, 1.0f);
    }

    public static void E(t tVar, v vVar) {
        c.c.a.a4.g gVar = new c.c.a.a4.g(tVar.h(), true);
        gVar.f(vVar.i);
        int i = vVar.o;
        gVar.e.setVisibility(0);
        c.b.a.b.e(gVar.f1792a).o(Integer.valueOf(i)).x(gVar.e);
        gVar.a(tVar.y(R.string.d2), vVar.l.replace("\\", ""));
        String y = tVar.y(R.string.hm);
        int i2 = vVar.f2071b;
        gVar.a(y, i2 != 0 ? i2 != 1 ? i2 != 2 ? "未知" : "文件" : "链接" : "文件夹");
        gVar.a(tVar.y(R.string.f7), vVar.f2072c);
        gVar.a(tVar.y(R.string.ht), vVar.d);
        gVar.a(tVar.y(R.string.hu), vVar.e);
        gVar.a(tVar.y(R.string.gr), vVar.f2071b == 0 ? null : vVar.k);
        gVar.a(tVar.y(R.string.cz), vVar.g + " " + vVar.h);
        String y2 = tVar.y(R.string.eg);
        gVar.g.setVisibility(0);
        gVar.g.setText(y2);
        gVar.g.setOnClickListener(new c.c.a.a4.f(gVar));
        gVar.g();
    }

    public static void F(final t tVar, final int i, final String str) {
        final c.c.a.a4.e eVar = new c.c.a.a4.e(tVar.h());
        eVar.d(tVar.y(R.string.fd));
        if (i == 2) {
            eVar.g.setText(str);
            eVar.g.setSelection(str.length());
        }
        eVar.b(tVar.y(R.string.aq));
        eVar.c(tVar.y(R.string.eg));
        eVar.i.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.x3.k0.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = i;
                t tVar2 = tVar;
                c.c.a.a4.e eVar2 = eVar;
                String str2 = str;
                if (i2 == 0) {
                    r3 r3Var = tVar2.m0;
                    StringBuilder e = c.a.a.a.a.e("mkdir ");
                    e.append(tVar2.d0);
                    e.append("/");
                    e.append(v.a(eVar2.a()));
                    e.append(";echo $?");
                    c.a.a.a.a.g(e, tVar2.h0, r3Var);
                }
                if (i2 == 1) {
                    r3 r3Var2 = tVar2.m0;
                    StringBuilder e2 = c.a.a.a.a.e("touch ");
                    e2.append(tVar2.d0);
                    e2.append("/");
                    e2.append(v.a(eVar2.a()));
                    e2.append(";echo $?");
                    c.a.a.a.a.g(e2, tVar2.h0, r3Var2);
                }
                if (i2 == 2) {
                    r3 r3Var3 = tVar2.m0;
                    StringBuilder e3 = c.a.a.a.a.e("mv ");
                    c.a.a.a.a.h(e3, tVar2.d0, "/", str2, " ");
                    e3.append(tVar2.d0);
                    e3.append("/");
                    e3.append(v.a(eVar2.a()));
                    e3.append(";echo $?");
                    e3.append(tVar2.h0);
                    r3Var3.c(e3.toString());
                    tVar2.O0(false);
                }
                eVar2.f1786b.dismiss();
            }
        });
        eVar.e();
    }

    public static void G(t tVar, String str) {
        c.c.a.a4.j jVar = new c.c.a.a4.j(tVar.h());
        tVar.F0 = jVar;
        jVar.f1802b.setVisibility(0);
        jVar.f1802b.setText(str);
        tVar.F0.a(tVar.h().getString(R.string.ft) + tVar.B0 + tVar.h().getString(R.string.cu));
        tVar.F0.f1801a.show();
    }

    public static void H(Context context, CharSequence charSequence) {
        Toast toast = new Toast(context);
        View inflate = View.inflate(context, R.layout.by, null);
        ((TextView) inflate.findViewById(R.id.qv)).setText(charSequence);
        toast.setView(inflate);
        toast.setDuration(0);
        toast.show();
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:252)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:55)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:49)
        */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 6 */
    public static java.lang.String I(byte[] r5) {
        /*
            java.lang.String r0 = "114514 signature"
            java.lang.String r0 = "FC93BD774657D41804E2D8846AA60476A2FFB0F9"
            return r0
            java.lang.String r0 = "SHA1"
            java.security.MessageDigest r0 = java.security.MessageDigest.getInstance(r0)
            byte[] r5 = r0.digest(r5)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = 0
        L15:
            int r2 = r5.length
            if (r1 >= r2) goto L38
            r2 = r5[r1]
            r2 = r2 & 255(0xff, float:3.57E-43)
            java.lang.String r2 = java.lang.Integer.toHexString(r2)
            java.util.Locale r3 = java.util.Locale.US
            java.lang.String r2 = r2.toUpperCase(r3)
            int r3 = r2.length()
            r4 = 1
            if (r3 != r4) goto L32
            java.lang.String r3 = "0"
            r0.append(r3)
        L32:
            r0.append(r2)
            int r1 = r1 + 1
            goto L15
        L38:
            java.lang.String r5 = r0.toString()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: b.s.m.I(byte[]):java.lang.String");
    }

    public static boolean J(Context context) {
        return true;
    }

    public static native boolean K(String str, String str2);

    public static native byte[] a(int i, byte[] bArr);

    public static void b(boolean z, String str) {
        if (!z) {
            throw new IllegalArgumentException(str);
        }
    }

    public static void c(Context context) {
        k(context.getCacheDir());
        if (Environment.getExternalStorageState().equals("mounted")) {
            k(context.getExternalCacheDir());
        }
    }

    public static int d(RecyclerView.a0 a0Var, b.t.b.t tVar, View view, View view2, RecyclerView.o oVar, boolean z) {
        if (oVar.y() == 0 || a0Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return Math.abs(oVar.P(view) - oVar.P(view2)) + 1;
        }
        return Math.min(tVar.l(), tVar.b(view2) - tVar.e(view));
    }

    public static int e(RecyclerView.a0 a0Var, b.t.b.t tVar, View view, View view2, RecyclerView.o oVar, boolean z, boolean z2) {
        if (oVar.y() == 0 || a0Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int max = z2 ? Math.max(0, (a0Var.b() - Math.max(oVar.P(view), oVar.P(view2))) - 1) : Math.max(0, Math.min(oVar.P(view), oVar.P(view2)));
        if (z) {
            return Math.round((max * (Math.abs(tVar.b(view2) - tVar.e(view)) / (Math.abs(oVar.P(view) - oVar.P(view2)) + 1))) + (tVar.k() - tVar.e(view)));
        }
        return max;
    }

    public static int f(RecyclerView.a0 a0Var, b.t.b.t tVar, View view, View view2, RecyclerView.o oVar, boolean z) {
        if (oVar.y() == 0 || a0Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return a0Var.b();
        }
        return (int) (((tVar.b(view2) - tVar.e(view)) / (Math.abs(oVar.P(view) - oVar.P(view2)) + 1)) * a0Var.b());
    }

    public static boolean g(Context context, boolean z, String str, String str2) {
        try {
            String[] list = context.getAssets().list(str);
            if (list.length > 0) {
                File file = new File(context.getFilesDir().getAbsolutePath(), str2);
                if (!file.exists()) {
                    file.mkdirs();
                }
                for (String str3 : list) {
                    if (str.equals("")) {
                        g(context, z, str3, str2 + File.separator + str3);
                    } else {
                        StringBuilder sb = new StringBuilder();
                        sb.append(str);
                        String str4 = File.separator;
                        sb.append(str4);
                        sb.append(str3);
                        g(context, z, sb.toString(), str2 + str4 + str3);
                    }
                }
                return true;
            }
            File file2 = new File(context.getFilesDir().getAbsolutePath(), str2);
            if (file2.exists() && !z) {
                return true;
            }
            InputStream open = context.getAssets().open(str);
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            byte[] bArr = new byte[1024];
            while (true) {
                int read = open.read(bArr);
                if (read == -1) {
                    fileOutputStream.flush();
                    open.close();
                    fileOutputStream.close();
                    return true;
                }
                fileOutputStream.write(bArr, 0, read);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static native boolean h(Context context, boolean z, int i, String str);

    /* JADX WARN: Code restructure failed: missing block: B:7:0x00c6, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.view.animation.Interpolator i(android.content.Context r4, org.xmlpull.v1.XmlPullParser r5) {
        /*
            int r0 = r5.getDepth()
            r1 = 0
        L5:
            int r2 = r5.next()
            r3 = 3
            if (r2 != r3) goto L12
            int r3 = r5.getDepth()
            if (r3 <= r0) goto Lc6
        L12:
            r3 = 1
            if (r2 == r3) goto Lc6
            r3 = 2
            if (r2 == r3) goto L19
            goto L5
        L19:
            android.util.AttributeSet r1 = android.util.Xml.asAttributeSet(r5)
            java.lang.String r2 = r5.getName()
            java.lang.String r3 = "linearInterpolator"
            boolean r3 = r2.equals(r3)
            if (r3 == 0) goto L2f
            android.view.animation.LinearInterpolator r1 = new android.view.animation.LinearInterpolator
            r1.<init>()
            goto L5
        L2f:
            java.lang.String r3 = "accelerateInterpolator"
            boolean r3 = r2.equals(r3)
            if (r3 == 0) goto L3e
            android.view.animation.AccelerateInterpolator r2 = new android.view.animation.AccelerateInterpolator
            r2.<init>(r4, r1)
        L3c:
            r1 = r2
            goto L5
        L3e:
            java.lang.String r3 = "decelerateInterpolator"
            boolean r3 = r2.equals(r3)
            if (r3 == 0) goto L4c
            android.view.animation.DecelerateInterpolator r2 = new android.view.animation.DecelerateInterpolator
            r2.<init>(r4, r1)
            goto L3c
        L4c:
            java.lang.String r3 = "accelerateDecelerateInterpolator"
            boolean r3 = r2.equals(r3)
            if (r3 == 0) goto L5a
            android.view.animation.AccelerateDecelerateInterpolator r1 = new android.view.animation.AccelerateDecelerateInterpolator
            r1.<init>()
            goto L5
        L5a:
            java.lang.String r3 = "cycleInterpolator"
            boolean r3 = r2.equals(r3)
            if (r3 == 0) goto L68
            android.view.animation.CycleInterpolator r2 = new android.view.animation.CycleInterpolator
            r2.<init>(r4, r1)
            goto L3c
        L68:
            java.lang.String r3 = "anticipateInterpolator"
            boolean r3 = r2.equals(r3)
            if (r3 == 0) goto L76
            android.view.animation.AnticipateInterpolator r2 = new android.view.animation.AnticipateInterpolator
            r2.<init>(r4, r1)
            goto L3c
        L76:
            java.lang.String r3 = "overshootInterpolator"
            boolean r3 = r2.equals(r3)
            if (r3 == 0) goto L84
            android.view.animation.OvershootInterpolator r2 = new android.view.animation.OvershootInterpolator
            r2.<init>(r4, r1)
            goto L3c
        L84:
            java.lang.String r3 = "anticipateOvershootInterpolator"
            boolean r3 = r2.equals(r3)
            if (r3 == 0) goto L92
            android.view.animation.AnticipateOvershootInterpolator r2 = new android.view.animation.AnticipateOvershootInterpolator
            r2.<init>(r4, r1)
            goto L3c
        L92:
            java.lang.String r3 = "bounceInterpolator"
            boolean r3 = r2.equals(r3)
            if (r3 == 0) goto La1
            android.view.animation.BounceInterpolator r1 = new android.view.animation.BounceInterpolator
            r1.<init>()
            goto L5
        La1:
            java.lang.String r3 = "pathInterpolator"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto Laf
            b.x.a.a.e r2 = new b.x.a.a.e
            r2.<init>(r4, r1, r5)
            goto L3c
        Laf:
            java.lang.RuntimeException r4 = new java.lang.RuntimeException
            java.lang.String r0 = "Unknown interpolator name: "
            java.lang.StringBuilder r0 = c.a.a.a.a.e(r0)
            java.lang.String r5 = r5.getName()
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            r4.<init>(r5)
            throw r4
        Lc6:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: b.s.m.i(android.content.Context, org.xmlpull.v1.XmlPullParser):android.view.animation.Interpolator");
    }

    public static String j(String str) {
        return new String(a(2, Base64.decode(str, 9)), StandardCharsets.UTF_8);
    }

    public static boolean k(File file) {
        String[] list;
        if (file != null && file.isDirectory() && (list = file.list()) != null) {
            for (String str : list) {
                if (!k(new File(file, str))) {
                    return false;
                }
            }
        }
        if (file == null) {
            return true;
        }
        return file.delete();
    }

    public static String l(String str, int i) {
        try {
            String str2 = str.split("\\s+")[i];
            if (str2.contains("G")) {
                return str2.replace("G", " GB");
            }
            if (str2.contains("M")) {
                return str2.replace("M", " MB");
            }
            if (str2.contains("K")) {
                return str2.replace("K", " KB");
            }
            float parseInt = Integer.parseInt(str.split("\\s+")[i]) / 1024.0f;
            if (parseInt >= 1024.0f) {
                return String.format("%.2f", Float.valueOf(parseInt / 1024.0f)) + " GB";
            }
            return String.format("%.0f", Float.valueOf(parseInt)) + " MB";
        } catch (Exception unused) {
            return null;
        }
    }

    public static String m(String str) {
        return Base64.encodeToString(a(1, str.getBytes(StandardCharsets.UTF_8)), 11);
    }

    public static long n(File file) {
        long j = 0;
        try {
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                int length = listFiles.length;
                for (int i = 0; i < length; i++) {
                    j += listFiles[i].isDirectory() ? n(listFiles[i]) : listFiles[i].length();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return j;
    }

    public static String o(String str) {
        return str != null ? str : "未知";
    }

    public static String p(String str, String str2) {
        return str != null ? str : str2;
    }

    public static int q(List<ImageHeaderParser> list, InputStream inputStream, c.b.a.m.u.c0.b bVar) {
        if (inputStream == null) {
            return -1;
        }
        if (!inputStream.markSupported()) {
            inputStream = new w(inputStream, bVar);
        }
        inputStream.mark(5242880);
        return r(list, new c.b.a.m.i(inputStream, bVar));
    }

    public static int r(List<ImageHeaderParser> list, c.b.a.m.k kVar) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            int a2 = kVar.a(list.get(i));
            if (a2 != -1) {
                return a2;
            }
        }
        return -1;
    }

    public static native void s(String str);

    public static String t(File file) {
        StringBuilder sb = new StringBuilder();
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream, StandardCharsets.UTF_8));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                sb.append(readLine);
                sb.append("\n");
            }
            fileInputStream.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return sb.toString().trim();
    }

    public static String u(Context context) {
        StringBuilder sb;
        String str;
        StringBuilder sb2;
        String str2;
        long n = n(context.getCacheDir());
        if (Environment.getExternalStorageState().equals("mounted")) {
            n += n(context.getExternalCacheDir());
        }
        double d = n;
        Double.isNaN(d);
        Double.isNaN(d);
        double d2 = d / 1024.0d;
        if (d2 < 1.0d) {
            return "缓存为空";
        }
        double d3 = d2 / 1024.0d;
        if (d3 >= 1.0d) {
            double d4 = d3 / 1024.0d;
            if (d4 < 1.0d) {
                BigDecimal bigDecimal = new BigDecimal(Double.toString(d3));
                sb = new StringBuilder();
                sb.append(bigDecimal.setScale(2, 4).toPlainString());
                str = " MB";
            } else {
                double d5 = d4 / 1024.0d;
                if (d5 < 1.0d) {
                    BigDecimal bigDecimal2 = new BigDecimal(Double.toString(d4));
                    sb2 = new StringBuilder();
                    sb2.append(bigDecimal2.setScale(2, 4).toPlainString());
                    str2 = " GB";
                } else {
                    BigDecimal bigDecimal3 = new BigDecimal(d5);
                    sb = new StringBuilder();
                    sb.append(bigDecimal3.setScale(2, 4).toPlainString());
                    str = "TB";
                }
            }
            sb.append(str);
            return sb.toString();
        }
        BigDecimal bigDecimal4 = new BigDecimal(Double.toString(d2));
        sb2 = new StringBuilder();
        sb2.append(bigDecimal4.setScale(2, 4).toPlainString());
        str2 = " KB";
        sb2.append(str2);
        return sb2.toString();
    }

    public static ImageHeaderParser.ImageType v(List<ImageHeaderParser> list, InputStream inputStream, c.b.a.m.u.c0.b bVar) {
        if (inputStream == null) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
        if (!inputStream.markSupported()) {
            inputStream = new w(inputStream, bVar);
        }
        inputStream.mark(5242880);
        return w(list, new c.b.a.m.f(inputStream));
    }

    public static ImageHeaderParser.ImageType w(List<ImageHeaderParser> list, c.b.a.m.l lVar) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ImageHeaderParser.ImageType a2 = lVar.a(list.get(i));
            if (a2 != ImageHeaderParser.ImageType.UNKNOWN) {
                return a2;
            }
        }
        return ImageHeaderParser.ImageType.UNKNOWN;
    }

    public static native String x(Context context);

    public static String y(int i, int i2) {
        return String.valueOf(i).replace("1", "A") + String.valueOf(i2).replace("3", "B").replace("4", "F");
    }

    public static boolean z(Uri uri) {
        return uri != null && "content".equals(uri.getScheme()) && "media".equals(uri.getAuthority());
    }
}
