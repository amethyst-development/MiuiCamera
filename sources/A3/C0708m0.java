package A3;

import android.app.Activity;
import com.android.camera.ui.ColorImageView;
import j6.C2802g;
import java.util.function.Consumer;

/* JADX INFO: renamed from: A3.m0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0708m0 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f771a;
    public final /* synthetic */ String b;

    public /* synthetic */ C0708m0(String str, int i10) {
        this.f771a = i10;
        this.b = str;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f771a) {
            case 0:
                ((V3.c1) obj).alertTopBarOperationTip("cvlens", 8, this.b);
                break;
            case 1:
                ((V3.B) obj).X1(this.b);
                break;
            case 2:
                ((W3.a) obj).b9(Float.parseFloat(this.b));
                break;
            case 3:
                Activity activity = (Activity) obj;
                boolean zD = C2802g.d();
                String str = this.b;
                if (!zD) {
                    c1.i.a(activity, str);
                } else {
                    C2802g.b(activity).subscribe(new Tc.a(activity, str, 1), new B3.a(1));
                }
                break;
            case 4:
                ((V3.B) obj).va(this.b);
                break;
            default:
                ((ColorImageView) obj).setContentDescription(this.b);
                break;
        }
    }
}
