package c.b.a;

import android.content.ComponentCallbacks2;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Log;
import c.b.a.c;
import c.b.a.e;
import c.b.a.m.q;
import c.b.a.m.t.k;
import c.b.a.m.u.d0.j;
import c.b.a.m.u.e0.a;
import c.b.a.m.u.l;
import c.b.a.m.v.a;
import c.b.a.m.v.b;
import c.b.a.m.v.d;
import c.b.a.m.v.e;
import c.b.a.m.v.f;
import c.b.a.m.v.k;
import c.b.a.m.v.s;
import c.b.a.m.v.u;
import c.b.a.m.v.v;
import c.b.a.m.v.w;
import c.b.a.m.v.x;
import c.b.a.m.v.y.a;
import c.b.a.m.v.y.b;
import c.b.a.m.v.y.c;
import c.b.a.m.v.y.d;
import c.b.a.m.v.y.e;
import c.b.a.m.w.c.a0;
import c.b.a.m.w.c.b0;
import c.b.a.m.w.c.k;
import c.b.a.m.w.c.m;
import c.b.a.m.w.c.t;
import c.b.a.m.w.c.v;
import c.b.a.m.w.c.x;
import c.b.a.m.w.c.y;
import c.b.a.m.w.d.a;
import c.b.a.n.p;
import com.bumptech.glide.GeneratedAppGlideModule;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import java.io.File;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class b implements ComponentCallbacks2 {
    public static volatile b j;
    public static volatile boolean k;

    /* renamed from: b, reason: collision with root package name */
    public final c.b.a.m.u.c0.d f1252b;

    /* renamed from: c, reason: collision with root package name */
    public final c.b.a.m.u.d0.i f1253c;
    public final d d;
    public final g e;
    public final c.b.a.m.u.c0.b f;
    public final p g;
    public final c.b.a.n.d h;
    public final List<i> i = new ArrayList();

    public interface a {
    }

    public b(Context context, l lVar, c.b.a.m.u.d0.i iVar, c.b.a.m.u.c0.d dVar, c.b.a.m.u.c0.b bVar, p pVar, c.b.a.n.d dVar2, int i, a aVar, Map<Class<?>, j<?, ?>> map, List<c.b.a.q.e<Object>> list, e eVar) {
        q gVar;
        q yVar;
        c.b.a.m.w.e.d dVar3;
        this.f1252b = dVar;
        this.f = bVar;
        this.f1253c = iVar;
        this.g = pVar;
        this.h = dVar2;
        Resources resources = context.getResources();
        g gVar2 = new g();
        this.e = gVar2;
        k kVar = new k();
        c.b.a.p.b bVar2 = gVar2.g;
        synchronized (bVar2) {
            bVar2.f1694a.add(kVar);
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 27) {
            c.b.a.m.w.c.p pVar2 = new c.b.a.m.w.c.p();
            c.b.a.p.b bVar3 = gVar2.g;
            synchronized (bVar3) {
                bVar3.f1694a.add(pVar2);
            }
        }
        List<ImageHeaderParser> e = gVar2.e();
        c.b.a.m.w.g.a aVar2 = new c.b.a.m.w.g.a(context, e, dVar, bVar);
        b0 b0Var = new b0(dVar, new b0.g());
        m mVar = new m(gVar2.e(), resources.getDisplayMetrics(), dVar, bVar);
        if (!eVar.f1260a.containsKey(c.b.class) || i2 < 28) {
            gVar = new c.b.a.m.w.c.g(mVar);
            yVar = new y(mVar, bVar);
        } else {
            yVar = new t();
            gVar = new c.b.a.m.w.c.h();
        }
        c.b.a.m.w.e.d dVar4 = new c.b.a.m.w.e.d(context);
        s.c cVar = new s.c(resources);
        s.d dVar5 = new s.d(resources);
        s.b bVar4 = new s.b(resources);
        s.a aVar3 = new s.a(resources);
        c.b.a.m.w.c.c cVar2 = new c.b.a.m.w.c.c(bVar);
        c.b.a.m.w.h.a aVar4 = new c.b.a.m.w.h.a();
        c.b.a.m.w.h.d dVar6 = new c.b.a.m.w.h.d();
        ContentResolver contentResolver = context.getContentResolver();
        gVar2.a(ByteBuffer.class, new c.b.a.m.v.c());
        gVar2.a(InputStream.class, new c.b.a.m.v.t(bVar));
        gVar2.d("Bitmap", ByteBuffer.class, Bitmap.class, gVar);
        gVar2.d("Bitmap", InputStream.class, Bitmap.class, yVar);
        if (ParcelFileDescriptorRewinder.c()) {
            dVar3 = dVar4;
            gVar2.d("Bitmap", ParcelFileDescriptor.class, Bitmap.class, new v(mVar));
        } else {
            dVar3 = dVar4;
        }
        gVar2.d("Bitmap", ParcelFileDescriptor.class, Bitmap.class, b0Var);
        gVar2.d("Bitmap", AssetFileDescriptor.class, Bitmap.class, new b0(dVar, new b0.c(null)));
        v.a<?> aVar5 = v.a.f1546a;
        gVar2.c(Bitmap.class, Bitmap.class, aVar5);
        gVar2.d("Bitmap", Bitmap.class, Bitmap.class, new a0());
        gVar2.b(Bitmap.class, cVar2);
        gVar2.d("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new c.b.a.m.w.c.a(resources, gVar));
        gVar2.d("BitmapDrawable", InputStream.class, BitmapDrawable.class, new c.b.a.m.w.c.a(resources, yVar));
        gVar2.d("BitmapDrawable", ParcelFileDescriptor.class, BitmapDrawable.class, new c.b.a.m.w.c.a(resources, b0Var));
        gVar2.b(BitmapDrawable.class, new c.b.a.m.w.c.b(dVar, cVar2));
        gVar2.d("Gif", InputStream.class, c.b.a.m.w.g.c.class, new c.b.a.m.w.g.j(e, aVar2, bVar));
        gVar2.d("Gif", ByteBuffer.class, c.b.a.m.w.g.c.class, aVar2);
        gVar2.b(c.b.a.m.w.g.c.class, new c.b.a.m.w.g.d());
        gVar2.c(c.b.a.l.a.class, c.b.a.l.a.class, aVar5);
        gVar2.d("Bitmap", c.b.a.l.a.class, Bitmap.class, new c.b.a.m.w.g.h(dVar));
        c.b.a.m.w.e.d dVar7 = dVar3;
        gVar2.d("legacy_append", Uri.class, Drawable.class, dVar7);
        gVar2.d("legacy_append", Uri.class, Bitmap.class, new x(dVar7, dVar));
        gVar2.g(new a.C0067a());
        gVar2.c(File.class, ByteBuffer.class, new d.b());
        gVar2.c(File.class, InputStream.class, new f.e());
        gVar2.d("legacy_append", File.class, File.class, new c.b.a.m.w.f.a());
        gVar2.c(File.class, ParcelFileDescriptor.class, new f.b());
        gVar2.c(File.class, File.class, aVar5);
        gVar2.g(new k.a(bVar));
        if (ParcelFileDescriptorRewinder.c()) {
            gVar2.g(new ParcelFileDescriptorRewinder.a());
        }
        Class cls = Integer.TYPE;
        gVar2.c(cls, InputStream.class, cVar);
        gVar2.c(cls, ParcelFileDescriptor.class, bVar4);
        gVar2.c(Integer.class, InputStream.class, cVar);
        gVar2.c(Integer.class, ParcelFileDescriptor.class, bVar4);
        gVar2.c(Integer.class, Uri.class, dVar5);
        gVar2.c(cls, AssetFileDescriptor.class, aVar3);
        gVar2.c(Integer.class, AssetFileDescriptor.class, aVar3);
        gVar2.c(cls, Uri.class, dVar5);
        gVar2.c(String.class, InputStream.class, new e.c());
        gVar2.c(Uri.class, InputStream.class, new e.c());
        gVar2.c(String.class, InputStream.class, new u.c());
        gVar2.c(String.class, ParcelFileDescriptor.class, new u.b());
        gVar2.c(String.class, AssetFileDescriptor.class, new u.a());
        gVar2.c(Uri.class, InputStream.class, new a.c(context.getAssets()));
        gVar2.c(Uri.class, ParcelFileDescriptor.class, new a.b(context.getAssets()));
        gVar2.c(Uri.class, InputStream.class, new b.a(context));
        gVar2.c(Uri.class, InputStream.class, new c.a(context));
        if (i2 >= 29) {
            gVar2.c(Uri.class, InputStream.class, new d.c(context));
            gVar2.c(Uri.class, ParcelFileDescriptor.class, new d.b(context));
        }
        gVar2.c(Uri.class, InputStream.class, new w.d(contentResolver));
        gVar2.c(Uri.class, ParcelFileDescriptor.class, new w.b(contentResolver));
        gVar2.c(Uri.class, AssetFileDescriptor.class, new w.a(contentResolver));
        gVar2.c(Uri.class, InputStream.class, new x.a());
        gVar2.c(URL.class, InputStream.class, new e.a());
        gVar2.c(Uri.class, File.class, new k.a(context));
        gVar2.c(c.b.a.m.v.g.class, InputStream.class, new a.C0063a());
        gVar2.c(byte[].class, ByteBuffer.class, new b.a());
        gVar2.c(byte[].class, InputStream.class, new b.d());
        gVar2.c(Uri.class, Uri.class, aVar5);
        gVar2.c(Drawable.class, Drawable.class, aVar5);
        gVar2.d("legacy_append", Drawable.class, Drawable.class, new c.b.a.m.w.e.e());
        gVar2.h(Bitmap.class, BitmapDrawable.class, new c.b.a.m.w.h.b(resources));
        gVar2.h(Bitmap.class, byte[].class, aVar4);
        gVar2.h(Drawable.class, byte[].class, new c.b.a.m.w.h.c(dVar, aVar4, dVar6));
        gVar2.h(c.b.a.m.w.g.c.class, byte[].class, dVar6);
        if (i2 >= 23) {
            b0 b0Var2 = new b0(dVar, new b0.d());
            gVar2.d("legacy_append", ByteBuffer.class, Bitmap.class, b0Var2);
            gVar2.d("legacy_append", ByteBuffer.class, BitmapDrawable.class, new c.b.a.m.w.c.a(resources, b0Var2));
        }
        this.d = new d(context, bVar, gVar2, new c.b.a.q.j.f(), aVar, map, list, lVar, eVar, i);
    }

    public static void a(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        if (k) {
            throw new IllegalStateException("You cannot call Glide.get() in registerComponents(), use the provided Glide instance instead");
        }
        k = true;
        c cVar = new c();
        Context applicationContext = context.getApplicationContext();
        Collections.emptyList();
        if (Log.isLoggable("ManifestParser", 3)) {
            Log.d("ManifestParser", "Loading Glide modules");
        }
        ArrayList arrayList = new ArrayList();
        try {
            ApplicationInfo applicationInfo = applicationContext.getPackageManager().getApplicationInfo(applicationContext.getPackageName(), 128);
            if (applicationInfo.metaData != null) {
                if (Log.isLoggable("ManifestParser", 2)) {
                    Log.v("ManifestParser", "Got app info metadata: " + applicationInfo.metaData);
                }
                for (String str : applicationInfo.metaData.keySet()) {
                    if ("GlideModule".equals(applicationInfo.metaData.get(str))) {
                        arrayList.add(c.b.a.o.e.a(str));
                        if (Log.isLoggable("ManifestParser", 3)) {
                            Log.d("ManifestParser", "Loaded Glide module: " + str);
                        }
                    }
                }
                if (Log.isLoggable("ManifestParser", 3)) {
                    Log.d("ManifestParser", "Finished loading Glide modules");
                }
            } else if (Log.isLoggable("ManifestParser", 3)) {
                Log.d("ManifestParser", "Got null app info metadata");
            }
            if (generatedAppGlideModule != null && !generatedAppGlideModule.c().isEmpty()) {
                Set<Class<?>> c2 = generatedAppGlideModule.c();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    c.b.a.o.c cVar2 = (c.b.a.o.c) it.next();
                    if (c2.contains(cVar2.getClass())) {
                        if (Log.isLoggable("Glide", 3)) {
                            Log.d("Glide", "AppGlideModule excludes manifest GlideModule: " + cVar2);
                        }
                        it.remove();
                    }
                }
            }
            if (Log.isLoggable("Glide", 3)) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    c.b.a.o.c cVar3 = (c.b.a.o.c) it2.next();
                    StringBuilder e = c.a.a.a.a.e("Discovered GlideModule from manifest: ");
                    e.append(cVar3.getClass());
                    Log.d("Glide", e.toString());
                }
            }
            cVar.n = null;
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                ((c.b.a.o.c) it3.next()).b(applicationContext, cVar);
            }
            a.b bVar = a.b.f1414b;
            if (cVar.g == null) {
                int a2 = c.b.a.m.u.e0.a.a();
                if (TextUtils.isEmpty("source")) {
                    throw new IllegalArgumentException(c.a.a.a.a.o("Name must be non-null and non-empty, but given: ", "source"));
                }
                cVar.g = new c.b.a.m.u.e0.a(new ThreadPoolExecutor(a2, a2, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new a.ThreadFactoryC0055a("source", bVar, false)));
            }
            if (cVar.h == null) {
                int i = c.b.a.m.u.e0.a.f1407c;
                if (TextUtils.isEmpty("disk-cache")) {
                    throw new IllegalArgumentException(c.a.a.a.a.o("Name must be non-null and non-empty, but given: ", "disk-cache"));
                }
                cVar.h = new c.b.a.m.u.e0.a(new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new a.ThreadFactoryC0055a("disk-cache", bVar, true)));
            }
            if (cVar.o == null) {
                int i2 = c.b.a.m.u.e0.a.a() >= 4 ? 2 : 1;
                if (TextUtils.isEmpty("animation")) {
                    throw new IllegalArgumentException(c.a.a.a.a.o("Name must be non-null and non-empty, but given: ", "animation"));
                }
                cVar.o = new c.b.a.m.u.e0.a(new ThreadPoolExecutor(i2, i2, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new a.ThreadFactoryC0055a("animation", bVar, true)));
            }
            if (cVar.j == null) {
                cVar.j = new c.b.a.m.u.d0.j(new j.a(applicationContext));
            }
            if (cVar.k == null) {
                cVar.k = new c.b.a.n.f();
            }
            if (cVar.d == null) {
                int i3 = cVar.j.f1393a;
                if (i3 > 0) {
                    cVar.d = new c.b.a.m.u.c0.j(i3);
                } else {
                    cVar.d = new c.b.a.m.u.c0.e();
                }
            }
            if (cVar.e == null) {
                cVar.e = new c.b.a.m.u.c0.i(cVar.j.d);
            }
            if (cVar.f == null) {
                cVar.f = new c.b.a.m.u.d0.h(cVar.j.f1394b);
            }
            if (cVar.i == null) {
                cVar.i = new c.b.a.m.u.d0.g(applicationContext);
            }
            if (cVar.f1256c == null) {
                cVar.f1256c = new l(cVar.f, cVar.i, cVar.h, cVar.g, new c.b.a.m.u.e0.a(new ThreadPoolExecutor(0, Integer.MAX_VALUE, c.b.a.m.u.e0.a.f1406b, TimeUnit.MILLISECONDS, new SynchronousQueue(), new a.ThreadFactoryC0055a("source-unlimited", bVar, false))), cVar.o, false);
            }
            List<c.b.a.q.e<Object>> list = cVar.p;
            cVar.p = list == null ? Collections.emptyList() : Collections.unmodifiableList(list);
            e.a aVar = cVar.f1255b;
            Objects.requireNonNull(aVar);
            e eVar = new e(aVar);
            b bVar2 = new b(applicationContext, cVar.f1256c, cVar.f, cVar.d, cVar.e, new p(cVar.n, eVar), cVar.k, cVar.l, cVar.m, cVar.f1254a, cVar.p, eVar);
            Iterator it4 = arrayList.iterator();
            while (it4.hasNext()) {
                c.b.a.o.c cVar4 = (c.b.a.o.c) it4.next();
                try {
                    cVar4.a(applicationContext, bVar2, bVar2.e);
                } catch (AbstractMethodError e2) {
                    StringBuilder e3 = c.a.a.a.a.e("Attempting to register a Glide v3 module. If you see this, you or one of your dependencies may be including Glide v3 even though you're using Glide v4. You'll need to find and remove (or update) the offending dependency. The v3 module name is: ");
                    e3.append(cVar4.getClass().getName());
                    throw new IllegalStateException(e3.toString(), e2);
                }
            }
            applicationContext.registerComponentCallbacks(bVar2);
            j = bVar2;
            k = false;
        } catch (PackageManager.NameNotFoundException e4) {
            throw new RuntimeException("Unable to find metadata to parse GlideModules", e4);
        }
    }

    public static b b(Context context) {
        if (j == null) {
            GeneratedAppGlideModule generatedAppGlideModule = null;
            try {
                generatedAppGlideModule = (GeneratedAppGlideModule) Class.forName("com.bumptech.glide.GeneratedAppGlideModuleImpl").getDeclaredConstructor(Context.class).newInstance(context.getApplicationContext().getApplicationContext());
            } catch (ClassNotFoundException unused) {
                if (Log.isLoggable("Glide", 5)) {
                    Log.w("Glide", "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored");
                }
            } catch (IllegalAccessException e) {
                d(e);
                throw null;
            } catch (InstantiationException e2) {
                d(e2);
                throw null;
            } catch (NoSuchMethodException e3) {
                d(e3);
                throw null;
            } catch (InvocationTargetException e4) {
                d(e4);
                throw null;
            }
            synchronized (b.class) {
                if (j == null) {
                    a(context, generatedAppGlideModule);
                }
            }
        }
        return j;
    }

    public static p c(Context context) {
        Objects.requireNonNull(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return b(context).g;
    }

    public static void d(Exception exc) {
        throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", exc);
    }

    public static i e(Context context) {
        Objects.requireNonNull(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return b(context).g.b(context);
    }

    public static i f(b.m.b.e eVar) {
        Objects.requireNonNull(eVar, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return b(eVar).g.c(eVar);
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        c.b.a.s.j.a();
        ((c.b.a.s.g) this.f1253c).e(0L);
        this.f1252b.b();
        this.f.b();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        long j2;
        c.b.a.s.j.a();
        synchronized (this.i) {
            Iterator<i> it = this.i.iterator();
            while (it.hasNext()) {
                Objects.requireNonNull(it.next());
            }
        }
        c.b.a.m.u.d0.h hVar = (c.b.a.m.u.d0.h) this.f1253c;
        Objects.requireNonNull(hVar);
        if (i >= 40) {
            hVar.e(0L);
        } else if (i >= 20 || i == 15) {
            synchronized (hVar) {
                j2 = hVar.f1753b;
            }
            hVar.e(j2 / 2);
        }
        this.f1252b.a(i);
        this.f.a(i);
    }
}
