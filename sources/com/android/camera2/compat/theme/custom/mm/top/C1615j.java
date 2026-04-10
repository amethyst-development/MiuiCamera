package com.android.camera2.compat.theme.custom.mm.top;

import V3.InterfaceC1064d;
import V3.InterfaceC1065d0;
import V3.InterfaceC1070g;
import V3.InterfaceC1084n;
import V3.InterfaceC1086o;
import V3.InterfaceC1087o0;
import V3.InterfaceC1097u;
import android.view.Window;
import com.android.camera.R;
import com.android.camera.features.mode.cinemaster.CinemasterModule;
import com.android.camera.fragment.modeselector.FragmentModeSelector;
import com.android.camera.module.BaseModule;
import java.util.LinkedList;
import java.util.function.Consumer;
import v3.C3458b;

/* JADX INFO: renamed from: com.android.camera2.compat.theme.custom.mm.top.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1615j implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17425a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera.features.mode.cinemaster.CinemasterModule.setVideoCastStateImpl(android.os.Bundle):void, com.android.camera2.compat.theme.custom.mm.top.MainTopBar.onHdrClick(android.view.View):void, com.android.camera2.compat.theme.custom.mm.top.TopBarCompat.onBackEvent(int):boolean, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.lambda$getHDRItemBuilder$16(android.view.View):void, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.lambda$getViewfinderBuilder$35(android.view.View):void, com.xiaomi.microfilm.dualcam.mode.DualVideoRecordModule.reselectCamera():void, com.xiaomi.microfilm.milive.mode.MiLiveModule.onBackPressed():boolean, com.xiaomi.milive.mode.MiLiveMasterModule.handleMessage(int, android.os.Message):boolean, com.xiaomi.mimoji.mimojifu2.ui.fragment.FragmentFu2Edit.onDestroy():void, com.xiaomi.mimoji.mimojifu2.ui.fragment.FragmentFu2Emoticon.Td():void, gd.b.accept(java.lang.Object):void] */
    public /* synthetic */ C1615j(int i10) {
        this.f17425a = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f17425a) {
            case 0:
                MainTopBar.lambda$onHdrClick$2((V3.c1) obj);
                break;
            case 1:
                ((V3.c1) obj).alertAiDetectTipHint(8, R.string.gop, -1L);
                break;
            case 2:
                TopBarUtils.lambda$getHDRItemBuilder$14((V3.c1) obj);
                break;
            case 3:
                ((V3.B) obj).i7(150);
                break;
            case 4:
                ((InterfaceC1087o0) obj).Ze(7);
                break;
            case 5:
                ((V3.c1) obj).alertTopBarOperationTip("unknow", 0, R.string.gkm);
                break;
            case 6:
                ((Window) obj).addFlags(128);
                break;
            case 7:
                ((InterfaceC1084n) obj).getClass();
                break;
            case 8:
                CinemasterModule.lambda$setVideoCastStateImpl$5((InterfaceC1097u) obj);
                break;
            case 9:
                ((Yc.b) obj).d8();
                break;
            case 10:
                ((V3.c1) obj).alertRecommendDescTip("mimoji_body_desc", 0, R.string.fu1);
                break;
            case 11:
                ((BaseModule) obj).updateSATZooming(1);
                break;
            case 12:
                ((InterfaceC1065d0) obj).U3(7, 16777201, 2);
                break;
            case 13:
                LinkedList<Integer> linkedList = FragmentModeSelector.f14432p;
                ((V3.e1) obj).hideTopBar(false, new int[0]);
                break;
            case 14:
                ((InterfaceC1070g) obj).V4();
                break;
            case 15:
                C3458b.g((InterfaceC1086o) obj);
                break;
            case 16:
                ((InterfaceC1087o0) obj).j4(true);
                break;
            case 17:
                ((InterfaceC1064d) obj).h9(true);
                break;
            case 18:
                ((X3.e) obj).Tg();
                break;
            case 19:
                V3.e1 e1Var = (V3.e1) obj;
                if (e1Var.canProvide()) {
                    e1Var.updateConfigItem(194);
                }
                break;
            default:
                ((V3.B) obj).i7(526);
                break;
        }
    }
}
