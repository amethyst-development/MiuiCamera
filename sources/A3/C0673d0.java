package A3;

import V3.InterfaceC1070g;
import com.android.camera.module.Camera2Module;
import com.android.camera2.compat.theme.custom.mm.aid.FragmentFriendDisplay;
import java.util.function.Consumer;

/* JADX INFO: renamed from: A3.d0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0673d0 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f653a;
    public final /* synthetic */ String b;

    public /* synthetic */ C0673d0(String str, int i10) {
        this.f653a = i10;
        this.b = str;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f653a) {
            case 0:
                com.android.camera.module.J j10 = (com.android.camera.module.J) obj;
                if (j10 instanceof Camera2Module) {
                    ((Camera2Module) j10).mHdrManager.e(this.b);
                }
                break;
            case 1:
                ((V3.B) obj).B1(173, this.b);
                break;
            case 2:
                ((V3.c1) obj).alertUpdateValue(14, 0, this.b);
                break;
            case 3:
                ((Rc.h) obj).ih(this.b);
                break;
            case 4:
                ((V3.c1) obj).alertAiDetectTipHint(0, this.b, 5000L);
                break;
            case 5:
                ((V3.B) obj).D0(this.b);
                break;
            case 6:
                ((InterfaceC1070g) obj).E5(this.b, "");
                break;
            case 7:
                FragmentFriendDisplay.lambda$onAcceptTimerAck$20(this.b, (V3.a1) obj);
                break;
            case 8:
                ((V3.B) obj).B1(174, this.b);
                break;
            default:
                ((V3.c1) obj).alertRecommendTipHint(0, this.b, com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
                break;
        }
    }
}
