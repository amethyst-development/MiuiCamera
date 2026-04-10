package b0;

import A.C0644w3;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class I extends com.android.camera.data.data.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List<Integer> f11213a;

    static {
        Object[] objArr = {171, 163};
        ArrayList arrayList = new ArrayList(2);
        for (int i10 = 0; i10 < 2; i10++) {
            Object obj = objArr[i10];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
        }
        f11213a = Collections.unmodifiableList(arrayList);
    }

    public final boolean g(int i10) {
        return "pref_beautify_makeups_none".equals(super.getComponentValue(i10));
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        return "pref_beautify_makeups_none";
    }

    @Override // com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        return O9.f.beauty_fragment_tab_name_makeups;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        return null;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return C0644w3.i("pref_makeups_type_key_", i10);
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentRunningMakeups";
    }
}
