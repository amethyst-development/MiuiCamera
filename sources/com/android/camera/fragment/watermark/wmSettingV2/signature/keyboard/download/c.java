package com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.download;

import A.N2;
import X2.h;
import com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.download.DownloadException;
import com.android.camera.log.Log;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import kotlin.jvm.internal.l;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f15320a;
    public File b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public File f15321c;
    public ResponseBody d;
    public boolean e;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final BufferedSource f15322a;
        public final BufferedSink b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Buffer f15323c;

        public a(BufferedSource source, BufferedSink sink) {
            Buffer buffer = sink.getBuffer();
            l.f(source, "source");
            l.f(sink, "sink");
            l.f(buffer, "buffer");
            this.f15322a = source;
            this.b = sink;
            this.f15323c = buffer;
        }
    }

    public final boolean a(h hVar, Response response) throws DownloadException, IOException {
        Log.d(this.f15320a, N2.g("beforeDownload in ", Thread.currentThread().getName()), new Object[0]);
        File file = this.f15321c;
        if (file == null) {
            l.n("destinationfile");
            throw null;
        }
        File parentFile = file.getParentFile();
        if (parentFile != null && ((!parentFile.exists() || !parentFile.isDirectory()) && !parentFile.mkdirs())) {
            throw new DownloadException("create folder failed", DownloadException.a.e.f15314a);
        }
        File file2 = this.f15321c;
        if (file2 == null) {
            l.n("destinationfile");
            throw null;
        }
        if (file2.exists()) {
            File file3 = this.f15321c;
            if (file3 == null) {
                l.n("destinationfile");
                throw null;
            }
            if (Eh.a.j(file3, hVar, response)) {
                Log.d(this.f15320a, "already download", new Object[0]);
                return true;
            }
            String str = this.f15320a;
            File file4 = this.f15321c;
            if (file4 == null) {
                l.n("destinationfile");
                throw null;
            }
            Log.w(str, String.format("output file: %s will be overwritten", Arrays.copyOf(new Object[]{file4.getName()}, 1)), new Object[0]);
            File file5 = this.f15321c;
            if (file5 == null) {
                l.n("destinationfile");
                throw null;
            }
            file5.delete();
            File file6 = this.b;
            if (file6 == null) {
                l.n("shadowFile");
                throw null;
            }
            b.b(file6);
        } else {
            File file7 = this.f15321c;
            if (file7 == null) {
                l.n("destinationfile");
                throw null;
            }
            b.d(file7).delete();
            File file8 = this.b;
            if (file8 == null) {
                l.n("shadowFile");
                throw null;
            }
            b.b(file8);
        }
        return false;
    }
}
