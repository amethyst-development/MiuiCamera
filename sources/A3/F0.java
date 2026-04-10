package A3;

import V3.InterfaceC1087o0;
import com.android.camera.fragment.top.FragmentTopAlert;
import com.xiaomi.mimoji.common.module.MimojiVideoModule;
import ia.C2767a;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class F0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f464a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera.fragment.top.FragmentTopAlert.updateLyingDirectHint(boolean):void, com.xiaomi.mimoji.common.module.MimojiVideoModule.onInactive():void, ia.a.a.onClick(android.content.DialogInterface, int):void] */
    public /* synthetic */ F0(int i10) {
        this.f464a = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f464a) {
            case 0:
                InterfaceC1087o0.impl().ifPresent(new A.r(3));
                break;
            case 1:
                FragmentTopAlert.lambda$updateLyingDirectHint$28();
                break;
            case 2:
                MimojiVideoModule.lambda$onInactive$8();
                break;
            default:
                C2767a.d = Boolean.FALSE;
                break;
        }
    }
}
