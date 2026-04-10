package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.Context;
import com.google.android.datatransport.runtime.backends.BackendRegistry;
import com.google.android.datatransport.runtime.dagger.internal.DaggerGenerated;
import com.google.android.datatransport.runtime.dagger.internal.Factory;
import com.google.android.datatransport.runtime.dagger.internal.QualifierMetadata;
import com.google.android.datatransport.runtime.dagger.internal.ScopeMetadata;
import com.google.android.datatransport.runtime.scheduling.persistence.ClientHealthMetricsStore;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import com.google.android.datatransport.runtime.time.Clock;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
@QualifierMetadata({"com.google.android.datatransport.runtime.time.WallTime", "com.google.android.datatransport.runtime.time.Monotonic"})
@ScopeMetadata
@DaggerGenerated
public final class Uploader_Factory implements Factory<Uploader> {
    private final Ve.a<BackendRegistry> backendRegistryProvider;
    private final Ve.a<ClientHealthMetricsStore> clientHealthMetricsStoreProvider;
    private final Ve.a<Clock> clockProvider;
    private final Ve.a<Context> contextProvider;
    private final Ve.a<EventStore> eventStoreProvider;
    private final Ve.a<Executor> executorProvider;
    private final Ve.a<SynchronizationGuard> guardProvider;
    private final Ve.a<Clock> uptimeClockProvider;
    private final Ve.a<WorkScheduler> workSchedulerProvider;

    public Uploader_Factory(Ve.a<Context> aVar, Ve.a<BackendRegistry> aVar2, Ve.a<EventStore> aVar3, Ve.a<WorkScheduler> aVar4, Ve.a<Executor> aVar5, Ve.a<SynchronizationGuard> aVar6, Ve.a<Clock> aVar7, Ve.a<Clock> aVar8, Ve.a<ClientHealthMetricsStore> aVar9) {
        this.contextProvider = aVar;
        this.backendRegistryProvider = aVar2;
        this.eventStoreProvider = aVar3;
        this.workSchedulerProvider = aVar4;
        this.executorProvider = aVar5;
        this.guardProvider = aVar6;
        this.clockProvider = aVar7;
        this.uptimeClockProvider = aVar8;
        this.clientHealthMetricsStoreProvider = aVar9;
    }

    public static Uploader_Factory create(Ve.a<Context> aVar, Ve.a<BackendRegistry> aVar2, Ve.a<EventStore> aVar3, Ve.a<WorkScheduler> aVar4, Ve.a<Executor> aVar5, Ve.a<SynchronizationGuard> aVar6, Ve.a<Clock> aVar7, Ve.a<Clock> aVar8, Ve.a<ClientHealthMetricsStore> aVar9) {
        return new Uploader_Factory(aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar9);
    }

    public static Uploader newInstance(Context context, BackendRegistry backendRegistry, EventStore eventStore, WorkScheduler workScheduler, Executor executor, SynchronizationGuard synchronizationGuard, Clock clock, Clock clock2, ClientHealthMetricsStore clientHealthMetricsStore) {
        return new Uploader(context, backendRegistry, eventStore, workScheduler, executor, synchronizationGuard, clock, clock2, clientHealthMetricsStore);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: get()Ljava/lang/Object; */
    @Override // com.google.android.datatransport.runtime.dagger.internal.Factory, Ve.a
    public Uploader get() {
        return newInstance(this.contextProvider.get(), this.backendRegistryProvider.get(), this.eventStoreProvider.get(), this.workSchedulerProvider.get(), this.executorProvider.get(), this.guardProvider.get(), this.clockProvider.get(), this.uptimeClockProvider.get(), this.clientHealthMetricsStoreProvider.get());
    }
}
