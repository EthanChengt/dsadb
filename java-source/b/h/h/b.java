package b.h.h;

import android.os.Build;
import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.MetricAffectingSpan;
import java.util.Objects;

/* loaded from: classes.dex */
public class b implements Spannable {

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final TextPaint f803a;

        /* renamed from: b, reason: collision with root package name */
        public final TextDirectionHeuristic f804b;

        /* renamed from: c, reason: collision with root package name */
        public final int f805c;
        public final int d;

        public a(PrecomputedText.Params params) {
            this.f803a = params.getTextPaint();
            this.f804b = params.getTextDirection();
            this.f805c = params.getBreakStrategy();
            this.d = params.getHyphenationFrequency();
        }

        public a(TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, int i, int i2) {
            this.f803a = textPaint;
            this.f804b = textDirectionHeuristic;
            this.f805c = i;
            this.d = i2;
        }

        public boolean a(a aVar) {
            int i = Build.VERSION.SDK_INT;
            if ((i >= 23 && (this.f805c != aVar.f805c || this.d != aVar.d)) || this.f803a.getTextSize() != aVar.f803a.getTextSize() || this.f803a.getTextScaleX() != aVar.f803a.getTextScaleX() || this.f803a.getTextSkewX() != aVar.f803a.getTextSkewX()) {
                return false;
            }
            if ((i >= 21 && (this.f803a.getLetterSpacing() != aVar.f803a.getLetterSpacing() || !TextUtils.equals(this.f803a.getFontFeatureSettings(), aVar.f803a.getFontFeatureSettings()))) || this.f803a.getFlags() != aVar.f803a.getFlags()) {
                return false;
            }
            if (i >= 24) {
                if (!this.f803a.getTextLocales().equals(aVar.f803a.getTextLocales())) {
                    return false;
                }
            } else if (!this.f803a.getTextLocale().equals(aVar.f803a.getTextLocale())) {
                return false;
            }
            return this.f803a.getTypeface() == null ? aVar.f803a.getTypeface() == null : this.f803a.getTypeface().equals(aVar.f803a.getTypeface());
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return a(aVar) && this.f804b == aVar.f804b;
        }

        public int hashCode() {
            int i = Build.VERSION.SDK_INT;
            return i >= 24 ? Objects.hash(Float.valueOf(this.f803a.getTextSize()), Float.valueOf(this.f803a.getTextScaleX()), Float.valueOf(this.f803a.getTextSkewX()), Float.valueOf(this.f803a.getLetterSpacing()), Integer.valueOf(this.f803a.getFlags()), this.f803a.getTextLocales(), this.f803a.getTypeface(), Boolean.valueOf(this.f803a.isElegantTextHeight()), this.f804b, Integer.valueOf(this.f805c), Integer.valueOf(this.d)) : i >= 21 ? Objects.hash(Float.valueOf(this.f803a.getTextSize()), Float.valueOf(this.f803a.getTextScaleX()), Float.valueOf(this.f803a.getTextSkewX()), Float.valueOf(this.f803a.getLetterSpacing()), Integer.valueOf(this.f803a.getFlags()), this.f803a.getTextLocale(), this.f803a.getTypeface(), Boolean.valueOf(this.f803a.isElegantTextHeight()), this.f804b, Integer.valueOf(this.f805c), Integer.valueOf(this.d)) : Objects.hash(Float.valueOf(this.f803a.getTextSize()), Float.valueOf(this.f803a.getTextScaleX()), Float.valueOf(this.f803a.getTextSkewX()), Integer.valueOf(this.f803a.getFlags()), this.f803a.getTextLocale(), this.f803a.getTypeface(), this.f804b, Integer.valueOf(this.f805c), Integer.valueOf(this.d));
        }

        public String toString() {
            StringBuilder e;
            Object textLocale;
            StringBuilder sb = new StringBuilder("{");
            StringBuilder e2 = c.a.a.a.a.e("textSize=");
            e2.append(this.f803a.getTextSize());
            sb.append(e2.toString());
            sb.append(", textScaleX=" + this.f803a.getTextScaleX());
            sb.append(", textSkewX=" + this.f803a.getTextSkewX());
            int i = Build.VERSION.SDK_INT;
            if (i >= 21) {
                StringBuilder e3 = c.a.a.a.a.e(", letterSpacing=");
                e3.append(this.f803a.getLetterSpacing());
                sb.append(e3.toString());
                sb.append(", elegantTextHeight=" + this.f803a.isElegantTextHeight());
            }
            if (i >= 24) {
                e = c.a.a.a.a.e(", textLocale=");
                textLocale = this.f803a.getTextLocales();
            } else {
                e = c.a.a.a.a.e(", textLocale=");
                textLocale = this.f803a.getTextLocale();
            }
            e.append(textLocale);
            sb.append(e.toString());
            StringBuilder e4 = c.a.a.a.a.e(", typeface=");
            e4.append(this.f803a.getTypeface());
            sb.append(e4.toString());
            if (i >= 26) {
                StringBuilder e5 = c.a.a.a.a.e(", variationSettings=");
                e5.append(this.f803a.getFontVariationSettings());
                sb.append(e5.toString());
            }
            StringBuilder e6 = c.a.a.a.a.e(", textDir=");
            e6.append(this.f804b);
            sb.append(e6.toString());
            sb.append(", breakStrategy=" + this.f805c);
            sb.append(", hyphenationFrequency=" + this.d);
            sb.append("}");
            return sb.toString();
        }
    }

    @Override // java.lang.CharSequence
    public char charAt(int i) {
        throw null;
    }

    @Override // android.text.Spanned
    public int getSpanEnd(Object obj) {
        throw null;
    }

    @Override // android.text.Spanned
    public int getSpanFlags(Object obj) {
        throw null;
    }

    @Override // android.text.Spanned
    public int getSpanStart(Object obj) {
        throw null;
    }

    @Override // android.text.Spanned
    public <T> T[] getSpans(int i, int i2, Class<T> cls) {
        throw null;
    }

    @Override // java.lang.CharSequence
    public int length() {
        throw null;
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i, int i2, Class cls) {
        throw null;
    }

    @Override // android.text.Spannable
    public void removeSpan(Object obj) {
        if (!(obj instanceof MetricAffectingSpan)) {
            throw null;
        }
        throw new IllegalArgumentException("MetricAffectingSpan can not be removed from PrecomputedText.");
    }

    @Override // android.text.Spannable
    public void setSpan(Object obj, int i, int i2, int i3) {
        if (!(obj instanceof MetricAffectingSpan)) {
            throw null;
        }
        throw new IllegalArgumentException("MetricAffectingSpan can not be set to PrecomputedText.");
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i, int i2) {
        throw null;
    }

    @Override // java.lang.CharSequence
    public String toString() {
        throw null;
    }
}
