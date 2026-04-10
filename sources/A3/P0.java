package A3;

import P5.C0998h;
import V3.InterfaceC1070g;
import android.view.View;
import com.android.camera2.compat.theme.custom.mm.top.StrikethroughImageView;
import com.android.camera2.compat.theme.custom.mm.top.extratopbar.FragmentExtraTopConfig;
import com.xiaomi.camera.cloudfilter.entity.CloudFilterData;
import f0.C2308j;
import java.util.ArrayList;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class P0 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f560a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f561c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ P0(int i10, Object obj, Object obj2) {
        this.f560a = i10;
        this.b = obj;
        this.f561c = obj2;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f560a) {
            case 0:
                com.android.camera.module.J j10 = (com.android.camera.module.J) obj;
                Q0 q02 = (Q0) this.b;
                q02.getClass();
                if (j10.getCameraManager().getCapabilities() != null && C0998h.V0(j10.getCameraManager().getCapabilities())) {
                    int moduleIndex = j10.getModuleIndex();
                    if (!"off".equals((String) this.f561c) && com.android.camera.data.data.h.A0(moduleIndex)) {
                        com.android.camera.data.data.v.j0();
                        q02.D0(com.android.camera.data.data.c.VALUE_OFF);
                        break;
                    }
                }
                break;
            case 1:
                ((CloudFilterData) this.b).getFilterConfig().getFilterList().forEach(new S0.c(0, (Integer) obj, (ArrayList) this.f561c));
                break;
            case 2:
                ((InterfaceC1070g) obj).of((String) this.f561c, (String) this.b);
                break;
            case 3:
                ((FragmentExtraTopConfig) this.b).lambda$showConfigItem$8((int[]) this.f561c, (StrikethroughImageView) obj);
                break;
            default:
                ((V3.j1) obj).xa((C2308j) this.b, (View) this.f561c, 3392);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ P0(String str, String str2) {
        this.f560a = 2;
        this.f561c = str;
        this.b = str2;
    }
}
