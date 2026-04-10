package j2;

import A.C0589l2;
import V3.E0;
import V3.InterfaceC1065d0;
import V3.InterfaceC1087o0;
import V3.c1;
import V3.e1;
import androidx.fragment.app.FragmentActivity;
import com.android.camera.fragment.modeselector.FragmentModeSelector;
import java.util.LinkedList;
import java.util.function.Consumer;
import o3.o;
import o3.x;

/* JADX INFO: renamed from: j2.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2788b implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22931a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A.p2.run():void, com.android.camera.fragment.mode.FragmentMoreModeBase.onCreate(android.os.Bundle):void, f0.A.accept(java.lang.Object):void, hd.c.accept(java.lang.Object):void, s4.i.Qb():void, s4.i.Ug(int):int, v3.w.g(android.hardware.camera2.CaptureResult, P5.a1$a, boolean):void] */
    public /* synthetic */ C2788b(int i10) {
        this.f22931a = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f22931a) {
            case 0:
                ((E0) obj).init();
                break;
            case 1:
                LinkedList<Integer> linkedList = FragmentModeSelector.f14432p;
                ((e1) obj).showTopBar(true, new int[0]);
                break;
            case 2:
                ((InterfaceC1087o0) obj).Q();
                break;
            case 3:
                ((FragmentActivity) obj).getIntent().removeExtra("android.intent.extra.TIMER_DURATION_SECONDS");
                break;
            case 4:
                ((c1) obj).alertSuperNightSeTip(0);
                break;
            default:
                o oVarD = C0589l2.d(2, 0, 3);
                oVarD.f27103c = new x();
                ((InterfaceC1065d0) obj).Bd(oVarD);
                break;
        }
    }
}
