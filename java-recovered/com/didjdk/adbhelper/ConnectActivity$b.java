package com.didjdk.adbhelper;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.List;

/**
 * 拆成独立顶层类（原名 ConnectActivity$b）：设备列表适配器，数据项是 c.c.a.w3.a。
 */
public class ConnectActivity$b extends android.widget.ArrayAdapter {
    public final int b;                 // 行布局 R.layout.ap
    public final ConnectActivity c;

    public ConnectActivity$b(ConnectActivity p0, Context p1, int p2, List p3) {
        super(p1, p2, p3);
        this.c = p0;
        this.b = p2;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        c.c.a.w3.a item = (c.c.a.w3.a) getItem(position);
        LayoutInflater inflater = LayoutInflater.from(getContext());
        View v = inflater.inflate(this.b, parent, false);

        ImageView icon = (ImageView) v.findViewById(0x7f09010d);        // R.id.gk
        if (item.a.equals(this.c.r)) {
            icon.setImageResource(0x7f080102);
        } else {
            icon.setImageResource(0x7f080102);
        }

        // 上行 R.id.qb（0x7f090275，16sp）= 设备型号；下行 R.id.qa（0x7f090274）= 地址。
        // 依据 0x6c6e4（findViewById gk+0x168=qb）→ 0x6c930 setText(item.c)，
        //      0x6c7c8（gk+0x167=qa）→ 0x6caa8 比较 item.a 与 this.c.r → 0x6cb58 setText：
        //      item.a 与 act.r（本机 adb 端口 localhost:5008）相等时下行写常量 "USB"，否则写 item.a。
        TextView title = (TextView) v.findViewById(0x7f090275);         // R.id.qb
        title.setText(item.c);

        TextView subtitle = (TextView) v.findViewById(0x7f090274);      // R.id.qa
        subtitle.setText(item.a.equals(this.c.r) ? "USB" : item.a);
        return v;
    }
}
