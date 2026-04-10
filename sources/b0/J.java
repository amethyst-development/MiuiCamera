package b0;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class J extends f0.W {
    public static final List<Integer> b;

    static {
        Object[] objArr = {180, 169, 164, 190, 227, 162};
        ArrayList arrayList = new ArrayList(6);
        for (int i10 = 0; i10 < 6; i10++) {
            Object obj = objArr[i10];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
        }
        b = Collections.unmodifiableList(arrayList);
    }

    public J(W0 w02) {
        super(null);
        this.mParentDataItem = w02;
        this.mItems = new ArrayList();
    }

    public static final boolean j(int i10) {
        return b.contains(Integer.valueOf(i10));
    }

    @Override // f0.W, com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentConfigMasterFilter";
    }
}
