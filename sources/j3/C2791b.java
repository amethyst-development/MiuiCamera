package j3;

import A.W;
import A.W3;
import Xb.t;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.MediaMetadataRetriever;
import android.os.ParcelFileDescriptor;
import android.util.Size;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jcodec.MCoverBox;
import com.android.camera.log.Log;
import com.faceunity.toolbox.media.FUMediaConstants;
import d6.I;
import java.io.File;
import oj.g;
import org.jcodec.containers.mp4.boxes.NodeBox;
import org.jcodec.containers.mp4.boxes.UdtaBox;

/* JADX INFO: renamed from: j3.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2791b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f22936a = I.f20806j0.b();
    public static final String b = I.f20810k0.b();

    /* JADX INFO: renamed from: j3.b$a */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f22937a;
        public final byte[] b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f22938c;

        public a(String str, String str2, byte[] bArr) {
            this.f22937a = str;
            this.b = bArr;
            this.f22938c = str2;
        }

        @JacocoForceIgnore
        public final String toString() {
            StringBuilder sb2 = new StringBuilder("VideoTag{key='");
            sb2.append(this.f22937a);
            sb2.append("', boxType='");
            return W.h(sb2, this.f22938c, "'}");
        }
    }

    public static void a(MediaMetadataRetriever mediaMetadataRetriever, ParcelFileDescriptor parcelFileDescriptor, String str, Size size, Bitmap[] bitmapArr) {
        if (size == null) {
            return;
        }
        if (size.getHeight() * size.getWidth() > 2073600) {
            size = new Size(1920, 1080);
        }
        if (parcelFileDescriptor != null) {
            bitmapArr[0] = W3.f(mediaMetadataRetriever, null, parcelFileDescriptor.getFileDescriptor(), null, null, size.getWidth(), size.getHeight());
        } else {
            bitmapArr[0] = W3.f(mediaMetadataRetriever, str, null, null, null, size.getWidth(), size.getHeight());
        }
    }

    public static byte[] b(int i10) {
        return new byte[]{(byte) (i10 & 255), (byte) ((i10 & 65280) >> 8)};
    }

    public static UdtaBox c(File file) throws Throwable {
        Throwable th2;
        mj.a aVarF;
        UdtaBox udtaBox = null;
        try {
            aVarF = mj.b.f(file);
            try {
                g.a aVarA = g.a("moov", aVarF, 0L, aVarF.f26658a.size());
                if (aVarA != null) {
                    org.jcodec.containers.mp4.boxes.b bVar = aVarA.b;
                    long jC = bVar.c();
                    g.a aVarA2 = g.a(UdtaBox.fourcc(), aVarF, aVarA.f27267a + jC, bVar.b - jC);
                    if (aVarA2 != null) {
                        udtaBox = (UdtaBox) aVarA2.a(aVarF);
                    }
                }
                aVarF.close();
                return udtaBox;
            } catch (Throwable th3) {
                th2 = th3;
                if (aVarF != null) {
                    aVarF.close();
                }
                throw th2;
            }
        } catch (Throwable th4) {
            th2 = th4;
            aVarF = null;
        }
    }

    public static Bitmap d(String str) {
        String strN = t.n(str, FUMediaConstants.VIDEO_FORMAT_MP4);
        Log.v("MP4UtilEx", "readCover E， path " + str + ", validPath " + strN);
        Bitmap bitmapDecodeByteArray = null;
        if (strN == null) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            MCoverBox mCoverBox = (MCoverBox) NodeBox.findFirstPath(c(new File(strN)), MCoverBox.class, new String[]{MCoverBox.fourcc()});
            if (mCoverBox != null) {
                bitmapDecodeByteArray = BitmapFactory.decodeByteArray(mCoverBox.getData(), 0, mCoverBox.getData().length);
            }
        } catch (Exception e) {
            Log.w("MP4UtilEx", e);
        }
        Log.v("MP4UtilEx", "readCover X , duration = " + (System.currentTimeMillis() - jCurrentTimeMillis));
        return bitmapDecodeByteArray;
    }
}
