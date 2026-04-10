package com.android.camera.fragment.beauty;

import A.C0624s3;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import cc.C1439d;
import com.android.camera.R;
import com.android.camera.fragment.BaseViewPagerFragment;
import com.android.camera.ui.AbstractC1571c;
import com.android.camera.ui.CombineSlideView;
import i2.InterfaceC2753i;
import java.util.List;
import s0.C3290b;
import s5.C3316a;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseSlideViewPagerFragment extends BaseViewPagerFragment implements s, InterfaceC2753i {
    private static final int HIDE_TIP = 1;
    public CombineSlideView mCombineSlideView;
    private final Handler mHandler = new a(Looper.getMainLooper());
    public com.android.camera.ui.J mSlidingAdapter;

    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            if (message.what == 1) {
                BaseSlideViewPagerFragment baseSlideViewPagerFragment = BaseSlideViewPagerFragment.this;
                baseSlideViewPagerFragment.setSlideContentDescription();
                baseSlideViewPagerFragment.resetSlideTip();
            }
        }
    }

    public int getButtonBgDrawable() {
        return com.android.camera.features.mode.capture.A.a();
    }

    public C3316a[] getButtons() {
        return null;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public int getLayoutResourceId() {
        return R.layout.e9y;
    }

    @Override // com.android.camera.fragment.BasePanelFragment
    public View getSeekbarView() {
        return this.mCombineSlideView;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public void initView(@NonNull View view) {
        super.initView(view);
        this.mCombineSlideView = (CombineSlideView) view.findViewById(R.id.beauty_slide_combineslideview);
        resetSlideTip();
        this.mCombineSlideView.setContentDescription(getCurrentType());
    }

    public boolean isNeedChangeColor() {
        return Y.a.f10219f.l();
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    public void notifyThemeChanged(int i10, int i11) {
        super.notifyThemeChanged(i10, i11);
        com.android.camera.ui.J j10 = this.mSlidingAdapter;
        if (j10 == null || this.mCombineSlideView == null) {
            return;
        }
        j10.updateColor(isNeedChangeColor());
        this.mCombineSlideView.postInvalidate();
    }

    @Override // com.android.camera.fragment.BaseViewPagerFragment, com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        resetSlideTip();
        super.onDestroyView();
    }

    @Override // com.android.camera.fragment.BasePanelFragment, androidx.fragment.app.Fragment
    public void onPause() {
        this.mHandler.removeCallbacksAndMessages(null);
        super.onPause();
    }

    @Override // com.android.camera.fragment.BaseViewPagerFragment
    public void onViewCreatedAndJumpOut() {
        super.onViewCreatedAndJumpOut();
        CombineSlideView combineSlideView = this.mCombineSlideView;
        if (combineSlideView != null) {
            combineSlideView.setEnabled(false);
        }
        resetSlideTip();
    }

    @Override // com.android.camera.fragment.BaseViewPagerFragment
    public void onViewCreatedAndVisibleToUser(boolean z4) {
        super.onViewCreatedAndVisibleToUser(z4);
        CombineSlideView combineSlideView = this.mCombineSlideView;
        if (combineSlideView != null) {
            combineSlideView.setEnabled(true);
        }
    }

    @Override // i2.InterfaceC2753i
    public void onZoomItemSlideOn(int i10, boolean z4, int i11) {
        if (isAdded()) {
            if (i11 == 0 || 2 == i11) {
                C1439d.f().b();
            }
            if ((i11 == 0 || 1 == i11) && C0624s3.c()) {
                C0624s3.a().i(0.5f, 8);
            }
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public void provideRotateItem(List<View> list, int i10) {
        super.provideRotateItem(list, i10);
        CombineSlideView combineSlideView = this.mCombineSlideView;
        if (combineSlideView == null || combineSlideView.a(i10).isEmpty()) {
            return;
        }
        list.addAll(this.mCombineSlideView.a(i10));
    }

    public void resetSlideTip() {
        this.mHandler.removeMessages(1);
    }

    public void setSlideContentDescription() {
    }

    public void showSlideTip() {
        this.mHandler.removeMessages(1);
        this.mHandler.sendEmptyMessageDelayed(1, 1000L);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public void updateLayout4GalleryMode(View view, @Nullable Bundle bundle) {
        super.updateLayout4GalleryMode(view, bundle);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mCombineSlideView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = C3290b.l();
            layoutParams.height = getResources().getDimensionPixelSize(R.dimen.dhr);
        }
        this.mCombineSlideView.setLayoutType(AbstractC1571c.b.f16843a);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public void updateLayout4LaptopMode(View view, @Nullable Bundle bundle) {
        super.updateLayout4LaptopMode(view, bundle);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mCombineSlideView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = C3290b.l();
            layoutParams.height = getResources().getDimensionPixelSize(R.dimen.dhr);
        }
        this.mCombineSlideView.setLayoutType(AbstractC1571c.b.f16843a);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public void updateView4Pad(View view, Bundle bundle) {
        super.updateView4Pad(view, bundle);
        CombineSlideView combineSlideView = this.mCombineSlideView;
        if (combineSlideView != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) combineSlideView.getLayoutParams();
            layoutParams.width = getResources().getDimensionPixelSize(R.dimen.d6d);
            layoutParams.height = C3290b.l() / 2;
            layoutParams.leftMargin = getResources().getDimensionPixelSize(R.dimen.d5y);
            layoutParams.topMargin = getResources().getDimensionPixelSize(R.dimen.d59);
            layoutParams.gravity = 16;
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public void updateView4SecondScreen(View view, @Nullable Bundle bundle) {
        super.updateView4SecondScreen(view, bundle);
        CombineSlideView combineSlideView = this.mCombineSlideView;
        if (combineSlideView != null) {
            ViewGroup.LayoutParams layoutParams = combineSlideView.getLayoutParams();
            layoutParams.width = getResources().getDimensionPixelSize(R.dimen.d6d);
            layoutParams.height = -1;
        }
    }
}
