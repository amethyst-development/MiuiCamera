package A;

import Gc.e;
import S3.g;
import V3.InterfaceC1106y0;
import android.widget.TextView;
import androidx.room.MultiInstanceInvalidationClient;
import androidx.room.RoomTrackingLiveData;
import com.android.camera.ActivityBase;
import com.android.camera.R;
import com.android.camera.fragment.FragmentTimerCapture;
import com.android.camera.fragment.aiwatermark.adapter.WatermarkAdapter;
import com.android.camera.fragment.subtitle.FragmentSubtitle;
import com.android.camera.fragment.top.FragmentTopAlert;
import com.android.camera.fragment.top.FragmentTopConfig;
import com.android.camera.fragment.top.FragmentTopMenu;
import com.android.camera.log.Log;
import com.android.camera.module.Camera2Module;
import com.android.camera.module.CloneModule;
import com.android.camera.module.DollyZoomModule;
import com.android.camera.module.VideoModule;
import com.android.camera.ui.AbstractC1571c;
import com.android.camera.ui.TopAlertSlideSwitchButton;
import com.android.camera.ui.ZoomViewMM;
import com.android.camera2.compat.theme.custom.mm.aid.FriendStreamTextureView;
import com.android.camera2.compat.theme.custom.mm.friend.FragmentFriendHost;
import com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper;
import com.google.android.material.search.SearchView;
import com.google.firebase.installations.FirebaseInstallations;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.microfilm.vlog.mode.LiveModuleSubVV;
import com.xiaomi.mimoji.common.module.MimojiModule;
import com.xiaomi.mimoji.mimojifu2.ui.fragment.FragmentFu2Emoticon;
import io.reactivex.disposables.CompositeDisposable;
import miuix.appcompat.app.AlertDialog;
import na.C3028d;

/* JADX INFO: renamed from: A.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0571i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f315a;
    public final /* synthetic */ Object b;

    public /* synthetic */ RunnableC0571i(Object obj, int i10) {
        this.f315a = i10;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC1571c.a aVar;
        Object obj = this.b;
        switch (this.f315a) {
            case 0:
                int i10 = ActivityBase.f11951V0;
                ActivityBase activityBase = (ActivityBase) obj;
                activityBase.getClass();
                Log.v("ActivityBase", "[WTP] createPreviewSurface: E");
                Be.k kVar = activityBase.f11988k0.f27132p;
                kVar.getClass();
                kVar.k(new RunnableC0621s0(kVar, 3));
                Log.v("ActivityBase", "[WTP] createPreviewSurface: X");
                break;
            case 1:
                FragmentSubtitle fragmentSubtitle = (FragmentSubtitle) obj;
                if (fragmentSubtitle.isAdded()) {
                    b4.e(fragmentSubtitle.getContext(), fragmentSubtitle.getResources().getString(C3028d.live_sticker_network_error_hint), false);
                }
                break;
            case 2:
                F3.o oVar = (F3.o) obj;
                oVar.getClass();
                Log.v("PreFixCamera2Setup", "[WTP]notifyModeAndFacing: E");
                C0535a3.y(oVar.f2701g, Global.getApplication(), com.android.camera.data.data.h.o0() ? 1 : oVar.f2700f);
                Log.v("PreFixCamera2Setup", "[WTP]notifyModeAndFacing: X");
                break;
            case 3:
                e.a aVar2 = ((Fc.l) obj).f2862f;
                break;
            case 4:
                ((O5.k) obj).f6013q.setVisibility(0);
                break;
            case 5:
                Oc.h hVar = (Oc.h) obj;
                hVar.k(hVar.f6251q);
                break;
            case 6:
                WatermarkAdapter watermarkAdapter = (WatermarkAdapter) obj;
                AlertDialog alertDialog = watermarkAdapter.f13516c;
                if (alertDialog != null) {
                    alertDialog.dismiss();
                    watermarkAdapter.f13516c = null;
                }
                break;
            case 7:
                ((FragmentFriendHost) obj).lambda$handleTimeBurst$4();
                break;
            case 8:
                W2.c cVar = (W2.c) obj;
                cVar.getClass();
                try {
                    cVar.f();
                    Log.d("DialogFontMenu", "requestTextList font fetch success", new Object[0]);
                } catch (Exception e) {
                    Log.e("DialogFontMenu", "requestTextList: ", e);
                    return;
                }
                break;
            case 9:
                MultiInstanceInvalidationClient.setUpRunnable$lambda$1((MultiInstanceInvalidationClient) obj);
                break;
            case 10:
                RoomTrackingLiveData.refreshRunnable$lambda$0((RoomTrackingLiveData) obj);
                break;
            case 11:
                ((FragmentTimerCapture) obj).getBaseModule().ifPresent(new Wc.a(8));
                break;
            case 12:
                ((FragmentTopAlert) obj).lambda$new$20();
                break;
            case 13:
                ((FragmentTopConfig) obj).f14730p.sendAccessibilityEvent(128);
                break;
            case 14:
                FragmentTopMenu.Gd((FragmentTopMenu) obj);
                break;
            case 15:
                ((V3.P0) obj).k7();
                break;
            case 16:
                ((Camera2Module) obj).lambda$doLaterReleaseCheckTexture$16();
                break;
            case 17:
                ((CloneModule) obj).lambda$onInactive$10();
                break;
            case 18:
                ((DollyZoomModule) obj).cancelVideoCountDown();
                break;
            case 19:
                ((VideoModule) obj).lambda$onCameraAbnormal$57();
                break;
            case 20:
                TopAlertSlideSwitchButton topAlertSlideSwitchButton = (TopAlertSlideSwitchButton) obj;
                topAlertSlideSwitchButton.getChildAt(topAlertSlideSwitchButton.f16692h).setSelected(true);
                if (topAlertSlideSwitchButton.getChildAt(topAlertSlideSwitchButton.f16692h) instanceof TextView) {
                    ((TextView) topAlertSlideSwitchButton.getChildAt(topAlertSlideSwitchButton.f16692h)).setTextColor(topAlertSlideSwitchButton.f16689c);
                    topAlertSlideSwitchButton.getChildAt(topAlertSlideSwitchButton.f16692h).invalidate();
                }
                break;
            case 21:
                int i11 = ZoomViewMM.f16787s0;
                ZoomViewMM zoomViewMM = (ZoomViewMM) obj;
                if (zoomViewMM.f16833a == 0 && (aVar = zoomViewMM.b) != null) {
                    zoomViewMM.setContentDescriptionAddValue(aVar.getSelectTip());
                    if (C0628t2.f402f.d && zoomViewMM.isShown()) {
                        zoomViewMM.announceForAccessibility(zoomViewMM.getContentDescription());
                        break;
                    }
                }
                break;
            case 22:
                ((FriendStreamTextureView.DisplayActionOnVideoListener) obj).onStreamingError();
                break;
            case 23:
                ((HlsSampleStreamWrapper.Callback) obj).onPrepared();
                break;
            case 24:
                ((SearchView) obj).lambda$clearFocusAndHideKeyboard$9();
                break;
            case 25:
                ((FirebaseInstallations) obj).lambda$getId$1();
                break;
            case 26:
                ((LiveModuleSubVV) obj).lambda$showAuthError$3();
                break;
            case 27:
                ((MimojiModule) obj).lambda$onReviewDoneClicked$16();
                break;
            case 28:
                CompositeDisposable compositeDisposable = FragmentFu2Emoticon.f19555W;
                b4.c(((FragmentFu2Emoticon) obj).getContext(), R.string.gtr, false);
                break;
            default:
                gd.g gVar = (gd.g) obj;
                gVar.getClass();
                InterfaceC1106y0 interfaceC1106y0 = (InterfaceC1106y0) g.a.f8386a.c(InterfaceC1106y0.class);
                if (interfaceC1106y0 != null) {
                    interfaceC1106y0.ta();
                }
                gVar.k(false);
                break;
        }
    }
}
