package a6;

import Bg.l;
import P5.C0998h;
import W0.C1110b;
import W0.x;
import W0.y;
import Wb.f;
import a6.C1162a;
import android.app.Application;
import com.android.camera.effect.EffectController;
import com.android.camera.log.Log;
import com.faceunity.toolbox.media.FUMediaConstants;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.cloudfilter.entity.CloudFilterItem;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.utils.OpenGl3dUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Paths;
import w7.C3593b;

/* JADX INFO: renamed from: a6.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1164c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f10706a = f.c("camera.preview.debug.lut", false);

    public static void a(int i10) {
        int i11;
        C1110b c1110bB;
        int i12 = P0.d.f6479w;
        if (i10 == i12 || i10 == P0.d.f6466Y || i10 == (i11 = P0.d.f6481y) || i10 == P0.d.f6464V || i10 == P0.d.f6465W) {
            return;
        }
        EffectController.q().getClass();
        String strValueOf = "";
        if (i10 != i12 || i10 != i11) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.C1();
            CloudFilterItem cloudFilterItemA = P0.f.a(i10);
            if (cloudFilterItemA != null) {
                strValueOf = String.valueOf(cloudFilterItemA.getFilterId());
            } else {
                int i13 = i10 & 65535;
                if (i13 > -1 && i13 < y.values().length && (c1110bB = x.b(y.values()[i13], false, EffectController.q().g(), 100)) != null) {
                    strValueOf = c1110bB.f9473j;
                }
            }
        }
        b(strValueOf);
    }

    public static void b(final String str) {
        if (!C1162a.C0162a.f10703a.f10702a.add(str) || f10706a) {
            return;
        }
        final String str2 = C0998h.t(F3.f.T().P()).floatValue() < 3.001f ? "/mnt/vendor/persist/camera/" : "/data/vendor/camera/";
        final String strG = androidx.concurrent.futures.a.g(str, FUMediaConstants.IMAGE_FORMAT_PNG);
        l.u(CameraSchedulers.sCameraWorkScheduler, new Runnable() { // from class: a6.b
            @Override // java.lang.Runnable
            public final void run() {
                String str3 = str;
                String str4 = str2;
                String str5 = strG;
                Application application = Global.getApplication();
                InputStream inputStreamOpenRawResource = null;
                try {
                    try {
                        try {
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            try {
                                boolean z4 = C3593b.f29847h;
                                C3593b.C0436b.f29857a.C1();
                                CloudFilterItem cloudFilterItemA = str3.matches("\\d+") ? P0.f.a(Integer.valueOf(str3).intValue()) : null;
                                if (cloudFilterItemA != null && (inputStreamOpenRawResource = Files.newInputStream(Paths.get(OpenGl3dUtils.b(application, Integer.valueOf(Integer.parseInt(str3) & 4095)), new String[0]), new OpenOption[0])) == null) {
                                    inputStreamOpenRawResource = Files.newInputStream(Paths.get(OpenGl3dUtils.b(application, Integer.valueOf(Integer.parseInt(str3))), new String[0]), new OpenOption[0]);
                                }
                                if (cloudFilterItemA == null) {
                                    int identifier = application.getResources().getIdentifier(str3, "raw", application.getPackageName());
                                    if (identifier > 0) {
                                        inputStreamOpenRawResource = application.getResources().openRawResource(identifier);
                                    } else {
                                        Log.e("MIVILutSaver", "lutName :".concat(str3), new Object[0]);
                                    }
                                }
                                if (inputStreamOpenRawResource != null) {
                                    byte[] bArr = new byte[4096];
                                    while (true) {
                                        int i10 = inputStreamOpenRawResource.read(bArr);
                                        if (i10 == -1) {
                                            break;
                                        } else {
                                            byteArrayOutputStream.write(bArr, 0, i10);
                                        }
                                    }
                                    byteArrayOutputStream.flush();
                                    if (!Ra.a.c(str4, str5, byteArrayOutputStream.toByteArray())) {
                                        Log.e("MIVILutSaver", "Failed to write Lut to persist dir", new Object[0]);
                                        C1162a.C0162a.f10703a.f10702a.remove(str3);
                                    }
                                }
                                byteArrayOutputStream.close();
                                if (inputStreamOpenRawResource != null) {
                                    inputStreamOpenRawResource.close();
                                }
                            } catch (Throwable th2) {
                                try {
                                    byteArrayOutputStream.close();
                                } catch (Throwable th3) {
                                    th2.addSuppressed(th3);
                                }
                                throw th2;
                            }
                        } catch (IOException e) {
                            Log.e("MIVILutSaver", "saveLutToCameraFileDir - Failed to close writer.", e);
                        }
                    } catch (IOException e2) {
                        Log.w("MIVILutSaver", e2);
                        if (0 != 0) {
                            inputStreamOpenRawResource.close();
                        }
                    }
                } catch (Throwable th4) {
                    if (0 != 0) {
                        try {
                            inputStreamOpenRawResource.close();
                        } catch (IOException e4) {
                            Log.e("MIVILutSaver", "saveLutToCameraFileDir - Failed to close writer.", e4);
                        }
                    }
                    throw th4;
                }
            }
        });
    }
}
