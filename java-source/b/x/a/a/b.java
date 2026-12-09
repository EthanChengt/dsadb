package b.x.a.a;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import b.x.a.a.g;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public class b extends f implements Animatable {

    /* renamed from: c, reason: collision with root package name */
    public C0046b f1220c;
    public Context d;
    public ArgbEvaluator e;
    public final Drawable.Callback f;

    public class a implements Drawable.Callback {
        public a() {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
            b.this.invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
            b.this.scheduleSelf(runnable, j);
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            b.this.unscheduleSelf(runnable);
        }
    }

    /* renamed from: b.x.a.a.b$b, reason: collision with other inner class name */
    public static class C0046b extends Drawable.ConstantState {

        /* renamed from: a, reason: collision with root package name */
        public int f1222a;

        /* renamed from: b, reason: collision with root package name */
        public g f1223b;

        /* renamed from: c, reason: collision with root package name */
        public AnimatorSet f1224c;
        public ArrayList<Animator> d;
        public b.e.a<Animator, String> e;

        public C0046b(C0046b c0046b, Drawable.Callback callback, Resources resources) {
            if (c0046b != null) {
                this.f1222a = c0046b.f1222a;
                g gVar = c0046b.f1223b;
                if (gVar != null) {
                    Drawable.ConstantState constantState = gVar.getConstantState();
                    g gVar2 = (g) (resources != null ? constantState.newDrawable(resources) : constantState.newDrawable());
                    this.f1223b = gVar2;
                    gVar2.mutate();
                    this.f1223b = gVar2;
                    gVar2.setCallback(callback);
                    this.f1223b.setBounds(c0046b.f1223b.getBounds());
                    this.f1223b.g = false;
                }
                ArrayList<Animator> arrayList = c0046b.d;
                if (arrayList != null) {
                    int size = arrayList.size();
                    this.d = new ArrayList<>(size);
                    this.e = new b.e.a<>(size);
                    for (int i = 0; i < size; i++) {
                        Animator animator = c0046b.d.get(i);
                        Animator clone = animator.clone();
                        String orDefault = c0046b.e.getOrDefault(animator, null);
                        clone.setTarget(this.f1223b.f1231c.f1242b.p.getOrDefault(orDefault, null));
                        this.d.add(clone);
                        this.e.put(clone, orDefault);
                    }
                    if (this.f1224c == null) {
                        this.f1224c = new AnimatorSet();
                    }
                    this.f1224c.playTogether(this.d);
                }
            }
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f1222a;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }
    }

    public b() {
        this(null, null, null);
    }

    public b(Context context, C0046b c0046b, Resources resources) {
        this.e = null;
        a aVar = new a();
        this.f = aVar;
        this.d = context;
        this.f1220c = new C0046b(null, aVar, null);
    }

    public final void a(Animator animator) {
        ArrayList<Animator> childAnimations;
        if ((animator instanceof AnimatorSet) && (childAnimations = ((AnimatorSet) animator).getChildAnimations()) != null) {
            for (int i = 0; i < childAnimations.size(); i++) {
                a(childAnimations.get(i));
            }
        }
        if (animator instanceof ObjectAnimator) {
            ObjectAnimator objectAnimator = (ObjectAnimator) animator;
            String propertyName = objectAnimator.getPropertyName();
            if ("fillColor".equals(propertyName) || "strokeColor".equals(propertyName)) {
                if (this.e == null) {
                    this.e = new ArgbEvaluator();
                }
                objectAnimator.setEvaluator(this.e);
            }
        }
    }

    @Override // b.x.a.a.f, android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        Drawable drawable = this.f1230b;
        if (drawable == null || Build.VERSION.SDK_INT < 21) {
            return;
        }
        drawable.applyTheme(theme);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.f1230b;
        if (drawable == null || Build.VERSION.SDK_INT < 21) {
            return false;
        }
        return drawable.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f1230b;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        this.f1220c.f1223b.draw(canvas);
        if (this.f1220c.f1224c.isStarted()) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f1230b;
        return drawable != null ? drawable.getAlpha() : this.f1220c.f1223b.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f1230b;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f1220c.f1222a;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.f1230b;
        if (drawable == null) {
            return this.f1220c.f1223b.getColorFilter();
        }
        if (Build.VERSION.SDK_INT >= 21) {
            return drawable.getColorFilter();
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f1230b == null || Build.VERSION.SDK_INT < 24) {
            return null;
        }
        return new c(this.f1230b.getConstantState());
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f1230b;
        return drawable != null ? drawable.getIntrinsicHeight() : this.f1220c.f1223b.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f1230b;
        return drawable != null ? drawable.getIntrinsicWidth() : this.f1220c.f1223b.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f1230b;
        return drawable != null ? drawable.getOpacity() : this.f1220c.f1223b.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        inflate(resources, xmlPullParser, attributeSet, null);
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        XmlResourceParser xmlResourceParser;
        Animator a2;
        g gVar;
        int next;
        int i = Build.VERSION.SDK_INT;
        Drawable drawable = this.f1230b;
        if (drawable != null) {
            if (i >= 21) {
                drawable.inflate(resources, xmlPullParser, attributeSet, theme);
                return;
            } else {
                drawable.inflate(resources, xmlPullParser, attributeSet);
                return;
            }
        }
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if ("animated-vector".equals(name)) {
                    TypedArray k = b.h.c.b.g.k(resources, theme, attributeSet, b.x.a.a.a.e);
                    int resourceId = k.getResourceId(0, 0);
                    if (resourceId != 0) {
                        PorterDuff.Mode mode = g.k;
                        if (i >= 24) {
                            gVar = new g();
                            gVar.f1230b = b.h.c.b.g.c(resources, resourceId, theme);
                            new g.i(gVar.f1230b.getConstantState());
                        } else {
                            try {
                                XmlResourceParser xml = resources.getXml(resourceId);
                                AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
                                do {
                                    next = xml.next();
                                    if (next == 2) {
                                        break;
                                    }
                                } while (next != 1);
                                if (next != 2) {
                                    throw new XmlPullParserException("No start tag found");
                                }
                                gVar = g.a(resources, xml, asAttributeSet, theme);
                            } catch (IOException | XmlPullParserException e) {
                                Log.e("VectorDrawableCompat", "parser error", e);
                                gVar = null;
                            }
                        }
                        gVar.g = false;
                        gVar.setCallback(this.f);
                        g gVar2 = this.f1220c.f1223b;
                        if (gVar2 != null) {
                            gVar2.setCallback(null);
                        }
                        this.f1220c.f1223b = gVar;
                    }
                    k.recycle();
                } else if ("target".equals(name)) {
                    TypedArray obtainAttributes = resources.obtainAttributes(attributeSet, b.x.a.a.a.f);
                    String string = obtainAttributes.getString(0);
                    int resourceId2 = obtainAttributes.getResourceId(1, 0);
                    if (resourceId2 != 0) {
                        Context context = this.d;
                        if (context == null) {
                            obtainAttributes.recycle();
                            throw new IllegalStateException("Context can't be null when inflating animators");
                        }
                        if (i >= 24) {
                            a2 = AnimatorInflater.loadAnimator(context, resourceId2);
                        } else {
                            Resources resources2 = context.getResources();
                            Resources.Theme theme2 = context.getTheme();
                            try {
                                try {
                                    xmlResourceParser = resources2.getAnimation(resourceId2);
                                } catch (Throwable th) {
                                    th = th;
                                    xmlResourceParser = null;
                                }
                            } catch (IOException e2) {
                                e = e2;
                            } catch (XmlPullParserException e3) {
                                e = e3;
                            }
                            try {
                                a2 = b.x.a.a.c.a(context, resources2, theme2, xmlResourceParser, Xml.asAttributeSet(xmlResourceParser), null, 0, 1.0f);
                                xmlResourceParser.close();
                            } catch (IOException e4) {
                                e = e4;
                                Resources.NotFoundException notFoundException = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(resourceId2));
                                notFoundException.initCause(e);
                                throw notFoundException;
                            } catch (XmlPullParserException e5) {
                                e = e5;
                                Resources.NotFoundException notFoundException2 = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(resourceId2));
                                notFoundException2.initCause(e);
                                throw notFoundException2;
                            } catch (Throwable th2) {
                                th = th2;
                                if (xmlResourceParser != null) {
                                    xmlResourceParser.close();
                                }
                                throw th;
                            }
                        }
                        a2.setTarget(this.f1220c.f1223b.f1231c.f1242b.p.getOrDefault(string, null));
                        if (i < 21) {
                            a(a2);
                        }
                        C0046b c0046b = this.f1220c;
                        if (c0046b.d == null) {
                            c0046b.d = new ArrayList<>();
                            this.f1220c.e = new b.e.a<>();
                        }
                        this.f1220c.d.add(a2);
                        this.f1220c.e.put(a2, string);
                    }
                    obtainAttributes.recycle();
                } else {
                    continue;
                }
            }
            eventType = xmlPullParser.next();
        }
        C0046b c0046b2 = this.f1220c;
        if (c0046b2.f1224c == null) {
            c0046b2.f1224c = new AnimatorSet();
        }
        c0046b2.f1224c.playTogether(c0046b2.d);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.f1230b;
        return drawable != null ? drawable.isAutoMirrored() : this.f1220c.f1223b.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        Drawable drawable = this.f1230b;
        return drawable != null ? ((AnimatedVectorDrawable) drawable).isRunning() : this.f1220c.f1224c.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        Drawable drawable = this.f1230b;
        return drawable != null ? drawable.isStateful() : this.f1220c.f1223b.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.f1230b;
        if (drawable != null) {
            drawable.mutate();
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        Drawable drawable = this.f1230b;
        if (drawable != null) {
            drawable.setBounds(rect);
        } else {
            this.f1220c.f1223b.setBounds(rect);
        }
    }

    @Override // b.x.a.a.f, android.graphics.drawable.Drawable
    public boolean onLevelChange(int i) {
        Drawable drawable = this.f1230b;
        return drawable != null ? drawable.setLevel(i) : this.f1220c.f1223b.setLevel(i);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f1230b;
        return drawable != null ? drawable.setState(iArr) : this.f1220c.f1223b.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        Drawable drawable = this.f1230b;
        if (drawable != null) {
            drawable.setAlpha(i);
        } else {
            this.f1220c.f1223b.setAlpha(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        Drawable drawable = this.f1230b;
        if (drawable != null) {
            drawable.setAutoMirrored(z);
            return;
        }
        g gVar = this.f1220c.f1223b;
        Drawable drawable2 = gVar.f1230b;
        if (drawable2 != null) {
            drawable2.setAutoMirrored(z);
        } else {
            gVar.f1231c.e = z;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f1230b;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
            return;
        }
        g gVar = this.f1220c.f1223b;
        Drawable drawable2 = gVar.f1230b;
        if (drawable2 != null) {
            drawable2.setColorFilter(colorFilter);
        } else {
            gVar.e = colorFilter;
            gVar.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable, b.h.d.k.a
    public void setTint(int i) {
        Drawable drawable = this.f1230b;
        if (drawable != null) {
            b.h.b.f.X(drawable, i);
        } else {
            this.f1220c.f1223b.setTint(i);
        }
    }

    @Override // android.graphics.drawable.Drawable, b.h.d.k.a
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f1230b;
        if (drawable != null) {
            b.h.b.f.Y(drawable, colorStateList);
        } else {
            this.f1220c.f1223b.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable, b.h.d.k.a
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f1230b;
        if (drawable != null) {
            b.h.b.f.Z(drawable, mode);
        } else {
            this.f1220c.f1223b.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = this.f1230b;
        if (drawable != null) {
            return drawable.setVisible(z, z2);
        }
        this.f1220c.f1223b.setVisible(z, z2);
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        Drawable drawable = this.f1230b;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).start();
        } else {
            if (this.f1220c.f1224c.isStarted()) {
                return;
            }
            this.f1220c.f1224c.start();
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        Drawable drawable = this.f1230b;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).stop();
        } else {
            this.f1220c.f1224c.end();
        }
    }

    public static class c extends Drawable.ConstantState {

        /* renamed from: a, reason: collision with root package name */
        public final Drawable.ConstantState f1225a;

        public c(Drawable.ConstantState constantState) {
            this.f1225a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f1225a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f1225a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            b bVar = new b(null, null, null);
            Drawable newDrawable = this.f1225a.newDrawable();
            bVar.f1230b = newDrawable;
            newDrawable.setCallback(bVar.f);
            return bVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            b bVar = new b(null, null, null);
            Drawable newDrawable = this.f1225a.newDrawable(resources);
            bVar.f1230b = newDrawable;
            newDrawable.setCallback(bVar.f);
            return bVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            b bVar = new b(null, null, null);
            Drawable newDrawable = this.f1225a.newDrawable(resources, theme);
            bVar.f1230b = newDrawable;
            newDrawable.setCallback(bVar.f);
            return bVar;
        }
    }
}
