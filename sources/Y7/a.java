package Y7;

import D7.b;
import D7.c;
import G7.g;
import L7.a;
import Xe.u;
import android.content.SharedPreferences;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.work.WorkRequest;
import com.miui.camerainfra.debug.cloudconfig.data.DebugCloudConfigBean;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a extends Binder implements IInterface {
    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        DebugCloudConfigBean debugCloudConfigBean;
        if (i10 == 1) {
            parcel.enforceInterface("com.miui.camerainfra.debug.sdk.IDebugCloudConfigInterface");
            Map<a.C0067a, String> mapSnapshot = g.b.f3322c.f4800a.snapshot();
            l.e(mapSnapshot, "lruCache.snapshot()");
            ArrayList arrayList = new ArrayList(mapSnapshot.size());
            for (Map.Entry<a.C0067a, String> entry : mapSnapshot.entrySet()) {
                arrayList.add(new DebugCloudConfigBean(entry.getKey().f4801a, entry.getKey().b, entry.getValue()));
            }
            ArrayList arrayListT0 = u.t0(arrayList);
            parcel2.writeNoException();
            parcel2.writeTypedList(arrayListT0);
            return true;
        }
        if (i10 == 2) {
            parcel.enforceInterface("com.miui.camerainfra.debug.sdk.IDebugCloudConfigInterface");
            String moduleKey = parcel.readString();
            String itemKey = parcel.readString();
            l.f(moduleKey, "moduleKey");
            l.f(itemKey, "itemKey");
            LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
            S7.a aVar = g.f3076a;
            String str = (String) g.a(String.class, moduleKey, itemKey);
            if (str != null) {
                linkedBlockingQueue.offer(new DebugCloudConfigBean(moduleKey, itemKey, str));
            }
            try {
                debugCloudConfigBean = (DebugCloudConfigBean) linkedBlockingQueue.poll(WorkRequest.MIN_BACKOFF_MILLIS, TimeUnit.MILLISECONDS);
            } catch (InterruptedException unused) {
                debugCloudConfigBean = null;
            }
            parcel2.writeNoException();
            if (debugCloudConfigBean != null) {
                parcel2.writeInt(1);
                debugCloudConfigBean.writeToParcel(parcel2, 1);
            } else {
                parcel2.writeInt(0);
            }
            return true;
        }
        if (i10 != 3) {
            if (i10 != 1598968902) {
                return super.onTransact(i10, parcel, parcel2, i11);
            }
            parcel2.writeString("com.miui.camerainfra.debug.sdk.IDebugCloudConfigInterface");
            return true;
        }
        parcel.enforceInterface("com.miui.camerainfra.debug.sdk.IDebugCloudConfigInterface");
        String moduleKey2 = parcel.readString();
        String itemKey2 = parcel.readString();
        String content = parcel.readString();
        l.f(moduleKey2, "moduleKey");
        l.f(itemKey2, "itemKey");
        l.f(content, "content");
        S7.a aVar2 = g.f3076a;
        g.e = Boolean.TRUE;
        SharedPreferences.Editor editorEdit = c.a.f1888a.f1887a.edit();
        Boolean bool = g.e;
        l.c(bool);
        editorEdit.putBoolean("pref_debug_mode", bool.booleanValue()).apply();
        g.b(moduleKey2, itemKey2, content, false);
        S7.a aVar3 = b.f1878c;
        if (aVar3 != null) {
            aVar3.b(1, "[DebugCloudConfigServiceImpl::onConfigChanged] " + moduleKey2 + '$' + itemKey2 + " change to Content:" + content);
        }
        parcel2.writeNoException();
        return true;
    }
}
