package b.f.b;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.Arrays;

/* loaded from: classes.dex */
public abstract class b extends View {

    /* renamed from: b, reason: collision with root package name */
    public int[] f692b;

    /* renamed from: c, reason: collision with root package name */
    public int f693c;
    public Context d;
    public b.f.a.h.h e;
    public String f;

    public b(Context context) {
        super(context);
        this.f692b = new int[32];
        this.d = context;
        b(null);
    }

    private void setIds(String str) {
        if (str == null) {
            return;
        }
        int i = 0;
        while (true) {
            int indexOf = str.indexOf(44, i);
            if (indexOf == -1) {
                a(str.substring(i));
                return;
            } else {
                a(str.substring(i, indexOf));
                i = indexOf + 1;
            }
        }
    }

    public final void a(String str) {
        int i;
        Object b2;
        if (str == null || this.d == null) {
            return;
        }
        String trim = str.trim();
        try {
            i = g.class.getField(trim).getInt(null);
        } catch (Exception unused) {
            i = 0;
        }
        if (i == 0) {
            i = this.d.getResources().getIdentifier(trim, "id", this.d.getPackageName());
        }
        if (i == 0 && isInEditMode() && (getParent() instanceof ConstraintLayout) && (b2 = ((ConstraintLayout) getParent()).b(0, trim)) != null && (b2 instanceof Integer)) {
            i = ((Integer) b2).intValue();
        }
        if (i != 0) {
            setTag(i, null);
            return;
        }
        Log.w("ConstraintHelper", "Could not find id of \"" + trim + "\"");
    }

    public void b(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, h.f703a);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == 9) {
                    String string = obtainStyledAttributes.getString(index);
                    this.f = string;
                    setIds(string);
                }
            }
        }
    }

    public void c() {
    }

    public void d() {
    }

    public void e(ConstraintLayout constraintLayout) {
        if (isInEditMode()) {
            setIds(this.f);
        }
        b.f.a.h.h hVar = this.e;
        if (hVar == null) {
            return;
        }
        hVar.j0 = 0;
        for (int i = 0; i < this.f693c; i++) {
            View view = constraintLayout.f104b.get(this.f692b[i]);
            if (view != null) {
                b.f.a.h.h hVar2 = this.e;
                b.f.a.h.d d = constraintLayout.d(view);
                int i2 = hVar2.j0 + 1;
                b.f.a.h.d[] dVarArr = hVar2.i0;
                if (i2 > dVarArr.length) {
                    hVar2.i0 = (b.f.a.h.d[]) Arrays.copyOf(dVarArr, dVarArr.length * 2);
                }
                b.f.a.h.d[] dVarArr2 = hVar2.i0;
                int i3 = hVar2.j0;
                dVarArr2[i3] = d;
                hVar2.j0 = i3 + 1;
            }
        }
    }

    public void f() {
        if (this.e == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.a) {
            ((ConstraintLayout.a) layoutParams).k0 = this.e;
        }
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.f692b, this.f693c);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    public void setReferencedIds(int[] iArr) {
        this.f693c = 0;
        for (int i : iArr) {
            setTag(i, null);
        }
    }

    @Override // android.view.View
    public void setTag(int i, Object obj) {
        int i2 = this.f693c + 1;
        int[] iArr = this.f692b;
        if (i2 > iArr.length) {
            this.f692b = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.f692b;
        int i3 = this.f693c;
        iArr2[i3] = i;
        this.f693c = i3 + 1;
    }
}
