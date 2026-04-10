package com.faceunity.core.schedule;

import kotlin.Metadata;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 2})
final class FUThreadSchedule$sam$java_lang_Runnable$0 implements Runnable {
    private final /* synthetic */ InterfaceC2906a function;

    public FUThreadSchedule$sam$java_lang_Runnable$0(InterfaceC2906a interfaceC2906a) {
        this.function = interfaceC2906a;
    }

    @Override // java.lang.Runnable
    public final /* synthetic */ void run() {
        l.e(this.function.invoke(), "invoke(...)");
    }
}
