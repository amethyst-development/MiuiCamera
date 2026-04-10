package L3;

import A.X;
import android.app.Application;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import com.android.camera.log.LogK;
import com.xiaomi.camera.basic.Global;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends X9.b<String> {
    public static volatile c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f4717c;

    static {
        int length;
        String strB = Wb.f.b("ro.boot.hwc", "undefine");
        char[] charArray = Wb.f.b("ro.ril.oem.sno", "null").toCharArray();
        Arrays.sort(charArray);
        String strValueOf = String.valueOf(charArray);
        try {
            length = ((CameraManager) Global.getApplication().getSystemService("camera")).getCameraIdList().length;
        } catch (CameraAccessException unused) {
            LogK.e("CameraCache", "CameraCache checkCameraIdList occur CameraAccessException");
            length = Integer.MAX_VALUE;
        }
        StringBuilder sb2 = new StringBuilder();
        X.o(sb2, Build.DEVICE, "_", strB, "_");
        sb2.append(strValueOf);
        sb2.append("_");
        sb2.append(length);
        sb2.append("_camera_cache");
        f4717c = sb2.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public c() {
        Application application = Global.getApplication();
        Global.getApplication();
        super(new X9.d(application, f4717c, 0));
    }

    public static c c() {
        if (b == null) {
            synchronized (c.class) {
                try {
                    if (b == null) {
                        b = new c();
                    }
                } finally {
                }
            }
        }
        return b;
    }
}
