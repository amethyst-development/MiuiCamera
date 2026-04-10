package f0;

import android.view.DisplayCutout;
import com.android.camera.module.BaseModule;
import com.android.camera.ui.DragLayout;
import com.android.camera2.compat.theme.custom.mm.top.M0;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;

/* JADX INFO: renamed from: f0.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2322y implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21985a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C2322y(Object obj, int i10) {
        this.f21985a = i10;
        this.b = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f21985a) {
            case 0:
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.b;
                concurrentHashMap.clear();
                concurrentHashMap.put(M0.g.MAIN_SOURCE, (Integer) obj);
                break;
            case 1:
                DragLayout.c cVar = (DragLayout.c) obj;
                if (cVar != null) {
                    cVar.E8((A.Z) this.b);
                }
                break;
            case 2:
                k3.t tVar = (k3.t) this.b;
                tVar.getClass();
                tVar.f23246q = ((DisplayCutout) obj).getBoundingRectLeft();
                break;
            case 3:
                ((M0) this.b).invoke(obj);
                break;
            default:
                ((T3.a) obj).v0(((BaseModule) this.b).getModuleIndex());
                break;
        }
    }
}
