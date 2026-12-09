package c.c.a.y3;

import android.media.MediaCodec;

/* loaded from: classes.dex */
public class i implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f2173b;

    public i(h hVar) {
        this.f2173b = hVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        while (!this.f2173b.f2169b) {
            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
            try {
                int dequeueOutputBuffer = this.f2173b.f.dequeueOutputBuffer(bufferInfo, -1L);
                if (dequeueOutputBuffer >= 0) {
                    h hVar = this.f2173b;
                    if (!hVar.i.y && bufferInfo.presentationTimeUs < hVar.d) {
                        hVar.f.releaseOutputBuffer(dequeueOutputBuffer, false);
                    }
                    hVar.f2170c = false;
                    hVar.f.releaseOutputBuffer(dequeueOutputBuffer, true);
                }
            } catch (Exception e) {
                this.f2173b.i.runOnUiThread(new Runnable() { // from class: c.c.a.y3.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        i iVar = i.this;
                        Exception exc = e;
                        iVar.f2173b.i.S.setVisibility(0);
                        iVar.f2173b.i.S.setText(exc.getMessage());
                    }
                });
                e.printStackTrace();
            }
        }
    }
}
