package V1;

import V3.InterfaceC1090q;
import V3.c1;
import com.android.camera.fragment.bottom.action.FragmentBottomAction;
import com.android.camera.module.video.FilmExposureDelayModule;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class u implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8942a = 1;
    public final /* synthetic */ long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8943c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ u(long j10, String str) {
        this.b = j10;
        this.f8943c = str;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.module.video.FilmExposureDelayModule.lj(long, java.lang.String, V3.c1):void */
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f8942a) {
            case 0:
                FragmentBottomAction.Zc((FragmentBottomAction) this.f8943c, this.b, (InterfaceC1090q) obj);
                break;
            default:
                FilmExposureDelayModule.lambda$updateRecordingTimeUI$0(this.b, (String) this.f8943c, (c1) obj);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ u(FragmentBottomAction fragmentBottomAction, long j10) {
        this.f8943c = fragmentBottomAction;
        this.b = j10;
    }
}
