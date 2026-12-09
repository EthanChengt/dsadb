package c.d.a.a.w;

import android.graphics.Paint;
import android.graphics.Path;

/* loaded from: classes.dex */
public class a {
    public static final int[] h = new int[3];
    public static final float[] i = {0.0f, 0.5f, 1.0f};
    public static final int[] j = new int[4];
    public static final float[] k = {0.0f, 0.0f, 0.5f, 1.0f};

    /* renamed from: a, reason: collision with root package name */
    public final Paint f2423a;

    /* renamed from: b, reason: collision with root package name */
    public final Paint f2424b;

    /* renamed from: c, reason: collision with root package name */
    public final Paint f2425c;
    public int d;
    public int e;
    public int f;
    public final Path g = new Path();

    public a() {
        a(-16777216);
        Paint paint = new Paint(4);
        this.f2424b = paint;
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint();
        this.f2423a = paint2;
        paint2.setColor(this.d);
        this.f2425c = new Paint(paint);
    }

    public void a(int i2) {
        this.d = b.h.d.a.c(i2, 68);
        this.e = b.h.d.a.c(i2, 20);
        this.f = b.h.d.a.c(i2, 0);
    }
}
