package com.android.camera.fragment;

import S3.g;
import V3.InterfaceC1065d0;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.BaseModule;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.xiaomi.camera.base.ui.fragments.BaseFragmentV2;
import io.reactivex.Completable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;
import o3.m;
import s0.C3290b;
import s0.C3294f;
import t9.C3371a;
import tv.danmaku.ijk.media.player.IjkMediaMeta;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public abstract class BaseFragment extends BaseFragmentV2 {
    protected static final int DEGREE_LEFT_LANDSCAPE = 90;
    protected static final int DEGREE_RIGHT_LANDSCAPE = 270;
    protected static final int DEGREE_ROTATE_0 = 0;
    protected static final int DEGREE_ROTATE_180 = 180;
    protected static final int DEGREE_ROTATE_FLIP = 180;
    protected static final String FUNC_NAME_PROVIDE_ANIMATE = "::provideAnimateElement";
    protected static final int HIDE_BOTTOM_SIMPLE_LAYOUT = 8;
    protected static final int HIDE_EXTRA_TOP_LAYOUT = 4;
    protected static final int HIDE_LAYOUT_NONE = 0;
    protected static final int HIDE_TOP_LAYOUT_FLIP = 2;
    protected static final int HIDE_TOP_LAYOUT_LAPTOP = 1;
    public static final int LAYOUT_LEVEL_1 = 1;
    public static final int LAYOUT_LEVEL_2 = 2;
    public static final int LAYOUT_LEVEL_RESET = 0;
    public static final int LAYOUT_LEVEL_UNDER_1 = -1;
    public static final int STATE_HIDE = -1;
    public static final int STATE_SHOW = 1;
    protected int mCurrentMode;
    private int mDegree;
    private boolean mIsFullScreenNavBarHidden;
    private boolean mIsnotchScreenHidden;
    private boolean mNeedResetBottomBar;
    private boolean mNeedResetTopBar;
    private List<Runnable> mPaddingProvideEvents;
    private int mLastFragmentInfo = PsExtractor.VIDEO_STREAM_MASK;
    private int mNewFragmentInfo = PsExtractor.VIDEO_STREAM_MASK;
    protected int mResetType = 2;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean isFlipRotate(int i10) {
        return i10 == 180;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean isLeftLandScape(int i10) {
        return i10 == 90;
    }

    public static boolean isOrientationNegative(int i10) {
        return i10 == 180;
    }

    public static boolean isOrientationPositive(int i10) {
        return i10 == 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean isRightLandScape(int i10) {
        return i10 == 270;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$exclusiveRequest$0(Map map, boolean z4, o3.o oVar, Integer num) {
        int[] iArr = (int[]) map.get(num);
        if (iArr == null || iArr.length == 0) {
            m.a aVar = new m.a(num.intValue(), z4 ? 21 : 20);
            aVar.d = getFragmentId();
            aVar.f27097f = getFeatureUIAnimator(z4, num.intValue());
            oVar.b(new o3.m(aVar));
            return;
        }
        int i10 = z4 ? 5 : 6;
        for (int i11 : iArr) {
            m.a aVar2 = new m.a(num.intValue(), i10);
            aVar2.f27096c = i11;
            aVar2.d = getFragmentId();
            oVar.b(new o3.m(aVar2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$exclusiveRequest$2(final boolean z4, InterfaceC1065d0 interfaceC1065d0) {
        final o3.o oVar = new o3.o();
        if (z4 || isTransitionAnimationNeeded()) {
            final HashMap map = getFragmentInfo().f8496c.f8494a;
            map.keySet().forEach(new Consumer() { // from class: com.android.camera.fragment.e
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    HashMap map2 = map;
                    boolean z7 = z4;
                    this.f14139a.lambda$exclusiveRequest$0(map2, z7, oVar, (Integer) obj);
                }
            });
        }
        addExtraExclusionRequest(interfaceC1065d0, oVar, z4);
        if (oVar.f27102a.isEmpty()) {
            lambda$exclusiveRequest$1(z4);
            return;
        }
        oVar.f27103c = new o3.x();
        oVar.d = new RunnableC1502f(this, z4, 0);
        interfaceC1065d0.Bd(oVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showHideBottomBar$6(int i10, boolean z4, InterfaceC1065d0 interfaceC1065d0) {
        interfaceC1065d0.U3(1, 241, i10);
        this.mNeedResetBottomBar = !z4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$showHideTopBar$3(V3.K k10) {
        k10.updateExtraConfigItem(148, 164);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$showHideTopBar$4(V3.K k10) {
        k10.hideConfigItem(148, 164);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showHideTopBar$5(int i10, boolean z4, InterfaceC1065d0 interfaceC1065d0) {
        interfaceC1065d0.U3(1, IjkMediaMeta.FF_PROFILE_H264_HIGH_444_PREDICTIVE, i10);
        this.mNeedResetTopBar = !z4;
    }

    public void addExtraExclusionRequest(InterfaceC1065d0 interfaceC1065d0, o3.o oVar, boolean z4) {
    }

    @Override // com.android.camera.fragment.InterfaceC1480a
    public void addPaddingProvideEvent(Runnable runnable) {
        if (this.mPaddingProvideEvents == null) {
            this.mPaddingProvideEvents = new ArrayList();
        }
        this.mPaddingProvideEvents.add(runnable);
    }

    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    public void alignSnapBottom(int i10, View... viewArr) {
        for (View view : viewArr) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            layoutParams.gravity = 17;
            layoutParams.topMargin = i10;
            layoutParams.bottomMargin = 0;
            layoutParams.setMarginStart(0);
            layoutParams.setMarginEnd(0);
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportDisplayThin", type = 0)
    public void alignSnapLeft(int i10, View... viewArr) {
        for (View view : viewArr) {
            if (view != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
                layoutParams.gravity = 17;
                layoutParams.setMarginEnd(i10);
                layoutParams.setMarginStart(0);
            }
        }
    }

    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    public void alignSnapRight(int i10, View... viewArr) {
        for (View view : viewArr) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            layoutParams.gravity = 17;
            layoutParams.setMarginStart(i10);
            layoutParams.setMarginEnd(0);
        }
    }

    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    public void alignSnapTop(int i10, View... viewArr) {
        for (View view : viewArr) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            layoutParams.gravity = 17;
            layoutParams.topMargin = 0;
            layoutParams.bottomMargin = i10;
            layoutParams.setMarginStart(0);
            layoutParams.setMarginEnd(0);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void animateViews(int i10, List<Completable> list, View view) {
        animateViews(i10, list, -1.0f, view);
    }

    public void clearPaddingProvideEvent() {
        List<Runnable> list = this.mPaddingProvideEvents;
        if (list != null) {
            list.clear();
        }
    }

    public void exclusiveRequest(boolean z4) {
        InterfaceC1065d0.impl().ifPresent(new M5.f(this, z4, 2));
    }

    public Optional<BaseModule> getBaseModule() {
        com.android.camera.module.K k10 = (com.android.camera.module.K) getActivity();
        return k10 == null ? Optional.empty() : Optional.ofNullable((BaseModule) k10.x0());
    }

    public int getDegree() {
        return this.mDegree;
    }

    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    public int getFatAlignHorizontal() {
        return (getResources().getDimensionPixelSize(C3371a.bottom_picker_width) / 2) + (getResources().getDimensionPixelSize(C3371a.bottom_snap_width) / 2) + getResources().getDimensionPixelSize(C3371a.bottom_picker_width_thin);
    }

    public o3.k getFeatureUIAnimator(boolean z4, int i10) {
        return null;
    }

    public int getResetType() {
        return this.mResetType;
    }

    @JacocoIgnore(ignore = false, key = "isSupportDisplayThin", type = 0)
    public int getThinAlignHorizontal() {
        Resources resources = getResources();
        int i10 = C3371a.bottom_picker_margin;
        return ((getResources().getDimensionPixelSize(i10) / 3) * 2) + resources.getDimensionPixelSize(i10);
    }

    public boolean ignoreAnimateElement(int i10, int i11, int i12, int i13) {
        return i11 == 186 && i10 == 182 && C3290b.U() && i12 == 8 && i13 % 180 == 0 && C3294f.f28108n;
    }

    public int initDegree() {
        return getCameraMainViewModel().a().f5062j;
    }

    public final boolean isBothLandscapeMode() {
        return C3294f.z() && com.android.camera.module.L.b(this.mCurrentMode);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean isLandScape() {
        return isLeftLandScape() || isRightLandScape();
    }

    public final boolean isLeftLandscapeMode() {
        return com.android.camera.module.L.h(this.mCurrentMode);
    }

    public boolean isTransitionAnimationNeeded() {
        return true;
    }

    @JacocoForceIgnore
    public boolean isViewVisible(View view) {
        if (view.getVisibility() != 0) {
            return false;
        }
        return view.getTag() == null || ((Integer) view.getTag()).intValue() == 1;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    @CallSuper
    public void notifyDataChanged(int i10, int i11) {
        super.notifyDataChanged(i10, i11);
        this.mCurrentMode = i11;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public void notifyLayoutChange() {
        super.notifyLayoutChange();
        int i10 = getFragmentInfo().d.e & 1;
        if (i10 == 1 && C3290b.P()) {
            showHideTopBar(false);
        } else if (i10 == 1 && !C3290b.P() && this.mNeedResetTopBar) {
            showHideTopBar(true);
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    @SuppressLint({"ClassSimpleName"})
    public void onAttach(@NonNull @io.reactivex.annotations.NonNull Context context) {
        e0.q qVarF = Z.a.f();
        this.mCurrentMode = qVarF.B(qVarF.f21573r);
        super.onAttach(context);
        if (supportAnimationComposite()) {
            Log.d(this.TAG, "onAttach " + getClass().getSimpleName() + ", type " + getUIType(), new Object[0]);
        }
        T.c fragmentInfo = getFragmentInfo();
        int i10 = fragmentInfo.d.e;
        boolean z4 = (i10 & 1) == 1 && C3290b.P();
        boolean z7 = (i10 & 2) == 2 && C3290b.Q();
        boolean z10 = (i10 & 4) == 4 && C3290b.U();
        if (z4 || z7 || z10) {
            showHideTopBar(false);
        }
        if ((fragmentInfo.d.f8490f & 8) == 8 && C3290b.Z()) {
            showHideBottomBar(false);
        }
        exclusiveRequest(true);
    }

    @Override // androidx.fragment.app.Fragment
    public Animation onCreateAnimation(int i10, boolean z4, int i11) {
        if (z4) {
            return provideEnterAnimation(this.mLastFragmentInfo);
        }
        if (getSilentRemove()) {
            return null;
        }
        return provideExitAnimation(this.mNewFragmentInfo);
    }

    @Override // com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    @Nullable
    @SuppressLint({"ClassSimpleName"})
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        e0.q qVarF = Z.a.f();
        this.mCurrentMode = qVarF.B(qVarF.f21573r);
        this.mIsFullScreenNavBarHidden = C3294f.v();
        this.mIsnotchScreenHidden = C3294f.x();
        this.mDegree = initDegree();
        View viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        Log.d(this.TAG, "onCreateView ".concat(getClass().getSimpleName()), new Object[0]);
        return viewOnCreateView;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    @SuppressLint({"ClassSimpleName"})
    public void onDetach() {
        Log.d(this.TAG, "onDetach " + getClass().getSimpleName() + ", type " + getUIType(), new Object[0]);
        T.c fragmentInfo = getFragmentInfo();
        if (fragmentInfo.d.e != 0 && this.mNeedResetTopBar) {
            showHideTopBar(true);
        }
        if (fragmentInfo.d.f8490f != 0 && this.mNeedResetBottomBar) {
            showHideBottomBar(true);
        }
        exclusiveRequest(false);
        super.onDetach();
    }

    /* JADX DEBUG: Method merged with bridge method: lambda$exclusiveRequest$1(Z)V */
    /* JADX INFO: renamed from: onExclusionCallback, reason: merged with bridge method [inline-methods] */
    public void lambda$exclusiveRequest$1(boolean z4) {
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.mIsnotchScreenHidden != C3294f.x() || this.mIsFullScreenNavBarHidden != C3294f.v()) {
            initView(getView());
        }
        this.mIsnotchScreenHidden = C3294f.x();
        this.mIsFullScreenNavBarHidden = C3294f.v();
    }

    @Override // com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        List<Runnable> list = this.mPaddingProvideEvents;
        if (list != null) {
            for (Runnable runnable : list) {
                Log.d(this.TAG, "padding event running.", new Object[0]);
                runnable.run();
            }
            clearPaddingProvideEvent();
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    @CallSuper
    public void provideAnimateElement(int i10, @Nullable List<Completable> list, int i11) {
        super.provideAnimateElement(i10, list, i11);
        this.mCurrentMode = i10;
        this.mResetType = i11;
    }

    public Animation provideEnterAnimation(int i10) {
        return null;
    }

    public Animation provideExitAnimation(int i10) {
        return null;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    @CallSuper
    public void provideRotateItem(List<View> list, int i10) {
        this.mDegree = i10;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    public void setLastFragmentInfo(int i10) {
        this.mLastFragmentInfo = i10;
    }

    @JacocoForceIgnore
    public void setNewFragmentInfo(int i10) {
        this.mNewFragmentInfo = i10;
    }

    public final void showHideBottomBar(final boolean z4) {
        if (com.android.camera.data.data.h.o0()) {
            final int i10 = z4 ? 6 : 5;
            InterfaceC1065d0.impl().ifPresent(new Consumer() { // from class: com.android.camera.fragment.d
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    this.f13952a.lambda$showHideBottomBar$6(i10, z4, (InterfaceC1065d0) obj);
                }
            });
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportSplitInner", type = 0)
    public final void showHideTopBar(boolean z4) {
        boolean z7 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C3593b.G()) {
            int i10 = 6;
            if (z4) {
                g.a.f8386a.d(V3.K.class).ifPresent(new V1.x(9));
            } else {
                int i11 = getFragmentInfo().d.e;
                if ((i11 & 4) == 4 && C3290b.U()) {
                    g.a.f8386a.d(V3.K.class).ifPresent(new Wc.a(7));
                }
                boolean z10 = (i11 & 1) == 1 && C3290b.P();
                if (((i11 & 2) == 2 && C3290b.Q()) || z10) {
                    i10 = 5;
                }
            }
            InterfaceC1065d0.impl().ifPresent(new C1503g(this, i10, z4));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static boolean isLandScape(int i10) {
        return isLeftLandScape(i10) || isRightLandScape(i10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void animateViews(int i10, List<Completable> list, float f10, View view) {
        if (view.getTag() == null || ((Integer) view.getTag()).intValue() != i10) {
            view.setTag(Integer.valueOf(i10));
            if (i10 == 1) {
                if (list == null) {
                    O.a.d(view);
                    return;
                }
                O.a aVar = new O.a(view);
                if (f10 == -1.0f) {
                    f10 = 0.0f;
                }
                aVar.f5913i = f10;
                list.add(Completable.create(aVar));
                return;
            }
            if (list == null) {
                O.b.e(view);
                return;
            }
            O.b bVar = new O.b(view);
            if (f10 == -1.0f) {
                f10 = 1.0f;
            }
            bVar.f5914h = f10;
            list.add(Completable.create(bVar));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final boolean isFlipRotate() {
        return isFlipRotate(this.mDegree);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final boolean isLeftLandScape() {
        return isLeftLandScape(this.mDegree);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final boolean isRightLandScape() {
        return isRightLandScape(this.mDegree);
    }

    public void animateViews(int i10, boolean z4, View view) {
        if (view == null) {
            return;
        }
        if (view.getVisibility() == 0 && i10 == 1) {
            return;
        }
        if (view.getVisibility() == 0 || i10 != -1) {
            if (i10 == 1) {
                if (!z4) {
                    O.a.d(view);
                    return;
                } else {
                    Completable.create(new O.a(view)).subscribe();
                    return;
                }
            }
            if (!z4) {
                O.b.e(view);
            } else {
                Completable.create(new O.b(view)).subscribe();
            }
        }
    }
}
