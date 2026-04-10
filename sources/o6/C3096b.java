package o6;

import A.Q;
import android.text.TextUtils;
import com.android.camera.log.Log;
import h.C2661c;
import i.C2735l;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Paths;
import l6.InterfaceC2893f;
import p6.C3140b;
import p6.C3141c;
import p6.InterfaceC3139a;

/* JADX INFO: renamed from: o6.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3096b extends Cc.b {
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f27147c;
    public long d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public InterfaceC2893f f27146a = null;
    public boolean e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f27148f = "empty";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f27149g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public InterfaceC3139a f27150h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C3096b f27151i = null;

    /* JADX INFO: renamed from: o6.b$a */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f27152a;
        public final int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f27153c;

        public a(int i10, int i11, Long l8) {
            this.f27152a = i10;
            this.b = i11;
            if (l8 == null) {
                this.f27153c = i11 / 2;
            } else {
                this.f27153c = l8.longValue();
            }
        }

        public final String toString() {
            return "LivePhotoData{videoLength=" + this.b + ", timestamp=" + this.f27153c + '}';
        }
    }

    public final void d(C2735l c2735l) throws C2661c {
        a aVarE;
        Integer numG;
        Integer numG2;
        a aVar = null;
        try {
            aVarE = new C3141c().e(c2735l);
        } catch (Exception unused) {
            aVarE = null;
        }
        if (aVarE != null) {
            try {
                Log.d("MiCameraProp", "get LivePhotoInfo by Mition", new Object[0]);
            } catch (Exception unused2) {
                Log.d("MiCameraProp", "get LivePhotoInfo by Mition Error, try Micro", new Object[0]);
                try {
                    numG = c2735l.g("MicroVideo");
                    if (numG != null) {
                        aVar = new a(0, numG2.intValue(), (Long) c2735l.k(3, "http://ns.google.com/photos/1.0/camera/", "MicroVideoPresentationTimestampUs"));
                    }
                } catch (Exception unused3) {
                }
                try {
                    Log.d("MiCameraProp", "get LivePhotoInfo by Micro", new Object[0]);
                    aVarE = aVar;
                } catch (Exception unused4) {
                    aVarE = aVar;
                    Log.e("MiCameraProp", "get LivePhotoInfo by Mition & Micro Error", new Object[0]);
                }
            }
        } else {
            numG = c2735l.g("MicroVideo");
            if (numG != null && numG.intValue() == 1 && (numG2 = c2735l.g("MicroVideoOffset")) != null) {
                aVar = new a(0, numG2.intValue(), (Long) c2735l.k(3, "http://ns.google.com/photos/1.0/camera/", "MicroVideoPresentationTimestampUs"));
            }
            Log.d("MiCameraProp", "get LivePhotoInfo by Micro", new Object[0]);
            aVarE = aVar;
        }
        if (aVarE == null) {
            return;
        }
        int i10 = aVarE.b;
        this.f27147c = i10;
        long j10 = aVarE.f27153c;
        this.d = j10;
        int i11 = aVarE.f27152a;
        if (i11 == 1) {
            this.f27150h = new C3141c(this.d, this.f27147c);
        } else if (i11 == 0) {
            this.f27150h = new C3140b(j10, i10);
        }
        InterfaceC2893f interfaceC2893f = this.f27146a;
        if (interfaceC2893f != null) {
            C3096b c3096b = new C3096b();
            this.f27151i = c3096b;
            c3096b.f27147c = this.f27147c;
            c3096b.d = this.d;
            c3096b.f27146a = interfaceC2893f;
            this.e = true;
        }
    }

    public final void e() {
        String str = this.b;
        if (str == null || this.f27148f.equals(str) || !this.f27149g || str == null || new File(str).delete()) {
            return;
        }
        Log.w("FileUtil", "Failed to delete file: ".concat(str), new Object[0]);
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE, MOVE_EXCEPTION, INVOKE, MOVE_EXCEPTION] complete} */
    public final void f(ByteArrayOutputStream byteArrayOutputStream) throws IOException {
        InterfaceC2893f interfaceC2893f;
        if (this.e) {
            String str = this.b;
            if (!TextUtils.isEmpty(str)) {
                try {
                    BufferedInputStream bufferedInputStream = new BufferedInputStream(Files.newInputStream(Paths.get(str, new String[0]), new OpenOption[0]));
                    try {
                        int iAvailable = bufferedInputStream.available();
                        byte[] bArr = new byte[4096];
                        while (iAvailable > 0) {
                            int i10 = bufferedInputStream.read(bArr, 0, Math.min(iAvailable, 4096));
                            if (i10 < 0) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr, 0, i10);
                            iAvailable -= i10;
                        }
                        bufferedInputStream.close();
                        return;
                    } finally {
                    }
                } catch (IOException e) {
                    Log.d("MiCameraProp", "composeLiveShotPicture(): failed to load the mp4 file content into memory: " + e, new Object[0]);
                    throw e;
                }
            }
        }
        C3096b c3096b = this.f27151i;
        if (c3096b == null || (interfaceC2893f = c3096b.f27146a) == null) {
            return;
        }
        interfaceC2893f.a(c3096b, byteArrayOutputStream);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("LiveShotProp{videoPath='");
        sb2.append(this.b);
        sb2.append("', videoLength=");
        sb2.append(this.f27147c);
        sb2.append(", timestamp=");
        sb2.append(this.d);
        sb2.append(", isValid=");
        sb2.append(this.e);
        sb2.append(", emptyPath='");
        sb2.append(this.f27148f);
        sb2.append("', needDeleteFile=");
        return Q.g(sb2, this.f27149g, '}');
    }
}
