package com.xiaomi.idm.util;

import A3.C0671c2;
import We.s;
import Zi.b;
import Zi.c;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;
import ob.e;
import sc.C3326a;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\bR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\nRT\u0010\u000f\u001aB\u0012\f\u0012\n \r*\u0004\u0018\u00010\f0\f\u0012\f\u0012\n \r*\u0004\u0018\u00010\u000e0\u000e \r* \u0012\f\u0012\n \r*\u0004\u0018\u00010\f0\f\u0012\f\u0012\n \r*\u0004\u0018\u00010\u000e0\u000e\u0018\u00010\u000b0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/xiaomi/idm/util/ResettableTimerTask;", "", "Lkotlin/Function0;", "LWe/s;", "task", "<init>", "(Llf/a;)V", "reschedule", "()V", "cancel", "Llf/a;", "LZi/c;", "", "kotlin.jvm.PlatformType", "Ljava/lang/Runnable;", "expiringMap", "LZi/c;", "IDMSdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ResettableTimerTask {
    private final c<String, Runnable> expiringMap;
    private final InterfaceC2906a<s> task;

    public ResettableTimerTask(InterfaceC2906a<s> task) {
        l.f(task, "task");
        this.task = task;
        c.e<Object, Object> eVarA = c.a();
        eVarA.f10651a = b.f10640a;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        eVarA.d = 2L;
        C0671c2.s(timeUnit, "timeUnit");
        eVarA.f10652c = timeUnit;
        eVarA.a(new C3326a());
        c<String, Runnable> cVar = new c<>(eVarA);
        this.expiringMap = cVar;
        cVar.put("", new e(this, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _init_$lambda-1, reason: not valid java name */
    public static final void m46_init_$lambda1(ResettableTimerTask this$0) {
        l.f(this$0, "this$0");
        this$0.task.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: expiringMap$lambda-0, reason: not valid java name */
    public static final void m47expiringMap$lambda0(String noName_0, Runnable value) {
        l.f(noName_0, "$noName_0");
        l.f(value, "value");
        value.run();
    }

    public final void cancel() {
        this.expiringMap.clear();
    }

    public final void reschedule() {
        this.expiringMap.get("");
    }
}
