package b.w;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.util.Property;

/* loaded from: classes.dex */
public class f<T> extends Property<T, Float> {

    /* renamed from: a, reason: collision with root package name */
    public final Property<T, PointF> f1182a;

    /* renamed from: b, reason: collision with root package name */
    public final PathMeasure f1183b;

    /* renamed from: c, reason: collision with root package name */
    public final float f1184c;
    public final float[] d;
    public final PointF e;
    public float f;

    public f(Property<T, PointF> property, Path path) {
        super(Float.class, property.getName());
        this.d = new float[2];
        this.e = new PointF();
        this.f1182a = property;
        PathMeasure pathMeasure = new PathMeasure(path, false);
        this.f1183b = pathMeasure;
        this.f1184c = pathMeasure.getLength();
    }

    @Override // android.util.Property
    public Float get(Object obj) {
        return Float.valueOf(this.f);
    }

    @Override // android.util.Property
    public void set(Object obj, Float f) {
        Float f2 = f;
        this.f = f2.floatValue();
        this.f1183b.getPosTan(f2.floatValue() * this.f1184c, this.d, null);
        PointF pointF = this.e;
        float[] fArr = this.d;
        pointF.x = fArr[0];
        pointF.y = fArr[1];
        this.f1182a.set(obj, pointF);
    }
}
