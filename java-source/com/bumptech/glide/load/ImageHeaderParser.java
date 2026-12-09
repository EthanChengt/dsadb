package com.bumptech.glide.load;

import c.b.a.m.u.c0.b;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public interface ImageHeaderParser {

    public enum ImageType {
        GIF(true),
        JPEG(false),
        RAW(false),
        PNG_A(true),
        PNG(false),
        WEBP_A(true),
        WEBP(false),
        UNKNOWN(false);


        /* renamed from: b, reason: collision with root package name */
        public final boolean f2465b;

        ImageType(boolean z) {
            this.f2465b = z;
        }

        public boolean hasAlpha() {
            return this.f2465b;
        }
    }

    ImageType a(ByteBuffer byteBuffer);

    int b(InputStream inputStream, b bVar);

    ImageType c(InputStream inputStream);
}
