package O8;

import A.C0542c0;
import A.M;
import A.P;
import A3.H2;
import android.util.Pair;
import com.arcsoft.camera.wideselfie.ArcWideSelfieDef;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.security.DigestException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ByteBuffer f6165a;

    public d(ByteBuffer byteBuffer) {
        this.f6165a = byteBuffer.slice();
    }

    public static int b(int i10, int i11) {
        int iJ = j(i10);
        int iJ2 = j(i11);
        if (iJ == 1) {
            if (iJ2 == 1) {
                return 0;
            }
            if (iJ2 == 2) {
                return -1;
            }
            throw new IllegalArgumentException(C0542c0.i(37, "Unknown digestAlgorithm2: ", iJ2));
        }
        if (iJ != 2) {
            throw new IllegalArgumentException(C0542c0.i(37, "Unknown digestAlgorithm1: ", iJ));
        }
        if (iJ2 == 1) {
            return 1;
        }
        if (iJ2 == 2) {
            return 0;
        }
        throw new IllegalArgumentException(C0542c0.i(37, "Unknown digestAlgorithm2: ", iJ2));
    }

    public static Pair<ByteBuffer, Long> c(RandomAccessFile randomAccessFile, int i10) throws IOException {
        int i11;
        if (i10 < 0 || i10 > 65535) {
            throw new IllegalArgumentException(C0542c0.i(27, "maxCommentSize: ", i10));
        }
        long length = randomAccessFile.length();
        if (length < 22) {
            return null;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(((int) Math.min(i10, length - 22)) + 22);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        long jCapacity = length - ((long) byteBufferAllocate.capacity());
        randomAccessFile.seek(jCapacity);
        randomAccessFile.readFully(byteBufferAllocate.array(), byteBufferAllocate.arrayOffset(), byteBufferAllocate.capacity());
        e(byteBufferAllocate);
        int iCapacity = byteBufferAllocate.capacity();
        if (iCapacity >= 22) {
            int i12 = iCapacity - 22;
            int iMin = Math.min(i12, 65535);
            for (int i13 = 0; i13 < iMin; i13++) {
                i11 = i12 - i13;
                if (byteBufferAllocate.getInt(i11) == 101010256 && (byteBufferAllocate.getShort(i11 + 20) & 65535) == i13) {
                    break;
                }
            }
            i11 = -1;
        } else {
            i11 = -1;
        }
        if (i11 == -1) {
            return null;
        }
        byteBufferAllocate.position(i11);
        ByteBuffer byteBufferSlice = byteBufferAllocate.slice();
        byteBufferSlice.order(ByteOrder.LITTLE_ENDIAN);
        return Pair.create(byteBufferSlice, Long.valueOf(jCapacity + ((long) i11)));
    }

    public static void d(int i10, byte[] bArr) {
        bArr[1] = (byte) i10;
        bArr[2] = (byte) (i10 >>> 8);
        bArr[3] = (byte) (i10 >>> 16);
        bArr[4] = (byte) (i10 >>> 24);
    }

    public static void e(ByteBuffer byteBuffer) {
        if (byteBuffer.order() != ByteOrder.LITTLE_ENDIAN) {
            throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
        }
    }

    public static void f(HashMap map, FileChannel fileChannel, long j10, long j11, long j12, ByteBuffer byteBuffer) {
        if (map.isEmpty()) {
            throw new SecurityException("No digests provided");
        }
        b bVar = new b(fileChannel, 0L, j10);
        b bVar2 = new b(fileChannel, j11, j12 - j11);
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        byteBufferDuplicate.order(ByteOrder.LITTLE_ENDIAN);
        e(byteBufferDuplicate);
        int iPosition = byteBufferDuplicate.position() + 16;
        if (j10 < 0 || j10 > 4294967295L) {
            StringBuilder sb2 = new StringBuilder(47);
            sb2.append("uint32 value of out range: ");
            sb2.append(j10);
            throw new IllegalArgumentException(sb2.toString());
        }
        byteBufferDuplicate.putInt(byteBufferDuplicate.position() + iPosition, (int) j10);
        d dVar = new d(byteBufferDuplicate);
        int size = map.size();
        int[] iArr = new int[size];
        Iterator it = map.keySet().iterator();
        int i10 = 0;
        while (it.hasNext()) {
            iArr[i10] = ((Integer) it.next()).intValue();
            i10++;
        }
        try {
            byte[][] bArrH = h(iArr, new a[]{bVar, bVar2, dVar});
            for (int i11 = 0; i11 < size; i11++) {
                int i12 = iArr[i11];
                if (!MessageDigest.isEqual((byte[]) map.get(Integer.valueOf(i12)), bArrH[i11])) {
                    throw new SecurityException(m(i12).concat(" digest of contents did not verify"));
                }
            }
        } catch (DigestException e) {
            throw new SecurityException("Failed to compute digest(s) of contents", e);
        }
    }

    public static X509Certificate[] g(ByteBuffer byteBuffer, HashMap map, CertificateFactory certificateFactory) throws IOException {
        String str;
        Pair pairCreate;
        ByteBuffer byteBufferK = k(byteBuffer);
        ByteBuffer byteBufferK2 = k(byteBuffer);
        byte[] bArrN = n(byteBuffer);
        ArrayList arrayList = new ArrayList();
        byte[] bArrN2 = null;
        int i10 = 0;
        int i11 = -1;
        byte[] bArrN3 = null;
        while (byteBufferK2.hasRemaining()) {
            i10++;
            try {
                ByteBuffer byteBufferK3 = k(byteBufferK2);
                if (byteBufferK3.remaining() < 8) {
                    throw new SecurityException("Signature record too short");
                }
                int i12 = byteBufferK3.getInt();
                arrayList.add(Integer.valueOf(i12));
                if (i12 != 513 && i12 != 514 && i12 != 769) {
                    switch (i12) {
                        case 257:
                        case 258:
                        case ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB16_B4G4R4 /* 259 */:
                        case ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB16_B5G5R5T /* 260 */:
                            break;
                        default:
                            continue;
                    }
                }
                if (i11 == -1 || b(i12, i11) > 0) {
                    bArrN3 = n(byteBufferK3);
                    i11 = i12;
                }
            } catch (IOException | BufferUnderflowException e) {
                throw new SecurityException(C0542c0.i(45, "Failed to parse signature record #", i10), e);
            }
        }
        if (i11 == -1) {
            if (i10 == 0) {
                throw new SecurityException("No signatures found");
            }
            throw new SecurityException("No supported signatures found");
        }
        if (i11 == 513 || i11 == 514) {
            str = "EC";
        } else if (i11 != 769) {
            switch (i11) {
                case 257:
                case 258:
                case ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB16_B4G4R4 /* 259 */:
                case ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB16_B5G5R5T /* 260 */:
                    str = "RSA";
                    break;
                default:
                    String strValueOf = String.valueOf(Long.toHexString(i11));
                    throw new IllegalArgumentException(strValueOf.length() != 0 ? "Unknown signature algorithm: 0x".concat(strValueOf) : new String("Unknown signature algorithm: 0x"));
            }
        } else {
            str = "DSA";
        }
        if (i11 == 513) {
            pairCreate = Pair.create("SHA256withECDSA", null);
        } else if (i11 == 514) {
            pairCreate = Pair.create("SHA512withECDSA", null);
        } else if (i11 != 769) {
            switch (i11) {
                case 257:
                    pairCreate = Pair.create("SHA256withRSA/PSS", new PSSParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, 32, 1));
                    break;
                case 258:
                    pairCreate = Pair.create("SHA512withRSA/PSS", new PSSParameterSpec("SHA-512", "MGF1", MGF1ParameterSpec.SHA512, 64, 1));
                    break;
                case ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB16_B4G4R4 /* 259 */:
                    pairCreate = Pair.create("SHA256withRSA", null);
                    break;
                case ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB16_B5G5R5T /* 260 */:
                    pairCreate = Pair.create("SHA512withRSA", null);
                    break;
                default:
                    String strValueOf2 = String.valueOf(Long.toHexString(i11));
                    throw new IllegalArgumentException(strValueOf2.length() != 0 ? "Unknown signature algorithm: 0x".concat(strValueOf2) : new String("Unknown signature algorithm: 0x"));
            }
        } else {
            pairCreate = Pair.create("SHA256withDSA", null);
        }
        String str2 = (String) pairCreate.first;
        AlgorithmParameterSpec algorithmParameterSpec = (AlgorithmParameterSpec) pairCreate.second;
        try {
            PublicKey publicKeyGeneratePublic = KeyFactory.getInstance(str).generatePublic(new X509EncodedKeySpec(bArrN));
            Signature signature = Signature.getInstance(str2);
            signature.initVerify(publicKeyGeneratePublic);
            if (algorithmParameterSpec != null) {
                signature.setParameter(algorithmParameterSpec);
            }
            signature.update(byteBufferK);
            if (!signature.verify(bArrN3)) {
                throw new SecurityException(String.valueOf(str2).concat(" signature did not verify"));
            }
            byteBufferK.clear();
            ByteBuffer byteBufferK4 = k(byteBufferK);
            ArrayList arrayList2 = new ArrayList();
            int i13 = 0;
            while (byteBufferK4.hasRemaining()) {
                i13++;
                try {
                    ByteBuffer byteBufferK5 = k(byteBufferK4);
                    if (byteBufferK5.remaining() < 8) {
                        throw new IOException("Record too short");
                    }
                    int i14 = byteBufferK5.getInt();
                    arrayList2.add(Integer.valueOf(i14));
                    if (i14 == i11) {
                        bArrN2 = n(byteBufferK5);
                    }
                } catch (IOException | BufferUnderflowException e2) {
                    throw new IOException(C0542c0.i(42, "Failed to parse digest record #", i13), e2);
                }
            }
            if (!arrayList.equals(arrayList2)) {
                throw new SecurityException("Signature algorithms don't match between digests and signatures records");
            }
            int iJ = j(i11);
            byte[] bArr = (byte[]) map.put(Integer.valueOf(iJ), bArrN2);
            if (bArr != null && !MessageDigest.isEqual(bArr, bArrN2)) {
                throw new SecurityException(m(iJ).concat(" contents digest does not match the digest specified by a preceding signer"));
            }
            ByteBuffer byteBufferK6 = k(byteBufferK);
            ArrayList arrayList3 = new ArrayList();
            int i15 = 0;
            while (byteBufferK6.hasRemaining()) {
                i15++;
                byte[] bArrN4 = n(byteBufferK6);
                try {
                    arrayList3.add(new e((X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(bArrN4)), bArrN4));
                } catch (CertificateException e4) {
                    throw new SecurityException(C0542c0.i(41, "Failed to decode certificate #", i15), e4);
                }
            }
            if (arrayList3.isEmpty()) {
                throw new SecurityException("No certificates listed");
            }
            if (Arrays.equals(bArrN, ((X509Certificate) arrayList3.get(0)).getPublicKey().getEncoded())) {
                return (X509Certificate[]) arrayList3.toArray(new X509Certificate[arrayList3.size()]);
            }
            throw new SecurityException("Public key mismatch between certificate and signature record");
        } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | SignatureException | InvalidKeySpecException e7) {
            throw new SecurityException(P.f(new StringBuilder(H2.c(27, str2)), "Failed to verify ", str2, " signature"), e7);
        }
    }

    public static byte[][] h(int[] iArr, a[] aVarArr) throws DigestException {
        String str;
        a[] aVarArr2 = aVarArr;
        long j10 = 0;
        int i10 = 0;
        long jA = 0;
        for (a aVar : aVarArr2) {
            jA += (aVar.a() + 1048575) / 1048576;
        }
        if (jA >= 2097151) {
            StringBuilder sb2 = new StringBuilder(37);
            sb2.append("Too many chunks: ");
            sb2.append(jA);
            throw new DigestException(sb2.toString());
        }
        int i11 = (int) jA;
        byte[][] bArr = new byte[iArr.length][];
        for (int i12 = 0; i12 < iArr.length; i12++) {
            byte[] bArr2 = new byte[(o(iArr[i12]) * i11) + 5];
            bArr2[0] = 90;
            d(i11, bArr2);
            bArr[i12] = bArr2;
        }
        byte[] bArr3 = new byte[5];
        bArr3[0] = -91;
        int length = iArr.length;
        MessageDigest[] messageDigestArr = new MessageDigest[length];
        int i13 = 0;
        while (true) {
            str = " digest not supported";
            if (i13 >= iArr.length) {
                break;
            }
            String strM = m(iArr[i13]);
            try {
                messageDigestArr[i13] = MessageDigest.getInstance(strM);
                i13++;
            } catch (NoSuchAlgorithmException e) {
                throw new RuntimeException(strM.concat(" digest not supported"), e);
            }
        }
        int length2 = aVarArr2.length;
        int i14 = 0;
        int i15 = 0;
        while (i14 < length2) {
            a aVar2 = aVarArr2[i14];
            int i16 = length2;
            int i17 = i14;
            long jA2 = aVar2.a();
            long j11 = j10;
            while (jA2 > j10) {
                String str2 = str;
                int i18 = i15;
                int iMin = (int) Math.min(jA2, 1048576L);
                d(iMin, bArr3);
                for (int i19 = 0; i19 < length; i19++) {
                    messageDigestArr[i19].update(bArr3);
                }
                try {
                    aVar2.a(messageDigestArr, j11, iMin);
                    int i20 = 0;
                    while (i20 < iArr.length) {
                        int i21 = iArr[i20];
                        byte[] bArr4 = bArr[i20];
                        int iO = o(i21);
                        MessageDigest messageDigest = messageDigestArr[i20];
                        byte[] bArr5 = bArr3;
                        int iDigest = messageDigest.digest(bArr4, (i18 * iO) + 5, iO);
                        if (iDigest != iO) {
                            String algorithm = messageDigest.getAlgorithm();
                            StringBuilder sb3 = new StringBuilder(H2.c(46, algorithm));
                            sb3.append("Unexpected output size of ");
                            sb3.append(algorithm);
                            sb3.append(" digest: ");
                            sb3.append(iDigest);
                            throw new RuntimeException(sb3.toString());
                        }
                        i20++;
                        bArr3 = bArr5;
                    }
                    long j12 = iMin;
                    j11 += j12;
                    jA2 -= j12;
                    i15 = i18 + 1;
                    str = str2;
                    bArr3 = bArr3;
                    j10 = 0;
                } catch (IOException e2) {
                    StringBuilder sb4 = new StringBuilder(59);
                    sb4.append("Failed to digest chunk #");
                    sb4.append(i18);
                    sb4.append(" of section #");
                    sb4.append(i10);
                    throw new DigestException(sb4.toString(), e2);
                }
            }
            i10++;
            i14 = i17 + 1;
            aVarArr2 = aVarArr;
            length2 = i16;
            j10 = 0;
        }
        String str3 = str;
        byte[][] bArr6 = new byte[iArr.length][];
        for (int i22 = 0; i22 < iArr.length; i22++) {
            int i23 = iArr[i22];
            byte[] bArr7 = bArr[i22];
            String strM2 = m(i23);
            try {
                bArr6[i22] = MessageDigest.getInstance(strM2).digest(bArr7);
            } catch (NoSuchAlgorithmException e4) {
                throw new RuntimeException(strM2.concat(str3), e4);
            }
        }
        return bArr6;
    }

    public static X509Certificate[][] i(RandomAccessFile randomAccessFile) throws IOException, c {
        Pair<ByteBuffer, Long> pairC;
        int i10 = 0;
        if (randomAccessFile.length() < 22) {
            pairC = null;
        } else {
            pairC = c(randomAccessFile, 0);
            if (pairC == null) {
                pairC = c(randomAccessFile, 65535);
            }
        }
        if (pairC == null) {
            long length = randomAccessFile.length();
            StringBuilder sb2 = new StringBuilder(102);
            sb2.append("Not an APK file: ZIP End of Central Directory record not found in file with ");
            sb2.append(length);
            sb2.append(" bytes");
            throw new c(sb2.toString());
        }
        ByteBuffer byteBuffer = (ByteBuffer) pairC.first;
        long jLongValue = ((Long) pairC.second).longValue();
        long j10 = jLongValue - 20;
        if (j10 >= 0) {
            randomAccessFile.seek(j10);
            if (randomAccessFile.readInt() == 1347094023) {
                throw new c("ZIP64 APK not supported");
            }
        }
        e(byteBuffer);
        long j11 = ((long) byteBuffer.getInt(byteBuffer.position() + 16)) & 4294967295L;
        if (j11 >= jLongValue) {
            StringBuilder sb3 = new StringBuilder(122);
            sb3.append("ZIP Central Directory offset out of range: ");
            sb3.append(j11);
            sb3.append(". ZIP End of Central Directory offset: ");
            sb3.append(jLongValue);
            throw new c(sb3.toString());
        }
        e(byteBuffer);
        if ((((long) byteBuffer.getInt(byteBuffer.position() + 12)) & 4294967295L) + j11 != jLongValue) {
            throw new c("ZIP Central Directory is not immediately followed by End of Central Directory");
        }
        if (j11 < 32) {
            StringBuilder sb4 = new StringBuilder(87);
            sb4.append("APK too small for APK Signing Block. ZIP Central Directory offset: ");
            sb4.append(j11);
            throw new c(sb4.toString());
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(24);
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        byteBufferAllocate.order(byteOrder);
        randomAccessFile.seek(j11 - ((long) byteBufferAllocate.capacity()));
        randomAccessFile.readFully(byteBufferAllocate.array(), byteBufferAllocate.arrayOffset(), byteBufferAllocate.capacity());
        if (byteBufferAllocate.getLong(8) != 2334950737559900225L || byteBufferAllocate.getLong(16) != 3617552046287187010L) {
            throw new c("No APK Signing Block before ZIP Central Directory");
        }
        long j12 = byteBufferAllocate.getLong(0);
        if (j12 < byteBufferAllocate.capacity() || j12 > 2147483639) {
            StringBuilder sb5 = new StringBuilder(57);
            sb5.append("APK Signing Block size out of range: ");
            sb5.append(j12);
            throw new c(sb5.toString());
        }
        int i11 = (int) (8 + j12);
        long j13 = j11 - ((long) i11);
        if (j13 < 0) {
            StringBuilder sb6 = new StringBuilder(59);
            sb6.append("APK Signing Block offset out of range: ");
            sb6.append(j13);
            throw new c(sb6.toString());
        }
        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(i11);
        byteBufferAllocate2.order(byteOrder);
        randomAccessFile.seek(j13);
        randomAccessFile.readFully(byteBufferAllocate2.array(), byteBufferAllocate2.arrayOffset(), byteBufferAllocate2.capacity());
        long j14 = byteBufferAllocate2.getLong(0);
        if (j14 != j12) {
            StringBuilder sb7 = new StringBuilder(103);
            sb7.append("APK Signing Block sizes in header and footer do not match: ");
            sb7.append(j14);
            sb7.append(" vs ");
            sb7.append(j12);
            throw new c(sb7.toString());
        }
        Pair pairCreate = Pair.create(byteBufferAllocate2, Long.valueOf(j13));
        ByteBuffer byteBuffer2 = (ByteBuffer) pairCreate.first;
        long jLongValue2 = ((Long) pairCreate.second).longValue();
        if (byteBuffer2.order() != byteOrder) {
            throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
        }
        int iCapacity = byteBuffer2.capacity() - 24;
        if (iCapacity < 8) {
            StringBuilder sb8 = new StringBuilder(38);
            sb8.append("end < start: ");
            sb8.append(iCapacity);
            sb8.append(" < 8");
            throw new IllegalArgumentException(sb8.toString());
        }
        int iCapacity2 = byteBuffer2.capacity();
        if (iCapacity > byteBuffer2.capacity()) {
            StringBuilder sb9 = new StringBuilder(41);
            sb9.append("end > capacity: ");
            sb9.append(iCapacity);
            sb9.append(" > ");
            sb9.append(iCapacity2);
            throw new IllegalArgumentException(sb9.toString());
        }
        int iLimit = byteBuffer2.limit();
        int iPosition = byteBuffer2.position();
        try {
            byteBuffer2.position(0);
            byteBuffer2.limit(iCapacity);
            byteBuffer2.position(8);
            ByteBuffer byteBufferSlice = byteBuffer2.slice();
            byteBufferSlice.order(byteBuffer2.order());
            byteBuffer2.position(0);
            byteBuffer2.limit(iLimit);
            byteBuffer2.position(iPosition);
            int i12 = 0;
            while (byteBufferSlice.hasRemaining()) {
                i12++;
                if (byteBufferSlice.remaining() < 8) {
                    throw new c(C0542c0.i(70, "Insufficient data to read size of APK Signing Block entry #", i12));
                }
                long j15 = byteBufferSlice.getLong();
                if (j15 < 4 || j15 > 2147483647L) {
                    StringBuilder sb10 = new StringBuilder(76);
                    sb10.append("APK Signing Block entry #");
                    sb10.append(i12);
                    sb10.append(" size out of range: ");
                    sb10.append(j15);
                    throw new c(sb10.toString());
                }
                int i13 = (int) j15;
                int iPosition2 = byteBufferSlice.position() + i13;
                if (i13 > byteBufferSlice.remaining()) {
                    int iRemaining = byteBufferSlice.remaining();
                    StringBuilder sb11 = new StringBuilder(91);
                    sb11.append("APK Signing Block entry #");
                    sb11.append(i12);
                    sb11.append(" size out of range: ");
                    sb11.append(i13);
                    throw new c(M.g(sb11, ", available: ", iRemaining));
                }
                if (byteBufferSlice.getInt() == 1896449818) {
                    ByteBuffer byteBufferL = l(byteBufferSlice, i13 - 4);
                    FileChannel channel = randomAccessFile.getChannel();
                    HashMap map = new HashMap();
                    ArrayList arrayList = new ArrayList();
                    try {
                        CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
                        try {
                            ByteBuffer byteBufferK = k(byteBufferL);
                            while (byteBufferK.hasRemaining()) {
                                i10++;
                                try {
                                    arrayList.add(g(k(byteBufferK), map, certificateFactory));
                                } catch (IOException | SecurityException | BufferUnderflowException unused) {
                                }
                            }
                            if (i10 <= 0) {
                                throw new SecurityException("No signers found");
                            }
                            if (map.isEmpty()) {
                                throw new SecurityException("No content digests found");
                            }
                            f(map, channel, jLongValue2, j11, jLongValue, byteBuffer);
                            return (X509Certificate[][]) arrayList.toArray(new X509Certificate[arrayList.size()][]);
                        } catch (Throwable th2) {
                            throw new SecurityException("Failed to read list of signers", th2);
                        }
                    } catch (Throwable th3) {
                        throw new RuntimeException("Failed to obtain X.509 CertificateFactory", th3);
                    }
                }
                byteBufferSlice.position(iPosition2);
            }
            throw new c("No APK Signature Scheme v2 block in APK Signing Block");
        } catch (Throwable th4) {
            byteBuffer2.position(0);
            byteBuffer2.limit(iLimit);
            byteBuffer2.position(iPosition);
            throw th4;
        }
    }

    public static int j(int i10) {
        if (i10 == 513) {
            return 1;
        }
        if (i10 == 514) {
            return 2;
        }
        if (i10 == 769) {
            return 1;
        }
        switch (i10) {
            case 257:
            case ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB16_B4G4R4 /* 259 */:
                return 1;
            case 258:
            case ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB16_B5G5R5T /* 260 */:
                return 2;
            default:
                String strValueOf = String.valueOf(Long.toHexString(i10));
                throw new IllegalArgumentException(strValueOf.length() != 0 ? "Unknown signature algorithm: 0x".concat(strValueOf) : new String("Unknown signature algorithm: 0x"));
        }
    }

    public static ByteBuffer k(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer.remaining() < 4) {
            throw new IOException(C0542c0.i(93, "Remaining buffer too short to contain length of length-prefixed field. Remaining: ", byteBuffer.remaining()));
        }
        int i10 = byteBuffer.getInt();
        if (i10 < 0) {
            throw new IllegalArgumentException("Negative length");
        }
        if (i10 <= byteBuffer.remaining()) {
            return l(byteBuffer, i10);
        }
        int iRemaining = byteBuffer.remaining();
        StringBuilder sb2 = new StringBuilder(101);
        sb2.append("Length-prefixed field longer than remaining buffer. Field length: ");
        sb2.append(i10);
        sb2.append(", remaining: ");
        sb2.append(iRemaining);
        throw new IOException(sb2.toString());
    }

    public static ByteBuffer l(ByteBuffer byteBuffer, int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException(C0542c0.i(17, "size: ", i10));
        }
        int iLimit = byteBuffer.limit();
        int iPosition = byteBuffer.position();
        int i11 = i10 + iPosition;
        if (i11 < iPosition || i11 > iLimit) {
            throw new BufferUnderflowException();
        }
        byteBuffer.limit(i11);
        try {
            ByteBuffer byteBufferSlice = byteBuffer.slice();
            byteBufferSlice.order(byteBuffer.order());
            byteBuffer.position(i11);
            return byteBufferSlice;
        } finally {
            byteBuffer.limit(iLimit);
        }
    }

    public static String m(int i10) {
        if (i10 == 1) {
            return "SHA-256";
        }
        if (i10 == 2) {
            return "SHA-512";
        }
        throw new IllegalArgumentException(C0542c0.i(44, "Unknown content digest algorthm: ", i10));
    }

    public static byte[] n(ByteBuffer byteBuffer) throws IOException {
        int i10 = byteBuffer.getInt();
        if (i10 < 0) {
            throw new IOException("Negative length");
        }
        if (i10 <= byteBuffer.remaining()) {
            byte[] bArr = new byte[i10];
            byteBuffer.get(bArr);
            return bArr;
        }
        int iRemaining = byteBuffer.remaining();
        StringBuilder sb2 = new StringBuilder(90);
        sb2.append("Underflow while reading length-prefixed value. Length: ");
        sb2.append(i10);
        sb2.append(", available: ");
        sb2.append(iRemaining);
        throw new IOException(sb2.toString());
    }

    public static int o(int i10) {
        if (i10 == 1) {
            return 32;
        }
        if (i10 == 2) {
            return 64;
        }
        throw new IllegalArgumentException(C0542c0.i(44, "Unknown content digest algorthm: ", i10));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // O8.a
    public final long a() {
        return this.f6165a.capacity();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // O8.a
    public final void a(MessageDigest[] messageDigestArr, long j10, int i10) {
        ByteBuffer byteBufferSlice;
        synchronized (this.f6165a) {
            int i11 = (int) j10;
            this.f6165a.position(i11);
            this.f6165a.limit(i11 + i10);
            byteBufferSlice = this.f6165a.slice();
        }
        for (MessageDigest messageDigest : messageDigestArr) {
            byteBufferSlice.position(0);
            messageDigest.update(byteBufferSlice);
        }
    }
}
