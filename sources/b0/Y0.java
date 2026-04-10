package b0;

import com.xiaomi.camera.cloudfilter.entity.CloudFilterItem;
import com.xiaomi.camera.cloudfilter.entity.FilterData;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public interface Y0 {
    void initItems(int i10);

    void mapToCloudItems(int i10, Map<Integer, List<FilterData<CloudFilterItem>>> map);
}
