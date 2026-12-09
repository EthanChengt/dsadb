package com.didjdk.adbhelper;

import android.view.View;

/**
 * 「取消编辑」对话框的确定按钮监听器（原 smali 类名 MainActivity$b）。
 *
 * 依据 0xe8210..0xe8588：
 *   this.c.setResult(-1)                          // c = MainActivity，RESULT_OK
 *   this.b.a.dismiss()                            // b = c.c.a.a4.h 对话框的底层 Dialog
 *   this.c.f.a()                                  // f 是 ComponentActivity 的 OnBackPressedDispatcher
 */
public class MainActivity$b implements View.OnClickListener {

    public final c.c.a.a4.h b;
    public final MainActivity c;

    public MainActivity$b(MainActivity activity, c.c.a.a4.h dialog) {
        this.c = activity;
        this.b = dialog;
    }

    @Override
    public void onClick(View v) {
        this.c.setResult(-1);
        this.b.a.dismiss();
        this.c.f.a();
    }
}
