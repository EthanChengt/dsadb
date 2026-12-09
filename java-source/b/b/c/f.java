package b.b.c;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import androidx.appcompat.app.AlertController;

/* loaded from: classes.dex */
public class f extends ArrayAdapter<CharSequence> {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AlertController.RecycleListView f297b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AlertController.b f298c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(AlertController.b bVar, Context context, int i, int i2, CharSequence[] charSequenceArr, AlertController.RecycleListView recycleListView) {
        super(context, i, i2, charSequenceArr);
        this.f298c = bVar;
        this.f297b = recycleListView;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        View view2 = super.getView(i, view, viewGroup);
        boolean[] zArr = this.f298c.p;
        if (zArr != null && zArr[i]) {
            this.f297b.setItemChecked(i, true);
        }
        return view2;
    }
}
