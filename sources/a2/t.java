package a2;

import V3.J;
import android.view.MotionEvent;
import com.android.camera.fragment.dual.FragmentZoomToggle;
import com.android.camera.litegallery.RecyclerVideo2ItemHolder;
import com.google.android.material.color.utilities.Hct;
import com.google.android.material.color.utilities.TemperatureCache;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class t implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10688a;
    public final /* synthetic */ Object b;

    public /* synthetic */ t(Object obj, int i10) {
        this.f10688a = i10;
        this.b = obj;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        Object obj2 = this.b;
        switch (this.f10688a) {
            case 0:
                return Boolean.valueOf(((J) obj).G1(((FragmentZoomToggle) obj2).e));
            case 1:
                return ((TemperatureCache) obj2).lambda$getHctsByTemp$0((Hct) obj);
            case 2:
                int i10 = RecyclerVideo2ItemHolder.f15522o;
                return (Boolean) ((O1.s) obj2).invoke(obj);
            default:
                MotionEvent motionEvent = (MotionEvent) obj2;
                return Integer.valueOf(((a4.d) obj).kh((int) motionEvent.getX(), (int) motionEvent.getY()));
        }
    }
}
