package b.o;

import androidx.lifecycle.LiveData;

/* loaded from: classes.dex */
public class l<T> extends LiveData<T> {
    public void g(T t) {
        LiveData.a("setValue");
        this.f++;
        this.d = t;
        c(null);
    }
}
