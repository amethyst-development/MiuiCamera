package b0;

import com.android.camera.log.Log;
import com.google.mlkit.common.MlKitException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: renamed from: b0.C, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1285C extends f0.N {
    public static final List<Integer> e;
    public final ArrayList d;

    static {
        Integer[] numArr = {163, 167, 175, Integer.valueOf(MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR), 225, 229, 171, 228, 183, 180, 169, 164, 190, 227, 162};
        ArrayList arrayList = new ArrayList(15);
        for (int i10 = 0; i10 < 15; i10++) {
            Integer num = numArr[i10];
            Objects.requireNonNull(num);
            arrayList.add(num);
        }
        e = Collections.unmodifiableList(arrayList);
    }

    public C1285C(W0 w02) {
        super(null);
        this.mParentDataItem = w02;
        this.d = new ArrayList();
        String strL = this.mParentDataItem.l("filter_slide_key", null);
        if (strL == null) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(strL);
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                this.d.add(jSONArray.getString(i10));
            }
        } catch (JSONException e2) {
            Log.e(this.TAG, "the exception is " + e2, new Object[0]);
        }
    }

    @Override // f0.N, f0.M, com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentConfigFilterSlide";
    }

    @Override // f0.N
    public final void i(int i10) {
        this.f21769a = i10;
        ArrayList arrayList = this.d;
        if (arrayList.contains(getKey(this.mCurrentMode))) {
            return;
        }
        arrayList.add(getKey(this.mCurrentMode));
        T9.a aVar = this.mParentDataItem;
        aVar.f();
        aVar.q("filter_slide_key", j());
        aVar.b();
    }

    public final String j() {
        JSONArray jSONArray = new JSONArray();
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            jSONArray.put((String) it.next());
        }
        return jSONArray.toString();
    }

    public final void k(T9.a aVar) {
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = e.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            ArrayList<String> arrayList2 = this.d;
            if (!zHasNext) {
                arrayList2.removeAll(arrayList);
                aVar.q("filter_slide_key", j());
                aVar.d();
                return;
            } else {
                int iIntValue = it.next().intValue();
                for (String str : arrayList2) {
                    if (str.startsWith(String.valueOf(iIntValue))) {
                        aVar.r(str);
                        arrayList.add(str);
                    }
                }
            }
        }
    }
}
