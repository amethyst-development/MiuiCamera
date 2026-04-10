package com.google.mlkit.vision.common;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.internal.mlkit_vision_common.zzp;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class Triangle<T> {
    private final zzp zza;

    @KeepForSdk
    public Triangle(@NonNull T t10, @NonNull T t11, @NonNull T t12) {
        this.zza = zzp.zzj(t10, t11, t12);
    }

    @NonNull
    public List<T> getAllPoints() {
        return this.zza;
    }
}
