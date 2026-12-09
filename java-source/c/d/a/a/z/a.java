package c.d.a.a.z;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import b.e.h;

/* loaded from: classes.dex */
public class a extends b.j.a.a {
    public static final Parcelable.Creator<a> CREATOR = new C0088a();
    public final h<String, Bundle> d;

    /* renamed from: c.d.a.a.z.a$a, reason: collision with other inner class name */
    public static class C0088a implements Parcelable.ClassLoaderCreator<a> {
        @Override // android.os.Parcelable.Creator
        public Object createFromParcel(Parcel parcel) {
            return new a(parcel, null, null);
        }

        @Override // android.os.Parcelable.Creator
        public Object[] newArray(int i) {
            return new a[i];
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        public a createFromParcel(Parcel parcel, ClassLoader classLoader) {
            return new a(parcel, classLoader, null);
        }
    }

    public a(Parcel parcel, ClassLoader classLoader, C0088a c0088a) {
        super(parcel, classLoader);
        int readInt = parcel.readInt();
        String[] strArr = new String[readInt];
        parcel.readStringArray(strArr);
        Bundle[] bundleArr = new Bundle[readInt];
        parcel.readTypedArray(bundleArr, Bundle.CREATOR);
        this.d = new h<>(readInt);
        for (int i = 0; i < readInt; i++) {
            this.d.put(strArr[i], bundleArr[i]);
        }
    }

    public a(Parcelable parcelable) {
        super(parcelable);
        this.d = new h<>();
    }

    public String toString() {
        StringBuilder e = c.a.a.a.a.e("ExtendableSavedState{");
        e.append(Integer.toHexString(System.identityHashCode(this)));
        e.append(" states=");
        e.append(this.d);
        e.append("}");
        return e.toString();
    }

    @Override // b.j.a.a, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f879b, i);
        int i2 = this.d.d;
        parcel.writeInt(i2);
        String[] strArr = new String[i2];
        Bundle[] bundleArr = new Bundle[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            strArr[i3] = this.d.h(i3);
            bundleArr[i3] = this.d.l(i3);
        }
        parcel.writeStringArray(strArr);
        parcel.writeTypedArray(bundleArr, 0);
    }
}
