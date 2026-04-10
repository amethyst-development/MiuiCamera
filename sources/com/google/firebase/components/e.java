package com.google.firebase.components;

import com.google.firebase.crashlytics.CrashlyticsRegistrar;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements ComponentFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17968a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e(Object obj, int i10) {
        this.f17968a = i10;
        this.b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.google.firebase.crashlytics.CrashlyticsRegistrar.a(com.google.firebase.crashlytics.CrashlyticsRegistrar, com.google.firebase.components.ComponentContainer):com.google.firebase.crashlytics.FirebaseCrashlytics */
    @Override // com.google.firebase.components.ComponentFactory
    public final Object create(ComponentContainer componentContainer) {
        int i10 = this.f17968a;
        Object obj = this.b;
        switch (i10) {
            case 0:
                return Component.lambda$of$1(obj, componentContainer);
            default:
                return ((CrashlyticsRegistrar) obj).buildCrashlytics(componentContainer);
        }
    }
}
