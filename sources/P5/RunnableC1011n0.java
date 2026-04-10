package P5;

import P9.r;
import V3.InterfaceC1069f0;
import android.graphics.Bitmap;
import android.view.View;
import com.android.camera.b;
import com.android.camera.fragment.BaseFilterItemAdapter;
import com.android.camera.log.Log;
import com.android.camera.module.VideoBase;
import com.android.camera.ui.ConfirmBar;
import com.android.camera2.compat.theme.custom.mm.mimoji.MimojiAvatarAdapterMM;
import com.google.android.exoplayer2.source.ads.ServerSideAdInsertionMediaSource;
import com.google.common.collect.ImmutableMap;
import com.xiaomi.engine.MiCameraAlgo;
import com.xiaomi.engine.PreProcessData;
import com.xiaomi.engine.TaskSession;
import com.xiaomi.mimoji.common.bean.AvatarItem;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import miuix.animation.internal.FolmeEngine;
import miuix.animation.listener.EngineListener;
import miuix.appcompat.app.AlertDialog;

/* JADX INFO: renamed from: P5.n0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC1011n0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7482a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f7483c;

    public /* synthetic */ RunnableC1011n0(int i10, Object obj, Object obj2) {
        this.f7482a = i10;
        this.b = obj;
        this.f7483c = obj2;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.exoplayer2.source.ads.ServerSideAdInsertionMediaSource.a(com.google.android.exoplayer2.source.ads.ServerSideAdInsertionMediaSource, com.google.common.collect.ImmutableMap):void */
    @Override // java.lang.Runnable
    public final void run() {
        TaskSession taskSessionI;
        Object obj = this.f7483c;
        Object obj2 = this.b;
        switch (this.f7482a) {
            case 0:
                P9.r rVarC = ((b.C0201b) obj2).c();
                if (rVarC == null) {
                    Log.w("LocalParallelService", "onPreCapture: null processor", new Object[0]);
                    return;
                }
                r.g gVar = rVarC.f7884o;
                gVar.getClass();
                if (MiCameraAlgo.getVersionCode() < 202109220) {
                    return;
                }
                StringBuilder sb2 = new StringBuilder("onPreCapture preProcessData = ");
                PreProcessData preProcessData = (PreProcessData) obj;
                sb2.append(preProcessData);
                Log.d("PostProcessor", sb2.toString(), new Object[0]);
                P9.l lVar = P9.r.this.b;
                if (lVar == null || (taskSessionI = lVar.i()) == null) {
                    return;
                }
                taskSessionI.preProcess(preProcessData);
                return;
            case 1:
                Bitmap bitmap = (Bitmap) obj2;
                String str = (String) obj;
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        bitmap.compress(Bitmap.CompressFormat.WEBP, 98, byteArrayOutputStream);
                        if (Ra.a.c(b6.e.f11369o, str, byteArrayOutputStream.toByteArray())) {
                            Log.d("MIVIWatermarkTag", "Write AI watermark to " + b6.e.f11369o, new Object[0]);
                        } else {
                            Log.e("MIVIWatermarkTag", "Failed to write watermark to " + b6.e.f11369o, new Object[0]);
                        }
                        byteArrayOutputStream.close();
                        return;
                    } finally {
                        try {
                            break;
                        } catch (Throwable th2) {
                        }
                    }
                } catch (IOException unused) {
                    Log.w("MIVIWatermarkTag", "Failed to get ai watermark webp data", new Object[0]);
                    return;
                }
            case 2:
                ((BaseFilterItemAdapter) obj2).lambda$setCloudAccessible$1((View) obj);
                return;
            case 3:
                ((VideoBase) obj2).lambda$showAlert$12((InterfaceC1069f0) obj);
                return;
            case 4:
                Runnable runnable = (Runnable) obj2;
                if (runnable != null) {
                    int i10 = ConfirmBar.e;
                    runnable.run();
                }
                AlertDialog alertDialog = ((ConfirmBar) obj).d;
                if (alertDialog != null) {
                    alertDialog.dismiss();
                    return;
                }
                return;
            case 5:
                ((MimojiAvatarAdapterMM.AvatarViewViewHolder) obj2).lambda$updateItemDownloadState$1((AvatarItem) obj);
                return;
            case 6:
                ((ServerSideAdInsertionMediaSource) obj2).lambda$setAdPlaybackStates$0((ImmutableMap) obj);
                return;
            default:
                ((FolmeEngine) obj2).lambda$addEngineListener$0((EngineListener) obj);
                return;
        }
    }
}
