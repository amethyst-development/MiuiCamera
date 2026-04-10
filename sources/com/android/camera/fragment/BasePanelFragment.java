package com.android.camera.fragment;

import A.C0655z;
import A.N0;
import A.X;
import A3.C0680f;
import A3.C0713o;
import A3.C0736w;
import S3.g;
import T.a;
import V3.G0;
import V3.InterfaceC1065d0;
import V3.InterfaceC1074i;
import V3.K0;
import V3.Y;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.annotation.NonNull;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.xiaomi.camera.basic.Global;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.IntSupplier;
import n2.C2995a;
import o3.k;
import o3.m;
import s0.C3290b;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BasePanelFragment extends BaseFragment implements K0.a, Y, InterfaceC1074i {
    private boolean isUnLoad;
    protected int mHeight;
    protected boolean mIsExpanded;
    private boolean mShowContainerAnimation;
    protected final int ANIMATION_TYPE_NONE = 0;
    protected final int ANIMATION_TYPE_ALPHA = 1;
    protected final int ANIMATION_TYPE_SLIDE_UP = 2;
    protected final int ANIMATION_TYPE_SLIDE_UP_FILTER = 10;

    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            InterfaceC1065d0.impl().ifPresent(new C1508l(this, 0));
        }
    }

    private boolean isContainerNoneAnim(boolean z4, int i10) {
        return (i10 == 6 || i10 == 4) && z4;
    }

    private boolean isNeedShowTwoLines(Paint paint) {
        float fMax = 0.0f;
        for (String str : mapItemsToStringList()) {
            if (str != null) {
                fMax = Math.max(paint.measureText(str), fMax);
            }
        }
        return fMax > getItemWidth();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$needsContainerShowAnimation$5(Integer num) {
        return num.intValue() != getBottomMenuInfo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$needsContainerShowAnimation$6(InterfaceC1065d0 interfaceC1065d0, Integer num) {
        return interfaceC1065d0.C5(num.intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$needsContainerShowAnimation$7(InterfaceC1065d0 interfaceC1065d0) {
        return Boolean.valueOf(interfaceC1065d0.u0(getContainerType()).stream().filter(new S0.e(this, 1)).noneMatch(new Ka.j(interfaceC1065d0, 3)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onAttach$0(Context context, o3.k kVar, InterfaceC1065d0 interfaceC1065d0) {
        ((ViewGroup) ((Activity) context).findViewById(interfaceC1065d0.D4(getContainerType()))).setAlpha(0.0f);
        loadRequest(interfaceC1065d0, kVar, 20);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onAttach$1(K0 k02) {
        if (getStateKeys() == null) {
            return;
        }
        for (String str : getStateKeys()) {
            k02.Qh(this, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onDetach$2(K0 k02) {
        if (getStateKeys() == null) {
            return;
        }
        for (String str : getStateKeys()) {
            k02.B0(this, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showSlideMaskView$10(G0 g02) {
        g02.bb(true, new IntSupplier() { // from class: com.android.camera.fragment.j
            @Override // java.util.function.IntSupplier
            public final int getAsInt() {
                return this.f14282a.lambda$showSlideMaskView$9();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$showSlideMaskView$11(G0 g02) {
        g02.bb(false, new IntSupplier[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$showSlideMaskView$8(G0 g02) {
        g02.bb(false, new IntSupplier[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ int lambda$showSlideMaskView$9() {
        if (C3290b.U()) {
            return getResources().getDimensionPixelSize(R.dimen.d4u);
        }
        return (Global.getApplication().getResources().getDimensionPixelSize(R.dimen.bp_) * 2) + (C3290b.z() - (C3290b.V() ? 0 : C3290b.w()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$unloadFragment$4(InterfaceC1065d0 interfaceC1065d0) {
        if (interfaceC1065d0.Wb(getContainerType(), getFragmentId())) {
            loadRequest(interfaceC1065d0, null, 3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadRequest(InterfaceC1065d0 interfaceC1065d0, o3.k kVar, int i10) {
        o3.o oVar = new o3.o();
        m.a aVar = new m.a(getContainerType(), i10);
        aVar.d = getFragmentId();
        aVar.f27096c = getFragmentId();
        aVar.f27097f = kVar;
        oVar.b(new o3.m(aVar));
        oVar.f27103c = new o3.x();
        interfaceC1065d0.Bd(oVar);
    }

    private void unloadWithAnimation() {
        if (!isAdded() || getView() == null) {
            return;
        }
        if (this.isUnLoad) {
            Log.d(this.TAG, "unloadFragment duplicate skip", new Object[0]);
            return;
        }
        k.b bVar = new k.b();
        bVar.f27082c = 1.0f;
        bVar.d = 0.0f;
        bVar.f27083f = 8;
        bVar.f27081a = 0.0f;
        bVar.b = 50.0f;
        bVar.e = 100L;
        bVar.f27085h = new a();
        new o3.k(bVar).a(getView());
        exclusiveRequest(false);
        this.isUnLoad = true;
    }

    @Override // com.android.camera.fragment.BaseFragment
    public void addExtraExclusionRequest(InterfaceC1065d0 interfaceC1065d0, o3.o oVar, boolean z4) {
        super.addExtraExclusionRequest(interfaceC1065d0, oVar, z4);
        if (getBottomMenuInfo() != 240) {
            oVar.d(7, 245, z4 ? 1 : 3).g(getBottomMenuInfo());
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public T.a constructConfigItem() {
        a.C0102a c0102a = new a.C0102a();
        c0102a.f8491a = true;
        c0102a.b = true;
        c0102a.f8492c = true;
        c0102a.e = 5;
        c0102a.f8493f = 8;
        c0102a.d = 10;
        return c0102a.a();
    }

    public void enterAnim(@NonNull View view) {
        int i10 = getFragmentInfo().d.d;
        if (i10 == 1) {
            M.i.a(view);
            return;
        }
        if (i10 == 2) {
            M.i.c(view, C3290b.U() ? 0 : 3, 60, 0);
            return;
        }
        if (i10 != 10) {
            return;
        }
        view.animate().cancel();
        char c6 = this.mShowContainerAnimation ? (char) 4 : (char) 5;
        k.b bVar = new k.b();
        bVar.f27082c = 1.0f;
        bVar.d = 1.0f;
        bVar.e = 300L;
        if ((c6 & 1) != 0) {
            bVar.f27082c = 0.0f;
            bVar.d = 1.0f;
            bVar.f27083f = 0;
        }
        bVar.f27081a = -(-getResources().getDimensionPixelSize(R.dimen.ddv));
        bVar.b = 0.0f;
        bVar.f27084g = new Ui.g();
        new o3.k(bVar).a(view);
    }

    public int getBottomMenuInfo() {
        return PsExtractor.VIDEO_STREAM_MASK;
    }

    @Override // com.android.camera.fragment.BaseFragment
    public o3.k getFeatureUIAnimator(boolean z4, int i10) {
        if (isContainerNoneAnim(z4, i10)) {
            return null;
        }
        if (z4) {
            k.b bVar = new k.b();
            bVar.f27082c = 1.0f;
            bVar.d = 0.0f;
            bVar.f27083f = 8;
            bVar.f27084g = new Ui.g();
            bVar.f27081a = 0.0f;
            bVar.b = -50.0f;
            bVar.e = 100L;
            return new o3.k(bVar);
        }
        k.b bVar2 = new k.b();
        bVar2.f27082c = 0.0f;
        bVar2.d = 1.0f;
        bVar2.f27083f = 0;
        bVar2.f27081a = -50.0f;
        bVar2.b = 0.0f;
        bVar2.f27084g = new Ui.g();
        bVar2.e = 200L;
        return new o3.k(bVar2);
    }

    public int getHeight() {
        int i10 = this.mHeight;
        if (i10 != 0) {
            return i10;
        }
        if (isOnlySlideBar()) {
            if (((f0.N) Z.a.i().v(f0.N.class)).h()) {
                this.mHeight = X.f(R.dimen.dhr);
            } else {
                this.mHeight = Global.getApplication().getResources().getDimensionPixelSize(R.dimen.dhw) + X.f(R.dimen.dd_);
            }
            return this.mHeight;
        }
        Paint paint = new Paint();
        paint.setTextSize(X.f(R.dimen.ddm));
        if (isNeedShowTwoLines(paint)) {
            this.mHeight = getTwoLinesHeight();
        } else {
            this.mHeight = getSingleLineHeight();
        }
        return this.mHeight;
    }

    public float getItemWidth() {
        return X.f(R.dimen.ddc);
    }

    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    public int getMarginLeft4Pad() {
        int dimensionPixelSize;
        if (!C3290b.U()) {
            return 0;
        }
        boolean z4 = C3294f.f28108n;
        if (C3290b.e()) {
            dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.bch) + C3290b.p(!z4 ? 1 : 0).left;
        } else if (C3290b.c()) {
            dimensionPixelSize = C3290b.p(z4 ? 4 : 0).left;
        } else {
            dimensionPixelSize = 0;
        }
        return Math.max(0, dimensionPixelSize - getResources().getDimensionPixelSize(R.dimen.d6b));
    }

    public View getSeekbarView() {
        return null;
    }

    public int getSingleLineHeight() {
        return Global.getApplication().getResources().getDimensionPixelSize(R.dimen.dhr) + X.f(R.dimen.dd_);
    }

    public String[] getStateKeys() {
        return null;
    }

    public int getTwoLinesHeight() {
        return Global.getApplication().getResources().getDimensionPixelSize(R.dimen.dhr) + X.f(R.dimen.ddb);
    }

    public boolean isExpand() {
        return this.mIsExpanded;
    }

    public boolean isOnlySlideBar() {
        return false;
    }

    @Override // com.android.camera.fragment.BaseFragment
    public boolean isTransitionAnimationNeeded() {
        return (needsAnimation() && this.isUnLoad) ? false : true;
    }

    public List<String> mapItemsToStringList() {
        return new ArrayList();
    }

    public boolean needsAnimation() {
        return getFragmentInfo().d.d == 10;
    }

    public boolean needsContainerShowAnimation() {
        return needsAnimation() && ((Boolean) InterfaceC1065d0.impl().map(new C1505i(this, 0)).orElse(Boolean.FALSE)).booleanValue();
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    public void onAttach(@NonNull final Context context) {
        super.onAttach(context);
        this.mIsExpanded = true;
        boolean zNeedsContainerShowAnimation = needsContainerShowAnimation();
        this.mShowContainerAnimation = zNeedsContainerShowAnimation;
        if (zNeedsContainerShowAnimation) {
            k.b bVar = new k.b();
            bVar.e = 300L;
            bVar.f27082c = 0.0f;
            bVar.d = 1.0f;
            bVar.f27083f = 0;
            final o3.k kVar = new o3.k(bVar);
            InterfaceC1065d0.impl().ifPresent(new Consumer() { // from class: com.android.camera.fragment.k
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    this.f14283a.lambda$onAttach$0(context, kVar, (InterfaceC1065d0) obj);
                }
            });
        }
        g.a.f8386a.d(K0.class).ifPresent(new C0713o(this, 11));
    }

    public boolean onBackEvent(int i10) {
        if (!canProvide() || isHidden()) {
            return false;
        }
        T.c fragmentInfo = getFragmentInfo();
        if (i10 == 3 && !fragmentInfo.d.b) {
            return false;
        }
        showSlideMaskView(false);
        unloadFragment();
        return true;
    }

    @Override // V3.InterfaceC1061b0
    public void onContainerVisibilityChange(int i10, int i11, boolean z4) {
        if (z4) {
            return;
        }
        onBackEvent(6);
    }

    @Override // com.android.camera.fragment.BaseFragment, androidx.fragment.app.Fragment
    public Animation onCreateAnimation(int i10, boolean z4, int i11) {
        if (getFragmentInfo().d.d == 0) {
            return super.onCreateAnimation(i10, z4, i11);
        }
        return null;
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        g.a.f8386a.d(K0.class).ifPresent(new C0736w(this, 14));
        this.mIsExpanded = false;
        super.onDetach();
        removeFragmentData();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        if (getFragmentInfo().d.f8488a) {
            unloadFragment();
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    public void onShot(X.h hVar) {
        super.onShot(hVar);
        if (hVar == X.h.f9978j) {
            onBackEvent(3);
        } else if (hVar == X.h.f9972a) {
            a4.d.impl().ifPresent(new a2.d(5));
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (view != null) {
            enterAnim(view);
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public void register(S3.f fVar) {
        super.register(fVar);
        ((S3.g) fVar).a(InterfaceC1074i.class, this);
        if (getFragmentInfo().d.f8489c) {
            registerBackStack(this);
        }
    }

    public void removeExtra() {
        unloadFragment();
    }

    public void removeFragmentData() {
        HashMap map = C2995a.f26659a;
        C2995a.f26659a.remove(Integer.valueOf(getFragmentId()));
    }

    public void showSlideMaskView(boolean z4) {
        if (getSeekbarView() == null) {
            G0.impl().ifPresent(new C0680f(26));
        } else if (!z4 || Y.a.f10219f.h()) {
            G0.impl().ifPresent(new Y1.d(7));
        } else {
            G0.impl().ifPresent(new N0(this, 17));
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        ((S3.g) fVar).b(InterfaceC1074i.class, this);
        if (getFragmentInfo().d.f8489c) {
            unRegisterBackStack(this);
        }
    }

    public void unloadFragment() {
        if (needsAnimation()) {
            unloadWithAnimation();
        } else {
            InterfaceC1065d0.impl().ifPresent(new C0655z(this, 18));
        }
    }
}
