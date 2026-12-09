package b.x.a.a;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.util.AttributeSet;
import android.view.InflateException;
import android.view.animation.Interpolator;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes.dex */
public class e implements Interpolator {

    /* renamed from: a, reason: collision with root package name */
    public float[] f1228a;

    /* renamed from: b, reason: collision with root package name */
    public float[] f1229b;

    public e(Context context, AttributeSet attributeSet, XmlPullParser xmlPullParser) {
        TypedArray k = b.h.c.b.g.k(context.getResources(), context.getTheme(), attributeSet, a.l);
        if (b.h.c.b.g.i(xmlPullParser, "pathData")) {
            String e = b.h.c.b.g.e(k, xmlPullParser, "pathData", 4);
            Path p = b.h.b.f.p(e);
            if (p == null) {
                throw new InflateException(c.a.a.a.a.o("The path is null, which is created from ", e));
            }
            a(p);
        } else {
            if (!b.h.c.b.g.i(xmlPullParser, "controlX1")) {
                throw new InflateException("pathInterpolator requires the controlX1 attribute");
            }
            if (!b.h.c.b.g.i(xmlPullParser, "controlY1")) {
                throw new InflateException("pathInterpolator requires the controlY1 attribute");
            }
            float f = !b.h.c.b.g.i(xmlPullParser, "controlX1") ? 0.0f : k.getFloat(0, 0.0f);
            float f2 = !b.h.c.b.g.i(xmlPullParser, "controlY1") ? 0.0f : k.getFloat(1, 0.0f);
            boolean i = b.h.c.b.g.i(xmlPullParser, "controlX2");
            if (i != b.h.c.b.g.i(xmlPullParser, "controlY2")) {
                throw new InflateException("pathInterpolator requires both controlX2 and controlY2 for cubic Beziers.");
            }
            if (i) {
                float f3 = !b.h.c.b.g.i(xmlPullParser, "controlX2") ? 0.0f : k.getFloat(2, 0.0f);
                float f4 = !b.h.c.b.g.i(xmlPullParser, "controlY2") ? 0.0f : k.getFloat(3, 0.0f);
                Path path = new Path();
                path.moveTo(0.0f, 0.0f);
                path.cubicTo(f, f2, f3, f4, 1.0f, 1.0f);
                a(path);
            } else {
                Path path2 = new Path();
                path2.moveTo(0.0f, 0.0f);
                path2.quadTo(f, f2, 1.0f, 1.0f);
                a(path2);
            }
        }
        k.recycle();
    }

    public final void a(Path path) {
        int i = 0;
        PathMeasure pathMeasure = new PathMeasure(path, false);
        float length = pathMeasure.getLength();
        int min = Math.min(3000, ((int) (length / 0.002f)) + 1);
        if (min <= 0) {
            throw new IllegalArgumentException("The Path has a invalid length " + length);
        }
        this.f1228a = new float[min];
        this.f1229b = new float[min];
        float[] fArr = new float[2];
        for (int i2 = 0; i2 < min; i2++) {
            pathMeasure.getPosTan((i2 * length) / (min - 1), fArr, null);
            this.f1228a[i2] = fArr[0];
            this.f1229b[i2] = fArr[1];
        }
        if (Math.abs(this.f1228a[0]) <= 1.0E-5d && Math.abs(this.f1229b[0]) <= 1.0E-5d) {
            int i3 = min - 1;
            if (Math.abs(this.f1228a[i3] - 1.0f) <= 1.0E-5d && Math.abs(this.f1229b[i3] - 1.0f) <= 1.0E-5d) {
                float f = 0.0f;
                int i4 = 0;
                while (i < min) {
                    float[] fArr2 = this.f1228a;
                    int i5 = i4 + 1;
                    float f2 = fArr2[i4];
                    if (f2 < f) {
                        throw new IllegalArgumentException("The Path cannot loop back on itself, x :" + f2);
                    }
                    fArr2[i] = f2;
                    i++;
                    f = f2;
                    i4 = i5;
                }
                if (pathMeasure.nextContour()) {
                    throw new IllegalArgumentException("The Path should be continuous, can't have 2+ contours");
                }
                return;
            }
        }
        StringBuilder e = c.a.a.a.a.e("The Path must start at (0,0) and end at (1,1) start: ");
        e.append(this.f1228a[0]);
        e.append(",");
        e.append(this.f1229b[0]);
        e.append(" end:");
        int i6 = min - 1;
        e.append(this.f1228a[i6]);
        e.append(",");
        e.append(this.f1229b[i6]);
        throw new IllegalArgumentException(e.toString());
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        if (f <= 0.0f) {
            return 0.0f;
        }
        if (f >= 1.0f) {
            return 1.0f;
        }
        int i = 0;
        int length = this.f1228a.length - 1;
        while (length - i > 1) {
            int i2 = (i + length) / 2;
            if (f < this.f1228a[i2]) {
                length = i2;
            } else {
                i = i2;
            }
        }
        float[] fArr = this.f1228a;
        float f2 = fArr[length] - fArr[i];
        if (f2 == 0.0f) {
            return this.f1229b[i];
        }
        float f3 = (f - fArr[i]) / f2;
        float[] fArr2 = this.f1229b;
        float f4 = fArr2[i];
        return c.a.a.a.a.a(fArr2[length], f4, f3, f4);
    }
}
