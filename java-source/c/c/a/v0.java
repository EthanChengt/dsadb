package c.c.a;

import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.media.MediaScannerConnection;
import android.os.Build;
import android.view.View;
import androidx.appcompat.app.AlertController;
import b.b.c.i;
import com.didjdk.adbhelper.FeedbackActivity;
import com.didjdk.adbhelper.R;
import java.io.File;
import java.io.FileOutputStream;
import java.util.Objects;

/* loaded from: classes.dex */
public final /* synthetic */ class v0 implements View.OnClickListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FeedbackActivity f1943b;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        final FeedbackActivity feedbackActivity = this.f1943b;
        Objects.requireNonNull(feedbackActivity);
        i.a aVar = new i.a(feedbackActivity);
        aVar.g(View.inflate(feedbackActivity, R.layout.at, null));
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: c.c.a.u0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                FeedbackActivity feedbackActivity2 = FeedbackActivity.this;
                Objects.requireNonNull(feedbackActivity2);
                String str = e3.f1829a;
                File file = new File(str);
                if (file.exists()) {
                    file.delete();
                }
                boolean z = false;
                try {
                    Drawable drawable = Build.VERSION.SDK_INT >= 21 ? feedbackActivity2.getDrawable(R.drawable.ew) : null;
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    Bitmap createBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), drawable.getOpacity() != -1 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
                    Canvas canvas = new Canvas(createBitmap);
                    drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
                    drawable.draw(canvas);
                    createBitmap.compress(Bitmap.CompressFormat.JPEG, 80, fileOutputStream);
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    MediaScannerConnection.scanFile(feedbackActivity2, new String[]{str}, null, null);
                    z = true;
                } catch (Exception unused) {
                }
                StringBuilder sb = new StringBuilder();
                if (z) {
                    sb.append(feedbackActivity2.getString(R.string.g8));
                } else {
                    sb.append(str);
                    str = feedbackActivity2.getString(R.string.g7);
                }
                sb.append(str);
                b.s.m.H(feedbackActivity2, sb.toString());
            }
        };
        AlertController.b bVar = aVar.f303a;
        bVar.g = bVar.f44a.getText(R.string.g6);
        aVar.f303a.h = onClickListener;
        aVar.a().show();
    }
}
