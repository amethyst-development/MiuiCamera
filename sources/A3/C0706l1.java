package A3;

import com.android.camera2.compat.theme.custom.mm.cinemaster.view.MagicView;
import com.android.camera2.compat.theme.custom.mm.cinemaster.view.StreamTextureView;
import java.util.function.Consumer;

/* JADX INFO: renamed from: A3.l1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0706l1 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f744a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f745c;

    public /* synthetic */ C0706l1(Object obj, boolean z4, int i10) {
        this.f744a = i10;
        this.f745c = obj;
        this.b = z4;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera2.compat.theme.custom.mm.cinemaster.view.MagicView.a(com.android.camera2.compat.theme.custom.mm.cinemaster.view.MagicView, boolean, com.android.camera2.compat.theme.custom.mm.cinemaster.view.StreamTextureView):void */
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f744a) {
            case 0:
                ((V3.W0) obj).onCustomWheelScroll((com.android.camera.data.data.c) this.f745c, this.b);
                break;
            default:
                ((MagicView) this.f745c).lambda$setLandscape$0(this.b, (StreamTextureView) obj);
                break;
        }
    }
}
