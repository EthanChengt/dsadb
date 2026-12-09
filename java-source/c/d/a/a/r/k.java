package c.d.a.a.r;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import b.h.j.v;
import com.didjdk.adbhelper.R;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class k extends FrameLayout {

    /* renamed from: b, reason: collision with root package name */
    public Drawable f2387b;

    /* renamed from: c, reason: collision with root package name */
    public Rect f2388c;
    public Rect d;
    public boolean e;
    public boolean f;

    public class a implements b.h.j.j {
        public a() {
        }

        @Override // b.h.j.j
        public v a(View view, v vVar) {
            k kVar = k.this;
            if (kVar.f2388c == null) {
                kVar.f2388c = new Rect();
            }
            k.this.f2388c.set(vVar.b(), vVar.d(), vVar.c(), vVar.a());
            k.this.a(vVar);
            k kVar2 = k.this;
            int i = Build.VERSION.SDK_INT;
            kVar2.setWillNotDraw(!(i >= 20 ? ((WindowInsets) vVar.f850a).hasSystemWindowInsets() : false) || k.this.f2387b == null);
            k kVar3 = k.this;
            WeakHashMap<View, String> weakHashMap = b.h.j.m.f833a;
            kVar3.postInvalidateOnAnimation();
            if (i >= 20) {
                return new v(((WindowInsets) vVar.f850a).consumeSystemWindowInsets());
            }
            return null;
        }
    }

    public k(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public k(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.d = new Rect();
        this.e = true;
        this.f = true;
        int[] iArr = c.d.a.a.b.u;
        n.a(context, attributeSet, i, R.style.pb);
        n.b(context, attributeSet, iArr, i, R.style.pb, new int[0]);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i, R.style.pb);
        this.f2387b = obtainStyledAttributes.getDrawable(0);
        obtainStyledAttributes.recycle();
        setWillNotDraw(true);
        b.h.j.m.v(this, new a());
    }

    public void a(v vVar) {
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.f2388c == null || this.f2387b == null) {
            return;
        }
        int save = canvas.save();
        canvas.translate(getScrollX(), getScrollY());
        if (this.e) {
            this.d.set(0, 0, width, this.f2388c.top);
            this.f2387b.setBounds(this.d);
            this.f2387b.draw(canvas);
        }
        if (this.f) {
            this.d.set(0, height - this.f2388c.bottom, width, height);
            this.f2387b.setBounds(this.d);
            this.f2387b.draw(canvas);
        }
        Rect rect = this.d;
        Rect rect2 = this.f2388c;
        rect.set(0, rect2.top, rect2.left, height - rect2.bottom);
        this.f2387b.setBounds(this.d);
        this.f2387b.draw(canvas);
        Rect rect3 = this.d;
        Rect rect4 = this.f2388c;
        rect3.set(width - rect4.right, rect4.top, width, height - rect4.bottom);
        this.f2387b.setBounds(this.d);
        this.f2387b.draw(canvas);
        canvas.restoreToCount(save);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable drawable = this.f2387b;
        if (drawable != null) {
            drawable.setCallback(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Drawable drawable = this.f2387b;
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public void setDrawBottomInsetForeground(boolean z) {
        this.f = z;
    }

    public void setDrawTopInsetForeground(boolean z) {
        this.e = z;
    }

    public void setScrimInsetForeground(Drawable drawable) {
        this.f2387b = drawable;
    }
}
