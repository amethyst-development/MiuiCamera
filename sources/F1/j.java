package F1;

import A.C0555e3;
import A.O;
import A.W;
import V3.InterfaceC1087o0;
import V3.e1;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.usb.UsbManager;
import android.os.Handler;
import android.os.HandlerThread;
import com.android.camera.features.mode.polaroid.ImagePrinterManger;
import com.android.camera.litegallery.GalleryContainerManager;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.top.C1615j;
import com.xiaomi.camera.basic.Global;
import j6.C2796a;
import java.io.File;
import java.io.IOException;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2608a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [Qc.e.a(int, android.view.View):void, com.android.camera.features.mode.polaroid.ImagePrinterManger.onResume(androidx.lifecycle.LifecycleOwner):void, com.android.camera.litegallery.GalleryContainerManager.n(com.android.camera.litegallery.a, androidx.fragment.app.FragmentActivity):void, com.android.camera.module.Camera2Module.multiCapture():boolean, y3.a.i(boolean):void] */
    public /* synthetic */ j(int i10) {
        this.f2608a = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2608a) {
            case 0:
                ImagePrinterManger imagePrinterManger = ImagePrinterManger.f13154a;
                Application application = Global.getApplication();
                kotlin.jvm.internal.l.e(application, "getApplication(...)");
                ImagePrinterManger imagePrinterManger2 = ImagePrinterManger.f13154a;
                imagePrinterManger2.getClass();
                if (ImagePrinterManger.e || !C3593b.C0436b.f29857a.L0()) {
                    Log.w("ImagePrinterManger", O.b("init ", ImagePrinterManger.e), new Object[0]);
                } else {
                    Context applicationContext = application.getApplicationContext();
                    if (applicationContext != null) {
                        Object systemService = applicationContext.getSystemService("usb");
                        kotlin.jvm.internal.l.d(systemService, "null cannot be cast to non-null type android.hardware.usb.UsbManager");
                        ImagePrinterManger.f13155c = (UsbManager) systemService;
                        PendingIntent.getBroadcast(applicationContext, 0, new Intent("com.usb.printer.USB_PERMISSION"), 67108864);
                        Ia.b bVar = new Ia.b(applicationContext);
                        Ja.d dVar = bVar.f3739a;
                        dVar.getClass();
                        dVar.b = imagePrinterManger2;
                        ImagePrinterManger.d = bVar;
                        HandlerThread handlerThread = new HandlerThread("InstantPhotoImageObserver");
                        handlerThread.start();
                        ImagePrinterManger.f13166p = new Handler(handlerThread.getLooper());
                        Handler handler = ImagePrinterManger.f13166p;
                        kotlin.jvm.internal.l.c(handler);
                        ImagePrinterManger.f13167q = new C0869h(handler, imagePrinterManger2);
                        ImagePrinterManger.e = true;
                    } else {
                        applicationContext = null;
                    }
                    ImagePrinterManger.f13159i = applicationContext;
                }
                Context context = ImagePrinterManger.f13159i;
                if (context != null) {
                    IntentFilter intentFilter = new IntentFilter("com.usb.printer.USB_PERMISSION");
                    intentFilter.addAction("android.hardware.usb.action.USB_DEVICE_DETACHED");
                    intentFilter.addAction("android.hardware.usb.action.USB_DEVICE_ATTACHED");
                    context.registerReceiver(ImagePrinterManger.f13164n, intentFilter, C2796a.d());
                    ImagePrinterManger.f13156f = true;
                }
                if (ImagePrinterManger.c()) {
                    Log.d("ImagePrinterManger", "has connected when init: ", new Object[0]);
                    if (ImagePrinterManger.f13162l != null) {
                        Ag.c.j(false);
                    }
                } else if (!e0.p.f21552j && ImagePrinterManger.f13162l != null) {
                    Ag.c.z();
                }
                break;
            case 1:
                if (Qc.w.f8085g != null) {
                    try {
                        C0555e3.d(Qc.w.f8085g, new File(W.h(new StringBuilder(), Oc.a.e, "fvMusic.json")));
                    } catch (IOException unused) {
                        Log.e("MusicUtils", "restoreFavoriteMusic error ", new Object[0]);
                        return;
                    }
                    break;
                }
                break;
            case 2:
                Log.d(GalleryContainerManager.f15485s, "showDeleteDialog onClick negative", new Object[0]);
                break;
            case 3:
                InterfaceC1087o0.impl().ifPresent(new C1615j(16));
                Log.d("MultiCaptureManager", "force hidden trace focus view when burst capture", new Object[0]);
                break;
            default:
                e1.impl().ifPresent(new C1615j(19));
                break;
        }
    }
}
