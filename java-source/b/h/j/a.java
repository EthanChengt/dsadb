package b.h.j;

import android.os.Build;
import android.os.Bundle;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import b.h.j.w.b;
import b.h.j.w.d;
import com.didjdk.adbhelper.R;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class a {

    /* renamed from: c, reason: collision with root package name */
    public static final View.AccessibilityDelegate f818c = new View.AccessibilityDelegate();

    /* renamed from: a, reason: collision with root package name */
    public final View.AccessibilityDelegate f819a;

    /* renamed from: b, reason: collision with root package name */
    public final View.AccessibilityDelegate f820b;

    /* renamed from: b.h.j.a$a, reason: collision with other inner class name */
    public static final class C0027a extends View.AccessibilityDelegate {

        /* renamed from: a, reason: collision with root package name */
        public final a f821a;

        public C0027a(a aVar) {
            this.f821a = aVar;
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            return this.f821a.a(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public AccessibilityNodeProvider getAccessibilityNodeProvider(View view) {
            b.h.j.w.c b2 = this.f821a.b(view);
            if (b2 != null) {
                return (AccessibilityNodeProvider) b2.f861a;
            }
            return null;
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f821a.c(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            int i;
            int i2 = Build.VERSION.SDK_INT;
            b.h.j.w.b bVar = new b.h.j.w.b(accessibilityNodeInfo);
            WeakHashMap<View, String> weakHashMap = m.f833a;
            Boolean c2 = new n(R.id.nw, Boolean.class, 28).c(view);
            boolean booleanValue = c2 == null ? false : c2.booleanValue();
            if (i2 >= 28) {
                bVar.f853a.setScreenReaderFocusable(booleanValue);
            } else {
                bVar.k(1, booleanValue);
            }
            Boolean c3 = new p(R.id.nu, Boolean.class, 28).c(view);
            boolean booleanValue2 = c3 == null ? false : c3.booleanValue();
            if (i2 >= 28) {
                bVar.f853a.setHeading(booleanValue2);
            } else {
                bVar.k(2, booleanValue2);
            }
            CharSequence c4 = new o(R.id.nv, CharSequence.class, 8, 28).c(view);
            AccessibilityNodeInfo accessibilityNodeInfo2 = bVar.f853a;
            if (i2 >= 28) {
                accessibilityNodeInfo2.setPaneTitle(c4);
            } else {
                accessibilityNodeInfo2.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", c4);
            }
            this.f821a.d(view, bVar);
            CharSequence text = accessibilityNodeInfo.getText();
            if (i2 < 26) {
                bVar.f853a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
                bVar.f853a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
                bVar.f853a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
                bVar.f853a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
                SparseArray sparseArray = (SparseArray) view.getTag(R.id.nt);
                if (sparseArray != null) {
                    ArrayList arrayList = new ArrayList();
                    for (int i3 = 0; i3 < sparseArray.size(); i3++) {
                        if (((WeakReference) sparseArray.valueAt(i3)).get() == null) {
                            arrayList.add(Integer.valueOf(i3));
                        }
                    }
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        sparseArray.remove(((Integer) arrayList.get(i4)).intValue());
                    }
                }
                ClickableSpan[] d = b.h.j.w.b.d(text);
                if (d != null && d.length > 0) {
                    bVar.f().putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY", R.id.s);
                    SparseArray sparseArray2 = (SparseArray) view.getTag(R.id.nt);
                    if (sparseArray2 == null) {
                        sparseArray2 = new SparseArray();
                        view.setTag(R.id.nt, sparseArray2);
                    }
                    for (int i5 = 0; i5 < d.length; i5++) {
                        ClickableSpan clickableSpan = d[i5];
                        int i6 = 0;
                        while (true) {
                            if (i6 >= sparseArray2.size()) {
                                i = b.h.j.w.b.d;
                                b.h.j.w.b.d = i + 1;
                                break;
                            } else {
                                if (clickableSpan.equals((ClickableSpan) ((WeakReference) sparseArray2.valueAt(i6)).get())) {
                                    i = sparseArray2.keyAt(i6);
                                    break;
                                }
                                i6++;
                            }
                        }
                        sparseArray2.put(i, new WeakReference(d[i5]));
                        ClickableSpan clickableSpan2 = d[i5];
                        Spanned spanned = (Spanned) text;
                        bVar.a("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").add(Integer.valueOf(spanned.getSpanStart(clickableSpan2)));
                        bVar.a("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY").add(Integer.valueOf(spanned.getSpanEnd(clickableSpan2)));
                        bVar.a("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY").add(Integer.valueOf(spanned.getSpanFlags(clickableSpan2)));
                        bVar.a("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY").add(Integer.valueOf(i));
                    }
                }
            }
            List list = (List) view.getTag(R.id.ns);
            if (list == null) {
                list = Collections.emptyList();
            }
            for (int i7 = 0; i7 < list.size(); i7++) {
                b.a aVar = (b.a) list.get(i7);
                if (i2 >= 21) {
                    bVar.f853a.addAction((AccessibilityNodeInfo.AccessibilityAction) aVar.f856a);
                }
            }
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f821a.e(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            return this.f821a.f(viewGroup, view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            return this.f821a.g(view, i, bundle);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEvent(View view, int i) {
            this.f821a.h(view, i);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
            this.f821a.i(view, accessibilityEvent);
        }
    }

    public a() {
        this.f819a = f818c;
        this.f820b = new C0027a(this);
    }

    public a(View.AccessibilityDelegate accessibilityDelegate) {
        this.f819a = accessibilityDelegate;
        this.f820b = new C0027a(this);
    }

    public boolean a(View view, AccessibilityEvent accessibilityEvent) {
        return this.f819a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public b.h.j.w.c b(View view) {
        AccessibilityNodeProvider accessibilityNodeProvider = this.f819a.getAccessibilityNodeProvider(view);
        if (accessibilityNodeProvider != null) {
            return new b.h.j.w.c(accessibilityNodeProvider);
        }
        return null;
    }

    public void c(View view, AccessibilityEvent accessibilityEvent) {
        this.f819a.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    public void d(View view, b.h.j.w.b bVar) {
        this.f819a.onInitializeAccessibilityNodeInfo(view, bVar.f853a);
    }

    public void e(View view, AccessibilityEvent accessibilityEvent) {
        this.f819a.onPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public boolean f(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return this.f819a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    public boolean g(View view, int i, Bundle bundle) {
        boolean z;
        WeakReference weakReference;
        boolean z2;
        List list = (List) view.getTag(R.id.ns);
        if (list == null) {
            list = Collections.emptyList();
        }
        boolean z3 = false;
        int i2 = 0;
        while (true) {
            if (i2 >= list.size()) {
                break;
            }
            b.a aVar = (b.a) list.get(i2);
            if (aVar.a() != i) {
                i2++;
            } else if (aVar.d != null) {
                Class<? extends d.a> cls = aVar.f858c;
                if (cls != null) {
                    try {
                        Objects.requireNonNull(cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
                    } catch (Exception e) {
                        Class<? extends d.a> cls2 = aVar.f858c;
                        Log.e("A11yActionCompat", "Failed to execute command with argument class ViewCommandArgument: " + (cls2 == null ? "null" : cls2.getName()), e);
                    }
                }
                BottomSheetBehavior.c cVar = (BottomSheetBehavior.c) aVar.d;
                BottomSheetBehavior.this.I(cVar.f2524a);
                z = true;
            }
        }
        z = false;
        if (!z) {
            z = this.f819a.performAccessibilityAction(view, i, bundle);
        }
        if (z || i != R.id.s) {
            return z;
        }
        int i3 = bundle.getInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", -1);
        SparseArray sparseArray = (SparseArray) view.getTag(R.id.nt);
        if (sparseArray != null && (weakReference = (WeakReference) sparseArray.get(i3)) != null) {
            ClickableSpan clickableSpan = (ClickableSpan) weakReference.get();
            if (clickableSpan != null) {
                ClickableSpan[] d = b.h.j.w.b.d(view.createAccessibilityNodeInfo().getText());
                for (int i4 = 0; d != null && i4 < d.length; i4++) {
                    if (clickableSpan.equals(d[i4])) {
                        z2 = true;
                        break;
                    }
                }
            }
            z2 = false;
            if (z2) {
                clickableSpan.onClick(view);
                z3 = true;
            }
        }
        return z3;
    }

    public void h(View view, int i) {
        this.f819a.sendAccessibilityEvent(view, i);
    }

    public void i(View view, AccessibilityEvent accessibilityEvent) {
        this.f819a.sendAccessibilityEventUnchecked(view, accessibilityEvent);
    }
}
