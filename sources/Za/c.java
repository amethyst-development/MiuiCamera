package Za;

import L2.k;
import We.s;
import b0.C1329w;
import bb.InterfaceC1367a;
import com.android.camera.fragment.presentation.MainScreenSelfieActivity;
import com.android.camera.storage.MigrateWorker;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import com.xiaomi.camera.mode.doc.ui.fragments.FragmentDocShot;
import java.lang.ref.WeakReference;
import lf.l;
import r2.h;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10550a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c(Object obj, int i10) {
        this.f10550a = i10;
        this.b = obj;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        Object obj2 = this.b;
        switch (this.f10550a) {
            case 0:
                InterfaceC1367a p10 = (InterfaceC1367a) obj;
                int i10 = FragmentDocShot.f18492c;
                kotlin.jvm.internal.l.f(p10, "p");
                p10.jb(new k((FragmentDocShot) obj2, 4));
                return s.f9920a;
            case 1:
                return TopConfigItemUtil.getCvTypeItemBuilder$lambda$141$lambda$139((h.a) obj2, (C1329w) obj);
            case 2:
                return Boolean.valueOf(!((MigrateWorker) obj2).isStopped());
            default:
                return Boolean.valueOf(kotlin.jvm.internal.l.a(((WeakReference) obj).get(), (MainScreenSelfieActivity) obj2));
        }
    }
}
