package F0;

import A.X;
import com.android.camera.fragment.settings.camcorder.SoundSettingFragment;
import com.android.camera.log.Log;
import io.reactivex.functions.Consumer;
import s0.C3299k;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2528a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [F0.g.f():boolean, G7.d.invokeSuspend(java.lang.Object):java.lang.Object] */
    public /* synthetic */ e(int i10) {
        this.f2528a = i10;
    }

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.f2528a) {
            case 0:
                if (!com.android.camera.data.data.j.I()) {
                    C3299k.h(false);
                }
                break;
            case 1:
                int i10 = SoundSettingFragment.f14588g0;
                Log.e("SoundSettingFragment", X.j((Throwable) obj, new StringBuilder("checkNeedRequestBluetoothPermission: ")), new Object[0]);
                break;
            default:
                Throwable th2 = (Throwable) obj;
                android.util.Log.e("ApiObservable", "crash happened, cause: " + Ag.c.v(th2).getMsg(), th2);
                break;
        }
    }
}
