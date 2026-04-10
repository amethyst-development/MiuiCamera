package A;

import L0.EnumC0933z;
import L0.InterfaceC0915g;
import com.android.camera.Camera;
import com.android.camera.litegallery.a;
import com.android.camera.ui.ZoomViewMM;
import com.xiaomi.camera.cloudfilter.entity.CloudFilterItem;
import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class D0 implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A.x1.run():void, L0.k.apply(java.lang.Object):java.lang.Object, S0.f.accept(java.lang.Object):void, com.android.camera.fragment.manually.FragmentProPanel.onPageScrolled(int, float, int):void, com.android.camera.litegallery.GalleryContainerManager.f():boolean, com.android.camera.ui.C0.run():void, com.xiaomi.microfilm.dualcam.mode.DualVideoRecordModule.onCameraPickerClicked(android.view.View):boolean] */
    public /* synthetic */ D0(int i10) {
        this.f19a = i10;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f19a) {
            case 0:
                return ((Camera) obj).f11993n;
            case 1:
                return ((InterfaceC0915g) obj).getSelectedIndex() == M0.h.f5078c;
            case 2:
                return ((InterfaceC0915g) obj).c() == EnumC0933z.f4626c;
            case 3:
                return ((CloudFilterItem) obj).supported();
            case 4:
                int i10 = ZoomViewMM.f16787s0;
                return ((ZoomViewMM.c) obj).b == 1.0f;
            case 5:
                return ((List) obj).size() > 1;
            default:
                return Objects.nonNull((a.InterfaceC0215a) obj);
        }
    }
}
