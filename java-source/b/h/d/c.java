package b.h.d;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import b.h.c.b.g;
import b.h.g.e;
import b.h.g.f;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Objects;

/* loaded from: classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public static final j f753a;

    /* renamed from: b, reason: collision with root package name */
    public static final b.e.f<String, Typeface> f754b;

    static {
        j dVar;
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            dVar = new g();
        } else if (i >= 26) {
            dVar = new f();
        } else {
            if (i >= 24) {
                Method method = e.d;
                if (method == null) {
                    Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
                }
                if (method != null) {
                    dVar = new e();
                }
            }
            dVar = i >= 21 ? new d() : new j();
        }
        f753a = dVar;
        f754b = new b.e.f<>(16);
    }

    public static Typeface a(Context context, b.h.c.b.b bVar, Resources resources, int i, int i2, g.a aVar, Handler handler, boolean z) {
        Typeface a2;
        if (bVar instanceof b.h.c.b.e) {
            b.h.c.b.e eVar = (b.h.c.b.e) bVar;
            boolean z2 = true;
            if (!z ? aVar != null : eVar.f744c != 0) {
                z2 = false;
            }
            int i3 = z ? eVar.f743b : -1;
            b.h.g.a aVar2 = eVar.f742a;
            b.e.f<String, Typeface> fVar = b.h.g.e.f777a;
            String str = aVar2.e + "-" + i2;
            a2 = b.h.g.e.f777a.a(str);
            if (a2 != null) {
                if (aVar != null) {
                    aVar.d(a2);
                }
            } else if (z2 && i3 == -1) {
                e.d b2 = b.h.g.e.b(context, aVar2, i2);
                if (aVar != null) {
                    int i4 = b2.f786b;
                    if (i4 == 0) {
                        aVar.b(b2.f785a, handler);
                    } else {
                        aVar.a(i4, handler);
                    }
                }
                a2 = b2.f785a;
            } else {
                b.h.g.b bVar2 = new b.h.g.b(context, aVar2, i2, str);
                a2 = null;
                if (z2) {
                    try {
                        a2 = ((e.d) b.h.g.e.f778b.b(bVar2, i3)).f785a;
                    } catch (InterruptedException unused) {
                    }
                } else {
                    b.h.g.c cVar = aVar == null ? null : new b.h.g.c(aVar, handler);
                    synchronized (b.h.g.e.f779c) {
                        b.e.h<String, ArrayList<f.c<e.d>>> hVar = b.h.g.e.d;
                        ArrayList<f.c<e.d>> orDefault = hVar.getOrDefault(str, null);
                        if (orDefault == null) {
                            if (cVar != null) {
                                ArrayList<f.c<e.d>> arrayList = new ArrayList<>();
                                arrayList.add(cVar);
                                hVar.put(str, arrayList);
                            }
                            b.h.g.f fVar2 = b.h.g.e.f778b;
                            b.h.g.d dVar = new b.h.g.d(str);
                            Objects.requireNonNull(fVar2);
                            fVar2.a(new b.h.g.g(fVar2, bVar2, new Handler(), dVar));
                        } else if (cVar != null) {
                            orDefault.add(cVar);
                        }
                    }
                }
            }
        } else {
            a2 = f753a.a(context, (b.h.c.b.c) bVar, resources, i2);
            if (aVar != null) {
                if (a2 != null) {
                    aVar.b(a2, handler);
                } else {
                    aVar.a(-3, handler);
                }
            }
        }
        if (a2 != null) {
            f754b.b(c(resources, i, i2), a2);
        }
        return a2;
    }

    public static Typeface b(Context context, Resources resources, int i, String str, int i2) {
        Typeface d = f753a.d(context, resources, i, str, i2);
        if (d != null) {
            f754b.b(c(resources, i, i2), d);
        }
        return d;
    }

    public static String c(Resources resources, int i, int i2) {
        return resources.getResourcePackageName(i) + "-" + i + "-" + i2;
    }
}
