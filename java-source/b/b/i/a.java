package b.b.i;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.ActionMenuView;
import androidx.recyclerview.widget.RecyclerView;
import com.didjdk.adbhelper.R;

/* loaded from: classes.dex */
public abstract class a extends ViewGroup {

    /* renamed from: b, reason: collision with root package name */
    public final C0016a f451b;

    /* renamed from: c, reason: collision with root package name */
    public final Context f452c;
    public ActionMenuView d;
    public c e;
    public int f;
    public b.h.j.r g;
    public boolean h;
    public boolean i;

    /* renamed from: b.b.i.a$a, reason: collision with other inner class name */
    public class C0016a implements b.h.j.s {

        /* renamed from: a, reason: collision with root package name */
        public boolean f453a = false;

        /* renamed from: b, reason: collision with root package name */
        public int f454b;

        public C0016a() {
        }

        @Override // b.h.j.s
        public void a(View view) {
            if (this.f453a) {
                return;
            }
            a aVar = a.this;
            aVar.g = null;
            a.super.setVisibility(this.f454b);
        }

        @Override // b.h.j.s
        public void b(View view) {
            a.super.setVisibility(0);
            this.f453a = false;
        }

        @Override // b.h.j.s
        public void c(View view) {
            this.f453a = true;
        }
    }

    public a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public a(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f451b = new C0016a();
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(R.attr.f2598c, typedValue, true) || typedValue.resourceId == 0) {
            this.f452c = context;
        } else {
            this.f452c = new ContextThemeWrapper(context, typedValue.resourceId);
        }
    }

    public int c(View view, int i, int i2, int i3) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i, RecyclerView.UNDEFINED_DURATION), i2);
        return Math.max(0, (i - view.getMeasuredWidth()) - i3);
    }

    public int d(View view, int i, int i2, int i3, boolean z) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i4 = ((i3 - measuredHeight) / 2) + i2;
        if (z) {
            view.layout(i - measuredWidth, i4, i, measuredHeight + i4);
        } else {
            view.layout(i, i4, i + measuredWidth, measuredHeight + i4);
        }
        return z ? -measuredWidth : measuredWidth;
    }

    public b.h.j.r e(int i, long j) {
        b.h.j.r rVar = this.g;
        if (rVar != null) {
            rVar.b();
        }
        if (i != 0) {
            b.h.j.r a2 = b.h.j.m.a(this);
            a2.a(0.0f);
            a2.c(j);
            C0016a c0016a = this.f451b;
            a.this.g = a2;
            c0016a.f454b = i;
            View view = a2.f844a.get();
            if (view != null) {
                a2.e(view, c0016a);
            }
            return a2;
        }
        if (getVisibility() != 0) {
            setAlpha(0.0f);
        }
        b.h.j.r a3 = b.h.j.m.a(this);
        a3.a(1.0f);
        a3.c(j);
        C0016a c0016a2 = this.f451b;
        a.this.g = a3;
        c0016a2.f454b = i;
        View view2 = a3.f844a.get();
        if (view2 != null) {
            a3.e(view2, c0016a2);
        }
        return a3;
    }

    public int getAnimatedVisibility() {
        return this.g != null ? this.f451b.f454b : getVisibility();
    }

    public int getContentHeight() {
        return this.f;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(null, b.b.b.f285a, R.attr.f, 0);
        setContentHeight(obtainStyledAttributes.getLayoutDimension(13, 0));
        obtainStyledAttributes.recycle();
        c cVar = this.e;
        if (cVar != null) {
            Configuration configuration2 = cVar.f408c.getResources().getConfiguration();
            int i = configuration2.screenWidthDp;
            int i2 = configuration2.screenHeightDp;
            cVar.r = (configuration2.smallestScreenWidthDp > 600 || i > 600 || (i > 960 && i2 > 720) || (i > 720 && i2 > 960)) ? 5 : (i >= 500 || (i > 640 && i2 > 480) || (i > 480 && i2 > 640)) ? 4 : i >= 360 ? 3 : 2;
            b.b.h.i.g gVar = cVar.d;
            if (gVar != null) {
                gVar.q(true);
            }
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.i = false;
        }
        if (!this.i) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.i = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.i = false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.h = false;
        }
        if (!this.h) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.h = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.h = false;
        }
        return true;
    }

    public abstract void setContentHeight(int i);

    @Override // android.view.View
    public void setVisibility(int i) {
        if (i != getVisibility()) {
            b.h.j.r rVar = this.g;
            if (rVar != null) {
                rVar.b();
            }
            super.setVisibility(i);
        }
    }
}
