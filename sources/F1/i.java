package F1;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import com.android.camera.features.mode.polaroid.ImagePrinterManger;
import com.android.camera.module.VideoBase;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2607a;
    public final /* synthetic */ Uri b;

    public /* synthetic */ i(Uri uri, int i10) {
        this.f2607a = i10;
        this.b = uri;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ContentResolver contentResolver;
        switch (this.f2607a) {
            case 0:
                C0869h c0869h = ImagePrinterManger.f13167q;
                kotlin.jvm.internal.l.c(c0869h);
                ImagePrinterManger.f13154a.getClass();
                Context context = ImagePrinterManger.f13159i;
                if (context != null && (contentResolver = context.getContentResolver()) != null) {
                    contentResolver.registerContentObserver(this.b, true, c0869h);
                    break;
                }
                break;
            default:
                VideoBase.lambda$deleteCurrentVideo$15(this.b);
                break;
        }
    }
}
