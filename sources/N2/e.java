package N2;

import We.s;
import android.graphics.Bitmap;
import android.view.View;
import b0.C1297f0;
import b0.C1327v;
import b0.G;
import b0.W0;
import com.android.camera.fragment.watermark.wmSettingV2.signature.SignatureByHandActivity;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import java.util.List;
import lf.l;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5598a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5599c;

    public /* synthetic */ e(int i10, Object obj, Object obj2) {
        this.f5598a = i10;
        this.b = obj;
        this.f5599c = obj2;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        Object obj2 = this.f5599c;
        Object obj3 = this.b;
        switch (this.f5598a) {
            case 0:
                int i10 = SignatureByHandActivity.f15266p;
                Log.w("SignatureByHandActivity", "Error in audit process: ", (Throwable) obj);
                ((SignatureByHandActivity) obj3).Li((Bitmap) obj2);
                return s.f9920a;
            case 1:
                return C1327v.p((C1327v) obj3, (List) obj2, (G) obj);
            default:
                return TopConfigItemUtil.getVideoFpsItemBuilder$lambda$479$lambda$477((W0) obj3, (View) obj2, (C1297f0) obj);
        }
    }
}
