package com.android.camera2.compat.theme.custom.mm.top;

import android.app.Activity;
import com.android.camera.guide.DualScreenManager;
import com.android.camera.log.Log;
import com.android.camera.storage.MigrateWorker;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.file.Path;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class M0 implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17344a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f17345c;

    public /* synthetic */ M0(int i10, Object obj, Object obj2) {
        this.f17344a = i10;
        this.f17345c = obj;
        this.b = obj2;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        switch (this.f17344a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                Activity activity = (Activity) ((WeakReference) this.f17345c).get();
                if (activity != null) {
                    if (activity.isFinishing() || activity.isDestroyed()) {
                        activity = null;
                    }
                    if (activity != null) {
                        activity.finishAndRemoveTask();
                    }
                }
                G0.b.b.a().a("mainScreen_finish", false);
                ((DualScreenManager) this.b).g(0, false);
                break;
            default:
                kotlin.jvm.internal.z zVar = (kotlin.jvm.internal.z) this.f17345c;
                MigrateWorker migrateWorker = (MigrateWorker) this.b;
                Path path = (Path) obj;
                try {
                    boolean z4 = zVar.f23421a;
                    File file = path.toFile();
                    kotlin.jvm.internal.l.e(file, "toFile(...)");
                    zVar.f23421a = l4.p.b(file, migrateWorker) & z4;
                } catch (IOException e) {
                    Log.w("PhotoDeferredWriter", "Failed to copy " + path.getFileName() + ": " + e.getMessage(), new Object[0]);
                }
                break;
        }
        return We.s.f9920a;
    }
}
