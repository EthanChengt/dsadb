package c.b.a.m.t.o;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import android.util.Log;
import c.b.a.f;
import c.b.a.m.t.d;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public class b implements c.b.a.m.t.d<InputStream> {

    /* renamed from: b, reason: collision with root package name */
    public final Uri f1336b;

    /* renamed from: c, reason: collision with root package name */
    public final d f1337c;
    public InputStream d;

    public static class a implements c {

        /* renamed from: b, reason: collision with root package name */
        public static final String[] f1338b = {"_data"};

        /* renamed from: a, reason: collision with root package name */
        public final ContentResolver f1339a;

        public a(ContentResolver contentResolver) {
            this.f1339a = contentResolver;
        }

        @Override // c.b.a.m.t.o.c
        public Cursor a(Uri uri) {
            return this.f1339a.query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, f1338b, "kind = 1 AND image_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    /* renamed from: c.b.a.m.t.o.b$b, reason: collision with other inner class name */
    public static class C0051b implements c {

        /* renamed from: b, reason: collision with root package name */
        public static final String[] f1340b = {"_data"};

        /* renamed from: a, reason: collision with root package name */
        public final ContentResolver f1341a;

        public C0051b(ContentResolver contentResolver) {
            this.f1341a = contentResolver;
        }

        @Override // c.b.a.m.t.o.c
        public Cursor a(Uri uri) {
            return this.f1341a.query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, f1340b, "kind = 1 AND video_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    public b(Uri uri, d dVar) {
        this.f1336b = uri;
        this.f1337c = dVar;
    }

    public static b d(Context context, Uri uri, c cVar) {
        return new b(uri, new d(c.b.a.b.b(context).e.e(), cVar, c.b.a.b.b(context).f, context.getContentResolver()));
    }

    @Override // c.b.a.m.t.d
    public Class<InputStream> a() {
        return InputStream.class;
    }

    @Override // c.b.a.m.t.d
    public void b() {
        InputStream inputStream = this.d;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    @Override // c.b.a.m.t.d
    public c.b.a.m.a c() {
        return c.b.a.m.a.LOCAL;
    }

    @Override // c.b.a.m.t.d
    public void cancel() {
    }

    @Override // c.b.a.m.t.d
    public void e(f fVar, d.a<? super InputStream> aVar) {
        try {
            InputStream f = f();
            this.d = f;
            aVar.f(f);
        } catch (FileNotFoundException e) {
            if (Log.isLoggable("MediaStoreThumbFetcher", 3)) {
                Log.d("MediaStoreThumbFetcher", "Failed to find thumbnail file", e);
            }
            aVar.d(e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x004d, code lost:
    
        r6.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0028, code lost:
    
        if (r6 != null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x004b, code lost:
    
        if (r6 != null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0050, code lost:
    
        r7 = null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0023: MOVE (r5 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]), block:B:70:0x0023 */
    /* JADX WARN: Removed duplicated region for block: B:12:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00f9  */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.NullPointerException, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r5v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.io.InputStream f() {
        /*
            Method dump skipped, instructions count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c.b.a.m.t.o.b.f():java.io.InputStream");
    }
}
