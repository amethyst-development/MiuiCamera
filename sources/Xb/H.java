package Xb;

import A.S;
import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Trace;
import android.util.Base64;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import java.io.ByteArrayOutputStream;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.Objects;
import javax.crypto.Cipher;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"UnclosedTrace"})
public final class H {
    public static byte[] a(byte[] bArr) {
        byte[] byteArray = new byte[0];
        try {
            PublicKey publicKeyB = b();
            if (publicKeyB == null) {
                return byteArray;
            }
            Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
            cipher.init(1, publicKeyB);
            int length = bArr.length;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            int i10 = 0;
            int i11 = 0;
            while (true) {
                int i12 = length - i10;
                if (i12 <= 0) {
                    byteArray = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    return byteArray;
                }
                byte[] bArrDoFinal = i12 > 117 ? cipher.doFinal(bArr, i10, 117) : cipher.doFinal(bArr, i10, i12);
                byteArrayOutputStream.write(bArrDoFinal, 0, bArrDoFinal.length);
                i11++;
                i10 = i11 * 117;
            }
        } catch (Exception e) {
            Log.e("RsaUtil", S.h(e, new StringBuilder("encryptByPublicKey: ")), new Object[0]);
            return byteArray;
        }
    }

    public static PublicKey b() {
        try {
            return KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode("MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQDI9k5fmdE2SlFjyaRSkr3wh93Q\nXwL/5Lpc9Xll9NPtOXliyu0x4ZgmWeLv9IWXRV2Bkh3Rce2YkVZZ8hgJT9SKfhnL\nVHINpNwP4abHpIusZCTE387nN+nNYjzdkqXPKo6KPDxKdQadp+PqFKjdjPkIL2xV\n6jhxOpf6TQsCAWfBuwIDAQAB".getBytes(), 0)));
        } catch (NoSuchAlgorithmException | InvalidKeySpecException e) {
            Log.e("RsaUtil", "getPublicKey: " + e.getMessage(), new Object[0]);
            return null;
        }
    }

    public static void c(Matrix matrix, Rect rect, float f10) {
        matrix.postScale(f10, f10);
        matrix.preTranslate((-rect.width()) / 2.0f, (-rect.height()) / 2.0f);
    }

    public static void d(Matrix matrix, Rect rect, Rect rect2) {
        float fE = e(rect, rect2);
        matrix.postScale(fE, fE);
        matrix.preTranslate(-rect2.centerX(), -rect2.centerY());
    }

    public static float e(Rect rect, Rect rect2) {
        Objects.requireNonNull(rect, "activeArraySize must be non null");
        Objects.requireNonNull(rect2, "cropRegion must be non null");
        float fMin = Math.min((rect.width() * 1.0f) / rect2.width(), (rect.height() * 1.0f) / rect2.height());
        LogC.v("CameraCoordinateUtil", "toZoomRatio(): activeArraySize = " + rect + ", crop region = " + rect2, new Object[0]);
        return fMin;
    }

    public static final Object f(String str, InterfaceC2906a interfaceC2906a) {
        try {
            Trace.beginSection("Capture.".concat(str));
            return interfaceC2906a.invoke();
        } finally {
            Trace.endSection();
        }
    }
}
