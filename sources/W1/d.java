package W1;

import V3.InterfaceC1065d0;
import V3.InterfaceC1105y;
import com.android.camera.fragment.clone.FragmentCloneProcess;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9762a;
    public final /* synthetic */ FragmentCloneProcess b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f9763c;

    public /* synthetic */ d(FragmentCloneProcess fragmentCloneProcess, boolean z4, int i10) {
        this.f9762a = i10;
        this.b = fragmentCloneProcess;
        this.f9763c = z4;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.fragment.clone.FragmentCloneProcess.Ac(com.android.camera.fragment.clone.FragmentCloneProcess, boolean, V3.y):void */
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f9762a) {
            case 0:
                ((InterfaceC1065d0) obj).H2(2, this.b.getFragmentId(), this.f9763c ? 20 : 21);
                break;
            default:
                FragmentCloneProcess.Ac(this.b, this.f9763c, (InterfaceC1105y) obj);
                break;
        }
    }
}
