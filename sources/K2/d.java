package K2;

import We.s;
import android.graphics.Bitmap;
import b0.C1327v;
import b0.V;
import com.android.camera.fragment.watermark.wmSettingV2.imageCrop.WmFragmentIconCrop;
import com.android.camera.log.Log;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4215a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f4216c;

    public /* synthetic */ d(int i10, Object obj, Object obj2) {
        this.f4215a = i10;
        this.b = obj;
        this.f4216c = obj2;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        switch (this.f4215a) {
            case 0:
                Log.e("WmFragmentIconCrop", "Error in audit process: ", (Throwable) obj);
                ((WmFragmentIconCrop) this.b).Ma((Bitmap) this.f4216c);
                return s.f9920a;
            default:
                return C1327v.u((List) this.b, (C1327v) this.f4216c, (V) obj);
        }
    }
}
