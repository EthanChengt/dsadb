package c.c.a;

import android.content.Intent;
import android.content.SharedPreferences;
import android.view.View;
import com.didjdk.adbhelper.FilePickerActivity;
import com.didjdk.adbhelper.R;
import java.io.File;
import java.util.Objects;

/* loaded from: classes.dex */
public class l3 implements View.OnClickListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FilePickerActivity.g f1877b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FilePickerActivity.f f1878c;

    public class a implements View.OnClickListener {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ File f1879b;

        public a(File file) {
            this.f1879b = file;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Intent intent = new Intent();
            SharedPreferences.Editor edit = b.s.j.a(FilePickerActivity.this).edit();
            StringBuilder e = c.a.a.a.a.e("last_used_directory");
            e.append(FilePickerActivity.this.q);
            edit.putString(e.toString(), FilePickerActivity.this.w).apply();
            intent.putExtra("selectedAPK_return", this.f1879b.getAbsolutePath());
            FilePickerActivity.this.setResult(3, intent);
            FilePickerActivity.this.finish();
        }
    }

    public l3(FilePickerActivity.f fVar, FilePickerActivity.g gVar) {
        this.f1878c = fVar;
        this.f1877b = gVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int e = this.f1877b.e();
        File file = FilePickerActivity.this.v[e];
        if (file.isDirectory()) {
            FilePickerActivity filePickerActivity = FilePickerActivity.this;
            Objects.requireNonNull(filePickerActivity);
            filePickerActivity.w = file.getAbsolutePath();
            filePickerActivity.x = new File(filePickerActivity.w);
            filePickerActivity.B();
            filePickerActivity.t.scrollToPosition(0);
            FilePickerActivity.this.z.add(Integer.valueOf(e + 5));
            return;
        }
        FilePickerActivity filePickerActivity2 = FilePickerActivity.this;
        int i = filePickerActivity2.q;
        if (i == 3) {
            c.c.a.a4.h hVar = new c.c.a.a4.h(filePickerActivity2);
            hVar.e(FilePickerActivity.this.getString(R.string.ha) + file.getName() + "?");
            hVar.b(FilePickerActivity.this.getString(R.string.aq));
            hVar.c(FilePickerActivity.this.getString(R.string.eg));
            hVar.e.setOnClickListener(new a(file));
            hVar.f1795a.show();
            return;
        }
        if (i != 4) {
            filePickerActivity2.y.put(e, !r0.get(e));
            this.f1878c.d(e);
            return;
        }
        Intent intent = new Intent();
        SharedPreferences.Editor edit = b.s.j.a(FilePickerActivity.this).edit();
        StringBuilder e2 = c.a.a.a.a.e("last_used_directory");
        e2.append(FilePickerActivity.this.q);
        edit.putString(e2.toString(), FilePickerActivity.this.w).apply();
        intent.putExtra("selectedFile_return", file.getAbsolutePath());
        FilePickerActivity.this.setResult(4, intent);
        FilePickerActivity.this.finish();
    }
}
