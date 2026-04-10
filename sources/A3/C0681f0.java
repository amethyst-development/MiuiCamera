package A3;

import A.W3;
import M0.f;
import P5.AbstractC0984a;
import P5.C0998h;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.net.Uri;
import com.android.camera.R;
import com.android.camera.features.mode.cinematic.CinematicModule;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.top.MainTopBar;
import com.android.camera2.compat.theme.custom.mm.top.topbarview.MenuTopBarLayoutManager;
import com.android.camera2.compat.theme.custom.mm.top.topbarview.TopBarView;
import f6.C2338c;
import java.util.ArrayList;
import java.util.function.Consumer;

/* JADX INFO: renamed from: A3.f0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0681f0 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f683a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f684c;

    public /* synthetic */ C0681f0(int i10, Object obj, Object obj2) {
        this.f683a = i10;
        this.b = obj;
        this.f684c = obj2;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        Uri uri;
        switch (this.f683a) {
            case 0:
                com.android.camera.module.J j10 = (com.android.camera.module.J) obj;
                Q0 q02 = (Q0) this.b;
                q02.getClass();
                if (j10.getCameraManager().getCapabilities() != null && C0998h.V0(j10.getCameraManager().getCapabilities())) {
                    int moduleIndex = j10.getModuleIndex();
                    if (!"off".equals((String) this.f684c) && com.android.camera.data.data.h.A0(moduleIndex)) {
                        com.android.camera.data.data.v.j0();
                        q02.D0(com.android.camera.data.data.c.VALUE_OFF);
                        break;
                    }
                }
                break;
            case 1:
                f.a aVar = (f.a) obj;
                L0.F f10 = (L0.F) this.b;
                f10.getClass();
                Log.d("MiscTextureManager", "createTagTex: ".concat(aVar.b), new Object[0]);
                String str = aVar.b;
                boolean zEquals = str.equals("front");
                ArrayList<L0.C> arrayList = f10.d;
                if (!zEquals) {
                    arrayList.add(new L0.C(str, new C2338c(L0.d0.i(-1, str), 0)));
                } else {
                    arrayList.add(new L0.C("front", new C2338c(L0.d0.i(-1, ((Resources) this.f684c).getString(R.string.gel)), 0)));
                }
                break;
            case 2:
                if (!L9.i.c((Context) this.b, "watermarks/" + ((K9.a) this.f684c).f4259a, ((K9.b) obj).f4261a)) {
                    L9.i.f4835a.getAndAdd(1);
                }
                break;
            case 3:
                ((CinematicModule) this.b).lambda$onDoubleTap$4((Rect) this.f684c, (AbstractC0984a) obj);
                break;
            case 4:
                ((MainTopBar) this.b).lambda$updateUltraPixel$58((String) this.f684c, (V3.B) obj);
                break;
            case 5:
                ((MenuTopBarLayoutManager) this.b).lambda$fillRightViews$1((TopBarView.TopBarLayoutManager.LayoutChunkResult) this.f684c, (TopBarView.TopBarViewHolder) obj);
                break;
            default:
                W3 w32 = (W3) obj;
                l4.n nVar = (l4.n) this.b;
                nVar.getClass();
                if (w32 != null && (uri = (Uri) this.f684c) != null && uri.equals(w32.f187a)) {
                    w32.o(nVar.e == null ? -1L : r6.length);
                    break;
                }
                break;
        }
    }
}
