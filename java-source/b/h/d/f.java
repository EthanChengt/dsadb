package b.h.d;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import b.h.g.e;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class f extends d {
    public final Class g;
    public final Constructor h;
    public final Method i;
    public final Method j;
    public final Method k;
    public final Method l;
    public final Method m;

    public f() {
        Method method;
        Method method2;
        Constructor<?> constructor;
        Method method3;
        Method method4;
        Method method5;
        Class<?> cls = null;
        try {
            Class<?> cls2 = Class.forName("android.graphics.FontFamily");
            constructor = cls2.getConstructor(new Class[0]);
            method3 = p(cls2);
            method4 = q(cls2);
            method5 = cls2.getMethod("freeze", new Class[0]);
            method2 = cls2.getMethod("abortCreation", new Class[0]);
            method = r(cls2);
            cls = cls2;
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            StringBuilder e2 = c.a.a.a.a.e("Unable to collect necessary methods for class ");
            e2.append(e.getClass().getName());
            Log.e("TypefaceCompatApi26Impl", e2.toString(), e);
            method = null;
            method2 = null;
            constructor = null;
            method3 = null;
            method4 = null;
            method5 = null;
        }
        this.g = cls;
        this.h = constructor;
        this.i = method3;
        this.j = method4;
        this.k = method5;
        this.l = method2;
        this.m = method;
    }

    private Object o() {
        try {
            return this.h.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    @Override // b.h.d.d, b.h.d.j
    public Typeface a(Context context, b.h.c.b.c cVar, Resources resources, int i) {
        if (!n()) {
            return super.a(context, cVar, resources, i);
        }
        Object o = o();
        if (o == null) {
            return null;
        }
        for (b.h.c.b.d dVar : cVar.f738a) {
            if (!k(context, o, dVar.f739a, dVar.e, dVar.f740b, dVar.f741c ? 1 : 0, FontVariationAxis.fromFontVariationSettings(dVar.d))) {
                j(o);
                return null;
            }
        }
        if (m(o)) {
            return l(o);
        }
        return null;
    }

    @Override // b.h.d.d, b.h.d.j
    public Typeface b(Context context, CancellationSignal cancellationSignal, e.c[] cVarArr, int i) {
        Typeface l;
        boolean z;
        if (cVarArr.length < 1) {
            return null;
        }
        if (n()) {
            b.e.f<String, Typeface> fVar = b.h.g.e.f777a;
            HashMap hashMap = new HashMap();
            for (e.c cVar : cVarArr) {
                if (cVar.e == 0) {
                    Uri uri = cVar.f782a;
                    if (!hashMap.containsKey(uri)) {
                        hashMap.put(uri, b.h.b.f.E(context, cancellationSignal, uri));
                    }
                }
            }
            Map unmodifiableMap = Collections.unmodifiableMap(hashMap);
            Object o = o();
            if (o == null) {
                return null;
            }
            boolean z2 = false;
            for (e.c cVar2 : cVarArr) {
                ByteBuffer byteBuffer = (ByteBuffer) unmodifiableMap.get(cVar2.f782a);
                if (byteBuffer != null) {
                    try {
                        z = ((Boolean) this.j.invoke(o, byteBuffer, Integer.valueOf(cVar2.f783b), null, Integer.valueOf(cVar2.f784c), Integer.valueOf(cVar2.d ? 1 : 0))).booleanValue();
                    } catch (IllegalAccessException | InvocationTargetException unused) {
                        z = false;
                    }
                    if (!z) {
                        j(o);
                        return null;
                    }
                    z2 = true;
                }
            }
            if (!z2) {
                j(o);
                return null;
            }
            if (m(o) && (l = l(o)) != null) {
                return Typeface.create(l, i);
            }
            return null;
        }
        e.c cVar3 = (e.c) j.e(cVarArr, i, new h(this));
        try {
            ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(cVar3.f782a, "r", cancellationSignal);
            if (openFileDescriptor == null) {
                if (openFileDescriptor != null) {
                    openFileDescriptor.close();
                }
                return null;
            }
            try {
                Typeface build = new Typeface.Builder(openFileDescriptor.getFileDescriptor()).setWeight(cVar3.f784c).setItalic(cVar3.d).build();
                openFileDescriptor.close();
                return build;
            } finally {
            }
        } catch (IOException unused2) {
            return null;
        }
    }

    @Override // b.h.d.j
    public Typeface d(Context context, Resources resources, int i, String str, int i2) {
        if (!n()) {
            return super.d(context, resources, i, str, i2);
        }
        Object o = o();
        if (o == null) {
            return null;
        }
        if (!k(context, o, str, 0, -1, -1, null)) {
            j(o);
            return null;
        }
        if (m(o)) {
            return l(o);
        }
        return null;
    }

    public final void j(Object obj) {
        try {
            this.l.invoke(obj, new Object[0]);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    public final boolean k(Context context, Object obj, String str, int i, int i2, int i3, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.i.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public Typeface l(Object obj) {
        try {
            Object newInstance = Array.newInstance((Class<?>) this.g, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) this.m.invoke(null, newInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public final boolean m(Object obj) {
        try {
            return ((Boolean) this.k.invoke(obj, new Object[0])).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public final boolean n() {
        if (this.i == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        return this.i != null;
    }

    public Method p(Class cls) {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls2, Boolean.TYPE, cls2, cls2, cls2, FontVariationAxis[].class);
    }

    public Method q(Class cls) {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromBuffer", ByteBuffer.class, cls2, FontVariationAxis[].class, cls2, cls2);
    }

    public Method r(Class cls) {
        Class cls2 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", Array.newInstance((Class<?>) cls, 1).getClass(), cls2, cls2);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }
}
