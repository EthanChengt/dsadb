package b.h.j.w;

import android.R;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import b.h.j.w.d;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class b {
    public static int d;

    /* renamed from: a, reason: collision with root package name */
    public final AccessibilityNodeInfo f853a;

    /* renamed from: b, reason: collision with root package name */
    public int f854b = -1;

    /* renamed from: c, reason: collision with root package name */
    public int f855c = -1;

    public static class a {
        public static final a e;
        public static final a f;
        public static final a g;
        public static final a h;
        public static final a i;
        public static final a j;

        /* renamed from: a, reason: collision with root package name */
        public final Object f856a;

        /* renamed from: b, reason: collision with root package name */
        public final int f857b;

        /* renamed from: c, reason: collision with root package name */
        public final Class<? extends d.a> f858c;
        public final d d;

        static {
            int i2 = Build.VERSION.SDK_INT;
            e = new a(1, null);
            f = new a(2, null);
            if (i2 >= 21) {
                new AccessibilityNodeInfo.AccessibilityAction(4, null);
            }
            if (i2 >= 21) {
                new AccessibilityNodeInfo.AccessibilityAction(8, null);
            }
            g = new a(16, null);
            if (i2 >= 21) {
                new AccessibilityNodeInfo.AccessibilityAction(32, null);
            }
            if (i2 >= 21) {
                new AccessibilityNodeInfo.AccessibilityAction(64, null);
            }
            if (i2 >= 21) {
                new AccessibilityNodeInfo.AccessibilityAction(128, null);
            }
            if (i2 >= 21) {
                new AccessibilityNodeInfo.AccessibilityAction(256, null);
            }
            if (i2 >= 21) {
                new AccessibilityNodeInfo.AccessibilityAction(512, null);
            }
            if (i2 >= 21) {
                new AccessibilityNodeInfo.AccessibilityAction(1024, null);
            }
            if (i2 >= 21) {
                new AccessibilityNodeInfo.AccessibilityAction(2048, null);
            }
            if (i2 >= 21) {
                new AccessibilityNodeInfo.AccessibilityAction(4096, null);
            }
            if (i2 >= 21) {
                new AccessibilityNodeInfo.AccessibilityAction(8192, null);
            }
            if (i2 >= 21) {
                new AccessibilityNodeInfo.AccessibilityAction(16384, null);
            }
            if (i2 >= 21) {
                new AccessibilityNodeInfo.AccessibilityAction(32768, null);
            }
            if (i2 >= 21) {
                new AccessibilityNodeInfo.AccessibilityAction(65536, null);
            }
            if (i2 >= 21) {
                new AccessibilityNodeInfo.AccessibilityAction(131072, null);
            }
            h = new a(262144, null);
            i = new a(524288, null);
            j = new a(1048576, null);
            if (i2 >= 21) {
                new AccessibilityNodeInfo.AccessibilityAction(2097152, null);
            }
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction = i2 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN : null;
            if (i2 >= 21 && accessibilityAction == null) {
                new AccessibilityNodeInfo.AccessibilityAction(R.id.accessibilityActionShowOnScreen, null);
            }
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction2 = i2 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION : null;
            if (i2 >= 21 && accessibilityAction2 == null) {
                new AccessibilityNodeInfo.AccessibilityAction(R.id.accessibilityActionScrollToPosition, null);
            }
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction3 = i2 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP : null;
            if (i2 >= 21 && accessibilityAction3 == null) {
                new AccessibilityNodeInfo.AccessibilityAction(R.id.accessibilityActionScrollUp, null);
            }
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction4 = i2 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT : null;
            if (i2 >= 21 && accessibilityAction4 == null) {
                new AccessibilityNodeInfo.AccessibilityAction(R.id.accessibilityActionScrollLeft, null);
            }
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction5 = i2 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN : null;
            if (i2 >= 21 && accessibilityAction5 == null) {
                new AccessibilityNodeInfo.AccessibilityAction(R.id.accessibilityActionScrollDown, null);
            }
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction6 = i2 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT : null;
            if (i2 >= 21 && accessibilityAction6 == null) {
                new AccessibilityNodeInfo.AccessibilityAction(R.id.accessibilityActionScrollRight, null);
            }
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction7 = i2 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK : null;
            if (i2 >= 21 && accessibilityAction7 == null) {
                new AccessibilityNodeInfo.AccessibilityAction(R.id.accessibilityActionContextClick, null);
            }
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction8 = i2 >= 24 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS : null;
            if (i2 >= 21 && accessibilityAction8 == null) {
                new AccessibilityNodeInfo.AccessibilityAction(R.id.accessibilityActionSetProgress, null);
            }
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction9 = i2 >= 26 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW : null;
            if (i2 >= 21 && accessibilityAction9 == null) {
                new AccessibilityNodeInfo.AccessibilityAction(R.id.accessibilityActionMoveWindow, null);
            }
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction10 = i2 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP : null;
            if (i2 >= 21 && accessibilityAction10 == null) {
                new AccessibilityNodeInfo.AccessibilityAction(R.id.accessibilityActionShowTooltip, null);
            }
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction11 = i2 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP : null;
            if (i2 < 21 || accessibilityAction11 != null) {
                return;
            }
            new AccessibilityNodeInfo.AccessibilityAction(R.id.accessibilityActionHideTooltip, null);
        }

        public a(int i2, CharSequence charSequence) {
            this(null, i2, null, null, null);
        }

        public a(Object obj, int i2, CharSequence charSequence, d dVar, Class<? extends d.a> cls) {
            this.f857b = i2;
            this.d = dVar;
            this.f856a = Build.VERSION.SDK_INT >= 21 ? new AccessibilityNodeInfo.AccessibilityAction(i2, charSequence) : null;
            this.f858c = cls;
        }

        public int a() {
            if (Build.VERSION.SDK_INT >= 21) {
                return ((AccessibilityNodeInfo.AccessibilityAction) this.f856a).getId();
            }
            return 0;
        }
    }

    /* renamed from: b.h.j.w.b$b, reason: collision with other inner class name */
    public static class C0028b {

        /* renamed from: a, reason: collision with root package name */
        public final Object f859a;

        public C0028b(Object obj) {
            this.f859a = obj;
        }
    }

    public static class c {

        /* renamed from: a, reason: collision with root package name */
        public final Object f860a;

        public c(Object obj) {
            this.f860a = obj;
        }

        public static c a(int i, int i2, int i3, int i4, boolean z, boolean z2) {
            return Build.VERSION.SDK_INT >= 21 ? new c(AccessibilityNodeInfo.CollectionItemInfo.obtain(i, i2, i3, i4, z, z2)) : new c(AccessibilityNodeInfo.CollectionItemInfo.obtain(i, i2, i3, i4, z));
        }
    }

    public b(AccessibilityNodeInfo accessibilityNodeInfo) {
        this.f853a = accessibilityNodeInfo;
    }

    public static ClickableSpan[] d(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            return (ClickableSpan[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ClickableSpan.class);
        }
        return null;
    }

    public final List<Integer> a(String str) {
        ArrayList<Integer> integerArrayList = this.f853a.getExtras().getIntegerArrayList(str);
        if (integerArrayList != null) {
            return integerArrayList;
        }
        ArrayList<Integer> arrayList = new ArrayList<>();
        this.f853a.getExtras().putIntegerArrayList(str, arrayList);
        return arrayList;
    }

    public int b() {
        return this.f853a.getActions();
    }

    public CharSequence c() {
        return this.f853a.getClassName();
    }

    public CharSequence e() {
        return this.f853a.getContentDescription();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f853a;
        if (accessibilityNodeInfo == null) {
            if (bVar.f853a != null) {
                return false;
            }
        } else if (!accessibilityNodeInfo.equals(bVar.f853a)) {
            return false;
        }
        return this.f855c == bVar.f855c && this.f854b == bVar.f854b;
    }

    public Bundle f() {
        return this.f853a.getExtras();
    }

    public CharSequence g() {
        if (!(!a("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").isEmpty())) {
            return this.f853a.getText();
        }
        List<Integer> a2 = a("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
        List<Integer> a3 = a("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
        List<Integer> a4 = a("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
        List<Integer> a5 = a("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
        SpannableString spannableString = new SpannableString(TextUtils.substring(this.f853a.getText(), 0, this.f853a.getText().length()));
        for (int i = 0; i < a2.size(); i++) {
            spannableString.setSpan(new b.h.j.w.a(a5.get(i).intValue(), this, f().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY")), a2.get(i).intValue(), a3.get(i).intValue(), a4.get(i).intValue());
        }
        return spannableString;
    }

    public boolean h() {
        return this.f853a.isEnabled();
    }

    public int hashCode() {
        AccessibilityNodeInfo accessibilityNodeInfo = this.f853a;
        if (accessibilityNodeInfo == null) {
            return 0;
        }
        return accessibilityNodeInfo.hashCode();
    }

    public boolean i() {
        return this.f853a.isFocusable();
    }

    public boolean j(a aVar) {
        if (Build.VERSION.SDK_INT >= 21) {
            return this.f853a.removeAction((AccessibilityNodeInfo.AccessibilityAction) aVar.f856a);
        }
        return false;
    }

    public final void k(int i, boolean z) {
        Bundle f = f();
        if (f != null) {
            int i2 = f.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (i ^ (-1));
            if (!z) {
                i = 0;
            }
            f.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", i | i2);
        }
    }

    public void l(Object obj) {
        this.f853a.setCollectionInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionInfo) ((C0028b) obj).f859a);
    }

    public void m(Object obj) {
        this.f853a.setCollectionItemInfo((AccessibilityNodeInfo.CollectionItemInfo) ((c) obj).f860a);
    }

    public void n(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f853a.setHintText(charSequence);
        } else {
            this.f853a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.HINT_TEXT_KEY", charSequence);
        }
    }

    public void o(View view) {
        this.f854b = -1;
        this.f853a.setParent(view);
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        Rect rect = new Rect();
        this.f853a.getBoundsInParent(rect);
        sb.append("; boundsInParent: " + rect);
        this.f853a.getBoundsInScreen(rect);
        sb.append("; boundsInScreen: " + rect);
        sb.append("; packageName: ");
        sb.append(this.f853a.getPackageName());
        sb.append("; className: ");
        sb.append(c());
        sb.append("; text: ");
        sb.append(g());
        sb.append("; contentDescription: ");
        sb.append(e());
        sb.append("; viewId: ");
        sb.append(this.f853a.getViewIdResourceName());
        sb.append("; checkable: ");
        sb.append(this.f853a.isCheckable());
        sb.append("; checked: ");
        sb.append(this.f853a.isChecked());
        sb.append("; focusable: ");
        sb.append(i());
        sb.append("; focused: ");
        sb.append(this.f853a.isFocused());
        sb.append("; selected: ");
        sb.append(this.f853a.isSelected());
        sb.append("; clickable: ");
        sb.append(this.f853a.isClickable());
        sb.append("; longClickable: ");
        sb.append(this.f853a.isLongClickable());
        sb.append("; enabled: ");
        sb.append(h());
        sb.append("; password: ");
        sb.append(this.f853a.isPassword());
        sb.append("; scrollable: " + this.f853a.isScrollable());
        sb.append("; [");
        int b2 = b();
        while (b2 != 0) {
            int numberOfTrailingZeros = 1 << Integer.numberOfTrailingZeros(b2);
            b2 &= numberOfTrailingZeros ^ (-1);
            if (numberOfTrailingZeros == 1) {
                str = "ACTION_FOCUS";
            } else if (numberOfTrailingZeros != 2) {
                switch (numberOfTrailingZeros) {
                    case 4:
                        str = "ACTION_SELECT";
                        break;
                    case 8:
                        str = "ACTION_CLEAR_SELECTION";
                        break;
                    case 16:
                        str = "ACTION_CLICK";
                        break;
                    case 32:
                        str = "ACTION_LONG_CLICK";
                        break;
                    case 64:
                        str = "ACTION_ACCESSIBILITY_FOCUS";
                        break;
                    case 128:
                        str = "ACTION_CLEAR_ACCESSIBILITY_FOCUS";
                        break;
                    case 256:
                        str = "ACTION_NEXT_AT_MOVEMENT_GRANULARITY";
                        break;
                    case 512:
                        str = "ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY";
                        break;
                    case 1024:
                        str = "ACTION_NEXT_HTML_ELEMENT";
                        break;
                    case 2048:
                        str = "ACTION_PREVIOUS_HTML_ELEMENT";
                        break;
                    case 4096:
                        str = "ACTION_SCROLL_FORWARD";
                        break;
                    case 8192:
                        str = "ACTION_SCROLL_BACKWARD";
                        break;
                    case 16384:
                        str = "ACTION_COPY";
                        break;
                    case 32768:
                        str = "ACTION_PASTE";
                        break;
                    case 65536:
                        str = "ACTION_CUT";
                        break;
                    case 131072:
                        str = "ACTION_SET_SELECTION";
                        break;
                    default:
                        str = "ACTION_UNKNOWN";
                        break;
                }
            } else {
                str = "ACTION_CLEAR_FOCUS";
            }
            sb.append(str);
            if (b2 != 0) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
