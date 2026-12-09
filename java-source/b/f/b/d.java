package b.f.b;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import b.f.b.c;
import java.util.Objects;

/* loaded from: classes.dex */
public class d extends ViewGroup {

    /* renamed from: b, reason: collision with root package name */
    public c f700b;

    public static class a extends ConstraintLayout.a {
        public float l0;
        public boolean m0;
        public float n0;
        public float o0;
        public float p0;
        public float q0;
        public float r0;
        public float s0;
        public float t0;
        public float u0;
        public float v0;
        public float w0;

        public a(int i, int i2) {
            super(i, i2);
            this.l0 = 1.0f;
            this.m0 = false;
            this.n0 = 0.0f;
            this.o0 = 0.0f;
            this.p0 = 0.0f;
            this.q0 = 0.0f;
            this.r0 = 1.0f;
            this.s0 = 1.0f;
            this.t0 = 0.0f;
            this.u0 = 0.0f;
            this.v0 = 0.0f;
            this.w0 = 0.0f;
        }

        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            float f;
            this.l0 = 1.0f;
            this.m0 = false;
            this.n0 = 0.0f;
            this.o0 = 0.0f;
            this.p0 = 0.0f;
            this.q0 = 0.0f;
            this.r0 = 1.0f;
            this.s0 = 1.0f;
            this.t0 = 0.0f;
            this.u0 = 0.0f;
            this.v0 = 0.0f;
            this.w0 = 0.0f;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h.f704b);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == 13) {
                    this.l0 = obtainStyledAttributes.getFloat(index, this.l0);
                } else if (index == 26) {
                    this.n0 = obtainStyledAttributes.getFloat(index, this.n0);
                    this.m0 = true;
                } else if (index == 21) {
                    this.p0 = obtainStyledAttributes.getFloat(index, this.p0);
                } else if (index == 22) {
                    this.q0 = obtainStyledAttributes.getFloat(index, this.q0);
                } else if (index == 20) {
                    this.o0 = obtainStyledAttributes.getFloat(index, this.o0);
                } else if (index == 18) {
                    this.r0 = obtainStyledAttributes.getFloat(index, this.r0);
                } else if (index == 19) {
                    this.s0 = obtainStyledAttributes.getFloat(index, this.s0);
                } else if (index == 14) {
                    this.t0 = obtainStyledAttributes.getFloat(index, this.t0);
                } else if (index == 15) {
                    this.u0 = obtainStyledAttributes.getFloat(index, this.u0);
                } else {
                    if (index == 16) {
                        f = this.v0;
                    } else if (index == 17) {
                        this.w0 = obtainStyledAttributes.getFloat(index, this.w0);
                    } else if (index == 25) {
                        f = 0.0f;
                    }
                    this.v0 = obtainStyledAttributes.getFloat(index, f);
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new a(-2, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ConstraintLayout.a(layoutParams);
    }

    public c getConstraintSet() {
        if (this.f700b == null) {
            this.f700b = new c();
        }
        c cVar = this.f700b;
        Objects.requireNonNull(cVar);
        int childCount = getChildCount();
        cVar.f696a.clear();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            a aVar = (a) childAt.getLayoutParams();
            int id = childAt.getId();
            if (id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!cVar.f696a.containsKey(Integer.valueOf(id))) {
                cVar.f696a.put(Integer.valueOf(id), new c.a());
            }
            c.a aVar2 = cVar.f696a.get(Integer.valueOf(id));
            if (childAt instanceof b) {
                b bVar = (b) childAt;
                aVar2.b(id, aVar);
                if (bVar instanceof b.f.b.a) {
                    aVar2.t0 = 1;
                    b.f.b.a aVar3 = (b.f.b.a) bVar;
                    aVar2.s0 = aVar3.getType();
                    aVar2.u0 = aVar3.getReferencedIds();
                }
            }
            aVar2.b(id, aVar);
        }
        return this.f700b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
