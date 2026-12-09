package b.l.a;

import android.content.res.AssetManager;
import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.regex.Pattern;
import java.util.zip.CRC32;

/* loaded from: classes.dex */
public class a {
    public static final byte[] A;
    public static final byte[] B;
    public static final byte[] C;
    public static final byte[] D;
    public static final byte[] E;
    public static final byte[] F;
    public static SimpleDateFormat G;
    public static final String[] H;
    public static final int[] I;
    public static final byte[] J;
    public static final d[] K;
    public static final d[] L;
    public static final d[] M;
    public static final d[] N;
    public static final d[] O;
    public static final d P;
    public static final d[] Q;
    public static final d[] R;
    public static final d[] S;
    public static final d[] T;
    public static final d[][] U;
    public static final d[] V;
    public static final HashMap<Integer, d>[] W;
    public static final HashMap<String, d>[] X;
    public static final HashSet<String> Y;
    public static final HashMap<Integer, Integer> Z;
    public static final Charset a0;
    public static final byte[] b0;
    public static final byte[] c0;
    public static final boolean q = Log.isLoggable("ExifInterface", 3);
    public static final int[] r;
    public static final int[] s;
    public static final byte[] t;
    public static final byte[] u;
    public static final byte[] v;
    public static final byte[] w;
    public static final byte[] x;
    public static final byte[] y;
    public static final byte[] z;

    /* renamed from: a, reason: collision with root package name */
    public FileDescriptor f887a;

    /* renamed from: b, reason: collision with root package name */
    public AssetManager.AssetInputStream f888b;

    /* renamed from: c, reason: collision with root package name */
    public int f889c;
    public boolean d;
    public final HashMap<String, c>[] e;
    public Set<Integer> f;
    public ByteOrder g;
    public boolean h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;

    /* renamed from: b.l.a.a$a, reason: collision with other inner class name */
    public class C0033a extends MediaDataSource {

        /* renamed from: b, reason: collision with root package name */
        public long f890b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ b f891c;

        public C0033a(a aVar, b bVar) {
            this.f891c = bVar;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // android.media.MediaDataSource
        public long getSize() {
            return -1L;
        }

        @Override // android.media.MediaDataSource
        public int readAt(long j, byte[] bArr, int i, int i2) {
            if (i2 == 0) {
                return 0;
            }
            if (j < 0) {
                return -1;
            }
            try {
                long j2 = this.f890b;
                if (j2 != j) {
                    if (j2 >= 0 && j >= j2 + this.f891c.available()) {
                        return -1;
                    }
                    this.f891c.b(j);
                    this.f890b = j;
                }
                if (i2 > this.f891c.available()) {
                    i2 = this.f891c.available();
                }
                b bVar = this.f891c;
                int read = bVar.f892b.read(bArr, i, i2);
                bVar.e += read;
                if (read >= 0) {
                    this.f890b += read;
                    return read;
                }
            } catch (IOException unused) {
            }
            this.f890b = -1L;
            return -1;
        }
    }

    public static class b extends InputStream implements DataInput {
        public static final ByteOrder f = ByteOrder.LITTLE_ENDIAN;
        public static final ByteOrder g = ByteOrder.BIG_ENDIAN;

        /* renamed from: b, reason: collision with root package name */
        public DataInputStream f892b;

        /* renamed from: c, reason: collision with root package name */
        public ByteOrder f893c;
        public final int d;
        public int e;

        public b(InputStream inputStream) {
            ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
            this.f893c = byteOrder;
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            this.f892b = dataInputStream;
            int available = dataInputStream.available();
            this.d = available;
            this.e = 0;
            this.f892b.mark(available);
            this.f893c = byteOrder;
        }

        public b(byte[] bArr) {
            this(new ByteArrayInputStream(bArr));
        }

        public long a() {
            return readInt() & 4294967295L;
        }

        @Override // java.io.InputStream
        public int available() {
            return this.f892b.available();
        }

        public void b(long j) {
            int i = this.e;
            if (i > j) {
                this.e = 0;
                this.f892b.reset();
                this.f892b.mark(this.d);
            } else {
                j -= i;
            }
            int i2 = (int) j;
            if (skipBytes(i2) != i2) {
                throw new IOException("Couldn't seek up to the byteCount");
            }
        }

        @Override // java.io.InputStream
        public int read() {
            this.e++;
            return this.f892b.read();
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) {
            int read = this.f892b.read(bArr, i, i2);
            this.e += read;
            return read;
        }

        @Override // java.io.DataInput
        public boolean readBoolean() {
            this.e++;
            return this.f892b.readBoolean();
        }

        @Override // java.io.DataInput
        public byte readByte() {
            int i = this.e + 1;
            this.e = i;
            if (i > this.d) {
                throw new EOFException();
            }
            int read = this.f892b.read();
            if (read >= 0) {
                return (byte) read;
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public char readChar() {
            this.e += 2;
            return this.f892b.readChar();
        }

        @Override // java.io.DataInput
        public double readDouble() {
            return Double.longBitsToDouble(readLong());
        }

        @Override // java.io.DataInput
        public float readFloat() {
            return Float.intBitsToFloat(readInt());
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr) {
            int length = this.e + bArr.length;
            this.e = length;
            if (length > this.d) {
                throw new EOFException();
            }
            if (this.f892b.read(bArr, 0, bArr.length) != bArr.length) {
                throw new IOException("Couldn't read up to the length of buffer");
            }
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr, int i, int i2) {
            int i3 = this.e + i2;
            this.e = i3;
            if (i3 > this.d) {
                throw new EOFException();
            }
            if (this.f892b.read(bArr, i, i2) != i2) {
                throw new IOException("Couldn't read up to the length of buffer");
            }
        }

        @Override // java.io.DataInput
        public int readInt() {
            int i = this.e + 4;
            this.e = i;
            if (i > this.d) {
                throw new EOFException();
            }
            int read = this.f892b.read();
            int read2 = this.f892b.read();
            int read3 = this.f892b.read();
            int read4 = this.f892b.read();
            if ((read | read2 | read3 | read4) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f893c;
            if (byteOrder == f) {
                return (read4 << 24) + (read3 << 16) + (read2 << 8) + read;
            }
            if (byteOrder == g) {
                return (read << 24) + (read2 << 16) + (read3 << 8) + read4;
            }
            StringBuilder e = c.a.a.a.a.e("Invalid byte order: ");
            e.append(this.f893c);
            throw new IOException(e.toString());
        }

        @Override // java.io.DataInput
        public String readLine() {
            Log.d("ExifInterface", "Currently unsupported");
            return null;
        }

        @Override // java.io.DataInput
        public long readLong() {
            int i = this.e + 8;
            this.e = i;
            if (i > this.d) {
                throw new EOFException();
            }
            int read = this.f892b.read();
            int read2 = this.f892b.read();
            int read3 = this.f892b.read();
            int read4 = this.f892b.read();
            int read5 = this.f892b.read();
            int read6 = this.f892b.read();
            int read7 = this.f892b.read();
            int read8 = this.f892b.read();
            if ((read | read2 | read3 | read4 | read5 | read6 | read7 | read8) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f893c;
            if (byteOrder == f) {
                return (read8 << 56) + (read7 << 48) + (read6 << 40) + (read5 << 32) + (read4 << 24) + (read3 << 16) + (read2 << 8) + read;
            }
            if (byteOrder == g) {
                return (read << 56) + (read2 << 48) + (read3 << 40) + (read4 << 32) + (read5 << 24) + (read6 << 16) + (read7 << 8) + read8;
            }
            StringBuilder e = c.a.a.a.a.e("Invalid byte order: ");
            e.append(this.f893c);
            throw new IOException(e.toString());
        }

        @Override // java.io.DataInput
        public short readShort() {
            int i = this.e + 2;
            this.e = i;
            if (i > this.d) {
                throw new EOFException();
            }
            int read = this.f892b.read();
            int read2 = this.f892b.read();
            if ((read | read2) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f893c;
            if (byteOrder == f) {
                return (short) ((read2 << 8) + read);
            }
            if (byteOrder == g) {
                return (short) ((read << 8) + read2);
            }
            StringBuilder e = c.a.a.a.a.e("Invalid byte order: ");
            e.append(this.f893c);
            throw new IOException(e.toString());
        }

        @Override // java.io.DataInput
        public String readUTF() {
            this.e += 2;
            return this.f892b.readUTF();
        }

        @Override // java.io.DataInput
        public int readUnsignedByte() {
            this.e++;
            return this.f892b.readUnsignedByte();
        }

        @Override // java.io.DataInput
        public int readUnsignedShort() {
            int i = this.e + 2;
            this.e = i;
            if (i > this.d) {
                throw new EOFException();
            }
            int read = this.f892b.read();
            int read2 = this.f892b.read();
            if ((read | read2) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f893c;
            if (byteOrder == f) {
                return (read2 << 8) + read;
            }
            if (byteOrder == g) {
                return (read << 8) + read2;
            }
            StringBuilder e = c.a.a.a.a.e("Invalid byte order: ");
            e.append(this.f893c);
            throw new IOException(e.toString());
        }

        @Override // java.io.DataInput
        public int skipBytes(int i) {
            int min = Math.min(i, this.d - this.e);
            int i2 = 0;
            while (i2 < min) {
                i2 += this.f892b.skipBytes(min - i2);
            }
            this.e += i2;
            return i2;
        }
    }

    public static class c {

        /* renamed from: a, reason: collision with root package name */
        public final int f894a;

        /* renamed from: b, reason: collision with root package name */
        public final int f895b;

        /* renamed from: c, reason: collision with root package name */
        public final byte[] f896c;

        public c(int i, int i2, long j, byte[] bArr) {
            this.f894a = i;
            this.f895b = i2;
            this.f896c = bArr;
        }

        public c(int i, int i2, byte[] bArr) {
            this.f894a = i;
            this.f895b = i2;
            this.f896c = bArr;
        }

        public static c a(String str) {
            byte[] bytes = (str + (char) 0).getBytes(a.a0);
            return new c(2, bytes.length, bytes);
        }

        public static c b(long j, ByteOrder byteOrder) {
            long[] jArr = {j};
            ByteBuffer wrap = ByteBuffer.wrap(new byte[a.I[4] * 1]);
            wrap.order(byteOrder);
            for (int i = 0; i < 1; i++) {
                wrap.putInt((int) jArr[i]);
            }
            return new c(4, 1, wrap.array());
        }

        public static c c(e eVar, ByteOrder byteOrder) {
            e[] eVarArr = {eVar};
            ByteBuffer wrap = ByteBuffer.wrap(new byte[a.I[5] * 1]);
            wrap.order(byteOrder);
            for (int i = 0; i < 1; i++) {
                e eVar2 = eVarArr[i];
                wrap.putInt((int) eVar2.f900a);
                wrap.putInt((int) eVar2.f901b);
            }
            return new c(5, 1, wrap.array());
        }

        public static c d(int i, ByteOrder byteOrder) {
            int[] iArr = {i};
            ByteBuffer wrap = ByteBuffer.wrap(new byte[a.I[3] * 1]);
            wrap.order(byteOrder);
            for (int i2 = 0; i2 < 1; i2++) {
                wrap.putShort((short) iArr[i2]);
            }
            return new c(3, 1, wrap.array());
        }

        public double e(ByteOrder byteOrder) {
            Object h = h(byteOrder);
            if (h == null) {
                throw new NumberFormatException("NULL can't be converted to a double value");
            }
            if (h instanceof String) {
                return Double.parseDouble((String) h);
            }
            if (h instanceof long[]) {
                if (((long[]) h).length == 1) {
                    return r5[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (h instanceof int[]) {
                if (((int[]) h).length == 1) {
                    return r5[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (h instanceof double[]) {
                double[] dArr = (double[]) h;
                if (dArr.length == 1) {
                    return dArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(h instanceof e[])) {
                throw new NumberFormatException("Couldn't find a double value");
            }
            e[] eVarArr = (e[]) h;
            if (eVarArr.length != 1) {
                throw new NumberFormatException("There are more than one component");
            }
            e eVar = eVarArr[0];
            double d = eVar.f900a;
            double d2 = eVar.f901b;
            Double.isNaN(d);
            Double.isNaN(d2);
            Double.isNaN(d);
            Double.isNaN(d2);
            return d / d2;
        }

        public int f(ByteOrder byteOrder) {
            Object h = h(byteOrder);
            if (h == null) {
                throw new NumberFormatException("NULL can't be converted to a integer value");
            }
            if (h instanceof String) {
                return Integer.parseInt((String) h);
            }
            if (h instanceof long[]) {
                long[] jArr = (long[]) h;
                if (jArr.length == 1) {
                    return (int) jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(h instanceof int[])) {
                throw new NumberFormatException("Couldn't find a integer value");
            }
            int[] iArr = (int[]) h;
            if (iArr.length == 1) {
                return iArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }

        public String g(ByteOrder byteOrder) {
            Object h = h(byteOrder);
            if (h == null) {
                return null;
            }
            if (h instanceof String) {
                return (String) h;
            }
            StringBuilder sb = new StringBuilder();
            int i = 0;
            if (h instanceof long[]) {
                long[] jArr = (long[]) h;
                while (i < jArr.length) {
                    sb.append(jArr[i]);
                    i++;
                    if (i != jArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
            if (h instanceof int[]) {
                int[] iArr = (int[]) h;
                while (i < iArr.length) {
                    sb.append(iArr[i]);
                    i++;
                    if (i != iArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
            if (h instanceof double[]) {
                double[] dArr = (double[]) h;
                while (i < dArr.length) {
                    sb.append(dArr[i]);
                    i++;
                    if (i != dArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
            if (!(h instanceof e[])) {
                return null;
            }
            e[] eVarArr = (e[]) h;
            while (i < eVarArr.length) {
                sb.append(eVarArr[i].f900a);
                sb.append('/');
                sb.append(eVarArr[i].f901b);
                i++;
                if (i != eVarArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }

        /* JADX WARN: Not initialized variable reg: 3, insn: 0x019f: MOVE (r2 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]), block:B:169:0x019f */
        /* JADX WARN: Removed duplicated region for block: B:172:0x01a2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object h(java.nio.ByteOrder r11) {
            /*
                Method dump skipped, instructions count: 458
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: b.l.a.a.c.h(java.nio.ByteOrder):java.lang.Object");
        }

        public String toString() {
            StringBuilder e = c.a.a.a.a.e("(");
            e.append(a.H[this.f894a]);
            e.append(", data length:");
            e.append(this.f896c.length);
            e.append(")");
            return e.toString();
        }
    }

    public static class d {

        /* renamed from: a, reason: collision with root package name */
        public final int f897a;

        /* renamed from: b, reason: collision with root package name */
        public final String f898b;

        /* renamed from: c, reason: collision with root package name */
        public final int f899c;
        public final int d;

        public d(String str, int i, int i2) {
            this.f898b = str;
            this.f897a = i;
            this.f899c = i2;
            this.d = -1;
        }

        public d(String str, int i, int i2, int i3) {
            this.f898b = str;
            this.f897a = i;
            this.f899c = i2;
            this.d = i3;
        }
    }

    public static class e {

        /* renamed from: a, reason: collision with root package name */
        public final long f900a;

        /* renamed from: b, reason: collision with root package name */
        public final long f901b;

        public e(long j, long j2) {
            if (j2 == 0) {
                this.f900a = 0L;
                this.f901b = 1L;
            } else {
                this.f900a = j;
                this.f901b = j2;
            }
        }

        public String toString() {
            return this.f900a + "/" + this.f901b;
        }
    }

    static {
        Arrays.asList(1, 6, 3, 8);
        Arrays.asList(2, 7, 4, 5);
        r = new int[]{8, 8, 8};
        s = new int[]{8};
        t = new byte[]{-1, -40, -1};
        u = new byte[]{102, 116, 121, 112};
        v = new byte[]{109, 105, 102, 49};
        w = new byte[]{104, 101, 105, 99};
        x = new byte[]{79, 76, 89, 77, 80, 0};
        y = new byte[]{79, 76, 89, 77, 80, 85, 83, 0, 73, 73};
        z = new byte[]{-119, 80, 78, 71, 13, 10, 26, 10};
        A = new byte[]{101, 88, 73, 102};
        B = new byte[]{73, 72, 68, 82};
        C = new byte[]{73, 69, 78, 68};
        D = new byte[]{82, 73, 70, 70};
        E = new byte[]{87, 69, 66, 80};
        F = new byte[]{69, 88, 73, 70};
        "VP8X".getBytes(Charset.defaultCharset());
        "VP8L".getBytes(Charset.defaultCharset());
        "VP8 ".getBytes(Charset.defaultCharset());
        "ANIM".getBytes(Charset.defaultCharset());
        "ANMF".getBytes(Charset.defaultCharset());
        "XMP ".getBytes(Charset.defaultCharset());
        H = new String[]{"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
        I = new int[]{0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
        J = new byte[]{65, 83, 67, 73, 73, 0, 0, 0};
        d[] dVarArr = {new d("NewSubfileType", 254, 4), new d("SubfileType", 255, 4), new d("ImageWidth", 256, 3, 4), new d("ImageLength", 257, 3, 4), new d("BitsPerSample", 258, 3), new d("Compression", 259, 3), new d("PhotometricInterpretation", 262, 3), new d("ImageDescription", 270, 2), new d("Make", 271, 2), new d("Model", 272, 2), new d("StripOffsets", 273, 3, 4), new d("Orientation", 274, 3), new d("SamplesPerPixel", 277, 3), new d("RowsPerStrip", 278, 3, 4), new d("StripByteCounts", 279, 3, 4), new d("XResolution", 282, 5), new d("YResolution", 283, 5), new d("PlanarConfiguration", 284, 3), new d("ResolutionUnit", 296, 3), new d("TransferFunction", 301, 3), new d("Software", 305, 2), new d("DateTime", 306, 2), new d("Artist", 315, 2), new d("WhitePoint", 318, 5), new d("PrimaryChromaticities", 319, 5), new d("SubIFDPointer", 330, 4), new d("JPEGInterchangeFormat", 513, 4), new d("JPEGInterchangeFormatLength", 514, 4), new d("YCbCrCoefficients", 529, 5), new d("YCbCrSubSampling", 530, 3), new d("YCbCrPositioning", 531, 3), new d("ReferenceBlackWhite", 532, 5), new d("Copyright", 33432, 2), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("SensorTopBorder", 4, 4), new d("SensorLeftBorder", 5, 4), new d("SensorBottomBorder", 6, 4), new d("SensorRightBorder", 7, 4), new d("ISO", 23, 3), new d("JpgFromRaw", 46, 7), new d("Xmp", 700, 1)};
        K = dVarArr;
        d[] dVarArr2 = {new d("ExposureTime", 33434, 5), new d("FNumber", 33437, 5), new d("ExposureProgram", 34850, 3), new d("SpectralSensitivity", 34852, 2), new d("PhotographicSensitivity", 34855, 3), new d("OECF", 34856, 7), new d("SensitivityType", 34864, 3), new d("StandardOutputSensitivity", 34865, 4), new d("RecommendedExposureIndex", 34866, 4), new d("ISOSpeed", 34867, 4), new d("ISOSpeedLatitudeyyy", 34868, 4), new d("ISOSpeedLatitudezzz", 34869, 4), new d("ExifVersion", 36864, 2), new d("DateTimeOriginal", 36867, 2), new d("DateTimeDigitized", 36868, 2), new d("OffsetTime", 36880, 2), new d("OffsetTimeOriginal", 36881, 2), new d("OffsetTimeDigitized", 36882, 2), new d("ComponentsConfiguration", 37121, 7), new d("CompressedBitsPerPixel", 37122, 5), new d("ShutterSpeedValue", 37377, 10), new d("ApertureValue", 37378, 5), new d("BrightnessValue", 37379, 10), new d("ExposureBiasValue", 37380, 10), new d("MaxApertureValue", 37381, 5), new d("SubjectDistance", 37382, 5), new d("MeteringMode", 37383, 3), new d("LightSource", 37384, 3), new d("Flash", 37385, 3), new d("FocalLength", 37386, 5), new d("SubjectArea", 37396, 3), new d("MakerNote", 37500, 7), new d("UserComment", 37510, 7), new d("SubSecTime", 37520, 2), new d("SubSecTimeOriginal", 37521, 2), new d("SubSecTimeDigitized", 37522, 2), new d("FlashpixVersion", 40960, 7), new d("ColorSpace", 40961, 3), new d("PixelXDimension", 40962, 3, 4), new d("PixelYDimension", 40963, 3, 4), new d("RelatedSoundFile", 40964, 2), new d("InteroperabilityIFDPointer", 40965, 4), new d("FlashEnergy", 41483, 5), new d("SpatialFrequencyResponse", 41484, 7), new d("FocalPlaneXResolution", 41486, 5), new d("FocalPlaneYResolution", 41487, 5), new d("FocalPlaneResolutionUnit", 41488, 3), new d("SubjectLocation", 41492, 3), new d("ExposureIndex", 41493, 5), new d("SensingMethod", 41495, 3), new d("FileSource", 41728, 7), new d("SceneType", 41729, 7), new d("CFAPattern", 41730, 7), new d("CustomRendered", 41985, 3), new d("ExposureMode", 41986, 3), new d("WhiteBalance", 41987, 3), new d("DigitalZoomRatio", 41988, 5), new d("FocalLengthIn35mmFilm", 41989, 3), new d("SceneCaptureType", 41990, 3), new d("GainControl", 41991, 3), new d("Contrast", 41992, 3), new d("Saturation", 41993, 3), new d("Sharpness", 41994, 3), new d("DeviceSettingDescription", 41995, 7), new d("SubjectDistanceRange", 41996, 3), new d("ImageUniqueID", 42016, 2), new d("CameraOwnerName", 42032, 2), new d("BodySerialNumber", 42033, 2), new d("LensSpecification", 42034, 5), new d("LensMake", 42035, 2), new d("LensModel", 42036, 2), new d("Gamma", 42240, 5), new d("DNGVersion", 50706, 1), new d("DefaultCropSize", 50720, 3, 4)};
        L = dVarArr2;
        d[] dVarArr3 = {new d("GPSVersionID", 0, 1), new d("GPSLatitudeRef", 1, 2), new d("GPSLatitude", 2, 5), new d("GPSLongitudeRef", 3, 2), new d("GPSLongitude", 4, 5), new d("GPSAltitudeRef", 5, 1), new d("GPSAltitude", 6, 5), new d("GPSTimeStamp", 7, 5), new d("GPSSatellites", 8, 2), new d("GPSStatus", 9, 2), new d("GPSMeasureMode", 10, 2), new d("GPSDOP", 11, 5), new d("GPSSpeedRef", 12, 2), new d("GPSSpeed", 13, 5), new d("GPSTrackRef", 14, 2), new d("GPSTrack", 15, 5), new d("GPSImgDirectionRef", 16, 2), new d("GPSImgDirection", 17, 5), new d("GPSMapDatum", 18, 2), new d("GPSDestLatitudeRef", 19, 2), new d("GPSDestLatitude", 20, 5), new d("GPSDestLongitudeRef", 21, 2), new d("GPSDestLongitude", 22, 5), new d("GPSDestBearingRef", 23, 2), new d("GPSDestBearing", 24, 5), new d("GPSDestDistanceRef", 25, 2), new d("GPSDestDistance", 26, 5), new d("GPSProcessingMethod", 27, 7), new d("GPSAreaInformation", 28, 7), new d("GPSDateStamp", 29, 2), new d("GPSDifferential", 30, 3), new d("GPSHPositioningError", 31, 5)};
        M = dVarArr3;
        d[] dVarArr4 = {new d("InteroperabilityIndex", 1, 2)};
        N = dVarArr4;
        d[] dVarArr5 = {new d("NewSubfileType", 254, 4), new d("SubfileType", 255, 4), new d("ThumbnailImageWidth", 256, 3, 4), new d("ThumbnailImageLength", 257, 3, 4), new d("BitsPerSample", 258, 3), new d("Compression", 259, 3), new d("PhotometricInterpretation", 262, 3), new d("ImageDescription", 270, 2), new d("Make", 271, 2), new d("Model", 272, 2), new d("StripOffsets", 273, 3, 4), new d("ThumbnailOrientation", 274, 3), new d("SamplesPerPixel", 277, 3), new d("RowsPerStrip", 278, 3, 4), new d("StripByteCounts", 279, 3, 4), new d("XResolution", 282, 5), new d("YResolution", 283, 5), new d("PlanarConfiguration", 284, 3), new d("ResolutionUnit", 296, 3), new d("TransferFunction", 301, 3), new d("Software", 305, 2), new d("DateTime", 306, 2), new d("Artist", 315, 2), new d("WhitePoint", 318, 5), new d("PrimaryChromaticities", 319, 5), new d("SubIFDPointer", 330, 4), new d("JPEGInterchangeFormat", 513, 4), new d("JPEGInterchangeFormatLength", 514, 4), new d("YCbCrCoefficients", 529, 5), new d("YCbCrSubSampling", 530, 3), new d("YCbCrPositioning", 531, 3), new d("ReferenceBlackWhite", 532, 5), new d("Copyright", 33432, 2), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("DNGVersion", 50706, 1), new d("DefaultCropSize", 50720, 3, 4)};
        O = dVarArr5;
        P = new d("StripOffsets", 273, 3);
        d[] dVarArr6 = {new d("ThumbnailImage", 256, 7), new d("CameraSettingsIFDPointer", 8224, 4), new d("ImageProcessingIFDPointer", 8256, 4)};
        Q = dVarArr6;
        d[] dVarArr7 = {new d("PreviewImageStart", 257, 4), new d("PreviewImageLength", 258, 4)};
        R = dVarArr7;
        d[] dVarArr8 = {new d("AspectFrame", 4371, 3)};
        S = dVarArr8;
        d[] dVarArr9 = {new d("ColorSpace", 55, 3)};
        T = dVarArr9;
        d[][] dVarArr10 = {dVarArr, dVarArr2, dVarArr3, dVarArr4, dVarArr5, dVarArr, dVarArr6, dVarArr7, dVarArr8, dVarArr9};
        U = dVarArr10;
        V = new d[]{new d("SubIFDPointer", 330, 4), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("InteroperabilityIFDPointer", 40965, 4), new d("CameraSettingsIFDPointer", 8224, 1), new d("ImageProcessingIFDPointer", 8256, 1)};
        W = new HashMap[dVarArr10.length];
        X = new HashMap[dVarArr10.length];
        Y = new HashSet<>(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance", "GPSTimeStamp"));
        Z = new HashMap<>();
        Charset forName = Charset.forName("US-ASCII");
        a0 = forName;
        b0 = "Exif\u0000\u0000".getBytes(forName);
        c0 = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(forName);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss");
        G = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        int i = 0;
        while (true) {
            d[][] dVarArr11 = U;
            if (i >= dVarArr11.length) {
                HashMap<Integer, Integer> hashMap = Z;
                d[] dVarArr12 = V;
                hashMap.put(Integer.valueOf(dVarArr12[0].f897a), 5);
                hashMap.put(Integer.valueOf(dVarArr12[1].f897a), 1);
                hashMap.put(Integer.valueOf(dVarArr12[2].f897a), 2);
                hashMap.put(Integer.valueOf(dVarArr12[3].f897a), 3);
                hashMap.put(Integer.valueOf(dVarArr12[4].f897a), 7);
                hashMap.put(Integer.valueOf(dVarArr12[5].f897a), 8);
                Pattern.compile(".*[1-9].*");
                Pattern.compile("^([0-9][0-9]):([0-9][0-9]):([0-9][0-9])$");
                return;
            }
            W[i] = new HashMap<>();
            X[i] = new HashMap<>();
            for (d dVar : dVarArr11[i]) {
                W[i].put(Integer.valueOf(dVar.f897a), dVar);
                X[i].put(dVar.f898b, dVar);
            }
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public a(java.io.InputStream r9) {
        /*
            Method dump skipped, instructions count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b.l.a.a.<init>(java.io.InputStream):void");
    }

    public static String b(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b2 : bArr) {
            sb.append(String.format("%02x", Byte.valueOf(b2)));
        }
        return sb.toString();
    }

    public static long[] c(Object obj) {
        if (!(obj instanceof int[])) {
            if (obj instanceof long[]) {
                return (long[]) obj;
            }
            return null;
        }
        int[] iArr = (int[]) obj;
        long[] jArr = new long[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            jArr[i] = iArr[i];
        }
        return jArr;
    }

    public static boolean x(byte[] bArr, byte[] bArr2) {
        if (bArr2 == null || bArr.length < bArr2.length) {
            return false;
        }
        for (int i = 0; i < bArr2.length; i++) {
            if (bArr[i] != bArr2[i]) {
                return false;
            }
        }
        return true;
    }

    public final void A() {
        y(0, 5);
        y(0, 4);
        y(5, 4);
        c cVar = this.e[1].get("PixelXDimension");
        c cVar2 = this.e[1].get("PixelYDimension");
        if (cVar != null && cVar2 != null) {
            this.e[0].put("ImageWidth", cVar);
            this.e[0].put("ImageLength", cVar2);
        }
        if (this.e[4].isEmpty() && q(this.e[5])) {
            HashMap<String, c>[] hashMapArr = this.e;
            hashMapArr[4] = hashMapArr[5];
            hashMapArr[5] = new HashMap<>();
        }
        if (q(this.e[4])) {
            return;
        }
        Log.d("ExifInterface", "No image meets the size requirements of a thumbnail image.");
    }

    public final void a() {
        String d2 = d("DateTimeOriginal");
        if (d2 != null && d("DateTime") == null) {
            this.e[0].put("DateTime", c.a(d2));
        }
        if (d("ImageWidth") == null) {
            this.e[0].put("ImageWidth", c.b(0L, this.g));
        }
        if (d("ImageLength") == null) {
            this.e[0].put("ImageLength", c.b(0L, this.g));
        }
        if (d("Orientation") == null) {
            this.e[0].put("Orientation", c.b(0L, this.g));
        }
        if (d("LightSource") == null) {
            this.e[1].put("LightSource", c.b(0L, this.g));
        }
    }

    public String d(String str) {
        String sb;
        c e2 = e(str);
        if (e2 != null) {
            if (!Y.contains(str)) {
                return e2.g(this.g);
            }
            if (str.equals("GPSTimeStamp")) {
                int i = e2.f894a;
                if (i == 5 || i == 10) {
                    e[] eVarArr = (e[]) e2.h(this.g);
                    if (eVarArr != null && eVarArr.length == 3) {
                        return String.format("%02d:%02d:%02d", Integer.valueOf((int) (eVarArr[0].f900a / eVarArr[0].f901b)), Integer.valueOf((int) (eVarArr[1].f900a / eVarArr[1].f901b)), Integer.valueOf((int) (eVarArr[2].f900a / eVarArr[2].f901b)));
                    }
                    StringBuilder e3 = c.a.a.a.a.e("Invalid GPS Timestamp array. array=");
                    e3.append(Arrays.toString(eVarArr));
                    sb = e3.toString();
                } else {
                    StringBuilder e4 = c.a.a.a.a.e("GPS Timestamp format is not rational. format=");
                    e4.append(e2.f894a);
                    sb = e4.toString();
                }
                Log.w("ExifInterface", sb);
                return null;
            }
            try {
                return Double.toString(e2.e(this.g));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    public final c e(String str) {
        if ("ISOSpeedRatings".equals(str)) {
            if (q) {
                Log.d("ExifInterface", "getExifAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str = "PhotographicSensitivity";
        }
        for (int i = 0; i < U.length; i++) {
            c cVar = this.e[i].get(str);
            if (cVar != null) {
                return cVar;
            }
        }
        return null;
    }

    public final void f(b bVar) {
        String str;
        String str2;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            if (Build.VERSION.SDK_INT >= 23) {
                mediaMetadataRetriever.setDataSource(new C0033a(this, bVar));
            } else {
                FileDescriptor fileDescriptor = this.f887a;
                if (fileDescriptor == null) {
                    return;
                } else {
                    mediaMetadataRetriever.setDataSource(fileDescriptor);
                }
            }
            String extractMetadata = mediaMetadataRetriever.extractMetadata(33);
            String extractMetadata2 = mediaMetadataRetriever.extractMetadata(34);
            String extractMetadata3 = mediaMetadataRetriever.extractMetadata(26);
            String extractMetadata4 = mediaMetadataRetriever.extractMetadata(17);
            String str3 = null;
            if ("yes".equals(extractMetadata3)) {
                str3 = mediaMetadataRetriever.extractMetadata(29);
                str = mediaMetadataRetriever.extractMetadata(30);
                str2 = mediaMetadataRetriever.extractMetadata(31);
            } else if ("yes".equals(extractMetadata4)) {
                str3 = mediaMetadataRetriever.extractMetadata(18);
                str = mediaMetadataRetriever.extractMetadata(19);
                str2 = mediaMetadataRetriever.extractMetadata(24);
            } else {
                str = null;
                str2 = null;
            }
            if (str3 != null) {
                this.e[0].put("ImageWidth", c.d(Integer.parseInt(str3), this.g));
            }
            if (str != null) {
                this.e[0].put("ImageLength", c.d(Integer.parseInt(str), this.g));
            }
            if (str2 != null) {
                int i = 1;
                int parseInt = Integer.parseInt(str2);
                if (parseInt == 90) {
                    i = 6;
                } else if (parseInt == 180) {
                    i = 3;
                } else if (parseInt == 270) {
                    i = 8;
                }
                this.e[0].put("Orientation", c.d(i, this.g));
            }
            if (extractMetadata != null && extractMetadata2 != null) {
                int parseInt2 = Integer.parseInt(extractMetadata);
                int parseInt3 = Integer.parseInt(extractMetadata2);
                if (parseInt3 <= 6) {
                    throw new IOException("Invalid exif length");
                }
                bVar.b(parseInt2);
                byte[] bArr = new byte[6];
                if (bVar.read(bArr) != 6) {
                    throw new IOException("Can't read identifier");
                }
                int i2 = parseInt2 + 6;
                int i3 = parseInt3 - 6;
                if (!Arrays.equals(bArr, b0)) {
                    throw new IOException("Invalid identifier");
                }
                byte[] bArr2 = new byte[i3];
                if (bVar.read(bArr2) != i3) {
                    throw new IOException("Can't read exif");
                }
                this.l = i2;
                u(bArr2, 0);
            }
            if (q) {
                Log.d("ExifInterface", "Heif meta: " + str3 + "x" + str + ", rotation " + str2);
            }
        } finally {
            mediaMetadataRetriever.release();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:70:0x0184, code lost:
    
        r18.f893c = r17.g;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0188, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0178 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b7 A[FALL_THROUGH] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g(b.l.a.a.b r18, int r19, int r20) {
        /*
            Method dump skipped, instructions count: 508
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b.l.a.a.g(b.l.a.a$b, int, int):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:162:0x00ce, code lost:
    
        if (r8 != null) goto L71;
     */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0110 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0112 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0144 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0147  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int h(java.io.BufferedInputStream r18) {
        /*
            Method dump skipped, instructions count: 406
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b.l.a.a.h(java.io.BufferedInputStream):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i(b.l.a.a.b r7) {
        /*
            Method dump skipped, instructions count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b.l.a.a.i(b.l.a.a$b):void");
    }

    public final void j(b bVar) {
        if (q) {
            Log.d("ExifInterface", "getPngAttributes starting with: " + bVar);
        }
        bVar.f893c = ByteOrder.BIG_ENDIAN;
        byte[] bArr = z;
        bVar.skipBytes(bArr.length);
        int length = bArr.length + 0;
        while (true) {
            try {
                int readInt = bVar.readInt();
                int i = length + 4;
                byte[] bArr2 = new byte[4];
                if (bVar.read(bArr2) != 4) {
                    throw new IOException("Encountered invalid length while parsing PNG chunktype");
                }
                int i2 = i + 4;
                if (i2 == 16 && !Arrays.equals(bArr2, B)) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appearas the first chunk");
                }
                if (Arrays.equals(bArr2, C)) {
                    return;
                }
                if (Arrays.equals(bArr2, A)) {
                    byte[] bArr3 = new byte[readInt];
                    if (bVar.read(bArr3) != readInt) {
                        throw new IOException("Failed to read given length for given PNG chunk type: " + b(bArr2));
                    }
                    int readInt2 = bVar.readInt();
                    CRC32 crc32 = new CRC32();
                    crc32.update(bArr2);
                    crc32.update(bArr3);
                    if (((int) crc32.getValue()) == readInt2) {
                        this.l = i2;
                        u(bArr3, 0);
                        A();
                        return;
                    } else {
                        throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + readInt2 + ", calculated CRC value: " + crc32.getValue());
                    }
                }
                int i3 = readInt + 4;
                bVar.skipBytes(i3);
                length = i2 + i3;
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt PNG file.");
            }
        }
    }

    public final void k(b bVar) {
        bVar.skipBytes(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        bVar.read(bArr);
        bVar.skipBytes(4);
        bVar.read(bArr2);
        int i = ByteBuffer.wrap(bArr).getInt();
        int i2 = ByteBuffer.wrap(bArr2).getInt();
        g(bVar, i, 5);
        bVar.b(i2);
        bVar.f893c = ByteOrder.BIG_ENDIAN;
        int readInt = bVar.readInt();
        if (q) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + readInt);
        }
        for (int i3 = 0; i3 < readInt; i3++) {
            int readUnsignedShort = bVar.readUnsignedShort();
            int readUnsignedShort2 = bVar.readUnsignedShort();
            if (readUnsignedShort == P.f897a) {
                short readShort = bVar.readShort();
                short readShort2 = bVar.readShort();
                c d2 = c.d(readShort, this.g);
                c d3 = c.d(readShort2, this.g);
                this.e[0].put("ImageLength", d2);
                this.e[0].put("ImageWidth", d3);
                if (q) {
                    Log.d("ExifInterface", "Updated to length: " + ((int) readShort) + ", width: " + ((int) readShort2));
                    return;
                }
                return;
            }
            bVar.skipBytes(readUnsignedShort2);
        }
    }

    public final void l(b bVar) {
        c cVar;
        r(bVar, bVar.available());
        v(bVar, 0);
        z(bVar, 0);
        z(bVar, 5);
        z(bVar, 4);
        A();
        if (this.f889c != 8 || (cVar = this.e[1].get("MakerNote")) == null) {
            return;
        }
        b bVar2 = new b(cVar.f896c);
        bVar2.f893c = this.g;
        bVar2.b(6L);
        v(bVar2, 9);
        c cVar2 = this.e[9].get("ColorSpace");
        if (cVar2 != null) {
            this.e[1].put("ColorSpace", cVar2);
        }
    }

    public final void m(b bVar) {
        l(bVar);
        if (this.e[0].get("JpgFromRaw") != null) {
            g(bVar, this.p, 5);
        }
        c cVar = this.e[0].get("ISO");
        c cVar2 = this.e[1].get("PhotographicSensitivity");
        if (cVar == null || cVar2 != null) {
            return;
        }
        this.e[1].put("PhotographicSensitivity", cVar);
    }

    public final void n(b bVar) {
        byte[] bArr = b0;
        bVar.skipBytes(bArr.length);
        byte[] bArr2 = new byte[bVar.available()];
        bVar.readFully(bArr2);
        this.l = bArr.length;
        u(bArr2, 0);
    }

    public final void o(b bVar) {
        if (q) {
            Log.d("ExifInterface", "getWebpAttributes starting with: " + bVar);
        }
        bVar.f893c = ByteOrder.LITTLE_ENDIAN;
        bVar.skipBytes(D.length);
        int readInt = bVar.readInt() + 8;
        int skipBytes = bVar.skipBytes(E.length) + 8;
        while (true) {
            try {
                byte[] bArr = new byte[4];
                if (bVar.read(bArr) != 4) {
                    throw new IOException("Encountered invalid length while parsing WebP chunktype");
                }
                int readInt2 = bVar.readInt();
                int i = skipBytes + 4 + 4;
                if (Arrays.equals(F, bArr)) {
                    byte[] bArr2 = new byte[readInt2];
                    if (bVar.read(bArr2) == readInt2) {
                        this.l = i;
                        u(bArr2, 0);
                        this.l = i;
                        return;
                    } else {
                        throw new IOException("Failed to read given length for given PNG chunk type: " + b(bArr));
                    }
                }
                if (readInt2 % 2 == 1) {
                    readInt2++;
                }
                int i2 = i + readInt2;
                if (i2 == readInt) {
                    return;
                }
                if (i2 > readInt) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                int skipBytes2 = bVar.skipBytes(readInt2);
                if (skipBytes2 != readInt2) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                skipBytes = i + skipBytes2;
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt WebP file.");
            }
        }
    }

    public final void p(b bVar, HashMap hashMap) {
        c cVar = (c) hashMap.get("JPEGInterchangeFormat");
        c cVar2 = (c) hashMap.get("JPEGInterchangeFormatLength");
        if (cVar == null || cVar2 == null) {
            return;
        }
        int f = cVar.f(this.g);
        int f2 = cVar2.f(this.g);
        if (this.f889c == 7) {
            f += this.m;
        }
        int min = Math.min(f2, bVar.d - f);
        if (f > 0 && min > 0) {
            int i = this.l + f;
            this.i = i;
            this.j = min;
            if (this.f888b == null && this.f887a == null) {
                bVar.b(i);
                bVar.readFully(new byte[min]);
            }
        }
        if (q) {
            Log.d("ExifInterface", "Setting thumbnail attributes with offset: " + f + ", length: " + min);
        }
    }

    public final boolean q(HashMap hashMap) {
        c cVar = (c) hashMap.get("ImageLength");
        c cVar2 = (c) hashMap.get("ImageWidth");
        if (cVar == null || cVar2 == null) {
            return false;
        }
        return cVar.f(this.g) <= 512 && cVar2.f(this.g) <= 512;
    }

    public final void r(b bVar, int i) {
        ByteOrder t2 = t(bVar);
        this.g = t2;
        bVar.f893c = t2;
        int readUnsignedShort = bVar.readUnsignedShort();
        int i2 = this.f889c;
        if (i2 != 7 && i2 != 10 && readUnsignedShort != 42) {
            StringBuilder e2 = c.a.a.a.a.e("Invalid start code: ");
            e2.append(Integer.toHexString(readUnsignedShort));
            throw new IOException(e2.toString());
        }
        int readInt = bVar.readInt();
        if (readInt < 8 || readInt >= i) {
            throw new IOException(c.a.a.a.a.l("Invalid first Ifd offset: ", readInt));
        }
        int i3 = readInt - 8;
        if (i3 > 0 && bVar.skipBytes(i3) != i3) {
            throw new IOException(c.a.a.a.a.l("Couldn't jump to first Ifd: ", i3));
        }
    }

    public final void s() {
        for (int i = 0; i < this.e.length; i++) {
            Log.d("ExifInterface", "The size of tag group[" + i + "]: " + this.e[i].size());
            for (Map.Entry<String, c> entry : this.e[i].entrySet()) {
                c value = entry.getValue();
                StringBuilder e2 = c.a.a.a.a.e("tagName: ");
                e2.append(entry.getKey());
                e2.append(", tagType: ");
                e2.append(value.toString());
                e2.append(", tagValue: '");
                e2.append(value.g(this.g));
                e2.append("'");
                Log.d("ExifInterface", e2.toString());
            }
        }
    }

    public final ByteOrder t(b bVar) {
        short readShort = bVar.readShort();
        if (readShort == 18761) {
            if (q) {
                Log.d("ExifInterface", "readExifSegment: Byte Align II");
            }
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (readShort == 19789) {
            if (q) {
                Log.d("ExifInterface", "readExifSegment: Byte Align MM");
            }
            return ByteOrder.BIG_ENDIAN;
        }
        StringBuilder e2 = c.a.a.a.a.e("Invalid byte order: ");
        e2.append(Integer.toHexString(readShort));
        throw new IOException(e2.toString());
    }

    public final void u(byte[] bArr, int i) {
        b bVar = new b(bArr);
        r(bVar, bArr.length);
        v(bVar, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x02fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void v(b.l.a.a.b r24, int r25) {
        /*
            Method dump skipped, instructions count: 1040
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b.l.a.a.v(b.l.a.a$b, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void w(b.l.a.a.b r20) {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b.l.a.a.w(b.l.a.a$b):void");
    }

    public final void y(int i, int i2) {
        String str;
        if (this.e[i].isEmpty() || this.e[i2].isEmpty()) {
            if (q) {
                Log.d("ExifInterface", "Cannot perform swap since only one image data exists");
                return;
            }
            return;
        }
        c cVar = this.e[i].get("ImageLength");
        c cVar2 = this.e[i].get("ImageWidth");
        c cVar3 = this.e[i2].get("ImageLength");
        c cVar4 = this.e[i2].get("ImageWidth");
        if (cVar == null || cVar2 == null) {
            if (!q) {
                return;
            } else {
                str = "First image does not contain valid size information";
            }
        } else {
            if (cVar3 != null && cVar4 != null) {
                int f = cVar.f(this.g);
                int f2 = cVar2.f(this.g);
                int f3 = cVar3.f(this.g);
                int f4 = cVar4.f(this.g);
                if (f >= f3 || f2 >= f4) {
                    return;
                }
                HashMap<String, c>[] hashMapArr = this.e;
                HashMap<String, c> hashMap = hashMapArr[i];
                hashMapArr[i] = hashMapArr[i2];
                hashMapArr[i2] = hashMap;
                return;
            }
            if (!q) {
                return;
            } else {
                str = "Second image does not contain valid size information";
            }
        }
        Log.d("ExifInterface", str);
    }

    public final void z(b bVar, int i) {
        c cVar;
        StringBuilder e2;
        String arrays;
        c d2;
        c d3;
        c cVar2 = this.e[i].get("DefaultCropSize");
        c cVar3 = this.e[i].get("SensorTopBorder");
        c cVar4 = this.e[i].get("SensorLeftBorder");
        c cVar5 = this.e[i].get("SensorBottomBorder");
        c cVar6 = this.e[i].get("SensorRightBorder");
        if (cVar2 == null) {
            if (cVar3 == null || cVar4 == null || cVar5 == null || cVar6 == null) {
                c cVar7 = this.e[i].get("ImageLength");
                c cVar8 = this.e[i].get("ImageWidth");
                if ((cVar7 == null || cVar8 == null) && (cVar = this.e[i].get("JPEGInterchangeFormat")) != null) {
                    g(bVar, cVar.f(this.g), i);
                    return;
                }
                return;
            }
            int f = cVar3.f(this.g);
            int f2 = cVar5.f(this.g);
            int f3 = cVar6.f(this.g);
            int f4 = cVar4.f(this.g);
            if (f2 <= f || f3 <= f4) {
                return;
            }
            c d4 = c.d(f2 - f, this.g);
            c d5 = c.d(f3 - f4, this.g);
            this.e[i].put("ImageLength", d4);
            this.e[i].put("ImageWidth", d5);
            return;
        }
        if (cVar2.f894a == 5) {
            e[] eVarArr = (e[]) cVar2.h(this.g);
            if (eVarArr == null || eVarArr.length != 2) {
                e2 = c.a.a.a.a.e("Invalid crop size values. cropSize=");
                arrays = Arrays.toString(eVarArr);
                e2.append(arrays);
                Log.w("ExifInterface", e2.toString());
                return;
            }
            d2 = c.c(eVarArr[0], this.g);
            d3 = c.c(eVarArr[1], this.g);
            this.e[i].put("ImageWidth", d2);
            this.e[i].put("ImageLength", d3);
        }
        int[] iArr = (int[]) cVar2.h(this.g);
        if (iArr == null || iArr.length != 2) {
            e2 = c.a.a.a.a.e("Invalid crop size values. cropSize=");
            arrays = Arrays.toString(iArr);
            e2.append(arrays);
            Log.w("ExifInterface", e2.toString());
            return;
        }
        d2 = c.d(iArr[0], this.g);
        d3 = c.d(iArr[1], this.g);
        this.e[i].put("ImageWidth", d2);
        this.e[i].put("ImageLength", d3);
    }
}
