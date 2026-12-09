package b.x.a.a;

import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.InflateException;
import b.s.m;
import java.util.ArrayList;
import java.util.Objects;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes.dex */
public class c {

    public static class a implements TypeEvaluator<b.h.d.b[]> {

        /* renamed from: a, reason: collision with root package name */
        public b.h.d.b[] f1226a;

        @Override // android.animation.TypeEvaluator
        public b.h.d.b[] evaluate(float f, b.h.d.b[] bVarArr, b.h.d.b[] bVarArr2) {
            b.h.d.b[] bVarArr3 = bVarArr;
            b.h.d.b[] bVarArr4 = bVarArr2;
            if (!b.h.b.f.d(bVarArr3, bVarArr4)) {
                throw new IllegalArgumentException("Can't interpolate between two incompatible pathData");
            }
            if (!b.h.b.f.d(this.f1226a, bVarArr3)) {
                this.f1226a = b.h.b.f.q(bVarArr3);
            }
            for (int i = 0; i < bVarArr3.length; i++) {
                b.h.d.b bVar = this.f1226a[i];
                b.h.d.b bVar2 = bVarArr3[i];
                b.h.d.b bVar3 = bVarArr4[i];
                Objects.requireNonNull(bVar);
                bVar.f751a = bVar2.f751a;
                int i2 = 0;
                while (true) {
                    float[] fArr = bVar2.f752b;
                    if (i2 < fArr.length) {
                        bVar.f752b[i2] = (bVar3.f752b[i2] * f) + ((1.0f - f) * fArr[i2]);
                        i2++;
                    }
                }
            }
            return this.f1226a;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0360, code lost:
    
        if (r2.hasNext() == false) goto L201;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0362, code lost:
    
        r1[r3] = (android.animation.Animator) r2.next();
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x036e, code lost:
    
        if (r28 != 0) goto L192;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0370, code lost:
    
        r27.playTogether(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0374, code lost:
    
        r27.playSequentially(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0377, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x034d, code lost:
    
        if (r27 == null) goto L193;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x034f, code lost:
    
        if (r13 == null) goto L193;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0351, code lost:
    
        r1 = new android.animation.Animator[r13.size()];
        r2 = r13.iterator();
        r3 = 0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0326  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.animation.Animator a(android.content.Context r22, android.content.res.Resources r23, android.content.res.Resources.Theme r24, org.xmlpull.v1.XmlPullParser r25, android.util.AttributeSet r26, android.animation.AnimatorSet r27, int r28, float r29) {
        /*
            Method dump skipped, instructions count: 888
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b.x.a.a.c.a(android.content.Context, android.content.res.Resources, android.content.res.Resources$Theme, org.xmlpull.v1.XmlPullParser, android.util.AttributeSet, android.animation.AnimatorSet, int, float):android.animation.Animator");
    }

    public static Keyframe b(Keyframe keyframe, float f) {
        return keyframe.getType() == Float.TYPE ? Keyframe.ofFloat(f) : keyframe.getType() == Integer.TYPE ? Keyframe.ofInt(f) : Keyframe.ofObject(f);
    }

    public static PropertyValuesHolder c(TypedArray typedArray, int i, int i2, int i3, String str) {
        PropertyValuesHolder ofInt;
        PropertyValuesHolder ofObject;
        TypedValue peekValue = typedArray.peekValue(i2);
        boolean z = peekValue != null;
        int i4 = z ? peekValue.type : 0;
        TypedValue peekValue2 = typedArray.peekValue(i3);
        boolean z2 = peekValue2 != null;
        int i5 = z2 ? peekValue2.type : 0;
        if (i == 4) {
            i = ((z && d(i4)) || (z2 && d(i5))) ? 3 : 0;
        }
        boolean z3 = i == 0;
        PropertyValuesHolder propertyValuesHolder = null;
        if (i != 2) {
            d dVar = i == 3 ? d.f1227a : null;
            if (z3) {
                if (z) {
                    float dimension = i4 == 5 ? typedArray.getDimension(i2, 0.0f) : typedArray.getFloat(i2, 0.0f);
                    if (z2) {
                        ofInt = PropertyValuesHolder.ofFloat(str, dimension, i5 == 5 ? typedArray.getDimension(i3, 0.0f) : typedArray.getFloat(i3, 0.0f));
                    } else {
                        ofInt = PropertyValuesHolder.ofFloat(str, dimension);
                    }
                } else {
                    ofInt = PropertyValuesHolder.ofFloat(str, i5 == 5 ? typedArray.getDimension(i3, 0.0f) : typedArray.getFloat(i3, 0.0f));
                }
            } else {
                if (!z) {
                    if (z2) {
                        ofInt = PropertyValuesHolder.ofInt(str, i5 == 5 ? (int) typedArray.getDimension(i3, 0.0f) : d(i5) ? typedArray.getColor(i3, 0) : typedArray.getInt(i3, 0));
                    }
                    if (propertyValuesHolder == null && dVar != null) {
                        propertyValuesHolder.setEvaluator(dVar);
                        return propertyValuesHolder;
                    }
                }
                int dimension2 = i4 == 5 ? (int) typedArray.getDimension(i2, 0.0f) : d(i4) ? typedArray.getColor(i2, 0) : typedArray.getInt(i2, 0);
                if (z2) {
                    ofInt = PropertyValuesHolder.ofInt(str, dimension2, i5 == 5 ? (int) typedArray.getDimension(i3, 0.0f) : d(i5) ? typedArray.getColor(i3, 0) : typedArray.getInt(i3, 0));
                } else {
                    ofInt = PropertyValuesHolder.ofInt(str, dimension2);
                }
            }
            propertyValuesHolder = ofInt;
            return propertyValuesHolder == null ? propertyValuesHolder : propertyValuesHolder;
        }
        String string = typedArray.getString(i2);
        String string2 = typedArray.getString(i3);
        b.h.d.b[] o = b.h.b.f.o(string);
        b.h.d.b[] o2 = b.h.b.f.o(string2);
        if (o == null && o2 == null) {
            return null;
        }
        if (o == null) {
            if (o2 != null) {
                return PropertyValuesHolder.ofObject(str, new a(), o2);
            }
            return null;
        }
        a aVar = new a();
        if (o2 == null) {
            ofObject = PropertyValuesHolder.ofObject(str, aVar, o);
        } else {
            if (!b.h.b.f.d(o, o2)) {
                throw new InflateException(" Can't morph from " + string + " to " + string2);
            }
            ofObject = PropertyValuesHolder.ofObject(str, aVar, o, o2);
        }
        return ofObject;
    }

    public static boolean d(int i) {
        return i >= 28 && i <= 31;
    }

    public static ValueAnimator e(Context context, Resources resources, Resources.Theme theme, AttributeSet attributeSet, ValueAnimator valueAnimator, float f, XmlPullParser xmlPullParser) {
        ValueAnimator valueAnimator2;
        TypedArray typedArray;
        TypedArray typedArray2;
        ValueAnimator valueAnimator3;
        TypedArray k = b.h.c.b.g.k(resources, theme, attributeSet, b.x.a.a.a.g);
        TypedArray k2 = b.h.c.b.g.k(resources, theme, attributeSet, b.x.a.a.a.k);
        ValueAnimator valueAnimator4 = valueAnimator == null ? new ValueAnimator() : valueAnimator;
        long j = b.h.c.b.g.i(xmlPullParser, "duration") ? k.getInt(1, 300) : 300;
        int i = 0;
        long j2 = !b.h.c.b.g.i(xmlPullParser, "startOffset") ? 0 : k.getInt(2, 0);
        int i2 = !b.h.c.b.g.i(xmlPullParser, "valueType") ? 4 : k.getInt(7, 4);
        if (b.h.c.b.g.i(xmlPullParser, "valueFrom") && b.h.c.b.g.i(xmlPullParser, "valueTo")) {
            if (i2 == 4) {
                TypedValue peekValue = k.peekValue(5);
                boolean z = peekValue != null;
                int i3 = z ? peekValue.type : 0;
                TypedValue peekValue2 = k.peekValue(6);
                boolean z2 = peekValue2 != null;
                i2 = ((z && d(i3)) || (z2 && d(z2 ? peekValue2.type : 0))) ? 3 : 0;
            }
            PropertyValuesHolder c2 = c(k, i2, 5, 6, "");
            if (c2 != null) {
                valueAnimator4.setValues(c2);
            }
        }
        valueAnimator4.setDuration(j);
        valueAnimator4.setStartDelay(j2);
        valueAnimator4.setRepeatCount(!b.h.c.b.g.i(xmlPullParser, "repeatCount") ? 0 : k.getInt(3, 0));
        valueAnimator4.setRepeatMode(!b.h.c.b.g.i(xmlPullParser, "repeatMode") ? 1 : k.getInt(4, 1));
        if (k2 != null) {
            ObjectAnimator objectAnimator = (ObjectAnimator) valueAnimator4;
            String e = b.h.c.b.g.e(k2, xmlPullParser, "pathData", 1);
            if (e != null) {
                String e2 = b.h.c.b.g.e(k2, xmlPullParser, "propertyXName", 2);
                String e3 = b.h.c.b.g.e(k2, xmlPullParser, "propertyYName", 3);
                if (e2 == null && e3 == null) {
                    throw new InflateException(k2.getPositionDescription() + " propertyXName or propertyYName is needed for PathData");
                }
                Path p = b.h.b.f.p(e);
                float f2 = 0.5f * f;
                PathMeasure pathMeasure = new PathMeasure(p, false);
                ArrayList arrayList = new ArrayList();
                arrayList.add(Float.valueOf(0.0f));
                float f3 = 0.0f;
                do {
                    f3 += pathMeasure.getLength();
                    arrayList.add(Float.valueOf(f3));
                } while (pathMeasure.nextContour());
                PathMeasure pathMeasure2 = new PathMeasure(p, false);
                int min = Math.min(100, ((int) (f3 / f2)) + 1);
                float[] fArr = new float[min];
                float[] fArr2 = new float[min];
                float[] fArr3 = new float[2];
                float f4 = f3 / (min - 1);
                valueAnimator2 = valueAnimator4;
                typedArray = k;
                int i4 = 0;
                float f5 = 0.0f;
                while (true) {
                    if (i >= min) {
                        break;
                    }
                    int i5 = min;
                    pathMeasure2.getPosTan(f5 - ((Float) arrayList.get(i4)).floatValue(), fArr3, null);
                    fArr[i] = fArr3[0];
                    fArr2[i] = fArr3[1];
                    f5 += f4;
                    int i6 = i4 + 1;
                    if (i6 < arrayList.size() && f5 > ((Float) arrayList.get(i6)).floatValue()) {
                        pathMeasure2.nextContour();
                        i4 = i6;
                    }
                    i++;
                    min = i5;
                }
                PropertyValuesHolder ofFloat = e2 != null ? PropertyValuesHolder.ofFloat(e2, fArr) : null;
                PropertyValuesHolder ofFloat2 = e3 != null ? PropertyValuesHolder.ofFloat(e3, fArr2) : null;
                if (ofFloat == null) {
                    i = 0;
                    objectAnimator.setValues(ofFloat2);
                } else {
                    i = 0;
                    if (ofFloat2 == null) {
                        objectAnimator.setValues(ofFloat);
                    } else {
                        objectAnimator.setValues(ofFloat, ofFloat2);
                    }
                }
            } else {
                valueAnimator2 = valueAnimator4;
                typedArray = k;
                objectAnimator.setPropertyName(b.h.c.b.g.e(k2, xmlPullParser, "propertyName", 0));
            }
        } else {
            valueAnimator2 = valueAnimator4;
            typedArray = k;
        }
        if (b.h.c.b.g.i(xmlPullParser, "interpolator")) {
            typedArray2 = typedArray;
            i = typedArray2.getResourceId(i, i);
        } else {
            typedArray2 = typedArray;
        }
        if (i > 0) {
            valueAnimator3 = valueAnimator2;
            valueAnimator3.setInterpolator(m.B(context, i));
        } else {
            valueAnimator3 = valueAnimator2;
        }
        typedArray2.recycle();
        if (k2 != null) {
            k2.recycle();
        }
        return valueAnimator3;
    }
}
