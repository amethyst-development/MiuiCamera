package m3;

import android.database.ContentObserver;
import android.net.Uri;
import androidx.annotation.Nullable;
import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes2.dex */
public final class y extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f24049a;

    static {
        String str = com.android.camera.litegallery.b.f15543a;
        f24049a = "LGal_".concat("RealJpegContentObserver");
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z4, @Nullable Uri uri) {
        super.onChange(z4, uri);
        Log.d(f24049a, "RealJpegContentObserver.onChange", new Object[0]);
    }
}
