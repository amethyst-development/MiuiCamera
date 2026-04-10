package v3;

import A.W1;
import O1.C0968b;
import V3.InterfaceC1065d0;
import V3.InterfaceC1086o;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.android.camera.log.Log;
import com.android.camera.module.BaseModule;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: v3.C, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3451C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BaseModule f28932a;
    public final a b = new a(Looper.getMainLooper());

    /* JADX INFO: renamed from: v3.C$a */
    public static final class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message msg) {
            kotlin.jvm.internal.l.f(msg, "msg");
            Log.d("AiSceneManager", "handleMessage: 2", new Object[0]);
            if (msg.what == 2) {
                InterfaceC1086o.impl().ifPresent(new d3.f(new Tg.p(C3451C.this, 1), 2));
            }
        }
    }

    public C3451C(BaseModule baseModule) {
        this.f28932a = baseModule;
    }

    public final void a(int i10, int i11) {
        if (Z.a.f().K()) {
            return;
        }
        Object objOrElse = InterfaceC1065d0.impl().map(new A2.a(new C0968b(8), 5)).orElse(Boolean.FALSE);
        kotlin.jvm.internal.l.e(objOrElse, "orElse(...)");
        boolean z4 = !((Boolean) objOrElse).booleanValue();
        s4.e eVar = (s4.e) Z.a.g().v(s4.e.class);
        if (eVar != null && eVar.b() && !eVar.b) {
            z4 = false;
            Log.d("AiSceneManager", "[updateTipState]:  isInTimerBurstShotting, do not show tips", new Object[0]);
        }
        InterfaceC1086o.impl().ifPresent(new W1(new C3450B(this, z4, i10), 21));
        P5.H h10 = this.f28932a.getCameraManager().N().f6521a;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(12);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.putInt(1);
        byteBufferAllocate.putInt(2);
        byteBufferAllocate.putInt(i11);
        h10.f6576F3 = byteBufferAllocate.array();
    }
}
