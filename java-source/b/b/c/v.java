package b.b.c;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.util.Log;

/* loaded from: classes.dex */
public class v {
    public static v d;

    /* renamed from: a, reason: collision with root package name */
    public final Context f344a;

    /* renamed from: b, reason: collision with root package name */
    public final LocationManager f345b;

    /* renamed from: c, reason: collision with root package name */
    public final a f346c = new a();

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public boolean f347a;

        /* renamed from: b, reason: collision with root package name */
        public long f348b;
    }

    public v(Context context, LocationManager locationManager) {
        this.f344a = context;
        this.f345b = locationManager;
    }

    public final Location a(String str) {
        try {
            if (this.f345b.isProviderEnabled(str)) {
                return this.f345b.getLastKnownLocation(str);
            }
            return null;
        } catch (Exception e) {
            Log.d("TwilightManager", "Failed to get last known location", e);
            return null;
        }
    }
}
