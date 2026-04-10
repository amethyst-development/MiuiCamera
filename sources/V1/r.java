package V1;

import V3.InterfaceC1088p;
import com.android.camera.fragment.bottom.action.FragmentBottomAction;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8939a;
    public final /* synthetic */ FragmentBottomAction b;

    public /* synthetic */ r(FragmentBottomAction fragmentBottomAction, int i10) {
        this.f8939a = i10;
        this.b = fragmentBottomAction;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.fragment.bottom.action.FragmentBottomAction.ud(com.android.camera.fragment.bottom.action.FragmentBottomAction, V3.p):void */
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i10 = this.f8939a;
        FragmentBottomAction fragmentBottomAction = this.b;
        InterfaceC1088p interfaceC1088p = (InterfaceC1088p) obj;
        switch (i10) {
            case 0:
                FragmentBottomAction.Td(fragmentBottomAction, interfaceC1088p);
                break;
            default:
                FragmentBottomAction.ud(fragmentBottomAction, interfaceC1088p);
                break;
        }
    }
}
