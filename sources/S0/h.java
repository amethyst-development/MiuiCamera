package S0;

import androidx.fragment.app.FragmentActivity;
import com.xiaomi.camera.cloudfilter.constant.CameraType;
import com.xiaomi.camera.cloudfilter.entity.CloudFilter;
import com.xiaomi.camera.cloudfilter.entity.CloudFilterData;
import com.xiaomi.camera.cloudfilter.entity.CloudFilterItem;
import com.xiaomi.camera.cloudfilter.entity.DataFilter;
import java.util.function.Function;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8347a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8348c;

    public /* synthetic */ h(int i10, Object obj, Object obj2) {
        this.f8347a = i10;
        this.b = obj;
        this.f8348c = obj2;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f8347a) {
            case 0:
                CloudFilter cloudFilter = (CloudFilter) obj;
                int value = CameraType.CAMERA_BACK_ID.getValue();
                DataFilter dataFilter = (DataFilter) this.b;
                return new CloudFilterItem(value, dataFilter.getModuleName(), dataFilter.getModuleType(), dataFilter.getCategoryType(), cloudFilter.getExtra(), cloudFilter.getFilterId(), cloudFilter.getImgUrl(), cloudFilter.getNewImgUrl(), cloudFilter.getInitValue(), cloudFilter.getName(), cloudFilter.getNameId(), cloudFilter.getRenderType(), cloudFilter.getResUrl(), ((CloudFilterData) this.f8348c).getFilterConfig().getTranslation(), Boolean.parseBoolean(cloudFilter.isLeicaFilter()), cloudFilter.getFilterType(), cloudFilter.getFilterTypeIconUrl(), cloudFilter.getSupportDeviceList(), cloudFilter.getUnSupportDeviceList());
            default:
                p3.j jVar = (p3.j) this.b;
                jVar.getClass();
                return jVar.b(((FragmentActivity) this.f8348c).getSupportFragmentManager(), ((T.c) obj).f8495a);
        }
    }
}
