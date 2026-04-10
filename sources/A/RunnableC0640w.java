package A;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import com.android.camera.ActivityBase;
import com.android.camera.R;
import com.android.camera.features.mode.pro.rec.ProRecModule;
import com.android.camera.fragment.top.FragmentTopMenu;
import com.android.camera.fragment.watermark.wmSettingV2.signature.SignatureByHandActivity;
import com.android.camera.log.Log;
import com.android.camera.module.Camera2Module;
import com.android.camera2.compat.theme.custom.mm.top.MainTopBar;
import com.google.android.exoplayer2.audio.AudioRendererEventListener;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.offline.DownloadHelper;
import com.google.firebase.crashlytics.internal.common.CrashlyticsCore;
import com.xiaomi.mimoji.gif.FragmentGifEdit;
import com.xiaomi.renderengine.log.LogRE;
import ia.C2767a;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import o3.C3080c;
import org.apache.poi.openxml4j.opc.ContentTypes;
import v9.C3497a;

/* JADX INFO: renamed from: A.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0640w implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f414a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f415c;

    public /* synthetic */ RunnableC0640w(int i10, Object obj, Object obj2) {
        this.f414a = i10;
        this.b = obj;
        this.f415c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f415c;
        Object obj2 = this.b;
        switch (this.f414a) {
            case 0:
                int i10 = ActivityBase.f11951V0;
                ActivityBase activityBase = (ActivityBase) obj2;
                activityBase.getClass();
                C2767a.c(activityBase, 0, (L3.a) obj, "");
                break;
            case 1:
                Be.k kVar = (Be.k) obj2;
                if (kVar.f1144f != null) {
                    StringBuilder sb2 = new StringBuilder("Add local renderer ");
                    Me.t tVar = (Me.t) obj;
                    sb2.append(tVar);
                    LogRE.d("PreviewRenderEngine", sb2.toString());
                    ArrayList arrayList = kVar.f1124B;
                    if (!arrayList.contains(tVar)) {
                        arrayList.add(tVar);
                        if (kVar.f1140S) {
                            tVar.b(kVar);
                        }
                    }
                    break;
                }
                break;
            case 2:
                int i11 = SignatureByHandActivity.f15266p;
                ((SignatureByHandActivity) obj2).Li((Bitmap) obj);
                break;
            case 3:
                ((ProRecModule) obj2).lambda$onVideoCastStateChanged$5((Bundle) obj);
                break;
            case 4:
                if (((FragmentTopMenu) obj2).isAdded()) {
                    ((View) obj).sendAccessibilityEvent(128);
                }
                break;
            case 5:
                ((Camera2Module) obj2).lambda$onButtonStatusFocused$8((C3497a) obj);
                break;
            case 6:
                ((MainTopBar) obj2).lambda$onRatioClick$8((View) obj);
                break;
            case 7:
                ((AudioRendererEventListener.EventDispatcher) obj2).lambda$disabled$6((DecoderCounters) obj);
                break;
            case 8:
                ((DownloadHelper) obj2).lambda$prepare$3((DownloadHelper.Callback) obj);
                break;
            case 9:
                ((CrashlyticsCore) obj2).lambda$setUserId$4((String) obj);
                break;
            case 10:
                FragmentGifEdit fragmentGifEdit = (FragmentGifEdit) obj2;
                fragmentGifEdit.getClass();
                Intent intent = new Intent("android.intent.action.SEND");
                intent.putExtra("android.intent.extra.STREAM", (Uri) obj);
                intent.setType(ContentTypes.IMAGE_GIF);
                fragmentGifEdit.startActivity(Intent.createChooser(intent, fragmentGifEdit.getString(R.string.glq)));
                gd.g gVar = fragmentGifEdit.e;
                if (gVar != null) {
                    gVar.k(false);
                }
                break;
            case 11:
                ((hd.f) obj2).S();
                ((CountDownLatch) obj).countDown();
                break;
            default:
                C3080c.a aVar = (C3080c.a) obj2;
                aVar.getClass();
                c2.c cVar = (c2.c) obj;
                C3080c c3080c = (C3080c) cVar.f11636c;
                c3080c.getClass();
                Log.d(c3080c.f27054a, "processOperation done : " + aVar.f27061a, new Object[0]);
                Runnable runnable = (Runnable) cVar.b;
                if (runnable != null) {
                    runnable.run();
                }
                break;
        }
    }
}
