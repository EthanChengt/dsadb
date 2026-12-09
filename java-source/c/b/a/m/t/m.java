package c.b.a.m.t;

import android.content.res.AssetManager;
import java.io.InputStream;

/* loaded from: classes.dex */
public class m extends b<InputStream> {
    public m(AssetManager assetManager, String str) {
        super(assetManager, str);
    }

    @Override // c.b.a.m.t.d
    public Class<InputStream> a() {
        return InputStream.class;
    }

    @Override // c.b.a.m.t.b
    public void d(InputStream inputStream) {
        inputStream.close();
    }

    @Override // c.b.a.m.t.b
    public InputStream f(AssetManager assetManager, String str) {
        return assetManager.open(str);
    }
}
