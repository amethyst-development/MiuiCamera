package com.android.camera.data.data;

import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class f extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f12816a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12817c;
    public boolean d;

    @Override // com.android.camera.data.data.c
    public final boolean autoFillDefaultValueIfNotFound() {
        return this.d;
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        return this.b;
    }

    @Override // com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        return this.f12817c;
    }

    @Override // com.android.camera.data.data.c
    public final List<d> getItems() {
        return null;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return this.f12816a;
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return this.f12816a;
    }
}
