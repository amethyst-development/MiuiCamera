package Zc;

import V3.InterfaceC1064d;
import V3.c1;
import android.os.CountDownTimer;
import com.android.camera.ActivityBase;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.J;
import com.xiaomi.mimoji.common.module.MimojiVideoModule;

/* JADX INFO: loaded from: classes6.dex */
public final class m extends CountDownTimer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f10587a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(n nVar, long j10) {
        super(j10, 1000L);
        this.f10587a = nVar;
    }

    @Override // android.os.CountDownTimer
    @JacocoForceIgnore
    public final void onFinish() {
        n nVar = this.f10587a;
        ActivityBase activityBase = nVar.f10588a;
        if (activityBase == null || nVar.f10591g != 0) {
            return;
        }
        J j10 = activityBase.Si().f18266i;
        if (j10 instanceof MimojiVideoModule) {
            ((MimojiVideoModule) j10).stopVideoRecording(0);
        }
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j10) {
        InterfaceC1064d interfaceC1064dA;
        String strE = Ti.b.e(100 + j10);
        n nVar = this.f10587a;
        nVar.f10595k = (((long) nVar.f10600p) - j10) + 900;
        Log.d("MIMOJI_VideoState", "onTick:mTotalRecordingTime " + nVar.f10595k, new Object[0]);
        if (nVar.f10595k >= 1000 && (interfaceC1064dA = InterfaceC1064d.a()) != null) {
            interfaceC1064dA.Rf();
        }
        c1 c1VarA = c1.a();
        if (c1VarA != null) {
            c1VarA.updateRecordingTime(strE);
        }
    }
}
