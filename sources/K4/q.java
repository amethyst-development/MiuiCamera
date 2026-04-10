package K4;

import V3.B;
import V3.InterfaceC1065d0;
import V3.InterfaceC1086o;
import androidx.datastore.core.CorruptionException;
import b0.L;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import com.google.firebase.sessions.FirebaseSessionsComponent;
import f0.Y;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class q implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4243a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getMotionCaptureItemBuilder$lambda$268(android.view.View):void, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getNewMacroModeItemBuilder$lambda$276(android.view.View):void, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getVideoLogItemBuilder$lambda$218(android.view.View):void, com.google.firebase.sessions.FirebaseSessionsComponent.MainModule.Companion.sessionConfigsDataStore(android.content.Context, af.h):androidx.datastore.core.DataStore<com.google.firebase.sessions.settings.SessionConfigs>] */
    public /* synthetic */ q(int i10) {
        this.f4243a = i10;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        switch (this.f4243a) {
            case 0:
                String key = (String) obj;
                kotlin.jvm.internal.l.f(key, "key");
                e0.q qVarF = Z.a.f();
                boolean z4 = C3593b.f29847h;
                C3593b.C0436b.f29857a.A0();
                return qVarF.l(key, "unknown");
            case 1:
                InterfaceC1065d0 p10 = (InterfaceC1065d0) obj;
                kotlin.jvm.internal.l.f(p10, "p");
                kotlin.jvm.internal.l.e(p10.u0(7), "getContainerFragments(...)");
                return Boolean.valueOf(!r1.isEmpty());
            case 2:
                InterfaceC1086o p11 = (InterfaceC1086o) obj;
                kotlin.jvm.internal.l.f(p11, "p");
                p11.Bc();
                return We.s.f9920a;
            case 3:
                return TopConfigItemUtil.getVideoLogItemBuilder$lambda$218$lambda$216((B) obj);
            case 4:
                return TopConfigItemUtil.getNewMacroModeItemBuilder$lambda$276$lambda$274((Y) obj);
            case 5:
                return TopConfigItemUtil.getMotionCaptureItemBuilder$lambda$268$lambda$266((L) obj);
            case 6:
                return FirebaseSessionsComponent.MainModule.Companion.sessionConfigsDataStore$lambda$0((CorruptionException) obj);
            default:
                return Boolean.valueOf(((T3.b) obj).wb());
        }
    }
}
