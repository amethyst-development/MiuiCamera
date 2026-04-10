package i1;

import M.i;
import com.android.camera.R;
import com.android.camera.features.mode.cosmeticmirror.ui.FragmentBottomReviewDone;
import h1.InterfaceC2673a;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends i.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f22562a;
    public final /* synthetic */ float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FragmentBottomReviewDone f22563c;

    public c(FragmentBottomReviewDone fragmentBottomReviewDone, float f10, float f11) {
        this.f22563c = fragmentBottomReviewDone;
        this.f22562a = f10;
        this.b = f11;
    }

    @Override // miuix.animation.listener.TransitionListener
    public final void onComplete(Object obj) {
        super.onComplete(obj);
        InterfaceC2673a.impl().ifPresent(new b(0));
        this.f22563c.e.setBackgroundColor(Y.d.f10231c.a(R.color.black, false));
        this.f22563c.f13108f.setVisibility(4);
        this.f22563c.f13108f.setScaleX(1.0f);
        this.f22563c.f13108f.setScaleY(1.0f);
        this.f22563c.f13108f.setX(this.f22562a);
        this.f22563c.f13108f.setY(this.b);
        this.f22563c.i0(null);
        this.f22563c.hide();
    }
}
