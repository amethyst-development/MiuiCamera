package O0;

import Ag.d;
import C3.B;
import Xb.t;
import android.annotation.SuppressLint;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraMetadata;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.os.SystemProperties;
import android.util.ArraySet;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import java.io.File;
import java.lang.reflect.Field;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f5927a = SystemProperties.getInt("cam.app.debug.dump.metadata4simple", 60);
    public static final int b = SystemProperties.getInt("cam.app.debug.dump.metadata4limit", 1000);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f5928c;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: O0.a$a, reason: collision with other inner class name */
    public static final class EnumC0079a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final EnumC0079a f5929a;
        public static final EnumC0079a b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final EnumC0079a f5930c;
        public static final /* synthetic */ EnumC0079a[] d;

        static {
            EnumC0079a enumC0079a = new EnumC0079a("CAPTURE_REQUEST", 0);
            f5929a = enumC0079a;
            EnumC0079a enumC0079a2 = new EnumC0079a("CAPTURE_RESULT", 1);
            b = enumC0079a2;
            EnumC0079a enumC0079a3 = new EnumC0079a("CAMERA_CHARACTERISTICS", 2);
            f5930c = enumC0079a3;
            d = new EnumC0079a[]{enumC0079a, enumC0079a2, enumC0079a3};
        }

        public EnumC0079a() {
            throw null;
        }

        public static EnumC0079a valueOf(String str) {
            return (EnumC0079a) Enum.valueOf(EnumC0079a.class, str);
        }

        public static EnumC0079a[] values() {
            return (EnumC0079a[]) d.clone();
        }
    }

    public static void a(@NonNull String str, @NonNull CaptureRequest captureRequest) {
        if ((b.f5931a & 1) != 0) {
            c(EnumC0079a.f5929a, str, captureRequest);
        }
    }

    public static void b(@NonNull String str, @NonNull TotalCaptureResult totalCaptureResult) {
        if ((b.f5931a & 2) != 0) {
            boolean zContains = str.toLowerCase(Locale.ENGLISH).contains("preview");
            EnumC0079a enumC0079a = EnumC0079a.b;
            if (!zContains) {
                c(enumC0079a, str, totalCaptureResult);
                return;
            }
            int i10 = f5928c + 1;
            f5928c = i10;
            int i11 = f5927a;
            if (i10 % i11 == 0) {
                c(enumC0079a, str, totalCaptureResult);
                f5928c /= i11;
            }
        }
    }

    @SuppressLint({"DefaultLocale"})
    public static void c(EnumC0079a enumC0079a, String str, CameraMetadata cameraMetadata) {
        if (cameraMetadata == null) {
            Log.d("DumpMetadata", "metadata is null", new Object[0]);
            return;
        }
        Log.d("DumpMetadata", ">>>>-----------------------------[" + enumC0079a.name() + "]" + str + "------------------------------------<<<<", new Object[0]);
        String str2 = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss_SSS"));
        AtomicInteger atomicInteger = new AtomicInteger(1);
        AtomicInteger atomicInteger2 = new AtomicInteger(0);
        StringBuilder sb2 = new StringBuilder();
        HashMap map = new HashMap();
        int iOrdinal = enumC0079a.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    Log.e("DumpMetadata", "dumpMetadata: unknown metadata type", new Object[0]);
                } else if (cameraMetadata instanceof CameraCharacteristics) {
                    CameraCharacteristics cameraCharacteristics = (CameraCharacteristics) cameraMetadata;
                    Log.d("DumpMetadata", String.format("%s total size: %d", enumC0079a.name(), Integer.valueOf(cameraCharacteristics.getKeys().size())), new Object[0]);
                    for (CameraCharacteristics.Key<?> key : cameraCharacteristics.getKeys()) {
                        d(cameraCharacteristics.get(key), map, atomicInteger, atomicInteger2, key.getName(), sb2);
                    }
                }
            } else if (cameraMetadata instanceof TotalCaptureResult) {
                TotalCaptureResult totalCaptureResult = (TotalCaptureResult) cameraMetadata;
                Log.d("DumpMetadata", String.format("%s total size: %d, frameNumber: %d, sequenceId: %d, request: %s", enumC0079a.name(), Integer.valueOf(totalCaptureResult.getKeys().size()), Long.valueOf(totalCaptureResult.getFrameNumber()), Integer.valueOf(totalCaptureResult.getSequenceId()), totalCaptureResult.getRequest()), new Object[0]);
                for (CaptureResult.Key<?> key2 : totalCaptureResult.getKeys()) {
                    d(totalCaptureResult.get(key2), map, atomicInteger, atomicInteger2, key2.getName(), sb2);
                }
            }
        } else if (cameraMetadata instanceof CaptureRequest) {
            CaptureRequest captureRequest = (CaptureRequest) cameraMetadata;
            try {
                Field declaredField = captureRequest.getClass().getDeclaredField("mSurfaceSet");
                Log.d("DumpMetadata", "surface set " + declaredField, new Object[0]);
                declaredField.setAccessible(true);
                Object obj = declaredField.get(captureRequest);
                if (obj instanceof ArraySet) {
                    Iterator it = ((ArraySet) obj).iterator();
                    while (it.hasNext()) {
                        Log.d("DumpMetadata", "request target-> " + it.next(), new Object[0]);
                    }
                }
            } catch (IllegalAccessException | NoSuchFieldException unused) {
                Log.d("DumpMetadata", "Exception when try to dump mSurfaceSet ", new Object[0]);
            }
            Log.d("DumpMetadata", String.format("%s total size: %d, request: %s", enumC0079a.name(), Integer.valueOf(captureRequest.getKeys().size()), captureRequest), new Object[0]);
            for (CaptureRequest.Key<?> key3 : captureRequest.getKeys()) {
                d(captureRequest.get(key3), map, atomicInteger, atomicInteger2, key3.getName(), sb2);
            }
        }
        Log.d("DumpMetadata", enumC0079a.name() + " total len = " + atomicInteger2, new Object[0]);
        for (Map.Entry entry : (List) map.entrySet().stream().filter(new B(1)).sorted(Map.Entry.comparingByValue(Comparator.reverseOrder())).collect(Collectors.toList())) {
            Log.d("DumpMetadata", enumC0079a.name() + " key: " + ((String) entry.getKey()) + ", len: " + entry.getValue(), new Object[0]);
        }
        if (b.b) {
            StringBuilder sb3 = new StringBuilder();
            File externalCacheDir = Global.getContext().getExternalCacheDir();
            Objects.requireNonNull(externalCacheDir);
            sb3.append(externalCacheDir.getAbsolutePath());
            sb3.append("/debug/memory/meta/");
            sb3.append(enumC0079a.name().toLowerCase());
            sb3.append("/");
            String string = sb3.toString();
            StringBuilder sbG = androidx.constraintlayout.core.a.g(string);
            sbG.append(enumC0079a.name().toLowerCase());
            sbG.append("_");
            sbG.append(str2);
            String string2 = sbG.toString();
            t.j(string);
            t.o(new File(string2), sb2.toString());
            Log.d("DumpMetadata", "metadata save path: " + string2, new Object[0]);
        }
        Log.d("DumpMetadata", "<<<<-----------------------------[" + enumC0079a.name() + "]" + str + "------------------------------------>>>>", new Object[0]);
    }

    public static void d(Object obj, HashMap map, AtomicInteger atomicInteger, AtomicInteger atomicInteger2, String str, StringBuilder sb2) {
        if (obj != null) {
            Pair pairO = d.o(obj);
            if (((Integer) pairO.second).intValue() > b) {
                map.put(str, (Integer) pairO.second);
            }
            String str2 = String.format(" %s - key: %s  len: %s  value: %s\n", atomicInteger, str, pairO.second, pairO.first);
            Log.d("DumpMetadata", str2, new Object[0]);
            atomicInteger2.addAndGet(((Integer) pairO.second).intValue());
            atomicInteger.incrementAndGet();
            sb2.append(str2);
        }
    }
}
