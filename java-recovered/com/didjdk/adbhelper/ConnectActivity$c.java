package com.didjdk.adbhelper;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.List;

/**
 * 拆成独立顶层类（原名 ConnectActivity$c）：下拉框适配器，数据项是历史记录字符串。
 */
public class ConnectActivity$c extends android.widget.ArrayAdapter {
    public final int b;                 // 行布局 R.layout.ax
    public final ConnectActivity c;

    public ConnectActivity$c(ConnectActivity p0, Context p1, int p2, List p3) {
        super(p1, p2, p3);
        this.c = p0;
        this.b = p2;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        String item = (String) getItem(position);
        LayoutInflater inflater = LayoutInflater.from(getContext());
        View v = inflater.inflate(this.b, parent, false);

        ((TextView) v.findViewById(0x7f090247)).setText(item);          // R.id.m2
        ((ImageView) v.findViewById(0x7f0900ef))                        // R.id.a
                .setOnClickListener(new c.c.a.h(this, item));
        return v;
    }
}
