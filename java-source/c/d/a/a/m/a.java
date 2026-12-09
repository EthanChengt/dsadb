package c.d.a.a.m;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new C0082a();

    /* renamed from: b, reason: collision with root package name */
    public final s f2298b;

    /* renamed from: c, reason: collision with root package name */
    public final s f2299c;
    public final s d;
    public final c e;
    public final int f;
    public final int g;

    /* renamed from: c.d.a.a.m.a$a, reason: collision with other inner class name */
    public static class C0082a implements Parcelable.Creator<a> {
        @Override // android.os.Parcelable.Creator
        public a createFromParcel(Parcel parcel) {
            return new a((s) parcel.readParcelable(s.class.getClassLoader()), (s) parcel.readParcelable(s.class.getClassLoader()), (s) parcel.readParcelable(s.class.getClassLoader()), (c) parcel.readParcelable(c.class.getClassLoader()), null);
        }

        @Override // android.os.Parcelable.Creator
        public a[] newArray(int i) {
            return new a[i];
        }
    }

    public static final class b {
        public static final long e = c.d.a.a.a.a(s.k(1900, 0).h);
        public static final long f = c.d.a.a.a.a(s.k(2100, 11).h);

        /* renamed from: a, reason: collision with root package name */
        public long f2300a;

        /* renamed from: b, reason: collision with root package name */
        public long f2301b;

        /* renamed from: c, reason: collision with root package name */
        public Long f2302c;
        public c d;

        public b(a aVar) {
            this.f2300a = e;
            this.f2301b = f;
            this.d = new e(Long.MIN_VALUE);
            this.f2300a = aVar.f2298b.h;
            this.f2301b = aVar.f2299c.h;
            this.f2302c = Long.valueOf(aVar.d.h);
            this.d = aVar.e;
        }
    }

    public interface c extends Parcelable {
        boolean e(long j);
    }

    public a(s sVar, s sVar2, s sVar3, c cVar, C0082a c0082a) {
        this.f2298b = sVar;
        this.f2299c = sVar2;
        this.d = sVar3;
        this.e = cVar;
        if (sVar.f2334b.compareTo(sVar3.f2334b) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        }
        if (sVar3.f2334b.compareTo(sVar2.f2334b) > 0) {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
        this.g = sVar.o(sVar2) + 1;
        this.f = (sVar2.e - sVar.e) + 1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f2298b.equals(aVar.f2298b) && this.f2299c.equals(aVar.f2299c) && this.d.equals(aVar.d) && this.e.equals(aVar.e);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f2298b, this.f2299c, this.d, this.e});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f2298b, 0);
        parcel.writeParcelable(this.f2299c, 0);
        parcel.writeParcelable(this.d, 0);
        parcel.writeParcelable(this.e, 0);
    }
}
