package Wb;

import Xb.t;
import android.app.Application;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import hf.C2712j;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes5.dex */
public final class b {
    @JacocoIgnore(ignore = false, key = "isSatFusionShotSupported", type = 2)
    public static boolean a(int i10, String str, byte[] bArr) {
        Application application = Global.getApplication();
        if (bArr != null && application != null) {
            try {
                FileOutputStream fileOutputStreamOpenFileOutput = application.openFileOutput(str, 0);
                try {
                    File fileStreamPath = application.getFileStreamPath(str);
                    String strE = t.e(bArr);
                    l.f(fileStreamPath, "<this>");
                    if (strE.equals(t.e(C2712j.L(fileStreamPath)))) {
                        if (fileOutputStreamOpenFileOutput != null) {
                            fileOutputStreamOpenFileOutput.close();
                        }
                        return true;
                    }
                    fileOutputStreamOpenFileOutput.write(bArr, 0, i10);
                    fileOutputStreamOpenFileOutput.close();
                    return true;
                } catch (Throwable th2) {
                    if (fileOutputStreamOpenFileOutput != null) {
                        try {
                            fileOutputStreamOpenFileOutput.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                    }
                    throw th2;
                }
            } catch (FileNotFoundException e) {
                Log.e("CalibrationUtil", "saveCameraCalibrationToFile: FileNotFoundException", e);
            } catch (IOException e2) {
                Log.e("CalibrationUtil", "saveCameraCalibrationToFile: IOException", e2);
            }
        }
        return false;
    }
}
