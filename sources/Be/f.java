package Be;

import A.M2;
import A.W3;
import Be.k;
import Eg.V;
import K4.v;
import Me.C0951s;
import P9.o;
import Xb.I;
import Xb.t;
import android.animation.TimeInterpolator;
import android.app.job.JobParameters;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraDevice;
import android.net.Uri;
import android.os.Trace;
import android.os.UserManager;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.HorizontalScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import com.android.camera.databinding.MarkTextEditDialogBinding;
import com.android.camera.features.mode.polaroid.ui.FragmentPolaroidReview;
import com.android.camera.fragment.beauty.SubEffectIndicatorLayout;
import com.android.camera.fragment.watermark.wmSettingV2.imageCrop.WmFragmentSignatureCrop;
import com.android.camera.fragment.watermark.wmSettingV2.preference.WmSignaturePreference;
import com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.dialog.TextEditDialog;
import com.android.camera.log.Log;
import com.android.camera.module.K;
import com.android.camera.statistic.SettingUploadJobService;
import com.android.camera.ui.ColorImageView;
import com.android.camera2.compat.theme.custom.mm.top.FragmentMiShotTopAlert;
import com.android.camera2.compat.theme.custom.mm.top.MainTopBar;
import com.google.common.util.concurrent.ListenableFuture;
import com.xiaomi.camera.mivi.util.LogPrefixUtil;
import com.xiaomi.renderengine.log.LogRE;
import e0.q;
import j6.C2802g;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import l0.C2862b;
import l4.C;
import l4.r;
import m0.C2940b;
import miuix.recyclerview.card.CardDefaultItemAnimator;
import o0.C3074b;
import q0.C3170a;
import yi.C3730c;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1110a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1111c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ f(int i10, Object obj, Object obj2) {
        this.f1110a = i10;
        this.b = obj;
        this.f1111c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o oVar;
        switch (this.f1110a) {
            case 0:
                C0951s c0951s = ((k) this.b).f1129G;
                boolean z4 = c0951s.f5544k;
                Rect rect = (Rect) this.f1111c;
                Rect rect2 = c0951s.f5546m;
                if (z4) {
                    rect2.set(rect);
                } else {
                    rect2.set(0, 0, c0951s.f5541h, c0951s.f5542i);
                }
                LogRE.d("PreviewRenderer", "setPreviewAreaParams " + rect);
                c0951s.f5547n.set(rect);
                return;
            case 1:
                k.a aVar = (k.a) this.b;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.f1111c;
                aVar.getClass();
                LogRE.c("PreviewRenderEngine", "wait lock " + surfaceTexture.getTimestamp());
                synchronized (k.this.f1154p) {
                    try {
                        if (k.this.f1144f != null) {
                            LogRE.c("PreviewRenderEngine", "before updateTexImage " + surfaceTexture.getTimestamp());
                            k.this.f1155q.f();
                            LogRE.c("PreviewRenderEngine", "after  updateTexImage " + surfaceTexture.getTimestamp());
                        }
                    } catch (IllegalStateException unused) {
                        LogRE.w("PreviewRenderEngine", "startToDraw: updateTexImage failed!");
                        Trace.endSection();
                        return;
                    } finally {
                    }
                }
                return;
            case 2:
                ((FragmentPolaroidReview) this.b).ke((Bitmap) this.f1111c);
                return;
            case 3:
                ((WmFragmentSignatureCrop) this.b).Ma((Uri) this.f1111c);
                return;
            case 4:
                ((K) this.b).x2(((StringBuilder) this.f1111c).toString());
                return;
            case 5:
                WmSignaturePreference wmSignaturePreference = (WmSignaturePreference) this.b;
                Context context = wmSignaturePreference.getContext();
                kotlin.jvm.internal.l.e(context, "getContext(...)");
                boolean zB = I.b(context);
                View view = (View) this.f1111c;
                if (zB) {
                    HorizontalScrollView horizontalScrollView = wmSignaturePreference.b;
                    if (horizontalScrollView != null) {
                        horizontalScrollView.smoothScrollTo(view.getLeft(), 0);
                        return;
                    } else {
                        kotlin.jvm.internal.l.n("mScrollView");
                        throw null;
                    }
                }
                HorizontalScrollView horizontalScrollView2 = wmSignaturePreference.b;
                if (horizontalScrollView2 != null) {
                    horizontalScrollView2.smoothScrollTo(view.getRight(), 0);
                    return;
                } else {
                    kotlin.jvm.internal.l.n("mScrollView");
                    throw null;
                }
            case 6:
                TextEditDialog textEditDialog = (TextEditDialog) this.b;
                int i10 = textEditDialog.f15299i;
                Q2.f fVar = (Q2.f) this.f1111c;
                if (i10 != fVar.f7990a) {
                    fVar.f7990a = i10;
                    textEditDialog.f15298h = false;
                    MarkTextEditDialogBinding markTextEditDialogBinding = textEditDialog.e;
                    kotlin.jvm.internal.l.c(markTextEditDialogBinding);
                    ViewGroup.LayoutParams layoutParams = markTextEditDialogBinding.f12843f.getLayoutParams();
                    layoutParams.height = i10;
                    MarkTextEditDialogBinding markTextEditDialogBinding2 = textEditDialog.e;
                    kotlin.jvm.internal.l.c(markTextEditDialogBinding2);
                    markTextEditDialogBinding2.f12843f.setLayoutParams(layoutParams);
                    return;
                }
                return;
            case 7:
                ((ca.f) this.b).f11757a.b((CameraDevice) this.f1111c, 231);
                return;
            case 8:
                int i11 = SubEffectIndicatorLayout.f13662m;
                if (((SubEffectIndicatorLayout) this.b).getVisibility() == 0) {
                    ((ColorImageView) this.f1111c).sendAccessibilityEvent(128);
                    return;
                }
                return;
            case 9:
                ((FragmentMiShotTopAlert) this.b).lambda$setAudioMapMoveVolumeValue$1((float[]) this.f1111c);
                return;
            case 10:
                ((MainTopBar) this.b).lambda$onMeterClick$10((View) this.f1111c);
                return;
            case 11:
                ConstraintTrackingWorker.setupAndRunConstraintTrackingWork$lambda$2((ConstraintTrackingWorker) this.b, (ListenableFuture) this.f1111c);
                return;
            case 12:
                int i12 = SettingUploadJobService.f15886a;
                SettingUploadJobService settingUploadJobService = (SettingUploadJobService) this.b;
                settingUploadJobService.getClass();
                Log.v("CameraSettingJob", "[WTP]onStartJob: E");
                C2802g.f23016a.getClass();
                UserManager userManager = (UserManager) C2802g.f23017c.a(C2802g.b[0]);
                if ((userManager != null ? userManager.isUserUnlocked() : false) && com.xiaomi.camera.cta.requester.c.c()) {
                    Z.a.g().p(System.currentTimeMillis(), "key_last_setting_update_time");
                    for (We.j jVar : Xe.m.A(new We.j(new K4.b(), "settings_common"), new We.j(new K4.a(), "settings_capture"), new We.j(new v(), "settings_video_record"), new We.j(new K4.d(), "setting_camera_preset"), new We.j(new K4.c(), "setting_external_device"))) {
                        Ib.i iVar = new Ib.i();
                        iVar.f3746a = "key_settings";
                        Ib.g gVar = new Ib.g();
                        gVar.f3742a = new LinkedHashMap();
                        gVar.b = new LinkedHashMap();
                        gVar.e = new LinkedHashMap();
                        iVar.b = gVar;
                        iVar.b((Ib.f) jVar.f9910a);
                        iVar.c(jVar.b, "attr_sub_module");
                        iVar.c("schedule", "attr_trigger_mode");
                        iVar.d();
                    }
                }
                settingUploadJobService.jobFinished((JobParameters) this.f1111c, false);
                SettingUploadJobService.a(settingUploadJobService.getApplicationContext());
                Log.v("CameraSettingJob", "[WTP]onStartJob: X");
                return;
            case 13:
                r rVar = (r) this.b;
                Uri uri = (Uri) this.f1111c;
                synchronized (rVar.f23482W.intern()) {
                    try {
                        String strG = t.g(new File(rVar.f23482W));
                        int priority = Thread.currentThread().getPriority();
                        Thread.currentThread().setPriority(10);
                        C3074b c3074bB = C2862b.b();
                        String str = rVar.f23482W;
                        c3074bB.getClass();
                        C2940b c2940bG = C3074b.G(str);
                        if (c2940bG != null && (oVar = rVar.d) != null) {
                            if (oVar.f7792t == 0) {
                                q qVarF = Z.a.f();
                                qVarF.B(qVarF.f21573r);
                            }
                            ((l4.j) rVar.b).n(new n4.c());
                            M2.g("PreviewSaveRequest", "PreviewSaveRequest: image save finished");
                            if (rVar.d != null) {
                                Log.i("PreviewSaveRequest", LogPrefixUtil.getPrefix("CAPTURE", 8, rVar.d.f7753W) + "image save finished, timestamp: " + rVar.d.e, new Object[0]);
                            } else {
                                Log.i("PreviewSaveRequest", "image save finished, mParallelTaskData is null", new Object[0]);
                            }
                            L3.l.g().c("shot_2_gallery");
                            L3.l.g().m("shot_thumbnail_gap");
                            if (uri != null) {
                                ((l4.j) rVar.b).o(2, uri, strG, rVar.f23500l, true);
                                o oVar2 = rVar.d;
                                if (oVar2 != null && oVar2.f7764f != 0) {
                                    String strValueOf = String.valueOf(V.n(System.currentTimeMillis() - rVar.d.f7764f));
                                    Ib.i iVar2 = new Ib.i();
                                    iVar2.f3746a = "key_camera_performance";
                                    Ib.g gVar2 = new Ib.g();
                                    gVar2.f3742a = new LinkedHashMap();
                                    gVar2.b = new LinkedHashMap();
                                    gVar2.e = new LinkedHashMap();
                                    iVar2.b = gVar2;
                                    iVar2.c(strValueOf, "attr_cost_time");
                                    iVar2.b(new Jb.b());
                                    iVar2.d();
                                }
                            } else {
                                Log.e("PreviewSaveRequest", "image save failed", new Object[0]);
                            }
                            C.g(rVar.f23492a);
                            if (rVar.d.f7799w0) {
                                C3170a.c(rVar.f23492a, c2940bG);
                            }
                            Thread.currentThread().setPriority(priority);
                            rVar.e = null;
                            o oVar3 = rVar.d;
                            if (oVar3 != null) {
                                oVar3.k();
                                rVar.d = null;
                            }
                            ((l4.j) rVar.b).q(rVar.f23496h);
                            return;
                        }
                        ((l4.j) rVar.b).i();
                        Log.w("PreviewSaveRequest", "save preview: task not existed! image maybe already saved", new Object[0]);
                        Thread.currentThread().setPriority(priority);
                        return;
                    } finally {
                    }
                }
            default:
                TimeInterpolator timeInterpolator = CardDefaultItemAnimator.f26388l;
                CardDefaultItemAnimator cardDefaultItemAnimator = (CardDefaultItemAnimator) this.b;
                cardDefaultItemAnimator.getClass();
                ArrayList<CardDefaultItemAnimator.b> arrayList = (ArrayList) this.f1111c;
                for (CardDefaultItemAnimator.b bVar : arrayList) {
                    RecyclerView.ViewHolder viewHolder = bVar.f26401a;
                    View view2 = viewHolder.itemView;
                    int i13 = bVar.d - bVar.b;
                    int i14 = bVar.e - bVar.f26402c;
                    if (i13 != 0) {
                        view2.animate().translationX(0.0f);
                    }
                    if (i14 != 0) {
                        view2.animate().translationY(0.0f);
                    }
                    ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
                    cardDefaultItemAnimator.f26395i.add(viewHolder);
                    viewPropertyAnimatorAnimate.setInterpolator(CardDefaultItemAnimator.f26389m);
                    viewPropertyAnimatorAnimate.setDuration(cardDefaultItemAnimator.getMoveDuration()).setListener(new C3730c(cardDefaultItemAnimator, viewHolder, i13, view2, i14, viewPropertyAnimatorAnimate)).start();
                }
                arrayList.clear();
                cardDefaultItemAnimator.f26392f.remove(arrayList);
                return;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ f(r rVar, W3 w32, Uri uri) {
        this.f1110a = 13;
        this.b = rVar;
        this.f1111c = uri;
    }
}
