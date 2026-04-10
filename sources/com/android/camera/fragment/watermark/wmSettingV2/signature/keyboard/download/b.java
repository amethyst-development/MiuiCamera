package com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.download;

import We.s;
import com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.download.DownloadException;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Arrays;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
public final class b {
    public static final File a(X2.a aVar) throws DownloadException {
        if (aVar.f10028c.length() != 0) {
            String str = aVar.b;
            if (str.length() != 0) {
                return new File(str);
            }
        }
        throw new DownloadException("Task is Empty, get relevant file failed", DownloadException.a.e.f15314a);
    }

    public static void b(File file) throws DownloadException, IOException {
        l.f(file, "<this>");
        file.delete();
        if (!file.createNewFile()) {
            throw new DownloadException(String.format("create file:[%s] failed!", Arrays.copyOf(new Object[]{file.getName()}, 1)), DownloadException.a.e.f15314a);
        }
        new RandomAccessFile(file, "rw").setLength(0L);
        s sVar = s.f9920a;
    }

    public static final File c(File file) {
        return new File(androidx.concurrent.futures.a.g(file.getCanonicalPath(), ".download"));
    }

    public static final File d(File file) {
        l.f(file, "<this>");
        return new File(androidx.concurrent.futures.a.g(file.getCanonicalPath(), ".tmp"));
    }
}
