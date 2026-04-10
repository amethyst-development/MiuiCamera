package com.google.firebase.sessions;

import af.InterfaceC1191h;
import com.google.firebase.FirebaseApp;
import com.google.firebase.sessions.dagger.internal.DaggerGenerated;
import com.google.firebase.sessions.dagger.internal.Factory;
import com.google.firebase.sessions.dagger.internal.QualifierMetadata;
import com.google.firebase.sessions.dagger.internal.ScopeMetadata;
import com.google.firebase.sessions.settings.SessionsSettings;

/* JADX INFO: loaded from: classes3.dex */
@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata({"com.google.firebase.annotations.concurrent.Background"})
@DaggerGenerated
public final class FirebaseSessions_Factory implements Factory<FirebaseSessions> {
    private final Ve.a<InterfaceC1191h> backgroundDispatcherProvider;
    private final Ve.a<FirebaseApp> firebaseAppProvider;
    private final Ve.a<SessionsActivityLifecycleCallbacks> sessionsActivityLifecycleCallbacksProvider;
    private final Ve.a<SessionsSettings> settingsProvider;

    public FirebaseSessions_Factory(Ve.a<FirebaseApp> aVar, Ve.a<SessionsSettings> aVar2, Ve.a<InterfaceC1191h> aVar3, Ve.a<SessionsActivityLifecycleCallbacks> aVar4) {
        this.firebaseAppProvider = aVar;
        this.settingsProvider = aVar2;
        this.backgroundDispatcherProvider = aVar3;
        this.sessionsActivityLifecycleCallbacksProvider = aVar4;
    }

    public static FirebaseSessions_Factory create(Ve.a<FirebaseApp> aVar, Ve.a<SessionsSettings> aVar2, Ve.a<InterfaceC1191h> aVar3, Ve.a<SessionsActivityLifecycleCallbacks> aVar4) {
        return new FirebaseSessions_Factory(aVar, aVar2, aVar3, aVar4);
    }

    public static FirebaseSessions newInstance(FirebaseApp firebaseApp, SessionsSettings sessionsSettings, InterfaceC1191h interfaceC1191h, SessionsActivityLifecycleCallbacks sessionsActivityLifecycleCallbacks) {
        return new FirebaseSessions(firebaseApp, sessionsSettings, interfaceC1191h, sessionsActivityLifecycleCallbacks);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: get()Ljava/lang/Object; */
    @Override // com.google.firebase.sessions.dagger.internal.Factory, com.google.firebase.sessions.dagger.internal.Provider, Ve.a
    public FirebaseSessions get() {
        return newInstance(this.firebaseAppProvider.get(), this.settingsProvider.get(), this.backgroundDispatcherProvider.get(), this.sessionsActivityLifecycleCallbacksProvider.get());
    }
}
