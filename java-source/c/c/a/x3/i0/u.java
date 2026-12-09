package c.c.a.x3.i0;

import java.io.File;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class u {

    /* renamed from: a, reason: collision with root package name */
    public String f2016a;

    /* renamed from: b, reason: collision with root package name */
    public long f2017b;

    /* renamed from: c, reason: collision with root package name */
    public String f2018c;
    public String d;
    public boolean e;
    public boolean f;
    public boolean g;
    public String h;
    public String i;
    public int j;
    public int k;
    public long l;
    public long m;
    public int n;
    public String o;
    public File p;

    public u() {
        this.h = "";
    }

    public u(JSONObject jSONObject) {
        this.h = "";
        this.f2018c = jSONObject.optString("package");
        this.f2016a = jSONObject.optString("apkPath");
        this.f2017b = jSONObject.optLong("apkSize");
        this.d = jSONObject.optString("label");
        this.e = jSONObject.optBoolean("hasIcon");
        this.n = jSONObject.optInt("flags");
        this.f = jSONObject.optBoolean("enabled");
        this.i = jSONObject.optString("versionName");
        jSONObject.optInt("versionCode");
        this.j = jSONObject.optInt("minSdkVersion");
        this.k = jSONObject.optInt("targetSdkVersion");
        this.l = jSONObject.optLong("firstInstallTime");
        this.m = jSONObject.optLong("lastUpdateTime");
        this.h = jSONObject.optString("mainActivity");
        jSONObject.optString("permission");
        this.g = (this.n & 1) != 0;
    }
}
