package b.w;

import android.graphics.Matrix;
import android.view.View;

/* loaded from: classes.dex */
public class y extends x {
    @Override // b.w.u, b.w.z
    public float b(View view) {
        return view.getTransitionAlpha();
    }

    @Override // b.w.w, b.w.z
    public void d(View view, int i, int i2, int i3, int i4) {
        view.setLeftTopRightBottom(i, i2, i3, i4);
    }

    @Override // b.w.u, b.w.z
    public void e(View view, float f) {
        view.setTransitionAlpha(f);
    }

    @Override // b.w.x, b.w.z
    public void f(View view, int i) {
        view.setTransitionVisibility(i);
    }

    @Override // b.w.v, b.w.z
    public void g(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // b.w.v, b.w.z
    public void h(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }
}
