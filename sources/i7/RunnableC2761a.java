package i7;

import F3.d;
import com.google.android.datatransport.TransportScheduleCallback;
import com.google.android.datatransport.runtime.EventInternal;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.scheduling.DefaultScheduler;
import com.xiaomi.camera.base.ui.fragments.BaseFragmentV2;
import o3.C3080c;
import p3.g;

/* JADX INFO: renamed from: i7.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2761a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22703a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f22704c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ RunnableC2761a(int i10, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f22703a = i10;
        this.b = obj;
        this.f22704c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f22703a) {
            case 0:
                ((DefaultScheduler) this.b).lambda$schedule$1((TransportContext) this.f22704c, (TransportScheduleCallback) this.d, (EventInternal) this.e);
                break;
            default:
                C3080c.a aVar = (C3080c.a) this.b;
                aVar.f27062c.add((BaseFragmentV2) this.f22704c);
                if (((g) this.d).f27429f) {
                    ((d) this.e).run();
                }
                aVar.d.f27060j = null;
                break;
        }
    }
}
