package com.google.firebase.sessions.api;

import af.InterfaceC1188e;
import cf.AbstractC1446c;
import cf.InterfaceC1448e;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC1448e(c = "com.google.firebase.sessions.api.FirebaseSessionsDependencies", f = "FirebaseSessionsDependencies.kt", l = {110}, m = "getRegisteredSubscribers$com_google_firebase_firebase_sessions")
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class FirebaseSessionsDependencies$getRegisteredSubscribers$1 extends AbstractC1446c {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FirebaseSessionsDependencies this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FirebaseSessionsDependencies$getRegisteredSubscribers$1(FirebaseSessionsDependencies firebaseSessionsDependencies, InterfaceC1188e<? super FirebaseSessionsDependencies$getRegisteredSubscribers$1> interfaceC1188e) {
        super(interfaceC1188e);
        this.this$0 = firebaseSessionsDependencies;
    }

    @Override // cf.AbstractC1444a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getRegisteredSubscribers$com_google_firebase_firebase_sessions(this);
    }
}
