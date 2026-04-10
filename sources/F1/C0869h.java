package F1;

import Eg.C0833f;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import com.android.camera.features.mode.polaroid.ImagePrinterManger;

/* JADX INFO: renamed from: F1.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0869h extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImagePrinterManger f2606a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0869h(Handler handler, ImagePrinterManger uriChangeListener) {
        super(handler);
        kotlin.jvm.internal.l.f(handler, "handler");
        kotlin.jvm.internal.l.f(uriChangeListener, "uriChangeListener");
        this.f2606a = uriChangeListener;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z4, Uri uri) {
        super.onChange(z4, uri);
        if (uri != null) {
            this.f2606a.getClass();
            Context context = ImagePrinterManger.f13159i;
            if (context != null) {
                ImagePrinterManger.f13154a.getClass();
                A aE = ImagePrinterManger.e();
                if (uri.equals(aE.f2541i.b) && !com.android.camera.litegallery.b.e(context, uri)) {
                    C0833f.b(ImagePrinterManger.f13157g, null, new p(context, uri, aE, null), 3);
                }
            }
        }
    }
}
