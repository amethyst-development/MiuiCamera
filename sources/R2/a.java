package R2;

import We.j;
import Xe.F;
import android.os.Environment;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Map<String, String> f8141a = F.I(new j("Range", "bytes=0-"));
    public static final ThreadPoolExecutor b;

    static {
        Environment.getDownloadCacheDirectory().getPath();
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        b = new ThreadPoolExecutor(iAvailableProcessors, iAvailableProcessors, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new S2.c(), new ThreadPoolExecutor.DiscardOldestPolicy());
    }
}
