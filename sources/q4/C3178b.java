package q4;

import A.N2;
import android.content.Context;
import android.net.Uri;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.os.storage.DiskInfo;
import android.os.storage.StorageManager;
import android.os.storage.VolumeInfo;
import android.text.TextUtils;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import java.io.File;
import java.io.IOException;
import java.util.List;
import l4.C;

/* JADX INFO: renamed from: q4.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3178b {
    @JacocoForceIgnore
    public static String a(String str) {
        StringBuilder sb2 = new StringBuilder("ExternalStorageState:");
        sb2.append(Environment.getExternalStorageState());
        sb2.append(";");
        while (!TextUtils.isEmpty(str) && !str.equals("/")) {
            File file = new File(str);
            sb2.append("path:");
            sb2.append(file.getPath());
            sb2.append(";exists:");
            sb2.append(file.exists());
            sb2.append(";canWrite:");
            sb2.append(file.canWrite());
            sb2.append(";canRead:");
            sb2.append(file.canRead());
            sb2.append(";");
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                str = parentFile.getPath();
            }
        }
        return sb2.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    @JacocoForceIgnore
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ParcelFileDescriptor b(Uri uri, String str) {
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = null;
        if (uri != null) {
            try {
                if (C.B(str)) {
                    parcelFileDescriptorOpenFileDescriptor = Global.getApplication().getContentResolver().openFileDescriptor(uri, "rw");
                } else if (str != null) {
                    C3177a.f27613a.getClass();
                    parcelFileDescriptorOpenFileDescriptor = Global.getApplication().getContentResolver().openFileDescriptor(Uri.fromFile(new File(str)), "rw");
                }
            } catch (IOException unused) {
                Log.e("FileXmUtil", N2.d(uri, " failed to get fd uri: "), new Object[0]);
            }
        }
        Log.e("FileXmUtil", " failed get fd null", new Object[0]);
        return parcelFileDescriptorOpenFileDescriptor;
    }

    public static String c(Context context) {
        List<VolumeInfo> volumes = ((StorageManager) context.getSystemService("storage")).getVolumes();
        if (volumes != null) {
            for (VolumeInfo volumeInfo : volumes) {
                if (volumeInfo.getType() == 0 && volumeInfo.isMountedWritable()) {
                    DiskInfo disk = volumeInfo.getDisk();
                    android.util.Log.d("VolumeCompat", "getSdcardPath: diskInfo = " + disk);
                    if (disk != null && disk.isSd()) {
                        break;
                    }
                }
            }
            volumeInfo = null;
        } else {
            volumeInfo = null;
        }
        android.util.Log.d("VolumeCompat", "getSdcardPath: sdcardVolume = " + volumeInfo);
        if (volumeInfo != null) {
            File path = volumeInfo.getPath();
            path = path != null ? path.getPath() : null;
            android.util.Log.v("VolumeCompat", "getSdcardPath sd=" + path);
        }
        return path;
    }
}
