package c.b.a.q.j;

import android.content.Context;
import android.graphics.Point;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import com.didjdk.adbhelper.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

@Deprecated
/* loaded from: classes.dex */
public abstract class i<T extends View, Z> extends c.b.a.q.j.a<Z> {

    /* renamed from: b, reason: collision with root package name */
    public final T f1725b;

    /* renamed from: c, reason: collision with root package name */
    public final a f1726c;

    public static final class a {
        public static Integer d;

        /* renamed from: a, reason: collision with root package name */
        public final View f1727a;

        /* renamed from: b, reason: collision with root package name */
        public final List<g> f1728b = new ArrayList();

        /* renamed from: c, reason: collision with root package name */
        public ViewTreeObserverOnPreDrawListenerC0070a f1729c;

        /* renamed from: c.b.a.q.j.i$a$a, reason: collision with other inner class name */
        public static final class ViewTreeObserverOnPreDrawListenerC0070a implements ViewTreeObserver.OnPreDrawListener {

            /* renamed from: b, reason: collision with root package name */
            public final WeakReference<a> f1730b;

            public ViewTreeObserverOnPreDrawListenerC0070a(a aVar) {
                this.f1730b = new WeakReference<>(aVar);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (Log.isLoggable("ViewTarget", 2)) {
                    Log.v("ViewTarget", "OnGlobalLayoutListener called attachStateListener=" + this);
                }
                a aVar = this.f1730b.get();
                if (aVar == null || aVar.f1728b.isEmpty()) {
                    return true;
                }
                int d = aVar.d();
                int c2 = aVar.c();
                if (!aVar.e(d, c2)) {
                    return true;
                }
                Iterator it = new ArrayList(aVar.f1728b).iterator();
                while (it.hasNext()) {
                    ((g) it.next()).b(d, c2);
                }
                aVar.a();
                return true;
            }
        }

        public a(View view) {
            this.f1727a = view;
        }

        public void a() {
            ViewTreeObserver viewTreeObserver = this.f1727a.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.f1729c);
            }
            this.f1729c = null;
            this.f1728b.clear();
        }

        public final int b(int i, int i2, int i3) {
            int i4 = i2 - i3;
            if (i4 > 0) {
                return i4;
            }
            int i5 = i - i3;
            if (i5 > 0) {
                return i5;
            }
            if (this.f1727a.isLayoutRequested() || i2 != -2) {
                return 0;
            }
            if (Log.isLoggable("ViewTarget", 4)) {
                Log.i("ViewTarget", "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
            }
            Context context = this.f1727a.getContext();
            if (d == null) {
                WindowManager windowManager = (WindowManager) context.getSystemService("window");
                Objects.requireNonNull(windowManager, "Argument must not be null");
                Display defaultDisplay = windowManager.getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                d = Integer.valueOf(Math.max(point.x, point.y));
            }
            return d.intValue();
        }

        public final int c() {
            int paddingBottom = this.f1727a.getPaddingBottom() + this.f1727a.getPaddingTop();
            ViewGroup.LayoutParams layoutParams = this.f1727a.getLayoutParams();
            return b(this.f1727a.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingBottom);
        }

        public final int d() {
            int paddingRight = this.f1727a.getPaddingRight() + this.f1727a.getPaddingLeft();
            ViewGroup.LayoutParams layoutParams = this.f1727a.getLayoutParams();
            return b(this.f1727a.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingRight);
        }

        public final boolean e(int i, int i2) {
            if (i > 0 || i == Integer.MIN_VALUE) {
                if (i2 > 0 || i2 == Integer.MIN_VALUE) {
                    return true;
                }
            }
            return false;
        }
    }

    public i(T t) {
        Objects.requireNonNull(t, "Argument must not be null");
        this.f1725b = t;
        this.f1726c = new a(t);
    }

    @Override // c.b.a.q.j.h
    public void a(g gVar) {
        this.f1726c.f1728b.remove(gVar);
    }

    @Override // c.b.a.q.j.h
    public c.b.a.q.c f() {
        Object tag = this.f1725b.getTag(R.id.fk);
        if (tag == null) {
            return null;
        }
        if (tag instanceof c.b.a.q.c) {
            return (c.b.a.q.c) tag;
        }
        throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
    }

    @Override // c.b.a.q.j.h
    public void h(g gVar) {
        a aVar = this.f1726c;
        int d = aVar.d();
        int c2 = aVar.c();
        if (aVar.e(d, c2)) {
            ((c.b.a.q.h) gVar).b(d, c2);
            return;
        }
        if (!aVar.f1728b.contains(gVar)) {
            aVar.f1728b.add(gVar);
        }
        if (aVar.f1729c == null) {
            ViewTreeObserver viewTreeObserver = aVar.f1727a.getViewTreeObserver();
            a.ViewTreeObserverOnPreDrawListenerC0070a viewTreeObserverOnPreDrawListenerC0070a = new a.ViewTreeObserverOnPreDrawListenerC0070a(aVar);
            aVar.f1729c = viewTreeObserverOnPreDrawListenerC0070a;
            viewTreeObserver.addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC0070a);
        }
    }

    @Override // c.b.a.q.j.h
    public void j(c.b.a.q.c cVar) {
        this.f1725b.setTag(R.id.fk, cVar);
    }

    public String toString() {
        StringBuilder e = c.a.a.a.a.e("Target for: ");
        e.append(this.f1725b);
        return e.toString();
    }
}
