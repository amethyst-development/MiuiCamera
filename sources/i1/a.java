package i1;

import M.i;
import V3.InterfaceC1088p;
import com.android.camera.R;
import com.android.camera.features.mode.cosmeticmirror.ui.FragmentBottomReviewDone;
import g1.C2621b;
import h1.InterfaceC2673a;
import java.util.Collection;
import miuix.animation.listener.UpdateInfo;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends i.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FragmentBottomReviewDone f22560a;

    public a(FragmentBottomReviewDone fragmentBottomReviewDone) {
        this.f22560a = fragmentBottomReviewDone;
    }

    @Override // miuix.animation.listener.TransitionListener
    public final void onBegin(Object obj, Collection<UpdateInfo> collection) {
        super.onBegin(obj, collection);
        this.f22560a.e.setBackgroundColor(Y.d.f10231c.a(R.color.transparent, true));
        this.f22560a.f13108f.setVisibility(0);
        InterfaceC1088p.impl().ifPresent(new g5.c(3));
        InterfaceC2673a.impl().ifPresent(new C2621b(2));
    }
}
