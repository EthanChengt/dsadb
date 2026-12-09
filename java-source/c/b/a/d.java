package c.b.a;

import android.content.Context;
import android.content.ContextWrapper;
import c.b.a.b;
import c.b.a.m.u.l;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class d extends ContextWrapper {
    public static final j<?, ?> k = new a();

    /* renamed from: a, reason: collision with root package name */
    public final c.b.a.m.u.c0.b f1257a;

    /* renamed from: b, reason: collision with root package name */
    public final g f1258b;

    /* renamed from: c, reason: collision with root package name */
    public final c.b.a.q.j.f f1259c;
    public final b.a d;
    public final List<c.b.a.q.e<Object>> e;
    public final Map<Class<?>, j<?, ?>> f;
    public final l g;
    public final e h;
    public final int i;
    public c.b.a.q.f j;

    public d(Context context, c.b.a.m.u.c0.b bVar, g gVar, c.b.a.q.j.f fVar, b.a aVar, Map<Class<?>, j<?, ?>> map, List<c.b.a.q.e<Object>> list, l lVar, e eVar, int i) {
        super(context.getApplicationContext());
        this.f1257a = bVar;
        this.f1258b = gVar;
        this.f1259c = fVar;
        this.d = aVar;
        this.e = list;
        this.f = map;
        this.g = lVar;
        this.h = eVar;
        this.i = i;
    }
}
