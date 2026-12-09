package c.c.a;

import android.content.pm.PackageInfo;
import com.didjdk.adbhelper.AppPickerActivity;
import java.text.Collator;
import java.util.Collections;
import java.util.Comparator;
import java.util.Locale;
import java.util.Objects;

/* loaded from: classes.dex */
public class w2 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AppPickerActivity f1953b;

    public class a implements Comparator<PackageInfo> {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Collator f1954b;

        public a(Collator collator) {
            this.f1954b = collator;
        }

        @Override // java.util.Comparator
        public int compare(PackageInfo packageInfo, PackageInfo packageInfo2) {
            return this.f1954b.getCollationKey(packageInfo.applicationInfo.loadLabel(w2.this.f1953b.getPackageManager()).toString()).compareTo(this.f1954b.getCollationKey(packageInfo2.applicationInfo.loadLabel(w2.this.f1953b.getPackageManager()).toString()));
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            w2.this.f1953b.t.setVisibility(8);
            AppPickerActivity appPickerActivity = w2.this.f1953b;
            appPickerActivity.q.setAdapter(appPickerActivity.r);
            w2.this.f1953b.r.f210a.b();
        }
    }

    public w2(AppPickerActivity appPickerActivity) {
        this.f1953b = appPickerActivity;
    }

    @Override // java.lang.Runnable
    public void run() {
        for (PackageInfo packageInfo : this.f1953b.getPackageManager().getInstalledPackages(0)) {
            AppPickerActivity appPickerActivity = this.f1953b;
            int i = AppPickerActivity.u;
            Objects.requireNonNull(appPickerActivity);
            int i2 = packageInfo.applicationInfo.flags;
            boolean z = true;
            boolean z2 = (i2 & 1) == 1;
            boolean z3 = (i2 & 128) == 1;
            if (!z2 && !z3) {
                z = false;
            }
            if (!z) {
                this.f1953b.s.add(packageInfo);
            }
        }
        Collections.sort(this.f1953b.s, new a(Collator.getInstance(Locale.CHINA)));
        this.f1953b.runOnUiThread(new b());
    }
}
