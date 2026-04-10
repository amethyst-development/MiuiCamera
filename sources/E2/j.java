package E2;

import V3.B;
import V3.InterfaceC1066e;
import V3.InterfaceC1094s0;
import V3.b1;
import V3.n1;
import com.android.camera.ui.ColorImageView;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2115a;
    public final /* synthetic */ int b;

    public /* synthetic */ j(int i10, int i11) {
        this.f2115a = i11;
        this.b = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f2115a) {
            case 0:
                ((S3.j) obj).Th(this.b);
                break;
            case 1:
                ((InterfaceC1066e) obj).updateTips(this.b);
                break;
            case 2:
                ((n1) obj).T8(this.b);
                break;
            case 3:
                ((InterfaceC1094s0) obj).refreshFragment(SessionDescription.SUPPORTED_SDP_VERSION, this.b);
                break;
            case 4:
                ((B) obj).yg(this.b, true);
                break;
            case 5:
                ((ColorImageView) obj).setImageResource(this.b);
                break;
            default:
                ((b1) obj).f6(this.b);
                break;
        }
    }
}
