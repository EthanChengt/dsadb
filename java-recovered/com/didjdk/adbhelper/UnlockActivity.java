package com.didjdk.adbhelper;

import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;

/**
 * UnlockActivity 的 5 个 native。
 *
 * onCreate   依据 0x11c858..0x11e86c
 *   super.onCreate；setContentView(0x7f0c0025，即 R.layout.aa)；r().m(true)（0x11c9dc 压 1）；
 *   v/w/x = findViewById(2131296586/2131296371/2131296370)；
 *   b.s.m.J(this) 为真时 v、x 可见、w 隐藏（0x11ce50→wzr、0x11d038→8），否则相反（0x11d920 分支）；
 *   u = (TextView) findViewById(2131296902)；
 *   四个按钮 2131296362/2131296906/2131296363/2131296364 分别挂 g2/o2/q2/b2 监听器；
 *   "signed_id" 为空时 new Thread(new c.c.a.x1(this)).start()（0x11dff0 是「非空」分支）；
 *   非空时弹 c.c.a.a4.h：文案「由于升级了验证方式…」、确认键「确定」、
 *   次要键「不再提示」挂 c.c.a.r2 监听器后 show()。
 *
 * onOptionsItemSelected  依据 0x122a40..0x122b34：itemId == 16908288（android.R.id.home）→ onBackPressed()，返回 true。
 *
 * x(String)  依据 0x1235a8..0x1247c0：HTTPS GET，8000ms 超时，装 z(conn) 的信任链，
 *   BufferedReader 逐行读入 StringBuilder（不加换行），返回整串；
 *   Exception 时 printStackTrace 返回 null；finally 关流、disconnect。
 *
 * y(String)  依据 0x126e5c..0x127a08：把参数按 UTF-8 写进 filesDir/sign（try-with-resources），
 *   再把 Smu.m(String.valueOf(file.lastModified())) 存进偏好项 "sign"。
 *
 * z(HttpsURLConnection)  依据 0x12a7e4..0x12ae30：
 *   TrustManager[]{ new UnlockActivity$a(this) }；SSLContext.getInstance("TLS").init(null, tms, null)；
 *   SDK_INT > 20 直接 setSSLSocketFactory(ctx.getSocketFactory())，
 *   否则套一层 c.c.a.z3.h（该类是 SSLSocketFactory 的包装）；
 *   最后 setHostnameVerifier(c.c.a.y1.a)。
 */
public class UnlockActivity extends b.b.c.j {

    public static final int y = 0;

    public boolean q;
    public String r;
    public String s;
    public String t;
    public TextView u;
    public View v;
    public View w;
    public View x;

    public UnlockActivity() {
        this.q = false;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(2131492901);

        b.b.c.a bar = r();
        if (bar != null) {
            bar.m(true);
        }

        this.v = findViewById(2131296586);
        this.w = findViewById(2131296371);
        this.x = findViewById(2131296370);

        if (Smu.J(this)) {
            this.v.setVisibility(View.VISIBLE);
            this.x.setVisibility(View.VISIBLE);
            this.w.setVisibility(View.GONE);
        } else {
            this.v.setVisibility(View.GONE);
            this.x.setVisibility(View.GONE);
            this.w.setVisibility(View.VISIBLE);
        }

        this.u = (TextView) findViewById(2131296902);

        findViewById(2131296362).setOnClickListener(new c.c.a.g2(this));
        findViewById(2131296906).setOnClickListener(new c.c.a.o2(this));
        findViewById(2131296363).setOnClickListener(new c.c.a.q2(this));
        findViewById(2131296364).setOnClickListener(new c.c.a.b2(this));

        SharedPreferences sp = Smu.prefs(this);
        String signedId = sp.getString("signed_id", "");
        if (signedId.isEmpty()) {
            new Thread(new c.c.a.x1(this)).start();
        } else {
            c.c.a.a4.h dialog = new c.c.a.a4.h(this);
            dialog.b.setVisibility(View.VISIBLE);
            dialog.b.setText("由于升级了验证方式，旧版本的激活码无法在新版本使用，请输入原来购买激活码的支付单号来解锁高级版。");
            dialog.c("确定");
            c.c.a.r2 listener = new c.c.a.r2(this, dialog);
            dialog.g.setVisibility(View.VISIBLE);
            dialog.g.setText("不再提示");
            dialog.g.setOnClickListener(listener);
            dialog.a.show();
        }
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == 16908288) {
            onBackPressed();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    public final String x(String url) {
        HttpsURLConnection conn = null;
        BufferedReader reader = null;
        try {
            conn = (HttpsURLConnection) new java.net.URL(url).openConnection();
            conn.setRequestMethod("GET");
            conn.setConnectTimeout(8000);
            conn.setReadTimeout(8000);
            z(conn);

            reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                sb.append(line);
            }
            return sb.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            try {
                if (reader != null) {
                    reader.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
            if (conn != null) {
                conn.disconnect();
            }
        }
    }

    public final void y(String content) {
        File file = new File(getFilesDir().getAbsolutePath(), "sign");
        try (OutputStream os = new FileOutputStream(file)) {
            os.write(content.getBytes(StandardCharsets.UTF_8));
            os.flush();
        } catch (Exception e) {
            e.printStackTrace();
        }
        SharedPreferences.Editor ed = Smu.prefs(this).edit();
        ed.putString("sign", Smu.m(String.valueOf(file.lastModified())));
        ed.apply();
    }

    public final void z(HttpsURLConnection conn) {
        try {
            TrustManager[] tms = new TrustManager[]{new UnlockActivity$a(this)};
            SSLContext ctx = SSLContext.getInstance("TLS");
            ctx.init(null, tms, null);
            if (Build.VERSION.SDK_INT > 20) {
                conn.setSSLSocketFactory(ctx.getSocketFactory());
            } else {
                conn.setSSLSocketFactory(new c.c.a.z3.h(ctx.getSocketFactory()));
            }
            conn.setHostnameVerifier(Smu.hostnameVerifier());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
