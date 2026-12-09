package b.m.b;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.Fragment;

/* loaded from: classes.dex */
public class p implements LayoutInflater.Factory2 {

    /* renamed from: b, reason: collision with root package name */
    public final r f966b;

    public p(r rVar) {
        this.f966b = rVar;
    }

    @Override // android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z;
        if (l.class.getName().equals(str)) {
            return new l(context, attributeSet, this.f966b);
        }
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.m.a.f902a);
        if (attributeValue == null) {
            attributeValue = obtainStyledAttributes.getString(0);
        }
        int resourceId = obtainStyledAttributes.getResourceId(1, -1);
        String string = obtainStyledAttributes.getString(2);
        obtainStyledAttributes.recycle();
        if (attributeValue != null) {
            ClassLoader classLoader = context.getClassLoader();
            b.e.h<String, Class<?>> hVar = n.f962a;
            try {
                z = Fragment.class.isAssignableFrom(n.b(classLoader, attributeValue));
            } catch (ClassNotFoundException unused) {
                z = false;
            }
            if (z) {
                int id = view != null ? view.getId() : 0;
                if (id == -1 && resourceId == -1 && string == null) {
                    throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                }
                Fragment G = resourceId != -1 ? this.f966b.G(resourceId) : null;
                if (G == null && string != null) {
                    G = this.f966b.H(string);
                }
                if (G == null && id != -1) {
                    G = this.f966b.G(id);
                }
                if (r.M(2)) {
                    StringBuilder e = c.a.a.a.a.e("onCreateView: id=0x");
                    e.append(Integer.toHexString(resourceId));
                    e.append(" fname=");
                    e.append(attributeValue);
                    e.append(" existing=");
                    e.append(G);
                    Log.v("FragmentManager", e.toString());
                }
                if (G == null) {
                    G = this.f966b.K().a(context.getClassLoader(), attributeValue);
                    G.n = true;
                    G.w = resourceId != 0 ? resourceId : id;
                    G.x = id;
                    G.y = string;
                    G.o = true;
                    r rVar = this.f966b;
                    G.s = rVar;
                    o<?> oVar = rVar.n;
                    G.t = oVar;
                    Context context2 = oVar.f965c;
                    G.W(attributeSet, G.f141c);
                    this.f966b.b(G);
                    r rVar2 = this.f966b;
                    rVar2.T(G, rVar2.m);
                } else {
                    if (G.o) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                    }
                    G.o = true;
                    o<?> oVar2 = this.f966b.n;
                    G.t = oVar2;
                    Context context3 = oVar2.f965c;
                    G.W(attributeSet, G.f141c);
                }
                r rVar3 = this.f966b;
                int i = rVar3.m;
                if (i >= 1 || !G.n) {
                    rVar3.T(G, i);
                } else {
                    rVar3.T(G, 1);
                }
                View view2 = G.G;
                if (view2 == null) {
                    throw new IllegalStateException(c.a.a.a.a.p("Fragment ", attributeValue, " did not create a view."));
                }
                if (resourceId != 0) {
                    view2.setId(resourceId);
                }
                if (G.G.getTag() == null) {
                    G.G.setTag(string);
                }
                return G.G;
            }
        }
        return null;
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
