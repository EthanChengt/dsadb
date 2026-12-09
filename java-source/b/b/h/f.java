package b.b.h;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import b.b.h.i.i;
import b.b.h.i.j;
import b.b.i.e0;
import b.b.i.x0;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public class f extends MenuInflater {
    public static final Class<?>[] e;
    public static final Class<?>[] f;

    /* renamed from: a, reason: collision with root package name */
    public final Object[] f389a;

    /* renamed from: b, reason: collision with root package name */
    public final Object[] f390b;

    /* renamed from: c, reason: collision with root package name */
    public Context f391c;
    public Object d;

    public static class a implements MenuItem.OnMenuItemClickListener {
        public static final Class<?>[] d = {MenuItem.class};

        /* renamed from: b, reason: collision with root package name */
        public Object f392b;

        /* renamed from: c, reason: collision with root package name */
        public Method f393c;

        public a(Object obj, String str) {
            this.f392b = obj;
            Class<?> cls = obj.getClass();
            try {
                this.f393c = cls.getMethod(str, d);
            } catch (Exception e) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
                inflateException.initCause(e);
                throw inflateException;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            try {
                if (this.f393c.getReturnType() == Boolean.TYPE) {
                    return ((Boolean) this.f393c.invoke(this.f392b, menuItem)).booleanValue();
                }
                this.f393c.invoke(this.f392b, menuItem);
                return true;
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }

    public class b {
        public b.h.j.b A;
        public CharSequence B;
        public CharSequence C;

        /* renamed from: a, reason: collision with root package name */
        public Menu f394a;
        public boolean h;
        public int i;
        public int j;
        public CharSequence k;
        public CharSequence l;
        public int m;
        public char n;
        public int o;
        public char p;
        public int q;
        public int r;
        public boolean s;
        public boolean t;
        public boolean u;
        public int v;
        public int w;
        public String x;
        public String y;
        public String z;
        public ColorStateList D = null;
        public PorterDuff.Mode E = null;

        /* renamed from: b, reason: collision with root package name */
        public int f395b = 0;

        /* renamed from: c, reason: collision with root package name */
        public int f396c = 0;
        public int d = 0;
        public int e = 0;
        public boolean f = true;
        public boolean g = true;

        public b(Menu menu) {
            this.f394a = menu;
        }

        public SubMenu a() {
            this.h = true;
            SubMenu addSubMenu = this.f394a.addSubMenu(this.f395b, this.i, this.j, this.k);
            c(addSubMenu.getItem());
            return addSubMenu;
        }

        public final <T> T b(String str, Class<?>[] clsArr, Object[] objArr) {
            try {
                Constructor<?> constructor = Class.forName(str, false, f.this.f391c.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return (T) constructor.newInstance(objArr);
            } catch (Exception e) {
                Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e);
                return null;
            }
        }

        public final void c(MenuItem menuItem) {
            int i = Build.VERSION.SDK_INT;
            boolean z = false;
            menuItem.setChecked(this.s).setVisible(this.t).setEnabled(this.u).setCheckable(this.r >= 1).setTitleCondensed(this.l).setIcon(this.m);
            int i2 = this.v;
            if (i2 >= 0) {
                menuItem.setShowAsAction(i2);
            }
            if (this.z != null) {
                if (f.this.f391c.isRestricted()) {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
                f fVar = f.this;
                if (fVar.d == null) {
                    fVar.d = fVar.a(fVar.f391c);
                }
                menuItem.setOnMenuItemClickListener(new a(fVar.d, this.z));
            }
            boolean z2 = menuItem instanceof i;
            if (z2) {
            }
            if (this.r >= 2) {
                if (z2) {
                    ((i) menuItem).k(true);
                } else if (menuItem instanceof j) {
                    j jVar = (j) menuItem;
                    try {
                        if (jVar.e == null) {
                            jVar.e = jVar.d.getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
                        }
                        jVar.e.invoke(jVar.d, Boolean.TRUE);
                    } catch (Exception e) {
                        Log.w("MenuItemWrapper", "Error while calling setExclusiveCheckable", e);
                    }
                }
            }
            String str = this.x;
            if (str != null) {
                menuItem.setActionView((View) b(str, f.e, f.this.f389a));
                z = true;
            }
            int i3 = this.w;
            if (i3 > 0) {
                if (z) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
                } else {
                    menuItem.setActionView(i3);
                }
            }
            b.h.j.b bVar = this.A;
            if (bVar != null) {
                if (menuItem instanceof b.h.e.a.b) {
                    ((b.h.e.a.b) menuItem).a(bVar);
                } else {
                    Log.w("MenuItemCompat", "setActionProvider: item does not implement SupportMenuItem; ignoring");
                }
            }
            CharSequence charSequence = this.B;
            boolean z3 = menuItem instanceof b.h.e.a.b;
            if (z3) {
                ((b.h.e.a.b) menuItem).setContentDescription(charSequence);
            } else if (i >= 26) {
                menuItem.setContentDescription(charSequence);
            }
            CharSequence charSequence2 = this.C;
            if (z3) {
                ((b.h.e.a.b) menuItem).setTooltipText(charSequence2);
            } else if (i >= 26) {
                menuItem.setTooltipText(charSequence2);
            }
            char c2 = this.n;
            int i4 = this.o;
            if (z3) {
                ((b.h.e.a.b) menuItem).setAlphabeticShortcut(c2, i4);
            } else if (i >= 26) {
                menuItem.setAlphabeticShortcut(c2, i4);
            }
            char c3 = this.p;
            int i5 = this.q;
            if (z3) {
                ((b.h.e.a.b) menuItem).setNumericShortcut(c3, i5);
            } else if (i >= 26) {
                menuItem.setNumericShortcut(c3, i5);
            }
            PorterDuff.Mode mode = this.E;
            if (mode != null) {
                if (z3) {
                    ((b.h.e.a.b) menuItem).setIconTintMode(mode);
                } else if (i >= 26) {
                    menuItem.setIconTintMode(mode);
                }
            }
            ColorStateList colorStateList = this.D;
            if (colorStateList != null) {
                if (z3) {
                    ((b.h.e.a.b) menuItem).setIconTintList(colorStateList);
                } else if (i >= 26) {
                    menuItem.setIconTintList(colorStateList);
                }
            }
        }
    }

    static {
        Class<?>[] clsArr = {Context.class};
        e = clsArr;
        f = clsArr;
    }

    public f(Context context) {
        super(context);
        this.f391c = context;
        Object[] objArr = {context};
        this.f389a = objArr;
        this.f390b = objArr;
    }

    public final Object a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) {
        b.h.j.b bVar;
        ColorStateList colorStateList;
        b bVar2 = new b(menu);
        int eventType = xmlPullParser.getEventType();
        while (true) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (!name.equals("menu")) {
                    throw new RuntimeException(c.a.a.a.a.o("Expecting menu, got ", name));
                }
                eventType = xmlPullParser.next();
            } else {
                eventType = xmlPullParser.next();
                if (eventType == 1) {
                    break;
                }
            }
        }
        boolean z = false;
        boolean z2 = false;
        String str = null;
        while (!z) {
            if (eventType == 1) {
                throw new RuntimeException("Unexpected end of document");
            }
            if (eventType != 2) {
                if (eventType == 3) {
                    String name2 = xmlPullParser.getName();
                    if (z2 && name2.equals(str)) {
                        str = null;
                        z2 = false;
                    } else if (name2.equals("group")) {
                        bVar2.f395b = 0;
                        bVar2.f396c = 0;
                        bVar2.d = 0;
                        bVar2.e = 0;
                        bVar2.f = true;
                        bVar2.g = true;
                    } else if (name2.equals("item")) {
                        if (!bVar2.h) {
                            b.h.j.b bVar3 = bVar2.A;
                            if (bVar3 == null || !bVar3.a()) {
                                bVar2.h = true;
                                bVar2.c(bVar2.f394a.add(bVar2.f395b, bVar2.i, bVar2.j, bVar2.k));
                            } else {
                                bVar2.a();
                            }
                        }
                    } else if (name2.equals("menu")) {
                        z = true;
                    }
                }
            } else if (!z2) {
                String name3 = xmlPullParser.getName();
                if (name3.equals("group")) {
                    TypedArray obtainStyledAttributes = f.this.f391c.obtainStyledAttributes(attributeSet, b.b.b.p);
                    bVar2.f395b = obtainStyledAttributes.getResourceId(1, 0);
                    bVar2.f396c = obtainStyledAttributes.getInt(3, 0);
                    bVar2.d = obtainStyledAttributes.getInt(4, 0);
                    bVar2.e = obtainStyledAttributes.getInt(5, 0);
                    bVar2.f = obtainStyledAttributes.getBoolean(2, true);
                    bVar2.g = obtainStyledAttributes.getBoolean(0, true);
                    obtainStyledAttributes.recycle();
                } else if (name3.equals("item")) {
                    x0 p = x0.p(f.this.f391c, attributeSet, b.b.b.q);
                    bVar2.i = p.l(2, 0);
                    bVar2.j = (p.j(5, bVar2.f396c) & (-65536)) | (p.j(6, bVar2.d) & 65535);
                    bVar2.k = p.n(7);
                    bVar2.l = p.n(8);
                    bVar2.m = p.l(0, 0);
                    String m = p.m(9);
                    bVar2.n = m == null ? (char) 0 : m.charAt(0);
                    bVar2.o = p.j(16, 4096);
                    String m2 = p.m(10);
                    bVar2.p = m2 == null ? (char) 0 : m2.charAt(0);
                    bVar2.q = p.j(20, 4096);
                    bVar2.r = p.o(11) ? p.a(11, false) : bVar2.e;
                    bVar2.s = p.a(3, false);
                    bVar2.t = p.a(4, bVar2.f);
                    bVar2.u = p.a(1, bVar2.g);
                    bVar2.v = p.j(21, -1);
                    bVar2.z = p.m(12);
                    bVar2.w = p.l(13, 0);
                    bVar2.x = p.m(15);
                    String m3 = p.m(14);
                    bVar2.y = m3;
                    boolean z3 = m3 != null;
                    if (z3 && bVar2.w == 0 && bVar2.x == null) {
                        bVar = (b.h.j.b) bVar2.b(m3, f, f.this.f390b);
                    } else {
                        if (z3) {
                            Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                        }
                        bVar = null;
                    }
                    bVar2.A = bVar;
                    bVar2.B = p.n(17);
                    bVar2.C = p.n(22);
                    if (p.o(19)) {
                        bVar2.E = e0.d(p.j(19, -1), bVar2.E);
                        colorStateList = null;
                    } else {
                        colorStateList = null;
                        bVar2.E = null;
                    }
                    if (p.o(18)) {
                        colorStateList = p.c(18);
                    }
                    bVar2.D = colorStateList;
                    p.f578b.recycle();
                    bVar2.h = false;
                } else if (name3.equals("menu")) {
                    b(xmlPullParser, attributeSet, bVar2.a());
                } else {
                    z2 = true;
                    str = name3;
                }
            }
            eventType = xmlPullParser.next();
        }
    }

    @Override // android.view.MenuInflater
    public void inflate(int i, Menu menu) {
        if (!(menu instanceof b.h.e.a.a)) {
            super.inflate(i, menu);
            return;
        }
        XmlResourceParser xmlResourceParser = null;
        try {
            try {
                try {
                    xmlResourceParser = this.f391c.getResources().getLayout(i);
                    b(xmlResourceParser, Xml.asAttributeSet(xmlResourceParser), menu);
                    xmlResourceParser.close();
                } catch (XmlPullParserException e2) {
                    throw new InflateException("Error inflating menu XML", e2);
                }
            } catch (IOException e3) {
                throw new InflateException("Error inflating menu XML", e3);
            }
        } catch (Throwable th) {
            if (xmlResourceParser != null) {
                xmlResourceParser.close();
            }
            throw th;
        }
    }
}
