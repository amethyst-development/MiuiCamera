package com.google.firebase.components;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface ComponentRegistrarProcessor {
    public static final ComponentRegistrarProcessor NOOP = new K2.j(13);

    List<Component<?>> processRegistrar(ComponentRegistrar componentRegistrar);
}
