package b0;

import A.C0644w3;
import com.google.mlkit.common.MlKitException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: b0.B, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1284B extends f0.L {
    public static final List<Integer> e;

    static {
        Object[] objArr = {163, 167, 175, Integer.valueOf(MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR), 225, 229, 171, 228, 183};
        ArrayList arrayList = new ArrayList(9);
        for (int i10 = 0; i10 < 9; i10++) {
            Object obj = objArr[i10];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
        }
        e = Collections.unmodifiableList(arrayList);
    }

    public C1284B(W0 w02) {
        super(null);
        this.mParentDataItem = w02;
        this.mItems = new ArrayList();
    }

    @Override // f0.L, com.android.camera.data.data.c
    public final String getKey(int i10) {
        if (com.android.camera.module.L.m(i10)) {
            return "pref_camera_shader_coloreffect_key_225";
        }
        String strI = C0644w3.i("pref_camera_shader_coloreffect_key_", i10);
        return com.android.camera.data.data.h.o0() ? com.android.camera.data.data.c.getKey4ExternalScreen(strI) : strI;
    }
}
