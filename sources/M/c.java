package M;

import com.android.camera.fragment.InterfaceC1480a;
import com.android.camera.module.BaseModule;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5048a = 0;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f5049c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ c(InterfaceC1480a interfaceC1480a, int i10, ArrayList arrayList, int i11) {
        this.d = interfaceC1480a;
        this.b = i10;
        this.e = arrayList;
        this.f5049c = i11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f5048a) {
            case 0:
                ((InterfaceC1480a) this.d).provideAnimateElement(this.b, (ArrayList) this.e, this.f5049c);
                break;
            default:
                s4.i iVar = (s4.i) this.d;
                iVar.getClass();
                if (((BaseModule) this.e).canStartCount()) {
                    iVar.xd(this.b, this.f5049c);
                }
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ c(s4.i iVar, BaseModule baseModule, int i10, int i11) {
        this.d = iVar;
        this.e = baseModule;
        this.b = i10;
        this.f5049c = i11;
    }
}
