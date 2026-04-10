package A3;

import V3.InterfaceC1086o;
import java.util.function.Consumer;

/* JADX INFO: renamed from: A3.z0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0746z0 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f847a;
    public final /* synthetic */ String b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ C0746z0(String str, int i10) {
        this.f847a = i10;
        this.b = str;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera2.compat.theme.custom.cv.cvlens.FragmentCvLens.Cf(java.lang.String, V3.B):void */
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f847a) {
            case 0:
                ((InterfaceC1086o) obj).ib(Integer.parseInt(this.b), false, false, new Object[0]);
                break;
            case 1:
                ((V3.B) obj).Q1(this.b);
                break;
            case 2:
                ((V3.B) obj).vf(this.b);
                break;
            case 3:
                ((V3.B) obj).Bg(this.b);
                break;
            case 4:
                ((V3.B) obj).B1(188, this.b);
                break;
            default:
                ((V3.B) obj).Q1(this.b);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ C0746z0(String str, String str2) {
        this.f847a = 2;
        this.b = str2;
    }
}
