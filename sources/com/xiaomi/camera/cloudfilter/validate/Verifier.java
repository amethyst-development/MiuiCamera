package com.xiaomi.camera.cloudfilter.validate;

import A3.C0671c2;
import com.android.camera.log.Log;
import com.xiaomi.onetrack.g.a;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000 \u00132\u00020\u0001:\u0003\u0011\u0012\u0013B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0005H\u0002J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"Lcom/xiaomi/camera/cloudfilter/validate/Verifier;", "", "mAlgorithm", "", "mHash", "", "<init>", "(Ljava/lang/String;[B)V", "verify", "", a.e, "file", "Ljava/io/File;", "instance", "Ljava/security/MessageDigest;", "getInstance", "()Ljava/security/MessageDigest;", "Md5", "Sha1", "Companion", "cloud-filter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class Verifier {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "Verifier";
    private final String mAlgorithm;
    private final byte[] mHash;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0002J\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/xiaomi/camera/cloudfilter/validate/Verifier$Companion;", "", "<init>", "()V", "TAG", "", "decode", "", "hex", "hexCount", "", a.e, "file", "Ljava/io/File;", "method", "cloud-filter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:1) call: com.xiaomi.camera.cloudfilter.validate.Verifier.Companion.<init>():void type: THIS */
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final byte[] decode(String hex, int hexCount) {
            if (hex.length() != hexCount) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            byte[] bArr = new byte[hex.length() / 2];
            int length = hex.length();
            for (int i10 = 0; i10 < length; i10++) {
                char cCharAt = hex.charAt(i10);
                C0671c2.d(16);
                int iDigit = Character.digit((int) cCharAt, 16);
                Integer numValueOf = Integer.valueOf(iDigit);
                if (iDigit < 0) {
                    numValueOf = null;
                }
                int iIntValue = numValueOf != null ? numValueOf.intValue() : -1;
                if (iIntValue == -1) {
                    throw new IllegalArgumentException(hex.concat(" is not a hex string").toString());
                }
                int i11 = i10 / 2;
                bArr[i11] = (byte) (((byte) (iIntValue << (i10 % 2 == 0 ? 4 : 0))) | bArr[i11]);
            }
            return bArr;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Can't wrap try/catch for region: R(9:0|2|(4:31|3|4|(2:33|5))|(3:6|(1:8)(1:36)|25)|11|29|12|25|(2:(0)|(1:35))) */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x0028, code lost:
        
            r5 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0029, code lost:
        
            com.android.camera.log.Log.e(com.xiaomi.camera.cloudfilter.validate.Verifier.TAG, r5.getMessage(), new java.lang.Object[0]);
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final byte[] hash(File file, String method) {
            MessageDigest messageDigest;
            FileInputStream fileInputStream;
            byte[] bArr;
            byte[] bArrDigest = null;
            try {
                messageDigest = MessageDigest.getInstance(method);
                l.c(messageDigest);
                fileInputStream = new FileInputStream(file);
                try {
                    try {
                        bArr = new byte[4096];
                    } catch (IOException e) {
                        Log.e(Verifier.TAG, e.getMessage(), new Object[0]);
                    }
                } catch (IOException unused) {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    try {
                        fileInputStream.close();
                    } catch (IOException e2) {
                        Log.e(Verifier.TAG, e2.getMessage(), new Object[0]);
                    }
                    throw th2;
                }
            } catch (FileNotFoundException | NoSuchAlgorithmException unused2) {
            }
            while (true) {
                int i10 = fileInputStream.read(bArr);
                if (i10 <= 0) {
                    break;
                }
                messageDigest.update(bArr, 0, i10);
                return bArrDigest;
            }
            bArrDigest = messageDigest.digest();
            fileInputStream.close();
            return bArrDigest;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0013\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\b¨\u0006\n"}, d2 = {"Lcom/xiaomi/camera/cloudfilter/validate/Verifier$Md5;", "Lcom/xiaomi/camera/cloudfilter/validate/Verifier;", "rawMd5", "", "<init>", "([B)V", "hex", "", "(Ljava/lang/String;)V", "Companion", "cloud-filter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Md5 extends Verifier {
        private static final String ALGORITHM = "MD5";

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public Md5(byte[] bArr) {
            super(ALGORITHM, bArr);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Md5(String hex) {
            super(ALGORITHM, Verifier.INSTANCE.decode(hex, 32));
            l.f(hex, "hex");
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0013\b\u0010\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\b¨\u0006\n"}, d2 = {"Lcom/xiaomi/camera/cloudfilter/validate/Verifier$Sha1;", "Lcom/xiaomi/camera/cloudfilter/validate/Verifier;", "hex", "", "<init>", "(Ljava/lang/String;)V", "rawSha1", "", "([B)V", "Companion", "cloud-filter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Sha1 extends Verifier {
        private static final String ALGORITHM = "SHA-1";

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Sha1(String hex) {
            super(ALGORITHM, Verifier.INSTANCE.decode(hex, 40));
            l.f(hex, "hex");
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public Sha1(byte[] bArr) {
            super(ALGORITHM, bArr);
        }
    }

    public Verifier(String mAlgorithm, byte[] bArr) {
        l.f(mAlgorithm, "mAlgorithm");
        this.mAlgorithm = mAlgorithm;
        this.mHash = bArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean verify(byte[] hash) {
        return Arrays.equals(hash, this.mHash);
    }

    public final MessageDigest getInstance() {
        try {
            return MessageDigest.getInstance(this.mAlgorithm);
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final boolean verify(File file) {
        l.f(file, "file");
        return verify(INSTANCE.hash(file, this.mAlgorithm));
    }
}
