package c.d.a.a.x;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public class m {

    /* renamed from: a, reason: collision with root package name */
    @Deprecated
    public float f2447a;

    /* renamed from: b, reason: collision with root package name */
    @Deprecated
    public float f2448b;

    /* renamed from: c, reason: collision with root package name */
    @Deprecated
    public float f2449c;

    @Deprecated
    public float d;

    @Deprecated
    public float e;

    @Deprecated
    public float f;
    public final List<e> g = new ArrayList();
    public final List<f> h = new ArrayList();

    public static class a extends f {

        /* renamed from: b, reason: collision with root package name */
        public final c f2450b;

        public a(c cVar) {
            this.f2450b = cVar;
        }

        @Override // c.d.a.a.x.m.f
        public void a(Matrix matrix, c.d.a.a.w.a aVar, int i, Canvas canvas) {
            c cVar = this.f2450b;
            float f = cVar.f;
            float f2 = cVar.g;
            c cVar2 = this.f2450b;
            RectF rectF = new RectF(cVar2.f2453b, cVar2.f2454c, cVar2.d, cVar2.e);
            int[] iArr = c.d.a.a.w.a.j;
            boolean z = f2 < 0.0f;
            Path path = aVar.g;
            if (z) {
                iArr[0] = 0;
                iArr[1] = aVar.f;
                iArr[2] = aVar.e;
                iArr[3] = aVar.d;
            } else {
                path.rewind();
                path.moveTo(rectF.centerX(), rectF.centerY());
                path.arcTo(rectF, f, f2);
                path.close();
                float f3 = -i;
                rectF.inset(f3, f3);
                iArr[0] = 0;
                iArr[1] = aVar.d;
                iArr[2] = aVar.e;
                iArr[3] = aVar.f;
            }
            float width = 1.0f - (i / (rectF.width() / 2.0f));
            float[] fArr = c.d.a.a.w.a.k;
            fArr[1] = width;
            fArr[2] = ((1.0f - width) / 2.0f) + width;
            aVar.f2424b.setShader(new RadialGradient(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, iArr, fArr, Shader.TileMode.CLAMP));
            canvas.save();
            canvas.concat(matrix);
            if (!z) {
                canvas.clipPath(path, Region.Op.DIFFERENCE);
            }
            canvas.drawArc(rectF, f, f2, true, aVar.f2424b);
            canvas.restore();
        }
    }

    public static class b extends f {

        /* renamed from: b, reason: collision with root package name */
        public final d f2451b;

        /* renamed from: c, reason: collision with root package name */
        public final float f2452c;
        public final float d;

        public b(d dVar, float f, float f2) {
            this.f2451b = dVar;
            this.f2452c = f;
            this.d = f2;
        }

        @Override // c.d.a.a.x.m.f
        public void a(Matrix matrix, c.d.a.a.w.a aVar, int i, Canvas canvas) {
            d dVar = this.f2451b;
            RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(dVar.f2456c - this.d, dVar.f2455b - this.f2452c), 0.0f);
            Matrix matrix2 = new Matrix(matrix);
            matrix2.preTranslate(this.f2452c, this.d);
            matrix2.preRotate(b());
            Objects.requireNonNull(aVar);
            rectF.bottom += i;
            rectF.offset(0.0f, -i);
            int[] iArr = c.d.a.a.w.a.h;
            iArr[0] = aVar.f;
            iArr[1] = aVar.e;
            iArr[2] = aVar.d;
            Paint paint = aVar.f2425c;
            float f = rectF.left;
            paint.setShader(new LinearGradient(f, rectF.top, f, rectF.bottom, iArr, c.d.a.a.w.a.i, Shader.TileMode.CLAMP));
            canvas.save();
            canvas.concat(matrix2);
            canvas.drawRect(rectF, aVar.f2425c);
            canvas.restore();
        }

        public float b() {
            d dVar = this.f2451b;
            return (float) Math.toDegrees(Math.atan((dVar.f2456c - this.d) / (dVar.f2455b - this.f2452c)));
        }
    }

    public static class c extends e {
        public static final RectF h = new RectF();

        /* renamed from: b, reason: collision with root package name */
        @Deprecated
        public float f2453b;

        /* renamed from: c, reason: collision with root package name */
        @Deprecated
        public float f2454c;

        @Deprecated
        public float d;

        @Deprecated
        public float e;

        @Deprecated
        public float f;

        @Deprecated
        public float g;

        public c(float f, float f2, float f3, float f4) {
            this.f2453b = f;
            this.f2454c = f2;
            this.d = f3;
            this.e = f4;
        }

        @Override // c.d.a.a.x.m.e
        public void a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f2457a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            RectF rectF = h;
            rectF.set(this.f2453b, this.f2454c, this.d, this.e);
            path.arcTo(rectF, this.f, this.g, false);
            path.transform(matrix);
        }
    }

    public static class d extends e {

        /* renamed from: b, reason: collision with root package name */
        public float f2455b;

        /* renamed from: c, reason: collision with root package name */
        public float f2456c;

        @Override // c.d.a.a.x.m.e
        public void a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f2457a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.lineTo(this.f2455b, this.f2456c);
            path.transform(matrix);
        }
    }

    public static abstract class e {

        /* renamed from: a, reason: collision with root package name */
        public final Matrix f2457a = new Matrix();

        public abstract void a(Matrix matrix, Path path);
    }

    public static abstract class f {

        /* renamed from: a, reason: collision with root package name */
        public static final Matrix f2458a = new Matrix();

        public abstract void a(Matrix matrix, c.d.a.a.w.a aVar, int i, Canvas canvas);
    }

    public m() {
        e(0.0f, 0.0f, 270.0f, 0.0f);
    }

    public void a(float f2, float f3, float f4, float f5, float f6, float f7) {
        c cVar = new c(f2, f3, f4, f5);
        cVar.f = f6;
        cVar.g = f7;
        this.g.add(cVar);
        a aVar = new a(cVar);
        float f8 = f6 + f7;
        boolean z = f7 < 0.0f;
        if (z) {
            f6 = (f6 + 180.0f) % 360.0f;
        }
        float f9 = z ? (180.0f + f8) % 360.0f : f8;
        b(f6);
        this.h.add(aVar);
        this.e = f9;
        double d2 = f8;
        this.f2449c = (((f4 - f2) / 2.0f) * ((float) Math.cos(Math.toRadians(d2)))) + ((f2 + f4) * 0.5f);
        this.d = (((f5 - f3) / 2.0f) * ((float) Math.sin(Math.toRadians(d2)))) + ((f3 + f5) * 0.5f);
    }

    public final void b(float f2) {
        float f3 = this.e;
        if (f3 == f2) {
            return;
        }
        float f4 = ((f2 - f3) + 360.0f) % 360.0f;
        if (f4 > 180.0f) {
            return;
        }
        float f5 = this.f2449c;
        float f6 = this.d;
        c cVar = new c(f5, f6, f5, f6);
        cVar.f = this.e;
        cVar.g = f4;
        this.h.add(new a(cVar));
        this.e = f2;
    }

    public void c(Matrix matrix, Path path) {
        int size = this.g.size();
        for (int i = 0; i < size; i++) {
            this.g.get(i).a(matrix, path);
        }
    }

    public void d(float f2, float f3) {
        d dVar = new d();
        dVar.f2455b = f2;
        dVar.f2456c = f3;
        this.g.add(dVar);
        b bVar = new b(dVar, this.f2449c, this.d);
        float b2 = bVar.b() + 270.0f;
        float b3 = bVar.b() + 270.0f;
        b(b2);
        this.h.add(bVar);
        this.e = b3;
        this.f2449c = f2;
        this.d = f3;
    }

    public void e(float f2, float f3, float f4, float f5) {
        this.f2447a = f2;
        this.f2448b = f3;
        this.f2449c = f2;
        this.d = f3;
        this.e = f4;
        this.f = (f4 + f5) % 360.0f;
        this.g.clear();
        this.h.clear();
    }
}
