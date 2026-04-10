package com.google.firebase.sessions;

import af.InterfaceC1191h;
import com.google.firebase.FirebaseApp;
import com.google.firebase.installations.FirebaseInstallationsApi;
import com.google.firebase.sessions.dagger.internal.DaggerGenerated;
import com.google.firebase.sessions.dagger.internal.Factory;
import com.google.firebase.sessions.dagger.internal.QualifierMetadata;
import com.google.firebase.sessions.dagger.internal.ScopeMetadata;
import com.google.firebase.sessions.settings.SessionsSettings;

/* JADX INFO: loaded from: classes3.dex */
@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata({"com.google.firebase.annotations.concurrent.Background"})
@DaggerGenerated
public final class SessionFirelogPublisherImpl_Factory implements Factory<SessionFirelogPublisherImpl> {
    private final Ve.a<InterfaceC1191h> backgroundDispatcherProvider;
    private final Ve.a<EventGDTLoggerInterface> eventGDTLoggerProvider;
    private final Ve.a<FirebaseApp> firebaseAppProvider;
    private final Ve.a<FirebaseInstallationsApi> firebaseInstallationsProvider;
    private final Ve.a<SessionsSettings> sessionSettingsProvider;

    public SessionFirelogPublisherImpl_Factory(Ve.a<FirebaseApp> aVar, Ve.a<FirebaseInstallationsApi> aVar2, Ve.a<SessionsSettings> aVar3, Ve.a<EventGDTLoggerInterface> aVar4, Ve.a<InterfaceC1191h> aVar5) {
        this.firebaseAppProvider = aVar;
        this.firebaseInstallationsProvider = aVar2;
        this.sessionSettingsProvider = aVar3;
        this.eventGDTLoggerProvider = aVar4;
        this.backgroundDispatcherProvider = aVar5;
    }

    public static SessionFirelogPublisherImpl_Factory create(Ve.a<FirebaseApp> aVar, Ve.a<FirebaseInstallationsApi> aVar2, Ve.a<SessionsSettings> aVar3, Ve.a<EventGDTLoggerInterface> aVar4, Ve.a<InterfaceC1191h> aVar5) {
        return new SessionFirelogPublisherImpl_Factory(aVar, aVar2, aVar3, aVar4, aVar5);
    }

    public static SessionFirelogPublisherImpl newInstance(FirebaseApp firebaseApp, FirebaseInstallationsApi firebaseInstallationsApi, SessionsSettings sessionsSettings, EventGDTLoggerInterface eventGDTLoggerInterface, InterfaceC1191h interfaceC1191h) {
        return new SessionFirelogPublisherImpl(firebaseApp, firebaseInstallationsApi, sessionsSettings, eventGDTLoggerInterface, interfaceC1191h);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: get()Ljava/lang/Object; */
    @Override // com.google.firebase.sessions.dagger.internal.Factory, com.google.firebase.sessions.dagger.internal.Provider, Ve.a
    public SessionFirelogPublisherImpl get() {
        return newInstance(this.firebaseAppProvider.get(), this.firebaseInstallationsProvider.get(), this.sessionSettingsProvider.get(), this.eventGDTLoggerProvider.get(), this.backgroundDispatcherProvider.get());
    }
}
