package androidx.preference;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import b.h.c.a;
import b.h.c.b.g;
import b.h.j.w.b;
import b.s.l;
import com.didjdk.adbhelper.R;

/* loaded from: classes.dex */
public class PreferenceCategory extends PreferenceGroup {
    public PreferenceCategory(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, g.a(context, R.attr.ni, android.R.attr.preferenceCategoryStyle), 0);
    }

    @Override // androidx.preference.Preference
    public boolean F() {
        return !super.k();
    }

    @Override // androidx.preference.Preference
    public boolean k() {
        return false;
    }

    @Override // androidx.preference.Preference
    public void p(l lVar) {
        TextView textView;
        super.p(lVar);
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            lVar.f205a.setAccessibilityHeading(true);
            return;
        }
        if (i < 21) {
            TypedValue typedValue = new TypedValue();
            if (this.f170b.getTheme().resolveAttribute(R.attr.dp, typedValue, true) && (textView = (TextView) lVar.w(android.R.id.title)) != null) {
                if (textView.getCurrentTextColor() != a.b(this.f170b, R.color.e3)) {
                    return;
                }
                textView.setTextColor(typedValue.data);
            }
        }
    }

    @Override // androidx.preference.Preference
    @Deprecated
    public void u(b bVar) {
        int i = Build.VERSION.SDK_INT;
        if (i < 28) {
            AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = bVar.f853a.getCollectionItemInfo();
            b.c cVar = collectionItemInfo != null ? new b.c(collectionItemInfo) : null;
            if (cVar == null) {
                return;
            }
            bVar.m(b.c.a(((AccessibilityNodeInfo.CollectionItemInfo) cVar.f860a).getRowIndex(), ((AccessibilityNodeInfo.CollectionItemInfo) cVar.f860a).getRowSpan(), ((AccessibilityNodeInfo.CollectionItemInfo) cVar.f860a).getColumnIndex(), ((AccessibilityNodeInfo.CollectionItemInfo) cVar.f860a).getColumnSpan(), true, i >= 21 ? ((AccessibilityNodeInfo.CollectionItemInfo) cVar.f860a).isSelected() : false));
        }
    }
}
