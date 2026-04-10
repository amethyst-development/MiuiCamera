package V5;

import V3.InterfaceC1097u;
import V3.a1;
import com.android.camera2.compat.theme.custom.mm.friend.FragmentFriendHost;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8978a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8979c;

    public /* synthetic */ c(Object obj, int i10, int i11) {
        this.f8978a = i11;
        this.f8979c = obj;
        this.b = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f8978a) {
            case 0:
                ((FragmentFriendHost) this.f8979c).lambda$onRemoteCallCapture$6(this.b, (a1) obj);
                break;
            default:
                ((InterfaceC1097u) obj).onRemoteCameraStateChanged((String) this.f8979c, this.b);
                break;
        }
    }
}
