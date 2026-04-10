package A3;

import A.C0587l0;
import A.C0642w1;
import Ab.a;
import S3.g;
import Te.a;
import V9.a;
import android.content.ContentValues;
import android.content.Context;
import android.graphics.Rect;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.view.TouchDelegate;
import androidx.room.InvalidationTracker;
import androidx.room.QueryInterceptorStatement;
import androidx.view.Lifecycle;
import androidx.view.LifecycleOwner;
import com.android.camera.fragment.beauty.BeautyJsonParamsFragment;
import com.android.camera.fragment.mode.FragmentMoreModeBase;
import com.android.camera.fragment.music.FragmentLiveMusicPager;
import com.android.camera.fragment.top.FragmentTopMenu;
import com.android.camera.fragment.watermark.wmSettingV2.WmSettingFragment;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.module.Camera2Module;
import com.android.camera2.compat.theme.custom.mm.friend.FragmentFriendHost;
import com.android.camera2.compat.theme.custom.mm.top.C1638v;
import com.faceunity.core.faceunity.FUSceneKit;
import com.google.android.exoplayer2.source.dash.DashMediaSource;
import com.miui.extravideoxmalgo.xaiomiAlogMedia.XiaomiAlgoDecoderAsync;
import com.xiaomi.Video2GifEditer.MediaProcess;
import com.xiaomi.camera.features.ocr.ui.fragments.FragmentOCR;
import com.xiaomi.gl.MIGL;
import com.xiaomi.milab.videosdk.XmsContext;
import com.xiaomi.mimoji.common.fragment.bottomlist.FragmentMimojiBottomList;
import com.xiaomi.mimoji.gif.GifEditLayout;
import com.xiaomi.renderengine.log.LogRE;
import g1.C2621b;
import gd.g;
import hd.C2701c;
import hd.f;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.locks.ReentrantLock;
import miuix.appcompat.internal.app.widget.ActionBarView;
import o5.C3090f;
import org.apache.poi.openxml4j.opc.ContentTypes;
import q4.C3179c;
import v3.C3477u;
import w7.C3593b;
import wh.C3608b;
import xa.C3629a;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f450a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C2(Object obj, int i10) {
        this.f450a = i10;
        this.b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.room.InvalidationTracker.a(androidx.room.InvalidationTracker):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.exoplayer2.source.dash.DashMediaSource.b(com.google.android.exoplayer2.source.dash.DashMediaSource):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.miui.extravideoxmalgo.xaiomiAlogMedia.XiaomiAlgoDecoderAsync.a(com.miui.extravideoxmalgo.xaiomiAlogMedia.XiaomiAlgoDecoderAsync):void */
    @Override // java.lang.Runnable
    public final void run() {
        Uri uri;
        int i10 = 8;
        int i11 = 13;
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = null;
        switch (this.f450a) {
            case 0:
                V3.s1 s1Var = ((G2) this.b).f480k;
                if (s1Var != null) {
                    s1Var.Hc();
                    return;
                }
                return;
            case 1:
                Log.d("CameraOpenObservable", "onDispose: listener: " + ((a.C0001a) ((Ab.f) this.b)).hashCode(), new Object[0]);
                return;
            case 2:
                Be.k kVar = (Be.k) this.b;
                kVar.getClass();
                LogRE.d("PreviewRenderEngine", "release start on GL Thread");
                Ce.a aVar = kVar.f1162x;
                if (aVar != null) {
                    aVar.e();
                    kVar.f1162x = null;
                }
                Ce.b bVar = kVar.f1163y;
                if (bVar != null) {
                    bVar.e();
                    kVar.f1164z.e();
                    kVar.f1163y = null;
                    kVar.f1164z = null;
                }
                Ke.a aVar2 = kVar.f1161w;
                if (aVar2 != null) {
                    aVar2.d();
                    kVar.f1161w = null;
                }
                Ke.a aVar3 = kVar.f1160v;
                if (aVar3 != null) {
                    aVar3.d();
                    kVar.f1160v = null;
                }
                ArrayList arrayList = kVar.f1124B;
                arrayList.forEach(new A.G0(i11));
                arrayList.clear();
                kVar.f1128F.d();
                ArrayList arrayList2 = kVar.f1125C;
                arrayList2.forEach(new C0587l0(16));
                arrayList2.clear();
                kVar.f1123A.a();
                Oe.a aVar4 = kVar.f1155q;
                aVar4.getClass();
                LogRE.d("SurfaceTextureWrapper", "release");
                Oe.b bVar2 = aVar4.f6267h;
                MIGL.glDeleteTexture(bVar2.b, "SyncOesTex");
                bVar2.b = 0;
                kVar.f1144f = null;
                LogRE.d("PreviewRenderEngine", "release end on GL Thread");
                return;
            case 3:
                int i12 = WmSettingFragment.f15131B0;
                WmSettingFragment wmSettingFragment = (WmSettingFragment) this.b;
                wmSettingFragment.getClass();
                LogU.i("WmSettingFragment", "onClick PermissionNotAskDialog cancel");
                wmSettingFragment.wi();
                wmSettingFragment.ri();
                return;
            case 4:
                Oc.h hVar = ((Rc.e) this.b).d;
                if (hVar != null) {
                    String str = hVar.f6230a;
                    ReentrantLock reentrantLock = hVar.f6256w;
                    try {
                        reentrantLock.lock();
                        Log.d(str, "release begin", new Object[0]);
                        hVar.l();
                        a.C0103a.f8632a.f();
                        XmsContext.getInstance().releaseGraphicBuffer(0);
                        XmsContext.getInstance().setPreviewRecordCallback(null, true);
                        XmsContext.getInstance().unRegisterMessageHandler();
                        T0.c cVar = hVar.f6229Z;
                        if (cVar != null) {
                            cVar.d();
                            hVar.f6229Z = null;
                        }
                        hVar.i(0);
                        Log.d(str, "release end", new Object[0]);
                        return;
                    } finally {
                        reentrantLock.unlock();
                    }
                }
                return;
            case 5:
                FragmentMimojiBottomList.Eg((FragmentMimojiBottomList) this.b);
                return;
            case 6:
                ((FragmentFriendHost) this.b).lambda$onStartError$20();
                return;
            case 7:
                ((InvalidationTracker) this.b).onAutoCloseCallback();
                return;
            case 8:
                QueryInterceptorStatement.executeUpdateDelete$lambda$1((QueryInterceptorStatement) this.b);
                return;
            case 9:
                ((BeautyJsonParamsFragment) this.b).f13600W.scroll(0, -1);
                return;
            case 10:
                FragmentTopMenu fragmentTopMenu = (FragmentTopMenu) this.b;
                fragmentTopMenu.f14802p0 = false;
                fragmentTopMenu.f14766W.dismiss();
                fragmentTopMenu.f14766W = null;
                return;
            case 11:
                ((DashMediaSource) this.b).startLoadingManifest();
                return;
            case 12:
                ((XiaomiAlgoDecoderAsync) this.b).lambda$stop$0();
                return;
            case 13:
                gd.g gVar = (gd.g) this.b;
                if (gVar.d(1)) {
                    HashMap map = new HashMap();
                    map.put("show_video_segment", String.valueOf(1));
                    MediaProcess.AddVideoSegmentFilter(gVar.f22253m, map);
                }
                if (gVar.d(4)) {
                    MediaProcess.AddReverseFilter();
                }
                GifEditLayout gifEditLayout = gVar.f22248h;
                if (gifEditLayout != null && !TextUtils.isEmpty(gifEditLayout.getResult())) {
                    HashMap map2 = new HashMap();
                    Log.d("MIMOJI_GifMediaPlayer", "subtile:" + gVar.f22248h.getResult(), new Object[0]);
                    map2.put("textname", gVar.f22248h.getResult());
                    map2.put("posx", "200");
                    map2.put("posy", "370");
                    map2.put("subtitle_width", "100");
                    map2.put("subtitle_height", "100");
                    map2.put("font_size", "36");
                    map2.put("font_path", Tc.t.e);
                    MediaProcess.AddSubtitleFilter(map2);
                }
                float f10 = gVar.d(8) ? 2.0f : 1.0f;
                String str2 = gVar.f22262w;
                String strB = Tc.t.b("MIMOJI_GIF", ContentTypes.EXTENSION_GIF);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(l4.C.f23452f);
                String strH = A.W.h(sb2, File.separator, strB);
                C3179c c3179c = new C3179c();
                Context context = gVar.d;
                Context applicationContext = context.getApplicationContext();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (applicationContext == null) {
                    Log.e("ImageFile", "NOT init", new Object[0]);
                    uri = null;
                } else {
                    if (c3179c.f27615a == null) {
                        c3179c.f27615a = new ContentValues();
                    }
                    c3179c.f27615a.put("title", strB);
                    c3179c.f27615a.put("datetaken", Long.valueOf(jCurrentTimeMillis));
                    c3179c.f27615a.put("mime_type", ContentTypes.IMAGE_GIF);
                    c3179c.f27615a.put("_display_name", strB);
                    c3179c.f27615a.put("relative_path", "DCIM/Camera/");
                    c3179c.f27615a.put("orientation", (Integer) 90);
                    c3179c.f27616c = applicationContext.getContentResolver().insert(l4.C.i(applicationContext, strH, false), c3179c.f27615a);
                    applicationContext.getContentResolver().notifyChange(c3179c.f27616c, null);
                    c3179c.b = strH;
                    uri = c3179c.f27616c;
                }
                g.a aVar5 = gVar.f22243a;
                aVar5.f22267a = c3179c;
                try {
                    try {
                        parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "rw", null);
                        if (parcelFileDescriptorOpenFileDescriptor != null) {
                            MediaProcess.ConvertGif(str2, parcelFileDescriptorOpenFileDescriptor.getFileDescriptor(), 20, 1500, 0L, 5000L, f10, aVar5);
                        }
                        break;
                    } catch (IOException e) {
                        Log.d("MIMOJI_GifMediaPlayer", "e:" + e.getMessage(), new Object[0]);
                        if (parcelFileDescriptorOpenFileDescriptor == null || parcelFileDescriptorOpenFileDescriptor.getFd() == -1) {
                            return;
                        }
                        Log.d("MIMOJI_GifMediaPlayer", "close pfd: " + parcelFileDescriptorOpenFileDescriptor.getFd(), new Object[0]);
                    }
                    if (parcelFileDescriptorOpenFileDescriptor == null || parcelFileDescriptorOpenFileDescriptor.getFd() == -1) {
                        return;
                    }
                    Log.d("MIMOJI_GifMediaPlayer", "close pfd: " + parcelFileDescriptorOpenFileDescriptor.getFd(), new Object[0]);
                    Ih.e.a(parcelFileDescriptorOpenFileDescriptor);
                    return;
                } catch (Throwable th2) {
                    if (parcelFileDescriptorOpenFileDescriptor != null && parcelFileDescriptorOpenFileDescriptor.getFd() != -1) {
                        Log.d("MIMOJI_GifMediaPlayer", "close pfd: " + parcelFileDescriptorOpenFileDescriptor.getFd(), new Object[0]);
                        Ih.e.a(parcelFileDescriptorOpenFileDescriptor);
                    }
                    throw th2;
                }
            case 14:
                f.a aVar6 = (f.a) this.b;
                aVar6.getClass();
                FUSceneKit.getInstance().addScene(hd.f.this.f22447e0.b, new C0642w1(aVar6));
                return;
            case 15:
                FragmentMoreModeBase.Ac((FragmentMoreModeBase) this.b);
                return;
            case 16:
                ActionBarView actionBarView = (ActionBarView) this.b;
                miuix.appcompat.internal.view.menu.action.c cVar2 = actionBarView.f25027P0;
                if (cVar2 == null || !cVar2.p()) {
                    return;
                }
                LifecycleOwner lifecycleOwner = actionBarView.f25074p0;
                if (lifecycleOwner != null ? lifecycleOwner.getLifecycle().getState().equals(Lifecycle.State.RESUMED) : true) {
                    return;
                }
                actionBarView.f25027P0.n(false);
                return;
            case 17:
                C3090f c3090f = (C3090f) this.b;
                O5.d dVar = c3090f.f27131o;
                if (dVar != null) {
                    dVar.h();
                    c3090f.f27131o.f();
                    c3090f.f27131o = null;
                    return;
                }
                return;
            case 18:
                FragmentLiveMusicPager fragmentLiveMusicPager = ((s2.d) this.b).f28128a;
                fragmentLiveMusicPager.Fb(fragmentLiveMusicPager.f14486k, 3);
                fragmentLiveMusicPager.f14489n.f28143f = 0L;
                return;
            case 19:
                float f11 = FragmentOCR.f18371h;
                ((FragmentOCR) this.b).Db();
                return;
            case 20:
                ((Camera2Module) this.b).getCameraManager().N().f6521a.b();
                return;
            case 21:
                C3477u c3477u = (C3477u) this.b;
                c3477u.getClass();
                Log.d("MultiCaptureManager", "resetUI: enter", new Object[0]);
                V3.B.impl().ifPresent(new C2621b(12));
                c3477u.d();
                g.a.f8386a.d(V3.T0.class).ifPresent(new i1.b(7));
                boolean z4 = C3593b.f29847h;
                C3593b c3593b = C3593b.C0436b.f29857a;
                if (c3593b.e.f4()) {
                    V3.L0.impl().ifPresent(new C1638v(i11));
                }
                if (c3593b.G0() && com.android.camera.data.data.o.S()) {
                    a.c.f9014k.b(false);
                }
                S3.b.impl().ifPresent(new C2701c(i10));
                return;
            case 22:
                C3608b c3608b = (C3608b) this.b;
                c3608b.getClass();
                c3608b.b.setTouchDelegate(new TouchDelegate(new Rect(0, 0, c3608b.b.getWidth(), c3608b.b.getHeight()), c3608b.f29957c));
                return;
            default:
                ya.f fVar = (ya.f) this.b;
                C3629a.C0446a c0446a = fVar.f30344l;
                if (c0446a != null) {
                    c0446a.f30015a.close();
                }
                Log.d(fVar.e(), "releaseQRCodeScanner: done", new Object[0]);
                return;
        }
    }
}
