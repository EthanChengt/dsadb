package c.c.a.w3;

/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public String f1957a;

    /* renamed from: b, reason: collision with root package name */
    public String f1958b;

    /* renamed from: c, reason: collision with root package name */
    public String f1959c;
    public String d;

    public a(String str) {
        String substring;
        String[] split = str.split("\\s+");
        this.f1957a = split[0];
        this.f1958b = split[1];
        if (split.length == 6) {
            split[2].substring(8);
            this.f1959c = split[3].substring(6);
            split[4].substring(6);
            substring = split[5].substring(13);
        } else {
            substring = str.contains("transport_id:") ? str.substring(str.lastIndexOf("transport_id:") + 13) : "1";
        }
        this.d = substring;
    }
}
