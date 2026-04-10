package A;

import Be.k;
import android.content.Intent;
import android.media.AudioRecord;
import android.net.Uri;
import android.os.Trace;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.room.MultiInstanceInvalidationClient;
import androidx.room.RoomTrackingLiveData;
import com.android.camera.features.mode.doc.DocModule;
import com.android.camera.features.mode.pro.photo.ProModule;
import com.android.camera.fragment.FragmentMainContent;
import com.android.camera.fragment.aiwatermark.adapter.WatermarkAdapter;
import com.android.camera.fragment.clone.FragmentCloneProcess;
import com.android.camera.fragment.film.FragmentFilmDreamProcess;
import com.android.camera.fragment.watermark.wmSettingV2.WmSettingFragment;
import com.android.camera.log.Log;
import com.android.camera.module.SuperMoonModule;
import com.android.camera.ui.DragLayout;
import com.android.camera.ui.FocusView;
import com.android.camera.ui.MotionDetectionView;
import com.android.camera.ui.ZoomViewMM;
import com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCinemasterProcess;
import com.xiaomi.gl.MIGL;
import com.xiaomi.mimoji.common.fragment.bottomlist.FragmentMimojiBottomList;
import com.xiaomi.mimoji.common.module.MimojiVideoModule;
import com.xiaomi.renderengine.log.LogRE;
import ge.C2648c;
import ge.C2649d;
import java.lang.ref.WeakReference;
import o5.C3085a;
import o5.C3090f;
import o5.C3093i;
import rb.e;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Z implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f221a;
    public final /* synthetic */ Object b;

    public /* synthetic */ Z(Object obj, int i10) {
        this.f221a = i10;
        this.b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.room.MultiInstanceInvalidationClient.a(androidx.room.MultiInstanceInvalidationClient):void */
    /* JADX DEBUG: Class process forced to load method for inline: androidx.room.RoomTrackingLiveData.a(androidx.room.RoomTrackingLiveData):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.features.mode.doc.DocModule.Ii(android.net.Uri):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.features.mode.pro.photo.ProModule.Ni(com.android.camera.features.mode.pro.photo.ProModule):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.module.SuperMoonModule.K9(com.android.camera.module.SuperMoonModule):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.ui.DragLayout.a(com.android.camera.ui.DragLayout):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.xiaomi.mimoji.common.module.MimojiVideoModule.Zb(com.xiaomi.mimoji.common.module.MimojiVideoModule):void */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0223  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int iSkipFrameDrawnNum;
        S2 s22;
        S2 s23;
        switch (this.f221a) {
            case 0:
                C0537b0 c0537b0 = (C0537b0) this.b;
                synchronized (c0537b0) {
                    try {
                        Log.d("AudioCalculateDecibels", "E: release()", new Object[0]);
                        Log.d("AudioCalculateDecibels", "E: stopRecord()", new Object[0]);
                        AudioRecord audioRecord = c0537b0.d;
                        if (audioRecord != null && audioRecord.getState() == 1) {
                            c0537b0.d.stop();
                        }
                        c0537b0.f250a = null;
                        Log.d("AudioCalculateDecibels", "X: stopRecord()", new Object[0]);
                        AudioRecord audioRecord2 = c0537b0.d;
                        if (audioRecord2 != null && audioRecord2.getState() == 1) {
                            c0537b0.d.release();
                        }
                        c0537b0.d = null;
                        c0537b0.a();
                        Log.d("AudioCalculateDecibels", "X: release()", new Object[0]);
                    } finally {
                    }
                }
                return;
            case 1:
                Be.k kVar = (Be.k) this.b;
                kVar.i();
                kVar.j();
                return;
            case 2:
                k.a aVar = (k.a) this.b;
                aVar.getClass();
                Trace.beginSection("RenderEngine::startToDraw");
                MIGL.checkGlErrorAndExit("clear before draw!");
                synchronized (Be.k.this.f1154p) {
                    try {
                        Se.d dVar = Be.k.this.f1134M;
                        synchronized (dVar) {
                            int i10 = dVar.f8421a - 1;
                            dVar.f8421a = i10;
                            if (i10 < 0) {
                                dVar.f8421a = 0;
                            }
                            break;
                        }
                        if (Be.k.this.f1132J.get() == 0) {
                            Be.k.this.f();
                        }
                        Be.k kVar2 = Be.k.this;
                        C3085a c3085a = kVar2.f1157s;
                        if (c3085a == null) {
                            kVar2.j();
                        } else if (!c3085a.c()) {
                            WeakReference weakReference = (WeakReference) c3085a.f27113a;
                            if (weakReference.get() != null && (s23 = ((com.android.camera.ui.e0) weakReference.get()).B().f83y) != null) {
                                s23.prepareGL();
                            }
                        }
                    } finally {
                    }
                }
                Be.k kVar3 = Be.k.this;
                C3093i c3093i = kVar3.f1156r;
                C3085a c3085a2 = kVar3.f1157s;
                if (c3085a2 == null || !c3085a2.c()) {
                    iSkipFrameDrawnNum = 0;
                } else {
                    WeakReference weakReference2 = (WeakReference) c3085a2.f27113a;
                    if (weakReference2.get() != null && (s22 = ((com.android.camera.ui.e0) weakReference2.get()).B().f83y) != null) {
                        iSkipFrameDrawnNum = s22.skipFrameDrawnNum();
                    }
                }
                if (!Be.k.this.L && Be.k.this.f1132J.get() >= iSkipFrameDrawnNum) {
                    if (c3093i != null) {
                        com.android.camera.ui.d0 d0VarQ = ((C3090f) c3093i.f27145c).q();
                        if (d0VarQ != null) {
                            d0VarQ.n();
                        }
                        Log.d("StateListenerV2", "onFrameDrawn", new Object[0]);
                    }
                    Be.k.this.L = true;
                }
                if (c3093i != null) {
                    Be.k.this.f1132J.get();
                }
                if (Be.k.f1121V) {
                    Be.k kVar4 = Be.k.this;
                    if (kVar4.f1141T) {
                        C2649d c2649d = C2649d.a.f22288a;
                        C3093i c3093i2 = kVar4.f1156r;
                        if (c2649d.b == null) {
                            c2649d.b = new C2648c(c3093i2);
                        }
                        C2648c c2648c = c2649d.b;
                        c2648c.f22283c = C2649d.f22286c;
                        c2648c.a();
                    }
                }
                Trace.endSection();
                return;
            case 3:
                View view = (View) this.b;
                if (view instanceof ViewGroup) {
                    try {
                        int childCount = ((ViewGroup) view).getChildCount();
                        for (int i11 = 0; i11 < childCount; i11++) {
                            ((ViewGroup) view).getChildAt(i11).setPressed(false);
                        }
                        return;
                    } catch (Exception e) {
                        android.util.Log.e("HyperPopupWindow", "list onTouch error " + e);
                        return;
                    }
                }
                return;
            case 4:
                int i12 = WmSettingFragment.f15131B0;
                WmSettingFragment wmSettingFragment = (WmSettingFragment) this.b;
                wmSettingFragment.getClass();
                wmSettingFragment.f15132A0.launch(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
                return;
            case 5:
                ((ProModule) this.b).lambda$onPictureTakenFinished$8();
                return;
            case 6:
                Je.a aVar2 = (Je.a) this.b;
                aVar2.getClass();
                Trace.beginSection("PresentationRenderEngine::init");
                if (aVar2.f4073a == null) {
                    return;
                }
                aVar2.b = new Ke.a(De.e.f1974a);
                aVar2.f4074c = new Ge.h();
                LogRE.d("PresentationRenderEngine", "PresentationRenderEngine init");
                Trace.endSection();
                return;
            case 7:
                Oc.h hVar = (Oc.h) this.b;
                hVar.k(hVar.f6251q);
                return;
            case 8:
                ((P5.J0) this.b).z();
                return;
            case 9:
                WatermarkAdapter watermarkAdapter = (WatermarkAdapter) this.b;
                watermarkAdapter.f13516c.dismiss();
                watermarkAdapter.f13516c = null;
                return;
            case 10:
                FragmentMimojiBottomList fragmentMimojiBottomList = (FragmentMimojiBottomList) this.b;
                fragmentMimojiBottomList.f19379d0.f8611l = true;
                fragmentMimojiBottomList.yi(4);
                fragmentMimojiBottomList.f19399x.b(fragmentMimojiBottomList.f19379d0.f8604c);
                return;
            case 11:
                FragmentCloneProcess fragmentCloneProcess = (FragmentCloneProcess) this.b;
                fragmentCloneProcess.f13898r = false;
                if (fragmentCloneProcess.f13904y.getVisibility() == 0) {
                    fragmentCloneProcess.f13904y.setVisibility(4);
                }
                fragmentCloneProcess.f13904y.setTag(Boolean.FALSE);
                fragmentCloneProcess.f13904y.setText((CharSequence) null);
                Z2.b(fragmentCloneProcess.getDegree(), 0, fragmentCloneProcess.getActivity());
                return;
            case 12:
                MultiInstanceInvalidationClient.removeObserverRunnable$lambda$2((MultiInstanceInvalidationClient) this.b);
                return;
            case 13:
                RoomTrackingLiveData.invalidationRunnable$lambda$1((RoomTrackingLiveData) this.b);
                return;
            case 14:
                FragmentFilmDreamProcess fragmentFilmDreamProcess = (FragmentFilmDreamProcess) this.b;
                fragmentFilmDreamProcess.f14195j.setVisibility(0);
                fragmentFilmDreamProcess.f14196k.setVisibility(0);
                return;
            case 15:
                FocusView focusView = ((FragmentMainContent) this.b).f13369g;
                if (focusView != null) {
                    focusView.j(10);
                    return;
                }
                return;
            case 16:
                ((SuperMoonModule) this.b).lambda$notifyFirstFrameArrived$13();
                return;
            case 17:
                ((DragLayout) this.b).setState(3);
                return;
            case 18:
                MotionDetectionView.a(((MotionDetectionView) this.b).f16444e0);
                return;
            case 19:
                int i13 = ZoomViewMM.f16787s0;
                ((ZoomViewMM) this.b).sendAccessibilityEvent(128);
                return;
            case 20:
                ((FragmentCinemasterProcess) this.b).lambda$showExitDialog$26();
                return;
            case 21:
                ((MimojiVideoModule) this.b).addViewForGestureRecognize();
                return;
            case 22:
                DocModule.lambda$clearPrevDocPic$19((Uri) this.b);
                return;
            case 23:
                ((miuix.appcompat.app.d) this.b).invalidateOptionsMenu();
                return;
            case 24:
                e.f fVar = (e.f) this.b;
                synchronized (rb.e.this.f27929m) {
                    try {
                        for (rb.f fVar2 : rb.e.this.f27929m) {
                            if (fVar2 != null) {
                                fVar2.onServiceBind();
                            }
                        }
                    } finally {
                    }
                    break;
                }
                return;
            default:
                RecyclerView.ItemAnimator itemAnimator = ((RecyclerView) this.b).getItemAnimator();
                if (itemAnimator != null) {
                    itemAnimator.endAnimations();
                    return;
                }
                return;
        }
    }
}
