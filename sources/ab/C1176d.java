package ab;

import android.net.Uri;
import android.util.Pair;
import com.xiaomi.camera.mode.doc.ui.privacywatermark.WatermarkEditActivity;
import io.reactivex.functions.Function;
import v3.C3477u;

/* JADX INFO: renamed from: ab.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class C1176d implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10838a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C1176d(Object obj, int i10) {
        this.f10838a = i10;
        this.b = obj;
    }

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        Object obj2 = this.b;
        switch (this.f10838a) {
            case 0:
                String str = (String) obj;
                int i10 = WatermarkEditActivity.f18505n;
                WatermarkEditActivity watermarkEditActivity = (WatermarkEditActivity) obj2;
                watermarkEditActivity.getClass();
                Uri uri = Cb.a.f1708a;
                return new Pair(str, Boolean.valueOf(Cb.a.a(watermarkEditActivity.f18507g.getContext(), str)));
            default:
                Integer num = (Integer) obj;
                ((C3477u) obj2).getClass();
                C3477u.f(num.intValue());
                return num;
        }
    }
}
