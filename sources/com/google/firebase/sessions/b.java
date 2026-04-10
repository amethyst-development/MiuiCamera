package com.google.firebase.sessions;

import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.datatransport.TransportRegistrar;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements ComponentFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18044a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.google.firebase.datatransport.TransportRegistrar.getComponents():java.util.List<com.google.firebase.components.Component<?>>, com.google.firebase.sessions.FirebaseSessionsRegistrar.getComponents():java.util.List<com.google.firebase.components.Component<? extends java.lang.Object>>] */
    public /* synthetic */ b(int i10) {
        this.f18044a = i10;
    }

    @Override // com.google.firebase.components.ComponentFactory
    public final Object create(ComponentContainer componentContainer) {
        switch (this.f18044a) {
            case 0:
                return FirebaseSessionsRegistrar.getComponents$lambda$1(componentContainer);
            default:
                return TransportRegistrar.lambda$getComponents$0(componentContainer);
        }
    }
}
