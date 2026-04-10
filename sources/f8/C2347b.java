package f8;

import A.C0542c0;
import A.C0644w3;
import A.N;
import A.P;
import A3.H2;
import V1.A;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.location.Location;
import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.system.OsConstants;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import com.arcsoft.camera.wideselfie.ArcWideSelfieDef;
import com.faceunity.core.camera.FUCameraConstants;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.google.common.base.Ascii;
import com.iqiyi.android.qigsaw.core.splitreport.SplitLoadError;
import com.iqiyi.android.qigsaw.core.splitreport.SplitUpdateErrorCode;
import com.xiaomi.engine.CameraOperationMode;
import com.xiaomi.onetrack.util.ab;
import f8.C2347b;
import f8.C2348c;
import h.C2661c;
import h.C2663e;
import h8.InterfaceC2690a;
import i.C2735l;
import i8.C2762a;
import i8.i;
import i8.j;
import i8.k;
import i8.l;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.BiConsumer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.CRC32;
import okhttp3.internal.ws.WebSocketProtocol;
import org.apache.poi.hslf.model.PPFont;
import org.apache.poi.ss.formula.ptg.RefErrorPtg;

/* JADX INFO: renamed from: f8.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C2347b {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public static final SimpleDateFormat f22070X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public static final SimpleDateFormat f22071Y;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final e f22076d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final e[][] f22077e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final e[] f22078f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final HashMap<Integer, e>[] f22079g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final HashMap<String, e>[] f22080h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final HashSet<String> f22081i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final HashMap<Integer, Integer> f22082j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final Charset f22083k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final byte[] f22084l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final byte[] f22085m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final byte[] f22086n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final Pattern f22087o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final Pattern f22088p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final Pattern f22089q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public static final Pattern f22090r0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f22092a;
    public FileDescriptor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AssetManager.AssetInputStream f22093c;
    public int d;
    public final boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap<String, d>[] f22094f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Ue.a f22095g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final i f22096h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public InterfaceC2690a f22097i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public final Vg.e f22098j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f22099k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final HashSet f22100l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ByteOrder f22101m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f22102n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f22103o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f22104p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f22105q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f22106r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public byte[] f22107s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f22108t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f22109u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f22110v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f22111w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f22112x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f22113y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final boolean f22091z = Log.isLoggable("ExifInterface", 3);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final List<Integer> f22048A = Arrays.asList(1, 6, 3, 8);

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final List<Integer> f22049B = Arrays.asList(2, 7, 4, 5);

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final int[] f22050C = {8, 8, 8};

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final int[] f22051D = {8};

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final byte[] f22052E = {-1, -40, -1};

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final byte[] f22053F = {102, 116, 121, 112};

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final byte[] f22054G = {109, 105, 102, 49};

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final byte[] f22055H = {104, 101, 105, 99};

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final byte[] f22056I = {79, 76, 89, 77, PPFont.FF_DECORATIVE, 0};

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final byte[] f22057J = {79, 76, 89, 77, PPFont.FF_DECORATIVE, 85, 83, 0, 73, 73};

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final byte[] f22058K = {-119, PPFont.FF_DECORATIVE, 78, 71, 13, 10, Ascii.SUB, 10};
    public static final byte[] L = {101, 88, 73, 102};

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final byte[] f22059M = {73, 72, 68, 82};

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final byte[] f22060N = {73, 69, 78, 68};

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public static final byte[] f22061O = {82, 73, 70, 70};

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public static final byte[] f22062P = {87, 69, 66, PPFont.FF_DECORATIVE};

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final byte[] f22063Q = {69, 88, 73, 70};

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public static final byte[] f22064R = {-99, 1, RefErrorPtg.sid};

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public static final byte[] f22065S = "VP8X".getBytes(Charset.defaultCharset());

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public static final byte[] f22066T = "VP8L".getBytes(Charset.defaultCharset());

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final byte[] f22067U = "VP8 ".getBytes(Charset.defaultCharset());

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public static final byte[] f22068V = "ANIM".getBytes(Charset.defaultCharset());

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final byte[] f22069W = "ANMF".getBytes(Charset.defaultCharset());

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final String[] f22072Z = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final int[] f22073a0 = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final byte[] f22074b0 = {65, 83, 67, 73, 73, 0, 0, 0};

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final e[] f22075c0 = {new e(ExifInterface.TAG_MAKE, 271, 2), new e(ExifInterface.TAG_MODEL, 272, 2), new e("XiaomiProduct", 39424, 2), new e("XiaomiComment", 39321, 2), new e("SmartFusion", 34970, 1), new e("focusPoint", 34960, 2), new e("depthMapVersion", 34968, 3), new e("motionPhoto", 34967, 1), new e("motionPhotoThirdParty", 39425, 1), new e("docPhoto", 34969, 1), new e("mtType", 42243, 4), new e("AiCompositionInfo", 34972, 2), new e("algoComment", 39594, 1), new e("mode", 42593, 2), new e("algorithmComment", 34953, 2), new e("aiType", 34965, 3), new e("frontMirror", 34966, 3), new e("depthMapBlurLevel", 34961, 3), new e("portraitLightingPattern", 34964, 3), new e("waterMark", 34962, 1), new e("waterMarkTime", 34963, 1), new e("themeCustomize", 34973, 2), new e("XiaomiAuxiliaryInfo", 34974, 2), new e("XiaomiCvSessionkeyType", 34975, 1), new e("XiaomiAIGC", 34976, 2), new e("XiaomiFaceRoi", 34978, 2), new e("XiaomiCamAccInfo", 34979, 2)};

    /* JADX INFO: renamed from: f8.b$a */
    public class a extends MediaDataSource {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f22114a;
        public final /* synthetic */ f b;

        public a(f fVar) {
            this.b = fVar;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
        }

        @Override // android.media.MediaDataSource
        public final long getSize() throws IOException {
            return -1L;
        }

        @Override // android.media.MediaDataSource
        public final int readAt(long j10, byte[] bArr, int i10, int i11) throws IOException {
            if (i11 == 0) {
                return 0;
            }
            if (j10 < 0) {
                return -1;
            }
            try {
                long j11 = this.f22114a;
                f fVar = this.b;
                if (j11 != j10) {
                    if (j11 >= 0 && j10 >= j11 + ((long) fVar.f22115a.available())) {
                        return -1;
                    }
                    fVar.b(j10);
                    this.f22114a = j10;
                }
                if (i11 > fVar.f22115a.available()) {
                    i11 = fVar.f22115a.available();
                }
                int i12 = fVar.read(bArr, i10, i11);
                if (i12 >= 0) {
                    this.f22114a += (long) i12;
                    return i12;
                }
            } catch (IOException unused) {
            }
            this.f22114a = -1L;
            return -1;
        }
    }

    /* JADX INFO: renamed from: f8.b$b, reason: collision with other inner class name */
    public static class C0301b extends InputStream implements DataInput {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final DataInputStream f22115a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ByteOrder f22116c;
        public byte[] d;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public C0301b(byte[] bArr) throws IOException {
            this(new ByteArrayInputStream(bArr), ByteOrder.BIG_ENDIAN);
        }

        public final void a(int i10) throws IOException {
            int i11 = 0;
            while (i11 < i10) {
                DataInputStream dataInputStream = this.f22115a;
                int i12 = i10 - i11;
                int iSkip = (int) dataInputStream.skip(i12);
                if (iSkip <= 0) {
                    if (this.d == null) {
                        this.d = new byte[8192];
                    }
                    iSkip = dataInputStream.read(this.d, 0, Math.min(8192, i12));
                    if (iSkip == -1) {
                        StringBuilder sbG = Mf.f.g(i10, "Reached EOF while skipping ", " bytes. ");
                        sbG.append(this.b);
                        throw new EOFException(sbG.toString());
                    }
                }
                i11 += iSkip;
            }
            this.b += i11;
        }

        @Override // java.io.InputStream
        public final int available() throws IOException {
            return this.f22115a.available();
        }

        @Override // java.io.InputStream
        public final void mark(int i10) {
            throw new UnsupportedOperationException("Mark is currently unsupported");
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // java.io.InputStream
        public final int read() throws IOException {
            this.b++;
            return this.f22115a.read();
        }

        @Override // java.io.DataInput
        public final boolean readBoolean() throws IOException {
            this.b++;
            return this.f22115a.readBoolean();
        }

        @Override // java.io.DataInput
        public final byte readByte() throws IOException {
            this.b++;
            int i10 = this.f22115a.read();
            if (i10 >= 0) {
                return (byte) i10;
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public final char readChar() throws IOException {
            this.b += 2;
            return this.f22115a.readChar();
        }

        @Override // java.io.DataInput
        public final double readDouble() throws IOException {
            return Double.longBitsToDouble(readLong());
        }

        @Override // java.io.DataInput
        public final float readFloat() throws IOException {
            return Float.intBitsToFloat(readInt());
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // java.io.DataInput
        public final void readFully(byte[] bArr, int i10, int i11) throws IOException {
            this.b += i11;
            DataInputStream dataInputStream = this.f22115a;
            dataInputStream.readFully(bArr, i10, i11);
            dataInputStream.reset();
        }

        @Override // java.io.DataInput
        public final int readInt() throws IOException {
            this.b += 4;
            DataInputStream dataInputStream = this.f22115a;
            int i10 = dataInputStream.read();
            int i11 = dataInputStream.read();
            int i12 = dataInputStream.read();
            int i13 = dataInputStream.read();
            if ((i10 | i11 | i12 | i13) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f22116c;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (i13 << 24) + (i12 << 16) + (i11 << 8) + i10;
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (i10 << 24) + (i11 << 16) + (i12 << 8) + i13;
            }
            throw new IOException("Invalid byte order: " + this.f22116c);
        }

        @Override // java.io.DataInput
        public final String readLine() throws IOException {
            Log.d("ExifInterface", "Currently unsupported");
            return null;
        }

        @Override // java.io.DataInput
        public final long readLong() throws IOException {
            this.b += 8;
            DataInputStream dataInputStream = this.f22115a;
            int i10 = dataInputStream.read();
            int i11 = dataInputStream.read();
            int i12 = dataInputStream.read();
            int i13 = dataInputStream.read();
            int i14 = dataInputStream.read();
            int i15 = dataInputStream.read();
            int i16 = dataInputStream.read();
            int i17 = dataInputStream.read();
            if ((i10 | i11 | i12 | i13 | i14 | i15 | i16 | i17) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f22116c;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (((long) i17) << 56) + (((long) i16) << 48) + (((long) i15) << 40) + (((long) i14) << 32) + (((long) i13) << 24) + (((long) i12) << 16) + (((long) i11) << 8) + ((long) i10);
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (((long) i10) << 56) + (((long) i11) << 48) + (((long) i12) << 40) + (((long) i13) << 32) + (((long) i14) << 24) + (((long) i15) << 16) + (((long) i16) << 8) + ((long) i17);
            }
            throw new IOException("Invalid byte order: " + this.f22116c);
        }

        @Override // java.io.DataInput
        public final short readShort() throws IOException {
            int i10;
            this.b += 2;
            DataInputStream dataInputStream = this.f22115a;
            int i11 = dataInputStream.read();
            int i12 = dataInputStream.read();
            if ((i11 | i12) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f22116c;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                i10 = (i12 << 8) + i11;
            } else {
                if (byteOrder != ByteOrder.BIG_ENDIAN) {
                    throw new IOException("Invalid byte order: " + this.f22116c);
                }
                i10 = (i11 << 8) + i12;
            }
            return (short) i10;
        }

        @Override // java.io.DataInput
        public final String readUTF() throws IOException {
            this.b += 2;
            return this.f22115a.readUTF();
        }

        @Override // java.io.DataInput
        public final int readUnsignedByte() throws IOException {
            this.b++;
            return this.f22115a.readUnsignedByte();
        }

        @Override // java.io.DataInput
        public final int readUnsignedShort() throws IOException {
            this.b += 2;
            DataInputStream dataInputStream = this.f22115a;
            int i10 = dataInputStream.read();
            int i11 = dataInputStream.read();
            if ((i10 | i11) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f22116c;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (i11 << 8) + i10;
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (i10 << 8) + i11;
            }
            throw new IOException("Invalid byte order: " + this.f22116c);
        }

        @Override // java.io.InputStream
        public final void reset() throws IOException {
            this.b = 0;
            this.f22115a.reset();
        }

        @Override // java.io.DataInput
        public final int skipBytes(int i10) throws IOException {
            throw new UnsupportedOperationException("skipBytes is currently unsupported");
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public C0301b(InputStream inputStream) throws IOException {
            this(inputStream, ByteOrder.BIG_ENDIAN);
        }

        public C0301b(InputStream inputStream, ByteOrder byteOrder) {
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            this.f22115a = dataInputStream;
            dataInputStream.mark(0);
            this.b = 0;
            this.f22116c = byteOrder;
        }

        @Override // java.io.InputStream
        public final int read(byte[] bArr, int i10, int i11) throws IOException {
            int i12 = this.f22115a.read(bArr, i10, i11);
            this.b += i12;
            return i12;
        }

        @Override // java.io.DataInput
        public final void readFully(byte[] bArr) throws IOException {
            this.b += bArr.length;
            this.f22115a.readFully(bArr);
        }
    }

    /* JADX INFO: renamed from: f8.b$d */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f22119a;
        public final int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f22120c;
        public byte[] d;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public d(int i10, int i11, byte[] bArr) {
            this(-1L, bArr, i10, i11);
        }

        public static d a(String str) {
            if (str.length() == 1 && str.charAt(0) >= '0' && str.charAt(0) <= '1') {
                return new d(1, 1, new byte[]{(byte) (str.charAt(0) - '0')});
            }
            byte[] bytes = str.getBytes(C2347b.f22083k0);
            return new d(1, bytes.length, bytes);
        }

        public static d b(double[] dArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[C2347b.f22073a0[12] * dArr.length]);
            byteBufferWrap.order(byteOrder);
            for (double d : dArr) {
                byteBufferWrap.putDouble(d);
            }
            return new d(12, dArr.length, byteBufferWrap.array());
        }

        public static d c(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[C2347b.f22073a0[9] * iArr.length]);
            byteBufferWrap.order(byteOrder);
            for (int i10 : iArr) {
                byteBufferWrap.putInt(i10);
            }
            return new d(9, iArr.length, byteBufferWrap.array());
        }

        public static d d(String str) {
            byte[] bytes = (str + (char) 0).getBytes(C2347b.f22083k0);
            return new d(2, bytes.length, bytes);
        }

        public static d e(long j10, ByteOrder byteOrder) {
            return f(new long[]{j10}, byteOrder);
        }

        public static d f(long[] jArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[C2347b.f22073a0[4] * jArr.length]);
            byteBufferWrap.order(byteOrder);
            for (long j10 : jArr) {
                byteBufferWrap.putInt((int) j10);
            }
            return new d(4, jArr.length, byteBufferWrap.array());
        }

        public static d g(f8.d[] dVarArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[C2347b.f22073a0[5] * dVarArr.length]);
            byteBufferWrap.order(byteOrder);
            for (f8.d dVar : dVarArr) {
                byteBufferWrap.putInt((int) dVar.f22123a);
                byteBufferWrap.putInt((int) dVar.b);
            }
            return new d(5, dVarArr.length, byteBufferWrap.array());
        }

        public static d h(int i10, ByteOrder byteOrder) {
            return i(new int[]{i10}, byteOrder);
        }

        public static d i(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[C2347b.f22073a0[3] * iArr.length]);
            byteBufferWrap.order(byteOrder);
            for (int i10 : iArr) {
                byteBufferWrap.putShort((short) i10);
            }
            return new d(3, iArr.length, byteBufferWrap.array());
        }

        public final double j(ByteOrder byteOrder) throws Throwable {
            Object objM = m(byteOrder);
            if (objM == null) {
                throw new NumberFormatException("NULL can't be converted to a double value");
            }
            if (objM instanceof String) {
                return Double.parseDouble((String) objM);
            }
            if (objM instanceof long[]) {
                if (((long[]) objM).length == 1) {
                    return r3[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objM instanceof int[]) {
                if (((int[]) objM).length == 1) {
                    return r3[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objM instanceof double[]) {
                double[] dArr = (double[]) objM;
                if (dArr.length == 1) {
                    return dArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(objM instanceof f8.d[])) {
                throw new NumberFormatException("Couldn't find a double value");
            }
            f8.d[] dVarArr = (f8.d[]) objM;
            if (dVarArr.length != 1) {
                throw new NumberFormatException("There are more than one component");
            }
            f8.d dVar = dVarArr[0];
            return dVar.f22123a / dVar.b;
        }

        public final int k(ByteOrder byteOrder) throws Throwable {
            Object objM = m(byteOrder);
            if (objM == null) {
                throw new NumberFormatException("NULL can't be converted to a integer value");
            }
            if (objM instanceof String) {
                return Integer.parseInt((String) objM);
            }
            if (objM instanceof long[]) {
                long[] jArr = (long[]) objM;
                if (jArr.length == 1) {
                    return (int) jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(objM instanceof int[])) {
                throw new NumberFormatException("Couldn't find a integer value");
            }
            int[] iArr = (int[]) objM;
            if (iArr.length == 1) {
                return iArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }

        public final String l(ByteOrder byteOrder) throws Throwable {
            Object objM = m(byteOrder);
            if (objM == null) {
                return null;
            }
            if (objM instanceof String) {
                return (String) objM;
            }
            StringBuilder sb2 = new StringBuilder();
            int i10 = 0;
            if (objM instanceof long[]) {
                long[] jArr = (long[]) objM;
                while (i10 < jArr.length) {
                    sb2.append(jArr[i10]);
                    i10++;
                    if (i10 != jArr.length) {
                        sb2.append(ab.b);
                    }
                }
                return sb2.toString();
            }
            if (objM instanceof int[]) {
                int[] iArr = (int[]) objM;
                while (i10 < iArr.length) {
                    sb2.append(iArr[i10]);
                    i10++;
                    if (i10 != iArr.length) {
                        sb2.append(ab.b);
                    }
                }
                return sb2.toString();
            }
            if (objM instanceof double[]) {
                double[] dArr = (double[]) objM;
                while (i10 < dArr.length) {
                    sb2.append(dArr[i10]);
                    i10++;
                    if (i10 != dArr.length) {
                        sb2.append(ab.b);
                    }
                }
                return sb2.toString();
            }
            if (!(objM instanceof f8.d[])) {
                return null;
            }
            f8.d[] dVarArr = (f8.d[]) objM;
            while (i10 < dVarArr.length) {
                sb2.append(dVarArr[i10].f22123a);
                sb2.append('/');
                sb2.append(dVarArr[i10].b);
                i10++;
                if (i10 != dVarArr.length) {
                    sb2.append(ab.b);
                }
            }
            return sb2.toString();
        }

        /* JADX WARN: Can't wrap try/catch for region: R(9:88|(2:90|(2:91|(2:93|(2:180|95)(1:96))(2:179|97)))|98|(2:100|(6:182|102|108|159|109|113)(3:103|(2:105|184)(2:106|183)|107))|181|108|159|109|113) */
        /* JADX WARN: Code restructure failed: missing block: B:111:0x012c, code lost:
        
            r14 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:112:0x012d, code lost:
        
            android.util.Log.e("ExifInterface", "IOException occurred while closing InputStream", r14);
         */
        /* JADX WARN: Not initialized variable reg: 5, insn: 0x0032: MOVE (r4 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]), block:B:17:0x0032 */
        /* JADX WARN: Removed duplicated region for block: B:170:0x0177 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Type inference failed for: r13v13, types: [int[], java.io.Serializable] */
        /* JADX WARN: Type inference failed for: r13v14, types: [java.io.Serializable, long[]] */
        /* JADX WARN: Type inference failed for: r13v15, types: [f8.d[], java.io.Serializable] */
        /* JADX WARN: Type inference failed for: r13v16, types: [int[], java.io.Serializable] */
        /* JADX WARN: Type inference failed for: r13v17, types: [int[], java.io.Serializable] */
        /* JADX WARN: Type inference failed for: r13v18, types: [f8.d[], java.io.Serializable] */
        /* JADX WARN: Type inference failed for: r13v19, types: [double[], java.io.Serializable] */
        /* JADX WARN: Type inference failed for: r13v20, types: [double[], java.io.Serializable] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Serializable m(ByteOrder byteOrder) throws Throwable {
            C0301b c0301b;
            InputStream inputStream;
            byte b;
            int length = 0;
            InputStream inputStream2 = null;
            try {
                try {
                    c0301b = new C0301b(this.d);
                    try {
                        c0301b.f22116c = byteOrder;
                        int i10 = this.f22119a;
                        int i11 = this.b;
                        switch (i10) {
                            case 1:
                            case 6:
                                byte[] bArr = this.d;
                                if (bArr.length != 1 || (b = bArr[0]) < 0 || b > 1) {
                                    String str = new String(bArr, C2347b.f22083k0);
                                    try {
                                        c0301b.close();
                                        break;
                                    } catch (IOException e) {
                                        Log.e("ExifInterface", "IOException occurred while closing InputStream", e);
                                    }
                                    return str;
                                }
                                String str2 = new String(new char[]{(char) (b + PPFont.FF_MODERN)});
                                try {
                                    c0301b.close();
                                    break;
                                } catch (IOException e2) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e2);
                                }
                                return str2;
                            case 2:
                            case 7:
                                if (i11 >= C2347b.f22074b0.length) {
                                    int i12 = 0;
                                    while (true) {
                                        byte[] bArr2 = C2347b.f22074b0;
                                        if (i12 >= bArr2.length) {
                                            length = bArr2.length;
                                        } else if (this.d[i12] == bArr2[i12]) {
                                            i12++;
                                        }
                                    }
                                }
                                StringBuilder sb2 = new StringBuilder();
                                while (length < i11) {
                                    byte b4 = this.d[length];
                                    if (b4 == 0) {
                                        String string = sb2.toString();
                                        c0301b.close();
                                        return string;
                                    }
                                    if (b4 >= 32) {
                                        sb2.append((char) b4);
                                    } else {
                                        sb2.append('?');
                                    }
                                    length++;
                                }
                                String string2 = sb2.toString();
                                c0301b.close();
                                return string2;
                            case 3:
                                ?? r13 = new int[i11];
                                while (length < i11) {
                                    r13[length] = c0301b.readUnsignedShort();
                                    length++;
                                }
                                try {
                                    c0301b.close();
                                    break;
                                } catch (IOException e4) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e4);
                                }
                                return r13;
                            case 4:
                                ?? r132 = new long[i11];
                                while (length < i11) {
                                    r132[length] = ((long) c0301b.readInt()) & 4294967295L;
                                    length++;
                                }
                                try {
                                    c0301b.close();
                                    break;
                                } catch (IOException e7) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e7);
                                }
                                return r132;
                            case 5:
                                ?? r133 = new f8.d[i11];
                                while (length < i11) {
                                    r133[length] = new f8.d(((long) c0301b.readInt()) & 4294967295L, ((long) c0301b.readInt()) & 4294967295L);
                                    length++;
                                }
                                try {
                                    c0301b.close();
                                    break;
                                } catch (IOException e10) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e10);
                                }
                                return r133;
                            case 8:
                                ?? r134 = new int[i11];
                                while (length < i11) {
                                    r134[length] = c0301b.readShort();
                                    length++;
                                }
                                try {
                                    c0301b.close();
                                    break;
                                } catch (IOException e11) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e11);
                                }
                                return r134;
                            case 9:
                                ?? r135 = new int[i11];
                                while (length < i11) {
                                    r135[length] = c0301b.readInt();
                                    length++;
                                }
                                try {
                                    c0301b.close();
                                    break;
                                } catch (IOException e12) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e12);
                                }
                                return r135;
                            case 10:
                                ?? r136 = new f8.d[i11];
                                while (length < i11) {
                                    r136[length] = new f8.d(c0301b.readInt(), c0301b.readInt());
                                    length++;
                                }
                                try {
                                    c0301b.close();
                                    break;
                                } catch (IOException e13) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e13);
                                }
                                return r136;
                            case 11:
                                ?? r137 = new double[i11];
                                while (length < i11) {
                                    r137[length] = c0301b.readFloat();
                                    length++;
                                }
                                try {
                                    c0301b.close();
                                    break;
                                } catch (IOException e14) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e14);
                                }
                                return r137;
                            case 12:
                                ?? r138 = new double[i11];
                                while (length < i11) {
                                    r138[length] = c0301b.readDouble();
                                    length++;
                                }
                                try {
                                    c0301b.close();
                                    break;
                                } catch (IOException e15) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e15);
                                }
                                return r138;
                            default:
                                try {
                                    c0301b.close();
                                    break;
                                } catch (IOException e16) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e16);
                                }
                                return null;
                        }
                    } catch (IOException e17) {
                        e = e17;
                        Log.w("ExifInterface", "IOException occurred during reading a value", e);
                        if (c0301b != null) {
                            try {
                                c0301b.close();
                            } catch (IOException e18) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e18);
                            }
                        }
                        return null;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    inputStream2 = inputStream;
                    if (inputStream2 != null) {
                        try {
                            inputStream2.close();
                        } catch (IOException e19) {
                            Log.e("ExifInterface", "IOException occurred while closing InputStream", e19);
                        }
                    }
                    throw th;
                }
            } catch (IOException e20) {
                e = e20;
                c0301b = null;
            } catch (Throwable th3) {
                th = th3;
                if (inputStream2 != null) {
                }
                throw th;
            }
        }

        public int n() {
            return C2347b.f22073a0[this.f22119a] * this.b;
        }

        @NonNull
        public final String toString() {
            StringBuilder sb2 = new StringBuilder("(");
            sb2.append(C2347b.f22072Z[this.f22119a]);
            sb2.append(", data length:");
            return C0542c0.k(sb2, ")", this.d.length);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public d(long j10, byte[] bArr, int i10, int i11) {
            this.f22119a = i10;
            this.b = i11;
            this.f22120c = j10;
            this.d = bArr;
        }

        public d(d dVar) {
            this.f22119a = dVar.f22119a;
            this.b = dVar.b;
            this.f22120c = dVar.f22120c;
            this.d = dVar.d;
        }
    }

    static {
        e[] eVarArr = {new e(ExifInterface.TAG_NEW_SUBFILE_TYPE, 254, 4), new e(ExifInterface.TAG_SUBFILE_TYPE, 255, 4), new e(ExifInterface.TAG_IMAGE_WIDTH, 256, 3, 4), new e(ExifInterface.TAG_IMAGE_LENGTH, 257, 3, 4), new e(ExifInterface.TAG_BITS_PER_SAMPLE, 258, 3), new e(ExifInterface.TAG_COMPRESSION, ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB16_B4G4R4, 3), new e(ExifInterface.TAG_PHOTOMETRIC_INTERPRETATION, ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB16_R5G5B5, 3), new e(ExifInterface.TAG_IMAGE_DESCRIPTION, FUCameraConstants.FRONT_CAMERA_ORIENTATION, 2), new e(ExifInterface.TAG_MAKE, 271, 2), new e(ExifInterface.TAG_MODEL, 272, 2), new e(ExifInterface.TAG_STRIP_OFFSETS, 273, 3, 4), new e("Orientation", 274, 3), new e(ExifInterface.TAG_SAMPLES_PER_PIXEL, 277, 3), new e(ExifInterface.TAG_ROWS_PER_STRIP, 278, 3, 4), new e(ExifInterface.TAG_STRIP_BYTE_COUNTS, 279, 3, 4), new e(ExifInterface.TAG_X_RESOLUTION, 282, 5), new e(ExifInterface.TAG_Y_RESOLUTION, 283, 5), new e(ExifInterface.TAG_PLANAR_CONFIGURATION, 284, 3), new e(ExifInterface.TAG_RESOLUTION_UNIT, 296, 3), new e(ExifInterface.TAG_TRANSFER_FUNCTION, 301, 3), new e(ExifInterface.TAG_SOFTWARE, 305, 2), new e(ExifInterface.TAG_DATETIME, 306, 2), new e(ExifInterface.TAG_ARTIST, 315, 2), new e(ExifInterface.TAG_WHITE_POINT, TypedValues.AttributesType.TYPE_PIVOT_TARGET, 5), new e(ExifInterface.TAG_PRIMARY_CHROMATICITIES, 319, 5), new e("SubIFDPointer", 330, 4), new e(ExifInterface.TAG_JPEG_INTERCHANGE_FORMAT, 513, 4), new e(ExifInterface.TAG_JPEG_INTERCHANGE_FORMAT_LENGTH, 514, 4), new e(ExifInterface.TAG_Y_CB_CR_COEFFICIENTS, 529, 5), new e(ExifInterface.TAG_Y_CB_CR_SUB_SAMPLING, 530, 3), new e(ExifInterface.TAG_Y_CB_CR_POSITIONING, 531, 3), new e(ExifInterface.TAG_REFERENCE_BLACK_WHITE, 532, 5), new e(ExifInterface.TAG_COPYRIGHT, 33432, 2), new e(ExifInterface.TAG_EXPOSURE_TIME, 33434, 5), new e(ExifInterface.TAG_F_NUMBER, 33437, 5), new e("ExifIFDPointer", 34665, 4), new e("GPSInfoIFDPointer", 34853, 4), new e(ExifInterface.TAG_PHOTOGRAPHIC_SENSITIVITY, 34855, 3), new e(ExifInterface.TAG_RW2_SENSOR_TOP_BORDER, 4, 4), new e(ExifInterface.TAG_RW2_SENSOR_LEFT_BORDER, 5, 4), new e(ExifInterface.TAG_RW2_SENSOR_BOTTOM_BORDER, 6, 4), new e(ExifInterface.TAG_RW2_SENSOR_RIGHT_BORDER, 7, 4), new e(ExifInterface.TAG_RW2_ISO, 23, 3), new e(ExifInterface.TAG_RW2_JPG_FROM_RAW, 46, 7), new e("Xmp", 700, 1), new e("XiaomiComment", 39321, 2), new e("XiaomiProduct", 39424, 2), new e("SmartFusion", 34970, 1), new e(ExifInterface.TAG_FOCAL_LENGTH, 37386, 5), new e(ExifInterface.TAG_FOCAL_LENGTH_IN_35MM_FILM, 41989, 3), new e(ExifInterface.TAG_DNG_VERSION, 50706, 1), new e("XiaomiFaceRoi", 34978, 2), new e("XiaomiCamAccInfo", 34979, 2), new e("themeCustomize", 34973, 2)};
        e[] eVarArr2 = {new e(ExifInterface.TAG_EXPOSURE_TIME, 33434, 5), new e(ExifInterface.TAG_F_NUMBER, 33437, 5), new e(ExifInterface.TAG_EXPOSURE_PROGRAM, 34850, 3), new e(ExifInterface.TAG_SPECTRAL_SENSITIVITY, 34852, 2), new e(ExifInterface.TAG_PHOTOGRAPHIC_SENSITIVITY, 34855, 3), new e(ExifInterface.TAG_OECF, 34856, 7), new e(ExifInterface.TAG_SENSITIVITY_TYPE, 34864, 3), new e(ExifInterface.TAG_STANDARD_OUTPUT_SENSITIVITY, 34865, 4), new e(ExifInterface.TAG_RECOMMENDED_EXPOSURE_INDEX, 34866, 4), new e(ExifInterface.TAG_ISO_SPEED, 34867, 4), new e(ExifInterface.TAG_ISO_SPEED_LATITUDE_YYY, 34868, 4), new e(ExifInterface.TAG_ISO_SPEED_LATITUDE_ZZZ, 34869, 4), new e("focusPoint", 34960, 2), new e("motionPhoto", 34967, 1), new e("motionPhotoThirdParty", 39425, 1), new e("depthMapVersion", 34968, 3), new e("docPhoto", 34969, 1), new e(ExifInterface.TAG_EXIF_VERSION, CameraOperationMode.SESSION_OPERATION_MODE_ALGO_UP, 2), new e(ExifInterface.TAG_DATETIME_ORIGINAL, 36867, 2), new e(ExifInterface.TAG_DATETIME_DIGITIZED, 36868, 2), new e("OffsetTime", 36880, 2), new e("OffsetTimeOriginal", 36881, 2), new e("OffsetTimeDigitized", 36882, 2), new e(ExifInterface.TAG_COMPONENTS_CONFIGURATION, 37121, 7), new e(ExifInterface.TAG_COMPRESSED_BITS_PER_PIXEL, 37122, 5), new e(ExifInterface.TAG_SHUTTER_SPEED_VALUE, 37377, 10), new e(ExifInterface.TAG_APERTURE_VALUE, 37378, 5), new e(ExifInterface.TAG_BRIGHTNESS_VALUE, 37379, 10), new e(ExifInterface.TAG_EXPOSURE_BIAS_VALUE, 37380, 10), new e(ExifInterface.TAG_MAX_APERTURE_VALUE, 37381, 5), new e(ExifInterface.TAG_SUBJECT_DISTANCE, 37382, 5), new e(ExifInterface.TAG_METERING_MODE, 37383, 3), new e(ExifInterface.TAG_LIGHT_SOURCE, 37384, 3), new e(ExifInterface.TAG_FLASH, 37385, 3), new e(ExifInterface.TAG_FOCAL_LENGTH, 37386, 5), new e(ExifInterface.TAG_SUBJECT_AREA, 37396, 3), new e(ExifInterface.TAG_MAKER_NOTE, 37500, 7), new e(ExifInterface.TAG_USER_COMMENT, 37510, 7), new e(ExifInterface.TAG_SUBSEC_TIME, 37520, 2), new e(ExifInterface.TAG_SUBSEC_TIME_ORIGINAL, 37521, 2), new e(ExifInterface.TAG_SUBSEC_TIME_DIGITIZED, 37522, 2), new e(ExifInterface.TAG_FLASHPIX_VERSION, 40960, 7), new e(ExifInterface.TAG_COLOR_SPACE, 40961, 3), new e(ExifInterface.TAG_PIXEL_X_DIMENSION, 40962, 3, 4), new e(ExifInterface.TAG_PIXEL_Y_DIMENSION, 40963, 3, 4), new e(ExifInterface.TAG_RELATED_SOUND_FILE, 40964, 2), new e("InteroperabilityIFDPointer", 40965, 4), new e(ExifInterface.TAG_FLASH_ENERGY, 41483, 5), new e(ExifInterface.TAG_SPATIAL_FREQUENCY_RESPONSE, 41484, 7), new e(ExifInterface.TAG_FOCAL_PLANE_X_RESOLUTION, 41486, 5), new e(ExifInterface.TAG_FOCAL_PLANE_Y_RESOLUTION, 41487, 5), new e(ExifInterface.TAG_FOCAL_PLANE_RESOLUTION_UNIT, 41488, 3), new e(ExifInterface.TAG_SUBJECT_LOCATION, 41492, 3), new e(ExifInterface.TAG_EXPOSURE_INDEX, 41493, 5), new e(ExifInterface.TAG_SENSING_METHOD, 41495, 3), new e(ExifInterface.TAG_FILE_SOURCE, 41728, 7), new e(ExifInterface.TAG_SCENE_TYPE, 41729, 7), new e(ExifInterface.TAG_CFA_PATTERN, 41730, 7), new e(ExifInterface.TAG_CUSTOM_RENDERED, 41985, 3), new e(ExifInterface.TAG_EXPOSURE_MODE, 41986, 3), new e(ExifInterface.TAG_WHITE_BALANCE, 41987, 3), new e(ExifInterface.TAG_DIGITAL_ZOOM_RATIO, 41988, 5), new e(ExifInterface.TAG_FOCAL_LENGTH_IN_35MM_FILM, 41989, 3), new e(ExifInterface.TAG_SCENE_CAPTURE_TYPE, 41990, 3), new e(ExifInterface.TAG_GAIN_CONTROL, 41991, 3), new e(ExifInterface.TAG_CONTRAST, 41992, 3), new e(ExifInterface.TAG_SATURATION, 41993, 3), new e(ExifInterface.TAG_SHARPNESS, 41994, 3), new e(ExifInterface.TAG_DEVICE_SETTING_DESCRIPTION, 41995, 7), new e(ExifInterface.TAG_SUBJECT_DISTANCE_RANGE, 41996, 3), new e(ExifInterface.TAG_IMAGE_UNIQUE_ID, 42016, 2), new e(ExifInterface.TAG_CAMARA_OWNER_NAME, 42032, 2), new e(ExifInterface.TAG_BODY_SERIAL_NUMBER, 42033, 2), new e(ExifInterface.TAG_LENS_SPECIFICATION, 42034, 5), new e(ExifInterface.TAG_LENS_MAKE, 42035, 2), new e(ExifInterface.TAG_LENS_MODEL, 42036, 2), new e(ExifInterface.TAG_GAMMA, 42240, 5), new e("mtType", 42243, 4), new e(ExifInterface.TAG_DNG_VERSION, 50706, 1), new e(ExifInterface.TAG_DEFAULT_CROP_SIZE, 50720, 3, 4), new e("XiaomiComment", 39321, 2), new e("XiaomiProduct", 39424, 2), new e("SmartFusion", 34970, 1), new e("AiCompositionInfo", 34972, 2), new e("algoComment", 39594, 1), new e("mode", 42593, 2), new e("algorithmComment", 34953, 2), new e("aiType", 34965, 3), new e("frontMirror", 34966, 3), new e("depthMapBlurLevel", 34961, 3), new e("portraitLightingPattern", 34964, 3), new e("waterMark", 34962, 1), new e("waterMarkTime", 34963, 1), new e("themeCustomize", 34973, 2), new e("XiaomiAuxiliaryInfo", 34974, 2), new e("XiaomiCvSessionkeyType", 34975, 1), new e("XiaomiAIGC", 34976, 2)};
        e[] eVarArr3 = {new e(ExifInterface.TAG_GPS_VERSION_ID, 0, 1), new e(ExifInterface.TAG_GPS_LATITUDE_REF, 1, 2), new e(ExifInterface.TAG_GPS_LATITUDE, 2, 5, 10), new e(ExifInterface.TAG_GPS_LONGITUDE_REF, 3, 2), new e(ExifInterface.TAG_GPS_LONGITUDE, 4, 5, 10), new e(ExifInterface.TAG_GPS_ALTITUDE_REF, 5, 1), new e(ExifInterface.TAG_GPS_ALTITUDE, 6, 5), new e(ExifInterface.TAG_GPS_TIMESTAMP, 7, 5), new e(ExifInterface.TAG_GPS_SATELLITES, 8, 2), new e(ExifInterface.TAG_GPS_STATUS, 9, 2), new e(ExifInterface.TAG_GPS_MEASURE_MODE, 10, 2), new e(ExifInterface.TAG_GPS_DOP, 11, 5), new e(ExifInterface.TAG_GPS_SPEED_REF, 12, 2), new e(ExifInterface.TAG_GPS_SPEED, 13, 5), new e(ExifInterface.TAG_GPS_TRACK_REF, 14, 2), new e(ExifInterface.TAG_GPS_TRACK, 15, 5), new e(ExifInterface.TAG_GPS_IMG_DIRECTION_REF, 16, 2), new e(ExifInterface.TAG_GPS_IMG_DIRECTION, 17, 5), new e(ExifInterface.TAG_GPS_MAP_DATUM, 18, 2), new e(ExifInterface.TAG_GPS_DEST_LATITUDE_REF, 19, 2), new e(ExifInterface.TAG_GPS_DEST_LATITUDE, 20, 5), new e(ExifInterface.TAG_GPS_DEST_LONGITUDE_REF, 21, 2), new e(ExifInterface.TAG_GPS_DEST_LONGITUDE, 22, 5), new e(ExifInterface.TAG_GPS_DEST_BEARING_REF, 23, 2), new e(ExifInterface.TAG_GPS_DEST_BEARING, 24, 5), new e(ExifInterface.TAG_GPS_DEST_DISTANCE_REF, 25, 2), new e(ExifInterface.TAG_GPS_DEST_DISTANCE, 26, 5), new e(ExifInterface.TAG_GPS_PROCESSING_METHOD, 27, 7), new e(ExifInterface.TAG_GPS_AREA_INFORMATION, 28, 7), new e(ExifInterface.TAG_GPS_DATESTAMP, 29, 2), new e(ExifInterface.TAG_GPS_DIFFERENTIAL, 30, 3), new e(ExifInterface.TAG_GPS_H_POSITIONING_ERROR, 31, 5)};
        e[] eVarArr4 = {new e(ExifInterface.TAG_INTEROPERABILITY_INDEX, 1, 2), new e("InteroperabilityVersion", 2, 7)};
        e[] eVarArr5 = {new e(ExifInterface.TAG_NEW_SUBFILE_TYPE, 254, 4), new e(ExifInterface.TAG_SUBFILE_TYPE, 255, 4), new e(ExifInterface.TAG_THUMBNAIL_IMAGE_WIDTH, 256, 3, 4), new e(ExifInterface.TAG_THUMBNAIL_IMAGE_LENGTH, 257, 3, 4), new e(ExifInterface.TAG_BITS_PER_SAMPLE, 258, 3), new e(ExifInterface.TAG_COMPRESSION, ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB16_B4G4R4, 3), new e(ExifInterface.TAG_PHOTOMETRIC_INTERPRETATION, ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB16_R5G5B5, 3), new e(ExifInterface.TAG_IMAGE_DESCRIPTION, FUCameraConstants.FRONT_CAMERA_ORIENTATION, 2), new e(ExifInterface.TAG_MAKE, 271, 2), new e(ExifInterface.TAG_MODEL, 272, 2), new e(ExifInterface.TAG_STRIP_OFFSETS, 273, 3, 4), new e("ThumbnailOrientation", 274, 3), new e(ExifInterface.TAG_SAMPLES_PER_PIXEL, 277, 3), new e(ExifInterface.TAG_ROWS_PER_STRIP, 278, 3, 4), new e(ExifInterface.TAG_STRIP_BYTE_COUNTS, 279, 3, 4), new e(ExifInterface.TAG_X_RESOLUTION, 282, 5), new e(ExifInterface.TAG_Y_RESOLUTION, 283, 5), new e(ExifInterface.TAG_PLANAR_CONFIGURATION, 284, 3), new e(ExifInterface.TAG_RESOLUTION_UNIT, 296, 3), new e(ExifInterface.TAG_TRANSFER_FUNCTION, 301, 3), new e(ExifInterface.TAG_SOFTWARE, 305, 2), new e(ExifInterface.TAG_DATETIME, 306, 2), new e(ExifInterface.TAG_ARTIST, 315, 2), new e(ExifInterface.TAG_WHITE_POINT, TypedValues.AttributesType.TYPE_PIVOT_TARGET, 5), new e(ExifInterface.TAG_PRIMARY_CHROMATICITIES, 319, 5), new e("SubIFDPointer", 330, 4), new e(ExifInterface.TAG_JPEG_INTERCHANGE_FORMAT, 513, 4), new e(ExifInterface.TAG_JPEG_INTERCHANGE_FORMAT_LENGTH, 514, 4), new e(ExifInterface.TAG_Y_CB_CR_COEFFICIENTS, 529, 5), new e(ExifInterface.TAG_Y_CB_CR_SUB_SAMPLING, 530, 3), new e(ExifInterface.TAG_Y_CB_CR_POSITIONING, 531, 3), new e(ExifInterface.TAG_REFERENCE_BLACK_WHITE, 532, 5), new e("Xmp", 700, 1), new e(ExifInterface.TAG_COPYRIGHT, 33432, 2), new e("ExifIFDPointer", 34665, 4), new e("GPSInfoIFDPointer", 34853, 4), new e(ExifInterface.TAG_DNG_VERSION, 50706, 1), new e(ExifInterface.TAG_DEFAULT_CROP_SIZE, 50720, 3, 4)};
        f22076d0 = new e(ExifInterface.TAG_STRIP_OFFSETS, 273, 3);
        f22077e0 = new e[][]{eVarArr, eVarArr2, eVarArr3, eVarArr4, eVarArr5, eVarArr, new e[]{new e(ExifInterface.TAG_ORF_THUMBNAIL_IMAGE, 256, 7), new e("CameraSettingsIFDPointer", 8224, 4), new e("ImageProcessingIFDPointer", 8256, 4)}, new e[]{new e(ExifInterface.TAG_ORF_PREVIEW_IMAGE_START, 257, 4), new e(ExifInterface.TAG_ORF_PREVIEW_IMAGE_LENGTH, 258, 4)}, new e[]{new e(ExifInterface.TAG_ORF_ASPECT_FRAME, 4371, 3)}, new e[]{new e(ExifInterface.TAG_COLOR_SPACE, 55, 3)}};
        f22078f0 = new e[]{new e("SubIFDPointer", 330, 4), new e("ExifIFDPointer", 34665, 4), new e("GPSInfoIFDPointer", 34853, 4), new e("InteroperabilityIFDPointer", 40965, 4), new e("CameraSettingsIFDPointer", 8224, 1), new e("ImageProcessingIFDPointer", 8256, 1)};
        f22079g0 = new HashMap[10];
        f22080h0 = new HashMap[10];
        f22081i0 = new HashSet<>(Arrays.asList(ExifInterface.TAG_F_NUMBER, ExifInterface.TAG_DIGITAL_ZOOM_RATIO, ExifInterface.TAG_EXPOSURE_TIME, ExifInterface.TAG_SUBJECT_DISTANCE, ExifInterface.TAG_GPS_TIMESTAMP));
        f22082j0 = new HashMap<>();
        Charset charsetForName = Charset.forName(C.ASCII_NAME);
        f22083k0 = charsetForName;
        f22084l0 = "Exif".getBytes(charsetForName);
        f22085m0 = "Exif\u0000\u0000".getBytes(charsetForName);
        f22086n0 = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(charsetForName);
        "ICC_PROFILE\u0000\u0001\u0001".getBytes(charsetForName);
        Locale locale = Locale.US;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale);
        f22070X = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale);
        f22071Y = simpleDateFormat2;
        simpleDateFormat2.setTimeZone(TimeZone.getTimeZone("UTC"));
        int i10 = 0;
        while (true) {
            e[][] eVarArr6 = f22077e0;
            if (i10 >= eVarArr6.length) {
                HashMap<Integer, Integer> map = f22082j0;
                e[] eVarArr7 = f22078f0;
                map.put(Integer.valueOf(eVarArr7[0].f22121a), 5);
                map.put(Integer.valueOf(eVarArr7[1].f22121a), 1);
                map.put(Integer.valueOf(eVarArr7[2].f22121a), 2);
                map.put(Integer.valueOf(eVarArr7[3].f22121a), 3);
                map.put(Integer.valueOf(eVarArr7[4].f22121a), 7);
                map.put(Integer.valueOf(eVarArr7[5].f22121a), 8);
                f22087o0 = Pattern.compile(".*[1-9].*");
                f22088p0 = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                f22089q0 = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                f22090r0 = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            f22079g0[i10] = new HashMap<>();
            f22080h0[i10] = new HashMap<>();
            for (e eVar : eVarArr6[i10]) {
                f22079g0[i10].put(Integer.valueOf(eVar.f22121a), eVar);
                f22080h0[i10].put(eVar.b, eVar);
            }
            i10++;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C2347b() throws Throwable {
        e[][] eVarArr = f22077e0;
        this.f22094f = new HashMap[eVarArr.length];
        Ue.a aVar = new Ue.a();
        this.f22095g = aVar;
        this.f22096h = new i(aVar);
        this.f22097i = null;
        this.f22098j = C2346a.b();
        this.f22099k = 0;
        this.f22100l = new HashSet(eVarArr.length);
        this.f22101m = ByteOrder.BIG_ENDIAN;
        this.f22093c = null;
        this.f22092a = null;
        this.b = null;
        for (int i10 = 0; i10 < eVarArr.length; i10++) {
            this.f22094f[i10] = new HashMap<>();
        }
        a();
        this.d = 12;
    }

    public static Pair<Integer, Integer> A(String str) {
        if (str.contains(ab.b)) {
            String[] strArrSplit = str.split(ab.b, -1);
            Pair<Integer, Integer> pairA = A(strArrSplit[0]);
            if (((Integer) pairA.first).intValue() == 2) {
                return pairA;
            }
            for (int i10 = 1; i10 < strArrSplit.length; i10++) {
                Pair<Integer, Integer> pairA2 = A(strArrSplit[i10]);
                int iIntValue = (((Integer) pairA2.first).equals(pairA.first) || ((Integer) pairA2.second).equals(pairA.first)) ? ((Integer) pairA.first).intValue() : -1;
                int iIntValue2 = (((Integer) pairA.second).intValue() == -1 || !(((Integer) pairA2.first).equals(pairA.second) || ((Integer) pairA2.second).equals(pairA.second))) ? -1 : ((Integer) pairA.second).intValue();
                if (iIntValue == -1 && iIntValue2 == -1) {
                    return new Pair<>(2, -1);
                }
                if (iIntValue == -1) {
                    pairA = new Pair<>(Integer.valueOf(iIntValue2), -1);
                } else if (iIntValue2 == -1) {
                    pairA = new Pair<>(Integer.valueOf(iIntValue), -1);
                }
            }
            return pairA;
        }
        if (!str.contains("/")) {
            try {
                try {
                    long j10 = Long.parseLong(str);
                    return (j10 < 0 || j10 > WebSocketProtocol.PAYLOAD_SHORT_MAX) ? j10 < 0 ? new Pair<>(9, -1) : new Pair<>(4, -1) : new Pair<>(3, 4);
                } catch (NumberFormatException unused) {
                    return new Pair<>(2, -1);
                }
            } catch (NumberFormatException unused2) {
                Double.parseDouble(str);
                return new Pair<>(12, -1);
            }
        }
        String[] strArrSplit2 = str.split("/", -1);
        if (strArrSplit2.length == 2) {
            try {
                long j11 = (long) Double.parseDouble(strArrSplit2[0]);
                long j12 = (long) Double.parseDouble(strArrSplit2[1]);
                if (j11 >= 0 && j12 >= 0) {
                    if (j11 <= 2147483647L && j12 <= 2147483647L) {
                        return new Pair<>(10, 5);
                    }
                    return new Pair<>(5, -1);
                }
                return new Pair<>(10, -1);
            } catch (NumberFormatException unused3) {
            }
        }
        return new Pair<>(2, -1);
    }

    public static boolean D(FileDescriptor fileDescriptor) {
        try {
            C2348c.a.c(fileDescriptor, 0L, OsConstants.SEEK_CUR);
            return true;
        } catch (Exception unused) {
            if (!f22091z) {
                return false;
            }
            Log.d("ExifInterface", "The file descriptor for the given input is not seekable");
            return false;
        }
    }

    public static ByteOrder I(C0301b c0301b) throws IOException {
        short s9 = c0301b.readShort();
        boolean z4 = f22091z;
        if (s9 == 18761) {
            if (z4) {
                Log.d("ExifInterface", "readExifSegment: Byte Align II");
            }
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (s9 != 19789) {
            throw new IOException(A.b(s9, new StringBuilder("Invalid byte order: ")));
        }
        if (z4) {
            Log.d("ExifInterface", "readExifSegment: Byte Align MM");
        }
        return ByteOrder.BIG_ENDIAN;
    }

    public static void X(byte b, C0301b c0301b, c cVar, byte[] bArr, i8.b bVar) throws IOException {
        int unsignedShort = c0301b.readUnsignedShort();
        int length = unsignedShort - 2;
        if (length < 0) {
            throw new IOException("Invalid length");
        }
        byte[] bArrC = bVar.c();
        byte[] bArr2 = new byte[bArrC.length];
        boolean z4 = length >= bArrC.length && bVar.b() != null && bVar.b().length > 0;
        if (z4) {
            try {
                c0301b.readFully(bArr2);
                if (Arrays.equals(bArr2, bArrC)) {
                    c0301b.a(length - bArrC.length);
                    return;
                }
            } catch (IOException e2) {
                Log.e("ExifInterface", "MARKER_APP2 write error", e2);
            }
        }
        cVar.a(-1);
        cVar.a(b);
        cVar.c((short) unsignedShort);
        if (z4) {
            length -= bArrC.length;
            cVar.write(bArr2);
        }
        while (length > 0) {
            int i10 = c0301b.read(bArr, 0, Math.min(length, bArr.length));
            if (i10 < 0) {
                return;
            }
            cVar.write(bArr, 0, i10);
            length -= i10;
        }
    }

    public static String b(double d10) {
        long j10 = (long) d10;
        double d11 = d10 - j10;
        long j11 = (long) (d11 * 60.0d);
        return j10 + "/1," + j11 + "/1," + Math.round((d11 - (j11 / 60.0d)) * 3600.0d * 1.0E7d) + "/10000000";
    }

    public static double c(String str, String str2) {
        try {
            String[] strArrSplit = str.split(ab.b, -1);
            String[] strArrSplit2 = strArrSplit[0].split("/", -1);
            double d10 = Double.parseDouble(strArrSplit2[0].trim()) / Double.parseDouble(strArrSplit2[1].trim());
            String[] strArrSplit3 = strArrSplit[1].split("/", -1);
            double d11 = Double.parseDouble(strArrSplit3[0].trim()) / Double.parseDouble(strArrSplit3[1].trim());
            String[] strArrSplit4 = strArrSplit[2].split("/", -1);
            double d12 = ((Double.parseDouble(strArrSplit4[0].trim()) / Double.parseDouble(strArrSplit4[1].trim())) / 3600.0d) + (d11 / 60.0d) + d10;
            if (!str2.equals(ExifInterface.LATITUDE_SOUTH) && !str2.equals(ExifInterface.LONGITUDE_WEST)) {
                if (!str2.equals("N") && !str2.equals(ExifInterface.LONGITUDE_EAST)) {
                    throw new IllegalArgumentException();
                }
                return d12;
            }
            return -d12;
        } catch (ArrayIndexOutOfBoundsException | NumberFormatException unused) {
            throw new IllegalArgumentException();
        }
    }

    public static void d(C0301b c0301b, c cVar) throws IOException {
        c0301b.readInt();
        byte[] bArr = new byte[8192];
        boolean z4 = false;
        while (!z4) {
            byte b = c0301b.readByte();
            if (b != -1) {
                throw new IOException(A.b(b, new StringBuilder("Invalid marker")));
            }
            byte b4 = c0301b.readByte();
            if (b4 != -31) {
                cVar.a(-1);
                cVar.a(b4);
                int unsignedShort = c0301b.readUnsignedShort();
                cVar.c((short) unsignedShort);
                int i10 = unsignedShort - 2;
                if (i10 < 0) {
                    throw new IOException("Invalid length");
                }
                while (i10 > 0) {
                    int i11 = c0301b.read(bArr, 0, Math.min(i10, 8192));
                    if (i11 >= 0) {
                        cVar.write(bArr, 0, i11);
                        i10 -= i11;
                    }
                }
            } else {
                int unsignedShort2 = c0301b.readUnsignedShort();
                int i12 = unsignedShort2 - 2;
                if (i12 < 0) {
                    throw new IOException("Invalid length");
                }
                byte[] bArr2 = new byte[6];
                if (i12 >= 6) {
                    c0301b.readFully(bArr2);
                    if (Arrays.equals(bArr2, f22085m0)) {
                        c0301b.a(unsignedShort2 - 8);
                        z4 = true;
                    }
                }
                cVar.a(-1);
                cVar.a(b4);
                cVar.c((short) unsignedShort2);
                if (i12 >= 6) {
                    i12 = unsignedShort2 - 8;
                    cVar.write(bArr2);
                }
                while (i12 > 0) {
                    int i13 = c0301b.read(bArr, 0, Math.min(i12, 8192));
                    if (i13 >= 0) {
                        cVar.write(bArr, 0, i13);
                        i12 -= i13;
                    }
                }
            }
        }
        if (z4) {
            C2348c.d(c0301b, cVar, bArr);
        }
    }

    public final void B(C0301b c0301b, HashMap<String, d> map) throws Throwable {
        d dVar = map.get(ExifInterface.TAG_JPEG_INTERCHANGE_FORMAT);
        d dVar2 = map.get(ExifInterface.TAG_JPEG_INTERCHANGE_FORMAT_LENGTH);
        if (dVar == null || dVar2 == null) {
            return;
        }
        int iK = dVar.k(this.f22101m);
        int iK2 = dVar2.k(this.f22101m);
        if (this.d == 7) {
            iK += this.f22110v;
        }
        if (iK > 0 && iK2 > 0) {
            this.f22102n = true;
            if (this.f22092a == null && this.f22093c == null) {
                byte[] bArr = new byte[iK2];
                c0301b.a(iK);
                c0301b.readFully(bArr);
                this.f22107s = bArr;
            }
            this.f22105q = iK;
            this.f22106r = iK2;
        }
        if (f22091z) {
            Log.d("ExifInterface", "Setting thumbnail attributes with offset: " + iK + ", length: " + iK2);
        }
    }

    public final void C(String str) throws Throwable {
        FileInputStream fileInputStream;
        if (str == null) {
            throw new NullPointerException("filename cannot be null");
        }
        FileInputStream fileInputStream2 = null;
        this.f22093c = null;
        this.f22092a = str;
        try {
            fileInputStream = new FileInputStream(str);
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            if (D(fileInputStream.getFD())) {
                this.b = fileInputStream.getFD();
            } else {
                this.b = null;
            }
            F(fileInputStream);
            C2348c.b(fileInputStream);
        } catch (Throwable th3) {
            th = th3;
            fileInputStream2 = fileInputStream;
            C2348c.b(fileInputStream2);
            throw th;
        }
    }

    public final boolean E(HashMap<String, d> map) {
        d dVar = map.get(ExifInterface.TAG_IMAGE_LENGTH);
        d dVar2 = map.get(ExifInterface.TAG_IMAGE_WIDTH);
        if (dVar == null || dVar2 == null) {
            return false;
        }
        return dVar.k(this.f22101m) <= 512 && dVar2.k(this.f22101m) <= 512;
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[INVOKE]}, finally: {[INVOKE, INVOKE, IF, INVOKE, IF, IF] complete} */
    public final void F(@NonNull InputStream inputStream) throws Throwable {
        Vg.e eVar = this.f22098j;
        boolean z4 = f22091z;
        for (int i10 = 0; i10 < f22077e0.length; i10++) {
            try {
                try {
                    this.f22094f[i10] = new HashMap<>();
                } catch (IOException | UnsupportedOperationException e2) {
                    if (z4) {
                        Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file(ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e2);
                    }
                    a();
                    if (z4) {
                        H();
                    }
                    if (eVar == null) {
                        return;
                    }
                }
            } catch (Throwable th2) {
                a();
                if (z4) {
                    H();
                }
                if (eVar != null) {
                    eVar.a(this);
                }
                throw th2;
            }
        }
        boolean z7 = this.e;
        if (!z7) {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
            this.d = m(bufferedInputStream);
            inputStream = bufferedInputStream;
        }
        int i11 = this.d;
        if (i11 == 4 || i11 == 9 || i11 == 13 || i11 == 14) {
            C0301b c0301b = new C0301b(inputStream);
            int i12 = this.d;
            if (i12 == 4) {
                k(c0301b, 0, 0);
            } else if (i12 == 13) {
                o(c0301b);
            } else if (i12 == 9) {
                p(c0301b);
            } else if (i12 == 14) {
                w(c0301b);
            }
        } else {
            f fVar = new f(inputStream);
            if (!z7) {
                int i13 = this.d;
                if (i13 == 12) {
                    j(fVar);
                } else if (i13 == 7) {
                    n(fVar);
                } else if (i13 == 10) {
                    s(fVar);
                } else {
                    q(fVar);
                }
            } else if (!t(fVar)) {
                a();
                if (z4) {
                    H();
                }
                if (eVar != null) {
                    eVar.a(this);
                    return;
                }
                return;
            }
            fVar.b(this.f22109u);
            W(fVar);
        }
        a();
        if (z4) {
            H();
        }
        if (eVar == null) {
            return;
        }
        eVar.a(this);
    }

    public final void G(f fVar) throws IOException {
        ByteOrder byteOrderI = I(fVar);
        this.f22101m = byteOrderI;
        fVar.f22116c = byteOrderI;
        int unsignedShort = fVar.readUnsignedShort();
        int i10 = this.d;
        if (i10 != 7 && i10 != 10 && unsignedShort != 42) {
            throw new IOException(A.b(unsignedShort, new StringBuilder("Invalid start code: ")));
        }
        int i11 = fVar.readInt();
        if (i11 < 8) {
            throw new IOException(C0644w3.i("Invalid first Ifd offset: ", i11));
        }
        int i12 = i11 - 8;
        if (i12 > 0) {
            fVar.a(i12);
        }
    }

    public final void H() {
        int i10 = 0;
        while (true) {
            HashMap<String, d>[] mapArr = this.f22094f;
            if (i10 >= mapArr.length) {
                return;
            }
            StringBuilder sbG = Mf.f.g(i10, "The size of tag group[", "]: ");
            sbG.append(mapArr[i10].size());
            Log.d("ExifInterface", sbG.toString());
            for (Map.Entry<String, d> entry : mapArr[i10].entrySet()) {
                d value = entry.getValue();
                Log.d("ExifInterface", "tagName: " + entry.getKey() + ", tagType: " + value.toString() + ", tagValue: '" + value.l(this.f22101m) + "'");
            }
            i10++;
        }
    }

    public final void J(byte[] bArr, int i10) throws IOException {
        f fVar = new f(bArr);
        G(fVar);
        K(fVar, i10);
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x011c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void K(f fVar, int i10) throws IOException {
        HashMap<String, d>[] mapArr;
        short s9;
        HashSet hashSet;
        short s10;
        long j10;
        boolean z4;
        int i11;
        long j11;
        int i12;
        int i13;
        HashSet hashSet2;
        int unsignedShort;
        long j12;
        Integer numValueOf = Integer.valueOf(fVar.b);
        HashSet hashSet3 = this.f22100l;
        hashSet3.add(numValueOf);
        short s11 = fVar.readShort();
        boolean z7 = f22091z;
        if (z7) {
            H2.m(s11, "numberOfDirectoryEntry: ", "ExifInterface");
        }
        if (s11 <= 0) {
            return;
        }
        short s12 = 0;
        while (true) {
            mapArr = this.f22094f;
            if (s12 >= s11) {
                break;
            }
            int unsignedShort2 = fVar.readUnsignedShort();
            int unsignedShort3 = fVar.readUnsignedShort();
            int i14 = fVar.readInt();
            long j13 = ((long) fVar.b) + 4;
            e eVar = f22079g0[i10].get(Integer.valueOf(unsignedShort2));
            if (z7) {
                s9 = s11;
                s10 = s12;
                hashSet = hashSet3;
                Log.d("ExifInterface", String.format("ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d", Integer.valueOf(i10), Integer.valueOf(unsignedShort2), eVar != null ? eVar.b : null, Integer.valueOf(unsignedShort3), Integer.valueOf(i14)));
            } else {
                s9 = s11;
                hashSet = hashSet3;
                s10 = s12;
            }
            if (eVar != null) {
                if (unsignedShort3 > 0) {
                    int[] iArr = f22073a0;
                    if (unsignedShort3 < iArr.length) {
                        int i15 = eVar.f22122c;
                        if (i15 == 7 || unsignedShort3 == 7 || i15 == unsignedShort3 || (i11 = eVar.d) == unsignedShort3 || ((i15 == 4 || i11 == 4) && unsignedShort3 == 3) || (((i15 == 9 || i11 == 9) && unsignedShort3 == 8) || ((i15 == 12 || i11 == 12) && unsignedShort3 == 11))) {
                            if (unsignedShort3 == 7) {
                                unsignedShort3 = eVar.f22122c;
                            }
                            j10 = ((long) iArr[unsignedShort3]) * ((long) i14);
                            if (j10 < 0 || j10 > 2147483647L) {
                                if (z7) {
                                    H2.m(i14, "Skip the tag entry since the number of components is invalid: ", "ExifInterface");
                                }
                                z4 = false;
                            } else {
                                z4 = true;
                            }
                        } else if (z7) {
                            Log.d("ExifInterface", "Skip the tag entry since data format (" + f22072Z[unsignedShort3] + ") is unexpected for tag: " + eVar.b);
                        }
                    } else if (z7) {
                        H2.m(unsignedShort3, "Skip the tag entry since data format is invalid: ", "ExifInterface");
                    }
                }
                if (z4) {
                    fVar.b(j13);
                    hashSet2 = hashSet;
                } else {
                    if (j10 > 4) {
                        int i16 = fVar.readInt();
                        if (z7) {
                            H2.m(i16, "seek to data offset: ", "ExifInterface");
                        }
                        j11 = j13;
                        if (this.d != 7) {
                            i12 = unsignedShort3;
                            i13 = i14;
                            fVar.b(i16);
                        } else {
                            if (ExifInterface.TAG_MAKER_NOTE.equals(eVar.b)) {
                                this.f22110v = i16;
                            } else {
                                if (i10 == 6 && ExifInterface.TAG_ORF_THUMBNAIL_IMAGE.equals(eVar.b)) {
                                    this.f22111w = i16;
                                    this.f22112x = i14;
                                    d dVarH = d.h(6, this.f22101m);
                                    i13 = i14;
                                    d dVarE = d.e(this.f22111w, this.f22101m);
                                    i12 = unsignedShort3;
                                    d dVarE2 = d.e(this.f22112x, this.f22101m);
                                    mapArr[4].put(ExifInterface.TAG_COMPRESSION, dVarH);
                                    mapArr[4].put(ExifInterface.TAG_JPEG_INTERCHANGE_FORMAT, dVarE);
                                    mapArr[4].put(ExifInterface.TAG_JPEG_INTERCHANGE_FORMAT_LENGTH, dVarE2);
                                }
                                fVar.b(i16);
                            }
                            i12 = unsignedShort3;
                            i13 = i14;
                            fVar.b(i16);
                        }
                    } else {
                        j11 = j13;
                        i12 = unsignedShort3;
                        i13 = i14;
                    }
                    Integer num = f22082j0.get(Integer.valueOf(unsignedShort2));
                    if (z7) {
                        Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j10);
                    }
                    if (num != null) {
                        int i17 = i12;
                        if (i17 != 3) {
                            if (i17 == 4) {
                                j12 = ((long) fVar.readInt()) & 4294967295L;
                            } else if (i17 == 8) {
                                unsignedShort = fVar.readShort();
                            } else if (i17 == 9 || i17 == 13) {
                                unsignedShort = fVar.readInt();
                            } else {
                                j12 = -1;
                            }
                            if (z7) {
                                Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j12), eVar.b));
                            }
                            if (j12 <= 0) {
                                hashSet2 = hashSet;
                                if (!hashSet2.contains(Integer.valueOf((int) j12))) {
                                    fVar.b(j12);
                                    K(fVar, num.intValue());
                                } else if (z7) {
                                    Log.d("ExifInterface", "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + j12 + ")");
                                }
                            } else {
                                hashSet2 = hashSet;
                                if (z7) {
                                    C0542c0.o(j12, "Skip jump into the IFD since its offset is invalid: ", "ExifInterface");
                                }
                            }
                            fVar.b(j11);
                        } else {
                            unsignedShort = fVar.readUnsignedShort();
                        }
                        j12 = unsignedShort;
                        if (z7) {
                        }
                        if (j12 <= 0) {
                        }
                        fVar.b(j11);
                    } else {
                        hashSet2 = hashSet;
                        long j14 = j11;
                        int i18 = fVar.b + this.f22109u;
                        byte[] bArr = new byte[(int) j10];
                        fVar.readFully(bArr);
                        d dVar = new d(i18, bArr, i12, i13);
                        mapArr[i10].put(eVar.b, dVar);
                        String str = eVar.b;
                        if (ExifInterface.TAG_DNG_VERSION.equals(str)) {
                            this.d = 3;
                        }
                        if (((ExifInterface.TAG_MAKE.equals(str) || ExifInterface.TAG_MODEL.equals(str)) && dVar.l(this.f22101m).contains("PENTAX")) || (ExifInterface.TAG_COMPRESSION.equals(str) && dVar.k(this.f22101m) == 65535)) {
                            this.d = 8;
                        }
                        if (fVar.b != j14) {
                            fVar.b(j14);
                        }
                    }
                }
                s12 = (short) (s10 + 1);
                hashSet3 = hashSet2;
                s11 = s9;
            } else if (z7) {
                H2.m(unsignedShort2, "Skip the tag entry since tag number is not defined: ", "ExifInterface");
            }
            j10 = 0;
            z4 = false;
            if (z4) {
            }
            s12 = (short) (s10 + 1);
            hashSet3 = hashSet2;
            s11 = s9;
        }
        HashSet hashSet4 = hashSet3;
        int i19 = fVar.readInt();
        if (z7) {
            Log.d("ExifInterface", String.format("nextIfdOffset: %d", Integer.valueOf(i19)));
        }
        long j15 = i19;
        if (j15 <= 0) {
            if (z7) {
                H2.m(i19, "Stop reading file since a wrong offset may cause an infinite loop: ", "ExifInterface");
            }
        } else {
            if (hashSet4.contains(Integer.valueOf(i19))) {
                if (z7) {
                    H2.m(i19, "Stop reading file since re-reading an IFD may cause an infinite loop: ", "ExifInterface");
                    return;
                }
                return;
            }
            fVar.b(j15);
            if (mapArr[4].isEmpty()) {
                K(fVar, 4);
            } else if (mapArr[5].isEmpty()) {
                K(fVar, 5);
            }
        }
    }

    public final void L(String str) {
        for (int i10 = 0; i10 < f22077e0.length; i10++) {
            this.f22094f[i10].remove(str);
        }
    }

    public final void M(int i10, String str, String str2) {
        HashMap<String, d>[] mapArr = this.f22094f;
        if (mapArr[i10].isEmpty() || mapArr[i10].get(str) == null) {
            return;
        }
        HashMap<String, d> map = mapArr[i10];
        map.put(str2, map.get(str));
        mapArr[i10].remove(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x00ff A[Catch: all -> 0x010f, Exception -> 0x0112, TryCatch #17 {Exception -> 0x0112, all -> 0x010f, blocks: (B:78:0x00fb, B:80:0x00ff, B:87:0x011d, B:86:0x0115), top: B:131:0x00fb }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0115 A[Catch: all -> 0x010f, Exception -> 0x0112, TryCatch #17 {Exception -> 0x0112, all -> 0x010f, blocks: (B:78:0x00fb, B:80:0x00ff, B:87:0x011d, B:86:0x0115), top: B:131:0x00fb }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void N() throws IOException {
        FileOutputStream fileOutputStream;
        File fileCreateTempFile;
        FileInputStream fileInputStream;
        FileOutputStream fileOutputStream2;
        BufferedOutputStream bufferedOutputStream;
        Exception exc;
        FileOutputStream fileOutputStream3;
        FileInputStream fileInputStream2;
        FileOutputStream fileOutputStream4;
        System.currentTimeMillis();
        int i10 = this.d;
        if (i10 != 4 && i10 != 13 && i10 != 14 && i10 != 3 && i10 != 0) {
            throw new IOException("ExifInterface only supports saving attributes for JPEG, PNG, WebP, and DNG formats.");
        }
        if (this.b == null && this.f22092a == null) {
            throw new IOException("ExifInterface does not support saving attributes for the current input.");
        }
        if (this.f22102n && this.f22103o && !this.f22104p) {
            throw new IOException("ExifInterface does not support saving attributes when the image file has non-consecutive thumbnail strips");
        }
        int i11 = this.f22108t;
        InputStream inputStream = null;
        this.f22107s = (i11 == 6 || i11 == 7) ? v() : null;
        try {
            fileCreateTempFile = File.createTempFile("temp", "tmp");
            if (this.f22092a != null) {
                fileInputStream = new FileInputStream(this.f22092a);
            } else {
                C2348c.a.c(this.b, 0L, OsConstants.SEEK_SET);
                fileInputStream = new FileInputStream(this.b);
            }
            try {
                fileOutputStream = new FileOutputStream(fileCreateTempFile);
            } catch (Exception e2) {
                e = e2;
                fileOutputStream = null;
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = null;
            }
        } catch (Exception e4) {
            e = e4;
            fileOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream = null;
        }
        try {
            C2348c.d(fileInputStream, fileOutputStream, new byte[8192]);
            C2348c.b(fileInputStream);
            C2348c.b(fileOutputStream);
            try {
                try {
                    FileInputStream fileInputStream3 = new FileInputStream(fileCreateTempFile);
                    try {
                        if (this.f22092a != null) {
                            fileOutputStream3 = new FileOutputStream(this.f22092a);
                        } else {
                            C2348c.a.c(this.b, 0L, OsConstants.SEEK_SET);
                            fileOutputStream3 = new FileOutputStream(this.b);
                        }
                        try {
                            BufferedInputStream bufferedInputStream = new BufferedInputStream(fileInputStream3);
                            try {
                                bufferedOutputStream = new BufferedOutputStream(fileOutputStream3);
                                try {
                                    try {
                                        O(bufferedInputStream, bufferedOutputStream);
                                        C2348c.b(bufferedInputStream);
                                        C2348c.b(bufferedOutputStream);
                                        fileCreateTempFile.delete();
                                        this.f22107s = null;
                                    } catch (Exception e7) {
                                        exc = e7;
                                        inputStream = fileInputStream3;
                                        try {
                                            try {
                                                fileInputStream2 = new FileInputStream(fileCreateTempFile);
                                            } catch (Exception e10) {
                                                e = e10;
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                        }
                                        try {
                                            if (this.f22092a != null) {
                                            }
                                            fileOutputStream3 = fileOutputStream4;
                                            C2348c.d(fileInputStream2, fileOutputStream3, new byte[8192]);
                                            C2348c.b(fileInputStream2);
                                            C2348c.b(fileOutputStream3);
                                            throw new IOException("Failed to save new file", exc);
                                        } catch (Exception e11) {
                                            e = e11;
                                            inputStream = fileInputStream2;
                                            throw new IOException("Failed to save new file. Original file is stored in " + fileCreateTempFile.getAbsolutePath(), e);
                                        } catch (Throwable th5) {
                                            th = th5;
                                            inputStream = fileInputStream2;
                                            C2348c.b(inputStream);
                                            C2348c.b(fileOutputStream3);
                                            throw th;
                                        }
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                    inputStream = bufferedInputStream;
                                    C2348c.b(inputStream);
                                    C2348c.b(bufferedOutputStream);
                                    if (0 == 0) {
                                        fileCreateTempFile.delete();
                                    }
                                    throw th;
                                }
                            } catch (Exception e12) {
                                inputStream = fileInputStream3;
                                exc = e12;
                            } catch (Throwable th7) {
                                th = th7;
                                bufferedOutputStream = null;
                            }
                        } catch (Exception e13) {
                            inputStream = fileInputStream3;
                            exc = e13;
                        }
                    } catch (Exception e14) {
                        e = e14;
                        fileOutputStream2 = null;
                        inputStream = fileInputStream3;
                        exc = e;
                        fileOutputStream3 = fileOutputStream2;
                        fileInputStream2 = new FileInputStream(fileCreateTempFile);
                        if (this.f22092a != null) {
                            C2348c.a.c(this.b, 0L, OsConstants.SEEK_SET);
                            fileOutputStream4 = new FileOutputStream(this.b);
                        } else {
                            fileOutputStream4 = new FileOutputStream(this.f22092a);
                        }
                        fileOutputStream3 = fileOutputStream4;
                        C2348c.d(fileInputStream2, fileOutputStream3, new byte[8192]);
                        C2348c.b(fileInputStream2);
                        C2348c.b(fileOutputStream3);
                        throw new IOException("Failed to save new file", exc);
                    }
                } catch (Throwable th8) {
                    th = th8;
                    bufferedOutputStream = null;
                }
            } catch (Exception e15) {
                e = e15;
                fileOutputStream2 = null;
            }
        } catch (Exception e16) {
            e = e16;
            inputStream = fileInputStream;
            try {
                throw new IOException("Failed to copy original file to temp file", e);
            } catch (Throwable th9) {
                th = th9;
                C2348c.b(inputStream);
                C2348c.b(fileOutputStream);
                throw th;
            }
        } catch (Throwable th10) {
            th = th10;
            inputStream = fileInputStream;
            C2348c.b(inputStream);
            C2348c.b(fileOutputStream);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x029d A[Catch: all -> 0x0110, Exception -> 0x0114, TryCatch #8 {Exception -> 0x0114, all -> 0x0110, blocks: (B:28:0x00ea, B:30:0x00f3, B:107:0x02bd, B:35:0x0118, B:38:0x0129, B:40:0x0131, B:42:0x0135, B:45:0x0145, B:47:0x0150, B:48:0x0152, B:50:0x0165, B:51:0x0167, B:54:0x0171, B:55:0x0173, B:59:0x0181, B:60:0x0185, B:62:0x0193, B:63:0x0195, B:64:0x0199, B:66:0x01ac, B:67:0x01ae, B:70:0x01b9, B:72:0x01bf, B:75:0x01ca, B:77:0x01d0, B:79:0x01d6, B:81:0x01de, B:83:0x01e2, B:86:0x01ee, B:88:0x01fc, B:100:0x0246, B:102:0x029d, B:106:0x02b5, B:103:0x02a7, B:105:0x02ad, B:90:0x020d, B:91:0x0214, B:92:0x0215, B:94:0x021b, B:96:0x0221, B:97:0x0238, B:98:0x023f), top: B:137:0x00ea }] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x02a7 A[Catch: all -> 0x0110, Exception -> 0x0114, TryCatch #8 {Exception -> 0x0114, all -> 0x0110, blocks: (B:28:0x00ea, B:30:0x00f3, B:107:0x02bd, B:35:0x0118, B:38:0x0129, B:40:0x0131, B:42:0x0135, B:45:0x0145, B:47:0x0150, B:48:0x0152, B:50:0x0165, B:51:0x0167, B:54:0x0171, B:55:0x0173, B:59:0x0181, B:60:0x0185, B:62:0x0193, B:63:0x0195, B:64:0x0199, B:66:0x01ac, B:67:0x01ae, B:70:0x01b9, B:72:0x01bf, B:75:0x01ca, B:77:0x01d0, B:79:0x01d6, B:81:0x01de, B:83:0x01e2, B:86:0x01ee, B:88:0x01fc, B:100:0x0246, B:102:0x029d, B:106:0x02b5, B:103:0x02a7, B:105:0x02ad, B:90:0x020d, B:91:0x0214, B:92:0x0215, B:94:0x021b, B:96:0x0221, B:97:0x0238, B:98:0x023f), top: B:137:0x00ea }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void O(InputStream inputStream, OutputStream outputStream) throws Throwable {
        byte[] bArrP;
        ByteArrayOutputStream byteArrayOutputStream;
        int i10;
        int i11;
        int i12;
        int i13;
        c cVar;
        byte[] bArr;
        int i14;
        byte[] bArr2;
        boolean z4;
        ByteArrayOutputStream byteArrayOutputStream2;
        int i15 = this.d;
        if (i15 == 4) {
            Q(inputStream, outputStream);
            return;
        }
        boolean z7 = f22091z;
        if (i15 == 13) {
            if (z7) {
                Log.d("ExifInterface", "savePngAttributes starting with (inputStream: " + inputStream + ", outputStream: " + outputStream + ")");
            }
            C0301b c0301b = new C0301b(inputStream);
            ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
            c cVar2 = new c(outputStream, byteOrder);
            byte[] bArr3 = f22058K;
            C2348c.e(c0301b, cVar2, bArr3.length);
            int i16 = this.f22109u;
            if (i16 == 0) {
                int i17 = c0301b.readInt();
                cVar2.b(i17);
                C2348c.e(c0301b, cVar2, i17 + 8);
            } else {
                C2348c.e(c0301b, cVar2, (i16 - bArr3.length) - 8);
                c0301b.a(c0301b.readInt() + 8);
            }
            try {
                ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                try {
                    c cVar3 = new c(byteArrayOutputStream3, byteOrder);
                    b0(cVar3);
                    byte[] byteArray = ((ByteArrayOutputStream) cVar3.f22117a).toByteArray();
                    cVar2.write(byteArray);
                    CRC32 crc32 = new CRC32();
                    crc32.update(byteArray, 4, byteArray.length - 4);
                    cVar2.b((int) crc32.getValue());
                    C2348c.b(byteArrayOutputStream3);
                    C2348c.d(c0301b, cVar2, new byte[8192]);
                } catch (Throwable th2) {
                    th = th2;
                    byteArrayOutputStream2 = byteArrayOutputStream3;
                    C2348c.b(byteArrayOutputStream2);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                byteArrayOutputStream2 = null;
            }
        } else {
            if (i15 != 14) {
                if (i15 == 3 || i15 == 5) {
                    b0(new c(outputStream, ByteOrder.BIG_ENDIAN));
                    return;
                } else {
                    if (i15 != 12 || (bArrP = P()) == null) {
                        return;
                    }
                    outputStream.write(bArrP);
                    return;
                }
            }
            if (z7) {
                Log.d("ExifInterface", "saveWebpAttributes starting with (inputStream: " + inputStream + ", outputStream: " + outputStream + ")");
            }
            ByteOrder byteOrder2 = ByteOrder.LITTLE_ENDIAN;
            C0301b c0301b2 = new C0301b(inputStream, byteOrder2);
            c cVar4 = new c(outputStream, byteOrder2);
            byte[] bArr4 = f22061O;
            C2348c.e(c0301b2, cVar4, bArr4.length);
            byte[] bArr5 = f22062P;
            c0301b2.a(bArr5.length + 4);
            try {
                ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
                try {
                    c cVar5 = new c(byteArrayOutputStream4, byteOrder2);
                    int i18 = this.f22109u;
                    if (i18 != 0) {
                        C2348c.e(c0301b2, cVar5, (i18 - ((bArr4.length + 4) + bArr5.length)) - 8);
                        c0301b2.a(4);
                        c0301b2.a(c0301b2.readInt());
                        b0(cVar5);
                        cVar = cVar4;
                        i14 = 8192;
                        bArr = bArr5;
                    } else {
                        byte[] bArr6 = new byte[4];
                        c0301b2.readFully(bArr6);
                        byte[] bArr7 = f22065S;
                        boolean zEquals = Arrays.equals(bArr6, bArr7);
                        byte[] bArr8 = f22067U;
                        byte[] bArr9 = f22066T;
                        if (zEquals) {
                            int i19 = c0301b2.readInt();
                            byte[] bArr10 = new byte[i19 % 2 == 1 ? i19 + 1 : i19];
                            c0301b2.readFully(bArr10);
                            byte b = (byte) (8 | bArr10[0]);
                            bArr10[0] = b;
                            boolean z10 = ((b >> 1) & 1) == 1;
                            cVar5.write(bArr7);
                            cVar5.b(i19);
                            cVar5.write(bArr10);
                            if (z10) {
                                byte[] bArr11 = f22068V;
                                do {
                                    bArr2 = new byte[4];
                                    c0301b2.readFully(bArr2);
                                    int i20 = c0301b2.readInt();
                                    cVar5.write(bArr2);
                                    cVar5.b(i20);
                                    if (i20 % 2 == 1) {
                                        i20++;
                                    }
                                    C2348c.e(c0301b2, cVar5, i20);
                                } while (!Arrays.equals(bArr2, bArr11));
                                while (true) {
                                    byte[] bArr12 = new byte[4];
                                    try {
                                        c0301b2.readFully(bArr12);
                                        z4 = !Arrays.equals(bArr12, f22069W);
                                    } catch (EOFException unused) {
                                        z4 = true;
                                    }
                                    if (z4) {
                                        break;
                                    }
                                    int i21 = c0301b2.readInt();
                                    cVar5.write(bArr12);
                                    cVar5.b(i21);
                                    if (i21 % 2 == 1) {
                                        i21++;
                                    }
                                    C2348c.e(c0301b2, cVar5, i21);
                                }
                                b0(cVar5);
                            } else {
                                while (true) {
                                    byte[] bArr13 = new byte[4];
                                    c0301b2.readFully(bArr13);
                                    int i22 = c0301b2.readInt();
                                    cVar5.write(bArr13);
                                    cVar5.b(i22);
                                    if (i22 % 2 == 1) {
                                        i22++;
                                    }
                                    C2348c.e(c0301b2, cVar5, i22);
                                    if (Arrays.equals(bArr13, bArr8) || (bArr9 != null && Arrays.equals(bArr13, bArr9))) {
                                        break;
                                    }
                                }
                                b0(cVar5);
                            }
                        } else {
                            if (Arrays.equals(bArr6, bArr8) || Arrays.equals(bArr6, bArr9)) {
                                int i23 = c0301b2.readInt();
                                int i24 = i23 % 2 == 1 ? i23 + 1 : i23;
                                byte[] bArr14 = new byte[3];
                                boolean zEquals2 = Arrays.equals(bArr6, bArr8);
                                byte[] bArr15 = f22064R;
                                if (zEquals2) {
                                    c0301b2.readFully(bArr14);
                                    byte[] bArr16 = new byte[3];
                                    c0301b2.readFully(bArr16);
                                    if (!Arrays.equals(bArr15, bArr16)) {
                                        throw new IOException("Error checking VP8 signature");
                                    }
                                    i10 = c0301b2.readInt();
                                    i11 = (i10 << 18) >> 18;
                                    i12 = (i10 << 2) >> 18;
                                    i24 -= 10;
                                } else if (!Arrays.equals(bArr6, bArr9)) {
                                    i10 = 0;
                                    i11 = 0;
                                    i12 = 0;
                                } else {
                                    if (c0301b2.readByte() != 47) {
                                        throw new IOException("Error checking VP8L signature");
                                    }
                                    i10 = c0301b2.readInt();
                                    i11 = ((i10 << 18) >> 18) + 1;
                                    i12 = ((i10 << 4) >> 18) + 1;
                                    i13 = i10 & 8;
                                    i24 -= 5;
                                    cVar5.write(bArr7);
                                    cVar5.b(10);
                                    byte[] bArr17 = new byte[10];
                                    byte b4 = (byte) (bArr17[0] | 8);
                                    bArr17[0] = b4;
                                    bArr17[0] = (byte) (b4 | (i13 << 4));
                                    int i25 = i11 - 1;
                                    cVar = cVar4;
                                    int i26 = i12 - 1;
                                    bArr = bArr5;
                                    bArr17[4] = (byte) i25;
                                    bArr17[5] = (byte) (i25 >> 8);
                                    bArr17[6] = (byte) (i25 >> 16);
                                    bArr17[7] = (byte) i26;
                                    bArr17[8] = (byte) (i26 >> 8);
                                    bArr17[9] = (byte) (i26 >> 16);
                                    cVar5.write(bArr17);
                                    cVar5.write(bArr6);
                                    cVar5.b(i23);
                                    if (!Arrays.equals(bArr6, bArr8)) {
                                        cVar5.write(bArr14);
                                        cVar5.write(bArr15);
                                        cVar5.b(i10);
                                    } else if (Arrays.equals(bArr6, bArr9)) {
                                        cVar5.write(47);
                                        cVar5.b(i10);
                                    }
                                    C2348c.e(c0301b2, cVar5, i24);
                                    b0(cVar5);
                                }
                                i13 = 0;
                                cVar5.write(bArr7);
                                cVar5.b(10);
                                byte[] bArr172 = new byte[10];
                                byte b42 = (byte) (bArr172[0] | 8);
                                bArr172[0] = b42;
                                bArr172[0] = (byte) (b42 | (i13 << 4));
                                int i252 = i11 - 1;
                                cVar = cVar4;
                                int i262 = i12 - 1;
                                bArr = bArr5;
                                bArr172[4] = (byte) i252;
                                bArr172[5] = (byte) (i252 >> 8);
                                bArr172[6] = (byte) (i252 >> 16);
                                bArr172[7] = (byte) i262;
                                bArr172[8] = (byte) (i262 >> 8);
                                bArr172[9] = (byte) (i262 >> 16);
                                cVar5.write(bArr172);
                                cVar5.write(bArr6);
                                cVar5.b(i23);
                                if (!Arrays.equals(bArr6, bArr8)) {
                                }
                                C2348c.e(c0301b2, cVar5, i24);
                                b0(cVar5);
                            }
                            i14 = 8192;
                        }
                        cVar = cVar4;
                        bArr = bArr5;
                        i14 = 8192;
                    }
                    C2348c.d(c0301b2, cVar5, new byte[i14]);
                    byte[] bArr18 = bArr;
                    c cVar6 = cVar;
                    cVar6.b(byteArrayOutputStream4.size() + bArr18.length);
                    cVar6.write(bArr18);
                    byteArrayOutputStream4.writeTo(cVar6);
                    C2348c.b(byteArrayOutputStream4);
                } catch (Exception e2) {
                    e = e2;
                    byteArrayOutputStream = byteArrayOutputStream4;
                    try {
                        throw new IOException("Failed to save WebP file", e);
                    } catch (Throwable th4) {
                        th = th4;
                        C2348c.b(byteArrayOutputStream);
                        throw th;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    byteArrayOutputStream = byteArrayOutputStream4;
                    C2348c.b(byteArrayOutputStream);
                    throw th;
                }
            } catch (Exception e4) {
                e = e4;
                byteArrayOutputStream = null;
            } catch (Throwable th6) {
                th = th6;
                byteArrayOutputStream = null;
            }
        }
    }

    public final byte[] P() throws IOException {
        InterfaceC2690a interfaceC2690a = this.f22097i;
        byte[] bArr = null;
        if (interfaceC2690a == null) {
            Log.d("ExifInterface", "exifHandler == null");
            return null;
        }
        byte[] bArrB = interfaceC2690a.b();
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(263000);
            try {
                c cVar = new c(byteArrayOutputStream, ByteOrder.BIG_ENDIAN);
                try {
                    if (this.d == 12) {
                        cVar.b(10);
                    }
                    cVar.c((short) -31);
                    b0(cVar);
                    if (bArrB != null && bArrB.length > 0) {
                        d(new C0301b(bArrB), cVar);
                    }
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    cVar.close();
                    byteArrayOutputStream.close();
                    bArr = byteArray;
                } finally {
                }
            } finally {
            }
        } catch (IOException e2) {
            Log.d("ExifInterface", "writeExifSegment error ", e2);
        }
        return this.f22097i.d(bArr);
    }

    public final void Q(InputStream inputStream, OutputStream outputStream) throws Throwable {
        d dVarRemove;
        int i10;
        if (f22091z) {
            Log.d("ExifInterface", "saveJpegAttributes starting with (inputStream: " + inputStream + ", outputStream: " + outputStream + ")");
        }
        C0301b c0301b = new C0301b(inputStream);
        final c cVar = new c(outputStream, ByteOrder.BIG_ENDIAN);
        if (c0301b.readByte() != -1) {
            throw new IOException("Invalid marker");
        }
        cVar.a(-1);
        if (c0301b.readByte() != -40) {
            throw new IOException("Invalid marker");
        }
        cVar.a(-40);
        String strE = e("Xmp");
        i iVar = this.f22096h;
        int i11 = 0;
        HashMap<String, d>[] mapArr = this.f22094f;
        if (strE == null || !this.f22113y) {
            dVarRemove = null;
        } else {
            dVarRemove = mapArr[0].remove("Xmp");
            if (dVarRemove != null) {
                ((i8.b) iVar.f22714a.get(l.class)).h(dVarRemove.d);
            }
        }
        j jVar = (j) iVar.f22714a.get(j.class);
        k kVar = jVar.f22717a;
        if (kVar == null) {
            k kVar2 = new k();
            kVar2.f22719a = "XiaomiInfo";
            kVar2.b = new HashMap();
            kVar2.a(this);
            jVar.f22717a = kVar2;
        } else {
            kVar.a(this);
        }
        jVar.b = null;
        cVar.a(-1);
        cVar.a(-31);
        b0(cVar);
        if (dVarRemove != null) {
            mapArr[0].put("Xmp", dVarRemove);
        }
        int i12 = 4096;
        byte[] bArr = new byte[4096];
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        iVar.f22714a.forEach(new BiConsumer() { // from class: i8.h
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                b bVar = (b) obj2;
                if (bVar == null || !bVar.f()) {
                    return;
                }
                atomicBoolean.set(true);
            }
        });
        if (atomicBoolean.get()) {
            iVar.f22714a.forEach(new BiConsumer() { // from class: i8.g
                @Override // java.util.function.BiConsumer
                public final void accept(Object obj, Object obj2) {
                    C2347b.c cVar2 = cVar;
                    b bVar = (b) obj2;
                    if (bVar.f()) {
                        try {
                            bVar.i(cVar2);
                        } catch (IOException e2) {
                            Log.e("IdentifierInfo", "writeIdentifierData error", e2);
                        }
                    }
                }
            });
        }
        for (int i13 = -1; c0301b.readByte() == i13; i13 = -1) {
            byte b = c0301b.readByte();
            if (b == -39 || b == -38) {
                cVar.a(i13);
                cVar.a(b);
                int i14 = this.f22099k;
                int i15 = i14 - c0301b.b;
                if (i14 <= 0 || i15 <= 0) {
                    C2348c.d(c0301b, cVar, new byte[8192]);
                    return;
                } else {
                    C2348c.e(c0301b, cVar, i15);
                    return;
                }
            }
            switch (b) {
                case SplitUpdateErrorCode.ERROR_SPLIT_INFO_VERSION_NULL /* -31 */:
                    int unsignedShort = c0301b.readUnsignedShort();
                    int i16 = unsignedShort - 2;
                    if (i16 < 0) {
                        throw new IOException("Invalid length");
                    }
                    byte[] bArr2 = new byte[6];
                    i8.b bVar = (i8.b) iVar.f22714a.get(l.class);
                    boolean z4 = i16 >= bVar.c().length && bVar.b() != null && bVar.b().length > 0;
                    if (i16 >= 6) {
                        c0301b.readFully(bArr2);
                        if (!Arrays.equals(bArr2, f22085m0)) {
                            if (z4) {
                                byte[] bArrC = bVar.c();
                                int iMin = Math.min(6, bArrC.length);
                                int i17 = 0;
                                while (i17 < iMin) {
                                    int i18 = iMin;
                                    if (bArr2[i17] == bArrC[i17]) {
                                        i17++;
                                        iMin = i18;
                                    }
                                }
                            }
                            i10 = -1;
                        }
                        c0301b.a(unsignedShort - 8);
                        i12 = 4096;
                        i11 = 0;
                    } else {
                        i10 = i13;
                    }
                    cVar.a(i10);
                    cVar.a(b);
                    cVar.c((short) unsignedShort);
                    if (i16 >= 6) {
                        i16 = unsignedShort - 8;
                        cVar.write(bArr2);
                    }
                    while (true) {
                        i12 = 4096;
                        if (i16 > 0) {
                            i11 = 0;
                            int i19 = c0301b.read(bArr, 0, Math.min(i16, 4096));
                            if (i19 >= 0) {
                                cVar.write(bArr, 0, i19);
                                i16 -= i19;
                            }
                        }
                    }
                    break;
                    break;
                case -30:
                    X(b, c0301b, cVar, bArr, (i8.b) iVar.f22714a.get(i8.e.class));
                    break;
                case -29:
                    X(b, c0301b, cVar, bArr, (i8.b) iVar.f22714a.get(C2762a.class));
                    break;
                case -28:
                    X(b, c0301b, cVar, bArr, (i8.b) iVar.f22714a.get(j.class));
                    break;
                case SplitLoadError.CREATE_CLASSLOADER_FAILED /* -27 */:
                    X(b, c0301b, cVar, bArr, (i8.b) iVar.f22714a.get(i8.d.class));
                    break;
                default:
                    cVar.a(i13);
                    cVar.a(b);
                    int unsignedShort2 = c0301b.readUnsignedShort();
                    cVar.c((short) unsignedShort2);
                    int i20 = unsignedShort2 - 2;
                    if (i20 < 0) {
                        throw new IOException("Invalid length");
                    }
                    while (i20 > 0) {
                        int i21 = c0301b.read(bArr, i11, Math.min(i20, i12));
                        if (i21 >= 0) {
                            cVar.write(bArr, i11, i21);
                            i20 -= i21;
                        }
                    }
                    break;
                    break;
            }
        }
        throw new IOException("Invalid marker");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0408  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0273  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void R(@NonNull String str, @Nullable String str2) {
        e eVar;
        boolean z4;
        String str3;
        int i10;
        int i11;
        String str4;
        String str5;
        String str6 = str;
        String strReplaceAll = str2;
        boolean z7 = f22091z;
        String str7 = "ExifInterface";
        if (strReplaceAll != null) {
            if (!this.f22095g.f(strReplaceAll.getBytes(f22083k0).length, str6)) {
                if (z7) {
                    Log.d("ExifInterface", "setAttribute overrun IFD length tag = ".concat(str6));
                    return;
                }
                return;
            }
        }
        if ((ExifInterface.TAG_DATETIME.equals(str6) || ExifInterface.TAG_DATETIME_ORIGINAL.equals(str6) || ExifInterface.TAG_DATETIME_DIGITIZED.equals(str6)) && strReplaceAll != null) {
            boolean zFind = f22089q0.matcher(strReplaceAll).find();
            boolean zFind2 = f22090r0.matcher(strReplaceAll).find();
            if (str2.length() != 19 || (!zFind && !zFind2)) {
                Log.w("ExifInterface", "Invalid value for " + str6 + " : " + strReplaceAll);
                return;
            }
            if (zFind2) {
                strReplaceAll = strReplaceAll.replaceAll("-", ":");
            }
        }
        if (ExifInterface.TAG_ISO_SPEED_RATINGS.equals(str6)) {
            if (z7) {
                Log.d("ExifInterface", "setAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str6 = ExifInterface.TAG_PHOTOGRAPHIC_SENSITIVITY;
        }
        int i12 = 2;
        int i13 = 1;
        String str8 = "/";
        if (strReplaceAll != null && f22081i0.contains(str6)) {
            if (str6.equals(ExifInterface.TAG_GPS_TIMESTAMP)) {
                Matcher matcher = f22088p0.matcher(strReplaceAll);
                if (matcher.find()) {
                    strReplaceAll = Integer.parseInt(matcher.group(1)) + "/1," + Integer.parseInt(matcher.group(2)) + "/1," + Integer.parseInt(matcher.group(3)) + "/1";
                } else {
                    Log.w("ExifInterface", "Invalid value for " + str6 + " : " + strReplaceAll);
                }
            } else if (str6.equals(ExifInterface.TAG_F_NUMBER)) {
                try {
                    try {
                        String[] strArrSplit = strReplaceAll.split("/", -1);
                        if (strArrSplit.length != 2) {
                            throw new NumberFormatException("Rational String Error");
                        }
                        strReplaceAll = Long.parseLong(strArrSplit[0]) + "/" + Long.parseLong(strArrSplit[1]);
                    } catch (NumberFormatException unused) {
                        Log.w("ExifInterface", "Invalid value for " + str6 + " : " + strReplaceAll);
                    }
                } catch (NumberFormatException unused2) {
                    strReplaceAll = new f8.d(Double.parseDouble(strReplaceAll)).toString();
                }
            } else {
                try {
                    strReplaceAll = new f8.d(Double.parseDouble(strReplaceAll)).toString();
                } catch (NumberFormatException unused3) {
                    Log.w("ExifInterface", "Invalid value for " + str6 + " : " + strReplaceAll);
                }
            }
        }
        int i14 = 0;
        while (i14 < f22077e0.length) {
            if ((i14 == 4 && !this.f22102n) || i14 == 5 || (eVar = f22080h0[i14].get(str6)) == null) {
                z4 = z7;
                str3 = str7;
                i10 = i14;
                i11 = i13;
                str4 = str8;
            } else {
                HashMap<String, d>[] mapArr = this.f22094f;
                if (strReplaceAll == null) {
                    mapArr[i14].remove(str6);
                } else {
                    Pair<Integer, Integer> pairA = A(strReplaceAll);
                    int iIntValue = ((Integer) pairA.first).intValue();
                    int i15 = eVar.f22122c;
                    if (i15 == iIntValue || i15 == ((Integer) pairA.second).intValue()) {
                        switch (i15) {
                            case 1:
                                z4 = z7;
                                str3 = str7;
                                i10 = i14;
                                i11 = i13;
                                str4 = str8;
                                mapArr[i10].put(str6, d.a(strReplaceAll));
                                break;
                            case 2:
                            case 7:
                                z4 = z7;
                                str3 = str7;
                                i10 = i14;
                                i11 = i13;
                                str4 = str8;
                                mapArr[i10].put(str6, d.d(strReplaceAll));
                                break;
                            case 3:
                                z4 = z7;
                                str3 = str7;
                                i10 = i14;
                                i11 = i13;
                                str4 = str8;
                                String[] strArrSplit2 = strReplaceAll.split(ab.b, -1);
                                int[] iArr = new int[strArrSplit2.length];
                                for (int i16 = 0; i16 < strArrSplit2.length; i16++) {
                                    iArr[i16] = Integer.parseInt(strArrSplit2[i16]);
                                }
                                mapArr[i10].put(str6, d.i(iArr, this.f22101m));
                                break;
                            case 4:
                                z4 = z7;
                                str3 = str7;
                                i10 = i14;
                                i11 = i13;
                                str4 = str8;
                                String[] strArrSplit3 = strReplaceAll.split(ab.b, -1);
                                long[] jArr = new long[strArrSplit3.length];
                                for (int i17 = 0; i17 < strArrSplit3.length; i17++) {
                                    jArr[i17] = Long.parseLong(strArrSplit3[i17]);
                                }
                                mapArr[i10].put(str6, d.f(jArr, this.f22101m));
                                break;
                            case 5:
                                i10 = i14;
                                String str9 = str8;
                                int i18 = -1;
                                String[] strArrSplit4 = strReplaceAll.split(ab.b, -1);
                                f8.d[] dVarArr = new f8.d[strArrSplit4.length];
                                int i19 = 0;
                                while (i19 < strArrSplit4.length) {
                                    String str10 = str9;
                                    String[] strArrSplit5 = strArrSplit4[i19].split(str10, i18);
                                    dVarArr[i19] = new f8.d((long) Double.parseDouble(strArrSplit5[0]), (long) Double.parseDouble(strArrSplit5[1]));
                                    i19++;
                                    str7 = str7;
                                    z7 = z7;
                                    i18 = -1;
                                    str9 = str10;
                                }
                                z4 = z7;
                                str4 = str9;
                                i11 = 1;
                                str3 = str7;
                                mapArr[i10].put(str6, d.g(dVarArr, this.f22101m));
                                break;
                            case 6:
                            case 8:
                            case 11:
                            default:
                                if (z7) {
                                    H2.m(i15, "Data format isn't one of expected formats: ", str7);
                                }
                                break;
                            case 9:
                                i10 = i14;
                                str5 = str8;
                                String[] strArrSplit6 = strReplaceAll.split(ab.b, -1);
                                int[] iArr2 = new int[strArrSplit6.length];
                                for (int i20 = 0; i20 < strArrSplit6.length; i20++) {
                                    iArr2[i20] = Integer.parseInt(strArrSplit6[i20]);
                                }
                                mapArr[i10].put(str6, d.c(iArr2, this.f22101m));
                                z4 = z7;
                                str4 = str5;
                                i11 = 1;
                                str3 = str7;
                                break;
                            case 10:
                                int i21 = -1;
                                String[] strArrSplit7 = strReplaceAll.split(ab.b, -1);
                                f8.d[] dVarArr2 = new f8.d[strArrSplit7.length];
                                int i22 = 0;
                                while (i22 < strArrSplit7.length) {
                                    String[] strArrSplit8 = strArrSplit7[i22].split(str8, i21);
                                    dVarArr2[i22] = new f8.d((long) Double.parseDouble(strArrSplit8[0]), (long) Double.parseDouble(strArrSplit8[i13]));
                                    i22++;
                                    i14 = i14;
                                    str8 = str8;
                                    i13 = 1;
                                    i21 = -1;
                                }
                                i10 = i14;
                                str5 = str8;
                                HashMap<String, d> map = mapArr[i10];
                                ByteOrder byteOrder = this.f22101m;
                                ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[f22073a0[10] * dVarArr2.length]);
                                byteBufferWrap.order(byteOrder);
                                for (f8.d dVar : dVarArr2) {
                                    byteBufferWrap.putInt((int) dVar.f22123a);
                                    byteBufferWrap.putInt((int) dVar.b);
                                }
                                map.put(str6, new d(10, dVarArr2.length, byteBufferWrap.array()));
                                z4 = z7;
                                str4 = str5;
                                i11 = 1;
                                str3 = str7;
                                break;
                            case 12:
                                String[] strArrSplit9 = strReplaceAll.split(ab.b, -1);
                                double[] dArr = new double[strArrSplit9.length];
                                for (int i23 = 0; i23 < strArrSplit9.length; i23++) {
                                    dArr[i23] = Double.parseDouble(strArrSplit9[i23]);
                                }
                                mapArr[i14].put(str6, d.b(dArr, this.f22101m));
                                break;
                        }
                    } else {
                        int i24 = eVar.d;
                        if (i24 != -1 && (i24 == ((Integer) pairA.first).intValue() || i24 == ((Integer) pairA.second).intValue())) {
                            i15 = i24;
                        } else if (i15 != i13 && i15 != 7 && i15 != i12) {
                            if (z7) {
                                StringBuilder sbI = N.i("Given tag (", str6, ") value didn't match with one of expected formats: ");
                                String[] strArr = f22072Z;
                                sbI.append(strArr[i15]);
                                sbI.append(i24 == -1 ? "" : ", " + strArr[i24]);
                                sbI.append(" (guess: ");
                                sbI.append(strArr[((Integer) pairA.first).intValue()]);
                                sbI.append(((Integer) pairA.second).intValue() != -1 ? ", " + strArr[((Integer) pairA.second).intValue()] : "");
                                sbI.append(")");
                                Log.d(str7, sbI.toString());
                            }
                        }
                        switch (i15) {
                        }
                    }
                }
                z4 = z7;
                str3 = str7;
                i10 = i14;
                i11 = i13;
                str4 = str8;
            }
            i14 = i10 + 1;
            str8 = str4;
            i13 = i11;
            str7 = str3;
            z7 = z4;
            i12 = 2;
        }
    }

    public final void S(@NonNull byte[] bArr) {
        if (!this.f22095g.f(bArr.length, "XiaomiCvSessionkeyType")) {
            if (f22091z) {
                Log.d("ExifInterface", "setAttribute overrun IFD length tag = XiaomiCvSessionkeyType");
                return;
            }
            return;
        }
        for (int i10 = 0; i10 < f22077e0.length; i10++) {
            if ((i10 != 4 || this.f22102n) && f22080h0[i10].get("XiaomiCvSessionkeyType") != null) {
                this.f22094f[i10].put("XiaomiCvSessionkeyType", new d(1, bArr.length, bArr));
            }
        }
    }

    public final void T(byte[] bArr) {
        this.f22096h.a(i8.d.class, bArr);
    }

    public final void U(@Nullable Location location) {
        if (location == null) {
            return;
        }
        R(ExifInterface.TAG_GPS_PROCESSING_METHOD, location.getProvider());
        double latitude = location.getLatitude();
        double longitude = location.getLongitude();
        if (latitude < -90.0d || latitude > 90.0d || Double.isNaN(latitude)) {
            throw new IllegalArgumentException("Latitude value " + latitude + " is not valid.");
        }
        if (longitude < -180.0d || longitude > 180.0d || Double.isNaN(longitude)) {
            throw new IllegalArgumentException("Longitude value " + longitude + " is not valid.");
        }
        R(ExifInterface.TAG_GPS_LATITUDE_REF, latitude >= 0.0d ? "N" : ExifInterface.LATITUDE_SOUTH);
        R(ExifInterface.TAG_GPS_LATITUDE, b(Math.abs(latitude)));
        R(ExifInterface.TAG_GPS_LONGITUDE_REF, longitude >= 0.0d ? ExifInterface.LONGITUDE_EAST : ExifInterface.LONGITUDE_WEST);
        R(ExifInterface.TAG_GPS_LONGITUDE, b(Math.abs(longitude)));
        double altitude = location.getAltitude();
        String str = altitude >= 0.0d ? SessionDescription.SUPPORTED_SDP_VERSION : IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
        R(ExifInterface.TAG_GPS_ALTITUDE, new f8.d(Math.abs(altitude)).toString());
        R(ExifInterface.TAG_GPS_ALTITUDE_REF, str);
        R(ExifInterface.TAG_GPS_SPEED_REF, "K");
        R(ExifInterface.TAG_GPS_SPEED, new f8.d((location.getSpeed() * TimeUnit.HOURS.toSeconds(1L)) / 1000.0f).toString());
        String[] strArrSplit = f22070X.format(new Date(location.getTime())).split("\\s+", -1);
        R(ExifInterface.TAG_GPS_DATESTAMP, strArrSplit[0]);
        R(ExifInterface.TAG_GPS_TIMESTAMP, strArrSplit[1]);
    }

    public final void V(byte[] bArr) {
        this.f22107s = bArr;
        int length = bArr != null ? bArr.length : 0;
        this.f22106r = length;
        boolean z4 = length != 0;
        if (this.f22102n && !z4) {
            if (this.f22103o) {
                L(ExifInterface.TAG_STRIP_OFFSETS);
                L(ExifInterface.TAG_STRIP_BYTE_COUNTS);
            } else {
                L(ExifInterface.TAG_JPEG_INTERCHANGE_FORMAT);
                L(ExifInterface.TAG_JPEG_INTERCHANGE_FORMAT_LENGTH);
            }
        }
        this.f22102n = z4;
    }

    public final void W(C0301b c0301b) throws Throwable {
        String str;
        d dVar;
        int iK;
        HashMap<String, d> map = this.f22094f[4];
        d dVar2 = map.get(ExifInterface.TAG_COMPRESSION);
        if (dVar2 == null) {
            this.f22108t = 6;
            B(c0301b, map);
            return;
        }
        int iK2 = dVar2.k(this.f22101m);
        this.f22108t = iK2;
        int i10 = 1;
        if (iK2 != 1) {
            if (iK2 == 6) {
                B(c0301b, map);
                return;
            } else if (iK2 != 7) {
                return;
            }
        }
        d dVar3 = map.get(ExifInterface.TAG_BITS_PER_SAMPLE);
        String str2 = "ExifInterface";
        if (dVar3 != null) {
            int[] iArr = (int[]) dVar3.m(this.f22101m);
            int[] iArr2 = f22050C;
            if (Arrays.equals(iArr2, iArr) || (this.d == 3 && (dVar = map.get(ExifInterface.TAG_PHOTOMETRIC_INTERPRETATION)) != null && (((iK = dVar.k(this.f22101m)) == 1 && Arrays.equals(iArr, f22051D)) || (iK == 6 && Arrays.equals(iArr, iArr2))))) {
                d dVar4 = map.get(ExifInterface.TAG_STRIP_OFFSETS);
                d dVar5 = map.get(ExifInterface.TAG_STRIP_BYTE_COUNTS);
                if (dVar4 == null || dVar5 == null) {
                    return;
                }
                long[] jArrC = C2348c.c(dVar4.m(this.f22101m));
                long[] jArrC2 = C2348c.c(dVar5.m(this.f22101m));
                if (jArrC == null || jArrC.length == 0) {
                    Log.w("ExifInterface", "stripOffsets should not be null or have zero length.");
                    return;
                }
                if (jArrC2 == null || jArrC2.length == 0) {
                    Log.w("ExifInterface", "stripByteCounts should not be null or have zero length.");
                    return;
                }
                if (jArrC.length != jArrC2.length) {
                    Log.w("ExifInterface", "stripOffsets and stripByteCounts should have same length.");
                    return;
                }
                long j10 = 0;
                for (long j11 : jArrC2) {
                    j10 += j11;
                }
                int i11 = (int) j10;
                byte[] bArr = new byte[i11];
                this.f22104p = true;
                this.f22103o = true;
                this.f22102n = true;
                int i12 = 0;
                int i13 = 0;
                int i14 = 0;
                while (i12 < jArrC.length) {
                    int i15 = (int) jArrC[i12];
                    int i16 = (int) jArrC2[i12];
                    if (i12 < jArrC.length - i10) {
                        str = str2;
                        if (i15 + i16 != jArrC[i12 + 1]) {
                            this.f22104p = false;
                        }
                    } else {
                        str = str2;
                    }
                    int i17 = i15 - i13;
                    if (i17 < 0) {
                        Log.d(str, "Invalid strip offset value");
                        return;
                    }
                    String str3 = str;
                    try {
                        c0301b.a(i17);
                        int i18 = i13 + i17;
                        byte[] bArr2 = new byte[i16];
                        try {
                            c0301b.readFully(bArr2);
                            i13 = i18 + i16;
                            System.arraycopy(bArr2, 0, bArr, i14, i16);
                            i14 += i16;
                            i12++;
                            str2 = str3;
                            i10 = 1;
                        } catch (EOFException unused) {
                            Log.d(str3, "Failed to read " + i16 + " bytes.");
                            return;
                        }
                    } catch (EOFException unused2) {
                        Log.d(str3, "Failed to skip " + i17 + " bytes.");
                        return;
                    }
                }
                this.f22107s = bArr;
                if (this.f22104p) {
                    this.f22105q = (int) jArrC[0];
                    this.f22106r = i11;
                    return;
                }
                return;
            }
        }
        if (f22091z) {
            Log.d("ExifInterface", "Unsupported data type value");
        }
    }

    public final void Y(int i10, int i11) throws Throwable {
        HashMap<String, d>[] mapArr = this.f22094f;
        boolean zIsEmpty = mapArr[i10].isEmpty();
        boolean z4 = f22091z;
        if (zIsEmpty || mapArr[i11].isEmpty()) {
            if (z4) {
                Log.d("ExifInterface", "Cannot perform swap since only one image data exists");
                return;
            }
            return;
        }
        d dVar = mapArr[i10].get(ExifInterface.TAG_IMAGE_LENGTH);
        d dVar2 = mapArr[i10].get(ExifInterface.TAG_IMAGE_WIDTH);
        d dVar3 = mapArr[i11].get(ExifInterface.TAG_IMAGE_LENGTH);
        d dVar4 = mapArr[i11].get(ExifInterface.TAG_IMAGE_WIDTH);
        if (dVar == null || dVar2 == null) {
            if (z4) {
                Log.d("ExifInterface", "First image does not contain valid size information");
                return;
            }
            return;
        }
        if (dVar3 == null || dVar4 == null) {
            if (z4) {
                Log.d("ExifInterface", "Second image does not contain valid size information");
                return;
            }
            return;
        }
        int iK = dVar.k(this.f22101m);
        int iK2 = dVar2.k(this.f22101m);
        int iK3 = dVar3.k(this.f22101m);
        int iK4 = dVar4.k(this.f22101m);
        if (iK >= iK3 || iK2 >= iK4) {
            return;
        }
        HashMap<String, d> map = mapArr[i10];
        mapArr[i10] = mapArr[i11];
        mapArr[i11] = map;
    }

    public final void Z(f fVar, int i10) throws Throwable {
        d dVarH;
        d dVarH2;
        HashMap<String, d>[] mapArr = this.f22094f;
        d dVar = mapArr[i10].get(ExifInterface.TAG_DEFAULT_CROP_SIZE);
        d dVar2 = mapArr[i10].get(ExifInterface.TAG_RW2_SENSOR_TOP_BORDER);
        d dVar3 = mapArr[i10].get(ExifInterface.TAG_RW2_SENSOR_LEFT_BORDER);
        d dVar4 = mapArr[i10].get(ExifInterface.TAG_RW2_SENSOR_BOTTOM_BORDER);
        d dVar5 = mapArr[i10].get(ExifInterface.TAG_RW2_SENSOR_RIGHT_BORDER);
        if (dVar != null) {
            if (dVar.f22119a == 5) {
                f8.d[] dVarArr = (f8.d[]) dVar.m(this.f22101m);
                if (dVarArr == null || dVarArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(dVarArr));
                    return;
                } else {
                    dVarH = d.g(new f8.d[]{dVarArr[0]}, this.f22101m);
                    dVarH2 = d.g(new f8.d[]{dVarArr[1]}, this.f22101m);
                }
            } else {
                int[] iArr = (int[]) dVar.m(this.f22101m);
                if (iArr == null || iArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(iArr));
                    return;
                }
                dVarH = d.h(iArr[0], this.f22101m);
                dVarH2 = d.h(iArr[1], this.f22101m);
            }
            mapArr[i10].put(ExifInterface.TAG_IMAGE_WIDTH, dVarH);
            mapArr[i10].put(ExifInterface.TAG_IMAGE_LENGTH, dVarH2);
            return;
        }
        if (dVar2 != null && dVar3 != null && dVar4 != null && dVar5 != null) {
            int iK = dVar2.k(this.f22101m);
            int iK2 = dVar4.k(this.f22101m);
            int iK3 = dVar5.k(this.f22101m);
            int iK4 = dVar3.k(this.f22101m);
            if (iK2 <= iK || iK3 <= iK4) {
                return;
            }
            d dVarH3 = d.h(iK2 - iK, this.f22101m);
            d dVarH4 = d.h(iK3 - iK4, this.f22101m);
            mapArr[i10].put(ExifInterface.TAG_IMAGE_LENGTH, dVarH3);
            mapArr[i10].put(ExifInterface.TAG_IMAGE_WIDTH, dVarH4);
            return;
        }
        d dVar6 = mapArr[i10].get(ExifInterface.TAG_IMAGE_LENGTH);
        d dVar7 = mapArr[i10].get(ExifInterface.TAG_IMAGE_WIDTH);
        if (dVar6 == null || dVar7 == null) {
            d dVar8 = mapArr[i10].get(ExifInterface.TAG_JPEG_INTERCHANGE_FORMAT);
            d dVar9 = mapArr[i10].get(ExifInterface.TAG_JPEG_INTERCHANGE_FORMAT_LENGTH);
            if (dVar8 == null || dVar9 == null) {
                return;
            }
            int iK5 = dVar8.k(this.f22101m);
            int iK6 = dVar8.k(this.f22101m);
            fVar.b(iK5);
            byte[] bArr = new byte[iK6];
            fVar.readFully(bArr);
            k(new C0301b(bArr), iK5, i10);
        }
    }

    public final void a() throws Throwable {
        String strE = e(ExifInterface.TAG_DATETIME_ORIGINAL);
        HashMap<String, d>[] mapArr = this.f22094f;
        if (strE != null && e(ExifInterface.TAG_DATETIME) == null) {
            mapArr[0].put(ExifInterface.TAG_DATETIME, d.d(strE));
        }
        if (e(ExifInterface.TAG_IMAGE_WIDTH) == null) {
            mapArr[0].put(ExifInterface.TAG_IMAGE_WIDTH, d.e(0L, this.f22101m));
        }
        if (e(ExifInterface.TAG_IMAGE_LENGTH) == null) {
            mapArr[0].put(ExifInterface.TAG_IMAGE_LENGTH, d.e(0L, this.f22101m));
        }
        if (e("Orientation") == null) {
            if (this.d != 5 || i("ThumbnailOrientation") == null) {
                mapArr[0].put("Orientation", d.e(0L, this.f22101m));
            } else {
                mapArr[0].put("Orientation", i("ThumbnailOrientation"));
            }
        }
        if (e(ExifInterface.TAG_LIGHT_SOURCE) == null) {
            mapArr[1].put(ExifInterface.TAG_LIGHT_SOURCE, d.e(0L, this.f22101m));
        }
    }

    public final void a0() throws Throwable {
        Y(0, 5);
        Y(0, 4);
        Y(5, 4);
        HashMap<String, d>[] mapArr = this.f22094f;
        d dVar = mapArr[1].get(ExifInterface.TAG_PIXEL_X_DIMENSION);
        d dVar2 = mapArr[1].get(ExifInterface.TAG_PIXEL_Y_DIMENSION);
        if (dVar != null && dVar2 != null) {
            mapArr[0].put(ExifInterface.TAG_IMAGE_WIDTH, dVar);
            mapArr[0].put(ExifInterface.TAG_IMAGE_LENGTH, dVar2);
        }
        if (mapArr[4].isEmpty() && E(mapArr[5])) {
            mapArr[4] = mapArr[5];
            mapArr[5] = new HashMap<>();
        }
        if (!E(mapArr[4])) {
            Log.d("ExifInterface", "No image meets the size requirements of a thumbnail image.");
        }
        M(0, "ThumbnailOrientation", "Orientation");
        M(0, ExifInterface.TAG_THUMBNAIL_IMAGE_LENGTH, ExifInterface.TAG_IMAGE_LENGTH);
        M(0, ExifInterface.TAG_THUMBNAIL_IMAGE_WIDTH, ExifInterface.TAG_IMAGE_WIDTH);
        M(5, "ThumbnailOrientation", "Orientation");
        M(5, ExifInterface.TAG_THUMBNAIL_IMAGE_LENGTH, ExifInterface.TAG_IMAGE_LENGTH);
        M(5, ExifInterface.TAG_THUMBNAIL_IMAGE_WIDTH, ExifInterface.TAG_IMAGE_WIDTH);
        M(4, "Orientation", "ThumbnailOrientation");
        M(4, ExifInterface.TAG_IMAGE_LENGTH, ExifInterface.TAG_THUMBNAIL_IMAGE_LENGTH);
        M(4, ExifInterface.TAG_IMAGE_WIDTH, ExifInterface.TAG_THUMBNAIL_IMAGE_WIDTH);
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x027c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b0(c cVar) throws IOException {
        HashMap<String, d>[] mapArr;
        Ue.a aVar;
        Vg.e eVar = this.f22098j;
        if (eVar != null) {
            eVar.getClass();
            kotlin.jvm.internal.l.f(this, "exifInterface");
            if (eVar.f9430a) {
                for (g8.c cVar2 : (ArrayList) eVar.b) {
                    if (cVar2.a()) {
                        cVar2.c(this);
                    }
                }
            }
        }
        e[][] eVarArr = f22077e0;
        int[] iArr = new int[eVarArr.length];
        int[] iArr2 = new int[eVarArr.length];
        e[] eVarArr2 = f22078f0;
        for (e eVar2 : eVarArr2) {
            L(eVar2.b);
        }
        if (this.f22102n) {
            if (this.f22103o) {
                L(ExifInterface.TAG_STRIP_OFFSETS);
                L(ExifInterface.TAG_STRIP_BYTE_COUNTS);
            } else {
                L(ExifInterface.TAG_JPEG_INTERCHANGE_FORMAT);
                L(ExifInterface.TAG_JPEG_INTERCHANGE_FORMAT_LENGTH);
            }
        }
        int i10 = 0;
        while (true) {
            int length = eVarArr.length;
            mapArr = this.f22094f;
            if (i10 >= length) {
                break;
            }
            Iterator<Map.Entry<String, d>> it = mapArr[i10].entrySet().iterator();
            while (it.hasNext()) {
                if (it.next().getValue() == null) {
                    it.remove();
                }
            }
            i10++;
        }
        if (!mapArr[1].isEmpty()) {
            mapArr[0].put(eVarArr2[1].b, d.e(0L, this.f22101m));
        }
        if (!mapArr[2].isEmpty()) {
            mapArr[0].put(eVarArr2[2].b, d.e(0L, this.f22101m));
        }
        if (!mapArr[3].isEmpty()) {
            mapArr[1].put(eVarArr2[3].b, d.e(0L, this.f22101m));
        }
        if (this.f22102n) {
            if (this.f22103o) {
                mapArr[4].put(ExifInterface.TAG_STRIP_OFFSETS, d.h(0, this.f22101m));
                mapArr[4].put(ExifInterface.TAG_STRIP_BYTE_COUNTS, d.h(this.f22106r, this.f22101m));
            } else {
                mapArr[4].put(ExifInterface.TAG_JPEG_INTERCHANGE_FORMAT, d.e(0L, this.f22101m));
                mapArr[4].put(ExifInterface.TAG_JPEG_INTERCHANGE_FORMAT_LENGTH, d.e(this.f22106r, this.f22101m));
            }
        }
        int i11 = 0;
        while (true) {
            int length2 = eVarArr.length;
            aVar = this.f22095g;
            if (i11 >= length2) {
                break;
            }
            int i12 = 0;
            for (Map.Entry<String, d> entry : mapArr[i11].entrySet()) {
                int iN = entry.getValue().n();
                if (iN > 4) {
                    if (aVar != null) {
                        aVar.f(iN, entry.getKey());
                    }
                    i12 += iN;
                }
            }
            iArr2[i11] = iArr2[i11] + i12;
            i11++;
        }
        int size = 8;
        for (int i13 = 0; i13 < eVarArr.length; i13++) {
            if (!mapArr[i13].isEmpty()) {
                iArr[i13] = size;
                size = (mapArr[i13].size() * 12) + 6 + iArr2[i13] + size;
            } else if (i13 == 2) {
                iArr[i13] = size;
                size += 6;
            }
        }
        if (this.f22102n) {
            if (this.f22103o) {
                mapArr[4].put(ExifInterface.TAG_STRIP_OFFSETS, d.h(size, this.f22101m));
            } else {
                mapArr[4].put(ExifInterface.TAG_JPEG_INTERCHANGE_FORMAT, d.e(size, this.f22101m));
            }
            this.f22105q = size;
            size += this.f22106r;
        }
        int i14 = this.d;
        if (i14 == 4 || i14 == 12) {
            size += 8;
        }
        if (f22091z) {
            for (int i15 = 0; i15 < eVarArr.length; i15++) {
                Log.d("ExifInterface", String.format("index: %d, offsets: %d, tag count: %d, data sizes: %d, total size: %d", Integer.valueOf(i15), Integer.valueOf(iArr[i15]), Integer.valueOf(mapArr[i15].size()), Integer.valueOf(iArr2[i15]), Integer.valueOf(size)));
            }
        }
        if (!mapArr[1].isEmpty()) {
            mapArr[0].put(eVarArr2[1].b, d.e(iArr[1], this.f22101m));
        }
        if (!mapArr[2].isEmpty()) {
            mapArr[0].put(eVarArr2[2].b, d.e(iArr[2], this.f22101m));
        }
        if (!mapArr[3].isEmpty()) {
            mapArr[1].put(eVarArr2[3].b, d.e(iArr[3], this.f22101m));
        }
        int i16 = this.d;
        if (i16 != 4) {
            switch (i16) {
                case 12:
                    if (size >= 65535) {
                        aVar.e(size);
                        throw new IOException("ExifInterface Total Length Overrun Max Size");
                    }
                    aVar.getClass();
                    cVar.c((short) size);
                    cVar.write(f22085m0);
                    break;
                    break;
                case 13:
                    if (size >= Integer.MAX_VALUE) {
                        aVar.e(size);
                        throw new IOException("ExifInterface Total Length Overrun Max Size");
                    }
                    aVar.getClass();
                    cVar.b(size);
                    cVar.write(L);
                    break;
                    break;
                case 14:
                    if (size >= Integer.MAX_VALUE) {
                        aVar.e(size);
                        throw new IOException("ExifInterface Total Length Overrun Max Size");
                    }
                    aVar.getClass();
                    cVar.write(f22063Q);
                    cVar.b(size);
                    break;
                    break;
            }
        }
        cVar.c(this.f22101m == ByteOrder.BIG_ENDIAN ? (short) 19789 : (short) 18761);
        cVar.b = this.f22101m;
        cVar.c((short) 42);
        cVar.b((int) 8);
        for (int i17 = 0; i17 < eVarArr.length; i17++) {
            if (mapArr[i17].isEmpty()) {
                if (i17 == 2) {
                    cVar.c((short) mapArr[i17].size());
                    cVar.b((int) 0);
                }
            } else {
                cVar.c((short) mapArr[i17].size());
                int size2 = (mapArr[i17].size() * 12) + iArr[i17] + 2 + 4;
                for (Map.Entry<String, d> entry2 : mapArr[i17].entrySet()) {
                    e eVar3 = f22080h0[i17].get(entry2.getKey());
                    if (eVar3 == null) {
                        StringBuilder sbG = Mf.f.g(i17, "", "key=");
                        sbG.append(entry2.getKey());
                        Log.d("ExifInterface", sbG.toString());
                    }
                    int i18 = eVar3.f22121a;
                    d value = entry2.getValue();
                    int iN2 = value.n();
                    cVar.c((short) i18);
                    cVar.c((short) value.f22119a);
                    cVar.b(value.b);
                    if (iN2 > 4) {
                        cVar.b(size2);
                        size2 += iN2;
                    } else {
                        cVar.write(value.d);
                        if (iN2 < 4) {
                            while (iN2 < 4) {
                                cVar.a(0);
                                iN2++;
                            }
                        }
                    }
                }
                if (i17 != 0 || mapArr[4].isEmpty()) {
                    cVar.b((int) 0);
                } else {
                    cVar.b(iArr[4]);
                }
                Iterator<Map.Entry<String, d>> it2 = mapArr[i17].entrySet().iterator();
                while (it2.hasNext()) {
                    byte[] bArr = it2.next().getValue().d;
                    if (bArr.length > 4) {
                        cVar.write(bArr, 0, bArr.length);
                    }
                }
            }
        }
        if (this.f22102n) {
            cVar.write(v());
        }
        if (this.d == 14 && size % 2 == 1) {
            cVar.a(0);
        }
        cVar.b = ByteOrder.BIG_ENDIAN;
    }

    @Nullable
    public final String e(@NonNull String str) throws Throwable {
        byte[] bArrB;
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        if ("algoComment".equals(str) && (bArrB = ((i8.b) this.f22096h.f22714a.get(C2762a.class)).b()) != null && bArrB.length > 0) {
            return String.valueOf(bArrB);
        }
        d dVarI = i(str);
        if (dVarI == null) {
            return y(str);
        }
        if (!f22081i0.contains(str)) {
            String strL = dVarI.l(this.f22101m);
            return strL == null ? y(str) : strL;
        }
        if (!str.equals(ExifInterface.TAG_GPS_TIMESTAMP)) {
            try {
                return Double.toString(dVarI.j(this.f22101m));
            } catch (NumberFormatException unused) {
                return this.y(str);
            }
        }
        int i10 = dVarI.f22119a;
        if (i10 != 5 && i10 != 10) {
            H2.k(i10, "GPS Timestamp format is not rational. format=", "ExifInterface");
            return null;
        }
        f8.d[] dVarArr = (f8.d[]) dVarI.m(this.f22101m);
        if (dVarArr == null || dVarArr.length != 3) {
            Log.w("ExifInterface", "Invalid GPS Timestamp array. array=" + Arrays.toString(dVarArr));
            return null;
        }
        f8.d dVar = dVarArr[0];
        Integer numValueOf = Integer.valueOf((int) (dVar.f22123a / dVar.b));
        f8.d dVar2 = dVarArr[1];
        Integer numValueOf2 = Integer.valueOf((int) (dVar2.f22123a / dVar2.b));
        f8.d dVar3 = dVarArr[2];
        return String.format("%02d:%02d:%02d", numValueOf, numValueOf2, Integer.valueOf((int) (dVar3.f22123a / dVar3.b)));
    }

    public final double f(@NonNull String str) {
        d dVarI = i(str);
        if (dVarI == null) {
            return 0.0d;
        }
        try {
            return dVarI.j(this.f22101m);
        } catch (NumberFormatException unused) {
            return 0.0d;
        }
    }

    public final int g(@NonNull String str, int i10) {
        d dVarI = i(str);
        if (dVarI == null) {
            return i10;
        }
        try {
            return dVarI.k(this.f22101m);
        } catch (NumberFormatException unused) {
            return i10;
        }
    }

    @Nullable
    public final Long h() throws Throwable {
        long j10;
        String strE = e(ExifInterface.TAG_DATETIME);
        String strE2 = e(ExifInterface.TAG_SUBSEC_TIME);
        String strE3 = e("OffsetTime");
        if (strE == null || !f22087o0.matcher(strE).matches()) {
            return null;
        }
        ParsePosition parsePosition = new ParsePosition(0);
        try {
            Date date = f22070X.parse(strE, parsePosition);
            if (date == null && (date = f22071Y.parse(strE, parsePosition)) == null) {
                return null;
            }
            long time = date.getTime();
            if (strE3 != null) {
                String strSubstring = strE3.substring(0, 1);
                int i10 = Integer.parseInt(strE3.substring(1, 3));
                int i11 = Integer.parseInt(strE3.substring(4, 6));
                if (("+".equals(strSubstring) || "-".equals(strSubstring)) && ":".equals(strE3.substring(3, 4)) && i10 <= 14) {
                    time += (long) (((i10 * 60) + i11) * 60000 * ("-".equals(strSubstring) ? 1 : -1));
                }
            }
            if (strE2 != null) {
                try {
                    int iMin = Math.min(strE2.length(), 3);
                    j10 = Long.parseLong(strE2.substring(0, iMin));
                    while (iMin < 3) {
                        j10 *= 10;
                        iMin++;
                    }
                } catch (NumberFormatException unused) {
                    j10 = 0;
                }
                time += j10;
            }
            return Long.valueOf(time);
        } catch (IllegalArgumentException unused2) {
            return null;
        }
    }

    @Nullable
    public final d i(@NonNull String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        if (ExifInterface.TAG_ISO_SPEED_RATINGS.equals(str)) {
            if (f22091z) {
                Log.d("ExifInterface", "getExifAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str = ExifInterface.TAG_PHOTOGRAPHIC_SENSITIVITY;
        }
        for (int i10 = 0; i10 < f22077e0.length; i10++) {
            d dVar = this.f22094f[i10].get(str);
            if (dVar != null) {
                return dVar;
            }
        }
        return null;
    }

    public final void j(f fVar) throws IOException {
        String strExtractMetadata;
        String strExtractMetadata2;
        String strExtractMetadata3;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                C2348c.b.a(mediaMetadataRetriever, new a(fVar));
                String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(33);
                String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(34);
                String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(26);
                String strExtractMetadata7 = mediaMetadataRetriever.extractMetadata(17);
                if ("yes".equals(strExtractMetadata6)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(29);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(30);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(31);
                } else if ("yes".equals(strExtractMetadata7)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(24);
                } else {
                    strExtractMetadata = null;
                    strExtractMetadata2 = null;
                    strExtractMetadata3 = null;
                }
                HashMap<String, d>[] mapArr = this.f22094f;
                if (strExtractMetadata != null) {
                    mapArr[0].put(ExifInterface.TAG_IMAGE_WIDTH, d.h(Integer.parseInt(strExtractMetadata), this.f22101m));
                }
                if (strExtractMetadata2 != null) {
                    mapArr[0].put(ExifInterface.TAG_IMAGE_LENGTH, d.h(Integer.parseInt(strExtractMetadata2), this.f22101m));
                }
                if (strExtractMetadata3 != null) {
                    int i10 = Integer.parseInt(strExtractMetadata3);
                    mapArr[0].put("Orientation", d.h(i10 != 90 ? i10 != 180 ? i10 != 270 ? 1 : 8 : 3 : 6, this.f22101m));
                }
                if (strExtractMetadata4 != null && strExtractMetadata5 != null) {
                    int i11 = Integer.parseInt(strExtractMetadata4);
                    int i12 = Integer.parseInt(strExtractMetadata5);
                    if (i12 <= 6) {
                        throw new IOException("Invalid exif length");
                    }
                    fVar.b(i11);
                    byte[] bArr = new byte[6];
                    fVar.readFully(bArr);
                    int i13 = i11 + 6;
                    int i14 = i12 - 6;
                    if (!Arrays.equals(bArr, f22085m0)) {
                        throw new IOException("Invalid identifier");
                    }
                    byte[] bArr2 = new byte[i14];
                    fVar.readFully(bArr2);
                    this.f22109u = i13;
                    J(bArr2, 0);
                }
                String strExtractMetadata8 = mediaMetadataRetriever.extractMetadata(41);
                String strExtractMetadata9 = mediaMetadataRetriever.extractMetadata(42);
                if (strExtractMetadata8 != null && strExtractMetadata9 != null) {
                    int i15 = Integer.parseInt(strExtractMetadata8);
                    int i16 = Integer.parseInt(strExtractMetadata9);
                    long j10 = i15;
                    fVar.b(j10);
                    byte[] bArr3 = new byte[i16];
                    fVar.readFully(bArr3);
                    mapArr[0].put("Xmp", new d(j10, bArr3, 1, i16));
                }
                if (f22091z) {
                    Log.d("ExifInterface", "Heif meta: " + strExtractMetadata + "x" + strExtractMetadata2 + ", rotation " + strExtractMetadata3);
                }
                mediaMetadataRetriever.release();
            } catch (RuntimeException unused) {
                throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.");
            }
        } catch (Throwable th2) {
            mediaMetadataRetriever.release();
            throw th2;
        }
    }

    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1068)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:390)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:23)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:370)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:85)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:33)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:23)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    public final void k(f8.C2347b.C0301b r24, int r25, int r26) throws java.lang.Throwable {
        /*
            r23 = this;
            r0 = r23
            r1 = r24
            r2 = r26
            java.lang.String r3 = "ExifInterface"
            boolean r4 = f8.C2347b.f22091z
            if (r4 == 0) goto L1d
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "getJpegAttributes starting with: "
            r5.<init>(r6)
            r5.append(r1)
            java.lang.String r5 = r5.toString()
            android.util.Log.d(r3, r5)
        L1d:
            java.nio.ByteOrder r5 = java.nio.ByteOrder.BIG_ENDIAN
            r1.f22116c = r5
            byte r5 = r24.readByte()
            java.lang.String r6 = "Invalid marker: "
            r7 = -1
            if (r5 != r7) goto L1e0
            byte r8 = r24.readByte()
            r9 = -40
            if (r8 != r9) goto L1cf
            r5 = 2
        L33:
            byte r6 = r24.readByte()
            if (r6 != r7) goto L1bc
            byte r6 = r24.readByte()
            if (r4 == 0) goto L56
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "Found JPEG segment indicator: "
            r8.<init>(r9)
            r9 = r6 & 255(0xff, float:3.57E-43)
            java.lang.String r9 = java.lang.Integer.toHexString(r9)
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            android.util.Log.d(r3, r8)
        L56:
            r8 = -39
            if (r6 == r8) goto L1b7
            r8 = -38
            if (r6 != r8) goto L60
            goto L1b7
        L60:
            int r8 = r24.readUnsignedShort()
            int r9 = r8 + (-2)
            r10 = 4
            int r5 = r5 + r10
            if (r4 == 0) goto L8e
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r12 = "JPEG segment: "
            r11.<init>(r12)
            r12 = r6 & 255(0xff, float:3.57E-43)
            java.lang.String r12 = java.lang.Integer.toHexString(r12)
            r11.append(r12)
            java.lang.String r12 = " (length: "
            r11.append(r12)
            r11.append(r8)
            java.lang.String r12 = ")"
            r11.append(r12)
            java.lang.String r11 = r11.toString()
            android.util.Log.d(r3, r11)
        L8e:
            java.lang.String r11 = "Invalid length"
            if (r9 < 0) goto L1b1
            r12 = -31
            r13 = 1
            java.util.HashMap<java.lang.String, f8.b$d>[] r14 = r0.f22094f
            r15 = 0
            if (r6 == r12) goto L14c
            r12 = -30
            if (r6 == r12) goto L10c
            r12 = -28
            if (r6 == r12) goto L10c
            r12 = -27
            if (r6 == r12) goto L10c
            r12 = -2
            if (r6 == r12) goto Lec
            switch(r6) {
                case -64: goto Lb7;
                case -63: goto Lb7;
                case -62: goto Lb7;
                case -61: goto Lb7;
                default: goto Lac;
            }
        Lac:
            switch(r6) {
                case -59: goto Lb7;
                case -58: goto Lb7;
                case -57: goto Lb7;
                default: goto Laf;
            }
        Laf:
            switch(r6) {
                case -55: goto Lb7;
                case -54: goto Lb7;
                case -53: goto Lb7;
                default: goto Lb2;
            }
        Lb2:
            switch(r6) {
                case -51: goto Lb7;
                case -50: goto Lb7;
                case -49: goto Lb7;
                default: goto Lb5;
            }
        Lb5:
            goto L1a2
        Lb7:
            r1.a(r13)
            r6 = r14[r2]
            if (r2 == r10) goto Lc1
            java.lang.String r9 = "ImageLength"
            goto Lc3
        Lc1:
            java.lang.String r9 = "ThumbnailImageLength"
        Lc3:
            int r12 = r24.readUnsignedShort()
            long r12 = (long) r12
            java.nio.ByteOrder r15 = r0.f22101m
            f8.b$d r12 = f8.C2347b.d.e(r12, r15)
            r6.put(r9, r12)
            r6 = r14[r2]
            if (r2 == r10) goto Ld8
            java.lang.String r9 = "ImageWidth"
            goto Lda
        Ld8:
            java.lang.String r9 = "ThumbnailImageWidth"
        Lda:
            int r10 = r24.readUnsignedShort()
            long r12 = (long) r10
            java.nio.ByteOrder r10 = r0.f22101m
            f8.b$d r10 = f8.C2347b.d.e(r12, r10)
            r6.put(r9, r10)
            int r9 = r8 + (-7)
            goto L1a2
        Lec:
            byte[] r6 = new byte[r9]
            r1.readFully(r6)
            java.lang.String r8 = "UserComment"
            java.lang.String r9 = r0.e(r8)
            if (r9 != 0) goto L109
            r9 = r14[r13]
            java.lang.String r10 = new java.lang.String
            java.nio.charset.Charset r12 = f8.C2347b.f22083k0
            r10.<init>(r6, r12)
            f8.b$d r6 = f8.C2347b.d.d(r10)
            r9.put(r8, r6)
        L109:
            r9 = r15
            goto L1a2
        L10c:
            byte[] r6 = new byte[r9]
            r1.readFully(r6)
            int r5 = r5 + r9
            i8.i r8 = r0.f22096h
            r8.getClass()
            if (r9 != 0) goto L121
            java.lang.String r6 = "IdentifierInfo"
            java.lang.String r8 = "extraIdentifier error bytes is null or length == 0"
            android.util.Log.d(r6, r8)
            goto L109
        L121:
            java.util.concurrent.atomic.AtomicBoolean r10 = new java.util.concurrent.atomic.AtomicBoolean
            r10.<init>(r15)
            java.util.HashMap r12 = r8.f22714a
            i8.f r13 = new i8.f
            r13.<init>()
            r12.forEach(r13)
            boolean r10 = r10.get()
            if (r10 != 0) goto L109
            j8.a r8 = r8.b
            r8.getClass()
            byte[] r10 = j8.C2805a.b
            boolean r12 = f8.C2348c.f(r6, r10)
            if (r12 == 0) goto L109
            int r10 = r10.length
            byte[] r6 = java.util.Arrays.copyOfRange(r6, r10, r9)
            r8.h(r6)
            goto L109
        L14c:
            byte[] r6 = new byte[r9]
            r1.readFully(r6)
            int r8 = r5 + r9
            byte[] r10 = f8.C2347b.f22085m0
            boolean r12 = f8.C2348c.f(r6, r10)
            if (r12 == 0) goto L174
            int r12 = r10.length
            byte[] r6 = java.util.Arrays.copyOfRange(r6, r12, r9)
            int r5 = r25 + r5
            int r9 = r10.length
            int r5 = r5 + r9
            r0.f22109u = r5
            r0.J(r6, r2)
            f8.b$b r5 = new f8.b$b
            r5.<init>(r6)
            r0.W(r5)
        L171:
            r22 = r8
            goto L19f
        L174:
            byte[] r10 = f8.C2347b.f22086n0
            boolean r12 = f8.C2348c.f(r6, r10)
            if (r12 == 0) goto L171
            int r12 = r10.length
            int r5 = r5 + r12
            int r10 = r10.length
            byte[] r6 = java.util.Arrays.copyOfRange(r6, r10, r9)
            r9 = r14[r15]
            f8.b$d r10 = new f8.b$d
            int r12 = r6.length
            r22 = r8
            long r7 = (long) r5
            r20 = 1
            r16 = r10
            r17 = r7
            r19 = r6
            r21 = r12
            r16.<init>(r17, r19, r20, r21)
            java.lang.String r5 = "Xmp"
            r9.put(r5, r10)
            r0.f22113y = r13
        L19f:
            r9 = r15
            r5 = r22
        L1a2:
            if (r9 < 0) goto L1ab
            r1.a(r9)
            int r5 = r5 + r9
            r7 = -1
            goto L33
        L1ab:
            java.io.IOException r0 = new java.io.IOException
            r0.<init>(r11)
            throw r0
        L1b1:
            java.io.IOException r0 = new java.io.IOException
            r0.<init>(r11)
            throw r0
        L1b7:
            java.nio.ByteOrder r0 = r0.f22101m
            r1.f22116c = r0
            return
        L1bc:
            java.io.IOException r0 = new java.io.IOException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Invalid marker:"
            r1.<init>(r2)
            r2 = r6 & 255(0xff, float:3.57E-43)
            java.lang.String r1 = V1.A.b(r2, r1)
            r0.<init>(r1)
            throw r0
        L1cf:
            java.io.IOException r0 = new java.io.IOException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r6)
            r2 = r5 & 255(0xff, float:3.57E-43)
            java.lang.String r1 = V1.A.b(r2, r1)
            r0.<init>(r1)
            throw r0
        L1e0:
            java.io.IOException r0 = new java.io.IOException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r6)
            r2 = r5 & 255(0xff, float:3.57E-43)
            java.lang.String r1 = V1.A.b(r2, r1)
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: f8.C2347b.k(f8.b$b, int, int):void");
    }

    @Nullable
    public final double[] l() throws Throwable {
        String strE = e(ExifInterface.TAG_GPS_LATITUDE);
        String strE2 = e(ExifInterface.TAG_GPS_LATITUDE_REF);
        String strE3 = e(ExifInterface.TAG_GPS_LONGITUDE);
        String strE4 = e(ExifInterface.TAG_GPS_LONGITUDE_REF);
        if (strE == null || strE2 == null || strE3 == null || strE4 == null) {
            return null;
        }
        try {
            return new double[]{c(strE, strE2), c(strE3, strE4)};
        } catch (IllegalArgumentException unused) {
            StringBuilder sbG = P.g("latValue=", strE, ", latRef=", strE2, ", lngValue=");
            sbG.append(strE3);
            sbG.append(", lngRef=");
            sbG.append(strE4);
            Log.w("ExifInterface", "Latitude/longitude values are not parsable. ".concat(sbG.toString()));
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:185:0x00f7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f5 A[RETURN] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m(BufferedInputStream bufferedInputStream) throws Throwable {
        ?? r62;
        C0301b c0301b;
        C0301b c0301b2;
        C0301b c0301b3;
        boolean z4;
        C0301b c0301b4;
        C0301b c0301b5;
        boolean z7;
        boolean z10;
        boolean z11;
        C0301b c0301b6;
        C0301b c0301b7;
        boolean z12;
        long j10;
        bufferedInputStream.mark(5000);
        byte[] bArr = new byte[5000];
        bufferedInputStream.read(bArr);
        bufferedInputStream.reset();
        int i10 = 0;
        while (true) {
            byte[] bArr2 = f22052E;
            if (i10 >= bArr2.length) {
                return 4;
            }
            if (bArr[i10] != bArr2[i10]) {
                byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
                for (int i11 = 0; i11 < bytes.length; i11++) {
                    byte b = bArr[i11];
                    ?? r82 = bytes[i11];
                    try {
                        if (b != r82) {
                            try {
                                c0301b = new C0301b(bArr);
                                try {
                                    long j11 = c0301b.readInt();
                                    byte[] bArr3 = new byte[4];
                                    c0301b.readFully(bArr3);
                                    if (Arrays.equals(bArr3, f22053F)) {
                                        if (j11 == 1) {
                                            j11 = c0301b.readLong();
                                            j10 = 16;
                                            if (j11 < 16) {
                                            }
                                        } else {
                                            j10 = 8;
                                        }
                                        long j12 = 5000;
                                        if (j11 > j12) {
                                            j11 = j12;
                                        }
                                        long j13 = j11 - j10;
                                        if (j13 >= 8) {
                                            byte[] bArr4 = new byte[4];
                                            boolean z13 = false;
                                            boolean z14 = false;
                                            for (long j14 = 0; j14 < j13 / 4; j14++) {
                                                try {
                                                    c0301b.readFully(bArr4);
                                                    if (j14 != 1) {
                                                        if (Arrays.equals(bArr4, f22054G)) {
                                                            z13 = true;
                                                        } else if (Arrays.equals(bArr4, f22055H)) {
                                                            z14 = true;
                                                        }
                                                        if (z13 && z14) {
                                                            c0301b.close();
                                                            return 12;
                                                        }
                                                    }
                                                } catch (EOFException unused) {
                                                }
                                            }
                                        }
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    if (f22091z) {
                                        Log.d("ExifInterface", "Exception parsing HEIF file type box.", e);
                                    }
                                    if (c0301b != null) {
                                    }
                                    c0301b3 = new C0301b(bArr);
                                    ByteOrder byteOrderI = I(c0301b3);
                                    this.f22101m = byteOrderI;
                                    c0301b3.f22116c = byteOrderI;
                                    short s9 = c0301b3.readShort();
                                    if (s9 != 20306) {
                                        c0301b3.close();
                                    }
                                    if (!z4) {
                                    }
                                }
                            } catch (Exception e4) {
                                e = e4;
                                c0301b = null;
                            } catch (Throwable th2) {
                                th = th2;
                                r62 = 0;
                                if (r62 != 0) {
                                    r62.close();
                                }
                                throw th;
                            }
                            c0301b.close();
                            try {
                                c0301b3 = new C0301b(bArr);
                            } catch (Exception unused2) {
                                c0301b3 = null;
                            } catch (Throwable th3) {
                                th = th3;
                                c0301b2 = null;
                            }
                            try {
                                ByteOrder byteOrderI2 = I(c0301b3);
                                this.f22101m = byteOrderI2;
                                c0301b3.f22116c = byteOrderI2;
                                short s92 = c0301b3.readShort();
                                z4 = s92 != 20306 || s92 == 21330;
                                c0301b3.close();
                            } catch (Exception unused3) {
                                if (c0301b3 != null) {
                                    c0301b3.close();
                                }
                                z4 = false;
                            } catch (Throwable th4) {
                                th = th4;
                                c0301b2 = c0301b3;
                                if (c0301b2 != null) {
                                    c0301b2.close();
                                }
                                throw th;
                            }
                            if (!z4) {
                                return 7;
                            }
                            try {
                                c0301b5 = new C0301b(bArr);
                                try {
                                    ByteOrder byteOrderI3 = I(c0301b5);
                                    this.f22101m = byteOrderI3;
                                    c0301b5.f22116c = byteOrderI3;
                                    z7 = c0301b5.readShort() == 85;
                                    c0301b5.close();
                                } catch (Exception unused4) {
                                    if (c0301b5 != null) {
                                        c0301b5.close();
                                    }
                                    z7 = false;
                                } catch (Throwable th5) {
                                    th = th5;
                                    c0301b4 = c0301b5;
                                    if (c0301b4 != null) {
                                        c0301b4.close();
                                    }
                                    throw th;
                                }
                            } catch (Exception unused5) {
                                c0301b5 = null;
                            } catch (Throwable th6) {
                                th = th6;
                                c0301b4 = null;
                            }
                            if (z7) {
                                return 10;
                            }
                            int i12 = 0;
                            while (true) {
                                byte[] bArr5 = f22058K;
                                if (i12 >= bArr5.length) {
                                    z10 = true;
                                    break;
                                }
                                if (bArr[i12] != bArr5[i12]) {
                                    z10 = false;
                                    break;
                                }
                                i12++;
                            }
                            if (z10) {
                                return 13;
                            }
                            int i13 = 0;
                            while (true) {
                                byte[] bArr6 = f22061O;
                                if (i13 >= bArr6.length) {
                                    int i14 = 0;
                                    while (true) {
                                        byte[] bArr7 = f22062P;
                                        if (i14 >= bArr7.length) {
                                            z11 = true;
                                            break;
                                        }
                                        if (bArr[bArr6.length + i14 + 4] != bArr7[i14]) {
                                            break;
                                        }
                                        i14++;
                                    }
                                } else {
                                    if (bArr[i13] != bArr6[i13]) {
                                        break;
                                    }
                                    i13++;
                                }
                            }
                            z11 = false;
                            if (z11) {
                                return 14;
                            }
                            try {
                                C0301b c0301b8 = new C0301b(bArr);
                                try {
                                    ByteOrder byteOrderI4 = I(c0301b8);
                                    this.f22101m = byteOrderI4;
                                    c0301b8.f22116c = byteOrderI4;
                                    z12 = c0301b8.readShort() == 42;
                                    c0301b8.close();
                                } catch (Exception unused6) {
                                    c0301b7 = c0301b8;
                                    if (c0301b7 != null) {
                                        c0301b7.close();
                                    }
                                    z12 = false;
                                } catch (Throwable th7) {
                                    th = th7;
                                    c0301b6 = c0301b8;
                                    if (c0301b6 != null) {
                                        c0301b6.close();
                                    }
                                    throw th;
                                }
                            } catch (Exception unused7) {
                                c0301b7 = null;
                            } catch (Throwable th8) {
                                th = th8;
                                c0301b6 = null;
                            }
                            return z12 ? 5 : 0;
                        }
                    } catch (Throwable th9) {
                        th = th9;
                        r62 = r82;
                    }
                }
                return 9;
            }
            i10++;
        }
    }

    public final void n(f fVar) throws Throwable {
        int i10;
        int i11;
        q(fVar);
        HashMap<String, d>[] mapArr = this.f22094f;
        d dVar = mapArr[1].get(ExifInterface.TAG_MAKER_NOTE);
        if (dVar != null) {
            f fVar2 = new f(dVar.d);
            fVar2.f22116c = this.f22101m;
            byte[] bArr = f22056I;
            byte[] bArr2 = new byte[bArr.length];
            fVar2.readFully(bArr2);
            fVar2.b(0L);
            byte[] bArr3 = f22057J;
            byte[] bArr4 = new byte[bArr3.length];
            fVar2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                fVar2.b(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                fVar2.b(12L);
            }
            K(fVar2, 6);
            d dVar2 = mapArr[7].get(ExifInterface.TAG_ORF_PREVIEW_IMAGE_START);
            d dVar3 = mapArr[7].get(ExifInterface.TAG_ORF_PREVIEW_IMAGE_LENGTH);
            if (dVar2 != null && dVar3 != null) {
                mapArr[5].put(ExifInterface.TAG_JPEG_INTERCHANGE_FORMAT, dVar2);
                mapArr[5].put(ExifInterface.TAG_JPEG_INTERCHANGE_FORMAT_LENGTH, dVar3);
            }
            d dVar4 = mapArr[8].get(ExifInterface.TAG_ORF_ASPECT_FRAME);
            if (dVar4 != null) {
                int[] iArr = (int[]) dVar4.m(this.f22101m);
                if (iArr == null || iArr.length != 4) {
                    Log.w("ExifInterface", "Invalid aspect frame values. frame=" + Arrays.toString(iArr));
                    return;
                }
                int i12 = iArr[2];
                int i13 = iArr[0];
                if (i12 <= i13 || (i10 = iArr[3]) <= (i11 = iArr[1])) {
                    return;
                }
                int i14 = (i12 - i13) + 1;
                int i15 = (i10 - i11) + 1;
                if (i14 < i15) {
                    int i16 = i14 + i15;
                    i15 = i16 - i15;
                    i14 = i16 - i15;
                }
                d dVarH = d.h(i14, this.f22101m);
                d dVarH2 = d.h(i15, this.f22101m);
                mapArr[0].put(ExifInterface.TAG_IMAGE_WIDTH, dVarH);
                mapArr[0].put(ExifInterface.TAG_IMAGE_LENGTH, dVarH2);
            }
        }
    }

    public final void o(C0301b c0301b) throws Throwable {
        if (f22091z) {
            Log.d("ExifInterface", "getPngAttributes starting with: " + c0301b);
        }
        c0301b.f22116c = ByteOrder.BIG_ENDIAN;
        byte[] bArr = f22058K;
        c0301b.a(bArr.length);
        int length = bArr.length;
        while (true) {
            try {
                int i10 = c0301b.readInt();
                byte[] bArr2 = new byte[4];
                c0301b.readFully(bArr2);
                int i11 = length + 8;
                if (i11 == 16 && !Arrays.equals(bArr2, f22059M)) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appearas the first chunk");
                }
                if (Arrays.equals(bArr2, f22060N)) {
                    return;
                }
                if (Arrays.equals(bArr2, L)) {
                    byte[] bArr3 = new byte[i10];
                    c0301b.readFully(bArr3);
                    int i12 = c0301b.readInt();
                    CRC32 crc32 = new CRC32();
                    crc32.update(bArr2);
                    crc32.update(bArr3);
                    if (((int) crc32.getValue()) == i12) {
                        this.f22109u = i11;
                        J(bArr3, 0);
                        a0();
                        W(new C0301b(bArr3));
                        return;
                    }
                    throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + i12 + ", calculated CRC value: " + crc32.getValue());
                }
                int i13 = i10 + 4;
                c0301b.a(i13);
                length = i11 + i13;
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt PNG file.");
            }
        }
    }

    public final void p(C0301b c0301b) throws Throwable {
        boolean z4 = f22091z;
        if (z4) {
            Log.d("ExifInterface", "getRafAttributes starting with: " + c0301b);
        }
        c0301b.a(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        c0301b.readFully(bArr);
        c0301b.readFully(bArr2);
        c0301b.readFully(bArr3);
        int i10 = ByteBuffer.wrap(bArr).getInt();
        int i11 = ByteBuffer.wrap(bArr2).getInt();
        int i12 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i11];
        c0301b.a(i10 - c0301b.b);
        c0301b.readFully(bArr4);
        k(new C0301b(bArr4), i10, 5);
        c0301b.a(i12 - c0301b.b);
        c0301b.f22116c = ByteOrder.BIG_ENDIAN;
        int i13 = c0301b.readInt();
        if (z4) {
            H2.m(i13, "numberOfDirectoryEntry: ", "ExifInterface");
        }
        for (int i14 = 0; i14 < i13; i14++) {
            int unsignedShort = c0301b.readUnsignedShort();
            int unsignedShort2 = c0301b.readUnsignedShort();
            if (unsignedShort == f22076d0.f22121a) {
                short s9 = c0301b.readShort();
                short s10 = c0301b.readShort();
                d dVarH = d.h(s9, this.f22101m);
                d dVarH2 = d.h(s10, this.f22101m);
                HashMap<String, d>[] mapArr = this.f22094f;
                mapArr[0].put(ExifInterface.TAG_IMAGE_LENGTH, dVarH);
                mapArr[0].put(ExifInterface.TAG_IMAGE_WIDTH, dVarH2);
                if (z4) {
                    Log.d("ExifInterface", "Updated to length: " + ((int) s9) + ", width: " + ((int) s10));
                    return;
                }
                return;
            }
            c0301b.a(unsignedShort2);
        }
    }

    public final void q(f fVar) throws Throwable {
        G(fVar);
        K(fVar, 0);
        Z(fVar, 0);
        Z(fVar, 5);
        Z(fVar, 4);
        a0();
        if (this.d == 8) {
            HashMap<String, d>[] mapArr = this.f22094f;
            d dVar = mapArr[1].get(ExifInterface.TAG_MAKER_NOTE);
            if (dVar != null) {
                f fVar2 = new f(dVar.d);
                fVar2.f22116c = this.f22101m;
                fVar2.a(6);
                K(fVar2, 9);
                d dVar2 = mapArr[9].get(ExifInterface.TAG_COLOR_SPACE);
                if (dVar2 != null) {
                    mapArr[1].put(ExifInterface.TAG_COLOR_SPACE, dVar2);
                }
            }
        }
    }

    public final int r() {
        switch (g("Orientation", 1)) {
            case 3:
            case 4:
                return 180;
            case 5:
            case 8:
                return FUCameraConstants.FRONT_CAMERA_ORIENTATION;
            case 6:
            case 7:
                return 90;
            default:
                return 0;
        }
    }

    public final void s(f fVar) throws Throwable {
        if (f22091z) {
            Log.d("ExifInterface", "getRw2Attributes starting with: " + fVar);
        }
        q(fVar);
        HashMap<String, d>[] mapArr = this.f22094f;
        d dVar = mapArr[0].get(ExifInterface.TAG_RW2_JPG_FROM_RAW);
        if (dVar != null) {
            k(new C0301b(dVar.d), (int) dVar.f22120c, 5);
        }
        d dVar2 = mapArr[0].get(ExifInterface.TAG_RW2_ISO);
        d dVar3 = mapArr[1].get(ExifInterface.TAG_PHOTOGRAPHIC_SENSITIVITY);
        if (dVar2 == null || dVar3 != null) {
            return;
        }
        mapArr[1].put(ExifInterface.TAG_PHOTOGRAPHIC_SENSITIVITY, dVar2);
    }

    public final boolean t(f fVar) throws IOException {
        byte[] bArr = f22085m0;
        byte[] bArr2 = new byte[bArr.length];
        fVar.readFully(bArr2);
        if (!Arrays.equals(bArr2, bArr)) {
            Log.w("ExifInterface", "Given data is not EXIF-only.");
            return false;
        }
        byte[] bArrCopyOf = new byte[1024];
        int i10 = 0;
        while (true) {
            if (i10 == bArrCopyOf.length) {
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length * 2);
            }
            int i11 = fVar.f22115a.read(bArrCopyOf, i10, bArrCopyOf.length - i10);
            if (i11 == -1) {
                byte[] bArrCopyOf2 = Arrays.copyOf(bArrCopyOf, i10);
                this.f22109u = bArr.length;
                J(bArrCopyOf2, 0);
                return true;
            }
            i10 += i11;
            fVar.b += i11;
        }
    }

    @Nullable
    public final Bitmap u() throws Throwable {
        if (!this.f22102n) {
            return null;
        }
        if (this.f22107s == null) {
            this.f22107s = v();
        }
        int i10 = this.f22108t;
        if (i10 == 6 || i10 == 7) {
            return BitmapFactory.decodeByteArray(this.f22107s, 0, this.f22106r);
        }
        if (i10 == 1) {
            int length = this.f22107s.length / 3;
            int[] iArr = new int[length];
            for (int i11 = 0; i11 < length; i11++) {
                byte[] bArr = this.f22107s;
                int i12 = i11 * 3;
                iArr[i11] = (bArr[i12] << 16) + (bArr[i12 + 1] << 8) + bArr[i12 + 2];
            }
            HashMap<String, d>[] mapArr = this.f22094f;
            d dVar = mapArr[4].get(ExifInterface.TAG_THUMBNAIL_IMAGE_LENGTH);
            d dVar2 = mapArr[4].get(ExifInterface.TAG_THUMBNAIL_IMAGE_WIDTH);
            if (dVar != null && dVar2 != null) {
                return Bitmap.createBitmap(iArr, dVar2.k(this.f22101m), dVar.k(this.f22101m), Bitmap.Config.ARGB_8888);
            }
        }
        return null;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:37:0x0074 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:54:0x007e */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:55:0x000a */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0088  */
    /* JADX WARN: Type inference failed for: r1v1, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v6, types: [android.content.res.AssetManager$AssetInputStream, java.io.Closeable, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.io.Closeable, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v3 */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final byte[] v() throws Throwable {
        FileDescriptor fileDescriptor;
        ?? fileInputStream;
        ?? r22 = 0;
        r22 = 0;
        if (!this.f22102n) {
            return null;
        }
        ?? fileInputStream2 = this.f22107s;
        try {
            if (fileInputStream2 != 0) {
                return fileInputStream2;
            }
            try {
                fileInputStream2 = this.f22093c;
                if (fileInputStream2 != 0) {
                    try {
                        if (!fileInputStream2.markSupported()) {
                            Log.d("ExifInterface", "Cannot read thumbnail from inputstream without mark/reset support");
                            C2348c.b(fileInputStream2);
                            return null;
                        }
                        fileInputStream2.reset();
                        fileInputStream = fileInputStream2;
                        fileDescriptor = null;
                        fileInputStream2 = fileInputStream;
                    } catch (Exception e2) {
                        e = e2;
                        fileDescriptor = null;
                        Log.d("ExifInterface", "Encountered exception while getting thumbnail", e);
                        C2348c.b(fileInputStream2);
                        if (fileDescriptor != null) {
                        }
                        return null;
                    } catch (Throwable th2) {
                        th = th2;
                        fileDescriptor = null;
                    }
                } else if (this.f22092a != null) {
                    fileInputStream = new FileInputStream(this.f22092a);
                    fileDescriptor = null;
                    fileInputStream2 = fileInputStream;
                } else {
                    FileDescriptor fileDescriptorB = C2348c.a.b(this.b);
                    try {
                        C2348c.a.c(fileDescriptorB, 0L, OsConstants.SEEK_SET);
                        fileDescriptor = fileDescriptorB;
                        fileInputStream2 = new FileInputStream(fileDescriptorB);
                    } catch (Exception e4) {
                        e = e4;
                        fileDescriptor = fileDescriptorB;
                        fileInputStream2 = 0;
                        Log.d("ExifInterface", "Encountered exception while getting thumbnail", e);
                        C2348c.b(fileInputStream2);
                        if (fileDescriptor != null) {
                        }
                        return null;
                    } catch (Throwable th3) {
                        th = th3;
                        fileDescriptor = fileDescriptorB;
                    }
                }
                try {
                    C0301b c0301b = new C0301b((InputStream) fileInputStream2);
                    c0301b.a(this.f22105q + this.f22109u);
                    byte[] bArr = new byte[this.f22106r];
                    c0301b.readFully(bArr);
                    this.f22107s = bArr;
                    C2348c.b(fileInputStream2);
                    if (fileDescriptor != null) {
                        C2348c.a(fileDescriptor);
                    }
                    return bArr;
                } catch (Exception e7) {
                    e = e7;
                    Log.d("ExifInterface", "Encountered exception while getting thumbnail", e);
                    C2348c.b(fileInputStream2);
                    if (fileDescriptor != null) {
                        C2348c.a(fileDescriptor);
                    }
                    return null;
                }
            } catch (Exception e10) {
                e = e10;
                fileInputStream2 = 0;
                fileDescriptor = null;
            } catch (Throwable th4) {
                th = th4;
                fileDescriptor = null;
            }
        } catch (Throwable th5) {
            th = th5;
        }
        r22 = fileInputStream2;
        C2348c.b(r22);
        if (fileDescriptor != null) {
            C2348c.a(fileDescriptor);
        }
        throw th;
    }

    public final void w(C0301b c0301b) throws Throwable {
        if (f22091z) {
            Log.d("ExifInterface", "getWebpAttributes starting with: " + c0301b);
        }
        c0301b.f22116c = ByteOrder.LITTLE_ENDIAN;
        c0301b.a(f22061O.length);
        int i10 = c0301b.readInt() + 8;
        byte[] bArr = f22062P;
        c0301b.a(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                c0301b.readFully(bArr2);
                int i11 = c0301b.readInt();
                int i12 = length + 8;
                if (Arrays.equals(f22063Q, bArr2)) {
                    byte[] bArr3 = new byte[i11];
                    c0301b.readFully(bArr3);
                    this.f22109u = i12;
                    J(bArr3, 0);
                    W(new C0301b(bArr3));
                    return;
                }
                if (i11 % 2 == 1) {
                    i11++;
                }
                length = i12 + i11;
                if (length == i10) {
                    return;
                }
                if (length > i10) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                c0301b.a(i11);
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt WebP file.");
            }
        }
    }

    @Nullable
    public final C2735l x() {
        d dVar = this.f22094f[0].get("Xmp");
        if (dVar == null) {
            return null;
        }
        try {
            return C2663e.a(dVar.d);
        } catch (C2661c e2) {
            Log.d("ExifInterface", "XMP parse error: " + e2);
            return null;
        }
    }

    public final String y(String str) {
        i8.b bVar;
        String str2;
        HashMap map = k.f22718c;
        String str3 = null;
        if (((String) map.get(str)) == null || (bVar = (i8.b) this.f22096h.f22714a.get(j.class)) == null) {
            return null;
        }
        k kVar = ((j) bVar).f22717a;
        if (kVar != null && (str2 = (String) map.get(str)) != null) {
            str3 = (String) kVar.b.get(str2);
        }
        Log.d("ExifInterface", "getAttribute from XiaomiIdentifier: " + str + " " + str3);
        return str3;
    }

    @Nullable
    public final f8.e z() {
        d dVar = this.f22094f[1].get(ExifInterface.TAG_MAKER_NOTE);
        if (dVar != null && C2348c.f(dVar.d, "Xiaomi\u0000".getBytes())) {
            return new f8.e(dVar.d);
        }
        return null;
    }

    /* JADX INFO: renamed from: f8.b$c */
    public static class c extends FilterOutputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final OutputStream f22117a;
        public ByteOrder b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f22118c;

        public c(OutputStream outputStream, ByteOrder byteOrder) {
            super(outputStream);
            this.f22118c = 0;
            this.f22117a = outputStream;
            this.b = byteOrder;
        }

        public final void a(int i10) throws IOException {
            this.f22117a.write(i10);
            this.f22118c++;
        }

        public final void b(int i10) throws IOException {
            ByteOrder byteOrder = this.b;
            ByteOrder byteOrder2 = ByteOrder.LITTLE_ENDIAN;
            OutputStream outputStream = this.f22117a;
            if (byteOrder == byteOrder2) {
                outputStream.write(i10 & 255);
                outputStream.write((i10 >>> 8) & 255);
                outputStream.write((i10 >>> 16) & 255);
                outputStream.write((i10 >>> 24) & 255);
            } else if (byteOrder == ByteOrder.BIG_ENDIAN) {
                outputStream.write((i10 >>> 24) & 255);
                outputStream.write((i10 >>> 16) & 255);
                outputStream.write((i10 >>> 8) & 255);
                outputStream.write(i10 & 255);
            }
            this.f22118c += 4;
        }

        public final void c(short s9) throws IOException {
            ByteOrder byteOrder = this.b;
            ByteOrder byteOrder2 = ByteOrder.LITTLE_ENDIAN;
            OutputStream outputStream = this.f22117a;
            if (byteOrder == byteOrder2) {
                outputStream.write(s9 & 255);
                outputStream.write((s9 >>> 8) & 255);
            } else if (byteOrder == ByteOrder.BIG_ENDIAN) {
                outputStream.write((s9 >>> 8) & 255);
                outputStream.write(s9 & 255);
            }
            this.f22118c += 2;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public final void write(byte[] bArr) throws IOException {
            this.f22117a.write(bArr);
            this.f22118c += bArr.length;
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public final void write(byte[] bArr, int i10, int i11) throws IOException {
            this.f22117a.write(bArr, i10, i11);
            this.f22118c += i11;
        }
    }

    /* JADX INFO: renamed from: f8.b$f */
    public static class f extends C0301b {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public f(byte[] bArr) throws IOException {
            super(bArr);
            this.f22115a.mark(Integer.MAX_VALUE);
        }

        public final void b(long j10) throws IOException {
            int i10 = this.b;
            if (i10 > j10) {
                this.b = 0;
                this.f22115a.reset();
            } else {
                j10 -= (long) i10;
            }
            a((int) j10);
        }

        public f(InputStream inputStream) throws IOException {
            super(inputStream);
            if (inputStream.markSupported()) {
                this.f22115a.mark(Integer.MAX_VALUE);
                return;
            }
            throw new IllegalArgumentException("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
        }
    }

    /* JADX INFO: renamed from: f8.b$e */
    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f22121a;
        public final String b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f22122c;
        public final int d;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public e(String str, int i10, int i11) {
            this.b = str;
            this.f22121a = i10;
            this.f22122c = i11;
            this.d = -1;
        }

        public e(String str, int i10, int i11, int i12) {
            this.b = str;
            this.f22121a = i10;
            this.f22122c = i11;
            this.d = i12;
        }
    }

    public C2347b(@NonNull File file) throws Throwable {
        e[][] eVarArr = f22077e0;
        this.f22094f = new HashMap[eVarArr.length];
        Ue.a aVar = new Ue.a();
        this.f22095g = aVar;
        this.f22096h = new i(aVar);
        this.f22097i = null;
        this.f22098j = C2346a.b();
        this.f22099k = 0;
        this.f22100l = new HashSet(eVarArr.length);
        this.f22101m = ByteOrder.BIG_ENDIAN;
        C(file.getAbsolutePath());
    }

    public C2347b(@NonNull String str) throws Throwable {
        e[][] eVarArr = f22077e0;
        this.f22094f = new HashMap[eVarArr.length];
        Ue.a aVar = new Ue.a();
        this.f22095g = aVar;
        this.f22096h = new i(aVar);
        this.f22097i = null;
        this.f22098j = C2346a.b();
        this.f22099k = 0;
        this.f22100l = new HashSet(eVarArr.length);
        this.f22101m = ByteOrder.BIG_ENDIAN;
        if (str != null) {
            C(str);
            return;
        }
        throw new NullPointerException("filename cannot be null");
    }

    public C2347b(@NonNull FileDescriptor fileDescriptor) throws Throwable {
        e[][] eVarArr = f22077e0;
        this.f22094f = new HashMap[eVarArr.length];
        Ue.a aVar = new Ue.a();
        this.f22095g = aVar;
        this.f22096h = new i(aVar);
        FileInputStream fileInputStream = null;
        this.f22097i = null;
        this.f22098j = C2346a.b();
        boolean z4 = false;
        this.f22099k = 0;
        this.f22100l = new HashSet(eVarArr.length);
        this.f22101m = ByteOrder.BIG_ENDIAN;
        if (fileDescriptor != null) {
            this.f22093c = null;
            this.f22092a = null;
            if (D(fileDescriptor)) {
                this.b = fileDescriptor;
                try {
                    fileDescriptor = C2348c.a.b(fileDescriptor);
                    z4 = true;
                } catch (Exception e2) {
                    throw new IOException("Failed to duplicate file descriptor", e2);
                }
            } else {
                this.b = null;
            }
            try {
                FileInputStream fileInputStream2 = new FileInputStream(fileDescriptor);
                try {
                    F(fileInputStream2);
                    C2348c.b(fileInputStream2);
                    if (z4) {
                        C2348c.a(fileDescriptor);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream = fileInputStream2;
                    C2348c.b(fileInputStream);
                    if (z4) {
                        C2348c.a(fileDescriptor);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } else {
            throw new NullPointerException("fileDescriptor cannot be null");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C2347b(@NonNull InputStream inputStream) throws Throwable {
        e[][] eVarArr = f22077e0;
        this.f22094f = new HashMap[eVarArr.length];
        Ue.a aVar = new Ue.a();
        this.f22095g = aVar;
        this.f22096h = new i(aVar);
        this.f22097i = null;
        this.f22098j = C2346a.b();
        this.f22099k = 0;
        this.f22100l = new HashSet(eVarArr.length);
        this.f22101m = ByteOrder.BIG_ENDIAN;
        if (inputStream != null) {
            this.f22092a = null;
            this.e = false;
            if (inputStream instanceof AssetManager.AssetInputStream) {
                this.f22093c = (AssetManager.AssetInputStream) inputStream;
                this.b = null;
            } else if (inputStream instanceof FileInputStream) {
                FileInputStream fileInputStream = (FileInputStream) inputStream;
                if (D(fileInputStream.getFD())) {
                    this.f22093c = null;
                    this.b = fileInputStream.getFD();
                } else {
                    this.f22093c = null;
                    this.b = null;
                }
            }
            F(inputStream);
            return;
        }
        throw new NullPointerException("inputStream cannot be null");
    }
}
