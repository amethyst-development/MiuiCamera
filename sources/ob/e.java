package ob;

import V3.c1;
import android.R;
import com.xiaomi.idm.util.ResettableTimerTask;
import l4.w;
import ob.b;
import v3.C3479w;
import wh.C3607a;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27176a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e(Object obj, int i10) {
        this.f27176a = i10;
        this.b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.xiaomi.idm.util.ResettableTimerTask.a(com.xiaomi.idm.util.ResettableTimerTask):void */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f27176a) {
            case 0:
                b.a aVar = f.this.f27165a;
                if (aVar != null) {
                    aVar.c();
                }
                break;
            case 1:
                ResettableTimerTask.m46_init_$lambda1((ResettableTimerTask) this.b);
                break;
            case 2:
                C3479w c3479w = (C3479w) this.b;
                c3479w.getClass();
                c1.impl().ifPresent(new w(c3479w, 5));
                break;
            default:
                C3607a c3607a = (C3607a) this.b;
                c3607a.b.setBackground(Zh.d.g(c3607a.f29947a, R.attr.actionBarItemBackground));
                break;
        }
    }
}
