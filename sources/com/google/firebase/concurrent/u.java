package com.google.firebase.concurrent;

import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.sessions.FirebaseSessionsRegistrar;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class u implements ComponentFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17999a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.google.firebase.concurrent.ExecutorsRegistrar.getComponents():java.util.List<com.google.firebase.components.Component<?>>, com.google.firebase.sessions.FirebaseSessionsRegistrar.getComponents():java.util.List<com.google.firebase.components.Component<? extends java.lang.Object>>] */
    public /* synthetic */ u(int i10) {
        this.f17999a = i10;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.google.firebase.sessions.FirebaseSessionsRegistrar.b(com.google.firebase.components.ComponentContainer):com.google.firebase.sessions.FirebaseSessions */
    @Override // com.google.firebase.components.ComponentFactory
    public final Object create(ComponentContainer componentContainer) {
        switch (this.f17999a) {
            case 0:
                return ExecutorsRegistrar.lambda$getComponents$7(componentContainer);
            default:
                return FirebaseSessionsRegistrar.getComponents$lambda$0(componentContainer);
        }
    }
}
