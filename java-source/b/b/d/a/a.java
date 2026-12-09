package b.b.d.a;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import b.b.i.n0;
import b.h.b.f;
import java.util.WeakHashMap;

@SuppressLint({"RestrictedAPI"})
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final ThreadLocal<TypedValue> f355a = new ThreadLocal<>();

    /* renamed from: b, reason: collision with root package name */
    public static final WeakHashMap<Context, SparseArray<C0011a>> f356b = new WeakHashMap<>(0);

    /* renamed from: c, reason: collision with root package name */
    public static final Object f357c = new Object();

    /* renamed from: b.b.d.a.a$a, reason: collision with other inner class name */
    public static class C0011a {

        /* renamed from: a, reason: collision with root package name */
        public final ColorStateList f358a;

        /* renamed from: b, reason: collision with root package name */
        public final Configuration f359b;

        public C0011a(ColorStateList colorStateList, Configuration configuration) {
            this.f358a = colorStateList;
            this.f359b = configuration;
        }
    }

    public static ColorStateList a(Context context, int i) {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        C0011a c0011a;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 23) {
            return context.getColorStateList(i);
        }
        synchronized (f357c) {
            SparseArray<C0011a> sparseArray = f356b.get(context);
            colorStateList = null;
            if (sparseArray != null && sparseArray.size() > 0 && (c0011a = sparseArray.get(i)) != null) {
                if (c0011a.f359b.equals(context.getResources().getConfiguration())) {
                    colorStateList2 = c0011a.f358a;
                } else {
                    sparseArray.remove(i);
                }
            }
            colorStateList2 = null;
        }
        if (colorStateList2 != null) {
            return colorStateList2;
        }
        Resources resources = context.getResources();
        ThreadLocal<TypedValue> threadLocal = f355a;
        TypedValue typedValue = threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        resources.getValue(i, typedValue, true);
        int i3 = typedValue.type;
        if (!(i3 >= 28 && i3 <= 31)) {
            Resources resources2 = context.getResources();
            try {
                colorStateList = f.m(resources2, resources2.getXml(i), context.getTheme());
            } catch (Exception e) {
                Log.e("AppCompatResources", "Failed to inflate ColorStateList, leaving it to the framework", e);
            }
        }
        if (colorStateList == null) {
            Object obj = b.h.c.a.f734a;
            return i2 >= 23 ? context.getColorStateList(i) : context.getResources().getColorStateList(i);
        }
        synchronized (f357c) {
            WeakHashMap<Context, SparseArray<C0011a>> weakHashMap = f356b;
            SparseArray<C0011a> sparseArray2 = weakHashMap.get(context);
            if (sparseArray2 == null) {
                sparseArray2 = new SparseArray<>();
                weakHashMap.put(context, sparseArray2);
            }
            sparseArray2.append(i, new C0011a(colorStateList, context.getResources().getConfiguration()));
        }
        return colorStateList;
    }

    public static Drawable b(Context context, int i) {
        return n0.d().f(context, i);
    }
}
