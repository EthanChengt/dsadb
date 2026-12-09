package c.d.a.a.e;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import c.d.a.a.r.m;
import c.d.a.a.r.n;
import c.d.a.a.x.g;
import com.didjdk.adbhelper.R;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public class a extends Drawable implements m.b {

    /* renamed from: b, reason: collision with root package name */
    public final WeakReference<Context> f2269b;

    /* renamed from: c, reason: collision with root package name */
    public final g f2270c;
    public final m d;
    public final Rect e;
    public final float f;
    public final float g;
    public final float h;
    public final C0078a i;
    public float j;
    public float k;
    public int l;
    public float m;
    public float n;
    public float o;
    public WeakReference<View> p;
    public WeakReference<ViewGroup> q;

    /* renamed from: c.d.a.a.e.a$a, reason: collision with other inner class name */
    public static final class C0078a implements Parcelable {
        public static final Parcelable.Creator<C0078a> CREATOR = new C0079a();

        /* renamed from: b, reason: collision with root package name */
        public int f2271b;

        /* renamed from: c, reason: collision with root package name */
        public int f2272c;
        public int d;
        public int e;
        public int f;
        public CharSequence g;
        public int h;
        public int i;

        /* renamed from: c.d.a.a.e.a$a$a, reason: collision with other inner class name */
        public static class C0079a implements Parcelable.Creator<C0078a> {
            @Override // android.os.Parcelable.Creator
            public C0078a createFromParcel(Parcel parcel) {
                return new C0078a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public C0078a[] newArray(int i) {
                return new C0078a[i];
            }
        }

        public C0078a(Context context) {
            this.d = 255;
            this.e = -1;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(R.style.jf, c.d.a.a.b.z);
            obtainStyledAttributes.getDimension(0, 0.0f);
            ColorStateList h = c.d.a.a.a.h(context, obtainStyledAttributes, 3);
            c.d.a.a.a.h(context, obtainStyledAttributes, 4);
            c.d.a.a.a.h(context, obtainStyledAttributes, 5);
            obtainStyledAttributes.getInt(2, 0);
            obtainStyledAttributes.getInt(1, 1);
            int i = obtainStyledAttributes.hasValue(12) ? 12 : 10;
            obtainStyledAttributes.getResourceId(i, 0);
            obtainStyledAttributes.getString(i);
            obtainStyledAttributes.getBoolean(14, false);
            c.d.a.a.a.h(context, obtainStyledAttributes, 6);
            obtainStyledAttributes.getFloat(7, 0.0f);
            obtainStyledAttributes.getFloat(8, 0.0f);
            obtainStyledAttributes.getFloat(9, 0.0f);
            obtainStyledAttributes.recycle();
            this.f2272c = h.getDefaultColor();
            this.g = context.getString(R.string.d8);
            this.h = R.plurals.f2629a;
        }

        public C0078a(Parcel parcel) {
            this.d = 255;
            this.e = -1;
            this.f2271b = parcel.readInt();
            this.f2272c = parcel.readInt();
            this.d = parcel.readInt();
            this.e = parcel.readInt();
            this.f = parcel.readInt();
            this.g = parcel.readString();
            this.h = parcel.readInt();
            this.i = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f2271b);
            parcel.writeInt(this.f2272c);
            parcel.writeInt(this.d);
            parcel.writeInt(this.e);
            parcel.writeInt(this.f);
            parcel.writeString(this.g.toString());
            parcel.writeInt(this.h);
            parcel.writeInt(this.i);
        }
    }

    public a(Context context) {
        c.d.a.a.u.b bVar;
        Context context2;
        WeakReference<Context> weakReference = new WeakReference<>(context);
        this.f2269b = weakReference;
        n.c(context, n.f2401b, "Theme.MaterialComponents");
        Resources resources = context.getResources();
        this.e = new Rect();
        this.f2270c = new g();
        this.f = resources.getDimensionPixelSize(R.dimen.dt);
        this.h = resources.getDimensionPixelSize(R.dimen.ds);
        this.g = resources.getDimensionPixelSize(R.dimen.dw);
        m mVar = new m(this);
        this.d = mVar;
        mVar.f2396a.setTextAlign(Paint.Align.CENTER);
        this.i = new C0078a(context);
        Context context3 = weakReference.get();
        if (context3 == null || mVar.f == (bVar = new c.d.a.a.u.b(context3, R.style.jf)) || (context2 = weakReference.get()) == null) {
            return;
        }
        mVar.b(bVar, context2);
        e();
    }

    @Override // c.d.a.a.r.m.b
    public void a() {
        invalidateSelf();
    }

    public final String b() {
        if (c() <= this.l) {
            return Integer.toString(c());
        }
        Context context = this.f2269b.get();
        return context == null ? "" : context.getString(R.string.d_, Integer.valueOf(this.l), "+");
    }

    public int c() {
        if (d()) {
            return this.i.e;
        }
        return 0;
    }

    public boolean d() {
        return this.i.e != -1;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (getBounds().isEmpty() || this.i.d == 0 || !isVisible()) {
            return;
        }
        this.f2270c.draw(canvas);
        if (d()) {
            Rect rect = new Rect();
            String b2 = b();
            this.d.f2396a.getTextBounds(b2, 0, b2.length(), rect);
            canvas.drawText(b2, this.j, this.k + (rect.height() / 2), this.d.f2396a);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00b1, code lost:
    
        if (r1.getLayoutDirection() == 0) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00bc, code lost:
    
        r1 = (r4.left - r8.n) + r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00c5, code lost:
    
        r1 = (r4.right + r8.n) - r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00ba, code lost:
    
        if (r1.getLayoutDirection() == 0) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e() {
        /*
            Method dump skipped, instructions count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c.d.a.a.e.a.e():void");
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.i.d;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.e.height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.e.width();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return false;
    }

    @Override // android.graphics.drawable.Drawable, c.d.a.a.r.m.b
    public boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.i.d = i;
        this.d.f2396a.setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
