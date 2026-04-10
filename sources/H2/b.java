package H2;

import A.X;
import android.net.Uri;
import android.widget.ImageView;
import com.android.camera.log.Log;
import com.xiaomi.microfilm.vlog.vv.FragmentVVGallery;
import io.reactivex.functions.Function;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3274a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b(Object obj, int i10) {
        this.f3274a = i10;
        this.b = obj;
    }

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        switch (this.f3274a) {
            case 0:
                g gVar = (g) this.b;
                gVar.getClass();
                Log.d("WatermarkGeocoder", X.j((Throwable) obj, new StringBuilder("startLocationAddressUpdate failed: ")), new Object[0]);
                return gVar.f3280a;
            case 1:
                return FragmentVVGallery.Cf((FragmentVVGallery) this.b, (Throwable) obj);
            default:
                Uri uri = Cb.a.f1708a;
                return Boolean.valueOf(Cb.a.a(((ImageView) this.b).getContext(), (String) obj));
        }
    }
}
