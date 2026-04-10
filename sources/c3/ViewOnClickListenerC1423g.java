package c3;

import A.O;
import F0.i;
import L3.l;
import Ui.j;
import V3.InterfaceC1108z0;
import android.view.View;
import com.android.camera.Camera;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.android.camera.fragment.modeselector.FragmentModeSelector;
import com.android.camera.fragment.zoomring.ZoomRingView;
import com.android.camera.log.LogU;
import com.android.camera.ui.ModeSelectView;
import com.android.camera2.compat.theme.custom.mm.cinemaster.view.CinePopupConnectView;
import s0.C3294f;
import w7.C3593b;

/* JADX INFO: renamed from: c3.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC1423g implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11657a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ViewOnClickListenerC1423g(Object obj, int i10) {
        this.f11657a = i10;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f9  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        switch (this.f11657a) {
            case 0:
                ZoomRingView.ZoomRingAdapter zoomRingAdapter = (ZoomRingView.ZoomRingAdapter) this.b;
                ZoomRingView zoomRingView = ZoomRingView.this;
                Object tag = view.getTag();
                boolean z4 = C3593b.f29847h;
                int i10 = C3593b.C0436b.f29857a.i();
                if (tag != null) {
                    i10 = ((Integer) tag).intValue();
                }
                int i11 = i10;
                LogU.i("ZoomRingView", "click focal length " + i11 + "mm");
                if (zoomRingView.f15387n && zoomRingView.f15381h != i11) {
                    ZoomRingView.this.c(i11, 10, true, true, true);
                    int[] iArrCalculateDistanceToFinalSnap = zoomRingView.f15378c.calculateDistanceToFinalSnap(zoomRingView.b, view);
                    if (iArrCalculateDistanceToFinalSnap != null) {
                        zoomRingView.smoothScrollBy(iArrCalculateDistanceToFinalSnap[0], iArrCalculateDistanceToFinalSnap[1], new j(), 200);
                    }
                    break;
                }
                break;
            case 1:
                ModeSelectView.ModeSelectAdapter modeSelectAdapter = (ModeSelectView.ModeSelectAdapter) this.b;
                ModeSelectView.this.getClass();
                InterfaceC1108z0 interfaceC1108z0A = InterfaceC1108z0.a();
                if (interfaceC1108z0A == null || interfaceC1108z0A.p1()) {
                    ModeSelectView.this.getClass();
                    int iC = ModeSelectView.c(view);
                    if (iC != ModeSelectView.this.b) {
                        LogU.i("ModeSelectView", "click to change mode, mCurMode = " + ModeSelectView.this.b + ", newMode = " + iC);
                        String strC = O.c(new StringBuilder("switch_change_mode_"), ModeSelectView.this.b, iC, "_");
                        l.g().m(strC);
                        ModeSelectView modeSelectView = ModeSelectView.this;
                        modeSelectView.b = iC;
                        FragmentModeSelector fragmentModeSelector = modeSelectView.f16423g;
                        if (fragmentModeSelector != null) {
                            fragmentModeSelector.mf(iC, modeSelectView.getItemText(modeSelectView.getSelectPos()));
                        }
                        ModeSelectView modeSelectView2 = ModeSelectView.this;
                        if (modeSelectView2.getContext() instanceof Camera) {
                            Camera camera = (Camera) modeSelectView2.getContext();
                            if (camera.Si().f18264g.f12899h.f12910c != i.f2535c) {
                                int iF = C3294f.f(camera) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
                                int i12 = (360 - camera.f11995o) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
                                int iG = camera.Si().f18265h.f().g();
                                if (iG != 0) {
                                    if (iG == 1) {
                                        if (iF != 0) {
                                        }
                                    } else if (iG != 4) {
                                        if (iG != 7) {
                                            if (iG == 8 && iF != 270) {
                                            }
                                        }
                                    } else if (iF != i12) {
                                    }
                                } else if (iF != 90) {
                                }
                            }
                            ModeSelectView modeSelectView3 = ModeSelectView.this;
                            int iD = modeSelectView3.d(modeSelectView3.b);
                            ModeSelectView modeSelectView4 = ModeSelectView.this;
                            ModeSelectView.this.e.scrollToPositionWithOffset(iD, modeSelectView4.b(modeSelectView4.f16428l));
                            ModeSelectView.this.i(iC, false);
                        } else {
                            ModeSelectView modeSelectView5 = ModeSelectView.this;
                            int[] iArrCalculateDistanceToFinalSnap2 = modeSelectView5.f16422f.calculateDistanceToFinalSnap(modeSelectView5.e, view);
                            ModeSelectView modeSelectView6 = ModeSelectView.this;
                            int i13 = iArrCalculateDistanceToFinalSnap2[0];
                            int i14 = iArrCalculateDistanceToFinalSnap2[1];
                            modeSelectView6.getClass();
                            modeSelectView6.smoothScrollBy(i13, i14, new j(), 200);
                            ModeSelectView.this.i(iC, true);
                        }
                        l.g().c(strC);
                        break;
                    }
                }
                break;
            default:
                ((CinePopupConnectView) this.b).lambda$initListener$3(view);
                break;
        }
    }
}
