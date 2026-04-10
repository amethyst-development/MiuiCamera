package A3;

import com.android.camera2.compat.theme.custom.mm.top.IStrikethrough;
import com.android.camera2.compat.theme.custom.mm.top.StrikethroughDrawable;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f445a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f446c;

    public /* synthetic */ C(Object obj, int i10, int i11) {
        this.f445a = i11;
        this.f446c = obj;
        this.b = i10;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera2.compat.theme.custom.mm.top.TimerBurstView.a(com.android.camera2.compat.theme.custom.mm.top.IStrikethrough$IStrikethroughCallable, int, com.android.camera2.compat.theme.custom.mm.top.StrikethroughDrawable):void */
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f445a) {
            case 0:
                ((W3.b) obj).la(Byte.parseByte(((b0.D0) this.f446c).getComponentValue(this.b)));
                break;
            default:
                ((StrikethroughDrawable) obj).showStrikethrough((IStrikethrough.IStrikethroughCallable) this.f446c, this.b);
                break;
        }
    }
}
