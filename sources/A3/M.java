package A3;

import V3.InterfaceC1087o0;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class M implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f547a;
    public final /* synthetic */ String b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ M(String str, int i10) {
        this.f547a = i10;
        this.b = str;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f547a) {
            case 0:
                InterfaceC1087o0 interfaceC1087o0 = (InterfaceC1087o0) obj;
                interfaceC1087o0.De((((Boolean) Y9.d.b().a(Boolean.TRUE, "pref_camera_facedetection_key")).booleanValue() && this.b.equals(SessionDescription.SUPPORTED_SDP_VERSION)) ? false : true);
                interfaceC1087o0.h6(false);
                break;
            case 1:
                ((Rc.k) obj).h8(this.b);
                break;
            case 2:
                String str = this.b;
                Z.a.i().F("REARx7".equals(str));
                ((V3.B) obj).oe(str);
                break;
            case 3:
                ((V3.B) obj).Q1(this.b);
                break;
            default:
                ((V3.B) obj).B1(185, this.b);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ M(String str, String str2) {
        this.f547a = 2;
        this.b = str;
    }
}
