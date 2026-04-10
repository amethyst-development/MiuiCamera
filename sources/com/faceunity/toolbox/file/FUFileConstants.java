package com.faceunity.toolbox.file;

import A.P;
import Cg.p;
import android.os.Build;
import android.os.Environment;
import androidx.constraintlayout.core.a;
import java.io.File;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0012\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\n \u0006*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0007\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/faceunity/toolbox/file/FUFileConstants;", "", "()V", "DCIM_CUSTOM_DIR", "", "DCIM_FILE_PATH", "kotlin.jvm.PlatformType", "DCIM_PHOTO_DIR", "DCIM_VIDEO_DIR", "lib_toolbox_release"}, k = 1, mv = {1, 1, 15})
public final class FUFileConstants {
    public static String DCIM_CUSTOM_DIR;
    private static final String DCIM_FILE_PATH;
    public static String DCIM_PHOTO_DIR;
    public static String DCIM_VIDEO_DIR;
    public static final FUFileConstants INSTANCE = new FUFileConstants();

    /* JADX WARN: Removed duplicated region for block: B:22:0x00a7  */
    static {
        File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM);
        l.b(externalStoragePublicDirectory, "Environment.getExternalS…vironment.DIRECTORY_DCIM)");
        String path = externalStoragePublicDirectory.getPath();
        DCIM_FILE_PATH = path;
        String str = Build.FINGERPRINT;
        l.b(str, "Build.FINGERPRINT");
        if (!p.Q(str, "Flyme", false)) {
            Pattern patternCompile = Pattern.compile("Flyme", 2);
            String str2 = Build.DISPLAY;
            if (!patternCompile.matcher(str2).find()) {
                String str3 = Build.MANUFACTURER;
                l.b(str3, "Build.MANUFACTURER");
                if (p.Q(str3, "Meizu", false) || p.Q(str3, "MeiZu", false)) {
                    StringBuilder sbG = a.g(path);
                    String str4 = File.separator;
                    DCIM_PHOTO_DIR = P.f(sbG, str4, "Camera", str4);
                    DCIM_VIDEO_DIR = path + str4 + "Video" + str4;
                } else if (p.Q(str, "vivo", false) || Pattern.compile("vivo", 2).matcher(str2).find() || p.Q(str3, "vivo", false) || p.Q(str3, "Vivo", false)) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(Environment.getExternalStoragePublicDirectory("").toString());
                    String str5 = File.separator;
                    String strF = P.f(sb2, str5, "相机", str5);
                    DCIM_VIDEO_DIR = strF;
                    DCIM_PHOTO_DIR = strF;
                } else {
                    StringBuilder sbG2 = a.g(path);
                    String str6 = File.separator;
                    String strF2 = P.f(sbG2, str6, "Camera", str6);
                    DCIM_VIDEO_DIR = strF2;
                    DCIM_PHOTO_DIR = strF2;
                }
            }
        }
        StringBuilder sbG3 = a.g(path);
        String str7 = File.separator;
        DCIM_CUSTOM_DIR = P.f(sbG3, str7, "FaceUnity", str7);
    }

    private FUFileConstants() {
    }
}
