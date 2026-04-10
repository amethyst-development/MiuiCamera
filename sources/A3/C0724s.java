package A3;

import P5.AbstractC0984a;
import V3.InterfaceC1087o0;
import android.content.res.Resources;
import com.android.camera.R;
import com.android.camera.module.VideoModule;
import com.android.camera.ui.ColorImageView;
import com.android.camera.ui.SlideSwitchButton;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.xiaomi.camera.basic.Global;
import java.util.function.Consumer;

/* JADX INFO: renamed from: A3.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0724s implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f808a;
    public final /* synthetic */ String b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ C0724s(String str, int i10) {
        this.f808a = i10;
        this.b = str;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        String str = this.b;
        switch (this.f808a) {
            case 0:
                V3.c1 c1Var = (V3.c1) obj;
                Resources resources = Global.getApplication().getResources();
                String string = resources.getString(R.string.gt0, resources.getString(R.string.gfv));
                String string2 = resources.getString(R.string.gsy, resources.getString(R.string.gfv));
                String string3 = resources.getString(R.string.gsz, resources.getString(R.string.gfv));
                if (!"on".equals(str)) {
                    string = TtmlNode.TEXT_EMPHASIS_AUTO.equals(str) ? string2 : string3;
                }
                c1Var.alertRecommendTipHint(0, string, com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
                break;
            case 1:
                ((V3.B) obj).oe(str);
                break;
            case 2:
                InterfaceC1087o0 interfaceC1087o0 = (InterfaceC1087o0) obj;
                interfaceC1087o0.De((((Boolean) Y9.d.b().a(Boolean.TRUE, "pref_camera_facedetection_key")).booleanValue() && str.equals(SessionDescription.SUPPORTED_SDP_VERSION)) ? false : true);
                interfaceC1087o0.h6(false);
                break;
            case 3:
                ((Rc.a) obj).r(str);
                break;
            case 4:
                VideoModule.lambda$updateExposureTime$49(str, (AbstractC0984a) obj);
                break;
            case 5:
                int i10 = SlideSwitchButton.f16602W;
                ((V3.c1) obj).alertTopBarOperationTip("frame_line_desc", 0, str);
                break;
            default:
                ((ColorImageView) obj).setContentDescription(str);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ C0724s(String str, String str2) {
        this.f808a = 1;
        this.b = str2;
    }
}
