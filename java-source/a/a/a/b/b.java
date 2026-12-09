package a.a.a.b;

import a.a.a.b.a;
import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* renamed from: b, reason: collision with root package name */
    public a.a.a.b.a f2b;

    public static class a implements Parcelable.Creator<b> {
        @Override // android.os.Parcelable.Creator
        public b createFromParcel(Parcel parcel) {
            return new b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public b[] newArray(int i) {
            return new b[i];
        }
    }

    /* renamed from: a.a.a.b.b$b, reason: collision with other inner class name */
    public class BinderC0002b extends a.AbstractBinderC0000a {
        public BinderC0002b() {
        }
    }

    public b(Parcel parcel) {
        a.a.a.b.a c0001a;
        IBinder readStrongBinder = parcel.readStrongBinder();
        int i = a.AbstractBinderC0000a.f0a;
        if (readStrongBinder == null) {
            c0001a = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.os.IResultReceiver");
            c0001a = (queryLocalInterface == null || !(queryLocalInterface instanceof a.a.a.b.a)) ? new a.AbstractBinderC0000a.C0001a(readStrongBinder) : (a.a.a.b.a) queryLocalInterface;
        }
        this.f2b = c0001a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void j(int i, Bundle bundle) {
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            if (this.f2b == null) {
                this.f2b = new BinderC0002b();
            }
            parcel.writeStrongBinder(this.f2b.asBinder());
        }
    }
}
