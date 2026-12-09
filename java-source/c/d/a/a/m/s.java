package c.d.a.a.m;

import android.os.Parcel;
import android.os.Parcelable;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.Locale;

/* loaded from: classes.dex */
public final class s implements Comparable<s>, Parcelable {
    public static final Parcelable.Creator<s> CREATOR = new a();

    /* renamed from: b, reason: collision with root package name */
    public final Calendar f2334b;

    /* renamed from: c, reason: collision with root package name */
    public final String f2335c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final long h;

    public static class a implements Parcelable.Creator<s> {
        @Override // android.os.Parcelable.Creator
        public s createFromParcel(Parcel parcel) {
            return s.k(parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        public s[] newArray(int i) {
            return new s[i];
        }
    }

    public s(Calendar calendar) {
        calendar.set(5, 1);
        Calendar j = c.d.a.a.a.j(calendar);
        this.f2334b = j;
        this.d = j.get(2);
        this.e = j.get(1);
        this.f = j.getMaximum(7);
        this.g = j.getActualMaximum(5);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MMMM, yyyy", Locale.getDefault());
        simpleDateFormat.setTimeZone(c.d.a.a.a.l());
        this.f2335c = simpleDateFormat.format(j.getTime());
        this.h = j.getTimeInMillis();
    }

    public static s k(int i, int i2) {
        Calendar n = c.d.a.a.a.n();
        n.set(1, i);
        n.set(2, i2);
        return new s(n);
    }

    public static s l(long j) {
        Calendar n = c.d.a.a.a.n();
        n.setTimeInMillis(j);
        return new s(n);
    }

    public static s p() {
        return new s(c.d.a.a.a.m());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.d == sVar.d && this.e == sVar.e;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.d), Integer.valueOf(this.e)});
    }

    @Override // java.lang.Comparable
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public int compareTo(s sVar) {
        return this.f2334b.compareTo(sVar.f2334b);
    }

    public int m() {
        int firstDayOfWeek = this.f2334b.get(7) - this.f2334b.getFirstDayOfWeek();
        return firstDayOfWeek < 0 ? firstDayOfWeek + this.f : firstDayOfWeek;
    }

    public s n(int i) {
        Calendar j = c.d.a.a.a.j(this.f2334b);
        j.add(2, i);
        return new s(j);
    }

    public int o(s sVar) {
        if (!(this.f2334b instanceof GregorianCalendar)) {
            throw new IllegalArgumentException("Only Gregorian calendars are supported.");
        }
        return (sVar.d - this.d) + ((sVar.e - this.e) * 12);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.e);
        parcel.writeInt(this.d);
    }
}
