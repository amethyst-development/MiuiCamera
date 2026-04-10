package Q1;

import Q1.d;
import Q1.f;
import com.android.camera.log.Log;
import java.lang.reflect.Proxy;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements f {
    public static e b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f7980a = new d();

    public static e c() {
        if (b == null) {
            b = new e();
        }
        return b;
    }

    public final int a() {
        if ((C3594c.d() || C3594c.c()) && this.f7980a.d) {
            return d.c.a();
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final f.a b() {
        f.a aVar;
        if (!C3594c.d() && !C3594c.c()) {
            return f.a.f7981a;
        }
        boolean z4 = this.f7980a.d;
        f.a aVar2 = f.a.b;
        f.a aVar3 = f.a.d;
        f.a aVar4 = f.a.f7983f;
        f.a aVar5 = f.a.f7982c;
        if (z4) {
            int iA = d.c.a();
            aVar = f.a.e;
            if (iA == 0 || iA == 1) {
                aVar = aVar3;
            } else if (iA == 2) {
                aVar = aVar4;
            } else if (iA == 3) {
                aVar = aVar5;
            } else if (iA != 4 && iA != 6) {
            }
        } else {
            aVar = aVar2;
        }
        if (aVar != aVar2) {
            return aVar;
        }
        int iB = a.b();
        return iB != 1 ? iB != 2 ? iB != 3 ? aVar2 : aVar5 : aVar4 : aVar3;
    }

    public final boolean d() {
        d dVar = this.f7980a;
        dVar.getClass();
        if (C3594c.d() || C3594c.c()) {
            return (!dVar.d ? -1 : d.c.a()) == 6;
        }
        return false;
    }

    public final boolean e(int i10) {
        this.f7980a.getClass();
        Log.d("FoldState", "switchDisplayForFlatSelfie " + i10, new Object[0]);
        try {
            return d.c.b(d.a(i10), new androidx.profileinstaller.b(), Proxy.newProxyInstance(d.class.getClassLoader(), new Class[]{Class.forName("android.hardware.devicestate.DeviceStateRequest$Callback")}, new d.e()));
        } catch (ClassNotFoundException e) {
            Log.w("FoldState", e);
            return false;
        }
    }
}
