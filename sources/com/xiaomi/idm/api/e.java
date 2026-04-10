package com.xiaomi.idm.api;

import com.xiaomi.idm.task.CallFuture;
import com.xiaomi.idm.task.SendBlockTask;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18705a;
    public final /* synthetic */ CallFuture b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Serializable f18706c;

    public /* synthetic */ e(CallFuture callFuture, Serializable serializable, int i10) {
        this.f18705a = i10;
        this.b = callFuture;
        this.f18706c = serializable;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.xiaomi.idm.api.IDMServer.2.u0(com.xiaomi.idm.task.SendBlockTask, java.lang.String):void */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f18705a) {
            case 0:
                this.b.setDone((byte[]) this.f18706c);
                break;
            default:
                ((SendBlockTask) this.b).setDoneSubTask((String) this.f18706c);
                break;
        }
    }
}
