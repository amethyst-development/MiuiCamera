package com.xiaomi.idm.api;

import A.O1;
import A.RunnableC0567h0;
import A.U3;
import A.X3;
import A3.F;
import We.k;
import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.xiaomi.idm.constant.ResponseCode;
import com.xiaomi.idm.util.LogUtil;
import com.xiaomi.mi_connect_service.IMiConnect;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u000e¨\u0006\u0011"}, d2 = {"com/xiaomi/idm/api/IDMBase$mConnection$1", "Landroid/content/ServiceConnection;", "Lcom/xiaomi/mi_connect_service/IMiConnect;", "service", "", "tryGetServiceApiVersion", "(Lcom/xiaomi/mi_connect_service/IMiConnect;)I", "Landroid/content/ComponentName;", "name", "Landroid/os/IBinder;", "LWe/s;", "onServiceConnected", "(Landroid/content/ComponentName;Landroid/os/IBinder;)V", "onServiceDisconnected", "(Landroid/content/ComponentName;)V", "onBindingDied", "onNullBinding", "IDMSdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class IDMBase$mConnection$1 implements ServiceConnection {
    final /* synthetic */ IDMBase this$0;

    public IDMBase$mConnection$1(IDMBase iDMBase) {
        this.this$0 = iDMBase;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onBindingDied$lambda-5, reason: not valid java name */
    public static final void m40onBindingDied$lambda5(IDMBase this$0) {
        kotlin.jvm.internal.l.f(this$0, "this$0");
        this$0.processCallback.onProcessConnectionError(ResponseCode.MiConnectCode.MI_CONNECT_ERR_ON_BINDING_DIED);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onNullBinding$lambda-6, reason: not valid java name */
    public static final void m41onNullBinding$lambda6(IDMBase this$0) {
        kotlin.jvm.internal.l.f(this$0, "this$0");
        this$0.processCallback.onProcessConnectionError(ResponseCode.MiConnectCode.MI_CONNECT_ERR_ON_NULL_BINDING);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onServiceConnected$lambda-0, reason: not valid java name */
    public static final void m42onServiceConnected$lambda0(IDMBase this$0) {
        kotlin.jvm.internal.l.f(this$0, "this$0");
        this$0.processCallback.onProcessConnected();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onServiceConnected$lambda-1, reason: not valid java name */
    public static final void m43onServiceConnected$lambda1(IDMBase this$0) {
        kotlin.jvm.internal.l.f(this$0, "this$0");
        this$0.processCallback.onProcessConnectionError(ResponseCode.MiConnectCode.MI_CONNECT_ERR_VERSION_TOO_LOW);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onServiceDisconnected$lambda-4, reason: not valid java name */
    public static final void m44onServiceDisconnected$lambda4(IDMBase this$0) {
        kotlin.jvm.internal.l.f(this$0, "this$0");
        this$0.processCallback.onProcessDisconnected();
    }

    private final int tryGetServiceApiVersion(IMiConnect service) {
        Object objA;
        if (service == null) {
            return -1;
        }
        try {
            objA = Integer.valueOf(service.getServiceApiVersion());
        } catch (Throwable th2) {
            objA = We.l.a(th2);
        }
        Throwable thA = We.k.a(objA);
        if (thA != null) {
            LogUtil.e("IDMBase", thA.getMessage(), thA);
        }
        if (objA instanceof k.a) {
            objA = -1;
        }
        return ((Integer) objA).intValue();
    }

    @Override // android.content.ServiceConnection
    public void onBindingDied(ComponentName name) {
        kotlin.jvm.internal.l.f(name, "name");
        LogUtil.v("IDMBase", "Id[" + this.this$0.getClientId() + "]: onBindingDied:  name[" + name + ']', new Object[0]);
        this.this$0.unbindService();
        IDMBase iDMBase = this.this$0;
        iDMBase.handler.post(new U3(iDMBase, 15));
    }

    @Override // android.content.ServiceConnection
    public void onNullBinding(ComponentName name) {
        kotlin.jvm.internal.l.f(name, "name");
        LogUtil.v("IDMBase", "Id[" + this.this$0.getClientId() + "]: onNullBinding:  name[" + name + ']', new Object[0]);
        this.this$0.unbindService();
        IDMBase iDMBase = this.this$0;
        iDMBase.handler.post(new F(iDMBase, 25));
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName name, IBinder service) {
        kotlin.jvm.internal.l.f(name, "name");
        kotlin.jvm.internal.l.f(service, "service");
        LogUtil.v("IDMBase", "Id[" + this.this$0.getClientId() + "]: onServiceConnected:  name[" + name + "] service[" + service + ']', new Object[0]);
        this.this$0._iMiConnect = IMiConnect.Stub.asInterface(service);
        IDMBase iDMBase = this.this$0;
        iDMBase.serviceApiVersion = tryGetServiceApiVersion(iDMBase.getIMiConnect());
        if (this.this$0.getServiceApiVersion() >= 6) {
            IDMBase iDMBase2 = this.this$0;
            iDMBase2.handler.post(new RunnableC0567h0(iDMBase2, 27));
        } else {
            IDMBase iDMBase3 = this.this$0;
            iDMBase3.handler.post(new O1(iDMBase3, 27));
            this.this$0.unbindService();
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName name) {
        kotlin.jvm.internal.l.f(name, "name");
        LogUtil.v("IDMBase", "Id[" + this.this$0.getClientId() + "]: onServiceDisconnected:  name[" + name + ']', new Object[0]);
        this.this$0.unbindService();
        IDMBase iDMBase = this.this$0;
        iDMBase.handler.post(new X3(iDMBase, 19));
    }
}
