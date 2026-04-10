package A3;

import P5.C0998h;
import a4.InterfaceC1160a;
import android.view.KeyEvent;
import android.widget.ImageView;
import com.android.camera2.compat.theme.custom.mm.friend.FragmentFriendHost;
import f0.C2304f;
import java.util.List;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class O0 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f555a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f556c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ O0(int i10, Object obj, int i11) {
        this.f555a = i11;
        this.b = i10;
        this.f556c = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f555a) {
            case 0:
                if (C0998h.r1(((com.android.camera.module.J) obj).getCameraManager().getCapabilities()) && !"off".equals((String) this.f556c) && ((C2304f) Z.a.i().v(C2304f.class)).getComponentValue(this.b) != "pref_ambient_lighting_none") {
                    V3.B.impl().ifPresent(new C0684g(4));
                    break;
                }
                break;
            case 1:
                ((InterfaceC1160a) obj).Rd(this.b, (KeyEvent) this.f556c);
                break;
            case 2:
                ((FragmentFriendHost) this.f556c).lambda$handleTimeBurst$5(this.b, (V3.a1) obj);
                break;
            default:
                ImageView imageView = (ImageView) obj;
                Object tag = imageView.getTag();
                if (!(tag instanceof r2.g) || ((r2.g) tag).f27820c != 217) {
                    int i10 = this.b;
                    if ((i10 == 90 || i10 == 270) && imageView.getRotation() != i10) {
                        ((List) this.f556c).add(imageView);
                    }
                }
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ O0(Object obj, int i10, int i11) {
        this.f555a = i11;
        this.f556c = obj;
        this.b = i10;
    }
}
