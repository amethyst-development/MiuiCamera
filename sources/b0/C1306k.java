package b0;

import f0.C2317t;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: b0.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1306k extends C2317t {
    public static final List<Integer> b;

    static {
        Object[] objArr = {180, 164, 169, 190, 164, 162};
        ArrayList arrayList = new ArrayList(6);
        for (int i10 = 0; i10 < 6; i10++) {
            Object obj = objArr[i10];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
        }
        b = Collections.unmodifiableList(arrayList);
    }

    public C1306k(W0 w02) {
        super(null);
        this.mParentDataItem = w02;
        this.mItems = new ArrayList();
    }
}
