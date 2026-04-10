package A;

import A.C0602o0;
import A3.C0745z;
import L0.C0922n;
import L0.C0929v;
import L0.InterfaceC0915g;
import Me.C0951s;
import V3.InterfaceC1064d;
import V3.InterfaceC1065d0;
import V3.InterfaceC1088p;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import b1.InterfaceC1337a;
import com.android.camera.fragment.clone.FragmentCloneProcess;
import com.android.camera.fragment.manually.FragmentManually;
import com.android.camera.module.video.SlowMotionModule;
import com.android.camera.ui.FocusView;
import com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCineManually;
import com.android.camera2.compat.theme.custom.mm.cinemaster.adapter.CineManuallyAdapter;
import com.android.camera2.compat.theme.custom.mm.manually.ManualWorkspace;
import com.android.camera2.compat.theme.custom.mm.top.VideoQualityTextView;
import com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase;
import com.xiaomi.mimoji.common.module.MimojiModule;
import com.xiaomi.mimoji.common.module.MimojiVideoModule;
import f0.C2289B;
import java.io.File;
import java.util.function.Consumer;
import miuix.appcompat.app.AlertDialog;

/* JADX INFO: renamed from: A.m0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0592m0 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f337a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C0592m0(Object obj, int i10) {
        this.f337a = i10;
        this.b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera2.compat.theme.custom.mm.manually.ManualWorkspace.a(com.android.camera2.compat.theme.custom.mm.manually.ManualWorkspace, java.io.File):void */
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i10 = 4;
        int i11 = 1;
        Object obj2 = this.b;
        switch (this.f337a) {
            case 0:
                C0602o0.a aVar = (C0602o0.a) obj2;
                ((a4.d) obj).w6(aVar.f356c, aVar.f355a);
                break;
            case 1:
                y2.b bVar = (y2.b) obj;
                C3.m0 m0Var = (C3.m0) obj2;
                bVar.n(m0Var.f1539j);
                bVar.m(m0Var.f1540k);
                break;
            case 2:
                InterfaceC0915g interfaceC0915g = (InterfaceC0915g) obj;
                ((C0929v) obj2).getClass();
                ((C2289B) Z.a.i().v(C2289B.class)).b.a().stream().filter(new C0922n(interfaceC0915g, i11)).findFirst().ifPresent(new C0745z(interfaceC0915g, i10));
                break;
            case 3:
                ((Me.t) obj).b(((C0951s) obj2).f5556c);
                break;
            case 4:
                ((InterfaceC1065d0) obj).H2(4, ((FragmentCloneProcess) obj2).getB(), 20);
                break;
            case 5:
                V3.G0 g02 = (V3.G0) obj;
                if (!((f0.u0) obj2).b.e()) {
                    g02.yf(true);
                }
                break;
            case 6:
                ((Fg.d) obj2).invoke(obj);
                break;
            case 7:
                ((K4.q) obj2).invoke(obj);
                break;
            case 8:
                ((SlowMotionModule) obj2).lambda$onInactive$9((V3.S0) obj);
                break;
            case 9:
                int i12 = FocusView.f16219M0;
                FocusView focusView = (FocusView) obj2;
                focusView.getClass();
                ((InterfaceC1088p) obj).onShutterButtonClick(90);
                FocusView.a aVar2 = focusView.f16230K0;
                aVar2.removeMessages(8);
                aVar2.sendEmptyMessageDelayed(8, 2000L);
                focusView.setAlpha(1.0f);
                break;
            case 10:
                FragmentCineManually.lambda$initManually$23((CineManuallyAdapter) obj2, (V3.N0) obj);
                break;
            case 11:
                ((ManualWorkspace) obj2).lambda$pullNew$0((File) obj);
                break;
            case 12:
                ((K4.q) obj2).invoke(obj);
                break;
            case 13:
                ((K4.q) obj2).invoke(obj);
                break;
            case 14:
                ((com.android.camera2.compat.theme.custom.mm.top.Z) obj2).invoke(obj);
                break;
            case 15:
                ((com.android.camera2.compat.theme.custom.mm.top.E0) obj2).invoke(obj);
                break;
            case 16:
                ((com.android.camera2.compat.theme.custom.mm.top.Z) obj2).invoke(obj);
                break;
            case 17:
                ((com.android.camera2.compat.theme.custom.mm.top.Z) obj2).invoke(obj);
                break;
            case 18:
                ((com.android.camera2.compat.theme.custom.mm.top.Q0) obj2).invoke(obj);
                break;
            case 19:
                ((K4.q) obj2).invoke(obj);
                break;
            case 20:
                ((com.android.camera2.compat.theme.custom.mm.top.E0) obj2).invoke(obj);
                break;
            case 21:
                ((com.android.camera2.compat.theme.custom.mm.top.a1) obj2).invoke(obj);
                break;
            case 22:
                VideoQualityTextView.lambda$setTexts$1((String[]) obj2, (TextView) obj);
                break;
            case 23:
                ((com.android.camera2.compat.theme.custom.mm.top.editor.e) obj2).invoke(obj);
                break;
            case 24:
                ((DualVideoModuleBase) obj2).lambda$updateRemoteCameraUi$66((InterfaceC1064d) obj);
                break;
            case 25:
                ((MimojiModule) obj2).lambda$stopScreenLight$11((InterfaceC1337a) obj);
                break;
            case 26:
                ((MimojiVideoModule) obj2).lambda$startVideoRecording$14((FragmentActivity) obj);
                break;
            default:
                FragmentManually fragmentManually = (FragmentManually) obj2;
                AlertDialog alertDialogO7 = ((V3.B) obj).O7(fragmentManually.getContext());
                fragmentManually.f14316i = alertDialogO7;
                alertDialogO7.setOnDismissListener(new com.android.camera2.compat.theme.custom.mm.cinemaster.q(fragmentManually, 2));
                break;
        }
    }
}
