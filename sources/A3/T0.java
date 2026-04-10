package A3;

import com.android.camera2.compat.theme.custom.mm.aid.FragmentFriendDisplay;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class T0 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f579a;
    public final /* synthetic */ String b;

    public /* synthetic */ T0(String str, int i10) {
        this.f579a = i10;
        this.b = str;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f579a) {
            case 0:
                ((V3.c1) obj).updateRecordingTime(this.b);
                break;
            case 1:
                FragmentFriendDisplay.lambda$onAcceptShutter$15(this.b, (V3.a1) obj);
                break;
            default:
                ((V3.B) obj).Ta(this.b);
                break;
        }
    }
}
