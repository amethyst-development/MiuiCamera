package com.iqiyi.android.qigsaw.core.common;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class OEMCompat {
    private static final String TAG = "Split.OEMCompat";

    public static boolean checkOatFile(@NonNull File file) {
        try {
            if (SplitElfFile.getFileTypeByMagic(file) != 1) {
                return false;
            }
            try {
                FileUtil.closeQuietly(new SplitElfFile(file));
                return true;
            } catch (Throwable unused) {
                try {
                    SplitLog.e(TAG, "final parallel dex optimizer file %s is not elf format, return false", file.getName());
                    return false;
                } finally {
                    FileUtil.closeQuietly(null);
                }
            }
        } catch (IOException unused2) {
            return true;
        }
    }

    public static File getOatFilePath(@NonNull File file, @NonNull File file2) {
        String name = file.getName();
        if (!name.endsWith(SplitConstants.DOT_DEX)) {
            int iLastIndexOf = name.lastIndexOf(".");
            if (iLastIndexOf < 0) {
                name = name.concat(SplitConstants.DOT_DEX);
            } else {
                name = name.substring(0, iLastIndexOf) + SplitConstants.DOT_DEX;
            }
        }
        return new File(file2, name);
    }

    public static boolean isSpecialManufacturer() {
        return false;
    }

    public static boolean shouldCheckOatFileInCurrentSys() {
        return false;
    }
}
