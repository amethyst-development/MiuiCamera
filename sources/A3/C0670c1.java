package A3;

import com.android.camera.fragment.beauty.BeautyJsonParamsFragment;
import java.util.function.Consumer;

/* JADX INFO: renamed from: A3.c1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0670c1 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f650a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f651c;

    public /* synthetic */ C0670c1(Object obj, boolean z4, int i10) {
        this.f650a = i10;
        this.f651c = obj;
        this.b = z4;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f650a) {
            case 0:
                ((V3.N0) obj).onCustomWheelScroll((b0.B0) this.f651c, this.b);
                break;
            default:
                BeautyJsonParamsFragment.si((BeautyJsonParamsFragment) this.f651c, this.b, (com.android.camera.data.data.w) obj);
                break;
        }
    }
}
