package c.b.a.m.t;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import c.b.a.m.t.d;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;

/* loaded from: classes.dex */
public class j implements d<InputStream> {
    public static final b g = new a();

    /* renamed from: b, reason: collision with root package name */
    public final c.b.a.m.v.g f1330b;

    /* renamed from: c, reason: collision with root package name */
    public final int f1331c;
    public HttpURLConnection d;
    public InputStream e;
    public volatile boolean f;

    public static class a implements b {
    }

    public interface b {
    }

    public j(c.b.a.m.v.g gVar, int i) {
        this.f1330b = gVar;
        this.f1331c = i;
    }

    public static int d(HttpURLConnection httpURLConnection) {
        try {
            return httpURLConnection.getResponseCode();
        } catch (IOException e) {
            if (!Log.isLoggable("HttpUrlFetcher", 3)) {
                return -1;
            }
            Log.d("HttpUrlFetcher", "Failed to get a response code", e);
            return -1;
        }
    }

    @Override // c.b.a.m.t.d
    public Class<InputStream> a() {
        return InputStream.class;
    }

    @Override // c.b.a.m.t.d
    public void b() {
        InputStream inputStream = this.e;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.d;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.d = null;
    }

    @Override // c.b.a.m.t.d
    public c.b.a.m.a c() {
        return c.b.a.m.a.REMOTE;
    }

    @Override // c.b.a.m.t.d
    public void cancel() {
        this.f = true;
    }

    @Override // c.b.a.m.t.d
    public void e(c.b.a.f fVar, d.a<? super InputStream> aVar) {
        StringBuilder sb;
        int i = c.b.a.s.f.f1751b;
        long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            try {
                aVar.f(f(this.f1330b.d(), 0, null, this.f1330b.f1503b.a()));
            } catch (IOException e) {
                if (Log.isLoggable("HttpUrlFetcher", 3)) {
                    Log.d("HttpUrlFetcher", "Failed to load data for url", e);
                }
                aVar.d(e);
                if (!Log.isLoggable("HttpUrlFetcher", 2)) {
                    return;
                } else {
                    sb = new StringBuilder();
                }
            }
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                sb = new StringBuilder();
                sb.append("Finished http url fetcher fetch in ");
                sb.append(c.b.a.s.f.a(elapsedRealtimeNanos));
                Log.v("HttpUrlFetcher", sb.toString());
            }
        } catch (Throwable th) {
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                StringBuilder e2 = c.a.a.a.a.e("Finished http url fetcher fetch in ");
                e2.append(c.b.a.s.f.a(elapsedRealtimeNanos));
                Log.v("HttpUrlFetcher", e2.toString());
            }
            throw th;
        }
    }

    public final InputStream f(URL url, int i, URL url2, Map<String, String> map) {
        InputStream inputStream;
        if (i >= 5) {
            throw new c.b.a.m.e("Too many (> 5) redirects!", -1, null);
        }
        if (url2 != null) {
            try {
                if (url.toURI().equals(url2.toURI())) {
                    throw new c.b.a.m.e("In re-direct loop", -1, null);
                }
            } catch (URISyntaxException unused) {
            }
        }
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                httpURLConnection.addRequestProperty(entry.getKey(), entry.getValue());
            }
            httpURLConnection.setConnectTimeout(this.f1331c);
            httpURLConnection.setReadTimeout(this.f1331c);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setInstanceFollowRedirects(false);
            this.d = httpURLConnection;
            try {
                httpURLConnection.connect();
                this.e = this.d.getInputStream();
                if (this.f) {
                    return null;
                }
                int d = d(this.d);
                int i2 = d / 100;
                if (i2 == 2) {
                    HttpURLConnection httpURLConnection2 = this.d;
                    try {
                        if (TextUtils.isEmpty(httpURLConnection2.getContentEncoding())) {
                            inputStream = new c.b.a.s.c(httpURLConnection2.getInputStream(), httpURLConnection2.getContentLength());
                        } else {
                            if (Log.isLoggable("HttpUrlFetcher", 3)) {
                                Log.d("HttpUrlFetcher", "Got non empty content encoding: " + httpURLConnection2.getContentEncoding());
                            }
                            inputStream = httpURLConnection2.getInputStream();
                        }
                        this.e = inputStream;
                        return inputStream;
                    } catch (IOException e) {
                        throw new c.b.a.m.e("Failed to obtain InputStream", d(httpURLConnection2), e);
                    }
                }
                if (!(i2 == 3)) {
                    if (d == -1) {
                        throw new c.b.a.m.e("Http request failed", d, null);
                    }
                    try {
                        throw new c.b.a.m.e(this.d.getResponseMessage(), d, null);
                    } catch (IOException e2) {
                        throw new c.b.a.m.e("Failed to get a response message", d, e2);
                    }
                }
                String headerField = this.d.getHeaderField("Location");
                if (TextUtils.isEmpty(headerField)) {
                    throw new c.b.a.m.e("Received empty or null redirect url", d, null);
                }
                try {
                    URL url3 = new URL(url, headerField);
                    b();
                    return f(url3, i + 1, url, map);
                } catch (MalformedURLException e3) {
                    throw new c.b.a.m.e(c.a.a.a.a.o("Bad redirect url: ", headerField), d, e3);
                }
            } catch (IOException e4) {
                throw new c.b.a.m.e("Failed to connect or obtain data", d(this.d), e4);
            }
        } catch (IOException e5) {
            throw new c.b.a.m.e("URL.openConnection threw", 0, e5);
        }
    }
}
