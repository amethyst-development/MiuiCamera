package C3;

import androidx.fragment.app.FragmentActivity;
import com.android.camera.module.VideoBase;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class B implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1317a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera.module.VideoBase.lambda$enterSavePowerMode$2():void] */
    public /* synthetic */ B(int i10) {
        this.f1317a = i10;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f1317a) {
            case 0:
                return ((com.android.camera.module.J) obj).getModuleState().w();
            case 1:
                return ((Integer) ((Map.Entry) obj).getValue()).intValue() > O0.a.b;
            case 2:
                return VideoBase.lambda$enterSavePowerMode$0((FragmentActivity) obj);
            default:
                return ((List) obj).size() > 1;
        }
    }
}
