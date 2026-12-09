package b.h.g;

import b.e.h;
import b.h.g.e;
import b.h.g.f;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class d implements f.c<e.d> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f776a;

    public d(String str) {
        this.f776a = str;
    }

    @Override // b.h.g.f.c
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void a(e.d dVar) {
        synchronized (e.f779c) {
            h<String, ArrayList<f.c<e.d>>> hVar = e.d;
            ArrayList<f.c<e.d>> arrayList = hVar.get(this.f776a);
            if (arrayList == null) {
                return;
            }
            hVar.remove(this.f776a);
            for (int i = 0; i < arrayList.size(); i++) {
                arrayList.get(i).a(dVar);
            }
        }
    }
}
