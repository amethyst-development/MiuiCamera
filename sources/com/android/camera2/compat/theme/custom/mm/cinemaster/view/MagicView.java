package com.android.camera2.compat.theme.custom.mm.cinemaster.view;

import A.C0594m2;
import A.C0644w3;
import A.O;
import A3.C0706l1;
import Ib.g;
import Ib.i;
import Xb.G;
import android.animation.LayoutTransition;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Scroller;
import com.android.camera.features.mode.capture.p;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.cinemaster.view.StreamTextureView;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import miuix.animation.Folme;
import miuix.animation.base.AnimConfig;
import miuix.animation.controller.AnimState;
import miuix.animation.listener.TransitionListener;
import miuix.animation.property.ViewProperty;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public class MagicView extends ViewGroup implements StreamTextureView.OnRemoteStateListener {
    private static final boolean DBG = false;
    private static final float MAX_ASPECT_RATIO_DEFORMATION_FRACTION = 0.01f;
    public static final int RESIZE_MODE_FILL = 3;
    public static final int RESIZE_MODE_FIT = 0;
    public static final int RESIZE_MODE_FIXED_HEIGHT = 2;
    public static final int RESIZE_MODE_FIXED_WIDTH = 1;
    private static final String TAG = "MagicView";
    private final List<Object> mAnimationLockList;
    private float mAspectRatio;
    private int mCurrentIndex;
    private String mCurrentIp;
    private GestureDetector mGestureDetector;
    private final GestureDetector.OnGestureListener mGestureListener;
    private final List<OnScrollIndexListener> mIndexChangedListeners;
    private boolean mIsDoubleTaping;
    private boolean mIsLandscape;
    private final AtomicBoolean mIsLockOnLayout;
    private boolean mIsPadOrFold;
    private int mLayoutType;
    private final List<OnModeChangeListener> mLayoutTypeChangedListeners;
    private MagicAdapter mMagicAdapter;
    private final List<OnRemoteStateListener> mRemoteStateListeners;
    private int mResizeMode;
    private Scroller mScroller;
    private int mStartX;
    private int mStartY;
    private int mViewId;

    @Retention(RetentionPolicy.SOURCE)
    public @interface LayoutType {
        public static final int GRID = 1;
        public static final int PAGE = 0;
    }

    public interface OnModeChangeListener {
        void onToggleMode();
    }

    public interface OnRemoteStateListener {
        void onRemoteCameraStateChanged(String str, int i10);

        void onRemoteRecordingStateChanged(String str, boolean z4);
    }

    public interface OnScrollIndexListener {
        void onScrollIndex();
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ResizeMode {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @JacocoForceIgnore
    public MagicView(Context context) {
        this(context, null);
    }

    private void addAndRefreshViews() {
        this.mMagicAdapter.forEachStreamTextureView(new Consumer<StreamTextureView>() { // from class: com.android.camera2.compat.theme.custom.mm.cinemaster.view.MagicView.3
            int index = 0;

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: accept(Ljava/lang/Object;)V */
            @Override // java.util.function.Consumer
            public void accept(StreamTextureView streamTextureView) {
                if (streamTextureView != null) {
                    if (MagicView.this.getLayoutType() == 0) {
                        streamTextureView.setParamTextSizeLarge(true);
                    } else {
                        streamTextureView.setParamTextSizeLarge(MagicView.this.mMagicAdapter.getPlayerMap().size() <= 1);
                    }
                }
                this.index++;
            }
        });
        requestLayout();
    }

    private void addTextureView(String str, String str2, String str3, int i10) {
        int i11;
        StreamTextureView streamTextureView = new StreamTextureView(getContext(), str, str2, this.mIsPadOrFold, this.mIsLandscape, this.mLayoutType == 0);
        streamTextureView.setLabelText(str2);
        streamTextureView.setIsRemoteControl(this.mMagicAdapter.isRemoteControlAllowed());
        streamTextureView.setRemoteStateListener(this);
        addView(streamTextureView);
        this.mMagicAdapter.getPlayerMap().put(str, streamTextureView);
        this.mMagicAdapter.getLabelMap().put(str3, str);
        if (i10 != -1 && (i11 = this.mCurrentIndex) >= i10) {
            int i12 = i11 + 1;
            this.mCurrentIndex = i12;
            scrollToIndex(i12);
        }
        if (TextUtils.isEmpty(getCurrentIp())) {
            this.mCurrentIp = str;
            this.mCurrentIndex = 0;
        }
        addAndRefreshViews();
        notifyPageIndexChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @JacocoForceIgnore
    public void animationScaleDownAndMove(final StreamTextureView streamTextureView, int i10) {
        float childX;
        float childY;
        int padTopBarHeight;
        AnimConfig animConfig = new AnimConfig();
        animConfig.setEase(-2, 0.9f, 0.3f);
        animConfig.addListeners(new TransitionListener() { // from class: com.android.camera2.compat.theme.custom.mm.cinemaster.view.MagicView.6
            @Override // miuix.animation.listener.TransitionListener
            public void onComplete(Object obj) {
                Log.d(MagicView.TAG, C0594m2.e(obj, "onAnimationComplete: "), new Object[0]);
                MagicView.this.resetView(streamTextureView);
                streamTextureView.setLabelTextVisible(0);
                streamTextureView.setParamTextVisible(0);
                streamTextureView.setParamTextSizeLarge(MagicView.this.mMagicAdapter.getPlayerMap().size() <= 1);
                MagicView.this.mAnimationLockList.remove(obj);
                MagicView.this.requestLayout();
            }
        });
        streamTextureView.setLabelTextVisible(8);
        streamTextureView.setParamTextVisible(8);
        if (i10 != this.mCurrentIndex) {
            streamTextureView.setParamTextSizeLarge(this.mMagicAdapter.getPlayerMap().size() <= 1);
            streamTextureView.setAlpha(0.0f);
            AnimState animStateAdd = new AnimState("fadeIn_" + streamTextureView.getLabel()).add(ViewProperty.ALPHA, 1.0d);
            Log.d(TAG, "onAnimationStart: " + animStateAdd.getTag(), new Object[0]);
            this.mAnimationLockList.add(animStateAdd.getTag());
            Folme.useAt(streamTextureView).state().to(animStateAdd, animConfig);
            return;
        }
        streamTextureView.setTag(this.mViewId, Boolean.TRUE);
        streamTextureView.bringToFront();
        streamTextureView.setPivotX(0.0f);
        streamTextureView.setPivotY(0.0f);
        if (this.mIsLandscape) {
            childX = getChildX(this.mMagicAdapter.getPlayerMap().size(), i10) + getPadTopBarHeight();
            childY = (i10 * getHeight()) + getChildY(this.mMagicAdapter.getPlayerMap().size(), i10);
            padTopBarHeight = getPadTopBarWidth();
        } else {
            childX = (getChildX(this.mMagicAdapter.getPlayerMap().size(), i10) - (i10 * getWidth())) + getPadTopBarWidth();
            childY = getChildY(this.mMagicAdapter.getPlayerMap().size(), i10);
            padTopBarHeight = getPadTopBarHeight();
        }
        float f10 = childY + padTopBarHeight;
        double childHeight = getChildHeight(this.mMagicAdapter.getPlayerMap().size()) / getHeight();
        AnimState animStateAdd2 = new AnimState("scaleDown_" + streamTextureView.getLabel()).add(ViewProperty.f24433X, childX).add(ViewProperty.f24434Y, f10).add(ViewProperty.SCALE_X, childHeight).add(ViewProperty.SCALE_Y, childHeight);
        Log.d(TAG, "onAnimationStart: " + animStateAdd2.getTag(), new Object[0]);
        this.mAnimationLockList.add(animStateAdd2.getTag());
        Folme.useAt(streamTextureView).state().to(animStateAdd2, animConfig);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @JacocoForceIgnore
    public void animationScaleUpAndMove(final StreamTextureView streamTextureView, int i10) {
        float height;
        AnimConfig animConfig = new AnimConfig();
        animConfig.setEase(-2, 0.9f, 0.3f);
        animConfig.addListeners(new TransitionListener() { // from class: com.android.camera2.compat.theme.custom.mm.cinemaster.view.MagicView.5
            @Override // miuix.animation.listener.TransitionListener
            public void onComplete(Object obj) {
                Log.d(MagicView.TAG, C0594m2.e(obj, "onAnimationComplete: "), new Object[0]);
                MagicView.this.resetView(streamTextureView);
                streamTextureView.setLabelTextVisible(0);
                streamTextureView.setParamTextSizeLarge(true);
                streamTextureView.setParamTextVisible(0);
                MagicView.this.mAnimationLockList.remove(obj);
                MagicView.this.requestLayout();
            }
        });
        streamTextureView.setLabelTextVisible(8);
        streamTextureView.setParamTextVisible(8);
        if (i10 != this.mCurrentIndex) {
            streamTextureView.setTag(this.mViewId, Boolean.TRUE);
            streamTextureView.setAlpha(1.0f);
            AnimState animStateAdd = new AnimState("fadeOut_" + streamTextureView.getLabel()).add(ViewProperty.ALPHA, 0.0d);
            Log.d(TAG, "onAnimationStart: " + animStateAdd.getTag(), new Object[0]);
            this.mAnimationLockList.add(animStateAdd.getTag());
            Folme.useAt(streamTextureView).state().to(animStateAdd, animConfig);
            return;
        }
        streamTextureView.setTag(this.mViewId, Boolean.TRUE);
        streamTextureView.bringToFront();
        float width = 0.0f;
        streamTextureView.setPivotX(0.0f);
        streamTextureView.setPivotY(0.0f);
        if (this.mIsLandscape) {
            height = i10 * getHeight();
        } else {
            width = (-i10) * getWidth();
            height = 0.0f;
        }
        double height2 = getHeight() / getChildHeight(this.mMagicAdapter.getPlayerMap().size());
        AnimState animStateAdd2 = new AnimState("scaleUp_" + streamTextureView.getLabel()).add(ViewProperty.f24433X, width).add(ViewProperty.f24434Y, height).add(ViewProperty.SCALE_X, height2).add(ViewProperty.SCALE_Y, height2);
        Log.d(TAG, "onAnimationStart: " + animStateAdd2.getTag(), new Object[0]);
        this.mAnimationLockList.add(animStateAdd2.getTag());
        Folme.useAt(streamTextureView).state().to(animStateAdd2, animConfig);
    }

    @JacocoForceIgnore
    private void animatorRefreshViews() {
        if (getLayoutType() == 0) {
            this.mMagicAdapter.forEachStreamTextureView(new Consumer<StreamTextureView>() { // from class: com.android.camera2.compat.theme.custom.mm.cinemaster.view.MagicView.1
                int index = 0;

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
                /* JADX DEBUG: Method merged with bridge method: accept(Ljava/lang/Object;)V */
                @Override // java.util.function.Consumer
                public void accept(StreamTextureView streamTextureView) {
                    MagicView.this.animationScaleUpAndMove(streamTextureView, this.index);
                    this.index++;
                }
            });
        } else if (getLayoutType() == 1) {
            this.mMagicAdapter.forEachStreamTextureView(new Consumer<StreamTextureView>() { // from class: com.android.camera2.compat.theme.custom.mm.cinemaster.view.MagicView.2
                int index = 0;

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
                /* JADX DEBUG: Method merged with bridge method: accept(Ljava/lang/Object;)V */
                @Override // java.util.function.Consumer
                public void accept(StreamTextureView streamTextureView) {
                    streamTextureView.setVisibility(0);
                    MagicView.this.animationScaleDownAndMove(streamTextureView, this.index);
                    this.index++;
                }
            });
        }
    }

    @JacocoForceIgnore
    private String findPreLabel() {
        for (Map.Entry<String, String> entry : this.mMagicAdapter.getLabelMap().entrySet()) {
            String value = entry.getValue();
            if (!TextUtils.isEmpty(value) && !this.mMagicAdapter.getPlayerMap().containsKey(value)) {
                return entry.getKey();
            }
        }
        return null;
    }

    @JacocoForceIgnore
    private int getAdaptChildHeight() {
        int height;
        int padTopBarHeight;
        boolean z4 = this.mIsPadOrFold;
        if (z4 && this.mIsLandscape) {
            height = getHeight();
            padTopBarHeight = getPadTopBarWidth();
        } else {
            if (!z4) {
                return getHeight();
            }
            height = getHeight();
            padTopBarHeight = getPadTopBarHeight();
        }
        return height - (padTopBarHeight * 2);
    }

    @JacocoForceIgnore
    private int getAdaptChildWidth() {
        int width;
        int padTopBarWidth;
        boolean z4 = this.mIsPadOrFold;
        if (z4 && this.mIsLandscape) {
            width = getWidth();
            padTopBarWidth = getPadTopBarHeight();
        } else {
            if (!z4) {
                return getWidth();
            }
            width = getWidth();
            padTopBarWidth = getPadTopBarWidth();
        }
        return width - (padTopBarWidth * 2);
    }

    @JacocoForceIgnore
    private int getChildHeight(int i10) {
        if (i10 >= 2 && i10 <= 4) {
            return getAdaptChildHeight() / 2;
        }
        return getAdaptChildHeight();
    }

    @JacocoForceIgnore
    private int getChildWidth(int i10) {
        if (i10 >= 2 && i10 <= 4) {
            return getAdaptChildWidth() / 2;
        }
        return getAdaptChildWidth();
    }

    @JacocoForceIgnore
    private int getChildX(int i10, int i11) {
        int childWidth = getChildWidth(i10);
        if (this.mIsLandscape) {
            if (i10 == 1) {
                return 0;
            }
            if (i10 == 2) {
                if (i11 == 0) {
                    return 0;
                }
                return childWidth;
            }
            if (i10 == 3) {
                if (i11 == 0) {
                    return 0;
                }
                if (i11 == 1) {
                    return childWidth;
                }
                if (i11 == 2) {
                    return childWidth / 2;
                }
            } else {
                if (i10 != 4 || i11 == 0) {
                    return 0;
                }
                if (i11 == 1) {
                    return childWidth;
                }
                if (i11 != 2 && i11 == 3) {
                    return childWidth;
                }
            }
        } else {
            if (i10 == 1) {
                return 0;
            }
            if (i10 == 2) {
                return childWidth / 2;
            }
            if (i10 == 3) {
                if (i11 == 0 || i11 == 1) {
                    return childWidth;
                }
                return 0;
            }
            if (i10 == 4 && (i11 == 0 || i11 == 1)) {
                return childWidth;
            }
        }
        return 0;
    }

    @JacocoForceIgnore
    private int getChildY(int i10, int i11) {
        int childHeight = getChildHeight(i10);
        if (this.mIsLandscape) {
            if (i10 == 1) {
                return 0;
            }
            if (i10 == 2) {
                return childHeight / 2;
            }
            if (i10 == 3) {
                if (i11 != 0 && i11 != 1 && i11 == 2) {
                    return childHeight;
                }
            } else {
                if (i10 != 4 || i11 == 0 || i11 == 1) {
                    return 0;
                }
                if (i11 == 2 || i11 == 3) {
                    return childHeight;
                }
            }
        } else {
            if (i10 == 1) {
                return 0;
            }
            if (i10 == 2) {
                if (i11 == 0) {
                    return 0;
                }
                return childHeight;
            }
            if (i10 == 3) {
                if (i11 == 0) {
                    return 0;
                }
                if (i11 == 1) {
                    return childHeight;
                }
                if (i11 == 2) {
                    return childHeight / 2;
                }
            } else {
                if (i10 != 4 || i11 == 0) {
                    return 0;
                }
                if (i11 == 1) {
                    return childHeight;
                }
                if (i11 != 2 && i11 == 3) {
                    return childHeight;
                }
            }
        }
        return 0;
    }

    @JacocoForceIgnore
    private int getPadTopBarHeight() {
        if (this.mIsPadOrFold) {
            return C3290b.E();
        }
        return 0;
    }

    @JacocoForceIgnore
    private int getPadTopBarWidth() {
        if (this.mIsPadOrFold) {
            return (C3290b.E() * 9) / 16;
        }
        return 0;
    }

    private void init(Context context) {
        int id2 = getId();
        this.mViewId = id2;
        if (id2 == -1) {
            throw new IllegalArgumentException("MagicView must be assigned with an Id explicitly!");
        }
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.disableTransitionType(3);
        setLayoutTransition(layoutTransition);
        this.mGestureDetector = new GestureDetector(context, this.mGestureListener);
        this.mScroller = new Scroller(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isTouchPointInView(View view, int i10, int i11) {
        if (view == null) {
            return false;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i12 = iArr[0];
        int i13 = iArr[1];
        return i11 >= i13 && i11 <= view.getMeasuredHeight() + i13 && i10 >= i12 && i10 <= view.getMeasuredWidth() + i12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setLandscape$0(boolean z4, StreamTextureView streamTextureView) {
        streamTextureView.setIsPadOrFold(this.mIsPadOrFold);
        streamTextureView.setIsLandscape(z4);
    }

    private void layoutChild(View view, LayoutParams layoutParams) {
        view.measure(ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(((ViewGroup.LayoutParams) layoutParams).width, 1073741824), 0, -1), ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(((ViewGroup.LayoutParams) layoutParams).height, 1073741824), 0, -1));
        int i10 = layoutParams.f17293x;
        int i11 = layoutParams.f17294y;
        view.layout(i10, i11, ((ViewGroup.LayoutParams) layoutParams).width + i10, ((ViewGroup.LayoutParams) layoutParams).height + i11);
    }

    private void notifyLayoutTypeChanged() {
        if (this.mLayoutTypeChangedListeners.isEmpty()) {
            return;
        }
        Iterator<OnModeChangeListener> it = this.mLayoutTypeChangedListeners.iterator();
        while (it.hasNext()) {
            it.next().onToggleMode();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyPageIndexChanged() {
        if (this.mIndexChangedListeners.isEmpty()) {
            return;
        }
        Iterator<OnScrollIndexListener> it = this.mIndexChangedListeners.iterator();
        while (it.hasNext()) {
            it.next().onScrollIndex();
        }
    }

    private void notifyRemoteCameraStateChanged(String str, int i10) {
        if (this.mRemoteStateListeners.isEmpty()) {
            return;
        }
        Iterator<OnRemoteStateListener> it = this.mRemoteStateListeners.iterator();
        while (it.hasNext()) {
            it.next().onRemoteCameraStateChanged(str, i10);
        }
    }

    private void notifyRemoteRecordingStateChanged(String str, boolean z4) {
        if (this.mRemoteStateListeners.isEmpty()) {
            return;
        }
        Iterator<OnRemoteStateListener> it = this.mRemoteStateListeners.iterator();
        while (it.hasNext()) {
            it.next().onRemoteRecordingStateChanged(str, z4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @JacocoForceIgnore
    public void onGridLayout() {
        StreamTextureView streamTextureView;
        Log.d(TAG, "onGridLayout: i = " + this.mCurrentIndex, new Object[0]);
        Iterator<Map.Entry<String, String>> it = this.mMagicAdapter.getLabelMap().entrySet().iterator();
        int i10 = 0;
        while (it.hasNext()) {
            String value = it.next().getValue();
            if (this.mMagicAdapter.getPlayerMap().containsKey(value) && (streamTextureView = this.mMagicAdapter.getPlayerMap().get(value)) != null) {
                LayoutParams layoutParams = (LayoutParams) streamTextureView.getLayoutParams();
                if (!Boolean.TRUE.equals(streamTextureView.getTag(this.mViewId))) {
                    layoutParams.f17293x = getChildX(this.mMagicAdapter.getPlayerMap().size(), i10);
                    layoutParams.f17294y = getChildY(this.mMagicAdapter.getPlayerMap().size(), i10);
                    ((ViewGroup.LayoutParams) layoutParams).width = getChildWidth(this.mMagicAdapter.getPlayerMap().size());
                    ((ViewGroup.LayoutParams) layoutParams).height = getChildHeight(this.mMagicAdapter.getPlayerMap().size());
                    if (this.mIsLandscape) {
                        layoutParams.f17294y = (getMeasuredHeight() * this.mCurrentIndex) + getPadTopBarWidth() + layoutParams.f17294y;
                        layoutParams.f17293x += getPadTopBarHeight();
                    } else {
                        layoutParams.f17293x -= (getMeasuredWidth() * this.mCurrentIndex) - getPadTopBarWidth();
                        layoutParams.f17294y += getPadTopBarHeight();
                    }
                    layoutChild(streamTextureView, layoutParams);
                    Log.d(TAG, "onGridLayout: " + streamTextureView.getLabel() + ": " + layoutParams.f17293x + ", " + layoutParams.f17294y + ", " + ((ViewGroup.LayoutParams) layoutParams).width + ", " + ((ViewGroup.LayoutParams) layoutParams).height, new Object[0]);
                }
                i10++;
            }
        }
    }

    private void onPageLayout() {
        StreamTextureView streamTextureView;
        Log.d(TAG, "onPageLayout: i = " + this.mCurrentIndex, new Object[0]);
        Iterator<Map.Entry<String, String>> it = this.mMagicAdapter.getLabelMap().entrySet().iterator();
        int i10 = 0;
        while (it.hasNext()) {
            String value = it.next().getValue();
            if (this.mMagicAdapter.getPlayerMap().containsKey(value) && (streamTextureView = this.mMagicAdapter.getPlayerMap().get(value)) != null) {
                LayoutParams layoutParams = (LayoutParams) streamTextureView.getLayoutParams();
                if (!Boolean.TRUE.equals(streamTextureView.getTag(this.mViewId))) {
                    layoutParams.f17293x = 0;
                    layoutParams.f17294y = 0;
                    ((ViewGroup.LayoutParams) layoutParams).width = getMeasuredWidth();
                    ((ViewGroup.LayoutParams) layoutParams).height = getMeasuredHeight();
                    if (this.mIsLandscape) {
                        layoutParams.f17294y = getMeasuredHeight() * i10;
                    } else {
                        layoutParams.f17293x = getMeasuredWidth() * (-i10);
                    }
                    layoutChild(streamTextureView, layoutParams);
                    Log.d(TAG, "onPageLayout: " + streamTextureView.getLabel() + ": " + layoutParams.f17293x + ", " + layoutParams.f17294y + ", " + ((ViewGroup.LayoutParams) layoutParams).width + ", " + ((ViewGroup.LayoutParams) layoutParams).height, new Object[0]);
                }
                i10++;
            }
        }
    }

    private void refreshCurrentItem(int i10) {
        Iterator<Map.Entry<String, String>> it = this.mMagicAdapter.getLabelMap().entrySet().iterator();
        int i11 = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String value = it.next().getValue();
            if (this.mMagicAdapter.getPlayerMap().containsKey(value)) {
                if (i11 == i10) {
                    this.mCurrentIp = value;
                    break;
                }
                i11++;
            }
        }
        this.mCurrentIndex = i10;
        Log.d(TAG, "scrollIndex   end: currentIndex = " + this.mCurrentIndex, new Object[0]);
        notifyPageIndexChanged();
    }

    private void removeAndRefreshViews(int i10) {
        this.mMagicAdapter.forEachStreamTextureView(new Consumer<StreamTextureView>() { // from class: com.android.camera2.compat.theme.custom.mm.cinemaster.view.MagicView.4
            int index = 0;

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: accept(Ljava/lang/Object;)V */
            @Override // java.util.function.Consumer
            public void accept(StreamTextureView streamTextureView) {
                if (streamTextureView != null && MagicView.this.getLayoutType() == 1) {
                    streamTextureView.setParamTextSizeLarge(MagicView.this.mMagicAdapter.getPlayerMap().size() <= 1);
                }
                this.index++;
            }
        });
        if (this.mMagicAdapter.getPlayerMap().size() < 2) {
            this.mLayoutType = 0;
            notifyLayoutTypeChanged();
        }
        requestLayout();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @JacocoForceIgnore
    public void resetView(StreamTextureView streamTextureView) {
        streamTextureView.setScaleX(1.0f);
        streamTextureView.setScaleY(1.0f);
        streamTextureView.setAlpha(1.0f);
        streamTextureView.setTranslationX(0.0f);
        streamTextureView.setTranslationY(0.0f);
        streamTextureView.setTag(this.mViewId, Boolean.FALSE);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private void scrollToIndex(int i10) {
        scrollToIndex(i10, true);
    }

    public void addEndPoint(String str, String str2) {
        String strFindPreLabel;
        int i10 = 0;
        Log.d(TAG, "addEndPoint: ", new Object[0]);
        Iterator<Map.Entry<String, String>> it = this.mMagicAdapter.getLabelMap().entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                strFindPreLabel = null;
                break;
            }
            Map.Entry<String, String> next = it.next();
            if (next.getValue().equals(str)) {
                strFindPreLabel = next.getKey();
                break;
            } else if (!TextUtils.isEmpty(next.getValue())) {
                i10++;
            }
        }
        if (TextUtils.isEmpty(strFindPreLabel)) {
            Iterator<Map.Entry<String, String>> it2 = this.mMagicAdapter.getLabelMap().entrySet().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Map.Entry<String, String> next2 = it2.next();
                if (TextUtils.isEmpty(next2.getValue())) {
                    strFindPreLabel = next2.getKey();
                    i10 = -1;
                    break;
                }
            }
        }
        if (TextUtils.isEmpty(strFindPreLabel)) {
            strFindPreLabel = findPreLabel();
        }
        if (TextUtils.isEmpty(strFindPreLabel) || this.mMagicAdapter.getPlayerMap().containsKey(str)) {
            return;
        }
        addTextureView(str, str2, strFindPreLabel, i10);
    }

    public void addModeChangeListener(OnModeChangeListener onModeChangeListener) {
        synchronized (this.mLayoutTypeChangedListeners) {
            this.mLayoutTypeChangedListeners.add(onModeChangeListener);
        }
    }

    public void addRemoteStateListener(OnRemoteStateListener onRemoteStateListener) {
        synchronized (this.mRemoteStateListeners) {
            this.mRemoteStateListeners.add(onRemoteStateListener);
        }
    }

    public void addScrollIndexListener(OnScrollIndexListener onScrollIndexListener) {
        synchronized (this.mIndexChangedListeners) {
            this.mIndexChangedListeners.add(onScrollIndexListener);
        }
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // android.view.View
    public void computeScroll() {
        super.computeScroll();
        if (getLayoutType() == 0 && this.mScroller.computeScrollOffset()) {
            if (this.mIsLandscape) {
                scrollTo(0, this.mScroller.getCurrY());
            } else {
                scrollTo(this.mScroller.getCurrX(), 0);
            }
            postInvalidate();
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2, 0, 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public MagicAdapter getAdapter() {
        return this.mMagicAdapter;
    }

    public String getCurrentIp() {
        return this.mCurrentIp;
    }

    public int getLayoutType() {
        return this.mLayoutType;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z4, int i10, int i11, int i12, int i13) {
        this.mIsLockOnLayout.set(true);
        StringBuilder sb2 = new StringBuilder("onLayout: l = ");
        sb2.append(i10);
        sb2.append(", t = ");
        androidx.concurrent.futures.a.h(sb2, i11, ", r = ", i12, ", b = ");
        sb2.append(i13);
        Log.d(TAG, sb2.toString(), new Object[0]);
        if (getLayoutType() == 0) {
            onPageLayout();
        } else if (getLayoutType() == 1) {
            onGridLayout();
        }
        this.mIsLockOnLayout.set(false);
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        float f10;
        super.onMeasure(i10, i11);
        if (this.mResizeMode == 3 || this.mAspectRatio <= 0.0f) {
            return;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        float f11 = measuredWidth;
        float f12 = measuredHeight;
        float f13 = (this.mAspectRatio / (f11 / f12)) - 1.0f;
        if (Math.abs(f13) <= MAX_ASPECT_RATIO_DEFORMATION_FRACTION) {
            return;
        }
        int i12 = this.mResizeMode;
        if (i12 == 1) {
            f10 = this.mAspectRatio;
        } else {
            if (i12 == 2 || f13 <= 0.0f) {
                float f14 = this.mAspectRatio;
                measuredWidth = (int) (f12 * f14);
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
            }
            f10 = this.mAspectRatio;
        }
        measuredHeight = (int) (f11 / f10);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
    }

    public void onPause() {
        this.mMagicAdapter.forEachStreamTextureView(new Vc.a(27));
    }

    @Override // com.android.camera2.compat.theme.custom.mm.cinemaster.view.StreamTextureView.OnRemoteStateListener
    public void onRemoteCameraStateChanged(String str, int i10) {
        notifyRemoteCameraStateChanged(str, i10);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.cinemaster.view.StreamTextureView.OnRemoteStateListener
    public void onRemoteRecordingStateChanged(String str, boolean z4) {
        notifyRemoteRecordingStateChanged(str, z4);
    }

    public void onResume() {
        this.mMagicAdapter.forEachStreamTextureView(new p(16));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (getLayoutType() != 0) {
            if (this.mGestureDetector.onTouchEvent(motionEvent)) {
                return true;
            }
            return super.onTouchEvent(motionEvent);
        }
        this.mGestureDetector.onTouchEvent(motionEvent);
        int action = motionEvent.getAction();
        if (action == 0) {
            if (this.mIsLandscape) {
                this.mStartY = (int) motionEvent.getY();
            } else {
                this.mStartX = (int) motionEvent.getX();
            }
            performClick();
        } else if (action == 1) {
            if (this.mIsLandscape) {
                int y10 = (int) motionEvent.getY();
                int i10 = this.mCurrentIndex;
                if (this.mStartY - y10 > getHeight() / 3) {
                    i10++;
                } else if (y10 - this.mStartY > getHeight() / 3) {
                    i10--;
                }
                scrollToIndex(i10);
            } else {
                int x2 = (int) motionEvent.getX();
                int i11 = this.mCurrentIndex;
                if (this.mStartX - x2 > getWidth() / 3) {
                    Log.d(TAG, "onTouchEvent: tempIndex--", new Object[0]);
                    i11--;
                } else if (x2 - this.mStartX > getWidth() / 3) {
                    Log.d(TAG, "onTouchEvent: tempIndex++", new Object[0]);
                    i11++;
                }
                scrollToIndex(i11);
            }
        }
        return true;
    }

    public void release() {
        this.mMagicAdapter.release();
    }

    public void removeEndpoint(String str) {
        Log.d(TAG, "removeEndpoint: ", new Object[0]);
        int iFindIndexByIp = this.mMagicAdapter.findIndexByIp(str);
        StreamTextureView streamTextureViewRemove = this.mMagicAdapter.getPlayerMap().remove(str);
        if (streamTextureViewRemove != null) {
            removeView(streamTextureViewRemove);
            int i10 = this.mCurrentIndex;
            if (iFindIndexByIp == i10) {
                if (this.mMagicAdapter.getPlayerMap().size() > 0) {
                    if (this.mCurrentIndex != 0) {
                        this.mCurrentIp = this.mMagicAdapter.getLastIpOrNull();
                        this.mCurrentIndex--;
                    } else {
                        this.mCurrentIp = this.mMagicAdapter.getFirstIpOrNull();
                    }
                    scrollToIndex(this.mCurrentIndex);
                }
            } else if (i10 > iFindIndexByIp) {
                int i11 = i10 - 1;
                this.mCurrentIndex = i11;
                scrollToIndex(i11);
            }
            removeAndRefreshViews(iFindIndexByIp);
            if (this.mMagicAdapter.getDeviceList().size() < 1) {
                this.mMagicAdapter.initDevices();
                requestLayout();
            }
        }
    }

    public void removeModeChangeListener(OnModeChangeListener onModeChangeListener) {
        synchronized (this.mLayoutTypeChangedListeners) {
            this.mLayoutTypeChangedListeners.remove(onModeChangeListener);
        }
    }

    public void removeRemoteStateListener(OnRemoteStateListener onRemoteStateListener) {
        synchronized (this.mRemoteStateListeners) {
            this.mRemoteStateListeners.remove(onRemoteStateListener);
        }
    }

    public void removeScrollIndexListener(OnScrollIndexListener onScrollIndexListener) {
        synchronized (this.mIndexChangedListeners) {
            this.mIndexChangedListeners.remove(onScrollIndexListener);
        }
    }

    @Override // android.view.View
    public void scrollTo(int i10, int i11) {
        super.scrollTo(i10, i11);
    }

    public void setAdapter(MagicAdapter magicAdapter) {
        G.a();
        this.mMagicAdapter = magicAdapter;
    }

    public void setAspectRatio(float f10) {
        if (this.mAspectRatio != f10) {
            this.mAspectRatio = f10;
            requestLayout();
        }
    }

    @JacocoForceIgnore
    public void setCurrentIp(String str) {
        Log.d(TAG, "setCurrentIp: start currentIndex = " + this.mCurrentIndex, new Object[0]);
        if (this.mCurrentIp.equals(str)) {
            return;
        }
        this.mCurrentIp = str;
        scrollToIndex(this.mMagicAdapter.findIndexByIp(str));
    }

    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    public void setLandscape(boolean z4) {
        Log.d(TAG, "setLandscape: ", new Object[0]);
        this.mIsLandscape = z4;
        scrollTo(-getScrollY(), -getScrollX());
        this.mMagicAdapter.forEachStreamTextureView(new C0706l1(this, z4, 1));
    }

    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    public void setPadOrFold(boolean z4) {
        this.mIsPadOrFold = z4;
    }

    public void setResizeMode(int i10) {
        if (this.mResizeMode != i10) {
            this.mResizeMode = i10;
            requestLayout();
        }
    }

    @JacocoForceIgnore
    public void toggleShowMode() {
        if ((this.mMagicAdapter.getDeviceList().size() > 1 || (!(this.mMagicAdapter.getDeviceList().size() == 1 && getLayoutType() == 0) && this.mMagicAdapter.getDeviceList().size() >= 1)) && this.mAnimationLockList.size() <= 0 && !this.mIsLockOnLayout.get()) {
            if (getLayoutType() == 0) {
                this.mLayoutType = 1;
            } else {
                this.mLayoutType = 0;
            }
            animatorRefreshViews();
            notifyLayoutTypeChanged();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public MagicView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private void scrollToIndex(int i10, boolean z4) {
        if (this.mMagicAdapter.getDeviceList().size() >= 1 && this.mAnimationLockList.isEmpty() && !this.mIsLockOnLayout.get()) {
            if (i10 < 0) {
                i10 = 0;
            }
            if (i10 > getChildCount() - 1) {
                i10 = getChildCount() - 1;
            }
            Log.d(TAG, O.c(new StringBuilder("scrollIndex start: currentIndex = "), this.mCurrentIndex, i10, ", targetIndex = "), new Object[0]);
            if (this.mIsLandscape) {
                if (getLayoutType() == 0 && !this.mIsDoubleTaping && z4) {
                    this.mScroller.startScroll(getScrollX(), getScrollY(), -getScrollX(), (getHeight() * i10) - getScrollY());
                } else {
                    scrollTo(0, getHeight() * i10);
                }
            } else if (getLayoutType() == 0 && !this.mIsDoubleTaping && z4) {
                this.mScroller.startScroll(getScrollX(), getScrollY(), (getWidth() * (-i10)) - getScrollX(), -getScrollY());
            } else {
                scrollTo(getWidth() * (-i10), 0);
            }
            refreshCurrentItem(i10);
            postInvalidate();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    public static class LayoutParams extends ViewGroup.LayoutParams {

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f17293x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f17294y;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public LayoutParams(int i10, int i11, int i12, int i13) {
            super(i10, i11);
            this.f17293x = i12;
            this.f17294y = i13;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    public MagicView(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public MagicView(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.mAnimationLockList = Collections.synchronizedList(new ArrayList());
        this.mIsLockOnLayout = new AtomicBoolean(false);
        this.mLayoutTypeChangedListeners = new ArrayList();
        this.mIndexChangedListeners = new ArrayList();
        this.mRemoteStateListeners = new ArrayList();
        this.mLayoutType = 0;
        this.mResizeMode = 3;
        this.mAspectRatio = 1.0f;
        this.mCurrentIp = "";
        this.mGestureListener = new GestureDetector.SimpleOnGestureListener() { // from class: com.android.camera2.compat.theme.custom.mm.cinemaster.view.MagicView.7
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onDoubleTap(MotionEvent motionEvent) {
                String value;
                StreamTextureView streamTextureView;
                if (MagicView.this.mAnimationLockList.size() > 0 || MagicView.this.mIsLockOnLayout.get()) {
                    return true;
                }
                int rawX = (int) motionEvent.getRawX();
                int rawY = (int) motionEvent.getRawY();
                Iterator<Map.Entry<String, String>> it = MagicView.this.mMagicAdapter.getLabelMap().entrySet().iterator();
                int i12 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        value = null;
                        break;
                    }
                    value = it.next().getValue();
                    if (MagicView.this.mMagicAdapter.getPlayerMap().containsKey(value) && (streamTextureView = MagicView.this.mMagicAdapter.getPlayerMap().get(value)) != null) {
                        if (MagicView.this.isTouchPointInView(streamTextureView, rawX, rawY)) {
                            break;
                        }
                        i12++;
                    }
                }
                Log.d(MagicView.TAG, C0644w3.i("onDoubleTap: index = ", i12), new Object[0]);
                Log.d(MagicView.TAG, "onDoubleTap:    ip = " + value, new Object[0]);
                if (TextUtils.isEmpty(value)) {
                    return true;
                }
                MagicView.this.mIsDoubleTaping = true;
                if (MagicView.this.getLayoutType() == 0) {
                    MagicView.this.mCurrentIp = value;
                    MagicView.this.mCurrentIndex = i12;
                    MagicView.this.toggleShowMode();
                } else if (MagicView.this.getLayoutType() == 1) {
                    MagicView.this.mCurrentIp = value;
                    MagicView.this.mCurrentIndex = i12;
                    MagicView.this.onGridLayout();
                    if (MagicView.this.mIsLandscape) {
                        MagicView magicView = MagicView.this;
                        magicView.scrollTo(0, MagicView.this.getHeight() * magicView.mCurrentIndex);
                    } else {
                        MagicView magicView2 = MagicView.this;
                        magicView2.scrollTo(MagicView.this.getWidth() * (-magicView2.mCurrentIndex), 0);
                    }
                    MagicView.this.toggleShowMode();
                    MagicView.this.notifyPageIndexChanged();
                }
                MagicView.this.mIsDoubleTaping = false;
                i iVar = new i();
                iVar.f3746a = "key_multi_link_click";
                g gVar = new g();
                gVar.f3742a = new LinkedHashMap();
                gVar.b = new LinkedHashMap();
                gVar.e = new LinkedHashMap();
                iVar.b = gVar;
                iVar.a(new Nb.c("attr_compose_type", "double_click"));
                int size = MagicView.this.mMagicAdapter.getDeviceList().size();
                iVar.c(size != 0 ? size != 2 ? size != 3 ? size != 4 ? "full" : "quarter" : "trisection" : "bisect" : "none", "attr_compose_type");
                iVar.d();
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onDoubleTapEvent(MotionEvent motionEvent) {
                Log.d(MagicView.TAG, "onDoubleTapEvent: ", new Object[0]);
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onDown(MotionEvent motionEvent) {
                Log.d(MagicView.TAG, "onDown: ", new Object[0]);
                MagicView.this.mScroller.forceFinished(true);
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
                return false;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
                if (MagicView.this.getLayoutType() != 0) {
                    return true;
                }
                if (MagicView.this.mIsLandscape) {
                    MagicView magicView = MagicView.this;
                    magicView.scrollBy(magicView.getScrollX(), (int) f11);
                    return true;
                }
                MagicView magicView2 = MagicView.this;
                magicView2.scrollBy((int) f10, magicView2.getScrollY());
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                Log.d(MagicView.TAG, "onSingleTapConfirmed: ", new Object[0]);
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onSingleTapUp(MotionEvent motionEvent) {
                return false;
            }
        };
        init(context);
    }
}
