package b.w;

import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.View;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class t {

    /* renamed from: a, reason: collision with root package name */
    public static final z f1212a;

    /* renamed from: b, reason: collision with root package name */
    public static final Property<View, Float> f1213b;

    public static class a extends Property<View, Float> {
        public a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public Float get(View view) {
            return Float.valueOf(t.a(view));
        }

        @Override // android.util.Property
        public void set(View view, Float f) {
            float floatValue = f.floatValue();
            t.f1212a.e(view, floatValue);
        }
    }

    public static class b extends Property<View, Rect> {
        public b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public Rect get(View view) {
            WeakHashMap<View, String> weakHashMap = b.h.j.m.f833a;
            return view.getClipBounds();
        }

        @Override // android.util.Property
        public void set(View view, Rect rect) {
            WeakHashMap<View, String> weakHashMap = b.h.j.m.f833a;
            view.setClipBounds(rect);
        }
    }

    static {
        int i = Build.VERSION.SDK_INT;
        f1212a = i >= 29 ? new y() : i >= 23 ? new x() : i >= 22 ? new w() : i >= 21 ? new v() : new u();
        f1213b = new a(Float.class, "translationAlpha");
        new b(Rect.class, "clipBounds");
    }

    public static float a(View view) {
        return f1212a.b(view);
    }

    public static void b(View view, int i, int i2, int i3, int i4) {
        f1212a.d(view, i, i2, i3, i4);
    }
}
