package I2;

import android.content.Intent;
import b0.C1327v;
import com.android.camera.fragment.watermark.wmSettingV2.WmGalleryFragment;
import com.android.camera.log.Log;
import j6.C2802g;
import java.util.List;

/* JADX INFO: renamed from: I2.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0885b implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3658a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f3659c;

    public /* synthetic */ C0885b(int i10, Object obj, Object obj2) {
        this.f3658a = i10;
        this.b = obj;
        this.f3659c = obj2;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        Object obj2 = this.f3659c;
        Object obj3 = this.b;
        switch (this.f3658a) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int i10 = WmGalleryFragment.f15097i0;
                if (zBooleanValue || !C2802g.d()) {
                    Log.d("WmGalleryFragment", "WmGalleryFragment->startActivity->dismissLockScreenTask->go to WmSettingFragment", new Object[0]);
                    ((WmGalleryFragment) obj3).startActivity((Intent) obj2);
                }
                return We.s.f9920a;
            default:
                return C1327v.y((List) obj3, (C1327v) obj2, (b0.D) obj);
        }
    }
}
