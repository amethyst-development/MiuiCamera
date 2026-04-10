package A3;

import P5.AbstractC0984a;
import V3.InterfaceC1086o;
import com.android.camera.R;
import com.android.camera.fragment.bottom.action.FragmentBottomAction;
import com.xiaomi.mimoji.common.module.MimojiModule;
import com.xiaomi.mimoji.common.module.MimojiVideoModule;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class Y implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f620a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ Y(boolean z4, int i10) {
        this.f620a = i10;
        this.b = z4;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        boolean z4 = this.b;
        switch (this.f620a) {
            case 0:
                ((V3.c1) obj).handleProVideoRecordingSimple(z4);
                break;
            case 1:
                com.android.camera.module.J j10 = (com.android.camera.module.J) obj;
                if (j10 instanceof MimojiVideoModule) {
                    ((MimojiVideoModule) j10).updateGifConfig(z4);
                } else if (j10 instanceof MimojiModule) {
                    ((MimojiModule) j10).updateGifConfig(z4);
                }
                break;
            case 2:
                AbstractC0984a abstractC0984aR = ((com.android.camera.module.J) obj).getCameraManager().r();
                if (abstractC0984aR != null) {
                    abstractC0984aR.T0(z4);
                }
                break;
            case 3:
                ((Rc.a) obj).Ab(z4);
                break;
            case 4:
                ((V3.c1) obj).alertTopHint(z4 ? 0 : 4, R.string.f00);
                break;
            case 5:
                int i10 = FragmentBottomAction.f13776r0;
                ((V3.A0) obj).s0(!z4);
                break;
            case 6:
                ((InterfaceC1086o) obj).pi(z4);
                break;
            default:
                ((V3.e1) obj).changeViewAccessibility(z4);
                break;
        }
    }
}
