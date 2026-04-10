package S0;

import A.W3;
import V3.j1;
import android.net.Uri;
import android.view.View;
import com.android.camera.fragment.bottom.action.FragmentBottomAction;
import com.android.camera.log.LogC;
import com.xiaomi.camera.cloudfilter.entity.CloudFilter;
import f0.C2291D;
import java.util.ArrayList;
import java.util.Optional;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8340a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8341c;

    public /* synthetic */ d(int i10, Object obj, Object obj2) {
        this.f8340a = i10;
        this.b = obj;
        this.f8341c = obj2;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        Object obj2 = this.f8341c;
        Object obj3 = this.b;
        switch (this.f8340a) {
            case 0:
                CloudFilter cloudFilter = (CloudFilter) obj;
                if (cloudFilter.getFilterId() == ((Integer) obj3).intValue()) {
                    ((ArrayList) obj2).add(cloudFilter);
                }
                break;
            case 1:
                int i10 = FragmentBottomAction.f13776r0;
                FragmentBottomAction fragmentBottomAction = (FragmentBottomAction) obj3;
                fragmentBottomAction.getClass();
                fragmentBottomAction.b = ((c1.l) ((Optional) obj2).get()).c();
                break;
            case 2:
                W3 w32 = (W3) obj;
                l4.h hVar = (l4.h) obj3;
                if (w32 == null) {
                    hVar.getClass();
                    break;
                } else {
                    LogC.v("ImageSaveRequest", "previewThumbnailHash: " + hVar.f23487y + ", current thumbnail hash: " + w32.hashCode(), new Object[0]);
                    Uri uri = (Uri) obj2;
                    if (hVar.f23487y <= 0 || w32.hashCode() == hVar.f23487y) {
                        w32.q(uri);
                    }
                    if (uri != null && uri.equals(w32.f187a)) {
                        w32.o(hVar.e == null ? -1L : r4.length);
                        break;
                    }
                }
                break;
            default:
                ((j1) obj).xa((C2291D) obj3, (View) obj2, 165);
                break;
        }
    }
}
