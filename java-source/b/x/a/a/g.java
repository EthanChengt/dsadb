package b.x.a.a;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.os.Build;
import android.util.AttributeSet;
import java.util.ArrayList;
import java.util.Objects;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes.dex */
public class g extends b.x.a.a.f {
    public static final PorterDuff.Mode k = PorterDuff.Mode.SRC_IN;

    /* renamed from: c, reason: collision with root package name */
    public h f1231c;
    public PorterDuffColorFilter d;
    public ColorFilter e;
    public boolean f;
    public boolean g;
    public final float[] h;
    public final Matrix i;
    public final Rect j;

    public static class b extends f {
        public b() {
        }

        public b(b bVar) {
            super(bVar);
        }

        @Override // b.x.a.a.g.f
        public boolean c() {
            return true;
        }
    }

    public static class c extends f {
        public int[] e;
        public b.h.c.b.a f;
        public float g;
        public b.h.c.b.a h;
        public float i;
        public float j;
        public float k;
        public float l;
        public float m;
        public Paint.Cap n;
        public Paint.Join o;
        public float p;

        public c() {
            this.g = 0.0f;
            this.i = 1.0f;
            this.j = 1.0f;
            this.k = 0.0f;
            this.l = 1.0f;
            this.m = 0.0f;
            this.n = Paint.Cap.BUTT;
            this.o = Paint.Join.MITER;
            this.p = 4.0f;
        }

        public c(c cVar) {
            super(cVar);
            this.g = 0.0f;
            this.i = 1.0f;
            this.j = 1.0f;
            this.k = 0.0f;
            this.l = 1.0f;
            this.m = 0.0f;
            this.n = Paint.Cap.BUTT;
            this.o = Paint.Join.MITER;
            this.p = 4.0f;
            this.e = cVar.e;
            this.f = cVar.f;
            this.g = cVar.g;
            this.i = cVar.i;
            this.h = cVar.h;
            this.f1237c = cVar.f1237c;
            this.j = cVar.j;
            this.k = cVar.k;
            this.l = cVar.l;
            this.m = cVar.m;
            this.n = cVar.n;
            this.o = cVar.o;
            this.p = cVar.p;
        }

        @Override // b.x.a.a.g.e
        public boolean a() {
            return this.h.c() || this.f.c();
        }

        @Override // b.x.a.a.g.e
        public boolean b(int[] iArr) {
            return this.f.d(iArr) | this.h.d(iArr);
        }

        public float getFillAlpha() {
            return this.j;
        }

        public int getFillColor() {
            return this.h.f737c;
        }

        public float getStrokeAlpha() {
            return this.i;
        }

        public int getStrokeColor() {
            return this.f.f737c;
        }

        public float getStrokeWidth() {
            return this.g;
        }

        public float getTrimPathEnd() {
            return this.l;
        }

        public float getTrimPathOffset() {
            return this.m;
        }

        public float getTrimPathStart() {
            return this.k;
        }

        public void setFillAlpha(float f) {
            this.j = f;
        }

        public void setFillColor(int i) {
            this.h.f737c = i;
        }

        public void setStrokeAlpha(float f) {
            this.i = f;
        }

        public void setStrokeColor(int i) {
            this.f.f737c = i;
        }

        public void setStrokeWidth(float f) {
            this.g = f;
        }

        public void setTrimPathEnd(float f) {
            this.l = f;
        }

        public void setTrimPathOffset(float f) {
            this.m = f;
        }

        public void setTrimPathStart(float f) {
            this.k = f;
        }
    }

    public static class d extends e {

        /* renamed from: a, reason: collision with root package name */
        public final Matrix f1232a;

        /* renamed from: b, reason: collision with root package name */
        public final ArrayList<e> f1233b;

        /* renamed from: c, reason: collision with root package name */
        public float f1234c;
        public float d;
        public float e;
        public float f;
        public float g;
        public float h;
        public float i;
        public final Matrix j;
        public int k;
        public int[] l;
        public String m;

        public d() {
            super(null);
            this.f1232a = new Matrix();
            this.f1233b = new ArrayList<>();
            this.f1234c = 0.0f;
            this.d = 0.0f;
            this.e = 0.0f;
            this.f = 1.0f;
            this.g = 1.0f;
            this.h = 0.0f;
            this.i = 0.0f;
            this.j = new Matrix();
            this.m = null;
        }

        public d(d dVar, b.e.a<String, Object> aVar) {
            super(null);
            f bVar;
            this.f1232a = new Matrix();
            this.f1233b = new ArrayList<>();
            this.f1234c = 0.0f;
            this.d = 0.0f;
            this.e = 0.0f;
            this.f = 1.0f;
            this.g = 1.0f;
            this.h = 0.0f;
            this.i = 0.0f;
            Matrix matrix = new Matrix();
            this.j = matrix;
            this.m = null;
            this.f1234c = dVar.f1234c;
            this.d = dVar.d;
            this.e = dVar.e;
            this.f = dVar.f;
            this.g = dVar.g;
            this.h = dVar.h;
            this.i = dVar.i;
            this.l = dVar.l;
            String str = dVar.m;
            this.m = str;
            this.k = dVar.k;
            if (str != null) {
                aVar.put(str, this);
            }
            matrix.set(dVar.j);
            ArrayList<e> arrayList = dVar.f1233b;
            for (int i = 0; i < arrayList.size(); i++) {
                e eVar = arrayList.get(i);
                if (eVar instanceof d) {
                    this.f1233b.add(new d((d) eVar, aVar));
                } else {
                    if (eVar instanceof c) {
                        bVar = new c((c) eVar);
                    } else {
                        if (!(eVar instanceof b)) {
                            throw new IllegalStateException("Unknown object in the tree!");
                        }
                        bVar = new b((b) eVar);
                    }
                    this.f1233b.add(bVar);
                    String str2 = bVar.f1236b;
                    if (str2 != null) {
                        aVar.put(str2, bVar);
                    }
                }
            }
        }

        @Override // b.x.a.a.g.e
        public boolean a() {
            for (int i = 0; i < this.f1233b.size(); i++) {
                if (this.f1233b.get(i).a()) {
                    return true;
                }
            }
            return false;
        }

        @Override // b.x.a.a.g.e
        public boolean b(int[] iArr) {
            boolean z = false;
            for (int i = 0; i < this.f1233b.size(); i++) {
                z |= this.f1233b.get(i).b(iArr);
            }
            return z;
        }

        public final void c() {
            this.j.reset();
            this.j.postTranslate(-this.d, -this.e);
            this.j.postScale(this.f, this.g);
            this.j.postRotate(this.f1234c, 0.0f, 0.0f);
            this.j.postTranslate(this.h + this.d, this.i + this.e);
        }

        public String getGroupName() {
            return this.m;
        }

        public Matrix getLocalMatrix() {
            return this.j;
        }

        public float getPivotX() {
            return this.d;
        }

        public float getPivotY() {
            return this.e;
        }

        public float getRotation() {
            return this.f1234c;
        }

        public float getScaleX() {
            return this.f;
        }

        public float getScaleY() {
            return this.g;
        }

        public float getTranslateX() {
            return this.h;
        }

        public float getTranslateY() {
            return this.i;
        }

        public void setPivotX(float f) {
            if (f != this.d) {
                this.d = f;
                c();
            }
        }

        public void setPivotY(float f) {
            if (f != this.e) {
                this.e = f;
                c();
            }
        }

        public void setRotation(float f) {
            if (f != this.f1234c) {
                this.f1234c = f;
                c();
            }
        }

        public void setScaleX(float f) {
            if (f != this.f) {
                this.f = f;
                c();
            }
        }

        public void setScaleY(float f) {
            if (f != this.g) {
                this.g = f;
                c();
            }
        }

        public void setTranslateX(float f) {
            if (f != this.h) {
                this.h = f;
                c();
            }
        }

        public void setTranslateY(float f) {
            if (f != this.i) {
                this.i = f;
                c();
            }
        }
    }

    public static abstract class e {
        public e() {
        }

        public e(a aVar) {
        }

        public boolean a() {
            return false;
        }

        public boolean b(int[] iArr) {
            return false;
        }
    }

    public static abstract class f extends e {

        /* renamed from: a, reason: collision with root package name */
        public b.h.d.b[] f1235a;

        /* renamed from: b, reason: collision with root package name */
        public String f1236b;

        /* renamed from: c, reason: collision with root package name */
        public int f1237c;
        public int d;

        public f() {
            super(null);
            this.f1235a = null;
            this.f1237c = 0;
        }

        public f(f fVar) {
            super(null);
            this.f1235a = null;
            this.f1237c = 0;
            this.f1236b = fVar.f1236b;
            this.d = fVar.d;
            this.f1235a = b.h.b.f.q(fVar.f1235a);
        }

        public boolean c() {
            return false;
        }

        public b.h.d.b[] getPathData() {
            return this.f1235a;
        }

        public String getPathName() {
            return this.f1236b;
        }

        public void setPathData(b.h.d.b[] bVarArr) {
            if (!b.h.b.f.d(this.f1235a, bVarArr)) {
                this.f1235a = b.h.b.f.q(bVarArr);
                return;
            }
            b.h.d.b[] bVarArr2 = this.f1235a;
            for (int i = 0; i < bVarArr.length; i++) {
                bVarArr2[i].f751a = bVarArr[i].f751a;
                for (int i2 = 0; i2 < bVarArr[i].f752b.length; i2++) {
                    bVarArr2[i].f752b[i2] = bVarArr[i].f752b[i2];
                }
            }
        }
    }

    /* renamed from: b.x.a.a.g$g, reason: collision with other inner class name */
    public static class C0047g {
        public static final Matrix q = new Matrix();

        /* renamed from: a, reason: collision with root package name */
        public final Path f1238a;

        /* renamed from: b, reason: collision with root package name */
        public final Path f1239b;

        /* renamed from: c, reason: collision with root package name */
        public final Matrix f1240c;
        public Paint d;
        public Paint e;
        public PathMeasure f;
        public int g;
        public final d h;
        public float i;
        public float j;
        public float k;
        public float l;
        public int m;
        public String n;
        public Boolean o;
        public final b.e.a<String, Object> p;

        public C0047g() {
            this.f1240c = new Matrix();
            this.i = 0.0f;
            this.j = 0.0f;
            this.k = 0.0f;
            this.l = 0.0f;
            this.m = 255;
            this.n = null;
            this.o = null;
            this.p = new b.e.a<>();
            this.h = new d();
            this.f1238a = new Path();
            this.f1239b = new Path();
        }

        public C0047g(C0047g c0047g) {
            this.f1240c = new Matrix();
            this.i = 0.0f;
            this.j = 0.0f;
            this.k = 0.0f;
            this.l = 0.0f;
            this.m = 255;
            this.n = null;
            this.o = null;
            b.e.a<String, Object> aVar = new b.e.a<>();
            this.p = aVar;
            this.h = new d(c0047g.h, aVar);
            this.f1238a = new Path(c0047g.f1238a);
            this.f1239b = new Path(c0047g.f1239b);
            this.i = c0047g.i;
            this.j = c0047g.j;
            this.k = c0047g.k;
            this.l = c0047g.l;
            this.g = c0047g.g;
            this.m = c0047g.m;
            this.n = c0047g.n;
            String str = c0047g.n;
            if (str != null) {
                aVar.put(str, this);
            }
            this.o = c0047g.o;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r11v0 */
        /* JADX WARN: Type inference failed for: r11v1, types: [boolean] */
        /* JADX WARN: Type inference failed for: r11v18 */
        public final void a(d dVar, Matrix matrix, Canvas canvas, int i, int i2, ColorFilter colorFilter) {
            C0047g c0047g;
            C0047g c0047g2 = this;
            dVar.f1232a.set(matrix);
            dVar.f1232a.preConcat(dVar.j);
            canvas.save();
            ?? r11 = 0;
            int i3 = 0;
            while (i3 < dVar.f1233b.size()) {
                e eVar = dVar.f1233b.get(i3);
                if (eVar instanceof d) {
                    a((d) eVar, dVar.f1232a, canvas, i, i2, colorFilter);
                } else if (eVar instanceof f) {
                    f fVar = (f) eVar;
                    float f = i / c0047g2.k;
                    float f2 = i2 / c0047g2.l;
                    float min = Math.min(f, f2);
                    Matrix matrix2 = dVar.f1232a;
                    c0047g2.f1240c.set(matrix2);
                    c0047g2.f1240c.postScale(f, f2);
                    float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
                    matrix2.mapVectors(fArr);
                    float hypot = (float) Math.hypot(fArr[r11], fArr[1]);
                    float hypot2 = (float) Math.hypot(fArr[2], fArr[3]);
                    float f3 = (fArr[r11] * fArr[3]) - (fArr[1] * fArr[2]);
                    float max = Math.max(hypot, hypot2);
                    float abs = max > 0.0f ? Math.abs(f3) / max : 0.0f;
                    if (abs == 0.0f) {
                        c0047g = this;
                    } else {
                        c0047g = this;
                        Path path = c0047g.f1238a;
                        Objects.requireNonNull(fVar);
                        path.reset();
                        b.h.d.b[] bVarArr = fVar.f1235a;
                        if (bVarArr != null) {
                            b.h.d.b.b(bVarArr, path);
                        }
                        Path path2 = c0047g.f1238a;
                        c0047g.f1239b.reset();
                        if (fVar.c()) {
                            c0047g.f1239b.setFillType(fVar.f1237c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                            c0047g.f1239b.addPath(path2, c0047g.f1240c);
                            canvas.clipPath(c0047g.f1239b);
                        } else {
                            c cVar = (c) fVar;
                            float f4 = cVar.k;
                            if (f4 != 0.0f || cVar.l != 1.0f) {
                                float f5 = cVar.m;
                                float f6 = (f4 + f5) % 1.0f;
                                float f7 = (cVar.l + f5) % 1.0f;
                                if (c0047g.f == null) {
                                    c0047g.f = new PathMeasure();
                                }
                                c0047g.f.setPath(c0047g.f1238a, r11);
                                float length = c0047g.f.getLength();
                                float f8 = f6 * length;
                                float f9 = f7 * length;
                                path2.reset();
                                if (f8 > f9) {
                                    c0047g.f.getSegment(f8, length, path2, true);
                                    c0047g.f.getSegment(0.0f, f9, path2, true);
                                } else {
                                    c0047g.f.getSegment(f8, f9, path2, true);
                                }
                                path2.rLineTo(0.0f, 0.0f);
                            }
                            c0047g.f1239b.addPath(path2, c0047g.f1240c);
                            b.h.c.b.a aVar = cVar.h;
                            if (aVar.b() || aVar.f737c != 0) {
                                b.h.c.b.a aVar2 = cVar.h;
                                if (c0047g.e == null) {
                                    Paint paint = new Paint(1);
                                    c0047g.e = paint;
                                    paint.setStyle(Paint.Style.FILL);
                                }
                                Paint paint2 = c0047g.e;
                                if (aVar2.b()) {
                                    Shader shader = aVar2.f735a;
                                    shader.setLocalMatrix(c0047g.f1240c);
                                    paint2.setShader(shader);
                                    paint2.setAlpha(Math.round(cVar.j * 255.0f));
                                } else {
                                    paint2.setShader(null);
                                    paint2.setAlpha(255);
                                    int i4 = aVar2.f737c;
                                    float f10 = cVar.j;
                                    PorterDuff.Mode mode = g.k;
                                    paint2.setColor((i4 & 16777215) | (((int) (Color.alpha(i4) * f10)) << 24));
                                }
                                paint2.setColorFilter(colorFilter);
                                c0047g.f1239b.setFillType(cVar.f1237c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                                canvas.drawPath(c0047g.f1239b, paint2);
                            }
                            b.h.c.b.a aVar3 = cVar.f;
                            if (aVar3.b() || aVar3.f737c != 0) {
                                b.h.c.b.a aVar4 = cVar.f;
                                if (c0047g.d == null) {
                                    Paint paint3 = new Paint(1);
                                    c0047g.d = paint3;
                                    paint3.setStyle(Paint.Style.STROKE);
                                }
                                Paint paint4 = c0047g.d;
                                Paint.Join join = cVar.o;
                                if (join != null) {
                                    paint4.setStrokeJoin(join);
                                }
                                Paint.Cap cap = cVar.n;
                                if (cap != null) {
                                    paint4.setStrokeCap(cap);
                                }
                                paint4.setStrokeMiter(cVar.p);
                                if (aVar4.b()) {
                                    Shader shader2 = aVar4.f735a;
                                    shader2.setLocalMatrix(c0047g.f1240c);
                                    paint4.setShader(shader2);
                                    paint4.setAlpha(Math.round(cVar.i * 255.0f));
                                } else {
                                    paint4.setShader(null);
                                    paint4.setAlpha(255);
                                    int i5 = aVar4.f737c;
                                    float f11 = cVar.i;
                                    PorterDuff.Mode mode2 = g.k;
                                    paint4.setColor((i5 & 16777215) | (((int) (Color.alpha(i5) * f11)) << 24));
                                }
                                paint4.setColorFilter(colorFilter);
                                paint4.setStrokeWidth(cVar.g * abs * min);
                                canvas.drawPath(c0047g.f1239b, paint4);
                            }
                        }
                    }
                    i3++;
                    c0047g2 = c0047g;
                    r11 = 0;
                }
                c0047g = c0047g2;
                i3++;
                c0047g2 = c0047g;
                r11 = 0;
            }
            canvas.restore();
        }

        public float getAlpha() {
            return getRootAlpha() / 255.0f;
        }

        public int getRootAlpha() {
            return this.m;
        }

        public void setAlpha(float f) {
            setRootAlpha((int) (f * 255.0f));
        }

        public void setRootAlpha(int i) {
            this.m = i;
        }
    }

    public static class h extends Drawable.ConstantState {

        /* renamed from: a, reason: collision with root package name */
        public int f1241a;

        /* renamed from: b, reason: collision with root package name */
        public C0047g f1242b;

        /* renamed from: c, reason: collision with root package name */
        public ColorStateList f1243c;
        public PorterDuff.Mode d;
        public boolean e;
        public Bitmap f;
        public ColorStateList g;
        public PorterDuff.Mode h;
        public int i;
        public boolean j;
        public boolean k;
        public Paint l;

        public h() {
            this.f1243c = null;
            this.d = g.k;
            this.f1242b = new C0047g();
        }

        public h(h hVar) {
            this.f1243c = null;
            this.d = g.k;
            if (hVar != null) {
                this.f1241a = hVar.f1241a;
                C0047g c0047g = new C0047g(hVar.f1242b);
                this.f1242b = c0047g;
                if (hVar.f1242b.e != null) {
                    c0047g.e = new Paint(hVar.f1242b.e);
                }
                if (hVar.f1242b.d != null) {
                    this.f1242b.d = new Paint(hVar.f1242b.d);
                }
                this.f1243c = hVar.f1243c;
                this.d = hVar.d;
                this.e = hVar.e;
            }
        }

        public boolean a() {
            C0047g c0047g = this.f1242b;
            if (c0047g.o == null) {
                c0047g.o = Boolean.valueOf(c0047g.h.a());
            }
            return c0047g.o.booleanValue();
        }

        public void b(int i, int i2) {
            this.f.eraseColor(0);
            Canvas canvas = new Canvas(this.f);
            C0047g c0047g = this.f1242b;
            c0047g.a(c0047g.h, C0047g.q, canvas, i, i2, null);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f1241a;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new g(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new g(this);
        }
    }

    public static class i extends Drawable.ConstantState {

        /* renamed from: a, reason: collision with root package name */
        public final Drawable.ConstantState f1244a;

        public i(Drawable.ConstantState constantState) {
            this.f1244a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f1244a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f1244a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            g gVar = new g();
            gVar.f1230b = (VectorDrawable) this.f1244a.newDrawable();
            return gVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            g gVar = new g();
            gVar.f1230b = (VectorDrawable) this.f1244a.newDrawable(resources);
            return gVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            g gVar = new g();
            gVar.f1230b = (VectorDrawable) this.f1244a.newDrawable(resources, theme);
            return gVar;
        }
    }

    public g() {
        this.g = true;
        this.h = new float[9];
        this.i = new Matrix();
        this.j = new Rect();
        this.f1231c = new h();
    }

    public g(h hVar) {
        this.g = true;
        this.h = new float[9];
        this.i = new Matrix();
        this.j = new Rect();
        this.f1231c = hVar;
        this.d = b(hVar.f1243c, hVar.d);
    }

    public static g a(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        g gVar = new g();
        gVar.inflate(resources, xmlPullParser, attributeSet, theme);
        return gVar;
    }

    public PorterDuffColorFilter b(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.f1230b;
        if (drawable == null || Build.VERSION.SDK_INT < 21) {
            return false;
        }
        drawable.canApplyTheme();
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00d3, code lost:
    
        if ((r1 == r7.getWidth() && r3 == r6.f.getHeight()) == false) goto L40;
     */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void draw(android.graphics.Canvas r11) {
        /*
            Method dump skipped, instructions count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b.x.a.a.g.draw(android.graphics.Canvas):void");
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f1230b;
        return drawable != null ? drawable.getAlpha() : this.f1231c.f1242b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f1230b;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f1231c.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.f1230b;
        if (drawable == null) {
            return this.e;
        }
        if (Build.VERSION.SDK_INT >= 21) {
            return drawable.getColorFilter();
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f1230b != null && Build.VERSION.SDK_INT >= 24) {
            return new i(this.f1230b.getConstantState());
        }
        this.f1231c.f1241a = getChangingConfigurations();
        return this.f1231c;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f1230b;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.f1231c.f1242b.j;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f1230b;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.f1231c.f1242b.i;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f1230b;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        Drawable drawable = this.f1230b;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:202:0x04e2  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0101  */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void inflate(android.content.res.Resources r28, org.xmlpull.v1.XmlPullParser r29, android.util.AttributeSet r30, android.content.res.Resources.Theme r31) {
        /*
            Method dump skipped, instructions count: 1290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b.x.a.a.g.inflate(android.content.res.Resources, org.xmlpull.v1.XmlPullParser, android.util.AttributeSet, android.content.res.Resources$Theme):void");
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        Drawable drawable = this.f1230b;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.f1230b;
        return drawable != null ? drawable.isAutoMirrored() : this.f1231c.e;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        h hVar;
        ColorStateList colorStateList;
        Drawable drawable = this.f1230b;
        return drawable != null ? drawable.isStateful() : super.isStateful() || ((hVar = this.f1231c) != null && (hVar.a() || ((colorStateList = this.f1231c.f1243c) != null && colorStateList.isStateful())));
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.f1230b;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f && super.mutate() == this) {
            this.f1231c = new h(this.f1231c);
            this.f = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        Drawable drawable = this.f1230b;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        Drawable drawable = this.f1230b;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        boolean z = false;
        h hVar = this.f1231c;
        ColorStateList colorStateList = hVar.f1243c;
        if (colorStateList != null && (mode = hVar.d) != null) {
            this.d = b(colorStateList, mode);
            invalidateSelf();
            z = true;
        }
        if (hVar.a()) {
            boolean b2 = hVar.f1242b.h.b(iArr);
            hVar.k |= b2;
            if (b2) {
                invalidateSelf();
                return true;
            }
        }
        return z;
    }

    @Override // android.graphics.drawable.Drawable
    public void scheduleSelf(Runnable runnable, long j) {
        Drawable drawable = this.f1230b;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j);
        } else {
            super.scheduleSelf(runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i2) {
        Drawable drawable = this.f1230b;
        if (drawable != null) {
            drawable.setAlpha(i2);
        } else if (this.f1231c.f1242b.getRootAlpha() != i2) {
            this.f1231c.f1242b.setRootAlpha(i2);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        Drawable drawable = this.f1230b;
        if (drawable != null) {
            drawable.setAutoMirrored(z);
        } else {
            this.f1231c.e = z;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f1230b;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.e = colorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable, b.h.d.k.a
    public void setTint(int i2) {
        Drawable drawable = this.f1230b;
        if (drawable != null) {
            b.h.b.f.X(drawable, i2);
        } else {
            setTintList(ColorStateList.valueOf(i2));
        }
    }

    @Override // android.graphics.drawable.Drawable, b.h.d.k.a
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f1230b;
        if (drawable != null) {
            b.h.b.f.Y(drawable, colorStateList);
            return;
        }
        h hVar = this.f1231c;
        if (hVar.f1243c != colorStateList) {
            hVar.f1243c = colorStateList;
            this.d = b(colorStateList, hVar.d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable, b.h.d.k.a
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f1230b;
        if (drawable != null) {
            b.h.b.f.Z(drawable, mode);
            return;
        }
        h hVar = this.f1231c;
        if (hVar.d != mode) {
            hVar.d = mode;
            this.d = b(hVar.f1243c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = this.f1230b;
        return drawable != null ? drawable.setVisible(z, z2) : super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f1230b;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }
}
