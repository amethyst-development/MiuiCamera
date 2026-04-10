package com.google.firebase.sessions;

import af.InterfaceC1188e;
import cf.AbstractC1446c;
import cf.InterfaceC1448e;
import com.google.firebase.sessions.InstallationId;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC1448e(c = "com.google.firebase.sessions.InstallationId$Companion", f = "InstallationId.kt", l = {31, 39}, m = "create")
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class InstallationId$Companion$create$1 extends AbstractC1446c {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ InstallationId.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstallationId$Companion$create$1(InstallationId.Companion companion, InterfaceC1188e<? super InstallationId$Companion$create$1> interfaceC1188e) {
        super(interfaceC1188e);
        this.this$0 = companion;
    }

    @Override // cf.AbstractC1444a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.create(null, this);
    }
}
