package S0;

import V3.InterfaceC1087o0;
import android.graphics.Point;
import android.view.View;
import b0.U;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.android.camera.litegallery.GalleryContainerManager;
import com.android.camera.ui.DragLayout;
import com.android.camera2.compat.theme.custom.mm.top.MainTopBar;
import com.android.camera2.compat.theme.custom.mm.top.topbarview.MenuTopBarLayoutManager;
import com.android.camera2.compat.theme.custom.mm.top.topbarview.TopBarView;
import com.xiaomi.camera.cloudfilter.entity.CloudFilterData;
import g5.InterfaceC2632a;
import java.util.ArrayList;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8345a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8346c;

    public /* synthetic */ g(int i10, Object obj, Object obj2) {
        this.f8345a = i10;
        this.b = obj;
        this.f8346c = obj2;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        Object obj2 = this.f8346c;
        Object obj3 = this.b;
        switch (this.f8345a) {
            case 0:
                ((CloudFilterData) obj3).getFilterConfig().getFilterList().forEach(new d(0, (Integer) obj, (ArrayList) obj2));
                break;
            case 1:
                ((MainTopBar) obj3).lambda$onRatioClick$7((View) obj2, (U) obj);
                break;
            case 2:
                ((MenuTopBarLayoutManager) obj3).lambda$fillLeftViews$0((TopBarView.TopBarLayoutManager.LayoutChunkResult) obj2, (TopBarView.TopBarViewHolder) obj);
                break;
            case 3:
                ((CosmeticMirrorModule) obj3).lambda$onSingleTapUp$0((Point) obj2, (InterfaceC1087o0) obj);
                break;
            case 4:
                ((InterfaceC2632a) obj).p5((String) obj3, (DragLayout.c) obj2);
                break;
            default:
                String str = GalleryContainerManager.f15485s;
                GalleryContainerManager galleryContainerManager = (GalleryContainerManager) obj3;
                galleryContainerManager.getClass();
                ((CompletableFuture) obj).thenAccept((Consumer) new O5.e(2, galleryContainerManager, (com.android.camera.litegallery.a) obj2));
                break;
        }
    }
}
