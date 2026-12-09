package c.b.a.m.w.e;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import b.h.c.b.g;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static volatile boolean f1639a = true;

    public static Drawable a(Context context, Context context2, int i, Resources.Theme theme) {
        try {
            if (f1639a) {
                return b.b.d.a.a.b(theme != null ? new b.b.h.c(context2, theme) : context2, i);
            }
        } catch (Resources.NotFoundException unused) {
        } catch (IllegalStateException e) {
            if (context.getPackageName().equals(context2.getPackageName())) {
                throw e;
            }
            return b.h.c.a.c(context2, i);
        } catch (NoClassDefFoundError unused2) {
            f1639a = false;
        }
        if (theme == null) {
            theme = context2.getTheme();
        }
        return g.c(context2.getResources(), i, theme);
    }
}
