package S0;

import P5.AbstractC0984a;
import V3.c1;
import android.graphics.Rect;
import b0.C1300h;
import b0.F;
import com.android.camera.module.BaseModule;
import com.android.camera2.compat.theme.custom.mm.top.MainTopBar;
import com.xiaomi.camera.cloudfilter.entity.CloudFilter;
import com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase;
import java.util.ArrayList;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8338a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8339c;

    public /* synthetic */ c(int i10, Object obj, Object obj2) {
        this.f8338a = i10;
        this.b = obj;
        this.f8339c = obj2;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f8338a) {
            case 0:
                CloudFilter cloudFilter = (CloudFilter) obj;
                if (cloudFilter.getFilterId() == ((Integer) this.b).intValue()) {
                    ((ArrayList) this.f8339c).add(cloudFilter);
                }
                break;
            case 1:
                ((BaseModule) this.b).lambda$onDoubleTapStartTrackFocus$13((Rect) this.f8339c, (AbstractC0984a) obj);
                break;
            case 2:
                MainTopBar.lambda$onBeautyModeClick$21((C1300h) this.b, (String) this.f8339c, (c1) obj);
                break;
            case 3:
                ((MainTopBar) this.b).lambda$onHdrClick$5((F) this.f8339c, (c1) obj);
                break;
            default:
                ((DualVideoModuleBase) this.b).lambda$updateMtkPipDevices$14((int[]) this.f8339c, (AbstractC0984a) obj);
                break;
        }
    }
}
