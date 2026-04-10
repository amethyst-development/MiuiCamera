package com.xiaomi.camera;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.startup.Initializer;
import java.util.Collections;
import java.util.List;
import p9.C3147a;

/* JADX INFO: loaded from: classes4.dex */
public class CodecInitializer implements Initializer<Void> {
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // androidx.startup.Initializer
    @NonNull
    public final Void create(@NonNull Context context) {
        C3147a.f27471a = context;
        return null;
    }

    @Override // androidx.startup.Initializer
    @NonNull
    public final List<Class<? extends Initializer<?>>> dependencies() {
        return Collections.emptyList();
    }
}
