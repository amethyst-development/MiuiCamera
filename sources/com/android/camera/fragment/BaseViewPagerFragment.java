package com.android.camera.fragment;

import T.a;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.R;
import com.android.camera.fragment.FragmentViewPagerCb;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes2.dex */
@JacocoForceIgnore
public abstract class BaseViewPagerFragment extends BasePanelFragment implements FragmentViewPagerCb.a {
    protected boolean isOnCreate;
    protected boolean isViewCreated;
    private boolean isViewCreatedAndVisibleToUser;
    protected boolean isVisibleToUser;
    ValueAnimator.AnimatorUpdateListener mAlphaAnimatorUpdateListener;
    ValueAnimator.AnimatorUpdateListener mHeightAnimatorUpdateListener;
    protected boolean mLayoutChanged;
    boolean isNeedSlide = false;
    boolean toRightSlide = false;
    boolean isHeightChange = false;

    private void beforeViewGoneToUser() {
        this.isViewCreatedAndVisibleToUser = false;
    }

    private void setVisibleToUser(boolean z4) {
        this.isVisibleToUser = z4;
    }

    public void animRightOrLeftSlide(boolean z4) {
        toRightOrLeftSlideView(z4);
    }

    public void beforeViewVisibleToUser() {
        this.isViewCreatedAndVisibleToUser = true;
    }

    public void changePanelAlphaAnim(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.mAlphaAnimatorUpdateListener = animatorUpdateListener;
        if (!isAdded()) {
            this.isHeightChange = true;
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.setInterpolator(new Ui.e());
        valueAnimatorOfFloat.addUpdateListener(animatorUpdateListener);
        valueAnimatorOfFloat.start();
    }

    public void changePanelHeightAnim(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.mHeightAnimatorUpdateListener = animatorUpdateListener;
        if (!isAdded()) {
            this.isHeightChange = true;
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.setInterpolator(new Ui.g());
        valueAnimatorOfFloat.addUpdateListener(animatorUpdateListener);
        valueAnimatorOfFloat.start();
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public T.a constructConfigItem() {
        a.C0102a c0102a = new a.C0102a();
        c0102a.f8491a = true;
        c0102a.b = true;
        c0102a.f8492c = false;
        c0102a.e = 4;
        c0102a.d = 0;
        return c0102a.a();
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public int getB() {
        return 14;
    }

    public View getListView() {
        return getView();
    }

    @Override // com.android.camera.fragment.FragmentViewPagerCb.a
    public boolean isLayoutChanged() {
        return this.mLayoutChanged;
    }

    public boolean needSlideMask() {
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    @CallSuper
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.isOnCreate = true;
        setVisibleToUser(true);
    }

    @Override // com.android.camera.fragment.BaseFragment, com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    @Nullable
    public final View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        setRegisterAuto(true);
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    @CallSuper
    public void onDestroyView() {
        super.onDestroyView();
        this.isViewCreated = false;
        if (this.isViewCreatedAndVisibleToUser) {
            beforeViewGoneToUser();
            onViewCreatedAndJumpOut();
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.isNeedSlide) {
            toRightOrLeftSlideView(this.toRightSlide);
            this.isNeedSlide = false;
        }
        if (this.isHeightChange) {
            changePanelHeightAnim(this.mHeightAnimatorUpdateListener);
            this.isHeightChange = false;
        }
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.BaseFragment, com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    @SuppressLint({"ClassSimpleName"})
    @CallSuper
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Log.d(this.TAG, "onViewCreated ".concat(getClass().getSimpleName()), new Object[0]);
        this.isViewCreated = true;
        if (this.isVisibleToUser) {
            if (!this.isOnCreate) {
                beforeViewVisibleToUser();
                onViewCreatedAndVisibleToUser(false);
            } else {
                this.isOnCreate = false;
                beforeViewVisibleToUser();
                onViewCreatedAndVisibleToUser(true);
            }
        }
    }

    @CallSuper
    public void onViewCreatedAndJumpOut() {
        showSlideMaskView(false);
    }

    @CallSuper
    public void onViewCreatedAndVisibleToUser(boolean z4) {
        if (needSlideMask() && isAdded()) {
            showSlideMaskView(true);
        }
    }

    @Override // com.android.camera.fragment.FragmentViewPagerCb.a
    @SuppressLint({"ClassSimpleName"})
    public void setLayoutChanged(boolean z4) {
        String str = this.TAG;
        StringBuilder sbH = A.P.h("setLayoutChanged ", ", class ", z4);
        sbH.append(getClass().getSimpleName());
        Log.d(str, sbH.toString(), new Object[0]);
        this.mLayoutChanged = z4;
        if (z4 || getView() == null) {
            return;
        }
        notifyLayoutChange();
    }

    @Override // androidx.fragment.app.Fragment
    @CallSuper
    public void setUserVisibleHint(boolean z4) {
        this.isVisibleToUser = z4;
        super.setUserVisibleHint(z4);
        if (this.isViewCreated && z4) {
            if (this.isOnCreate) {
                this.isOnCreate = false;
                beforeViewVisibleToUser();
                onViewCreatedAndVisibleToUser(true);
            } else {
                beforeViewVisibleToUser();
                onViewCreatedAndVisibleToUser(false);
            }
        }
        if (z4 || !this.isViewCreatedAndVisibleToUser) {
            return;
        }
        beforeViewGoneToUser();
        onViewCreatedAndJumpOut();
    }

    public void toBottomOrTopSlideView(boolean z4) {
    }

    public void toRightOrLeftSlideView(boolean z4) {
        if (!isAdded()) {
            this.isNeedSlide = true;
            this.toRightSlide = z4;
        } else if (getListView() instanceof ViewGroup) {
            ((ViewGroup) getListView()).setLayoutAnimation(AnimationUtils.loadLayoutAnimation(getContext(), z4 ? R.anim.bl : R.anim.bm));
        }
    }
}
