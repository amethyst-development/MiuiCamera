package com.xiaomi.microfilm.dualcam.mode;

import A.C;
import A.F;
import A.P1;
import A3.C0740x0;
import L0.A;
import L0.C0929v;
import L0.InterfaceC0915g;
import L0.X;
import L0.d0;
import V3.A0;
import V3.B;
import V3.InterfaceC1065d0;
import V3.InterfaceC1070g;
import V3.InterfaceC1087o0;
import V3.InterfaceC1094s0;
import V3.c1;
import V3.j1;
import b0.B0;
import com.android.camera.R;
import com.android.camera.data.data.v;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.android.camera.fragment.manually.adapter.ManuallyConfigAdapter;
import com.android.camera.fragment.modeselector.FragmentModeSelector;
import com.android.camera.log.Log;
import com.android.camera.module.K;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.function.Consumer;
import org.apache.poi.hssf.record.UnknownRecord;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18748a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule.showCaptureReview():void, com.android.camera.fragment.g.accept(java.lang.Object):void, com.android.camera.fragment.manually.FragmentManually.resetManuallyUnselected():void, com.android.camera.fragment.manually.FragmentManuallyExtra.onManuallyDataChanged(com.android.camera.data.data.c, java.lang.String, java.lang.String, boolean, int, int):void, com.android.camera.fragment.mode.more.FragmentMoreModeTab.Gd():void, com.android.camera.fragment.modeselector.FragmentModeSelector.provideAnimateElement(int, java.util.List<io.reactivex.Completable>, int):void, com.android.camera.module.Camera2Module.multiCapture():boolean, com.android.camera2.compat.theme.custom.mm.top.F.onClick(android.view.View):void, com.xiaomi.camera.features.ocr.ui.fragments.FragmentOCRContent.Zc(boolean):void, com.xiaomi.microfilm.dualcam.mode.DualVideoGridModule.switchToRecordWindow(int):boolean, com.xiaomi.microfilm.dualcam.mode.DualVideoRecordModule.onRecorderStarted(boolean):void, com.xiaomi.mimoji.common.module.MimojiModule.hideTopExtraMenu():void, com.xiaomi.mimoji.common.module.MimojiVideoModule.enterAsdScene(int):void, com.xiaomi.mimoji.common.module.MimojiVideoModule.onShutterButtonClick(int):boolean, dc.a.run():void, f0.B.k(int):void] */
    public /* synthetic */ d(int i10) {
        this.f18748a = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f18748a) {
            case 0:
                X x2 = (X) obj;
                x2.getClass();
                Log.d("RenderManager", "switchToRecordWindow: ", new Object[0]);
                if (x2.b != null && !x2.f4542p) {
                    x2.l();
                    C0929v c0929v = x2.b;
                    if (!c0929v.f()) {
                        Log.d("CameraItemManager", "printRenderList: start", new Object[0]);
                        ArrayList<InterfaceC0915g> arrayList = c0929v.f4617a;
                        if (!arrayList.isEmpty()) {
                            arrayList.forEach(new F(25));
                        }
                        c0929v.b.c(d0.f(0));
                        v.g().b.a().forEach(new C(19));
                        arrayList.forEach(new P1(c0929v, 3));
                        arrayList.forEach(new C0740x0(c0929v, 2));
                        break;
                    }
                }
                break;
            case 1:
                K k10 = (K) obj;
                if (!k10.sc()) {
                    k10.x0().getUserEventMgr().enableCameraControls(true);
                }
                break;
            case 2:
                ((j1) obj).dismiss(4, 3);
                break;
            case 3:
                ((c1) obj).hideRecommendDescTip("speech_shutter_desc");
                break;
            case 4:
                ((c1) obj).alertFlash(0, IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, false);
                break;
            case 5:
                M0.i iVar = (M0.i) obj;
                M0.h hVar = iVar.f5080c;
                if (hVar == M0.h.b) {
                    iVar.b = A.UP_FULL;
                } else if (hVar == M0.h.f5078c) {
                    iVar.b = A.DOWN_FULL;
                }
                break;
            case 6:
                CosmeticMirrorModule.lambda$showCaptureReview$10((InterfaceC1087o0) obj);
                break;
            case 7:
                ManuallyConfigAdapter manuallyConfigAdapter = (ManuallyConfigAdapter) obj;
                manuallyConfigAdapter.d = -1;
                manuallyConfigAdapter.notifyDataSetChanged();
                break;
            case 8:
                ((B0) Z.a.a().v(B0.class)).getClass();
                ((InterfaceC1094s0) obj).refreshFragment(SessionDescription.SUPPORTED_SDP_VERSION, O9.f.pref_camera_manually_exposure_value_abbr);
                break;
            case 9:
                ((A0) obj).Oh(4, false);
                break;
            case 10:
                LinkedList<Integer> linkedList = FragmentModeSelector.f14432p;
                ((d3.m) obj).z4(true);
                break;
            case 11:
                ((c1) obj).alertAiAudioMutexToastIfNeed(R.string.gas);
                break;
            case 12:
                ((InterfaceC1070g) obj).dd();
                break;
            case 13:
                InterfaceC1065d0 interfaceC1065d0 = (InterfaceC1065d0) obj;
                if (interfaceC1065d0.M8(7, 16)) {
                    interfaceC1065d0.H2(7, 1, 20);
                }
                if (interfaceC1065d0.M8(6, 16)) {
                    interfaceC1065d0.H2(6, 1, 20);
                }
                if (interfaceC1065d0.M8(4, 16)) {
                    interfaceC1065d0.H2(4, 1, 20);
                }
                break;
            case 14:
                ((S3.b) obj).Qa(false);
                break;
            case 15:
                ((B) obj).fc("d", 193, 194, 2849, 196, UnknownRecord.PHONETICPR_00EF, 201, 206, 267);
                break;
            case 16:
                V3.X x6 = (V3.X) obj;
                if (x6.L9()) {
                    x6.O2(false);
                }
                break;
            default:
                ((B) obj).v1(4, false);
                break;
        }
    }
}
