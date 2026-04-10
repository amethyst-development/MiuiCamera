package Xb;

import android.app.ActivityManager;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.idm.api.IDMServer;
import w7.C3593b;

/* JADX INFO: loaded from: classes5.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f10138a;
    public static boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static ActivityManager f10139c;
    public static final ActivityManager.MemoryInfo d;

    static {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.e.getClass();
        f10138a = 200;
        f10139c = (ActivityManager) Global.getContext().getSystemService(IDMServer.PERSIST_TYPE_ACTIVITY);
        d = new ActivityManager.MemoryInfo();
    }
}
