package N5;

import com.android.camera2.compat.theme.custom.mm.adapter.HorizontalNonSATTypeZoomSliderDrawAdapter;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5613a;
    public final /* synthetic */ float b;

    public /* synthetic */ r(float f10, int i10) {
        this.f5613a = i10;
        this.b = f10;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera2.compat.theme.custom.mm.adapter.HorizontalNonSATTypeZoomSliderDrawAdapter.e(float, java.lang.Float):boolean */
    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f5613a) {
            case 0:
                return ((Float) obj).floatValue() == this.b;
            default:
                return HorizontalNonSATTypeZoomSliderDrawAdapter.lambda$initAngle$0(this.b, (Float) obj);
        }
    }
}
