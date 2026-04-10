package M5;

import V3.B;
import V3.b1;
import com.android.camera.ui.ColorImageView;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5099a;
    public final /* synthetic */ int b;

    public /* synthetic */ c(int i10, int i11) {
        this.f5099a = i11;
        this.b = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f5099a) {
            case 0:
                ((a4.b) obj).je(this.b, false);
                break;
            case 1:
                ((B) obj).Cc(this.b);
                break;
            case 2:
                ((ColorImageView) obj).setImageResource(this.b);
                break;
            default:
                ((b1) obj).f6(this.b);
                break;
        }
    }
}
