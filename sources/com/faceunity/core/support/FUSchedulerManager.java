package com.faceunity.core.support;

import We.s;
import com.faceunity.toolbox.async.FUAsyncTask;
import com.faceunity.toolbox.async.FUSerialScheduler;
import com.xiaomi.onetrack.api.al;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000A\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0007*\u0001\u0018\u0018\u0000 \u001b2\u00020\u0001:\u0003\u001b\u001c\u001dB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\n\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\u0004\b\n\u0010\tR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\"\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00060\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0012\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001e"}, d2 = {"Lcom/faceunity/core/support/FUSchedulerManager;", "", "<init>", "()V", "LWe/s;", "scheduleNext", "Lkotlin/Function0;", "unit", "executeGLEvent", "(Llf/a;)V", "addOrdinaryEvent", "Lcom/faceunity/toolbox/async/FUSerialScheduler;", "mSerialScheduler", "Lcom/faceunity/toolbox/async/FUSerialScheduler;", "", "mOrdinaryEventQueue", "Ljava/util/List;", "", "mOrdinaryTaskStatus", "Z", "Ljava/lang/Object;", "mTaskLock", "Ljava/lang/Object;", "mAddOrdinaryLock", "com/faceunity/core/support/FUSchedulerManager$mOrdinaryTaskCallback$1", "mOrdinaryTaskCallback", "Lcom/faceunity/core/support/FUSchedulerManager$mOrdinaryTaskCallback$1;", "Companion", "OrdinaryTask", "OrdinaryTaskCallback", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class FUSchedulerManager {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static volatile FUSchedulerManager INSTANCE = null;
    public static final String TAG = "KIT_FURenderBridge";
    private final Object mAddOrdinaryLock;
    private List<InterfaceC2906a<s>> mOrdinaryEventQueue;
    private final FUSchedulerManager$mOrdinaryTaskCallback$1 mOrdinaryTaskCallback;
    private volatile boolean mOrdinaryTaskStatus;
    private final FUSerialScheduler mSerialScheduler;
    private final Object mTaskLock;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\r\u0010\u0007\u001a\u00020\u0004H\u0001¢\u0006\u0002\b\bR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/faceunity/core/support/FUSchedulerManager$Companion;", "", "()V", "INSTANCE", "Lcom/faceunity/core/support/FUSchedulerManager;", "TAG", "", "getInstance", "getInstance$lib_core_release", "lib_core_release"}, k = 1, mv = {1, 4, 2})
    public static final class Companion {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private Companion() {
        }

        public final FUSchedulerManager getInstance$lib_core_release() {
            if (FUSchedulerManager.INSTANCE == null) {
                synchronized (this) {
                    try {
                        if (FUSchedulerManager.INSTANCE == null) {
                            FUSchedulerManager.INSTANCE = new FUSchedulerManager(null);
                        }
                        s sVar = s.f9920a;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            FUSchedulerManager fUSchedulerManager = FUSchedulerManager.INSTANCE;
            l.c(fUSchedulerManager);
            return fUSchedulerManager;
        }

        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:2) call: com.faceunity.core.support.FUSchedulerManager.Companion.<init>():void type: THIS */
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0002\u0018\u00002\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0004\u0012\u00020\u00040\u0001B\u001d\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\n\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/faceunity/core/support/FUSchedulerManager$OrdinaryTask;", "Lcom/faceunity/toolbox/async/FUAsyncTask;", "Lkotlin/Function0;", "LWe/s;", "Lcom/faceunity/core/support/FUSchedulerManager$OrdinaryTaskCallback;", "unit", "callback", "<init>", "(Llf/a;Lcom/faceunity/core/support/FUSchedulerManager$OrdinaryTaskCallback;)V", "params", "doInBackground", "(Llf/a;)Lcom/faceunity/core/support/FUSchedulerManager$OrdinaryTaskCallback;", al.f19774N, "onPostExecute", "(Lcom/faceunity/core/support/FUSchedulerManager$OrdinaryTaskCallback;)V", "Lcom/faceunity/core/support/FUSchedulerManager$OrdinaryTaskCallback;", "getCallback", "()Lcom/faceunity/core/support/FUSchedulerManager$OrdinaryTaskCallback;", "lib_core_release"}, k = 1, mv = {1, 4, 2})
    public static final class OrdinaryTask extends FUAsyncTask<InterfaceC2906a<? extends s>, OrdinaryTaskCallback> {
        private final OrdinaryTaskCallback callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OrdinaryTask(InterfaceC2906a<s> unit, OrdinaryTaskCallback callback) {
            super(unit);
            l.f(unit, "unit");
            l.f(callback, "callback");
            this.callback = callback;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.faceunity.toolbox.async.FUAsyncTask
        public /* bridge */ /* synthetic */ OrdinaryTaskCallback doInBackground(InterfaceC2906a<? extends s> interfaceC2906a) {
            return doInBackground2((InterfaceC2906a<s>) interfaceC2906a);
        }

        public final OrdinaryTaskCallback getCallback() {
            return this.callback;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX INFO: renamed from: doInBackground, reason: avoid collision after fix types in other method */
        public OrdinaryTaskCallback doInBackground2(InterfaceC2906a<s> params) {
            l.f(params, "params");
            params.invoke();
            return this.callback;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: onPostExecute(Ljava/lang/Object;)V */
        @Override // com.faceunity.toolbox.async.FUAsyncTask
        public void onPostExecute(OrdinaryTaskCallback result) {
            l.f(result, "result");
            result.onFinish();
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bb\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/faceunity/core/support/FUSchedulerManager$OrdinaryTaskCallback;", "", "LWe/s;", "onFinish", "()V", "lib_core_release"}, k = 1, mv = {1, 4, 2})
    public interface OrdinaryTaskCallback {
        void onFinish();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.faceunity.core.support.FUSchedulerManager$mOrdinaryTaskCallback$1] */
    private FUSchedulerManager() {
        this.mSerialScheduler = new FUSerialScheduler();
        List<InterfaceC2906a<s>> listSynchronizedList = Collections.synchronizedList(new ArrayList(16));
        l.e(listSynchronizedList, "Collections.synchronized…rrayList<() -> Unit>(16))");
        this.mOrdinaryEventQueue = listSynchronizedList;
        this.mTaskLock = new Object();
        this.mAddOrdinaryLock = new Object();
        this.mOrdinaryTaskCallback = new OrdinaryTaskCallback() { // from class: com.faceunity.core.support.FUSchedulerManager$mOrdinaryTaskCallback$1
            @Override // com.faceunity.core.support.FUSchedulerManager.OrdinaryTaskCallback
            public void onFinish() {
                this.this$0.mOrdinaryTaskStatus = false;
                synchronized (this.this$0.mAddOrdinaryLock) {
                    this.this$0.scheduleNext();
                    s sVar = s.f9920a;
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void scheduleNext() {
        if (this.mOrdinaryTaskStatus || this.mOrdinaryEventQueue.size() <= 0) {
            return;
        }
        this.mOrdinaryTaskStatus = true;
        final InterfaceC2906a<s> interfaceC2906aRemove = this.mOrdinaryEventQueue.remove(0);
        synchronized (this.mTaskLock) {
            this.mSerialScheduler.execute(new Runnable() { // from class: com.faceunity.core.support.FUSchedulerManager$scheduleNext$$inlined$synchronized$lambda$1
                @Override // java.lang.Runnable
                public final void run() {
                    interfaceC2906aRemove.invoke();
                }
            });
            s sVar = s.f9920a;
        }
    }

    public final void addOrdinaryEvent(InterfaceC2906a<s> unit) {
        l.f(unit, "unit");
        synchronized (this.mAddOrdinaryLock) {
            this.mOrdinaryEventQueue.add(unit);
            scheduleNext();
            s sVar = s.f9920a;
        }
    }

    public final void executeGLEvent(InterfaceC2906a<s> unit) {
        l.f(unit, "unit");
        synchronized (this.mTaskLock) {
            unit.invoke();
            s sVar = s.f9920a;
        }
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:7) call: com.faceunity.core.support.FUSchedulerManager.<init>():void type: THIS */
    public /* synthetic */ FUSchedulerManager(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
