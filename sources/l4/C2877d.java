package l4;

import A.S;
import A.W;
import Eg.V;
import P5.M;
import We.k;
import Xb.H;
import android.hardware.camera2.CaptureResult;
import android.location.Location;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.exifinterface.media.ExifInterface;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.android.camera.log.Log;
import com.android.camera.log.LogD;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.google.gson.Gson;
import com.miui.camerainfra.exif.XiaomiAuxiliaryInfo;
import com.xiaomi.onetrack.util.ab;
import d6.I;
import d6.K;
import f8.C2346a;
import f8.C2347b;
import f8.C2348c;
import i8.C2762a;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.TimeZone;
import w7.C3593b;
import w7.C3594c;
import z9.C3766a;

/* JADX INFO: renamed from: l4.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2877d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final double f23524a;
    public static final Long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Long f23525c;
    public static final Long d;
    public static final Long e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Long f23526f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Long f23527g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static V f23528h;

    /* JADX INFO: renamed from: l4.d$a */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public byte[] f23529a;
        public C2347b b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f23530c;
        public long d;
        public Long e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public v9.f f23531f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f23532g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f23533h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f23534i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public Location f23535j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public b f23536k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public byte[] f23537l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f23538m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public String f23539n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public Boolean f23540o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public Boolean f23541p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public short f23542q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public Integer f23543r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public boolean f23544s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public boolean f23545t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f23546u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public int f23547v;

        public final void a(CaptureResult captureResult) {
            b bVar = new b();
            bVar.f23548a = captureResult;
            this.f23536k = bVar;
        }

        public final void b(int i10, int i11, int i12) {
            this.f23532g = i10;
            this.f23533h = i11;
            this.f23534i = i12;
        }

        public final C2347b c() {
            if (this.b == null) {
                return null;
            }
            d();
            Log.d("ExifToolBuild", "builderExif success " + this.f23533h + " " + this.f23534i, new Object[0]);
            return this.b;
        }

        /* JADX WARN: Removed duplicated region for block: B:74:0x02f6  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void d() throws Throwable {
            boolean z4;
            String str;
            String str2;
            boolean z7;
            Object objA;
            Boolean bool;
            Short shValueOf;
            int iIntValue;
            byte[] byteArray;
            Integer numValueOf;
            Integer num;
            C2347b c2347b = this.b;
            if (C2877d.f23528h == null) {
                C2877d.f23528h = new V();
            }
            c2347b.f22095g.f8793a = C2877d.f23528h;
            byte[] bArr = this.f23529a;
            v9.f fVar = this.f23531f;
            if (fVar != null && bArr != null && bArr.length != 0 && c2347b.d == 4) {
                try {
                    L3.l.g().m("picture_crc");
                    MessageDigest messageDigest = MessageDigest.getInstance("SHA256");
                    Pair<Integer, Integer> pairD = C2346a.d(bArr);
                    if (pairD != null && ((Integer) pairD.second).intValue() - ((Integer) pairD.first).intValue() > 0) {
                        messageDigest.update(bArr, ((Integer) pairD.first).intValue(), ((Integer) pairD.second).intValue() - ((Integer) pairD.first).intValue());
                        byte[] bArrDigest = messageDigest.digest();
                        StringBuilder sb2 = new StringBuilder();
                        for (byte b : bArrDigest) {
                            sb2.append(String.format("%02x", Byte.valueOf(b)));
                        }
                        String string = sb2.toString();
                        fVar.f29194A = string;
                        LogD.d("ExifToolBuild", "appendPictureCRC pictureCRC size " + pairD + " sha =" + string);
                        L3.l.g().c("picture_crc");
                    }
                } catch (Exception e) {
                    Log.w("ExifToolBuild", W.d(e, "appendPictureCRC write Jpeg Crc error "), new Object[0]);
                }
            }
            C2347b c2347b2 = this.b;
            int i10 = this.f23532g;
            int i11 = this.f23533h;
            int i12 = this.f23534i;
            if (i10 != Integer.MIN_VALUE && i10 % 90 == 0) {
                int iR = c2347b2.r();
                LogD.d("ExifToolBuild", "appendOriDim write Orientatio " + iR + " -> " + i10);
                if (iR != i10) {
                    LogD.d("ExifToolBuild", "appendOriDim write Orientatio " + i10);
                    C2877d.e(c2347b2, i10);
                    if (i11 != Integer.MIN_VALUE && i12 != Integer.MIN_VALUE) {
                        c2347b2.R(ExifInterface.TAG_PIXEL_X_DIMENSION, String.valueOf(i11));
                        c2347b2.R(ExifInterface.TAG_PIXEL_Y_DIMENSION, String.valueOf(i12));
                        c2347b2.R(ExifInterface.TAG_IMAGE_WIDTH, String.valueOf(i11));
                        c2347b2.R(ExifInterface.TAG_IMAGE_LENGTH, String.valueOf(i12));
                        LogD.d("ExifToolBuild", "appendOriDim write WH " + i11 + " " + i12);
                    }
                }
            }
            C2877d.d(this.b);
            C2877d.f(this.b, this.f23530c);
            C2347b c2347b3 = this.b;
            v9.f fVar2 = this.f23531f;
            String strE = c2347b3.e("XiaomiAuxiliaryInfo");
            if (strE == null || strE.isEmpty()) {
                XiaomiAuxiliaryInfo xiaomiAuxiliaryInfo = new XiaomiAuxiliaryInfo();
                xiaomiAuxiliaryInfo.version = 2;
                boolean z10 = C3593b.f29847h;
                C3593b c3593b = C3593b.C0436b.f29857a;
                xiaomiAuxiliaryInfo.waterLogo = c3593b.p();
                xiaomiAuxiliaryInfo.waterName = c3593b.q();
                xiaomiAuxiliaryInfo.customize = Wb.f.b("ro.boot.product.theme_customize", "");
                xiaomiAuxiliaryInfo.buildDevice = Build.DEVICE;
                if (fVar2 != null && !TextUtils.isEmpty(fVar2.f29195B)) {
                    xiaomiAuxiliaryInfo.livephotoInfo = fVar2.f29195B;
                }
                LogD.d("ExifToolBuild", "appendAuxiliaryInfo waterName: " + xiaomiAuxiliaryInfo.waterName);
                c2347b3.R("XiaomiAuxiliaryInfo", new Gson().toJson(xiaomiAuxiliaryInfo));
            }
            this.b.U(this.f23535j);
            C2877d.c(this.b, this.f23537l);
            b bVar = this.f23536k;
            if (bVar != null && bVar.f23548a != null) {
                LogD.d("ExifToolBuild", "modifyExifDetails update by capture result");
                C2347b c2347b4 = this.b;
                b bVar2 = this.f23536k;
                Float f10 = (Float) bVar2.a(CaptureResult.LENS_FOCAL_LENGTH);
                LogD.d("ExifToolBuild", "LENS_FOCAL_LENGTH: " + f10);
                if (f10 != null) {
                    float fFloatValue = f10.floatValue();
                    long jLongValue = C2877d.f23527g.longValue();
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append((int) (fFloatValue * jLongValue));
                    sb3.append("/");
                    sb3.append(jLongValue);
                    c2347b4.R(ExifInterface.TAG_FOCAL_LENGTH, sb3.toString());
                }
                CaptureResult captureResult = bVar2.f23548a;
                if (captureResult != null) {
                    Float f11 = (Float) K.j(captureResult, I.f20774a, 47806);
                    shValueOf = Short.valueOf((short) Math.round(f11 == null ? 0.0f : f11.floatValue()));
                } else {
                    shValueOf = null;
                }
                if (shValueOf != null) {
                    c2347b4.R(ExifInterface.TAG_FOCAL_LENGTH_IN_35MM_FILM, String.valueOf(shValueOf));
                }
                C2347b c2347b5 = this.b;
                Float f12 = (Float) this.f23536k.a(CaptureResult.LENS_APERTURE);
                LogD.d("ExifToolBuild", "LENS_APERTURE: " + f12);
                if (f12 != null) {
                    float fFloatValue2 = f12.floatValue();
                    long jLongValue2 = C2877d.e.longValue();
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append((int) (fFloatValue2 * jLongValue2));
                    sb4.append("/");
                    sb4.append(jLongValue2);
                    c2347b5.R(ExifInterface.TAG_F_NUMBER, sb4.toString());
                    double dLog = (Math.log(f12.floatValue()) / C2877d.f23524a) * 2.0d;
                    double dLongValue = C2877d.f23526f.longValue();
                    c2347b5.R(ExifInterface.TAG_APERTURE_VALUE, String.valueOf(((dLog * dLongValue) + 0.5d) / dLongValue));
                }
                C2347b c2347b6 = this.b;
                b bVar3 = this.f23536k;
                long j10 = this.d;
                Long l8 = (Long) bVar3.a(CaptureResult.SENSOR_EXPOSURE_TIME);
                LogD.d("ExifToolBuild", "appendExposureTime " + l8 + " " + j10);
                C2877d.b(c2347b6, l8, j10);
                C2347b c2347b7 = this.b;
                Boolean bool2 = this.f23540o;
                if (bool2 == null || this.f23541p == null) {
                    iIntValue = C2877d.k(this.f23536k).intValue();
                } else {
                    b bVar4 = this.f23536k;
                    boolean zBooleanValue = bool2.booleanValue();
                    boolean zBooleanValue2 = this.f23541p.booleanValue();
                    if (bVar4 != null) {
                        CaptureResult captureResult2 = bVar4.f23548a;
                        if (captureResult2 == null) {
                            captureResult2 = null;
                        }
                        if (captureResult2 == null) {
                            num = null;
                        } else {
                            List<String> list = M.f6804a;
                            Integer num2 = (Integer) K.j(captureResult2, I.f20783c1, 47806);
                            int iIntValue2 = num2 == null ? 0 : num2.intValue();
                            if (iIntValue2 == 0) {
                                num = zBooleanValue2 ? (Integer) captureResult2.get(CaptureResult.SENSOR_SENSITIVITY) : 0;
                                if (zBooleanValue && (numValueOf = C2877d.k(bVar4)) != null) {
                                }
                            } else {
                                numValueOf = Integer.valueOf(iIntValue2);
                            }
                            num = numValueOf;
                        }
                        iIntValue = num.intValue();
                    }
                }
                C2877d.a(c2347b7, Integer.valueOf(iIntValue));
                C2347b c2347b8 = this.b;
                Integer num3 = (Integer) this.f23536k.a(CaptureResult.FLASH_STATE);
                LogD.d("ExifToolBuild", "FLASH_STATE: " + num3);
                if (num3 == null || num3.intValue() != 3) {
                    c2347b8.R(ExifInterface.TAG_FLASH, String.valueOf(0));
                } else {
                    c2347b8.R(ExifInterface.TAG_FLASH, String.valueOf(1));
                }
                C2347b c2347b9 = this.b;
                CaptureResult captureResult3 = this.f23536k.f23548a;
                if (captureResult3 == null) {
                    captureResult3 = null;
                }
                boolean z11 = this.f23545t;
                int i13 = this.f23546u;
                if (captureResult3 != null && i13 != 187) {
                    Integer numValueOf2 = (Integer) K.j(captureResult3, I.x2, 47806);
                    if (numValueOf2 != null) {
                        if (i13 == 171 && z11) {
                            numValueOf2 = Integer.valueOf(numValueOf2.intValue() + 2);
                        }
                        LogD.d("ExifToolBuild", "appendCvType: " + numValueOf2);
                        c2347b9.S(new byte[]{numValueOf2.byteValue()});
                    } else {
                        Log.w("ExifToolBuild", "appendCvType: Tag STYLIZATION_TYPE not set", new Object[0]);
                        c2347b9.S(new byte[]{-1});
                    }
                }
                if (this.f23544s) {
                    CaptureResult captureResult4 = this.f23536k.f23548a;
                    if (captureResult4 == null) {
                        captureResult4 = null;
                    }
                    C2347b c2347b10 = this.b;
                    if (c2347b10 == null) {
                        Log.e("ExifToolBuild", "appendHdrExifInfo error: exifInterface is null", new Object[0]);
                    } else {
                        LogD.d("ExifToolBuild", "appendExifHdr");
                        Integer num4 = (Integer) K.j(captureResult4, I.f20745Q0, 47806);
                        Integer num5 = num4 != null ? num4 : 1;
                        Integer num6 = (Integer) K.j(captureResult4, I.f20748R0, 47806);
                        Integer num7 = num6 != null ? num6 : 0;
                        Integer num8 = (Integer) K.j(captureResult4, I.f20742P0, 47806);
                        Integer numValueOf3 = Integer.valueOf(num8 == null ? 0 : num8.intValue());
                        Float f13 = (Float) K.j(captureResult4, I.f20751S0, 47806);
                        Float fValueOf = Float.valueOf(f13 == null ? 0.0f : f13.floatValue());
                        Integer num9 = (Integer) K.j(captureResult4, I.f20754T0, 47806);
                        Integer numValueOf4 = Integer.valueOf(num9 == null ? 0 : num9.intValue());
                        LogD.d("ExifToolBuild", "Hdr info version=" + num5 + " enable=" + num7 + " adrc=" + numValueOf3 + " luxIndex=" + fValueOf + " captureType=" + numValueOf4);
                        f8.e eVarZ = c2347b10.z();
                        if (eVarZ == null) {
                            eVarZ = new f8.e(null);
                        }
                        eVarZ.c("HdrDisplayVersion", num5.toString());
                        eVarZ.c("HdrDisplayEnable", num7.toString());
                        eVarZ.c("HdrDisplayAdrcGain", numValueOf3.toString());
                        eVarZ.c("HdrDisplayLuxIndex", fValueOf.toString());
                        eVarZ.c("HdrDisplayCaptureType", numValueOf4.toString());
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        try {
                            try {
                                eVarZ.d(new C2347b.c(byteArrayOutputStream, ByteOrder.BIG_ENDIAN));
                                byteArray = byteArrayOutputStream.toByteArray();
                            } catch (IOException e2) {
                                e2.printStackTrace();
                                C2348c.b(byteArrayOutputStream);
                                byteArray = null;
                            }
                            if (byteArray == null) {
                                android.util.Log.e("ExifInterface", "setXiaomiMakerNote bytes is null");
                            } else {
                                c2347b10.f22094f[1].put(ExifInterface.TAG_MAKER_NOTE, new C2347b.d(7, byteArray.length, byteArray));
                            }
                        } finally {
                            C2348c.b(byteArrayOutputStream);
                        }
                    }
                }
            }
            C2347b c2347b11 = this.b;
            v9.f fVar3 = this.f23531f;
            int i14 = this.f23533h;
            int i15 = this.f23534i;
            int i16 = this.f23532g;
            if (fVar3 != null) {
                Boolean bool3 = Boolean.TRUE;
                D9.c.a(Boolean.class);
                try {
                    Object obj = D9.c.b.get("exifWritePictureInfoWithApp3");
                    boolean z12 = obj instanceof Long;
                    objA = (Boolean) obj;
                } catch (Throwable th2) {
                    objA = We.l.a(th2);
                }
                Throwable thA = We.k.a(objA);
                if (thA != null) {
                    C3766a.f30664a.getClass();
                    if (C3766a.b()) {
                        str2 = "";
                    } else {
                        str2 = "";
                        thA = null;
                    }
                    Object obj2 = D9.c.b.get("exifWritePictureInfoWithApp3");
                    bool = bool3;
                    Log.w("CameraDynamicRepository", "failed cast " + (obj2 != null ? obj2.getClass() : null) + " to " + Boolean.class, thA);
                } else {
                    str2 = "";
                    bool = bool3;
                }
                Object obj3 = objA instanceof k.a ? null : objA;
                boolean zBooleanValue3 = ((Boolean) (obj3 == null ? bool : obj3)).booleanValue();
                LogD.d("ExifToolBuild", "updatePictureInfo save xiaomi comment: " + fVar3.f29210g + ", aiType = " + fVar3.d + ", needWriteApp3: " + zBooleanValue3 + ", XIAOMI_SIQE_TYPE: " + ((int) fVar3.f29203J));
                c2347b11.R("aiType", String.valueOf(fVar3.d));
                c2347b11.R("AiCompositionInfo", fVar3.f29229z);
                if (fVar3.f29209f) {
                    c2347b11.R("frontMirror", fVar3.f29208c ? IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE : SessionDescription.SUPPORTED_SDP_VERSION);
                }
                int i17 = i16 % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
                if (i17 < 0) {
                    i17 += CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
                }
                if (fVar3.f29217n == 0 && fVar3.f29218o == 0) {
                    fVar3.f29216m = SessionDescription.SUPPORTED_SDP_VERSION;
                    str = ExifInterface.TAG_FOCAL_LENGTH_IN_35MM_FILM;
                } else {
                    str = ExifInterface.TAG_FOCAL_LENGTH_IN_35MM_FILM;
                    if (i17 < 90) {
                        fVar3.f29216m = "[x=" + fVar3.f29217n + ",y=" + fVar3.f29218o + ",width=" + fVar3.f29219p.getWidth() + ",height=" + fVar3.f29219p.getHeight() + "]";
                    } else if (i17 < 180) {
                        fVar3.f29216m = "[x=" + (i15 - fVar3.f29218o) + ",y=" + fVar3.f29217n + ",width=" + fVar3.f29219p.getWidth() + ",height=" + fVar3.f29219p.getHeight() + "]";
                    } else if (i17 < 270) {
                        fVar3.f29216m = "[x=" + (i14 - fVar3.f29217n) + ",y=" + (i15 - fVar3.f29218o) + ",width=" + fVar3.f29219p.getWidth() + ",height=" + fVar3.f29219p.getHeight() + "]";
                    } else {
                        fVar3.f29216m = "[x=" + fVar3.f29218o + ",y=" + (i14 - fVar3.f29217n) + ",width=" + fVar3.f29219p.getWidth() + ",height=" + fVar3.f29219p.getHeight() + "]";
                    }
                }
                byte[] bArrA = new byte[0];
                StringBuilder sb5 = new StringBuilder(1024);
                sb5.append("sensorType:" + fVar3.f29221r + " ");
                sb5.append("exposureValue:" + fVar3.f29214k + " ");
                sb5.append("sceneShotburst:" + fVar3.f29212i + " ");
                sb5.append("lensApertues:" + fVar3.f29223t + " ");
                sb5.append("lensFocal:" + fVar3.f29222s + " ");
                sb5.append("sceneProfession:" + fVar3.f29213j + " ");
                sb5.append("scenePanorama:false ");
                sb5.append("zoomMultiple:" + fVar3.f29215l + " ");
                sb5.append("afRoi:" + fVar3.f29216m + " ");
                sb5.append("faceRoi:" + fVar3.f29220q + " ");
                sb5.append("filterId:" + fVar3.f29211h + " ");
                sb5.append("AIScene:" + fVar3.d + " ");
                if (fVar3.f29201H != null) {
                    sb5.append("preview_" + fVar3.f29201H + " ");
                } else {
                    sb5.append("preview_" + fVar3.f29200G + " ");
                }
                sb5.append("hdrEnable:" + fVar3.f29199F + " ");
                sb5.append("shot2Shutter:" + fVar3.f29204K + " ");
                sb5.append("shot2Shot:" + fVar3.L + " ");
                sb5.append("shot2Gallery:" + fVar3.f29205M + " ");
                sb5.append("focusTime:" + fVar3.f29206N + " ");
                sb5.append("bug_hunter:" + fVar3.f29196C + " ");
                int[] iArr = fVar3.f29198E;
                StringBuilder sb6 = new StringBuilder(16);
                if (iArr == null || iArr.length <= 0) {
                    z4 = true;
                } else {
                    sb6.append("[");
                    for (int i18 = 0; i18 < iArr.length; i18++) {
                        sb6.append(iArr[i18]);
                        if (i18 != iArr.length - 1) {
                            sb6.append(ab.b);
                        }
                    }
                    z4 = true;
                    sb6.append("]");
                }
                String string2 = sb6.toString();
                if (!TextUtils.isEmpty(string2)) {
                    sb5.append("hdrEv:" + string2 + " ");
                }
                String str3 = fVar3.f29224u;
                if (str3 != null) {
                    sb5.append(str3);
                }
                String str4 = fVar3.f29225v;
                if (str4 != null) {
                    sb5.append(str4);
                }
                if (!TextUtils.isEmpty(null)) {
                    sb5.append(" capture_null");
                }
                if (!TextUtils.isEmpty(fVar3.f29197D)) {
                    sb5.append(" ");
                    sb5.append(fVar3.f29197D);
                }
                if (!TextUtils.isEmpty(fVar3.f29194A)) {
                    sb5.append(" ");
                    sb5.append("jpeg_sha:" + fVar3.f29194A);
                }
                sb5.append(" ");
                sb5.append("version_incremental:" + v9.f.f29193O);
                try {
                    bArrA = H.a(sb5.toString().getBytes(StandardCharsets.UTF_16LE));
                    z7 = false;
                } catch (Exception e4) {
                    z7 = false;
                    Log.e("PictureInfo", S.h(e4, new StringBuilder("getXpCommentBytes: ")), new Object[0]);
                }
                if (zBooleanValue3) {
                    c2347b11.f22096h.a(C2762a.class, bArrA);
                }
                c2347b11.R("XiaomiComment", fVar3.f29210g);
                c2347b11.R("SmartFusion", String.valueOf((int) fVar3.f29203J));
                String str5 = fVar3.f29220q;
                if (str5 != null && !str5.isEmpty()) {
                    c2347b11.R("XiaomiFaceRoi", str5);
                }
                int i19 = fVar3.f29228y;
                if (i19 != -1 && i19 != 0 && i19 != 160) {
                    c2347b11.R("mode", String.valueOf(i19));
                }
            } else {
                z4 = true;
                str = ExifInterface.TAG_FOCAL_LENGTH_IN_35MM_FILM;
                str2 = "";
                z7 = false;
            }
            C2347b c2347b12 = this.b;
            String str6 = this.f23539n;
            int i20 = this.f23538m;
            if (!TextUtils.isEmpty(str6)) {
                if (!TextUtils.equals(Bg.l.l(255, i20 == F3.f.T().m() ? z4 : z7), str6)) {
                    LogD.d("ExifToolBuild", "appendAlgorithm save algorithm: " + str6);
                    c2347b12.R("algorithmComment", str6);
                }
            }
            C2347b c2347b13 = this.b;
            boolean z13 = C3593b.f29847h;
            String str7 = C3593b.C0436b.f29857a.v1() ? "Madrid" : str2;
            if (!TextUtils.isEmpty(str7)) {
                LogD.d("ExifToolBuild", "appendThemeCustomize");
                c2347b13.R("themeCustomize", str7);
            }
            C2347b c2347b14 = this.b;
            short s9 = this.f23542q;
            if (c2347b14 != null && s9 != Short.MIN_VALUE) {
                LogD.d("ExifToolBuild", "appendFocalLength35: " + ((int) s9));
                c2347b14.R(str, String.valueOf((int) s9));
            }
            C2877d.a(this.b, this.f23543r);
            C2877d.b(this.b, this.e, this.d);
            C2347b c2347b15 = this.b;
            int i21 = this.f23547v;
            if (i21 == Integer.MIN_VALUE) {
                return;
            }
            LogD.d("ExifToolBuild", "appendModuleIndex " + i21);
            c2347b15.R("mode", String.valueOf(i21));
        }

        public final byte[] e() {
            if (this.b == null || this.f23529a == null) {
                return this.f23529a;
            }
            d();
            long jCurrentTimeMillis = System.currentTimeMillis();
            byte[] bArrF = C2346a.f(this.b, this.f23529a);
            LogD.d("ExifToolBuild", "writeToImage success update exif cost=" + (System.currentTimeMillis() - jCurrentTimeMillis) + " " + this.f23533h + " " + this.f23534i);
            if (bArrF != null) {
                return bArrF;
            }
            Log.e("ExifToolBuild", "write exif error, exifJpegData is null", new Object[0]);
            return this.f23529a;
        }
    }

    /* JADX INFO: renamed from: l4.d$b */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public CaptureResult f23548a;

        public final <T> T a(CaptureResult.Key<T> key) {
            CaptureResult captureResult = this.f23548a;
            if (captureResult != null) {
                return (T) captureResult.get(key);
            }
            return null;
        }
    }

    static {
        android.util.Log.isLoggable("ExifToolBuild", 3);
        f23524a = Math.log(2.0d);
        b = 1000000000L;
        f23525c = 1000000L;
        d = 100L;
        e = 100L;
        f23526f = 100L;
        f23527g = 1000L;
        f23528h = null;
    }

    public static void a(C2347b c2347b, Integer num) {
        if (num != null) {
            LogD.d("ExifToolBuild", "appendIso");
            int iN = Hg.g.n(num.intValue());
            c2347b.R(ExifInterface.TAG_ISO_SPEED_RATINGS, String.valueOf(iN));
            c2347b.R(ExifInterface.TAG_PHOTOGRAPHIC_SENSITIVITY, String.valueOf(iN));
        }
    }

    public static void b(C2347b c2347b, Long l8, long j10) {
        LogD.d("ExifToolBuild", "SENSOR_EXPOSURE_TIME: " + l8);
        if (j10 > 0) {
            double d10 = j10 / 1000.0d;
            c2347b.R(ExifInterface.TAG_EXPOSURE_TIME, (d10 < 0.5d ? (long) (d10 * 1000.0d) : Math.round(d10) * 1000) + "/1000");
            return;
        }
        if (l8 != null) {
            long jLongValue = l8.longValue();
            Long l10 = b;
            if (jLongValue <= 4000000000L) {
                c2347b.R(ExifInterface.TAG_EXPOSURE_TIME, l8.longValue() + "/" + l10.longValue());
            } else {
                c2347b.R(ExifInterface.TAG_EXPOSURE_TIME, (l8.longValue() / 1000) + "/" + f23525c.longValue());
            }
            double dLog = Math.log(l8.longValue() / l10.longValue()) / f23524a;
            double dLongValue = d.longValue();
            c2347b.R(ExifInterface.TAG_SHUTTER_SPEED_VALUE, String.valueOf(((dLog * dLongValue) + 0.5d) / dLongValue));
        }
    }

    public static void c(C2347b c2347b, byte[] bArr) {
        if (bArr == null) {
            Log.w("ExifToolBuild", "appendIccData: icc is null", new Object[0]);
            return;
        }
        byte[] bArrB = ((i8.b) c2347b.f22096h.f22714a.get(i8.e.class)).b();
        StringBuilder sb2 = new StringBuilder("appendIccData: orignIcc: ");
        sb2.append(bArrB != null ? Integer.valueOf(bArrB.length) : "null");
        sb2.append(", iccData:");
        sb2.append(bArr.length);
        LogD.d("ExifToolBuild", sb2.toString());
        if (bArrB == null || bArrB.length != bArr.length) {
            LogD.d("ExifToolBuild", "appendIccData");
            c2347b.f22096h.a(i8.e.class, bArr);
        }
    }

    public static void d(C2347b c2347b) throws Throwable {
        LogD.d("ExifToolBuild", "appendModelMake");
        String str = C3594c.f29862h;
        c2347b.R(ExifInterface.TAG_MODEL, TextUtils.isEmpty(str) ? Build.MODEL : str);
        c2347b.R(ExifInterface.TAG_MAKE, Build.MANUFACTURER);
        String strE = c2347b.e("XiaomiProduct");
        if ((strE == null || strE.isEmpty()) && !TextUtils.isEmpty(str)) {
            c2347b.R("XiaomiProduct", str);
        }
    }

    public static void e(C2347b c2347b, int i10) {
        int i11 = i10 % 90;
        if (i11 == 0) {
            LogD.d("ExifToolBuild", "appendOrientation save orientationTag");
            c2347b.getClass();
            c2347b.R("Orientation", Integer.toString(1));
            if (i11 != 0) {
                throw new IllegalArgumentException("degree should be a multiple of 90");
            }
            int iG = c2347b.g("Orientation", 1);
            Integer numValueOf = Integer.valueOf(iG);
            List<Integer> list = C2347b.f22048A;
            if (list.contains(numValueOf)) {
                int iIndexOf = ((i10 / 90) + list.indexOf(Integer.valueOf(iG))) % 4;
                iIntValue = list.get(iIndexOf + (iIndexOf < 0 ? 4 : 0)).intValue();
            } else {
                Integer numValueOf2 = Integer.valueOf(iG);
                List<Integer> list2 = C2347b.f22049B;
                if (list2.contains(numValueOf2)) {
                    int iIndexOf2 = ((i10 / 90) + list2.indexOf(Integer.valueOf(iG))) % 4;
                    iIntValue = list2.get(iIndexOf2 + (iIndexOf2 < 0 ? 4 : 0)).intValue();
                }
            }
            c2347b.R("Orientation", Integer.toString(iIntValue));
        }
    }

    public static void f(C2347b c2347b, long j10) throws Throwable {
        if (j10 == -1) {
            return;
        }
        Ch.j jVar = new Ch.j();
        Charset charset = C2346a.f22044a;
        TimeZone timeZone = TimeZone.getDefault();
        SimpleDateFormat simpleDateFormat = C2346a.b;
        simpleDateFormat.setTimeZone(timeZone);
        String str = simpleDateFormat.format(Long.valueOf(j10));
        String str2 = C2346a.f22045c.format(ZonedDateTime.ofInstant(Instant.ofEpochMilli(j10), TimeZone.getDefault().toZoneId()));
        LogD.d("ExifToolBuild", "appendTime " + str);
        c2347b.R(ExifInterface.TAG_DATETIME, str);
        c2347b.R(ExifInterface.TAG_DATETIME_DIGITIZED, str);
        c2347b.R(ExifInterface.TAG_DATETIME_ORIGINAL, str);
        c2347b.R(ExifInterface.TAG_SUBSEC_TIME, str2);
        c2347b.R(ExifInterface.TAG_SUBSEC_TIME_DIGITIZED, str2);
        c2347b.R(ExifInterface.TAG_SUBSEC_TIME_ORIGINAL, str2);
        kotlin.jvm.internal.l.f(str, "<set-?>");
        kotlin.jvm.internal.l.f(str2, "<set-?>");
        String strE = c2347b.e("OffsetTime");
        if (strE == null || strE.isEmpty()) {
            String str3 = DateTimeFormatter.ofPattern("xxx").format(ZonedDateTime.ofInstant(Instant.ofEpochMilli(j10), ZoneId.systemDefault()));
            c2347b.R("OffsetTime", str3);
            c2347b.R("OffsetTimeOriginal", str3);
            c2347b.R("OffsetTimeDigitized", str3);
            LogD.d("ExifToolBuild", "updateOffsetTime " + str3);
            kotlin.jvm.internal.l.f(str3, "<set-?>");
        }
        c2347b.R("XiaomiCamAccInfo", jVar.toString());
    }

    public static a g(C2347b c2347b) {
        a aVar = new a();
        aVar.f23529a = null;
        aVar.f23530c = -1L;
        aVar.d = -1L;
        aVar.e = null;
        aVar.f23531f = null;
        aVar.f23532g = Integer.MIN_VALUE;
        aVar.f23533h = Integer.MIN_VALUE;
        aVar.f23534i = Integer.MIN_VALUE;
        aVar.f23535j = null;
        aVar.f23536k = null;
        aVar.f23537l = null;
        aVar.f23538m = Integer.MIN_VALUE;
        aVar.f23539n = "";
        aVar.f23540o = null;
        aVar.f23541p = null;
        aVar.f23542q = Short.MIN_VALUE;
        aVar.f23543r = null;
        aVar.f23544s = false;
        aVar.f23545t = false;
        aVar.f23546u = Integer.MIN_VALUE;
        aVar.f23547v = Integer.MIN_VALUE;
        aVar.b = c2347b;
        return aVar;
    }

    public static a h(C2347b c2347b, byte[] bArr) {
        a aVar = new a();
        aVar.b = null;
        aVar.f23530c = -1L;
        aVar.d = -1L;
        aVar.e = null;
        aVar.f23531f = null;
        aVar.f23532g = Integer.MIN_VALUE;
        aVar.f23533h = Integer.MIN_VALUE;
        aVar.f23534i = Integer.MIN_VALUE;
        aVar.f23535j = null;
        aVar.f23536k = null;
        aVar.f23537l = null;
        aVar.f23538m = Integer.MIN_VALUE;
        aVar.f23539n = "";
        aVar.f23540o = null;
        aVar.f23541p = null;
        aVar.f23542q = Short.MIN_VALUE;
        aVar.f23543r = null;
        aVar.f23544s = false;
        aVar.f23545t = false;
        aVar.f23546u = Integer.MIN_VALUE;
        aVar.f23547v = Integer.MIN_VALUE;
        aVar.f23529a = bArr;
        if (c2347b == null) {
            aVar.b = C2346a.c(bArr);
        } else {
            aVar.b = c2347b;
        }
        return aVar;
    }

    public static a i(byte[] bArr) {
        a aVar = new a();
        aVar.b = null;
        aVar.f23530c = -1L;
        aVar.d = -1L;
        aVar.e = null;
        aVar.f23531f = null;
        aVar.f23532g = Integer.MIN_VALUE;
        aVar.f23533h = Integer.MIN_VALUE;
        aVar.f23534i = Integer.MIN_VALUE;
        aVar.f23535j = null;
        aVar.f23536k = null;
        aVar.f23537l = null;
        aVar.f23538m = Integer.MIN_VALUE;
        aVar.f23539n = "";
        aVar.f23540o = null;
        aVar.f23541p = null;
        aVar.f23542q = Short.MIN_VALUE;
        aVar.f23543r = null;
        aVar.f23544s = false;
        aVar.f23545t = false;
        aVar.f23546u = Integer.MIN_VALUE;
        aVar.f23547v = Integer.MIN_VALUE;
        aVar.f23529a = bArr;
        aVar.b = C2346a.c(bArr);
        return aVar;
    }

    public static a j(byte[] bArr, P9.h hVar) {
        a aVar = new a();
        aVar.b = null;
        aVar.f23530c = -1L;
        aVar.d = -1L;
        aVar.e = null;
        aVar.f23531f = null;
        aVar.f23532g = Integer.MIN_VALUE;
        aVar.f23533h = Integer.MIN_VALUE;
        aVar.f23534i = Integer.MIN_VALUE;
        aVar.f23535j = null;
        aVar.f23536k = null;
        aVar.f23537l = null;
        aVar.f23538m = Integer.MIN_VALUE;
        aVar.f23539n = "";
        aVar.f23540o = null;
        aVar.f23541p = null;
        aVar.f23542q = Short.MIN_VALUE;
        aVar.f23543r = null;
        aVar.f23544s = false;
        aVar.f23545t = false;
        aVar.f23546u = Integer.MIN_VALUE;
        aVar.f23547v = Integer.MIN_VALUE;
        aVar.f23529a = bArr;
        if (hVar == null) {
            aVar.b = C2346a.c(bArr);
        } else {
            aVar.b = hVar.a(bArr);
            aVar.f23537l = hVar.f7705a ? Jg.i.k() : null;
        }
        return aVar;
    }

    public static Integer k(b bVar) {
        if (bVar != null && bVar.f23548a != null) {
            Integer num = (Integer) bVar.a(CaptureResult.SENSOR_SENSITIVITY);
            Integer num2 = (Integer) bVar.a(CaptureResult.CONTROL_POST_RAW_SENSITIVITY_BOOST);
            if (num != null && num2 != null) {
                return Integer.valueOf((num2.intValue() * num.intValue()) / 100);
            }
        }
        return null;
    }

    public static void l(C2347b c2347b, Location location, long j10, int i10, @Nullable byte[] bArr) {
        e(c2347b, 0);
        d(c2347b);
        c2347b.R("mode", String.valueOf(i10));
        if (j10 > 0) {
            f(c2347b, j10);
        }
        c2347b.U(location);
        c(c2347b, bArr);
    }
}
