package L0;

import android.app.Activity;
import androidx.view.ViewModelStoreOwner;
import com.android.camera.litegallery.a;
import com.android.camera2.compat.theme.custom.mm.top.StrikethroughImageView;
import com.android.camera2.compat.theme.custom.mm.top.extratopbar.FragmentExtraTopConfig;
import com.xiaomi.camera.cloudfilter.entity.CloudFilterItem;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class L implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4518a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A.q.apply(java.lang.Object):java.lang.Object, V1.j.onClick(android.view.View):void, com.android.camera.litegallery.GalleryContainerManager.f():boolean, com.android.camera2.compat.theme.custom.mm.top.extratopbar.FragmentExtraTopConfig.handleExtraTopBarNeedHideViews(java.util.function.Consumer<android.view.View>):void] */
    public /* synthetic */ L(int i10) {
        this.f4518a = i10;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f4518a) {
            case 0:
                InterfaceC0915g interfaceC0915g = (InterfaceC0915g) obj;
                return interfaceC0915g.c() != EnumC0933z.b && interfaceC0915g.q() == A.FULL;
            case 1:
                CloudFilterItem cloudFilterItem = (CloudFilterItem) obj;
                String initValue = cloudFilterItem.getInitValue();
                String name = cloudFilterItem.getName();
                int i10 = Integer.parseInt(initValue);
                return i10 >= 0 && i10 <= 100 && name.length() <= 10;
            case 2:
                return ((Activity) obj) instanceof ViewModelStoreOwner;
            case 3:
                return FragmentExtraTopConfig.lambda$handleExtraTopBarNeedHideViews$2((StrikethroughImageView) obj);
            case 4:
                return ((a.InterfaceC0215a) obj).isPlaying();
            default:
                Integer num = (Integer) obj;
                return (240 == num.intValue() || num.intValue() == 0) ? false : true;
        }
    }
}
