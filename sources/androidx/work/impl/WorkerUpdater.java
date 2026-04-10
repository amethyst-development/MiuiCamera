package androidx.work.impl;

import A.C0644w3;
import A.Q;
import A.U1;
import A.W;
import Xe.u;
import androidx.annotation.RestrictTo;
import androidx.work.Configuration;
import androidx.work.Operation;
import androidx.work.WorkInfo;
import androidx.work.WorkManager;
import androidx.work.WorkRequest;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.model.WorkSpecDao;
import androidx.work.impl.model.WorkTagDao;
import androidx.work.impl.utils.EnqueueUtilsKt;
import androidx.work.impl.utils.futures.SettableFuture;
import com.google.android.apps.photos.api.SpecialTypeMetadataQuery;
import com.google.common.util.concurrent.ListenableFuture;
import com.xiaomi.onetrack.api.al;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aK\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a!\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0014*\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u000f\u0010\u0015\u001a#\u0010\u0018\u001a\u00020\u0017*\u00020\u00112\u0006\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u001b\u0010\u001d\u001a\u00020\u001c*\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Landroidx/work/impl/Processor;", "processor", "Landroidx/work/impl/WorkDatabase;", "workDatabase", "Landroidx/work/Configuration;", SpecialTypeMetadataQuery.SPECIAL_TYPE_CONFIGURATION, "", "Landroidx/work/impl/Scheduler;", "schedulers", "Landroidx/work/impl/model/WorkSpec;", "newWorkSpec", "", "", "tags", "Landroidx/work/WorkManager$UpdateResult;", "updateWorkImpl", "(Landroidx/work/impl/Processor;Landroidx/work/impl/WorkDatabase;Landroidx/work/Configuration;Ljava/util/List;Landroidx/work/impl/model/WorkSpec;Ljava/util/Set;)Landroidx/work/WorkManager$UpdateResult;", "Landroidx/work/impl/WorkManagerImpl;", "Landroidx/work/WorkRequest;", "workRequest", "Lcom/google/common/util/concurrent/ListenableFuture;", "(Landroidx/work/impl/WorkManagerImpl;Landroidx/work/WorkRequest;)Lcom/google/common/util/concurrent/ListenableFuture;", "name", "Landroidx/work/Operation;", "enqueueUniquelyNamedPeriodic", "(Landroidx/work/impl/WorkManagerImpl;Ljava/lang/String;Landroidx/work/WorkRequest;)Landroidx/work/Operation;", "Landroidx/work/impl/OperationImpl;", al.f19808o, "LWe/s;", "failWorkTypeChanged", "(Landroidx/work/impl/OperationImpl;Ljava/lang/String;)V", "work-runtime_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class WorkerUpdater {
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static final Operation enqueueUniquelyNamedPeriodic(final WorkManagerImpl workManagerImpl, final String name, final WorkRequest workRequest) {
        l.f(workManagerImpl, "<this>");
        l.f(name, "name");
        l.f(workRequest, "workRequest");
        final OperationImpl operationImpl = new OperationImpl();
        final WorkerUpdater$enqueueUniquelyNamedPeriodic$enqueueNew$1 workerUpdater$enqueueUniquelyNamedPeriodic$enqueueNew$1 = new WorkerUpdater$enqueueUniquelyNamedPeriodic$enqueueNew$1(workRequest, workManagerImpl, name, operationImpl);
        workManagerImpl.getWorkTaskExecutor().getSerialTaskExecutor().execute(new Runnable() { // from class: androidx.work.impl.d
            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC2906a interfaceC2906a = workerUpdater$enqueueUniquelyNamedPeriodic$enqueueNew$1;
                WorkerUpdater.enqueueUniquelyNamedPeriodic$lambda$3(workManagerImpl, name, operationImpl, interfaceC2906a, workRequest);
            }
        });
        return operationImpl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void enqueueUniquelyNamedPeriodic$lambda$3(WorkManagerImpl this_enqueueUniquelyNamedPeriodic, String name, OperationImpl operation, InterfaceC2906a enqueueNew, WorkRequest workRequest) {
        l.f(this_enqueueUniquelyNamedPeriodic, "$this_enqueueUniquelyNamedPeriodic");
        l.f(name, "$name");
        l.f(operation, "$operation");
        l.f(enqueueNew, "$enqueueNew");
        l.f(workRequest, "$workRequest");
        WorkSpecDao workSpecDao = this_enqueueUniquelyNamedPeriodic.getWorkDatabase().workSpecDao();
        List<WorkSpec.IdAndState> workSpecIdAndStatesForName = workSpecDao.getWorkSpecIdAndStatesForName(name);
        if (workSpecIdAndStatesForName.size() > 1) {
            failWorkTypeChanged(operation, "Can't apply UPDATE policy to the chains of work.");
            return;
        }
        WorkSpec.IdAndState idAndState = (WorkSpec.IdAndState) u.W(workSpecIdAndStatesForName);
        if (idAndState == null) {
            enqueueNew.invoke();
            return;
        }
        WorkSpec workSpec = workSpecDao.getWorkSpec(idAndState.id);
        if (workSpec == null) {
            operation.markState(new Operation.State.FAILURE(new IllegalStateException(C0644w3.l(new StringBuilder("WorkSpec with "), idAndState.id, ", that matches a name \"", name, "\", wasn't found"))));
            return;
        }
        if (!workSpec.isPeriodic()) {
            failWorkTypeChanged(operation, "Can't update OneTimeWorker to Periodic Worker. Update operation must preserve worker's type.");
            return;
        }
        if (idAndState.state == WorkInfo.State.CANCELLED) {
            workSpecDao.delete(idAndState.id);
            enqueueNew.invoke();
            return;
        }
        WorkSpec workSpec2 = workRequest.getWorkSpec();
        WorkSpec workSpecCopy = workSpec2.copy((1048574 & 1) != 0 ? workSpec2.id : idAndState.id, (1048574 & 2) != 0 ? workSpec2.state : null, (1048574 & 4) != 0 ? workSpec2.workerClassName : null, (1048574 & 8) != 0 ? workSpec2.inputMergerClassName : null, (1048574 & 16) != 0 ? workSpec2.input : null, (1048574 & 32) != 0 ? workSpec2.output : null, (1048574 & 64) != 0 ? workSpec2.initialDelay : 0L, (1048574 & 128) != 0 ? workSpec2.intervalDuration : 0L, (1048574 & 256) != 0 ? workSpec2.flexDuration : 0L, (1048574 & 512) != 0 ? workSpec2.constraints : null, (1048574 & 1024) != 0 ? workSpec2.runAttemptCount : 0, (1048574 & 2048) != 0 ? workSpec2.backoffPolicy : null, (1048574 & 4096) != 0 ? workSpec2.backoffDelayDuration : 0L, (1048574 & 8192) != 0 ? workSpec2.lastEnqueueTime : 0L, (1048574 & 16384) != 0 ? workSpec2.minimumRetentionDuration : 0L, (1048574 & 32768) != 0 ? workSpec2.scheduleRequestedAt : 0L, (1048574 & 65536) != 0 ? workSpec2.expedited : false, (131072 & 1048574) != 0 ? workSpec2.outOfQuotaPolicy : null, (1048574 & 262144) != 0 ? workSpec2.periodCount : 0, (1048574 & 524288) != 0 ? workSpec2.generation : 0);
        try {
            Processor processor = this_enqueueUniquelyNamedPeriodic.getProcessor();
            l.e(processor, "processor");
            WorkDatabase workDatabase = this_enqueueUniquelyNamedPeriodic.getWorkDatabase();
            l.e(workDatabase, "workDatabase");
            Configuration configuration = this_enqueueUniquelyNamedPeriodic.getConfiguration();
            l.e(configuration, "configuration");
            List<Scheduler> schedulers = this_enqueueUniquelyNamedPeriodic.getSchedulers();
            l.e(schedulers, "schedulers");
            updateWorkImpl(processor, workDatabase, configuration, schedulers, workSpecCopy, workRequest.getTags());
            operation.markState(Operation.SUCCESS);
        } catch (Throwable th2) {
            operation.markState(new Operation.State.FAILURE(th2));
        }
    }

    private static final void failWorkTypeChanged(OperationImpl operationImpl, String str) {
        operationImpl.markState(new Operation.State.FAILURE(new UnsupportedOperationException(str)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final WorkManager.UpdateResult updateWorkImpl(Processor processor, final WorkDatabase workDatabase, Configuration configuration, final List<? extends Scheduler> list, final WorkSpec workSpec, final Set<String> set) {
        final String str = workSpec.id;
        final WorkSpec workSpec2 = workDatabase.workSpecDao().getWorkSpec(str);
        if (workSpec2 == null) {
            throw new IllegalArgumentException(Q.e("Worker with ", str, " doesn't exist"));
        }
        if (workSpec2.state.isFinished()) {
            return WorkManager.UpdateResult.NOT_APPLIED;
        }
        if (workSpec2.isPeriodic() ^ workSpec.isPeriodic()) {
            WorkerUpdater$updateWorkImpl$type$1 workerUpdater$updateWorkImpl$type$1 = WorkerUpdater$updateWorkImpl$type$1.INSTANCE;
            StringBuilder sb2 = new StringBuilder("Can't update ");
            sb2.append(workerUpdater$updateWorkImpl$type$1.invoke(workSpec2));
            sb2.append(" Worker to ");
            throw new UnsupportedOperationException(W.h(sb2, workerUpdater$updateWorkImpl$type$1.invoke(workSpec), " Worker. Update operation must preserve worker's type."));
        }
        final boolean zIsEnqueued = processor.isEnqueued(str);
        if (!zIsEnqueued) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((Scheduler) it.next()).cancel(str);
            }
        }
        workDatabase.runInTransaction(new Runnable() { // from class: androidx.work.impl.c
            @Override // java.lang.Runnable
            public final void run() {
                WorkerUpdater.updateWorkImpl$lambda$1(workDatabase, workSpec, workSpec2, list, str, set, zIsEnqueued);
            }
        });
        if (!zIsEnqueued) {
            Schedulers.schedule(configuration, workDatabase, list);
        }
        return zIsEnqueued ? WorkManager.UpdateResult.APPLIED_FOR_NEXT_RUN : WorkManager.UpdateResult.APPLIED_IMMEDIATELY;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateWorkImpl$lambda$1(WorkDatabase workDatabase, WorkSpec newWorkSpec, WorkSpec oldWorkSpec, List schedulers, String workSpecId, Set tags, boolean z4) {
        l.f(workDatabase, "$workDatabase");
        l.f(newWorkSpec, "$newWorkSpec");
        l.f(oldWorkSpec, "$oldWorkSpec");
        l.f(schedulers, "$schedulers");
        l.f(workSpecId, "$workSpecId");
        l.f(tags, "$tags");
        WorkSpecDao workSpecDao = workDatabase.workSpecDao();
        WorkTagDao workTagDao = workDatabase.workTagDao();
        workSpecDao.updateWorkSpec(EnqueueUtilsKt.wrapInConstraintTrackingWorkerIfNeeded(schedulers, newWorkSpec.copy((1048574 & 1) != 0 ? newWorkSpec.id : null, (1048574 & 2) != 0 ? newWorkSpec.state : oldWorkSpec.state, (1048574 & 4) != 0 ? newWorkSpec.workerClassName : null, (1048574 & 8) != 0 ? newWorkSpec.inputMergerClassName : null, (1048574 & 16) != 0 ? newWorkSpec.input : null, (1048574 & 32) != 0 ? newWorkSpec.output : null, (1048574 & 64) != 0 ? newWorkSpec.initialDelay : 0L, (1048574 & 128) != 0 ? newWorkSpec.intervalDuration : 0L, (1048574 & 256) != 0 ? newWorkSpec.flexDuration : 0L, (1048574 & 512) != 0 ? newWorkSpec.constraints : null, (1048574 & 1024) != 0 ? newWorkSpec.runAttemptCount : oldWorkSpec.runAttemptCount, (1048574 & 2048) != 0 ? newWorkSpec.backoffPolicy : null, (1048574 & 4096) != 0 ? newWorkSpec.backoffDelayDuration : 0L, (1048574 & 8192) != 0 ? newWorkSpec.lastEnqueueTime : oldWorkSpec.lastEnqueueTime, (1048574 & 16384) != 0 ? newWorkSpec.minimumRetentionDuration : 0L, (1048574 & 32768) != 0 ? newWorkSpec.scheduleRequestedAt : 0L, (1048574 & 65536) != 0 ? newWorkSpec.expedited : false, (131072 & 1048574) != 0 ? newWorkSpec.outOfQuotaPolicy : null, (1048574 & 262144) != 0 ? newWorkSpec.periodCount : 0, (1048574 & 524288) != 0 ? newWorkSpec.generation : oldWorkSpec.getGeneration() + 1)));
        workTagDao.deleteByWorkSpecId(workSpecId);
        workTagDao.insertTags(workSpecId, tags);
        if (z4) {
            return;
        }
        workSpecDao.markWorkSpecScheduled(workSpecId, -1L);
        workDatabase.workProgressDao().delete(workSpecId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateWorkImpl$lambda$2(SettableFuture settableFuture, WorkManagerImpl this_updateWorkImpl, WorkRequest workRequest) {
        l.f(this_updateWorkImpl, "$this_updateWorkImpl");
        l.f(workRequest, "$workRequest");
        if (settableFuture.isCancelled()) {
            return;
        }
        try {
            Processor processor = this_updateWorkImpl.getProcessor();
            l.e(processor, "processor");
            WorkDatabase workDatabase = this_updateWorkImpl.getWorkDatabase();
            l.e(workDatabase, "workDatabase");
            Configuration configuration = this_updateWorkImpl.getConfiguration();
            l.e(configuration, "configuration");
            List<Scheduler> schedulers = this_updateWorkImpl.getSchedulers();
            l.e(schedulers, "schedulers");
            settableFuture.set(updateWorkImpl(processor, workDatabase, configuration, schedulers, workRequest.getWorkSpec(), workRequest.getTags()));
        } catch (Throwable th2) {
            settableFuture.setException(th2);
        }
    }

    public static final ListenableFuture<WorkManager.UpdateResult> updateWorkImpl(WorkManagerImpl workManagerImpl, WorkRequest workRequest) {
        l.f(workManagerImpl, "<this>");
        l.f(workRequest, "workRequest");
        SettableFuture future = SettableFuture.create();
        workManagerImpl.getWorkTaskExecutor().getSerialTaskExecutor().execute(new U1(3, future, workManagerImpl, workRequest));
        l.e(future, "future");
        return future;
    }
}
