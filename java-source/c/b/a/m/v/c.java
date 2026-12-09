package c.b.a.m.v;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public class c implements c.b.a.m.d<ByteBuffer> {
    @Override // c.b.a.m.d
    public boolean a(ByteBuffer byteBuffer, File file, c.b.a.m.o oVar) {
        try {
            c.b.a.s.a.b(byteBuffer, file);
            return true;
        } catch (IOException e) {
            if (Log.isLoggable("ByteBufferEncoder", 3)) {
                Log.d("ByteBufferEncoder", "Failed to write data", e);
            }
            return false;
        }
    }
}
