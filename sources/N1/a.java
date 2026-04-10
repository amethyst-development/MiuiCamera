package N1;

import E2.j;
import V3.InterfaceC1066e;
import android.view.View;
import b0.C1296f;
import com.android.camera2.compat.theme.custom.mm.top.topbarview.bus.TopBarExpandManager;
import com.android.camera2.compat.theme.custom.mm.top.topbarview.expandview.TopBarExpandView;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import java.util.HashMap;
import p2.g;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements g.b, TopBarExpandView.LayoutCallable, SynchronizationGuard.CriticalSection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f5592a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, Object obj2) {
        this.f5592a = obj;
        this.b = obj2;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader.h(com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader, java.util.HashMap):java.lang.Object */
    @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection
    public Object execute() {
        return ((Uploader) this.f5592a).lambda$logAndUpdateState$7((HashMap) this.b);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.expandview.TopBarExpandView.LayoutCallable
    public void onLayoutFinish() {
        ((TopBarExpandManager) this.f5592a).lambda$expandView$1((View) this.b);
    }

    @Override // p2.g.b
    public void onUpdate() {
        ((b) this.f5592a).getClass();
        C1296f c1296f = (C1296f) this.b;
        if (c1296f == null) {
            return;
        }
        InterfaceC1066e.impl().ifPresent(new j(c1296f.i(191), 1));
    }
}
