package com.android.camera2.compat.theme.custom.mm.cinemaster.view;

import A.C0542c0;
import A.C0644w3;
import I2.q;
import K2.j;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.cinemaster.view.CinePopupConnectView;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import miuix.animation.Folme;
import miuix.animation.base.AnimConfig;
import miuix.animation.controller.AnimState;
import miuix.animation.listener.TransitionListener;
import miuix.animation.property.ViewProperty;
import s0.C3290b;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
public class CinePopupView extends RelativeLayout {
    private static final String TAG = "RightPopupView";
    private ClickEventListener eventListener;
    private int mDegree;
    private int mShowDirection;
    private int mTranslationX;
    private int mTranslationY;
    private CinePopupConnectView popupConnectView;
    private View translucentView;

    public interface ClickEventListener {
        void onStartBtnClick(int i10, boolean z4, boolean z7, boolean z10);
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ShowDirection {
        public static final int SHOW_BY_LANDSCAPE = 1;
        public static final int SHOW_BY_LAPTOP = 2;
        public static final int SHOW_BY_PORTRAIT = 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @JacocoForceIgnore
    public CinePopupView(Context context) {
        this(context, null);
    }

    public static int dp2px(Context context, float f10) {
        return (int) TypedValue.applyDimension(1, f10, context.getResources().getDisplayMetrics());
    }

    public static int getPreviewWidth() {
        return C3290b.M() ? C3290b.p(1).width() : C3294f.f28101g;
    }

    private void initListener() {
        this.popupConnectView.setStartBntClickEventListener(new q(this));
    }

    private void initView(Context context) {
        this.popupConnectView = new CinePopupConnectView(context);
        this.translucentView = new View(context);
        float fD = C0542c0.d(getResources().getConfiguration().fontScale, 1.0f, 0.4f, 1.0f);
        if (fD > 1.0f) {
            this.mTranslationX = (int) (this.mTranslationX * fD);
            this.mTranslationY = (int) (this.mTranslationY * fD);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initListener$0(int i10, boolean z4, boolean z7, boolean z10) {
        ClickEventListener clickEventListener = this.eventListener;
        if (clickEventListener != null) {
            clickEventListener.onStartBtnClick(i10, z4, z7, z10);
        }
    }

    public int getCheckedType() {
        return this.popupConnectView.getCheckedType();
    }

    public String getDeviceNameByIp(String str) {
        return this.popupConnectView.getMonitorNameByIp(str);
    }

    public boolean getScreenPromptEnable() {
        return this.popupConnectView.getScreenPromptEnable();
    }

    public void hideView() {
        Log.d(TAG, "hideView: ", new Object[0]);
        View view = this.translucentView;
        if (view != null) {
            Folme.useAt(view).state().setTo(ViewProperty.ALPHA, Float.valueOf(0.0f));
        }
        if (this.popupConnectView != null) {
            Folme.useAt(this.popupConnectView).state().to(this.mShowDirection == 0 ? new AnimState("hideAnim").add(ViewProperty.f24434Y, C3294f.f28100f) : new AnimState("hideAnim").add(ViewProperty.f24433X, getPreviewWidth()), new AnimConfig().setEase(-2, 0.9f, 0.3f).addListeners(new TransitionListener() { // from class: com.android.camera2.compat.theme.custom.mm.cinemaster.view.CinePopupView.1
                @Override // miuix.animation.listener.TransitionListener
                public void onComplete(Object obj) {
                    CinePopupView.this.setVisibility(8);
                }
            }));
        }
    }

    public void refreshCameraDeviceList(Set<I0.c> set) {
        ArrayList arrayList = new ArrayList();
        if (this.popupConnectView != null) {
            Iterator<I0.c> it = set.iterator();
            while (it.hasNext()) {
                arrayList.add(new CinePopupConnectView.ItemData(it.next().d));
            }
            this.popupConnectView.refreshDeviceList(arrayList);
        }
    }

    public void refreshMonitorDeviceList(List<String> list) {
        ArrayList arrayList = new ArrayList();
        if (this.popupConnectView != null) {
            int i10 = 0;
            while (i10 < list.size()) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(getContext().getResources().getString(R.string.fdz));
                i10++;
                sb2.append(i10);
                arrayList.add(new CinePopupConnectView.ItemData(sb2.toString()));
            }
            this.popupConnectView.refreshDeviceList(arrayList);
        }
    }

    public void setClickEventListener(ClickEventListener clickEventListener) {
        this.eventListener = clickEventListener;
    }

    public void setDegree(int i10) {
        this.mDegree = i10;
        CinePopupConnectView cinePopupConnectView = this.popupConnectView;
        if (cinePopupConnectView != null) {
            cinePopupConnectView.setDegree(i10);
        }
    }

    public void setIpAddress(String str) {
        CinePopupConnectView cinePopupConnectView = this.popupConnectView;
        if (cinePopupConnectView != null) {
            cinePopupConnectView.setIpAddress(str);
        }
    }

    public void setShowDirection(int i10) {
        float translationY = getTranslationY();
        float translationX = getTranslationX();
        if (this.mShowDirection != i10) {
            this.mShowDirection = i10;
            setTranslationX(translationY);
            setTranslationY(translationX);
            if (this.popupConnectView.isAttachedToWindow()) {
                Log.d(TAG, C0644w3.i("setShowDirection: showDirection = ", i10), new Object[0]);
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.popupConnectView.getLayoutParams();
                if (i10 == 2) {
                    Rect rectG = C3290b.g(8);
                    layoutParams.height = rectG.height();
                    layoutParams.width = rectG.width();
                    layoutParams.addRule(12);
                    layoutParams.addRule(14);
                    this.popupConnectView.setRootParam(dp2px(getContext(), this.mTranslationX), rectG.height());
                    return;
                }
                if (i10 != 0) {
                    layoutParams.height = C3294f.f28100f;
                    layoutParams.width = dp2px(getContext(), this.mTranslationX);
                    layoutParams.addRule(21);
                    layoutParams.addRule(15);
                    this.popupConnectView.setRootParam(-1, dp2px(getContext(), this.mTranslationX));
                    return;
                }
                layoutParams.height = dp2px(getContext(), this.mTranslationY);
                layoutParams.width = C3294f.f28101g;
                layoutParams.addRule(12);
                layoutParams.addRule(14);
                int i11 = this.mDegree;
                if (i11 != -1) {
                    this.popupConnectView.setDegree(i11);
                }
                this.popupConnectView.setRootParam(dp2px(getContext(), this.mTranslationY), -1);
            }
        }
    }

    public void showResultStatue(boolean z4) {
        this.popupConnectView.toggleStarted(z4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void showView() {
        showView(this.mShowDirection);
    }

    public void updateColor() {
        CinePopupConnectView cinePopupConnectView = this.popupConnectView;
        if (cinePopupConnectView != null) {
            cinePopupConnectView.updateColor();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public CinePopupView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private void showView(int i10) {
        AnimState animStateAdd;
        AnimState animStateAdd2;
        AnimState animStateAdd3;
        this.mShowDirection = i10;
        removeAllViews();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        if (i10 == 2) {
            Rect rectG = C3290b.g(8);
            layoutParams.height = rectG.height();
            layoutParams.width = rectG.width();
            layoutParams.addRule(12);
            layoutParams.addRule(14);
            AnimState animState = new AnimState("oldAnim");
            ViewProperty viewProperty = ViewProperty.f24433X;
            AnimState animStateAdd4 = animState.add(viewProperty, rectG.width());
            ViewProperty viewProperty2 = ViewProperty.f24434Y;
            animStateAdd3 = animStateAdd4.add(viewProperty2, 0.0d);
            animStateAdd2 = j.k("showAnim", viewProperty, 0.0d).add(viewProperty2, 0.0d);
            this.popupConnectView.setRootParam(dp2px(getContext(), this.mTranslationX), rectG.height());
        } else {
            if (i10 == 0) {
                layoutParams.height = dp2px(getContext(), this.mTranslationY);
                layoutParams.width = C3294f.f28101g;
                layoutParams.addRule(12);
                layoutParams.addRule(14);
                int i11 = this.mDegree;
                if (i11 != -1) {
                    this.popupConnectView.setDegree(i11);
                }
                AnimState animState2 = new AnimState("oldAnim");
                ViewProperty viewProperty3 = ViewProperty.f24434Y;
                AnimState animStateAdd5 = animState2.add(viewProperty3, C3294f.f28100f);
                ViewProperty viewProperty4 = ViewProperty.f24433X;
                animStateAdd = animStateAdd5.add(viewProperty4, 0.0d);
                animStateAdd2 = new AnimState("showAnim").add(viewProperty3, C3294f.f28100f - dp2px(getContext(), this.mTranslationY)).add(viewProperty4, 0.0d);
                this.popupConnectView.setRootParam(dp2px(getContext(), this.mTranslationY), -1);
            } else {
                layoutParams.height = C3294f.f28100f;
                layoutParams.width = dp2px(getContext(), this.mTranslationX);
                layoutParams.addRule(21);
                layoutParams.addRule(15);
                AnimState animState3 = new AnimState("oldAnim");
                ViewProperty viewProperty5 = ViewProperty.f24433X;
                AnimState animStateAdd6 = animState3.add(viewProperty5, getPreviewWidth());
                ViewProperty viewProperty6 = ViewProperty.f24434Y;
                animStateAdd = animStateAdd6.add(viewProperty6, 0.0d);
                animStateAdd2 = new AnimState("showAnim").add(viewProperty5, getPreviewWidth() - dp2px(getContext(), this.mTranslationX)).add(viewProperty6, 0.0d);
                this.popupConnectView.setRootParam(-1, dp2px(getContext(), this.mTranslationX));
            }
            animStateAdd3 = animStateAdd;
        }
        ViewGroup.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
        this.translucentView.setBackgroundColor(ContextCompat.getColor(getContext(), R.color.black));
        addView(this.popupConnectView, layoutParams);
        addView(this.translucentView, 0, layoutParams2);
        if (getVisibility() == 8) {
            setVisibility(0);
        }
        Folme.useAt(this.popupConnectView).state().fromTo(animStateAdd3, animStateAdd2, new AnimConfig().setEase(-2, 0.9f, 0.3f).setEase(18, 200.0f));
        Folme.useAt(this.translucentView).state().to(ViewProperty.ALPHA, Float.valueOf(0.5f), new AnimConfig().setEase(18, 200.0f));
    }

    public CinePopupView(Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.mTranslationX = 392;
        this.mTranslationY = 392;
        this.mShowDirection = 0;
        this.mDegree = -1;
        initView(context);
        initListener();
    }
}
