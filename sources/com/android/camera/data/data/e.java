package com.android.camera.data.data;

import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class e extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f12815a;

    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        throw new RuntimeException("provided by TypeItem");
    }

    @Override // com.android.camera.data.data.c
    public final List<d> getItems() {
        throw new RuntimeException("refactor later");
    }

    @Override // com.android.camera.data.data.c
    @CallSuper
    public final String getKey(int i10) {
        throw new RuntimeException("provided by TypeItem");
    }

    @Override // com.android.camera.data.data.c
    public final boolean isEmpty() {
        ArrayList arrayList = this.f12815a;
        return arrayList == null || arrayList.isEmpty();
    }
}
