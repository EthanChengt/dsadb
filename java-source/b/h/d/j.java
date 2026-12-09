package b.h.d;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.util.Log;
import b.h.g.e;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    public ConcurrentHashMap<Long, b.h.c.b.c> f759a = new ConcurrentHashMap<>();

    public interface a<T> {
        int a(T t);

        boolean b(T t);
    }

    public static <T> T e(T[] tArr, int i, a<T> aVar) {
        int i2 = (i & 1) == 0 ? 400 : 700;
        boolean z = (i & 2) != 0;
        T t = null;
        int i3 = Integer.MAX_VALUE;
        for (T t2 : tArr) {
            int abs = (Math.abs(aVar.a(t2) - i2) * 2) + (aVar.b(t2) == z ? 0 : 1);
            if (t == null || i3 > abs) {
                t = t2;
                i3 = abs;
            }
        }
        return t;
    }

    public static long f(Typeface typeface) {
        if (typeface == null) {
            return 0L;
        }
        try {
            Field declaredField = Typeface.class.getDeclaredField("native_instance");
            declaredField.setAccessible(true);
            return ((Number) declaredField.get(typeface)).longValue();
        } catch (IllegalAccessException e) {
            Log.e("TypefaceCompatBaseImpl", "Could not retrieve font from family.", e);
            return 0L;
        } catch (NoSuchFieldException e2) {
            Log.e("TypefaceCompatBaseImpl", "Could not retrieve font from family.", e2);
            return 0L;
        }
    }

    public Typeface a(Context context, b.h.c.b.c cVar, Resources resources, int i) {
        b.h.c.b.d dVar = (b.h.c.b.d) e(cVar.f738a, i, new i(this));
        if (dVar == null) {
            return null;
        }
        Typeface b2 = c.b(context, resources, dVar.f, dVar.f739a, i);
        long f = f(b2);
        if (f != 0) {
            this.f759a.put(Long.valueOf(f), cVar);
        }
        return b2;
    }

    public Typeface b(Context context, CancellationSignal cancellationSignal, e.c[] cVarArr, int i) {
        InputStream inputStream;
        InputStream inputStream2 = null;
        if (cVarArr.length < 1) {
            return null;
        }
        try {
            inputStream = context.getContentResolver().openInputStream(((e.c) e(cVarArr, i, new h(this))).f782a);
            try {
                Typeface c2 = c(context, inputStream);
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException unused) {
                    }
                }
                return c2;
            } catch (IOException unused2) {
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException unused3) {
                    }
                }
                return null;
            } catch (Throwable th) {
                th = th;
                inputStream2 = inputStream;
                if (inputStream2 != null) {
                    try {
                        inputStream2.close();
                    } catch (IOException unused4) {
                    }
                }
                throw th;
            }
        } catch (IOException unused5) {
            inputStream = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public Typeface c(Context context, InputStream inputStream) {
        File y = b.h.b.f.y(context);
        if (y == null) {
            return null;
        }
        try {
            if (b.h.b.f.l(y, inputStream)) {
                return Typeface.createFromFile(y.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            y.delete();
        }
    }

    public Typeface d(Context context, Resources resources, int i, String str, int i2) {
        File y = b.h.b.f.y(context);
        if (y == null) {
            return null;
        }
        try {
            if (b.h.b.f.k(y, resources, i)) {
                return Typeface.createFromFile(y.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            y.delete();
        }
    }
}
