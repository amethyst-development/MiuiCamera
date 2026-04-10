package E3;

import A.C0597n0;
import A.J2;
import A3.C0737w0;
import V3.InterfaceC1087o0;
import android.graphics.Rect;
import android.util.Size;
import androidx.annotation.NonNull;
import com.android.camera.data.data.v;
import com.android.camera.log.Log;
import com.android.camera.module.J;
import f0.u0;
import f0.v0;
import java.util.Optional;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends a<J, J> {
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2134c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public h(int i10, boolean z4) {
        super(i10);
        this.f2134c = 1;
        this.b = z4;
    }

    @Override // io.reactivex.functions.Function
    public final Object apply(@NonNull Object obj) throws Exception {
        InterfaceC1087o0 interfaceC1087o0A;
        i lVar = (i) obj;
        synchronized (this) {
            try {
                int i10 = 0;
                Log.d("FunctionUISetup", "apply", new Object[0]);
                L3.l.g().m("A7:switch_ui_setup");
                if (lVar.b()) {
                    J j10 = (J) lVar.get();
                    if (j10.getModuleState().isDeparted()) {
                        lVar = new l(225, j10);
                    } else if (j10.getModuleState().w()) {
                        Rect rectH = v.h();
                        Rect rectF = v.f();
                        J2 j2B = j10.getModuleCallback().B();
                        if (j2B != null && j2B.f83y != null) {
                            if (j2B.f84z) {
                                j2B.f56A = rectF;
                            } else {
                                j2B.f56A = C3294f.B(((Integer) Optional.ofNullable(u9.a.b()).map(new C0597n0(1)).map(new C0737w0(5)).orElse(0)).intValue(), rectH, C3294f.j());
                            }
                        }
                        int iF = Z.a.f().F();
                        int iZ = Z.a.f().z();
                        u0 u0Var = (u0) Z.a.i().v(u0.class);
                        int iB = u0Var.b();
                        int i11 = this.f2134c;
                        if (i11 == 1) {
                            if (iF != iZ) {
                                i11 = 2;
                            } else {
                                v0 v0Var = u0Var.f21976a;
                                if (v0Var != null) {
                                    i10 = v0Var.e;
                                }
                                if (i10 != iB) {
                                    i11 = 3;
                                }
                            }
                        }
                        j10.getUserEventMgr().setRectAndUIStyle(rectH, rectF, iB);
                        j10.getUserEventMgr().onPreviewLayoutChanged(rectH, this.f2134c);
                        if (this.b && j10.getModuleCallback() != null) {
                            j10.getModuleCallback().notifyDataChanged(i11, this.f2130a);
                        }
                        Size sizeL = j10.getCameraManager().L();
                        if (sizeL != null && (interfaceC1087o0A = InterfaceC1087o0.a()) != null) {
                            com.android.camera.data.data.h.I(sizeL.getWidth(), sizeL.getHeight(), j10.getCameraManager().getCapabilities());
                            interfaceC1087o0A.Fg();
                        }
                        L3.l.g().c("A7:switch_ui_setup");
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return lVar;
    }

    public h(int i10, int i11) {
        super(i10);
        this.b = true;
        this.f2134c = i11;
    }
}
