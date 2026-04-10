package com.google.firebase.sessions;

import af.InterfaceC1191h;
import androidx.datastore.core.DataStore;
import com.google.firebase.sessions.dagger.internal.DaggerGenerated;
import com.google.firebase.sessions.dagger.internal.Factory;
import com.google.firebase.sessions.dagger.internal.QualifierMetadata;
import com.google.firebase.sessions.dagger.internal.ScopeMetadata;
import com.google.firebase.sessions.settings.SessionsSettings;

/* JADX INFO: loaded from: classes3.dex */
@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata({"com.google.firebase.annotations.concurrent.Background"})
@DaggerGenerated
public final class SharedSessionRepositoryImpl_Factory implements Factory<SharedSessionRepositoryImpl> {
    private final Ve.a<InterfaceC1191h> backgroundDispatcherProvider;
    private final Ve.a<ProcessDataManager> processDataManagerProvider;
    private final Ve.a<DataStore<SessionData>> sessionDataStoreProvider;
    private final Ve.a<SessionFirelogPublisher> sessionFirelogPublisherProvider;
    private final Ve.a<SessionGenerator> sessionGeneratorProvider;
    private final Ve.a<SessionsSettings> sessionsSettingsProvider;
    private final Ve.a<TimeProvider> timeProvider;

    public SharedSessionRepositoryImpl_Factory(Ve.a<SessionsSettings> aVar, Ve.a<SessionGenerator> aVar2, Ve.a<SessionFirelogPublisher> aVar3, Ve.a<TimeProvider> aVar4, Ve.a<DataStore<SessionData>> aVar5, Ve.a<ProcessDataManager> aVar6, Ve.a<InterfaceC1191h> aVar7) {
        this.sessionsSettingsProvider = aVar;
        this.sessionGeneratorProvider = aVar2;
        this.sessionFirelogPublisherProvider = aVar3;
        this.timeProvider = aVar4;
        this.sessionDataStoreProvider = aVar5;
        this.processDataManagerProvider = aVar6;
        this.backgroundDispatcherProvider = aVar7;
    }

    public static SharedSessionRepositoryImpl_Factory create(Ve.a<SessionsSettings> aVar, Ve.a<SessionGenerator> aVar2, Ve.a<SessionFirelogPublisher> aVar3, Ve.a<TimeProvider> aVar4, Ve.a<DataStore<SessionData>> aVar5, Ve.a<ProcessDataManager> aVar6, Ve.a<InterfaceC1191h> aVar7) {
        return new SharedSessionRepositoryImpl_Factory(aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7);
    }

    public static SharedSessionRepositoryImpl newInstance(SessionsSettings sessionsSettings, SessionGenerator sessionGenerator, SessionFirelogPublisher sessionFirelogPublisher, TimeProvider timeProvider, DataStore<SessionData> dataStore, ProcessDataManager processDataManager, InterfaceC1191h interfaceC1191h) {
        return new SharedSessionRepositoryImpl(sessionsSettings, sessionGenerator, sessionFirelogPublisher, timeProvider, dataStore, processDataManager, interfaceC1191h);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: get()Ljava/lang/Object; */
    @Override // com.google.firebase.sessions.dagger.internal.Factory, com.google.firebase.sessions.dagger.internal.Provider, Ve.a
    public SharedSessionRepositoryImpl get() {
        return newInstance(this.sessionsSettingsProvider.get(), this.sessionGeneratorProvider.get(), this.sessionFirelogPublisherProvider.get(), this.timeProvider.get(), this.sessionDataStoreProvider.get(), this.processDataManagerProvider.get(), this.backgroundDispatcherProvider.get());
    }
}
