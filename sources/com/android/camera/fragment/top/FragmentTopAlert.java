package com.android.camera.fragment.top;

import A.C0569h2;
import A.C0574i2;
import A.C0598n1;
import A.C0628t2;
import A.C0635v;
import A.C0644w3;
import A.E0;
import A.H2;
import A.H3;
import A.K0;
import A.P1;
import A.RunnableC0556f;
import A.RunnableC0571i;
import A.RunnableC0648x2;
import A.RunnableC0650y;
import A.W1;
import A.b4;
import A3.B2;
import A3.C0;
import A3.C0693i0;
import A3.C0713o;
import A3.C0714o0;
import A3.C0727t;
import A3.C0728t0;
import A3.C0737w0;
import A3.C0740x0;
import A3.C0741x1;
import A3.F0;
import A3.H0;
import C3.p0;
import S3.g;
import V1.C1056g;
import V3.G0;
import V3.InterfaceC1064d;
import V3.InterfaceC1065d0;
import V3.InterfaceC1077j0;
import V3.InterfaceC1086o;
import V3.InterfaceC1088p;
import V3.R0;
import V3.d1;
import V3.e1;
import V3.i1;
import V3.j1;
import a4.InterfaceC1160a;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.LayoutTransition;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Range;
import android.view.LayoutInflater;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AlphaAnimation;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import b0.C1287a0;
import b0.C1300h;
import b0.C1311m0;
import b0.C1333y;
import b0.W0;
import com.airbnb.lottie.LottieAnimationView;
import com.android.camera.ActivityBase;
import com.android.camera.AudioMapMove;
import com.android.camera.Camera;
import com.android.camera.R;
import com.android.camera.VolumeControlPanel;
import com.android.camera.customization.BGTintTextView;
import com.android.camera.data.data.runing.ComponentRunningTiltValue;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.fragment.top.L;
import com.android.camera.fragment.videoprompter.b;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.android.camera.log.LogU;
import com.android.camera.module.LongExposureModule;
import com.android.camera.module.VideoModule;
import com.android.camera.ui.AdaptiveTextView;
import com.android.camera.ui.AudioZoomIndicator;
import com.android.camera.ui.B0;
import com.android.camera.ui.ColorImageView;
import com.android.camera.ui.FastmotionIndicatorView;
import com.android.camera.ui.HistogramView;
import com.android.camera.ui.StrokeAdaptiveTextView;
import com.android.camera.ui.ToggleSwitch;
import com.android.camera.ui.TopAlertCapsuleSwitchView;
import com.android.camera.ui.TopAlertSlideSwitchButton;
import com.android.camera.ui.m0;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.android.camera2.compat.theme.common.MiThemeOperationTopAlertInterface;
import com.android.camera2.compat.theme.custom.mm.top.TopAlertImp;
import com.android.camera2.compat.theme.custom.mm.top.TopBarUtils;
import com.android.camera2.compat.theme.custom.mm.top.topalert.RecordingTimeView;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.xiaomi.camera.base.ui.fragments.BaseFragmentV2;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.onetrack.util.ab;
import d0.C2188a;
import defpackage.C0491;
import f0.C2289B;
import f0.C2309k;
import f0.e0;
import f0.n0;
import f0.s0;
import f0.u0;
import f0.v0;
import g6.C2634a;
import io.reactivex.Completable;
import j4.C2792a;
import j6.C2802g;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.function.Function;
import lb.InterfaceC2898a;
import miuix.appcompat.app.AlertDialog;
import q2.InterfaceC3174b;
import r2.g;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentTopAlert extends BaseFragment implements View.OnClickListener, VolumeControlPanel.a, AudioMapMove.a {
    public static final long AUDIO_MAP_DELAY_TIME = 2000;
    public static final int FRAGMENT_INFO = 253;
    private static int sPendingRecordingTimeState;
    private int currentComputeMode;
    private BGTintTextView mAiAudioBGTip;
    private BGTintTextView mAiAudioSingleBGTip;
    private TextView mAiAudioTip;
    private BGTintTextView mAiEnhancedVideoTip;
    private ToggleSwitch mAiSceneSelectView;
    private AlertDialog mAlertDialog;
    private TextView mAlertMaxRecordingText;
    private ImageView mAlertRecordingInfinityDenominator;
    private Drawable mAlertRecordingInfinityDenominatorDrawable;
    private TextView mAlertRecordingText;
    private TextView mAlertRecordingTextDenominator;
    private TextView mAlertRecordingTextNumerator;
    private FrameLayout mAudioGraphContainer;
    private AudioMapMove mAudioMapMove;
    private AlphaAnimation mBlingAnimation;
    private BGTintTextView mCastVideoTip;
    private LayoutTransition mCustomStubTransition;
    private LayoutTransition mCustomToastTransition;
    private BGTintTextView mDualVideoTip;
    private ColorImageView mESPFeatureTip;
    private LinearLayout mEndGravityTipLayout;
    private FastmotionIndicatorView mFastmotionIndicatorView;
    private TextView mFastmotionProAlertRecordingText;
    private FastmotionIndicatorView mFastmotionProIndicatorView;
    private LinearLayout mFastmotionProTip;
    private TextView mFastmotionProTipSaveTime;
    private TextView mFastmotionProTipSpeedDesc;
    private TextView mFastmotionProTipTitle;
    private LinearLayout mFastmotionTip;
    private String mFastmotionTipContentDescription;
    private TextView mFastmotionTipDesc;
    private TextView mFastmotionTipTitle;
    private TextView mFriendModeTip;
    private LinearLayout mGraphContainer;
    private Handler mHandler;
    private HistogramView mHistogramView;
    private boolean mIsESPFeatureTipVisibleBeforeRecording;
    private boolean mIsMaskCoverVisibleBeforeRecording;
    private boolean mIsParamResetTipVisibleBeforeProVideoSimple;
    private boolean mIsParameterDescriptionVisibleBeforeRecording;
    private boolean mIsParameterResetVisibleBeforeRecording;
    private boolean mIsRTL;
    protected boolean mIsVideoRecording;
    private boolean mIsVideoUltraClearTipVisibleBeforeProVideoSimple;
    private int mLastEndGravityHeight;
    private int mLastEndGravityWidth;
    private FrameLayout mLightGraphContainer;
    private ImageView mLightGraphIndicator;
    private FrameLayout mLightGraphRootContainer;
    private TextView mLiveMasterMusiHintText;
    private View mLiveMasterMusicClose;
    private LinearLayout mLiveMasterMusicTipLayout;
    private TextView mLiveMusiHintText;
    private ImageView mLiveMusicClose;
    private LinearLayout mLiveMusicHintLayout;
    private RecordingTimeView mLlAlertRecordingTimeView;
    private TextView mLyingDirectHintText;
    private BGTintTextView mMacroModeTip;
    private ImageView mManualParameterDescriptionTip;
    private ImageView mManualParameterResetTip;
    private FrameLayout.LayoutParams mOriginalRecordingTimeTipLayoutParams;
    private BGTintTextView mPermanentTip;
    private BGTintTextView mProColourTip;
    private LottieAnimationView mProVideoRecordingSimpleView;
    private TextView mQvgaHintView;
    private TextView mRecommendModeSwitchTip;
    private TextView mRecommendTip;
    private Optional<L> mRecordTimeRotateManagerOpt;
    private FrameLayout mRootLayout;
    private boolean mShow;
    private TopAlertSlideSwitchButton mSlideSwitchButton;
    private TextView mSmartCompositionTip;
    private TopAlertCapsuleSwitchView mSoftlightAdjustView;
    private LinearLayout mStartGravityTipLayout;
    private BGTintTextView mSubtitleTip;
    private SurfaceTexture mSurfaceTexture;
    private FrameLayout mTagFullLayout;
    private TextureView mTextureView;
    private BGTintTextView mTimerBurstTip;
    private BGTintTextView mToastSwitchTip;
    private ImageView mToastTipFlash;
    private BGTintTextView mToastTipFlashScene;
    private LinearLayout mToastTopTipLayout;
    private TopAlertImp mTopAlerImp;
    private TextView mTopBarOperationalTip;
    private LinearLayout mTopTipLayout;
    private ViewGroup mTopTipSoftlightLayout;
    private B0 mVideoTagView;
    private TextView mVideoUltraClearTip;
    private LottieAnimationView mVolumeControlAnimationView;
    protected VolumeControlPanel mVolumeControlPanel;
    private float mVolumeControlValue;
    private StrokeAdaptiveTextView mZoomTip;
    private String mZoomTipContentDescription;
    private String mShortDurationToastTip = "unknow";
    private String mShortDurationDescriptionTip = "unknow";
    private String mShortDurationOperationalTip = "unknow";
    private boolean mIsAlertAnim = true;
    private int mTopHintTextResource = 0;
    private int mAlertImageType = -1;
    private StringBuilder mVideoTagStringBuilder = new StringBuilder();
    private AudioZoomIndicator mAudioZoomIndicator = null;
    private View mAudioZoomLayout = null;
    private ImageView mAudioZoomHorn = null;
    private Boolean mIsVideoCastIntent = null;
    private Runnable mAlertTopFlashHintHideRunnable = new RunnableC0571i(this, 12);
    public Runnable mRunnable = new p();
    public final Runnable mViewHideRunnable = new q();
    public final Runnable mZoomTipAnnounceRunnable = new r();
    public final Runnable mZoomTipToResetRunnable = new s();
    public final Runnable mFastmotionTipAnnounceRunnable = new t();
    public final Runnable mFastmotionTipToResetRunnable = new u();
    public final Runnable mMacroModeTipHideRunnable = new a();
    public final Runnable mDualVideoTipHideRunnable = new b();
    public final Runnable mTimerBurstRunnable = new d();
    public final Runnable mAiAudioBGTipHideRunnable = new e();
    private Runnable mAlertTopHintHideRunnable = new f();
    private Runnable mAlertMimojiTopTipHideRunnable = new g();
    private Runnable mAlertAiDetectTipHitRunable = new h();
    private Runnable mAlertModeSwitchRunable = new i();
    private Runnable mAlertRecommendDescRunable = new v();
    private x mTopBarOperationalTipRunnable = new x();
    private ViewTreeObserver.OnGlobalLayoutListener mOnGlobalLayoutListener = new j();
    private Runnable mShowSlideSwitchLayout = new l();

    public class a extends w {
        public a() {
            super();
        }

        @Override // com.android.camera.fragment.top.FragmentTopAlert.w
        public final void a() {
            FragmentTopAlert fragmentTopAlert = FragmentTopAlert.this;
            fragmentTopAlert.removeViewToToastLayout(fragmentTopAlert.getMacroModeTip());
        }
    }

    public class b extends w {
        public b() {
            super();
        }

        @Override // com.android.camera.fragment.top.FragmentTopAlert.w
        public final void a() {
            FragmentTopAlert fragmentTopAlert = FragmentTopAlert.this;
            fragmentTopAlert.removeViewToToastLayout(fragmentTopAlert.getDualVideoTip());
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            FragmentTopAlert fragmentTopAlert = FragmentTopAlert.this;
            fragmentTopAlert.removeViewToTipLayout(fragmentTopAlert.getRecommendTip());
        }
    }

    public class d extends w {
        public d() {
            super();
        }

        @Override // com.android.camera.fragment.top.FragmentTopAlert.w
        public final void a() {
            FragmentTopAlert fragmentTopAlert = FragmentTopAlert.this;
            fragmentTopAlert.removeViewToToastLayout(fragmentTopAlert.getTimerBurstTip());
        }
    }

    public class e extends w {
        public e() {
            super();
        }

        @Override // com.android.camera.fragment.top.FragmentTopAlert.w
        @JacocoIgnore(ignore = false, key = "isSupportAiAudioNew", type = 0)
        public final void a() {
            FragmentTopAlert fragmentTopAlert = FragmentTopAlert.this;
            fragmentTopAlert.removeViewToToastLayout(fragmentTopAlert.getAiAudioBGTip());
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            FragmentTopAlert fragmentTopAlert = FragmentTopAlert.this;
            fragmentTopAlert.removeViewToToastLayout(fragmentTopAlert.getPermanentTip());
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            FragmentTopAlert fragmentTopAlert = FragmentTopAlert.this;
            fragmentTopAlert.removeViewToTipLayout(fragmentTopAlert.getToastSwitchTip());
        }
    }

    public class h extends w {
        public h() {
            super();
        }

        @Override // com.android.camera.fragment.top.FragmentTopAlert.w
        public final void a() {
            FragmentTopAlert fragmentTopAlert = FragmentTopAlert.this;
            if (fragmentTopAlert.isAdded()) {
                fragmentTopAlert.removeViewToTipLayout(fragmentTopAlert.getRecommendTip());
            }
        }
    }

    public class i extends w {
        public i() {
            super();
        }

        @Override // com.android.camera.fragment.top.FragmentTopAlert.w
        public final void a() {
            FragmentTopAlert fragmentTopAlert = FragmentTopAlert.this;
            fragmentTopAlert.removeViewToTipLayout(fragmentTopAlert.getRecommendModeSwitchTip());
        }
    }

    public class j implements ViewTreeObserver.OnGlobalLayoutListener {
        public j() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            FragmentTopAlert fragmentTopAlert = FragmentTopAlert.this;
            fragmentTopAlert.mEndGravityTipLayout.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            if (fragmentTopAlert.isAdded()) {
                fragmentTopAlert.initEndGravityTipLayout();
                fragmentTopAlert.updateProParameterGraphMargin();
            }
        }
    }

    public class k implements TextureView.SurfaceTextureListener {
        public k() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
            FragmentTopAlert fragmentTopAlert = FragmentTopAlert.this;
            fragmentTopAlert.mSurfaceTexture = surfaceTexture;
            fragmentTopAlert.mSurfaceTexture.setDefaultBufferSize(i10, i11);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            return false;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
            FragmentTopAlert fragmentTopAlert = FragmentTopAlert.this;
            if (fragmentTopAlert.mSurfaceTexture == null) {
                fragmentTopAlert.mSurfaceTexture = surfaceTexture;
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            FragmentTopAlert fragmentTopAlert = FragmentTopAlert.this;
            if (fragmentTopAlert.mSurfaceTexture == null) {
                fragmentTopAlert.mSurfaceTexture = surfaceTexture;
            }
        }
    }

    public class l extends w {
        public l() {
            super();
        }

        @Override // com.android.camera.fragment.top.FragmentTopAlert.w
        public final void a() {
            int dimensionPixelOffset = FragmentTopAlert.this.getResources().getDimensionPixelOffset(R.dimen.dku);
            if (FragmentTopAlert.this.getSlideSwitchButton() != null) {
                MiThemeOperationTopAlertInterface.TopAlertUiData topAlertUiData = MiThemeCompat.getImpl().getOperationTopAlert().getTopAlertUiData(FragmentTopAlert.this.getContext(), ((BaseFragment) FragmentTopAlert.this).mCurrentMode);
                FragmentTopAlert.this.mSlideSwitchButton.setIndicatorColor(topAlertUiData.childBackgroundColor);
                FragmentTopAlert.this.mSlideSwitchButton.setBackgroundColor(com.android.camera.data.data.j.T() ? Y.d.f10231c.a(R.color.beauty_mode_bg_color_square, true) : Y.d.f10231c.a(R.color.vector_picker_cv, true));
                FragmentTopAlert.this.mSlideSwitchButton.setSelectColor(topAlertUiData.childSelectColor);
                Paint backgroundPaint = FragmentTopAlert.this.mSlideSwitchButton.getBackgroundPaint();
                if (((BaseFragment) FragmentTopAlert.this).mCurrentMode == 205 || ((BaseFragment) FragmentTopAlert.this).mCurrentMode == 163 || ((BaseFragment) FragmentTopAlert.this).mCurrentMode == 184 || ((BaseFragment) FragmentTopAlert.this).mCurrentMode == 203 || ((BaseFragment) FragmentTopAlert.this).mCurrentMode == 186) {
                    backgroundPaint.setStyle(topAlertUiData.parentPaintStyle);
                    FragmentTopAlert.this.mSlideSwitchButton.setBackgroundColor(topAlertUiData.parentBackgroundColor);
                    dimensionPixelOffset = topAlertUiData.parentHeight;
                } else {
                    FragmentTopAlert.this.mSlideSwitchButton.getBackgroundPaint().setAlpha(51);
                    backgroundPaint.setStyle(Paint.Style.STROKE);
                    backgroundPaint.setStrokeWidth(5.0f);
                }
                FragmentTopAlert.this.mSlideSwitchButton.setNormalColor(Y.d.f10231c.a(R.color.top_alert_slide_switch_normal_color, true));
            }
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, dimensionPixelOffset);
            int childCount = FragmentTopAlert.this.mTopTipLayout.getChildCount();
            int i10 = -1;
            for (int i11 = 0; i11 < childCount; i11++) {
                int id2 = FragmentTopAlert.this.mTopTipLayout.getChildAt(i11).getId();
                if (id2 == R.id.zoom_top_tip_text || id2 == R.id.permanent_top_tip_text) {
                    i10 = i11;
                }
            }
            FragmentTopAlert fragmentTopAlert = FragmentTopAlert.this;
            fragmentTopAlert.addViewToTipLayout(fragmentTopAlert.getSlideSwitchButton(), true, 300, 0, layoutParams, i10);
            TopAlertSlideSwitchButton slideSwitchButton = FragmentTopAlert.this.getSlideSwitchButton();
            if (slideSwitchButton.getChildAt(slideSwitchButton.f16692h) instanceof TextView) {
                slideSwitchButton.postDelayed(new RunnableC0571i(slideSwitchButton, 20), 200L);
            }
        }
    }

    public class m implements InterfaceC3174b {
        public m() {
        }

        @Override // q2.InterfaceC3174b
        public final void b(int i10, String str) {
            LogK.i(((BaseFragmentV2) FragmentTopAlert.this).TAG, "onSlideSwitch: " + i10 + " | " + str);
            V3.B bA = V3.B.a();
            if (bA != null) {
                bA.B1(i10, str);
            }
        }

        @Override // q2.InterfaceC3174b
        public final boolean s() {
            return !Z3.a.b();
        }
    }

    public class n extends AnimatorListenerAdapter {
        public n() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        @JacocoForceIgnore
        public final void onAnimationCancel(Animator animator) {
            LinearLayout toastTopTipLayout = FragmentTopAlert.this.getToastTopTipLayout();
            if (toastTopTipLayout == null || toastTopTipLayout.getChildCount() > 0) {
                return;
            }
            toastTopTipLayout.setVisibility(8);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            LinearLayout toastTopTipLayout = FragmentTopAlert.this.getToastTopTipLayout();
            if (toastTopTipLayout == null || toastTopTipLayout.getChildCount() > 0) {
                return;
            }
            toastTopTipLayout.setVisibility(8);
        }
    }

    public class o extends View.AccessibilityDelegate {
        @Override // android.view.View.AccessibilityDelegate
        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            accessibilityNodeInfo.setClassName(TextView.class.getName());
        }
    }

    public class p implements Runnable {
        public p() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            FragmentTopAlert fragmentTopAlert = FragmentTopAlert.this;
            AudioMapMove audioMapMove = fragmentTopAlert.getAudioMapMove();
            if (audioMapMove == null || audioMapMove.getVisibility() != 8) {
                return;
            }
            audioMapMove.setVisibility(0);
            fragmentTopAlert.mVolumeControlAnimationView.setVisibility(8);
            VolumeControlPanel volumeControlPanel = fragmentTopAlert.getVolumeControlPanel();
            if (volumeControlPanel != null) {
                volumeControlPanel.setVisibility(8);
            }
        }
    }

    public class q extends w {
        public q() {
            super();
        }

        @Override // com.android.camera.fragment.top.FragmentTopAlert.w
        public final void a() {
            FragmentTopAlert fragmentTopAlert = FragmentTopAlert.this;
            fragmentTopAlert.mShortDurationToastTip = "unknow";
            fragmentTopAlert.removeViewToToastLayout(fragmentTopAlert.getToastSwitchTip());
        }
    }

    public class r extends w {
        public r() {
            super();
        }

        @Override // com.android.camera.fragment.top.FragmentTopAlert.w
        public final void a() {
            if (C0628t2.f402f.d) {
                FragmentTopAlert fragmentTopAlert = FragmentTopAlert.this;
                if (!fragmentTopAlert.isAdded() || fragmentTopAlert.getZoomTip() == null || TextUtils.isEmpty(fragmentTopAlert.mZoomTipContentDescription)) {
                    return;
                }
                fragmentTopAlert.getZoomTip().announceForAccessibility(fragmentTopAlert.mZoomTipContentDescription);
            }
        }
    }

    public class s extends w {
        public s() {
            super();
        }

        @Override // com.android.camera.fragment.top.FragmentTopAlert.w
        public final void a() {
            FragmentTopAlert fragmentTopAlert = FragmentTopAlert.this;
            fragmentTopAlert.alertZoom(true);
            fragmentTopAlert.alertAudioZoomIndicator(true);
        }
    }

    public class t extends w {
        public t() {
            super();
        }

        @Override // com.android.camera.fragment.top.FragmentTopAlert.w
        public final void a() {
            if (C0628t2.f402f.d) {
                FragmentTopAlert fragmentTopAlert = FragmentTopAlert.this;
                if (!fragmentTopAlert.isAdded() || fragmentTopAlert.getFastmotionTip() == null || TextUtils.isEmpty(fragmentTopAlert.mFastmotionTipContentDescription)) {
                    return;
                }
                fragmentTopAlert.getFastmotionTip().announceForAccessibility(fragmentTopAlert.mFastmotionTipContentDescription);
            }
        }
    }

    public class u extends w {
        public u() {
            super();
        }

        @Override // com.android.camera.fragment.top.FragmentTopAlert.w
        public final void a() {
            FragmentTopAlert fragmentTopAlert = FragmentTopAlert.this;
            fragmentTopAlert.removeViewToTipLayout(fragmentTopAlert.getFastmotionTip());
            fragmentTopAlert.removeViewToTipLayout(fragmentTopAlert.getFastmotionProTip());
            if (fragmentTopAlert.mShow) {
                fragmentTopAlert.alertZoom(true);
            }
        }
    }

    public class v extends w {
        public v() {
            super();
        }

        @Override // com.android.camera.fragment.top.FragmentTopAlert.w
        public final void a() {
            FragmentTopAlert fragmentTopAlert = FragmentTopAlert.this;
            fragmentTopAlert.mShortDurationDescriptionTip = "unknow";
            fragmentTopAlert.removeViewToTipLayout(fragmentTopAlert.getRecommendTip());
            g.a.f8386a.d(d1.class).ifPresent(new Y1.d(9));
        }
    }

    public abstract class w implements Runnable {
        public w() {
        }

        public abstract void a();

        @Override // java.lang.Runnable
        public final void run() {
            if (FragmentTopAlert.this.isAdded()) {
                a();
            }
        }
    }

    public class x extends w {
        public x() {
            super();
        }

        @Override // com.android.camera.fragment.top.FragmentTopAlert.w
        public final void a() {
            FragmentTopAlert fragmentTopAlert = FragmentTopAlert.this;
            fragmentTopAlert.mShortDurationOperationalTip = "unknow";
            fragmentTopAlert.removeViewToTipLayout(fragmentTopAlert.getTopBarOperationalTip());
        }
    }

    private void addTextViewShadowStyle(View view) {
        if ((view instanceof BGTintTextView) || !(view instanceof TextView)) {
            return;
        }
        TextView textView = (TextView) view;
        textView.setTextAppearance(R.style.h_w);
        C2634a.g(textView);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private void addViewToToastLayout(View view) {
        addViewToToastLayout(view, true, -1);
    }

    private int alertTintColor() {
        return getUiStyle(this.mCurrentMode) == 4 ? Y.d.f10231c.a(R.color.toast_top_tip_1_1_bg_color, true) : Y.d.f10231c.a(R.color.toast_top_tip_bg_color, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void alertZoom(boolean z4) {
        int i10 = 0;
        Optional<U> map = InterfaceC1160a.impl().map(new C0(11));
        Boolean bool = Boolean.FALSE;
        boolean zBooleanValue = ((Boolean) map.orElse(bool)).booleanValue();
        if (!((Boolean) a4.d.impl().map(new C0(6)).orElse(bool)).booleanValue() && !zBooleanValue) {
            boolean z7 = C3593b.f29847h;
            C3593b c3593b = C3593b.C0436b.f29857a;
            if (!c3593b.G0() || !((Boolean) InterfaceC2898a.impl().map(new H0(9)).orElse(bool)).booleanValue()) {
                int i11 = this.mCurrentMode;
                if (204 != i11 && 188 != i11 && 171 != i11 && 183 != i11 && 190 != i11 && 225 != i11 && 229 != i11 && 224 != i11 && 163 != i11 && 180 != i11 && 167 != i11 && 162 != i11 && 169 != i11 && 172 != i11 && 186 != i11 && 173 != i11) {
                    if (227 == i11) {
                        c3593b.A();
                    } else if (175 == i11) {
                        C0491 c0491 = c3593b.e;
                        if (!c0491.e4() && !c0491.d4()) {
                            if (!((e0) Z.a.i().v(e0.class)).k()) {
                                String zoomRatioTipText = getZoomRatioTipText(com.android.camera.data.data.h.A0(this.mCurrentMode), com.android.camera.data.data.h.J(this.mCurrentMode), this.mCurrentMode);
                                if (zoomRatioTipText == null || TextUtils.isEmpty(zoomRatioTipText)) {
                                    removeViewToTipLayout(getZoomTip());
                                    return;
                                }
                                getZoomTip().setText(zoomRatioTipText);
                                if (z4) {
                                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(getResources().getDimensionPixelSize(R.dimen.dn0), getResources().getDimensionPixelSize(R.dimen.dmz));
                                    valueAnimatorOfFloat.addUpdateListener(new C1523j(this, i10));
                                    valueAnimatorOfFloat.setDuration(300L).start();
                                } else {
                                    getZoomTip().setTextSize(0, getResources().getDimensionPixelSize(R.dimen.dmz));
                                }
                                if (this.mTopTipLayout.indexOfChild(getZoomTip()) == -1 || getZoomTip().getVisibility() != 0) {
                                    addViewToTipLayout(getZoomTip());
                                    return;
                                }
                                return;
                            }
                        }
                    }
                }
                removeViewToTipLayout(getZoomTip());
                return;
            }
        }
        removeViewToTipLayout(getZoomTip());
        if (getZoomTip() != null) {
            getZoomTip().setText("");
        }
    }

    private int alterTextColor() {
        return Y.d.f10231c.a(R.color.toast_top_tip_color, true);
    }

    private void checkDependingVisible() {
        if (this.mLightGraphRootContainer.getVisibility() != 0 && this.mAudioGraphContainer.getVisibility() == 0) {
            this.mLightGraphRootContainer.setVisibility(8);
        }
        if (this.mLightGraphRootContainer.getVisibility() == 0 && this.mAudioGraphContainer.getVisibility() != 0) {
            this.mAudioGraphContainer.setVisibility(8);
        }
        if (this.mLightGraphRootContainer.getVisibility() == 0 || this.mAudioGraphContainer.getVisibility() == 0) {
            return;
        }
        this.mAudioGraphContainer.setVisibility(8);
        this.mLightGraphRootContainer.setVisibility(8);
    }

    private void clearHandlerCallbacks() {
        this.mHandler.removeCallbacks(this.mAlertRecommendDescRunable);
    }

    @JacocoIgnore(ignore = false, key = "isSupportFrontSoftLightAdjust", type = 2)
    private void clearSoftLightSwitch() {
        ArrayList arrayList = new ArrayList();
        int childCount = this.mTopTipSoftlightLayout.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = this.mTopTipSoftlightLayout.getChildAt(i10);
            if (i10 != 0) {
                arrayList.add(childAt);
            } else {
                this.mTopTipSoftlightLayout.removeAllViews();
                S3.j.impl().ifPresent(new V1.x(13));
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.mTopTipSoftlightLayout.removeView((View) it.next());
        }
        this.mTopTipSoftlightLayout.setVisibility(8);
        this.mStartGravityTipLayout.setVisibility(0);
        this.mEndGravityTipLayout.setVisibility(0);
    }

    private void closeLiveMasterMusic() {
        com.android.camera.data.data.s.e(0L, null, null);
        g.a.f8386a.d(InterfaceC1077j0.class).ifPresent(new com.android.camera.features.mode.capture.j(4));
        alertMasterMusicTip(0, false);
    }

    private void closeLiveMusic() {
        if (Z3.a.j()) {
            return;
        }
        removeViewToTipLayout(getLiveMusicHintLayout());
        g.a.f8386a.d(InterfaceC1077j0.class).ifPresent(new com.android.camera.features.mode.capture.f(3));
        InterfaceC1086o interfaceC1086oA = InterfaceC1086o.a();
        if (interfaceC1086oA != null) {
            interfaceC1086oA.Bc();
        }
    }

    private LayoutTransition customStubViewTransition(int i10, int i11) {
        if (this.mCustomStubTransition == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat((Object) null, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat.setInterpolator(new Ui.v());
            LayoutTransition layoutTransition = new LayoutTransition();
            layoutTransition.setStartDelay(2, 0L);
            layoutTransition.setDuration(2, 300L);
            layoutTransition.setAnimator(2, objectAnimatorOfFloat);
            layoutTransition.setAnimator(3, null);
            layoutTransition.setAnimator(1, null);
            this.mCustomStubTransition = layoutTransition;
        }
        return this.mCustomStubTransition;
    }

    private LayoutTransition customToastLayoutTransition() {
        if (this.mCustomToastTransition == null) {
            n nVar = new n();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat((Object) null, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat.setInterpolator(new Ui.v());
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat((Object) null, "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat2.setInterpolator(new Ui.v());
            objectAnimatorOfFloat2.addListener(nVar);
            LayoutTransition layoutTransition = new LayoutTransition();
            this.mCustomToastTransition = layoutTransition;
            layoutTransition.setStartDelay(2, 0L);
            this.mCustomToastTransition.setDuration(2, 300L);
            this.mCustomToastTransition.setAnimator(2, objectAnimatorOfFloat);
            this.mCustomToastTransition.setStartDelay(3, 0L);
            this.mCustomToastTransition.setDuration(3, 0L);
            this.mCustomToastTransition.setAnimator(3, objectAnimatorOfFloat2);
        }
        return this.mCustomToastTransition;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @JacocoIgnore(ignore = false, key = "isSupportAiAudioNew", type = 0)
    public BGTintTextView getAiAudioBGTip() {
        if (this.mAiAudioBGTip == null) {
            this.mAiAudioBGTip = initAiAudioBGTip();
        }
        return this.mAiAudioBGTip;
    }

    @JacocoIgnore(ignore = false, key = "isSupportAiAudioNew", type = 0)
    private BGTintTextView getAiAudioSingleBGTip() {
        if (this.mAiAudioSingleBGTip == null) {
            this.mAiAudioSingleBGTip = initAiAudioSingleBGTip();
        }
        return this.mAiAudioSingleBGTip;
    }

    private BGTintTextView getAiEnhancedVideoTip() {
        if (this.mAiEnhancedVideoTip == null) {
            this.mAiEnhancedVideoTip = initAiEnhancedVideoTip();
        }
        return this.mAiEnhancedVideoTip;
    }

    private ToggleSwitch getAiSceneSelectView() {
        if (this.mAiSceneSelectView == null) {
            this.mAiSceneSelectView = initTopTipToggleSwitch();
        }
        return this.mAiSceneSelectView;
    }

    private int getAlertStartGravityTipLayoutTopMargin() {
        return getResources().getDimensionPixelSize(R.dimen.cc5) + C3290b.G();
    }

    private int getAlertTopMargin() {
        return C3290b.D(getContext());
    }

    @JacocoForceIgnore
    private int getAlertTopMarginSupportDocument() {
        return getResources().getDimensionPixelSize(R.dimen.dpz) + C3290b.p(0).top;
    }

    private ImageView getAudioZoomHorn() {
        if (this.mAudioZoomHorn == null) {
            ImageView imageView = (ImageView) getAudioZoomLayout().findViewById(R.id.audio_zoom_horn);
            this.mAudioZoomHorn = imageView;
            imageView.setColorFilter(com.android.camera.data.data.o.x());
        }
        return this.mAudioZoomHorn;
    }

    private View getAudioZoomLayout() {
        if (this.mAudioZoomLayout == null) {
            this.mAudioZoomLayout = (LinearLayout) A.S.d(this, R.layout.e75, null);
        }
        return this.mAudioZoomLayout;
    }

    private BGTintTextView getCastVideoTip() {
        if (this.mCastVideoTip == null) {
            this.mCastVideoTip = initCastVideoTip();
        }
        return this.mCastVideoTip;
    }

    public static Drawable getDividerDrawable(Context context) {
        boolean z4 = C3593b.f29847h;
        return C3593b.C0436b.f29857a.l0() ? context.getResources().getDrawable(R.drawable.dpz) : context.getResources().getDrawable(R.drawable.dpy);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public BGTintTextView getDualVideoTip() {
        if (this.mDualVideoTip == null) {
            this.mDualVideoTip = initDualVideoTip();
        }
        return this.mDualVideoTip;
    }

    private ColorImageView getESPFeatureTip() {
        if (this.mESPFeatureTip == null && getView() != null) {
            ColorImageView colorImageView = (ColorImageView) getView().findViewById(R.id.esp_feature_tip);
            this.mESPFeatureTip = colorImageView;
            colorImageView.setImageResource(R.drawable.ic_config_esp_display_cv);
            this.mESPFeatureTip.setBackgroundResource(R.drawable.ic_config_esp_display_shadow_cv_bg);
            this.mESPFeatureTip.setOnClickListener(this);
            if (this.mCurrentMode != 164) {
                this.mESPFeatureTip.setRotation(getDegree());
            }
            M.i.n(this.mESPFeatureTip);
        }
        return this.mESPFeatureTip;
    }

    private Drawable getEndGravityTipDividerDrawable() {
        return getResources().getDrawable(R.drawable.dpr);
    }

    private FastmotionIndicatorView getFastmotionProIndicatorView() {
        if (this.mFastmotionProIndicatorView == null) {
            this.mFastmotionProIndicatorView = (FastmotionIndicatorView) getFastmotionProTip().findViewById(R.id.fastmotion_pro_top_tip_layout_indicator);
        }
        return this.mFastmotionProIndicatorView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public LinearLayout getFastmotionProTip() {
        if (this.mFastmotionProTip == null) {
            this.mFastmotionProTip = (LinearLayout) A.S.d(this, R.layout.e9d, null);
        }
        return this.mFastmotionProTip;
    }

    private TextView getFastmotionProTipSaveTime() {
        if (this.mFastmotionProTipSaveTime == null) {
            this.mFastmotionProTipSaveTime = (TextView) getFastmotionProTip().findViewById(R.id.fastmotion_pro_top_tip_layout_save_time);
        }
        return this.mFastmotionProTipSaveTime;
    }

    private TextView getFastmotionProTipSpeedDesc() {
        if (this.mFastmotionProTipSpeedDesc == null) {
            this.mFastmotionProTipSpeedDesc = (TextView) getFastmotionProTip().findViewById(R.id.fastmotion_pro_top_tip_layout_speed_desc);
        }
        return this.mFastmotionProTipSpeedDesc;
    }

    private TextView getFastmotionProTipTitle() {
        if (this.mFastmotionProTipTitle == null) {
            this.mFastmotionProTipTitle = (TextView) getFastmotionProTip().findViewById(R.id.fastmotion_pro_top_tip_layout_title);
        }
        return this.mFastmotionProTipTitle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public LinearLayout getFastmotionTip() {
        if (this.mFastmotionTip == null) {
            this.mFastmotionTip = (LinearLayout) A.S.d(this, R.layout.e9e, null);
        }
        return this.mFastmotionTip;
    }

    private TextView getFastmotionTipDesc() {
        if (this.mFastmotionTipDesc == null) {
            this.mFastmotionTipDesc = (TextView) getFastmotionTip().findViewById(R.id.fastmotion_top_tip_layout_desc);
            C2634a.i(this.mFastmotionTipDesc, Typeface.create("mipro-medium", 0), LongExposureModule.NEXT_UPDATE_DELAY);
        }
        return this.mFastmotionTipDesc;
    }

    private TextView getFastmotionTipTitle() {
        LinearLayout fastmotionTip = getFastmotionTip();
        if (this.mFastmotionTipTitle == null && fastmotionTip != null) {
            fastmotionTip.findViewById(R.id.fastmotion_top_tip_layout_title);
            C2634a.i(this.mFastmotionTipTitle, Typeface.create("mipro-regular", 0), LongExposureModule.NEXT_UPDATE_DELAY);
        }
        return this.mFastmotionTipTitle;
    }

    private TextView getFriendModeTip() {
        if (this.mFriendModeTip == null) {
            this.mFriendModeTip = initRecommendTipText();
        }
        return this.mFriendModeTip;
    }

    private int getHeightGapMargin() {
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.dqj);
        int height = this.mLightGraphContainer.getVisibility() == 0 ? (this.mLightGraphContainer.getHeight() - dimensionPixelSize) / 2 : 0;
        if (this.mAudioGraphContainer.getVisibility() == 0) {
            height = (this.mAudioGraphContainer.getHeight() - dimensionPixelSize) / 2;
        }
        return height <= 0 ? getResources().getDimensionPixelSize(R.dimen.dmt) : height;
    }

    private HistogramView getHistogramView() {
        if (this.mHistogramView == null && getView() != null) {
            HistogramView histogramView = (HistogramView) getView().findViewById(R.id.rgb_histogram);
            this.mHistogramView = histogramView;
            histogramView.setRoundRadius(getResources().getDimension(R.dimen.dmv));
            this.mHistogramView.setOnClickListener(this);
            MiThemeCompat.getImpl().getOperationHistogram().initThemeCompat(this.mHistogramView);
        }
        return this.mHistogramView;
    }

    private LinearLayout getLiveMasterMusicHintLayout() {
        if (this.mLiveMasterMusicTipLayout == null) {
            LinearLayout linearLayoutInitMasterMusicTipText = initMasterMusicTipText();
            this.mLiveMasterMusicTipLayout = linearLayoutInitMasterMusicTipText;
            this.mLiveMasterMusiHintText = (TextView) linearLayoutInitMasterMusicTipText.findViewById(R.id.live_music_title_hint);
            this.mLiveMasterMusicClose = this.mLiveMasterMusicTipLayout.findViewById(R.id.live_music_close);
            M.i.n(this.mLiveMasterMusicTipLayout);
            this.mLiveMasterMusiHintText.setOnClickListener(new H1.g(this, 3));
            this.mLiveMasterMusicClose.setOnClickListener(new Dh.d(this, 6));
        }
        return this.mLiveMasterMusicTipLayout;
    }

    private LinearLayout getLiveMusicHintLayout() {
        if (this.mLiveMusicHintLayout == null) {
            LinearLayout linearLayoutInitMusicTipText = initMusicTipText();
            this.mLiveMusicHintLayout = linearLayoutInitMusicTipText;
            this.mLiveMusiHintText = (TextView) linearLayoutInitMusicTipText.findViewById(R.id.live_music_title_hint);
            this.mLiveMusicClose = (ImageView) this.mLiveMusicHintLayout.findViewById(R.id.live_music_close);
            M.i.n(this.mLiveMusicHintLayout);
            this.mLiveMusicHintLayout.setOnClickListener(new ViewOnClickListenerC1516c(this, 0));
        }
        return this.mLiveMusicHintLayout;
    }

    private TextView getLyingDirectHintText() {
        if (this.mLyingDirectHintText == null) {
            this.mLyingDirectHintText = initHorizonDirectTipText();
        }
        return this.mLyingDirectHintText;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public BGTintTextView getMacroModeTip() {
        if (this.mMacroModeTip == null) {
            this.mMacroModeTip = initMacroModeTip();
        }
        return this.mMacroModeTip;
    }

    private ImageView getManualParameterDescriptionTip() {
        if (this.mManualParameterDescriptionTip == null && getView() != null) {
            ImageView imageView = (ImageView) getView().findViewById(R.id.manually_parameter_description_tip);
            this.mManualParameterDescriptionTip = imageView;
            imageView.setOnClickListener(this);
            this.mManualParameterDescriptionTip.setImageResource(R.drawable.ic_parameter_description_entrance_normal_mm);
            if (this.mCurrentMode != 164) {
                this.mManualParameterDescriptionTip.setRotation(getDegree());
            }
            M.i.n(this.mManualParameterDescriptionTip);
        }
        return this.mManualParameterDescriptionTip;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public BGTintTextView getPermanentTip() {
        if (this.mPermanentTip == null) {
            this.mPermanentTip = initPermanentTip();
        }
        return this.mPermanentTip;
    }

    private BGTintTextView getProColourTip() {
        if (this.mProColourTip == null) {
            this.mProColourTip = initProColourTip();
        }
        return this.mProColourTip;
    }

    private LottieAnimationView getProVideoRecordingSimpleView() {
        if (this.mProVideoRecordingSimpleView == null && getView() != null) {
            LottieAnimationView lottieAnimationView = (LottieAnimationView) getView().findViewById(R.id.pro_video_recording_simple_view);
            this.mProVideoRecordingSimpleView = lottieAnimationView;
            lottieAnimationView.setFocusable(false);
            this.mProVideoRecordingSimpleView.setBackgroundResource(0);
            this.mProVideoRecordingSimpleView.setImageResource(c4.i.f11670a.l());
            M.i.n(this.mProVideoRecordingSimpleView);
            this.mProVideoRecordingSimpleView.setOnClickListener(new N2.b(this, 2));
        }
        return this.mProVideoRecordingSimpleView;
    }

    @JacocoIgnore(ignore = false, key = "isSupportQVGA", type = 0)
    private TextView getQvgaHintView() {
        if (this.mQvgaHintView == null) {
            this.mQvgaHintView = initRecommendTipText();
        }
        return this.mQvgaHintView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public TextView getRecommendModeSwitchTip() {
        if (this.mRecommendModeSwitchTip == null) {
            TextView textViewInitRecommendTipText = initRecommendTipText();
            this.mRecommendModeSwitchTip = textViewInitRecommendTipText;
            textViewInitRecommendTipText.setTag(3);
        }
        return this.mRecommendModeSwitchTip;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public TextView getRecommendTip() {
        if (this.mRecommendTip == null) {
            this.mRecommendTip = initRecommendTipText();
        }
        return this.mRecommendTip;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public TopAlertSlideSwitchButton getSlideSwitchButton() {
        if (this.mSlideSwitchButton == null) {
            this.mSlideSwitchButton = initTopSlideSwitchButton();
        }
        return this.mSlideSwitchButton;
    }

    private TextView getSmartCompositionTip() {
        if (this.mSmartCompositionTip == null) {
            this.mSmartCompositionTip = initSmartCompositionTipTextView();
        }
        return this.mSmartCompositionTip;
    }

    private BGTintTextView getSubtitleTip() {
        if (this.mSubtitleTip == null) {
            this.mSubtitleTip = initSubtitleTip();
        }
        return this.mSubtitleTip;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public BGTintTextView getTimerBurstTip() {
        if (this.mTimerBurstTip == null) {
            this.mTimerBurstTip = initTimerBurstTip();
        }
        return this.mTimerBurstTip;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public BGTintTextView getToastSwitchTip() {
        if (this.mToastSwitchTip == null) {
            this.mToastSwitchTip = initToastTopTipText();
        }
        return this.mToastSwitchTip;
    }

    private ImageView getToastTipFlash() {
        if (this.mToastTipFlash == null) {
            this.mToastTipFlash = initToastTopTipImage();
        }
        return this.mToastTipFlash;
    }

    private BGTintTextView getToastTopTipText() {
        if (this.mToastTipFlashScene == null) {
            this.mToastTipFlashScene = initToastTopTipText();
        }
        return this.mToastTipFlashScene;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public TextView getTopBarOperationalTip() {
        if (this.mTopBarOperationalTip == null) {
            this.mTopBarOperationalTip = initRecommendTipText();
        }
        return this.mTopBarOperationalTip;
    }

    private int getWidthGapMargin() {
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.dms);
        int width = this.mLightGraphRootContainer.getVisibility() == 0 ? this.mLightGraphRootContainer.getWidth() + dimensionPixelSize : 0;
        if (this.mAudioGraphContainer.getVisibility() == 0) {
            width = this.mAudioGraphContainer.getWidth() + dimensionPixelSize;
        }
        return width <= 0 ? C3290b.U() ? (C1056g.a(getContext(), 4, C3294f.f28108n).width - getResources().getDimensionPixelSize(R.dimen.dqk)) / 2 : C3290b.P() ? dimensionPixelSize : width : dimensionPixelSize + width;
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x00da, code lost:
    
        if (((java.lang.Float) Wb.g.f9890c.getLower()).floatValue() == 1.0f) goto L66;
     */
    @JacocoForceIgnore
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String getZoomRatioTipText(boolean z4, float f10, int i10) {
        float fZ = Ag.a.z(f10);
        int i11 = F3.f.T().f2680a.f2662a;
        if (fZ == 1.0f) {
            if (i11 == F3.f.T().x() || i11 == F3.f.T().F() || i11 == F3.f.T().l() || i11 == F3.f.T().w() || i11 == F3.f.T().m() || i11 == F3.f.T().f()) {
                return null;
            }
            if (i11 == F3.f.T().h() && C3593b.C0436b.f29857a.e.R6()) {
                return null;
            }
            C3593b c3593b = C3593b.C0436b.f29857a;
            if (c3593b.M1() && i11 == F3.f.T().d()) {
                return null;
            }
            if (((C3593b.f29850k == 2 || (!C3593b.u() && !com.android.camera.data.data.m.m())) && i11 == F3.f.T().A()) || i10 == 167 || i10 == 180 || i10 == 164 || i10 == 166 || i10 == 175 || i10 == 179 || i10 == 219) {
                return null;
            }
            c3593b.e.getClass();
            if (i11 == F3.f.T().A()) {
                if (z4) {
                }
            }
        }
        if (fZ == Wb.g.f9889a) {
            C3593b.C0436b.f29857a.getClass();
            if ((C3593b.u() && i11 == F3.f.T().A()) || i11 == F3.f.T().x()) {
                return null;
            }
        }
        if (i11 == F3.f.T().j() && fZ <= Wb.g.d()) {
            return null;
        }
        if (i11 == F3.f.T().s() && fZ <= Wb.g.e()) {
            return null;
        }
        return fZ + "x";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public StrokeAdaptiveTextView getZoomTip() {
        if (this.mZoomTip == null) {
            this.mZoomTip = initZoomTipText();
        }
        C2634a.d(this.mZoomTip, MiThemeCompat.getImpl().getOperationCommon().getCustomFont());
        return this.mZoomTip;
    }

    private void goToLiveMasterMusic() {
        j1.impl().ifPresent(new a2.e(10));
        Rc.f.impl().ifPresent(new C0727t(29));
    }

    @JacocoIgnore(ignore = false, key = "isSupportAiAudioNew", type = 0)
    @SuppressLint({"InflateParams"})
    private BGTintTextView initAiAudioBGTip() {
        return (BGTintTextView) A.S.d(this, R.layout.e72, null);
    }

    @JacocoIgnore(ignore = false, key = "isSupportAiAudioNew", type = 0)
    @SuppressLint({"InflateParams"})
    private BGTintTextView initAiAudioSingleBGTip() {
        return (BGTintTextView) A.S.d(this, R.layout.e71, null);
    }

    private BGTintTextView initAiEnhancedVideoTip() {
        return (BGTintTextView) A.S.d(this, R.layout.e73, null);
    }

    private BGTintTextView initCastVideoTip() {
        return (BGTintTextView) A.S.d(this, R.layout.enk, null);
    }

    private BGTintTextView initDualVideoTip() {
        return (BGTintTextView) A.S.d(this, R.layout.e8s, null);
    }

    private void initHandler() {
        this.mHandler = new Handler(Looper.getMainLooper());
    }

    private TextView initHorizonDirectTipText() {
        return (TextView) A.S.d(this, R.layout.en2, null);
    }

    public static void initLaptopTopTipLayout(View view, int i10) {
        if (view == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.topMargin = C3290b.D(view.getContext());
        if (C3290b.R()) {
            layoutParams.topMargin = view.getResources().getDimensionPixelSize(R.dimen.dmn) + layoutParams.topMargin;
        }
        layoutParams.width = -1;
        layoutParams.setMarginStart(0);
        layoutParams.setMarginEnd(0);
        layoutParams.gravity = GravityCompat.START;
        layoutParams.height = (int) ((C3294f.f28101g * 4) / 3.0f);
        view.setLayoutParams(layoutParams);
        if (view instanceof LinearLayout) {
            LinearLayout linearLayout = (LinearLayout) view;
            linearLayout.setDividerDrawable(getDividerDrawable(view.getContext()));
            linearLayout.setShowDividers(2);
        }
        view.setRotation(0.0f);
    }

    private BGTintTextView initMacroModeTip() {
        return (BGTintTextView) A.S.d(this, R.layout.egd, null);
    }

    private LinearLayout initMasterMusicTipText() {
        LinearLayout linearLayout = (LinearLayout) A.S.d(this, R.layout.en3, null);
        linearLayout.findViewById(R.id.top_tip_music_master_layout).setBackgroundResource(R.drawable.bg_live_music_text_cv);
        return linearLayout;
    }

    private LinearLayout initMusicTipText() {
        LinearLayout linearLayout = (LinearLayout) A.S.d(this, R.layout.en4, null);
        linearLayout.findViewById(R.id.en4).setBackgroundResource(R.drawable.bg_live_music_text_cv);
        return linearLayout;
    }

    private BGTintTextView initPermanentTip() {
        return (BGTintTextView) A.S.d(this, R.layout.el_, null);
    }

    public static void initPortraitTopTipLayout(View view, int i10) {
        if (view == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.topMargin = C3290b.D(view.getContext());
        if (C3290b.T() || C3290b.X()) {
            int dimensionPixelOffset = view.getResources().getDimensionPixelOffset(R.dimen.dh_);
            int iF = C3290b.n().b.F() - dimensionPixelOffset;
            int iK = C3290b.n().b.k() - dimensionPixelOffset;
            layoutParams.width = (C3294f.f28101g - iF) - iK;
            if (Xb.I.b(view.getContext())) {
                iF = iK;
            }
            layoutParams.setMarginStart(iF);
            if (i10 == 162 && Z3.a.h()) {
                layoutParams.topMargin = view.getResources().getDimensionPixelOffset(R.dimen.dha) + C3290b.D(view.getContext());
            }
        } else if (C3290b.Y()) {
            int i11 = C3290b.p(1).left;
            int i12 = C3294f.f28101g - C3290b.p(1).right;
            layoutParams.width = (C3294f.f28101g - i11) - i12;
            if (Xb.I.b(view.getContext())) {
                i11 = i12;
            }
            layoutParams.setMarginStart(i11);
        } else {
            layoutParams.width = -1;
            layoutParams.setMarginStart(0);
            layoutParams.setMarginEnd(0);
        }
        layoutParams.gravity = GravityCompat.START;
        layoutParams.height = (int) ((C3294f.f28101g * 4) / 3.0f);
        view.setLayoutParams(layoutParams);
        if (view instanceof LinearLayout) {
            LinearLayout linearLayout = (LinearLayout) view;
            linearLayout.setDividerDrawable(getDividerDrawable(view.getContext()));
            linearLayout.setShowDividers(2);
        }
        view.setRotation(0.0f);
    }

    private BGTintTextView initProColourTip() {
        return (BGTintTextView) A.S.d(this, R.layout.elv, null);
    }

    private void initProParameterGraph() {
        if (this.mGraphContainer == null || getContext() == null) {
            return;
        }
        C1311m0 c1311m0 = (C1311m0) Z.a.a().v(C1311m0.class);
        boolean zB = Xb.I.b(getContext());
        int degree = getDegree();
        if (degree != 90) {
            if (degree == 180) {
                this.mGraphContainer.setGravity(80);
            } else if (degree != 270) {
                this.mGraphContainer.setGravity(48);
            } else if (c1311m0.f21860f0) {
                this.mGraphContainer.setGravity(zB ? 48 : 80);
            } else {
                this.mGraphContainer.setGravity(zB ? 80 : 48);
            }
        } else if (c1311m0.f21860f0) {
            this.mGraphContainer.setGravity(zB ? 80 : 48);
        } else {
            this.mGraphContainer.setGravity(zB ? 48 : 80);
        }
        setProParameterGraphMargin(((u0) Z.a.i().v(u0.class)).b());
    }

    private TextView initRecommendTipText() {
        return (TextView) A.S.d(this, R.layout.elx, null);
    }

    private TextView initSmartCompositionTipTextView() {
        return (TextView) A.S.d(this, R.layout.elx, null);
    }

    @JacocoIgnore(ignore = false, key = "isSupportFrontSoftLightAdjust", type = 2)
    private TopAlertCapsuleSwitchView initSoftlightCapsuleView() {
        return (TopAlertCapsuleSwitchView) A.S.d(this, R.layout.en1, null);
    }

    private BGTintTextView initSubtitleTip() {
        return (BGTintTextView) A.S.d(this, R.layout.emg, null);
    }

    private BGTintTextView initTimerBurstTip() {
        return (BGTintTextView) A.S.d(this, R.layout.emt, null);
    }

    private LinearLayout initToastTipLayout() {
        LinearLayout linearLayout = (LinearLayout) this.mTopTipLayout.findViewById(R.id.top_toast_layout);
        this.mToastTopTipLayout = linearLayout;
        linearLayout.setDividerDrawable(getResources().getDrawable(R.drawable.dps));
        this.mToastTopTipLayout.setShowDividers(2);
        this.mToastTopTipLayout.setLayoutTransition(customToastLayoutTransition());
        this.mToastTopTipLayout.setGravity(17);
        this.mToastTopTipLayout.setVisibility(8);
        this.mToastTopTipLayout.setTag(2);
        return this.mToastTopTipLayout;
    }

    private ImageView initToastTopTipImage() {
        return (ImageView) A.S.d(this, R.layout.emw, null);
    }

    private BGTintTextView initToastTopTipText() {
        return (BGTintTextView) A.S.d(this, R.layout.emx, null);
    }

    private TopAlertSlideSwitchButton initTopSlideSwitchButton() {
        return (TopAlertSlideSwitchButton) A.S.d(this, R.layout.en5, null);
    }

    private ToggleSwitch initTopTipToggleSwitch() {
        return (ToggleSwitch) A.S.d(this, R.layout.en6, null);
    }

    @JacocoIgnore(ignore = false, key = "isSupportWaveform", type = 0)
    private void initWaveformStatus() {
        int i10;
        boolean z4 = C3593b.f29847h;
        if (!C3593b.C0436b.f29857a.e.t1() || !Z.a.f().g("pref_camera_pro_video_waveform_graph", true) || (i10 = this.mCurrentMode) == 167) {
            this.mTextureView.setVisibility(8);
            getHistogramView().setVisibility(0);
            this.mLightGraphIndicator.setVisibility(8);
            this.currentComputeMode = 0;
            getHistogramView().setClickable(false);
        } else if (com.android.camera.data.data.o.V(i10)) {
            int i11 = Z.a.f().i("pref_compute_render_mode", 0);
            this.currentComputeMode = i11;
            this.mTextureView.setVisibility(i11 == 0 ? 8 : 0);
            getHistogramView().setVisibility(this.currentComputeMode == 0 ? 0 : 8);
            getHistogramView().setClickable(true);
            this.mLightGraphIndicator.setVisibility(0);
            this.mLightGraphIndicator.setImageResource(this.currentComputeMode == 0 ? R.drawable.top_alert_pro_parameter_histogram_selected_view : R.drawable.top_alert_pro_parameter_waveform_selected_view);
        } else {
            this.mTextureView.setVisibility(0);
            getHistogramView().setVisibility(8);
            this.mLightGraphIndicator.setVisibility(8);
            this.currentComputeMode = 1;
        }
        this.mTextureView.setClickable(com.android.camera.data.data.o.V(this.mCurrentMode));
    }

    private StrokeAdaptiveTextView initZoomTipText() {
        StrokeAdaptiveTextView strokeAdaptiveTextView = this.mTopTipLayout != null ? (StrokeAdaptiveTextView) LayoutInflater.from(getContext()).inflate(R.layout.eoe, (ViewGroup) this.mTopTipLayout, false) : (StrokeAdaptiveTextView) View.inflate(getContext(), R.layout.eoe, null);
        strokeAdaptiveTextView.setEnableStroke(!Y.a.f10219f.m());
        strokeAdaptiveTextView.setTextColor(Y.d.f10231c.a(R.color.top_config_color_mm, true));
        return strokeAdaptiveTextView;
    }

    private boolean isActualModeChange(int i10, int i11) {
        com.android.camera.data.data.o.O(i11);
        com.android.camera.data.data.o.O(i10);
        return true;
    }

    private boolean isAlertWidthLimitNeeded() {
        if (this.mEndGravityTipLayout != null && this.mStartGravityTipLayout != null && this.mGraphContainer != null && getRecommendTip() != null) {
            for (int i10 = 0; i10 < this.mEndGravityTipLayout.getChildCount(); i10++) {
                if (this.mEndGravityTipLayout.getChildAt(i10).getVisibility() == 0) {
                    return true;
                }
            }
            for (int i11 = 0; i11 < this.mStartGravityTipLayout.getChildCount(); i11++) {
                if (this.mStartGravityTipLayout.getChildAt(i11).getVisibility() == 0) {
                    return true;
                }
            }
            for (int i12 = 0; i12 < this.mGraphContainer.getChildCount(); i12++) {
                if (this.mGraphContainer.getChildAt(i12).getVisibility() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean isLeftBothLandScape(int i10) {
        return i10 == 0 || i10 == 90;
    }

    private boolean isSupportedModeForAutoHibernation(int i10) {
        return new HashSet(Arrays.asList(169, 163, 167, 180, 164, 162, 187, 191, 172)).contains(Integer.valueOf(i10));
    }

    private boolean isVideoCastIntent() {
        if (this.mIsVideoCastIntent == null) {
            this.mIsVideoCastIntent = Boolean.valueOf(Z.a.f().T());
        }
        return this.mIsVideoCastIntent.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addViewToTipLayout$10(View view) {
        if (isAdded()) {
            view.sendAccessibilityEvent(32768);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addViewToTipLayout$11(S3.j jVar) {
        jVar.ai(b.EnumC0212b.f15067a, getContext().getResources().getDimensionPixelSize(R.dimen.drj));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addViewToTipLayout$12(View view) {
        if (isAdded()) {
            view.sendAccessibilityEvent(32768);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addViewToToastLayout$14(S3.j jVar) {
        jVar.ai(b.EnumC0212b.f15067a, getContext().getResources().getDimensionPixelSize(R.dimen.drj));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addViewToToastLayout$15(View view) {
        if (isAdded()) {
            view.sendAccessibilityEvent(32768);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$alertParameterDescriptionTip$49(S3.j jVar) {
        jVar.ai(b.EnumC0212b.f15067a, getContext().getResources().getDimensionPixelSize(R.dimen.drj));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$alertParameterDescriptionTip$50(S3.j jVar) {
        jVar.pg(b.EnumC0212b.f15067a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$alertRecommendTipHint$34(int i10, String str, long j10) {
        this.mHandler.removeCallbacks(this.mAlertAiDetectTipHitRunable);
        if (i10 != 0) {
            removeViewToTipLayout(getRecommendTip());
            return;
        }
        getRecommendTip().setText(str);
        getRecommendTip().setContentDescription(str);
        addViewToTipLayout(getRecommendTip());
        if (j10 >= 0) {
            this.mHandler.postDelayed(this.mAlertAiDetectTipHitRunable, j10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$alertRecommendTipHintIfAccessible$35(int i10, String str, long j10) {
        this.mHandler.removeCallbacks(this.mAlertAiDetectTipHitRunable);
        if (i10 != 0) {
            removeViewToTipLayout(getRecommendTip());
            return;
        }
        getRecommendTip().setText(str);
        getRecommendTip().setContentDescription(str);
        addViewToTipLayout(getRecommendTip());
        if (C0628t2.f402f.d) {
            getRecommendTip().announceForAccessibility(str);
        }
        if (j10 >= 0) {
            this.mHandler.postDelayed(this.mAlertAiDetectTipHitRunable, j10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$alertUpdateValue$25(InterfaceC1160a interfaceC1160a) {
        if (!interfaceC1160a.I5() || interfaceC1160a.K6()) {
            return;
        }
        interfaceC1160a.resetSlideTip();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$alertVideoUltraClear$51(S3.j jVar) {
        jVar.pg(b.EnumC0212b.f15067a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$alertVideoUltraClear$52(S3.j jVar) {
        jVar.ai(b.EnumC0212b.f15067a, getResources().getDimensionPixelSize(R.dimen.drj));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$alertZoom$26(ValueAnimator valueAnimator) {
        getZoomTip().setTextSize(0, ((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$changeTopAlertForAccessibility$58(InterfaceC1065d0 interfaceC1065d0) {
        return Integer.valueOf(interfaceC1065d0.D4(11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$changeViewAccessibility$57(InterfaceC1065d0 interfaceC1065d0) {
        return Integer.valueOf(interfaceC1065d0.D4(11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$clear$29(S3.j jVar) {
        jVar.pg(b.EnumC0212b.f15067a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$clearSoftLightSwitch$30(S3.j jVar) {
        jVar.pg(b.EnumC0212b.f15067a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$clearVideoUltraClear$53(S3.j jVar) {
        jVar.pg(b.EnumC0212b.f15067a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$closeLiveMasterMusic$43(InterfaceC1077j0 interfaceC1077j0) {
        g.a.f8386a.d(Gc.b.class).ifPresent(new K0(interfaceC1077j0, 12));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$closeLiveMusic$44(InterfaceC1077j0 interfaceC1077j0, Gc.b bVar) {
        if (bVar.isRecording() || bVar.isRecordingPaused()) {
            return;
        }
        interfaceC1077j0.zf();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$closeLiveMusic$45(InterfaceC1077j0 interfaceC1077j0) {
        g.a.f8386a.d(Gc.b.class).ifPresent(new P1(interfaceC1077j0, 12));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getLiveMasterMusicHintLayout$3(Boolean bool) throws Exception {
        if (bool.booleanValue() || !C2802g.d()) {
            goToLiveMasterMusic();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getLiveMasterMusicHintLayout$4(Throwable th2) throws Exception {
        Log.e(this.TAG, A.X.j(th2, new StringBuilder("showLiveMasterMusic - getDismissLockScreenTask: ")), new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getLiveMasterMusicHintLayout$5(View view) {
        if (Z3.a.j()) {
            return;
        }
        if (C2802g.d()) {
            C2802g.b(getActivity()).subscribe(new C0569h2(this, 3), new C0574i2(this, 5));
        } else {
            goToLiveMasterMusic();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getLiveMasterMusicHintLayout$6(View view) {
        closeLiveMasterMusic();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getLiveMusicHintLayout$2(View view) {
        showCloseConfirm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$goToLiveMasterMusic$7(j1 j1Var) {
        if (j1Var.isShowing()) {
            j1Var.dismiss(2, 6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$handleProVideoRecordingSimple$46(boolean z4, InterfaceC1065d0 interfaceC1065d0) {
        int i10 = z4 ? 21 : 20;
        int[] iArr = {6, 7, 4, 2};
        o3.o oVar = new o3.o();
        for (int i11 = 0; i11 < 4; i11++) {
            oVar.c(iArr[i11], 0, i10);
        }
        oVar.f27103c = new o3.x();
        interfaceC1065d0.Bd(oVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$handleProVideoRecordingSimple$47(boolean z4, InterfaceC1064d interfaceC1064d) {
        interfaceC1064d.K5(!z4);
    }

    private static /* synthetic */ void lambda$handleProVideoRecordingSimple$48(boolean z4, e1 e1Var) {
        if (z4) {
            e1Var.disableTopBarItem(true, 193);
        } else {
            e1Var.enableTopBarItem(true, 193);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$0(View view) {
        quickEnterAutoHibernation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean lambda$isLiveRecording$36(R0 r02) {
        return Boolean.valueOf(r02.isRecording() || r02.isRecordingPaused());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$20() {
        removeViewToToastLayout(getToastTopTipText());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onClick$21(DialogInterface dialogInterface) {
        this.mAlertDialog = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onClick$22(V3.B b4) {
        AlertDialog alertDialogO7 = b4.O7(getContext());
        this.mAlertDialog = alertDialogO7;
        alertDialogO7.setOnDismissListener(new H3(this, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$onClick$24(View view, InterfaceC1088p interfaceC1088p) {
        if (interfaceC1088p.onCameraPickerClicked(view)) {
            return;
        }
        g.a.f8386a.d(V3.r.class).ifPresent(new H2(view, 13));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$provideRotateItem$31(L l8) {
        l8.c(new L.b(getDegree(), this.mBlingAnimation, this.mIsVideoRecording, this.mCurrentMode));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$removeViewToTipLayout$13(S3.j jVar) {
        jVar.pg(b.EnumC0212b.f15067a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$removeViewToToastLayout$16(S3.j jVar) {
        jVar.pg(b.EnumC0212b.f15067a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setAudioMapMoveVolumeValue$56(float[] fArr) {
        AudioMapMove audioMapMove = getAudioMapMove();
        if (audioMapMove != null) {
            audioMapMove.b((int) fArr[0], (int) fArr[1]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setRecordingTimeState$17(L l8) {
        l8.c(new L.b(getDegree(), this.mBlingAnimation, this.mIsVideoRecording, this.mCurrentMode, 0));
        if (C3290b.T() || C3290b.X()) {
            updateTopAlertLayoutForRecording(Boolean.TRUE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setRecordingTimeState$18(Rc.a aVar) {
        this.mAlertMaxRecordingText.setText(Ti.b.d(aVar.d1()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setRecordingTimeState$19(L l8) {
        l8.c(new L.b(getDegree(), this.mBlingAnimation, this.mIsVideoRecording, this.mCurrentMode, 0));
        if (C3290b.T() || C3290b.X()) {
            updateTopAlertLayoutForRecording(Boolean.FALSE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showCloseConfirm$38() {
        LogU.i(this.TAG, "showCloseConfirm onClick positive");
        closeLiveMusic();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showCloseConfirm$39() {
        LogU.i(this.TAG, "showCloseConfirm onClick negative");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showCloseConfirm$41(DialogInterface dialogInterface) {
        this.mAlertDialog = null;
        getBaseModule().ifPresent(new a2.d(8));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showSoftLightSwitch$9(S3.j jVar) {
        jVar.ai(b.EnumC0212b.f15067a, getContext().getResources().getDimensionPixelSize(R.dimen.dse));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateLyingDirectHint$27() {
        this.mTopTipLayout.setLayoutTransition(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$updateLyingDirectHint$28() {
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_common_tips";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.a(new Lb.a("attr_lying_direct", String.valueOf(0)));
        iVar.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateProVideoRecordingSimpleView$55(G0 g02) {
        if (this.mIsMaskCoverVisibleBeforeRecording) {
            g02.j8(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean lambda$updateTopAlertLayoutForSimpleMode$32(View view) {
        if (view != null) {
            view.setRotation(180.0f);
        }
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean lambda$updateTopAlertLayoutForSimpleMode$33(View view) {
        if (view != null) {
            view.setRotation(0.0f);
        }
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateView$8(L l8) {
        l8.c(new L.b(getDegree(), this.mBlingAnimation, this.mIsVideoRecording, this.mCurrentMode));
    }

    private void quickEnterAutoHibernation() {
        if (this.mIsVideoRecording && isSupportedModeForAutoHibernation(this.mCurrentMode)) {
            ((Camera) getActivity()).Si().f18266i.quickEnterAutoHibernation();
        }
    }

    private void refreshSlideSwitchButton() {
        if (getSlideSwitchButton() != null) {
            this.mSlideSwitchButton.setIndicatorColor(Y.d.f10231c.a(R.color.vector_picker_cv, true));
            this.mSlideSwitchButton.setSelectColor(Y.d.f10231c.a(R.color.top_alert_slide_switch_select_color, true));
            this.mSlideSwitchButton.setBackgroundColor(com.android.camera.data.data.j.T() ? Y.d.f10231c.a(R.color.beauty_mode_bg_color_square, true) : Y.d.f10231c.a(R.color.vector_picker_cv, true));
            Paint backgroundPaint = this.mSlideSwitchButton.getBackgroundPaint();
            int i10 = this.mCurrentMode;
            if (i10 == 184 || i10 == 203 || i10 == 186) {
                backgroundPaint.setStyle(Paint.Style.FILL);
                this.mSlideSwitchButton.setBackgroundColor(Y.d.f10231c.a(R.color.alpha24_black, true));
            } else {
                this.mSlideSwitchButton.getBackgroundPaint().setAlpha(51);
                backgroundPaint.setStyle(Paint.Style.STROKE);
                backgroundPaint.setStrokeWidth(5.0f);
            }
            this.mSlideSwitchButton.setNormalColor((Y.a.f10219f.b || this.mSlideSwitchButton.f16699o) ? Y.d.f10231c.a(R.color.top_alert_slide_switch_normal_color, true) : 0);
            this.mSlideSwitchButton.f();
            if (C3290b.P()) {
                this.mSlideSwitchButton.setVisibility(4);
            } else {
                this.mSlideSwitchButton.setVisibility(0);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX INFO: Access modifiers changed from: private */
    public void removeViewToTipLayout(View view) {
        removeViewToTipLayout(view, true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private void removeViewToToastLayout(View view, boolean z4) {
        LinearLayout toastTopTipLayout = getToastTopTipLayout();
        if (view == null || toastTopTipLayout == null || toastTopTipLayout.indexOfChild(view) == -1) {
            return;
        }
        if (z4 && this.mIsAlertAnim) {
            if (toastTopTipLayout.getLayoutTransition() == null || toastTopTipLayout.getLayoutTransition() != customToastLayoutTransition()) {
                setToastTipLayoutParams(true);
            }
            if (this.mTopTipLayout.getLayoutTransition() != customStubViewTransition(300, 200)) {
                this.mTopTipLayout.setLayoutTransition(customStubViewTransition(300, 200));
            }
        } else {
            setToastTipLayoutParams(false);
            this.mTopTipLayout.setLayoutTransition(null);
        }
        toastTopTipLayout.removeView(view);
        if (toastTopTipLayout.getChildCount() <= 0) {
            toastTopTipLayout.removeAllViews();
            if (!z4 || !this.mIsAlertAnim) {
                toastTopTipLayout.setVisibility(8);
            }
            S3.j.impl().ifPresent(new Zc.c(7));
        }
    }

    private void setAlertLayoutParams(View view) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        layoutParams.width = -2;
        layoutParams.height = -2;
        if (com.android.camera.data.data.h.J0(this.mCurrentMode) || com.android.camera.data.data.h.I0(this.mCurrentMode)) {
            layoutParams.leftMargin = getResources().getDimensionPixelSize(R.dimen.dma);
            layoutParams.rightMargin = getResources().getDimensionPixelSize(R.dimen.dma);
        } else {
            layoutParams.leftMargin = 0;
            layoutParams.rightMargin = 0;
        }
        view.setLayoutParams(layoutParams);
    }

    @JacocoForceIgnore
    public static void setPendingRecordingState(int i10) {
        sPendingRecordingTimeState = i10;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0140  */
    @SuppressLint({"RtlHardcoded"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void setProParameterGraphMargin(int i10) {
        int i11;
        int height;
        int height2;
        int height3;
        int i12;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mGraphContainer.getLayoutParams();
        C1311m0 c1311m0 = (C1311m0) Z.a.a().v(C1311m0.class);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.dms);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.dmt);
        int dimensionPixelSize3 = getResources().getDimensionPixelSize(R.dimen.dmx);
        if (C3290b.U()) {
            FrameLayout.LayoutParams layoutParamsA = C1056g.a(getContext(), C3290b.e() ? 2 : 4, C3294f.f28108n);
            layoutParams.gravity = 5;
            int iG = C3290b.G() + dimensionPixelSize2;
            int iB = androidx.appcompat.widget.a.b(layoutParamsA.width, layoutParams.width, 2, layoutParamsA.rightMargin);
            setViewTopMargin(this.mGraphContainer, iG);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.mGraphContainer.getLayoutParams();
            marginLayoutParams.rightMargin = iB;
            this.mGraphContainer.setLayoutParams(marginLayoutParams);
            return;
        }
        if (C3290b.L()) {
            int dimensionPixelSize4 = getResources().getDimensionPixelSize(R.dimen.dmu) + C3290b.p(4).top;
            setViewStartMargin(this.mGraphContainer, dimensionPixelSize);
            setViewTopMargin(this.mGraphContainer, dimensionPixelSize4);
            return;
        }
        Rect rectP = C3290b.p(i10);
        int i13 = rectP.left + dimensionPixelSize;
        if (i10 == 0 || i10 == 1 || i10 == 2 || i10 == 3) {
            i11 = C3290b.p(0).top;
        } else {
            if (i10 != 4 && i10 != 5) {
                height = 0;
                if (c1311m0.f21860f0) {
                    if (C3290b.P()) {
                        layoutParams.gravity = GravityCompat.END;
                        int iD = C3290b.D(getContext());
                        LinearLayout linearLayout = this.mGraphContainer;
                        if (C3290b.W()) {
                            i13 = 0;
                        }
                        setViewEndMargin(linearLayout, i13);
                        setViewTopMargin(this.mGraphContainer, iD);
                        return;
                    }
                    if (C3290b.N()) {
                        layoutParams.gravity = GravityCompat.START;
                        setViewStartMargin(this.mGraphContainer, dimensionPixelSize);
                        setViewTopMargin(this.mGraphContainer, height);
                        return;
                    } else {
                        layoutParams.gravity = GravityCompat.START;
                        setViewStartMargin(this.mGraphContainer, i13);
                        setViewTopMargin(this.mGraphContainer, height);
                        return;
                    }
                }
                layoutParams.gravity = GravityCompat.END;
                boolean zB = Xb.I.b(getContext());
                if (this.mEndGravityTipLayout.getVisibility() == 0) {
                    int degree = getDegree();
                    if (degree != 90) {
                        if (degree == 180) {
                            height += this.mLightGraphIndicator.getVisibility() == 8 ? this.mEndGravityTipLayout.getHeight() + dimensionPixelSize2 : this.mEndGravityTipLayout.getHeight() + dimensionPixelSize3;
                        } else if (degree == 270 && !zB) {
                            if (this.mLightGraphIndicator.getVisibility() == 8) {
                                height3 = this.mEndGravityTipLayout.getHeight();
                                i12 = height3 + dimensionPixelSize2;
                            } else {
                                height2 = this.mEndGravityTipLayout.getHeight();
                                i12 = height2 + dimensionPixelSize3;
                            }
                        }
                    } else if (zB) {
                        if (this.mLightGraphIndicator.getVisibility() == 8) {
                            height3 = this.mEndGravityTipLayout.getHeight();
                            i12 = height3 + dimensionPixelSize2;
                        } else {
                            height2 = this.mEndGravityTipLayout.getHeight();
                            i12 = height2 + dimensionPixelSize3;
                        }
                    }
                    i13 += i12;
                }
                setViewEndMargin(this.mGraphContainer, i13);
                setViewTopMargin(this.mGraphContainer, height);
                return;
            }
            i11 = rectP.top;
        }
        height = i11 + dimensionPixelSize;
        if (c1311m0.f21860f0) {
        }
    }

    private void setTimeContentDescription(TextView textView, String str) {
        if (C0628t2.f402f.d) {
            textView.setFocusable(true);
            if (str.split(":").length < 3) {
                textView.setContentDescription("00:".concat(str));
            }
        }
    }

    private void setToastTipLayoutParams(boolean z4) {
        LinearLayout toastTopTipLayout = getToastTopTipLayout();
        if (toastTopTipLayout == null) {
            return;
        }
        toastTopTipLayout.setDividerDrawable(getResources().getDrawable(R.drawable.dps));
        toastTopTipLayout.setShowDividers(2);
        if (z4) {
            toastTopTipLayout.setLayoutTransition(customToastLayoutTransition());
        } else {
            toastTopTipLayout.setLayoutTransition(null);
        }
        toastTopTipLayout.setGravity(17);
    }

    @JacocoIgnore(ignore = false, key = "isSupportFrontSoftLightAdjust", type = 2)
    private void setTopSoftlightCapsuleSwitchView() {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.mTopTipSoftlightLayout.getLayoutParams();
        marginLayoutParams.topMargin = C3290b.H() + C3290b.E();
        marginLayoutParams.height = (int) getContext().getResources().getDimension(R.dimen.dit);
    }

    private void setViewEndMargin(View view, int i10) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        marginLayoutParams.setMarginEnd(i10);
        view.setLayoutParams(marginLayoutParams);
    }

    private void setViewStartMargin(View view, int i10) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        marginLayoutParams.setMarginStart(i10);
        view.setLayoutParams(marginLayoutParams);
    }

    private void showCloseConfirm() {
        LogU.i(this.TAG, "showCloseConfirm");
        if (this.mAlertDialog != null || isLiveRecording()) {
            return;
        }
        getBaseModule().ifPresent(new Uc.b(12));
        AlertDialog alertDialogB = Xb.p.b(getContext(), null, getString(R.string.fpw), getString(R.string.fpx), new RunnableC0650y(this, 15), null, null, getString(R.string.fpv), new B2(this, 16));
        this.mAlertDialog = alertDialogB;
        alertDialogB.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.android.camera.fragment.top.i
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                this.f14930a.lambda$showCloseConfirm$41(dialogInterface);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0131  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @JacocoIgnore(ignore = false, key = "isSupportFrontSoftLightAdjust", type = 2)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void showSoftLightSwitch(com.android.camera.data.data.c cVar, boolean z4) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14 = 0;
        TopAlertCapsuleSwitchView topAlertCapsuleSwitchView = this.mSoftlightAdjustView;
        int i15 = this.mCurrentMode;
        topAlertCapsuleSwitchView.getClass();
        int size = cVar.getItems().size();
        List<com.android.camera.data.data.d> items = cVar.getItems();
        ArrayList<com.android.camera.data.data.d> arrayList = new ArrayList();
        for (int i16 = 0; i16 < items.size(); i16++) {
            String str = items.get(i16).f12804p;
            com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
            dVar.f12793c = -1;
            dVar.d = -1;
            dVar.e = -1;
            dVar.f12794f = -1;
            dVar.f12797i = -1;
            dVar.f12798j = -1;
            dVar.f12799k = -1;
            dVar.f12814z = 0;
            dVar.f12804p = str;
            dVar.f12793c = items.get(i16).f12793c;
            dVar.f12799k = items.get(i16).f12799k;
            dVar.f12801m = items.get(i16).f12801m;
            arrayList.add(dVar);
        }
        String componentValue = cVar.getComponentValue(i15);
        if (topAlertCapsuleSwitchView.b) {
            Collections.reverse(arrayList);
        }
        List<com.android.camera.data.data.d> list = topAlertCapsuleSwitchView.f16686h;
        float f10 = 38.0f;
        if (list == null || arrayList.size() != list.size()) {
            topAlertCapsuleSwitchView.removeAllViews();
            topAlertCapsuleSwitchView.f16685g = cVar;
            topAlertCapsuleSwitchView.f16686h.clear();
            topAlertCapsuleSwitchView.f16686h = arrayList;
            v0 v0Var = ((u0) Z.a.i().v(u0.class)).b;
            i10 = 0;
            while (i10 < size) {
                com.android.camera.data.data.d dVar2 = topAlertCapsuleSwitchView.f16686h.get(i10);
                if (dVar2.f12804p.equals(componentValue)) {
                    topAlertCapsuleSwitchView.f16682a = i10;
                }
                boolean z7 = topAlertCapsuleSwitchView.f16682a == i10;
                boolean zG = v0Var.g();
                Context context = topAlertCapsuleSwitchView.getContext();
                m0 m0Var = new m0(context);
                m0Var.f16954a = "VIEW_ALPHA";
                m0Var.b = "VIEW_WIDTH";
                m0Var.f16955c = "VIEW_MARGIN";
                m0Var.d = f10;
                m0Var.f16958h = -1;
                m0Var.f16961k = false;
                m0Var.f16968r = 0.0f;
                m0Var.f16959i = context;
                m0Var.f16962l = context.getResources().getDimension(Sb.c.softlight_circle_button_text_minlength);
                m0Var.f16963m = context.getResources().getDimension(Sb.c.softlight_circle_button_text_maxlength);
                m0Var.f16964n = context.getResources().getDimension(Sb.c.softlight_circle_button_text_margin_start);
                m0Var.f16965o = context.getResources().getDimension(Sb.c.softlight_circle_button_text_margin_end);
                float dimension = context.getResources().getDimension(Sb.c.softlight_circle_button_bg_height);
                m0Var.f16956f = dimension;
                m0Var.e = dimension;
                m0Var.f16966p = context.getResources().getDimension(Sb.c.softlight_circle_button_text_size);
                m0Var.f16971u = (int) context.getResources().getDimension(Sb.c.softlight_capsule_switch_layout_width);
                m0Var.setWillNotDraw(false);
                Paint paint = new Paint(1);
                m0Var.f16957g = paint;
                paint.setColor(m0Var.f16958h);
                m0Var.f16957g.setStyle(Paint.Style.FILL);
                m0Var.setCircleRes(dVar2.f12793c);
                m0Var.setTag(Integer.valueOf(i10));
                m0Var.setTextRes(dVar2.f12799k);
                m0Var.setExpandAnimateLTR(topAlertCapsuleSwitchView.b);
                if (zG) {
                    m0Var.setmBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
                    m0Var.setmBgViewAlpha(51.0f);
                }
                topAlertCapsuleSwitchView.b(m0Var, dVar2, z7);
                ImageView imageView = new ImageView(m0Var.f16959i);
                imageView.setImageDrawable(m0Var.f16960j);
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                m0Var.addView(imageView);
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                int i17 = (int) m0Var.e;
                layoutParams.width = i17;
                layoutParams.height = i17;
                imageView.setLayoutParams(layoutParams);
                imageView.setVisibility(0);
                AdaptiveTextView adaptiveTextView = new AdaptiveTextView(m0Var.getContext());
                m0Var.f16969s = adaptiveTextView;
                adaptiveTextView.setGravity(17);
                m0Var.f16969s.setAlpha(z7 ? 1.0f : 0.0f);
                m0Var.f16969s.setTextSize(0, m0Var.f16966p);
                m0Var.f16969s.setText(m0Var.f16970t);
                m0Var.f16969s.setTextColor(-1);
                float fMeasureText = m0Var.f16969s.getPaint().measureText(m0Var.f16970t);
                m0Var.f16969s.setSingleLine();
                m0Var.f16969s.setHorizontallyScrolling(true);
                m0Var.f16969s.setEllipsize(TextUtils.TruncateAt.MARQUEE);
                m0Var.f16969s.setMarqueeRepeatLimit(-1);
                m0Var.addView(m0Var.f16969s);
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) m0Var.f16969s.getLayoutParams();
                layoutParams2.setMarginStart((int) m0Var.f16964n);
                layoutParams2.setMarginEnd((int) m0Var.f16965o);
                layoutParams2.height = (int) m0Var.f16956f;
                float f11 = m0Var.f16962l;
                if (fMeasureText <= f11) {
                    layoutParams2.width = (int) f11;
                } else {
                    float f12 = m0Var.f16963m;
                    if (fMeasureText <= f12) {
                        layoutParams2.width = (int) fMeasureText;
                    } else {
                        layoutParams2.width = (int) f12;
                    }
                }
                m0Var.f16968r += layoutParams2.width;
                m0Var.f16969s.setLayoutParams(layoutParams2);
                m0Var.setEnabled(true);
                topAlertCapsuleSwitchView.addView(m0Var);
                m0Var.setOnClickListener(topAlertCapsuleSwitchView);
                topAlertCapsuleSwitchView.f16683c.add(i10, Integer.valueOf((int) m0Var.getMaxLength()));
                i10++;
                f10 = 38.0f;
            }
            topAlertCapsuleSwitchView.a(false);
        } else {
            for (com.android.camera.data.data.d dVar3 : arrayList) {
                Iterator<com.android.camera.data.data.d> it = list.iterator();
                int i18 = 0;
                while (it.hasNext() && it.next().f12804p != dVar3.f12804p) {
                    i18++;
                }
                if (i18 >= list.size()) {
                    topAlertCapsuleSwitchView.removeAllViews();
                    topAlertCapsuleSwitchView.f16685g = cVar;
                    topAlertCapsuleSwitchView.f16686h.clear();
                    topAlertCapsuleSwitchView.f16686h = arrayList;
                    v0 v0Var2 = ((u0) Z.a.i().v(u0.class)).b;
                    i10 = 0;
                    while (i10 < size) {
                    }
                    topAlertCapsuleSwitchView.a(false);
                }
            }
            if (componentValue == null) {
                i11 = -1;
                int i19 = m0.f16953w;
                if (((u0) Z.a.i().v(u0.class)).b.g()) {
                    i12 = -1;
                } else {
                    f10 = 51.0f;
                    i12 = ViewCompat.MEASURED_STATE_MASK;
                }
                for (i13 = 0; i13 < topAlertCapsuleSwitchView.getChildCount(); i13++) {
                    m0 m0Var2 = (m0) topAlertCapsuleSwitchView.getChildAt(i13);
                    m0Var2.setmBackgroundColor(i12);
                    m0Var2.setmBgViewAlpha(f10);
                    if (i13 == i11) {
                        m0Var2.setCurrentBgAlphaValue(f10);
                    }
                }
                if (i11 != topAlertCapsuleSwitchView.f16682a) {
                    topAlertCapsuleSwitchView.f16682a = i11;
                    topAlertCapsuleSwitchView.a(false);
                }
            } else {
                i11 = 0;
                while (i11 < arrayList.size()) {
                    if (((com.android.camera.data.data.d) arrayList.get(i11)).f12804p.equals(componentValue)) {
                        break;
                    } else {
                        i11++;
                    }
                }
                i11 = -1;
                int i192 = m0.f16953w;
                if (((u0) Z.a.i().v(u0.class)).b.g()) {
                }
                while (i13 < topAlertCapsuleSwitchView.getChildCount()) {
                }
                if (i11 != topAlertCapsuleSwitchView.f16682a) {
                }
            }
        }
        setTopSoftlightCapsuleSwitchView();
        this.mTopTipSoftlightLayout.setLayoutTransition(customSoftlightViewTransition(z4));
        this.mTopTipSoftlightLayout.setBackgroundColor(((u0) Z.a.i().v(u0.class)).b() == 3 ? 0 : getContext().getColor(R.color.alpha60_black));
        if (this.mTopTipSoftlightLayout.getVisibility() != 0) {
            this.mTopTipSoftlightLayout.addView(this.mSoftlightAdjustView);
            this.mTopTipSoftlightLayout.setVisibility(0);
            this.mStartGravityTipLayout.setVisibility(8);
            this.mEndGravityTipLayout.setVisibility(8);
            S3.j.impl().ifPresent(new C1517d(this, i14));
        }
    }

    private static boolean skipClearTip(Object obj) {
        if (!(obj instanceof Integer)) {
            return false;
        }
        Integer num = (Integer) obj;
        return num.intValue() == 2 || num.intValue() == 3;
    }

    private void traversalTopTipViewExecFun(View view, Function<View, Boolean> function) {
        if (!(view instanceof ViewGroup)) {
            function.apply(view);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (viewGroup.getChildCount() <= 0) {
            return;
        }
        for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
            traversalTopTipViewExecFun(viewGroup.getChildAt(i10), function);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x019f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void updateDefaultTipLayout(int i10) {
        int i11;
        float rotation = this.mEndGravityTipLayout.getRotation();
        int width = this.mEndGravityTipLayout.getWidth();
        int height = this.mEndGravityTipLayout.getHeight();
        if (this.mLastEndGravityHeight != height || this.mLastEndGravityWidth != width || i10 != rotation) {
            O.a aVar = new O.a(this.mEndGravityTipLayout);
            aVar.f5916c = 300;
            Completable.create(aVar).subscribe();
        }
        this.mEndGravityTipLayout.setRotation(i10);
        this.mLastEndGravityHeight = height;
        this.mLastEndGravityWidth = width;
        int i12 = (width - height) / 2;
        C1311m0 c1311m0 = (C1311m0) Z.a.a().v(C1311m0.class);
        boolean zB = Xb.I.b(getContext());
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.dms);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.dmt);
        int dimensionPixelSize3 = getResources().getDimensionPixelSize(R.dimen.dmx);
        int iB = ((u0) Z.a.i().v(u0.class)).b();
        Rect rectP = C3290b.p(iB);
        int height2 = rectP.left + dimensionPixelSize;
        int height3 = 0;
        if (iB != 0 && iB != 1 && iB != 3) {
            if (iB == 4 || iB == 5) {
                i11 = rectP.top;
            }
            if (isLandScape()) {
                if (isFlipRotate()) {
                    this.mEndGravityTipLayout.setGravity(GravityCompat.START);
                    if (c1311m0.f21860f0 && this.mCurrentMode == 180) {
                        setViewTopMargin(this.mEndGravityTipLayout, height3);
                        setViewEndMargin(this.mEndGravityTipLayout, height2);
                        return;
                    } else {
                        setViewTopMargin(this.mEndGravityTipLayout, getAlertTopMargin() - getResources().getDimensionPixelOffset(R.dimen.dc4));
                        setViewEndMargin(this.mEndGravityTipLayout, getResources().getDimensionPixelSize(R.dimen.dn7) + ((C3294f.f28101g - C3290b.F(getContext())) / 2));
                        return;
                    }
                }
                this.mEndGravityTipLayout.setGravity(GravityCompat.END);
                if (!c1311m0.f21860f0 || this.mCurrentMode != 180) {
                    setViewTopMargin(this.mEndGravityTipLayout, getAlertTopMargin() - getResources().getDimensionPixelOffset(R.dimen.dc4));
                    setViewEndMargin(this.mEndGravityTipLayout, getResources().getDimensionPixelSize(R.dimen.dsx) + ((C3294f.f28101g - C3290b.F(getContext())) / 2));
                    return;
                }
                if (this.mAudioGraphContainer.getVisibility() != 8) {
                    height3 += this.mAudioGraphContainer.getHeight() + dimensionPixelSize2;
                }
                if (this.mLightGraphRootContainer.getVisibility() != 8) {
                    height3 += this.mLightGraphIndicator.getVisibility() == 8 ? this.mLightGraphRootContainer.getHeight() + dimensionPixelSize2 : this.mLightGraphRootContainer.getHeight() + dimensionPixelSize3;
                }
                setViewTopMargin(this.mEndGravityTipLayout, height3);
                setViewEndMargin(this.mEndGravityTipLayout, height2);
                return;
            }
            if (isLeftLandScape()) {
                this.mEndGravityTipLayout.setGravity(GravityCompat.START);
            } else {
                this.mEndGravityTipLayout.setGravity(GravityCompat.END);
            }
            if (!c1311m0.f21860f0 || this.mCurrentMode != 180) {
                setViewTopMargin(this.mEndGravityTipLayout, (getAlertTopMargin() + i12) - getResources().getDimensionPixelOffset(R.dimen.dc4));
                setViewEndMargin(this.mEndGravityTipLayout, (getResources().getDimensionPixelSize(R.dimen.dsx) + ((C3294f.f28101g - C3290b.F(getContext())) / 2)) - i12);
                return;
            }
            int i13 = width / 2;
            int i14 = (height3 + i13) - (this.mLastEndGravityHeight / 2);
            if (isLeftLandScape()) {
                setViewTopMargin(this.mEndGravityTipLayout, i14);
                if (!zB) {
                    if (this.mAudioGraphContainer.getVisibility() != 8) {
                        height2 += this.mAudioGraphContainer.getHeight() + dimensionPixelSize2;
                    }
                    if (this.mLightGraphRootContainer.getVisibility() != 8) {
                        height2 += this.mLightGraphIndicator.getVisibility() == 8 ? this.mLightGraphRootContainer.getHeight() + dimensionPixelSize2 : this.mLightGraphRootContainer.getHeight() + dimensionPixelSize3;
                    }
                }
                setViewEndMargin(this.mEndGravityTipLayout, (this.mLastEndGravityHeight / 2) + (height2 - i13));
                return;
            }
            setViewTopMargin(this.mEndGravityTipLayout, i14);
            if (zB) {
                if (this.mAudioGraphContainer.getVisibility() != 8) {
                    height2 += this.mAudioGraphContainer.getHeight() + dimensionPixelSize2;
                }
                if (this.mLightGraphRootContainer.getVisibility() != 8) {
                    height2 += this.mLightGraphIndicator.getVisibility() == 8 ? this.mLightGraphRootContainer.getHeight() + dimensionPixelSize2 : this.mLightGraphRootContainer.getHeight() + dimensionPixelSize3;
                }
            }
            setViewEndMargin(this.mEndGravityTipLayout, (this.mLastEndGravityHeight / 2) + (height2 - i13));
            return;
        }
        i11 = C3290b.p(0).top;
        height3 = i11 + dimensionPixelSize;
        if (isLandScape()) {
        }
    }

    private void updateFlashForPhotoRecording(boolean z4) {
        int i10;
        if (this.mCurrentMode != 163 || this.mTopTipLayout == null || (i10 = this.mAlertImageType) == 2) {
            return;
        }
        if (z4) {
            removeViewToToastLayout(getToastTipFlash());
        } else if (i10 == 1) {
            addViewToToastLayout(getToastTipFlash(), true, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateProParameterGraphMargin() {
        TextView textView = this.mVideoUltraClearTip;
        if (textView != null && textView.getVisibility() == 0 && ((C1311m0) Z.a.a().v(C1311m0.class)).f21860f0) {
            setProParameterGraphMargin(((u0) Z.a.i().v(u0.class)).b());
            Completable.create(new O.a(this.mGraphContainer)).subscribe();
        }
    }

    private void updateTopAlertLayoutForSimpleMode(View view, int i10, int i11) {
        if (view == null) {
            return;
        }
        if (isFlipRotate()) {
            initPortraitTopTipLayout(view, this.mCurrentMode);
            traversalTopTipViewExecFun(view, new C0598n1(14));
        } else {
            initPortraitTopTipLayout(view, this.mCurrentMode);
            traversalTopTipViewExecFun(view, new A.J(14));
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportFrontSoftLightAdjust", type = 2)
    private void updateTopFlashHint(int i10, String str, long j10) {
        this.mHandler.removeCallbacks(this.mAlertTopFlashHintHideRunnable);
        if (i10 != 0) {
            getToastTopTipText().setContentDescription(str);
            removeViewToToastLayout(getToastTopTipText());
            return;
        }
        getToastTopTipText().setText(str);
        getToastTopTipText().setContentDescription(str);
        getToastTopTipText().setBGColor(alertTintColor());
        addViewToToastLayout(getToastTopTipText());
        if (j10 > 0) {
            this.mHandler.postDelayed(this.mAlertTopFlashHintHideRunnable, j10);
        }
    }

    private void updateTopHint(int i10, String str, long j10) {
        this.mHandler.removeCallbacks(this.mAlertTopHintHideRunnable);
        if (i10 != 0) {
            removeViewToToastLayout(getPermanentTip());
            return;
        }
        getPermanentTip().setText(str);
        getPermanentTip().setContentDescription(str);
        getPermanentTip().setBGColor(alertTintColor());
        addViewToToastLayout(getPermanentTip());
        if (this.mCurrentMode == 180) {
            setAlertLayoutParams(getPermanentTip());
        }
        if (j10 > 0) {
            this.mHandler.postDelayed(this.mAlertTopHintHideRunnable, j10);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void addViewToTipLayout(View view, boolean z4, int i10, int i11, LinearLayout.LayoutParams layoutParams, int i12) {
        addViewToTipLayout(view, z4, i10, i11, layoutParams, i12, false);
    }

    @JacocoIgnore(ignore = false, key = "isSupportAiAudioNew", type = 0)
    public void alertAiAudio(int i10, @StringRes int i11, boolean z4) {
        if (this.mAiAudioTip.getVisibility() == 8 && i10 == 8) {
            return;
        }
        String string = getString(i11);
        if (i10 == 0 && z4) {
            this.mAiAudioTip.setVisibility(i10);
            ViewCompat.setAlpha(this.mAiAudioTip, 0.0f);
            ViewCompat.animate(this.mAiAudioTip).alpha(1.0f).setDuration(320L).start();
        } else {
            this.mAiAudioTip.setVisibility(i10);
        }
        if (i10 == 0) {
            this.mAiAudioTip.setTextSize(0, getResources().getDimensionPixelSize(R.dimen.doi));
            this.mAiAudioTip.setText(string);
            this.mAiAudioTip.setContentDescription(string);
        }
        updateEndGravityTip();
    }

    @JacocoIgnore(ignore = false, key = "isSupportAiAudioNew", type = 0)
    public void alertAiAudioBGHint(int i10, int i11) {
        if (i10 != 0) {
            removeViewToToastLayout(getAiAudioBGTip());
            return;
        }
        getAiAudioBGTip().setBGColor(alertTintColor());
        getAiAudioBGTip().setText(getString(i11));
        getAiAudioBGTip().setContentDescription(getString(i11));
        getAiAudioBGTip().setTextColor(alterTextColor());
        addViewToToastLayout(getAiAudioBGTip());
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (!D.a.b()) {
            this.mHandler.removeCallbacks(this.mAiAudioBGTipHideRunnable);
            this.mHandler.postDelayed(this.mAiAudioBGTipHideRunnable, com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
        }
        alertAiAudioMutexToastIfNeed(i11);
        AudioManager audioManager = (AudioManager) Global.getApplication().getSystemService("audio");
        boolean z7 = audioManager.getMode() == 3 || audioManager.getMode() == 2;
        String str = this.TAG;
        StringBuilder sbH = A.P.h("AiAudioNew.enable = ", ", getMode = ", z7);
        sbH.append(audioManager.getMode());
        Log.d(str, sbH.toString(), new Object[0]);
        if (z7) {
            b4.c(Global.getApplication(), R.string.gk6, false);
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportAiAudioNew", type = 0)
    public void alertAiAudioMutexToastIfNeed(int i10) {
        int i11;
        if (!C2792a.g() || i10 == -1) {
            return;
        }
        switch (i10) {
            case R.string.fg9 /* 2132018603 */:
                i11 = R.string.gtu;
                break;
            case R.string.gar /* 2132020436 */:
                i11 = R.string.gts;
                break;
            case R.string.gas /* 2132020437 */:
                i11 = R.string.gtw;
                break;
            case R.string.gdo /* 2132020688 */:
                i11 = R.string.gtv;
                break;
            case R.string.gge /* 2132020860 */:
                i11 = R.string.gtt;
                break;
            default:
                i11 = -1;
                break;
        }
        if (i11 != -1) {
            b4.c(getActivity(), i11, false);
            Ib.i iVar = new Ib.i();
            iVar.f3746a = "key_common_tips";
            Ib.g gVar = new Ib.g();
            gVar.f3742a = new LinkedHashMap();
            gVar.b = new LinkedHashMap();
            gVar.e = new LinkedHashMap();
            iVar.b = gVar;
            iVar.a(new Lb.a("mic_audio_tips", "mic_external_tip"));
            iVar.d();
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportAiAudioNew", type = 0)
    @SuppressLint({"ResourceType"})
    public void alertAiAudioNewDescTip(String str, int i10, @StringRes int i11, long j10) {
        if ((i10 == 0 || str.equals(this.mShortDurationDescriptionTip)) && i11 > 0) {
            if (i10 == 0 && !this.mShortDurationDescriptionTip.equals("unknow")) {
                this.mShortDurationDescriptionTip = "unknow";
                removeViewToTipLayout(getRecommendTip());
            }
            this.mHandler.removeCallbacks(this.mAlertRecommendDescRunable);
            if (i10 != 0) {
                if (getResources().getString(i11).equals(getRecommendTip().getText())) {
                    this.mShortDurationDescriptionTip = "unknow";
                    removeViewToTipLayout(getRecommendTip());
                    return;
                }
                return;
            }
            this.mShortDurationDescriptionTip = str;
            getRecommendTip().setText(i11);
            getRecommendTip().setContentDescription(getString(i11));
            addViewToTipLayout(getRecommendTip());
            if (j10 >= 0) {
                ((v) this.mAlertRecommendDescRunable).getClass();
                this.mHandler.postDelayed(this.mAlertRecommendDescRunable, j10);
            }
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportAiAudioNew", type = 0)
    public void alertAiAudioSingleBGHint(int i10, int i11) {
        if (i10 != 0) {
            removeViewToToastLayout(getAiAudioSingleBGTip());
            return;
        }
        getAiAudioSingleBGTip().setBGColor(alertTintColor());
        getAiAudioSingleBGTip().setText(getString(i11));
        getAiAudioSingleBGTip().setContentDescription(getString(i11));
        getAiAudioSingleBGTip().setTextColor(alterTextColor());
        addViewToToastLayout(getAiAudioSingleBGTip());
        AudioManager audioManager = (AudioManager) Global.getApplication().getSystemService("audio");
        boolean z4 = audioManager.getMode() == 3 || audioManager.getMode() == 2;
        String str = this.TAG;
        StringBuilder sbH = A.P.h("AiAudioSingle.enable = ", ", getMode = ", z4);
        sbH.append(audioManager.getMode());
        Log.d(str, sbH.toString(), new Object[0]);
        if (z4) {
            b4.c(Global.getApplication(), R.string.gk8, false);
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportAiAudioNew", type = 0)
    @SuppressLint({"ResourceType"})
    public void alertAiAudioSingleDescTip(String str, int i10, @StringRes int i11, long j10) {
        if ((i10 == 0 || str.equals(this.mShortDurationDescriptionTip)) && i11 > 0) {
            if (i10 == 0 && !this.mShortDurationDescriptionTip.equals("unknow")) {
                this.mShortDurationDescriptionTip = "unknow";
                removeViewToTipLayout(getRecommendTip());
            }
            this.mHandler.removeCallbacks(this.mAlertRecommendDescRunable);
            if (i10 != 0) {
                if (getResources().getString(i11).equals(getRecommendTip().getText())) {
                    this.mShortDurationDescriptionTip = "unknow";
                    removeViewToTipLayout(getRecommendTip());
                    return;
                }
                return;
            }
            this.mShortDurationDescriptionTip = str;
            getRecommendTip().setText(i11);
            getRecommendTip().setContentDescription(getString(i11));
            addViewToTipLayout(getRecommendTip());
            if (j10 >= 0) {
                ((v) this.mAlertRecommendDescRunable).getClass();
                this.mHandler.postDelayed(this.mAlertRecommendDescRunable, j10);
            }
        }
    }

    public void alertAiEnhancedVideoHint(int i10, int i11) {
        if (i10 != 0) {
            removeViewToToastLayout(getAiEnhancedVideoTip());
            return;
        }
        getAiEnhancedVideoTip().setText(getString(i11));
        getAiEnhancedVideoTip().setContentDescription(getString(i11));
        getAiEnhancedVideoTip().setBGColor(alertTintColor());
        getAiEnhancedVideoTip().setTextColor(alterTextColor());
        addViewToToastLayout(getAiEnhancedVideoTip());
    }

    @JacocoIgnore(ignore = false, key = "isSupportAudioMapMove", type = 0)
    public void alertAudioMap(int i10) {
        animateViews(i10 == 0 ? 1 : -1, false, (View) this.mAudioGraphContainer);
        AudioMapMove audioMapMove = getAudioMapMove();
        if (audioMapMove != null) {
            audioMapMove.setContentDescription(getString(R.string.g57));
        }
        VolumeControlPanel volumeControlPanel = getVolumeControlPanel();
        if (volumeControlPanel != null) {
            volumeControlPanel.setContentDescription(getString(R.string.g56));
        }
        checkDependingVisible();
        updateEndGravityTip();
    }

    @JacocoIgnore(ignore = false, key = "isSupportAiAudioNew", type = 0)
    public void alertAudioZoomIndicator(boolean z4) {
        com.android.camera.module.J j10;
        boolean z7 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (D.a.b()) {
            getAudioZoomHorn().setColorFilter(com.android.camera.data.data.o.x());
            if (z4) {
                removeViewToTipLayout(getAudioZoomLayout());
                return;
            }
            if (C2792a.g() || (j10 = ((ActivityBase) getActivity()).Si().f18266i) == null || !j10.getModuleState().w()) {
                return;
            }
            VideoModule videoModule = j10 instanceof VideoModule ? (VideoModule) j10 : null;
            if (videoModule != null && videoModule.isNeedAlertAudioZoomIndicator()) {
                if (this.mAudioZoomIndicator == null) {
                    this.mAudioZoomIndicator = (AudioZoomIndicator) getAudioZoomLayout().findViewById(R.id.audio_zoom_indicator_view);
                }
                Range range = (Range) a4.c.impl().map(new A3.U(8)).orElse(L5.b.f4757a);
                this.mAudioZoomIndicator.a(((Float) range.getLower()).floatValue(), ((Float) range.getUpper()).floatValue(), ((Float) a4.c.impl().map(new C0737w0(17)).orElse(Float.valueOf(1.0f))).floatValue());
                if (this.mTopTipLayout.indexOfChild(getAudioZoomLayout()) == -1 || getAudioZoomLayout().getVisibility() != 0) {
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 1;
                    addViewToTipLayout(getAudioZoomLayout(), false, 300, 200, layoutParams, -1);
                    getAudioZoomLayout().setScaleX(Xb.I.b(getContext()) ? -1.0f : 1.0f);
                }
            }
        }
    }

    @JacocoIgnore(ignore = false, key = "isRemoteOnlineSupported", type = 0)
    public void alertCastVideoHint(int i10, int i11) {
        AlphaAnimation alphaAnimation;
        ImageView manualParameterDescriptionTip = getManualParameterDescriptionTip();
        BGTintTextView castVideoTip = getCastVideoTip();
        if (i10 != 0) {
            removeViewToToastLayout(castVideoTip);
            if (manualParameterDescriptionTip != null) {
                manualParameterDescriptionTip.setVisibility(8);
            }
            Log.d(this.TAG, "camerapicker:alertcastVideoHint：gone", new Object[0]);
            return;
        }
        castVideoTip.setText(getString(i11));
        castVideoTip.setContentDescription(getString(i11));
        castVideoTip.setBGColor(alertTintColor());
        castVideoTip.setTextColor(alterTextColor());
        addViewToToastLayout(castVideoTip);
        if (manualParameterDescriptionTip != null) {
            manualParameterDescriptionTip.setVisibility(0);
        }
        TextView textView = this.mAlertRecordingText;
        if (textView != null && (alphaAnimation = this.mBlingAnimation) != null) {
            textView.startAnimation(alphaAnimation);
        }
        Log.d(this.TAG, "camerapicker:alertcastVideoHint：show", new Object[0]);
    }

    @JacocoIgnore(ignore = false, key = "isSupportDualVideoCameraChoose", type = 0)
    public void alertDualVideoHint(int i10, int i11, boolean z4) {
        if (i10 != 0) {
            removeViewToToastLayout(getDualVideoTip());
            return;
        }
        getDualVideoTip().setSemicircleRectStyle(true);
        getDualVideoTip().setBGColor(alertTintColor());
        getDualVideoTip().setText(getString(i11));
        getDualVideoTip().setContentDescription(getString(i11));
        getDualVideoTip().setTextColor(alterTextColor());
        addViewToToastLayout(getDualVideoTip());
        this.mHandler.removeCallbacks(this.mDualVideoTipHideRunnable);
        if (z4) {
            this.mHandler.postDelayed(this.mDualVideoTipHideRunnable, com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportPresentationDisplay", type = 0)
    public void alertESPFeatureTip(boolean z4) {
        ColorImageView eSPFeatureTip = getESPFeatureTip();
        if (eSPFeatureTip != null) {
            if (this.mIsVideoRecording && z4) {
                return;
            }
            if (z4 || eSPFeatureTip.getVisibility() == 0) {
                boolean zI = com.android.camera.data.data.j.I();
                if (z4) {
                    eSPFeatureTip.setColorFilter(zI ? com.android.camera.data.data.o.x() : -1);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(getString(R.string.g6z));
                    sb2.append(ab.b);
                    sb2.append(getString(zI ? R.string.et8 : R.string.eqs));
                    eSPFeatureTip.setContentDescription(sb2.toString());
                }
                if (!z4) {
                    eSPFeatureTip.setVisibility(8);
                } else if (eSPFeatureTip.getVisibility() != 0) {
                    eSPFeatureTip.setVisibility(0);
                    ViewCompat.setAlpha(eSPFeatureTip, 0.0f);
                    ViewCompat.animate(eSPFeatureTip).alpha(1.0f).setDuration(320L).start();
                }
            }
        }
    }

    public void alertFaceDetect(boolean z4, int i10) {
        if (!z4) {
            if (getPermanentTip().getVisibility() != 8) {
                this.mTopTipLayout.removeCallbacks(this.mAlertTopHintHideRunnable);
                removeViewToTipLayout(getPermanentTip());
                return;
            }
            return;
        }
        getPermanentTip().setText(i10);
        getPermanentTip().setContentDescription(getString(i10));
        getPermanentTip().setBGColor(alertTintColor());
        getPermanentTip().setTextColor(alterTextColor());
        getPermanentTip().setVisibility(0);
        addViewToTipLayout(getPermanentTip());
    }

    @JacocoIgnore(ignore = false, key = "isSupportFastMotionMode", type = 0)
    public void alertFastmotionIndicator(int i10, String str, String str2, String str3, boolean z4) {
        if (this.mFastmotionIndicatorView.getVisibility() == 8 && i10 == 8) {
            return;
        }
        if (i10 == 0 && z4) {
            this.mFastmotionIndicatorView.setVisibility(i10);
            ViewCompat.setAlpha(this.mFastmotionIndicatorView, 0.0f);
            ViewCompat.animate(this.mFastmotionIndicatorView).alpha(1.0f).setDuration(320L).start();
        } else {
            this.mFastmotionIndicatorView.setVisibility(i10);
        }
        if (i10 == 0) {
            this.mFastmotionIndicatorView.a(str, str2, str3, false, true);
        }
        updateEndGravityTip();
    }

    @JacocoIgnore(ignore = false, key = "!isSupportThemeCV", type = 0)
    public void alertFastmotionProTip(String str, String str2, String str3, boolean z4, boolean z7) {
        removeViewToTipLayout(getZoomTip());
        removeFastmotionTipResetRunnable();
        getFastmotionProTipTitle().setText(str);
        if (z4) {
            getFastmotionProIndicatorView().setVisibility(0);
            getFastmotionProIndicatorView().a(str2, "", str3, z7, false);
            getFastmotionProTipSpeedDesc().setVisibility(8);
            getFastmotionProTipSaveTime().setVisibility(8);
        } else {
            getFastmotionProIndicatorView().setVisibility(8);
            getFastmotionProTipSpeedDesc().setVisibility(0);
            getFastmotionProTipSaveTime().setVisibility(0);
            getFastmotionProTipSpeedDesc().setText(str2);
            getFastmotionProTipSaveTime().setText(str3);
        }
        this.mFastmotionTipContentDescription = A.B2.g(str, str2, str3);
        this.mHandler.postDelayed(this.mFastmotionTipAnnounceRunnable, 500L);
        this.mHandler.postDelayed(this.mFastmotionTipToResetRunnable, 1000L);
        if (this.mTopTipLayout.indexOfChild(getFastmotionProTip()) == -1 || getFastmotionProTip().getVisibility() != 0) {
            addViewToTipLayout(getFastmotionProTip());
        }
    }

    @JacocoIgnore(ignore = false, key = "!isSupportThemeCV", type = 0)
    public void alertFastmotionTip(String str, String str2) {
        removeViewToTipLayout(getZoomTip());
        removeFastmotionTipResetRunnable();
        TextView fastmotionTipTitle = getFastmotionTipTitle();
        if (fastmotionTipTitle != null) {
            fastmotionTipTitle.setText(str);
        }
        TextView fastmotionTipDesc = getFastmotionTipDesc();
        if (fastmotionTipDesc != null) {
            fastmotionTipDesc.setText(str2);
        }
        this.mFastmotionTipContentDescription = androidx.concurrent.futures.a.g(str, str2);
        this.mHandler.postDelayed(this.mFastmotionTipAnnounceRunnable, 500L);
        this.mHandler.postDelayed(this.mFastmotionTipToResetRunnable, 1000L);
        if (this.mTopTipLayout.indexOfChild(getFastmotionTip()) == -1 || getFastmotionTip().getVisibility() != 0) {
            addViewToTipLayout(getFastmotionTip());
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void alertFlash(int i10, String str) {
        int valueDisplaySecondString;
        Drawable drawable;
        int i11;
        if (i10 == 0) {
            str.getClass();
            switch (str) {
                case "1":
                    i11 = 1;
                    break;
                case "2":
                    if (!Z.a.f().K()) {
                        i11 = 2;
                        break;
                    } else {
                        i11 = -1;
                        break;
                    }
                    break;
                case "107":
                    this.mAlertImageType = -1;
                    i11 = 5;
                    break;
            }
            if (this.mAlertImageType == i11) {
                return;
            }
            this.mAlertImageType = i11;
            Drawable drawable2 = getResources().getDrawable(R.drawable.toast_top_tip_bg);
            DrawableCompat.setTint(drawable2, alertTintColor());
            getToastTipFlash().setBackground(drawable2);
            if (C0628t2.f402f.d && isAdded()) {
                getToastTipFlash().setAccessibilityDelegate(new o());
            }
            if (i11 == 1) {
                getToastTipFlash().setImageResource(R.drawable.ic_alert_flash_cv);
                getToastTipFlash().setContentDescription(getString(R.string.ers));
                addViewToToastLayout(getToastTipFlash(), true, 0);
            } else if (i11 == 2) {
                getToastTipFlash().setImageResource(R.drawable.ic_alert_flash_torch_cv);
                getToastTipFlash().setContentDescription(getString(R.string.erv));
                addViewToToastLayout(getToastTipFlash(), true, 0);
            } else {
                if (i11 == 5) {
                    removeViewToToastLayout(getToastTipFlash(), false);
                    valueDisplaySecondString = ((com.android.camera.data.data.c) Z.a.a().v(C1287a0.class)).getValueDisplaySecondString(this.mCurrentMode);
                    removeViewToToastLayout(getToastTipFlash());
                    alertTopFlashHint(valueDisplaySecondString != -1 ? 0 : 8, valueDisplaySecondString, com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
                    drawable = getToastTipFlash().getDrawable();
                    if (drawable == null) {
                        DrawableCompat.setTint(drawable, alterTextColor());
                        return;
                    }
                    return;
                }
                removeViewToToastLayout(getToastTipFlash());
            }
        } else {
            int i12 = this.mAlertImageType;
            if (i12 != 2 && i12 != 1 && i12 != 5) {
                alertTopFlashHint(8, -1, com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
                return;
            } else {
                this.mAlertImageType = -1;
                removeViewToToastLayout(getToastTipFlash());
            }
        }
        valueDisplaySecondString = -1;
        removeViewToToastLayout(getToastTipFlash());
        alertTopFlashHint(valueDisplaySecondString != -1 ? 0 : 8, valueDisplaySecondString, com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
        drawable = getToastTipFlash().getDrawable();
        if (drawable == null) {
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportFrontSoftLightAdjust", type = 2)
    public void alertFlashFrontAdjustLayoutClear() {
        if (this.mTopTipSoftlightLayout.getVisibility() == 0) {
            clearSoftLightSwitch();
        }
        if (this.mTopTipLayout.getChildCount() > 0) {
            this.mTopTipLayout.setTranslationY(0.0f);
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportFrontSoftLightAdjust", type = 2)
    public boolean alertFlashFrontAdjustLayoutIsShow() {
        ViewGroup viewGroup = this.mTopTipSoftlightLayout;
        return viewGroup != null && viewGroup.getVisibility() == 0;
    }

    @SuppressLint({"ResourceType"})
    public void alertFocusViewDescTip(String str, int i10, @StringRes int i11, long j10) {
        if ((i10 == 0 || str.equals(this.mShortDurationDescriptionTip)) && i11 > 0) {
            if (i10 == 0 && !this.mShortDurationDescriptionTip.equals("unknow")) {
                this.mShortDurationDescriptionTip = "unknow";
                removeViewToTipLayout(getRecommendTip());
            }
            this.mHandler.removeCallbacks(this.mAlertRecommendDescRunable);
            if (i10 != 0) {
                if (getResources().getString(i11).equals(getRecommendTip().getText())) {
                    this.mShortDurationDescriptionTip = "unknow";
                    removeViewToTipLayout(getRecommendTip());
                    return;
                }
                return;
            }
            this.mShortDurationDescriptionTip = str;
            getRecommendTip().setText(i11);
            getRecommendTip().setContentDescription(getString(i11));
            addViewToTipLayout(getRecommendTip());
            if (j10 >= 0) {
                ((v) this.mAlertRecommendDescRunable).getClass();
                this.mHandler.postDelayed(this.mAlertRecommendDescRunable, j10);
            }
        }
    }

    public void alertFriendDisplayDeviceNameTip(String str, int i10, String str2, boolean z4) {
        if (i10 == 0 || str.equals(this.mShortDurationDescriptionTip)) {
            TextView friendModeTip = getFriendModeTip();
            if (i10 == 0 && !this.mShortDurationDescriptionTip.equals("unknow")) {
                this.mShortDurationDescriptionTip = "unknow";
                removeViewToTipLayout(friendModeTip);
                removeViewToTipLayout(getZoomTip());
            }
            this.mHandler.removeCallbacks(this.mAlertRecommendDescRunable);
            if (i10 != 0) {
                friendModeTip.setBackgroundTintList(null);
                this.mShortDurationDescriptionTip = "unknow";
                removeViewToTipLayout(friendModeTip);
                removeViewToTipLayout(getZoomTip());
                return;
            }
            this.mShortDurationDescriptionTip = str;
            friendModeTip.setText(str2);
            friendModeTip.setContentDescription(str2);
            if (z4) {
                friendModeTip.setBackgroundTintList(null);
            } else {
                friendModeTip.setBackgroundTintList(ColorStateList.valueOf(Y.d.f10231c.a(R.color.setup_wizard_connection_error_text_color, true)));
            }
            addViewToTipLayout(friendModeTip);
        }
    }

    public void alertHistogram(int i10) {
        animateViews(i10 == 0 ? 1 : -1, false, (View) this.mLightGraphRootContainer);
        this.mLightGraphRootContainer.setContentDescription(getString(R.string.g38));
        checkDependingVisible();
        updateEndGravityTip();
    }

    @JacocoIgnore(ignore = false, key = "isLightingVersion1", type = 2)
    public void alertLightingTip(int i10) {
        int lightingRes = parseLightingRes(i10);
        if (lightingRes == -1) {
            alertRecommendTipHint(8, lightingRes, -1L);
        } else {
            alertRecommendTipHint(0, lightingRes, -1L);
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportMacroMode", type = 0)
    public void alertMacroModeHint(int i10, int i11, boolean z4) {
        if (i10 != 0) {
            removeViewToToastLayout(getMacroModeTip());
            return;
        }
        getMacroModeTip().setBGColor(alertTintColor());
        getMacroModeTip().setText(getString(i11));
        getMacroModeTip().setContentDescription(getString(i11));
        addViewToToastLayout(getMacroModeTip());
        this.mHandler.removeCallbacks(this.mMacroModeTipHideRunnable);
        if (z4) {
            this.mHandler.postDelayed(this.mMacroModeTipHideRunnable, com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
        }
    }

    public void alertMasterMusicTip(int i10, boolean z4) {
        getLiveMasterMusicHintLayout();
        this.mLiveMasterMusicTipLayout.setAlpha(z4 ? 0.4f : 1.0f);
        M.i.d(this.mLiveMasterMusicTipLayout);
        if (i10 != 0) {
            removeViewToTipLayout(this.mLiveMasterMusicTipLayout);
            return;
        }
        String str = com.android.camera.data.data.s.a()[1];
        if (TextUtils.isEmpty(str)) {
            this.mLiveMasterMusiHintText.setText(getString(R.string.fq7));
        } else {
            this.mLiveMasterMusiHintText.setText(str);
        }
        if (TextUtils.isEmpty(str) && z4) {
            removeViewToTipLayout(this.mLiveMasterMusicTipLayout);
            return;
        }
        if (TextUtils.isEmpty(str) || z4) {
            this.mLiveMasterMusicClose.setVisibility(8);
            this.mLiveMasterMusiHintText.setPadding(0, 0, getResources().getDimensionPixelSize(R.dimen.c41), 0);
        } else {
            this.mLiveMasterMusicClose.setVisibility(0);
            this.mLiveMasterMusiHintText.setPadding(0, 0, 0, 0);
        }
        addViewToTipLayout(this.mLiveMasterMusicTipLayout, false, 300, 200, new LinearLayout.LayoutParams(-2, -2), -1);
    }

    @JacocoIgnore(ignore = false, key = "isSupportMotionDetectionEnable", type = 2)
    public void alertMotionDetectionHint(int i10, String str) {
        if (i10 != 0) {
            this.mHandler.post(new c());
            return;
        }
        getRecommendTip().setText(str);
        getRecommendTip().setContentDescription(str);
        addViewToTipLayout(getRecommendTip());
        getRecommendTip().setMaxWidth(Integer.MAX_VALUE);
        this.mHandler.removeCallbacks(this.mAlertRecommendDescRunable);
    }

    public void alertMusicClose(boolean z4) {
        getLiveMusicHintLayout();
        ImageView imageView = this.mLiveMusicClose;
        if (imageView != null) {
            if (z4) {
                imageView.setAlpha(1.0f);
                M.i.n(getLiveMusicHintLayout());
            } else {
                imageView.setAlpha(0.4f);
                M.i.d(getLiveMusicHintLayout());
            }
        }
    }

    public void alertMusicTip(int i10, String str) {
        if (i10 != 0 || TextUtils.isEmpty(str)) {
            removeViewToTipLayout(getLiveMusicHintLayout());
            return;
        }
        getLiveMusicHintLayout();
        this.mLiveMusiHintText.setText(str);
        addViewToTipLayout(getLiveMusicHintLayout());
        if (isLiveRecording()) {
            return;
        }
        alertMusicClose(true);
    }

    public void alertParameterDescriptionTip(int i10, boolean z4) {
        int i11;
        ImageView manualParameterDescriptionTip = getManualParameterDescriptionTip();
        if (!this.mIsVideoRecording && manualParameterDescriptionTip != null) {
            if (i10 == 0 && manualParameterDescriptionTip.getVisibility() != 0) {
                S3.j.impl().ifPresent(new C1520g(this, 1));
            } else if (i10 != 0 && manualParameterDescriptionTip.getVisibility() == 0) {
                S3.j.impl().ifPresent(new V1.p(8));
            }
            manualParameterDescriptionTip.setVisibility(i10);
            Log.d(this.TAG, C0644w3.i("camerapicker:alertParameterDescriptionTip：visible   ", i10), new Object[0]);
        }
        Log.d(this.TAG, "camerapicker:alertParameterDescriptionTip->DESCRIPTION_NORMAL:change imageView", new Object[0]);
        g.a parameterDescriptionTip = TopBarUtils.getParameterDescriptionTip();
        parameterDescriptionTip.getClass();
        r2.h hVarUpdateResource = parameterDescriptionTip.f27828c.updateResource(this.mCurrentMode);
        if (manualParameterDescriptionTip != null) {
            if (isVideoCastIntent()) {
                int dimensionPixelOffset = getContext().getResources().getDimensionPixelOffset(R.dimen.dqw);
                manualParameterDescriptionTip.setImageResource(R.drawable.ic_config_video_cast_camera_picker);
                ((LinearLayout.LayoutParams) manualParameterDescriptionTip.getLayoutParams()).topMargin = dimensionPixelOffset;
            } else {
                manualParameterDescriptionTip.setImageResource(hVarUpdateResource.f27833a);
                manualParameterDescriptionTip.setBackgroundResource(hVarUpdateResource.d);
                if (Y.a.f10219f.b) {
                    Y.d.f10231c.f(manualParameterDescriptionTip, R.color.vector_picker, true);
                }
                ((LinearLayout.LayoutParams) manualParameterDescriptionTip.getLayoutParams()).topMargin = 0;
            }
        }
        Log.d(this.TAG, "camerapicker:alertParameterDescriptionTip->DESCRIPTION_FILTER:change imageView", new Object[0]);
        if (manualParameterDescriptionTip != null && i10 == 0 && (i11 = hVarUpdateResource.f27835f) > 0) {
            manualParameterDescriptionTip.setContentDescription(getString(i11));
        }
        if ((i10 != 0 || manualParameterDescriptionTip == null || manualParameterDescriptionTip.getVisibility() != 0 || manualParameterDescriptionTip.getAlpha() <= 0.0f) && manualParameterDescriptionTip != null && i10 == 0 && z4) {
            ViewCompat.setAlpha(manualParameterDescriptionTip, 0.0f);
            ViewCompat.animate(manualParameterDescriptionTip).alpha(1.0f).setDuration(320L).start();
        }
    }

    public void alertParameterResetTip(boolean z4, int i10, @StringRes int i11, int i12, boolean z7) {
        ImageView manualParameterResetTip = getManualParameterResetTip();
        if (manualParameterResetTip == null || manualParameterResetTip.getVisibility() == i10 || this.mIsVideoRecording) {
            return;
        }
        if (i10 == 0 && z7) {
            manualParameterResetTip.setVisibility(i10);
            ViewCompat.setAlpha(manualParameterResetTip, 0.0f);
            ViewCompat.animate(manualParameterResetTip).alpha(1.0f).setDuration(320L).start();
        } else {
            manualParameterResetTip.setVisibility(i10);
        }
        if (i10 == 0) {
            manualParameterResetTip.setContentDescription(getString(i11));
            if (z4) {
                return;
            }
            G4.a.c(167, "reset_params_show", "none");
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportedColorEnhance", type = 2)
    public void alertProColourHint(int i10, int i11) {
        if (i10 != 0) {
            removeViewToToastLayout(getProColourTip());
            return;
        }
        getProColourTip().setText(getString(i11));
        getProColourTip().setContentDescription(getString(i11));
        getProColourTip().setBGColor(alertTintColor());
        getProColourTip().setTextColor(alterTextColor());
        addViewToToastLayout(getProColourTip());
    }

    @JacocoIgnore(ignore = false, key = "isSupportQVGA", type = 0)
    public void alertQvgaHint(int i10, int i11) {
        if (i10 != 0) {
            removeViewToToastLayout(getQvgaHintView());
            return;
        }
        getQvgaHintView().setText(getString(i11));
        getQvgaHintView().setContentDescription(getString(i11));
        addViewToToastLayout(getQvgaHintView());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @SuppressLint({"ResourceType"})
    public void alertRecommendDescTip(String str, int i10, @StringRes int i11, long j10) {
        if ((i10 == 0 || str.equals(this.mShortDurationDescriptionTip)) && i11 > 0) {
            if (i10 == 0 && !this.mShortDurationDescriptionTip.equals(str) && !this.mShortDurationDescriptionTip.equals("unknow")) {
                this.mShortDurationDescriptionTip = "unknow";
                removeViewToTipLayout(getRecommendTip());
            }
            this.mHandler.removeCallbacks(this.mAlertRecommendDescRunable);
            if (i10 != 0) {
                if (getResources().getString(i11).equals(getRecommendTip().getText())) {
                    this.mShortDurationDescriptionTip = "unknow";
                    removeViewToTipLayout(getRecommendTip());
                    return;
                }
                return;
            }
            this.mShortDurationDescriptionTip = str;
            getRecommendTip().setText(i11);
            getRecommendTip().setContentDescription(getString(i11));
            addViewToTipLayout(getRecommendTip());
            if (j10 >= 0) {
                ((v) this.mAlertRecommendDescRunable).getClass();
                this.mHandler.postDelayed(this.mAlertRecommendDescRunable, j10);
            }
        }
    }

    public void alertRecommendModeSwitchTipHint(int i10, String str, long j10) {
        this.mHandler.removeCallbacks(this.mAlertModeSwitchRunable);
        TextView recommendModeSwitchTip = getRecommendModeSwitchTip();
        if (i10 != 0) {
            removeViewToTipLayout(recommendModeSwitchTip);
            return;
        }
        recommendModeSwitchTip.setText(str);
        recommendModeSwitchTip.setContentDescription(str);
        addViewToTipLayout(recommendModeSwitchTip);
        if (j10 >= 0) {
            this.mHandler.postDelayed(this.mAlertModeSwitchRunable, j10);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void alertRecommendTipHint(final int i10, final String str, final long j10) {
        Runnable runnable = new Runnable() { // from class: com.android.camera.fragment.top.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f14924a.lambda$alertRecommendTipHint$34(i10, str, j10);
            }
        };
        if (Xb.G.c()) {
            runnable.run();
        } else {
            this.mHandler.post(runnable);
        }
    }

    public void alertRecommendTipHintDown(int i10, String str, long j10) {
        this.mHandler.removeCallbacks(this.mAlertAiDetectTipHitRunable);
        if (i10 != 0) {
            removeViewToTipLayout(getRecommendTip());
            return;
        }
        getRecommendTip().setText(str);
        getRecommendTip().setContentDescription(str);
        addViewToTipLayout(getRecommendTip(), true, 300, 200, null, -1, true);
        if (j10 >= 0) {
            this.mHandler.postDelayed(this.mAlertAiDetectTipHitRunable, j10);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void alertRecommendTipHintIfAccessible(final int i10, final String str, final long j10) {
        if (isAdded()) {
            Runnable runnable = new Runnable() { // from class: com.android.camera.fragment.top.h
                @Override // java.lang.Runnable
                public final void run() {
                    this.f14928a.lambda$alertRecommendTipHintIfAccessible$35(i10, str, j10);
                }
            };
            if (Xb.G.c()) {
                runnable.run();
            } else {
                this.mHandler.post(runnable);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x014f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void alertSlideSwitchLayout(boolean z4, int i10) {
        s0 s0VarI = Z.a.i();
        W0 w0A = Z.a.a();
        m mVar = null;
        com.android.camera.data.data.c cVar = null;
        mVar = null;
        boolean z7 = false;
        if (z4) {
            if (i10 != 188) {
                if (i10 == 228) {
                    getSlideSwitchButton().setChildWidth(getResources().getDimensionPixelOffset(R.dimen.dj8));
                    getSlideSwitchButton().setChildHeight(getResources().getDimensionPixelOffset(R.dimen.dkr));
                    getSlideSwitchButton().setmChildMargin(getResources().getDimensionPixelOffset(R.dimen.dks));
                    getSlideSwitchButton().setSemicircleRectStyle(true);
                    cVar = (com.android.camera.data.data.c) s0VarI.v(ComponentRunningTiltValue.class);
                } else if (i10 != 514) {
                    if (i10 == 221) {
                        MiThemeOperationTopAlertInterface.TopAlertUiData topAlertUiData = MiThemeCompat.getImpl().getOperationTopAlert().getTopAlertUiData(getContext(), this.mCurrentMode);
                        getSlideSwitchButton().setChildWidth(topAlertUiData.childWidth);
                        getSlideSwitchButton().setChildHeight(topAlertUiData.childHeight);
                        getSlideSwitchButton().setmChildMargin(getResources().getDimensionPixelOffset(R.dimen.dks));
                        getSlideSwitchButton().setSemicircleRectStyle(topAlertUiData.isSemicircleRectStyle);
                        cVar = (com.android.camera.data.data.c) w0A.v(C1333y.class);
                    } else if (i10 == 222) {
                        cVar = (com.android.camera.data.data.c) s0VarI.v(C2289B.class);
                        getSlideSwitchButton().setSemicircleRectStyle(true);
                    }
                } else {
                    if (isSlideSwitchButtonShowing() || Z3.a.h()) {
                        return;
                    }
                    getSlideSwitchButton().setNormalColor(Y.a.f10219f.b ? Y.d.f10231c.a(R.color.top_alert_slide_switch_normal_color, true) : 0);
                    getSlideSwitchButton().setChildWidth(getResources().getDimensionPixelOffset(R.dimen.dkt));
                    getSlideSwitchButton().setChildHeight(getResources().getDimensionPixelOffset(R.dimen.dkr));
                    getSlideSwitchButton().setmChildMargin(getResources().getDimensionPixelOffset(R.dimen.dks));
                    getSlideSwitchButton().setSemicircleRectStyle(true);
                    cVar = (com.android.camera.data.data.c) s0VarI.v(C2309k.class);
                }
                getSlideSwitchButton().setType(i10);
                getSlideSwitchButton().setIndicatorColor(getResources().getColor(R.color.white));
                if (z7) {
                    getSlideSwitchButton().setNormalColor(Y.d.f10231c.a(R.color.top_alert_slide_switch_normal_color, true));
                }
                getSlideSwitchButton().k(cVar, i10, z7);
                mVar = new m();
                getActivity().runOnUiThread(this.mShowSlideSwitchLayout);
            } else {
                cVar = (com.android.camera.data.data.c) w0A.v(C1300h.class);
            }
            z7 = true;
            getSlideSwitchButton().setType(i10);
            getSlideSwitchButton().setIndicatorColor(getResources().getColor(R.color.white));
            if (z7) {
            }
            getSlideSwitchButton().k(cVar, i10, z7);
            mVar = new m();
            getActivity().runOnUiThread(this.mShowSlideSwitchLayout);
        } else {
            this.mTopTipLayout.removeCallbacks(this.mShowSlideSwitchLayout);
            if (i10 == 221) {
                removeViewToTipLayout(getSlideSwitchButton(), false);
            } else {
                removeViewToTipLayout(getSlideSwitchButton());
            }
        }
        getSlideSwitchButton().setSlideSwitchListener(mVar);
    }

    @SuppressLint({"ResourceType"})
    public void alertSmartCompositionTip(int i10, @StringRes int i11) {
        TextView smartCompositionTip;
        if (i11 <= 0 || !isAdded() || this.mTopTipLayout == null || (smartCompositionTip = getSmartCompositionTip()) == null) {
            return;
        }
        boolean z4 = this.mTopTipLayout.indexOfChild(smartCompositionTip) != -1;
        boolean z7 = smartCompositionTip.getVisibility() == 0;
        String string = getString(i11);
        String str = (String) smartCompositionTip.getText();
        if (i10 == 0 && z4 && z7) {
            if (TextUtils.equals(string, str)) {
                return;
            }
            smartCompositionTip.setText(string);
            smartCompositionTip.setContentDescription(string);
            return;
        }
        if (i10 != 0) {
            removeViewToTipLayout(smartCompositionTip);
            return;
        }
        smartCompositionTip.setText(i11);
        smartCompositionTip.setContentDescription(getString(i11));
        addViewToTipLayout(smartCompositionTip);
    }

    @JacocoIgnore(ignore = false, key = "isSupportFrontSoftLightAdjust", type = 2)
    public void alertSoftlightCapsuleSwitchView(boolean z4, boolean z7) {
        if (z4) {
            if (this.mSoftlightAdjustView == null) {
                this.mSoftlightAdjustView = initSoftlightCapsuleView();
            }
            com.android.camera.data.data.c cVar = (com.android.camera.data.data.c) Z.a.a().v(C1287a0.class);
            if (cVar.getItems().isEmpty()) {
                return;
            } else {
                showSoftLightSwitch(cVar, z7);
            }
        } else {
            clearSoftLightSwitch();
        }
        if (this.mTopTipLayout.getChildCount() > 0) {
            this.mTopTipLayout.setTranslationY((!z4 || isBothLandscapeMode() || isLeftLandscapeMode() || isLandScape()) ? 0.0f : getContext().getResources().getDimension(R.dimen.dit));
        }
    }

    public void alertSubtitleHint(int i10, int i11) {
        if (i10 != 0) {
            removeViewToToastLayout(getSubtitleTip());
            return;
        }
        getSubtitleTip().setText(getString(i11));
        getSubtitleTip().setContentDescription(getString(i11));
        getSubtitleTip().setBGColor(alertTintColor());
        getSubtitleTip().setTextColor(alterTextColor());
        addViewToToastLayout(getSubtitleTip());
    }

    public void alertSwitchTip(String str, int i10, int i11, String str2, long j10) {
        if (i10 == 0 || str.equals(this.mShortDurationToastTip)) {
            if (i10 == 0 && !this.mShortDurationToastTip.equals("unknow")) {
                this.mShortDurationToastTip = "unknow";
                removeViewToToastLayout(getToastSwitchTip());
            }
            LinearLayout toastTopTipLayout = getToastTopTipLayout();
            if (C3290b.b() || i10 != 0 || toastTopTipLayout == null || toastTopTipLayout.getChildCount() < 4 || j10 <= 0) {
                getToastSwitchTip().setTag(Integer.valueOf(i11));
                if (str.equals("hdr")) {
                    getToastSwitchTip().setContentDescription(getString(R.string.esc));
                } else {
                    getToastSwitchTip().setContentDescription(str2);
                }
                getToastSwitchTip().setBGColor(alertTintColor());
                this.mHandler.removeCallbacks(this.mViewHideRunnable);
                if (i10 != 0) {
                    this.mShortDurationToastTip = "unknow";
                    removeViewToToastLayout(getToastSwitchTip());
                    return;
                }
                this.mShortDurationToastTip = str;
                getToastSwitchTip().setText(str2);
                getToastSwitchTip().setTextColor(alterTextColor());
                addViewToToastLayout(getToastSwitchTip());
                if (j10 > 0) {
                    this.mHandler.postDelayed(this.mViewHideRunnable, j10);
                }
            }
        }
    }

    public void alertTimerBurstHint(int i10, int i11, boolean z4) {
        if (i10 != 0) {
            removeViewToToastLayout(getTimerBurstTip());
            return;
        }
        getTimerBurstTip().setBGColor(alertTintColor());
        getTimerBurstTip().setText(getString(i11));
        getTimerBurstTip().setContentDescription(getString(i11));
        getTimerBurstTip().setTextColor(alterTextColor());
        addViewToToastLayout(getTimerBurstTip());
        this.mHandler.removeCallbacks(this.mTimerBurstRunnable);
        if (z4) {
            this.mHandler.postDelayed(this.mTimerBurstRunnable, com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @SuppressLint({"ResourceType"})
    public void alertTopBarOperationalTip(String str, int i10, @StringRes int i11, long j10) {
        if ((i10 == 0 || str.equals(this.mShortDurationOperationalTip)) && i11 > 0) {
            alertTopBarOperationalTip(str, i10, getString(i11), j10);
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportFrontSoftLightAdjust", type = 2)
    @SuppressLint({"ResourceType"})
    public void alertTopFlashHint(int i10, @StringRes int i11, long j10) {
        String string;
        if (i11 <= 0 || i10 != 0) {
            string = null;
            i10 = 8;
        } else {
            string = getString(i11);
            if (string.equals(getToastTopTipText().getContentDescription())) {
                return;
            }
        }
        updateTopFlashHint(i10, string, j10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void alertTopHint(int i10, @StringRes int i11) {
        alertTopHint(i10, i11, 0L);
    }

    @JacocoForceIgnore
    public void alertTopTip(boolean z4, int i10, int i11) {
        this.mHandler.removeCallbacks(this.mAlertMimojiTopTipHideRunnable);
        if (!z4) {
            if (getToastSwitchTip().getVisibility() != 8) {
                this.mHandler.removeCallbacks(this.mAlertMimojiTopTipHideRunnable);
                removeViewToTipLayout(getToastSwitchTip());
                return;
            }
            return;
        }
        getToastSwitchTip().setText(i10);
        getToastSwitchTip().setContentDescription(getString(i10));
        getToastSwitchTip().setBGColor(alertTintColor());
        getToastSwitchTip().setTextColor(alterTextColor());
        getToastSwitchTip().setVisibility(0);
        addViewToTipLayout(getToastSwitchTip());
        if (i11 > 0) {
            this.mHandler.postDelayed(this.mAlertMimojiTopTipHideRunnable, i11);
        }
    }

    public void alertUpdateValue(int i10, @StringRes int i11, String str) {
        String string;
        removeZoomTipRestRunnable();
        boolean zBooleanValue = ((Boolean) a4.d.impl().map(new C0(6)).orElse(Boolean.FALSE)).booleanValue();
        if (C0628t2.f402f.d && i10 != 0 && i10 != 14 && (i10 != 1 || !zBooleanValue)) {
            if (i11 <= 0) {
                switch (i10) {
                    case 1:
                    case 14:
                        string = Global.getContext().getString(R.string.es7, str.endsWith("x") ? A.S.i(str, 1, 0) : str);
                        break;
                    case 2:
                        string = Global.getContext().getString(R.string.g6c) + str;
                        break;
                    case 3:
                        string = Global.getContext().getString(R.string.fmr) + str;
                        break;
                    case 4:
                        string = Global.getContext().getString(R.string.g4z) + str;
                        break;
                    case 5:
                        string = Global.getContext().getString(R.string.g3q) + str;
                        break;
                    case 6:
                        string = Global.getContext().getString(R.string.g33) + str;
                        break;
                    case 7:
                        string = Global.getContext().getString(R.string.g3_) + str;
                        break;
                    case 8:
                        string = Global.getContext().getString(R.string.g35) + str;
                        break;
                    case 9:
                        string = Global.getContext().getString(R.string.g37) + str;
                        break;
                    case 10:
                        string = Global.getContext().getString(R.string.g6g) + str;
                        break;
                    case 11:
                        string = Global.getContext().getString(R.string.gb2) + str;
                        break;
                    case 12:
                        string = Global.getContext().getString(R.string.gb9) + str;
                        break;
                    case 13:
                    default:
                        string = "";
                        break;
                    case 15:
                        string = Global.getContext().getString(R.string.f17) + str;
                        break;
                }
            } else {
                string = Global.getContext().getString(i11) + str;
            }
            this.mZoomTipContentDescription = string;
            getZoomTip().setContentDescription(this.mZoomTipContentDescription);
            this.mHandler.postDelayed(this.mZoomTipAnnounceRunnable, 500L);
        }
        if (i10 != 1) {
            i10 = 0;
        } else {
            if (zBooleanValue) {
                a4.b.impl().ifPresent(new P.a(13));
            }
            InterfaceC1160a.impl().ifPresent(new V1.p(7));
        }
        if (i10 == 0) {
            alertZoom(false);
            alertAudioZoomIndicator(true);
            return;
        }
        LogU.i(this.TAG, "alertUpdateValue: type=" + i10 + ", value=" + str);
        if (str == null || TextUtils.isEmpty(str)) {
            removeViewToToastLayout(getToastSwitchTip());
        }
        removeViewToTipLayout(getFastmotionTip());
        removeViewToTipLayout(getFastmotionProTip());
        getZoomTip().setTextSize(0, getResources().getDimensionPixelSize(R.dimen.dn0));
        if (i10 != 9) {
            getZoomTip().setText(str);
        } else if (TextUtils.isEmpty(getZoomRatioTipText(com.android.camera.data.data.h.A0(this.mCurrentMode), com.android.camera.data.data.h.J(this.mCurrentMode), this.mCurrentMode))) {
            getZoomTip().setText("");
        } else {
            alertZoom(false);
        }
        if (i10 != 9) {
            this.mHandler.postDelayed(this.mZoomTipToResetRunnable, 1000L);
        }
        if (this.mTopTipLayout.indexOfChild(getZoomTip()) != -1 && getZoomTip().getVisibility() == 0) {
            alertAudioZoomIndicator(false);
            return;
        }
        if (this.mCurrentMode != 204) {
            addViewToTipLayout(getZoomTip());
        }
        alertAudioZoomIndicator(false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void alertVideoUltraClear(int i10, @StringRes int i11, boolean z4) {
        alertVideoUltraClear(i10, getString(i11), z4);
    }

    public void alertVolumeControlAnimationView(int i10) {
        LottieAnimationView lottieAnimationView = this.mVolumeControlAnimationView;
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(i10);
        }
        updateEndGravityTip();
    }

    public void changeTopAlertForAccessibility(boolean z4) {
        int iIntValue;
        if (!C0628t2.f402f.d || (iIntValue = ((Integer) InterfaceC1065d0.impl().map(new C0714o0(17)).orElse(Integer.valueOf(PsExtractor.VIDEO_STREAM_MASK))).intValue()) == 240) {
            return;
        }
        View viewFindViewById = getActivity().findViewById(iIntValue);
        viewFindViewById.setFocusableInTouchMode(z4);
        viewFindViewById.setImportantForAccessibility(z4 ? 1 : 2);
    }

    public void changeViewAccessibility(boolean z4) {
        int iIntValue;
        if (isAdded() && (iIntValue = ((Integer) InterfaceC1065d0.impl().map(new C0635v(15)).orElse(Integer.valueOf(PsExtractor.VIDEO_STREAM_MASK))).intValue()) != 240) {
            getActivity().findViewById(iIntValue).setImportantForAccessibility(z4 ? 1 : 4);
        }
    }

    @JacocoForceIgnore
    public void checkChildMargin(boolean z4) {
        boolean z7 = C3593b.f29847h;
        if (!C3593b.C0436b.f29857a.l0() || this.mTopTipLayout == null || getToastTopTipLayout() == null || this.mTopTipSoftlightLayout.indexOfChild(this.mSoftlightAdjustView) == -1 || this.mTopTipLayout.getChildCount() <= 0) {
            return;
        }
        this.mTopTipLayout.setTranslationY(z4 ? 0.0f : getContext().getResources().getDimension(R.dimen.dit));
    }

    public void checkLutTopAlert(int i10) {
        if (i10 != 0) {
            alertRecommendTipHint(8, R.string.gam, -1L);
        } else if (((n0) Z.a.i().v(n0.class)).isSwitchOn(this.mCurrentMode)) {
            alertRecommendTipHint(0, R.string.gam, -1L);
        }
    }

    public void clear(boolean z4, boolean z7) {
        LinearLayout toastTopTipLayout = getToastTopTipLayout();
        if (toastTopTipLayout == null) {
            Log.d(this.TAG, "clear fail.", new Object[0]);
            return;
        }
        removeZoomTipRestRunnable();
        clearZoomAlertStatus();
        if (z4) {
            this.mProVideoRecordingSimpleView = null;
            e1 e1VarA = e1.a();
            if (e1VarA != null) {
                e1VarA.clearAllTipsState();
            }
            clearHandlerCallbacks();
        }
        this.mAlertImageType = -1;
        int childCount = toastTopTipLayout.getChildCount();
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = toastTopTipLayout.getChildAt(i10);
            Object tag = childAt.getTag();
            if (tag == null || ((tag instanceof Integer) && ((Integer) tag).intValue() != 2)) {
                arrayList.add(childAt);
            }
            if (z4) {
                arrayList.add(childAt);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            toastTopTipLayout.removeView((View) it.next());
        }
        if (toastTopTipLayout.getChildCount() <= 0) {
            toastTopTipLayout.removeAllViews();
            setToastTipLayoutParams(true);
            toastTopTipLayout.setVisibility(8);
            S3.j.impl().ifPresent(new com.android.camera.fragment.s(3, (byte) 0));
        }
        arrayList.clear();
        int childCount2 = this.mTopTipLayout.getChildCount();
        for (int i11 = 0; i11 < childCount2; i11++) {
            View childAt2 = this.mTopTipLayout.getChildAt(i11);
            if (!skipClearTip(childAt2.getTag())) {
                arrayList.add(childAt2);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            this.mTopTipLayout.removeView((View) it2.next());
        }
        clearSoftLightSwitch();
        clearVideoUltraClear();
        clearAudioAndHistogram(z4);
        ImageView manualParameterResetTip = getManualParameterResetTip();
        if (z4 && manualParameterResetTip != null && manualParameterResetTip.getVisibility() != 8) {
            manualParameterResetTip.setVisibility(8);
        }
        ImageView manualParameterDescriptionTip = getManualParameterDescriptionTip();
        if (z4 && manualParameterDescriptionTip != null && manualParameterDescriptionTip.getVisibility() != 8) {
            manualParameterDescriptionTip.setVisibility(8);
            Log.d(this.TAG, "camerapicker:clear：GONE", new Object[0]);
        }
        ColorImageView eSPFeatureTip = getESPFeatureTip();
        if (eSPFeatureTip != null && eSPFeatureTip.getVisibility() != 8) {
            eSPFeatureTip.setVisibility(8);
        }
        if (z4) {
            animateViews(-1, false, (View) this.mAudioGraphContainer);
        }
        if (z4) {
            animateViews(-1, false, (View) this.mLightGraphRootContainer);
        }
        this.mShortDurationToastTip = "unknow";
        if (z7) {
            this.mManualParameterResetTip = null;
            this.mManualParameterDescriptionTip = null;
            this.mVideoTagView = null;
            this.mProVideoRecordingSimpleView = null;
            this.mHistogramView = null;
            this.mAudioMapMove = null;
            this.mVolumeControlPanel = null;
        }
    }

    public void clearAudioAndHistogram(boolean z4) {
        if (z4) {
            FrameLayout frameLayout = this.mAudioGraphContainer;
            if (frameLayout != null && frameLayout.getVisibility() != 8) {
                this.mAudioGraphContainer.setVisibility(8);
            }
            FrameLayout frameLayout2 = this.mLightGraphRootContainer;
            if (frameLayout2 != null && frameLayout2.getVisibility() != 8) {
                this.mLightGraphRootContainer.setVisibility(8);
            }
            updateEndGravityTip();
        }
    }

    public void clearFastmotionTip() {
        removeViewToTipLayout(getFastmotionTip(), false);
        removeViewToTipLayout(getFastmotionProTip(), false);
    }

    public void clearLyingDirectHintText() {
        removeViewToTipLayout(getLyingDirectHintText());
    }

    public void clearVideoUltraClear() {
        TextView textView = this.mVideoUltraClearTip;
        if (textView != null && textView.getVisibility() != 8) {
            this.mVideoUltraClearTip.setText("");
            this.mVideoUltraClearTip.setVisibility(8);
        }
        FastmotionIndicatorView fastmotionIndicatorView = this.mFastmotionIndicatorView;
        if (fastmotionIndicatorView != null && fastmotionIndicatorView.getVisibility() != 8) {
            this.mFastmotionIndicatorView.setVisibility(8);
        }
        updateEndGravityTip();
        S3.j.impl().ifPresent(new Zc.c(6));
    }

    public void clearZoomAlertStatus() {
        removeZoomTipRestRunnable();
        removeViewToTipLayout(getZoomTip());
    }

    public void clearZoomAlertStatusWithoutAnim() {
        this.mIsAlertAnim = false;
        removeZoomTipRestRunnable();
        removeViewToTipLayout(getZoomTip());
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    public void configFragmentData(T.b bVar) {
        super.configFragmentData(bVar);
        if (C3290b.Y()) {
            bVar.a(13, 255);
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportSpeechShutter", type = 0)
    public boolean containShortDurationDescriptionTips(String str) {
        return this.mShortDurationDescriptionTip.equals(str);
    }

    @JacocoIgnore(ignore = false, key = "isSupportFrontSoftLightAdjust", type = 2)
    public LayoutTransition customSoftlightViewTransition(boolean z4) {
        PropertyValuesHolder propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat("translationX", 150.0f, 0.0f);
        PropertyValuesHolder propertyValuesHolderOfFloat2 = PropertyValuesHolder.ofFloat("translationX", -150.0f, 0.0f);
        PropertyValuesHolder propertyValuesHolderOfFloat3 = PropertyValuesHolder.ofFloat("alpha", 0.0f, 1.0f);
        if (!z4) {
            propertyValuesHolderOfFloat = propertyValuesHolderOfFloat2;
        }
        ValueAnimator valueAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(null, propertyValuesHolderOfFloat3, propertyValuesHolderOfFloat);
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setStartDelay(2, 0L);
        layoutTransition.setDuration(2, 300L);
        layoutTransition.setAnimator(2, valueAnimatorOfPropertyValuesHolder);
        return layoutTransition;
    }

    public AudioMapMove getAudioMapMove() {
        View view;
        if (this.mAudioMapMove == null && (view = getView()) != null) {
            AudioMapMove audioMapMove = (AudioMapMove) view.findViewById(R.id.audio_map_display);
            this.mAudioMapMove = audioMapMove;
            audioMapMove.setIsHorizontal(true);
            this.mAudioMapMove.setOnAudioMapPressAnimatorListener(this);
            this.mAudioMapMove.setOnClickListener(this);
        }
        return this.mAudioMapMove;
    }

    @JacocoIgnore(ignore = false, key = "isSupportAudioMapMove", type = 0)
    public int getAudioMapVisibilityState() {
        AudioMapMove audioMapMove = getAudioMapMove();
        if (audioMapMove != null) {
            return audioMapMove.getVisibility();
        }
        return 0;
    }

    public int getComputeMode() {
        return this.currentComputeMode;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public int getB() {
        return FRAGMENT_INFO;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public int getLayoutResourceId() {
        return R.layout.edl;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public String getLogTag() {
        return "FragmentTopAlert";
    }

    public ImageView getManualParameterResetTip() {
        if (this.mManualParameterResetTip == null && getView() != null) {
            ImageView imageView = (ImageView) getView().findViewById(R.id.reset_manually_parameter_tip);
            this.mManualParameterResetTip = imageView;
            imageView.setOnClickListener(this);
            this.mManualParameterResetTip.setImageResource(R.drawable.ic_parameter_reset_normal_mm);
            if (this.mCurrentMode != 164) {
                this.mManualParameterResetTip.setRotation(getDegree());
            }
            M.i.n(this.mManualParameterResetTip);
        }
        return this.mManualParameterResetTip;
    }

    public SurfaceTexture getOutputSurface() {
        return this.mSurfaceTexture;
    }

    public LinearLayout getToastTopTipLayout() {
        if (this.mToastTopTipLayout == null && this.mTopTipLayout != null) {
            this.mToastTopTipLayout = initToastTipLayout();
        }
        return this.mToastTopTipLayout;
    }

    public int getUiStyle(int i10) {
        int i11 = 1;
        boolean z4 = R0.impl().isPresent() && com.android.camera.data.data.v.O(i10) && (this.mIsVideoRecording || C3290b.f());
        int iB = C3290b.f() ? ((u0) Z.a.i().v(u0.class)).b() : 0;
        if (z4 || i10 == 179 || i10 == 212 || i10 == 217 || i10 == 185 || i10 == 189 || i10 == 207 || i10 == 208 || i10 == 213 || i10 == 219 || i10 == 224) {
            iB = 1;
        }
        if (i10 == 162 && Z.a.f().T()) {
            iB = 1;
        }
        if (i10 == 204) {
            C3593b.C0436b.f29857a.n0();
        } else {
            i11 = iB;
        }
        if (((b0.U) Z.a.a().v(b0.U.class)).getComponentValue(i10).equals("1x1")) {
            return 4;
        }
        return i11;
    }

    public B0 getVideoTag() {
        if (getView() != null && this.mVideoTagView == null) {
            B0 b02 = new B0();
            b02.f15936a = 0;
            b02.b = new StringBuilder();
            b02.f15940h = 0;
            this.mVideoTagView = b02;
            View view = getView();
            Context context = getContext();
            StringBuilder sb2 = this.mVideoTagStringBuilder;
            b02.f15945m = context;
            b02.f15947o = context.getResources().getDimensionPixelSize(R.dimen.dss);
            b02.f15941i = (FrameLayout) view.findViewById(R.id.enm);
            View viewFindViewById = view.findViewById(R.id.video_tag);
            b02.f15946n = viewFindViewById;
            viewFindViewById.setBackgroundResource(R.drawable.bg_video_tag_cv);
            TextView textView = (TextView) b02.f15941i.findViewById(R.id.video_tag_value);
            b02.f15942j = textView;
            textView.setShadowLayer(2.0f, 0.0f, 0.0f, Integer.MIN_VALUE);
            ImageView imageView = (ImageView) b02.f15941i.findViewById(R.id.tag_flag);
            b02.f15943k = imageView;
            imageView.setImageResource(R.drawable.video_tag);
            b02.f15943k.setBackgroundResource(R.drawable.video_tag);
            ViewGroup.LayoutParams layoutParams = b02.f15946n.getLayoutParams();
            layoutParams.height = context.getResources().getDimensionPixelSize(R.dimen.dss);
            layoutParams.width = context.getResources().getDimensionPixelSize(R.dimen.dss);
            b02.f15946n.setLayoutParams(layoutParams);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) b02.f15943k.getLayoutParams();
            marginLayoutParams.setMarginStart(Xb.I.b(context) ? context.getResources().getDimensionPixelSize(R.dimen.dsm) - (context.getResources().getDimensionPixelSize(R.dimen.dsk) / 4) : context.getResources().getDimensionPixelSize(R.dimen.dsm));
            b02.f15943k.setLayoutParams(marginLayoutParams);
            b02.f15942j.setTextSize(0, context.getResources().getDimensionPixelSize(R.dimen.dsw));
            b02.f15941i.setOnClickListener(b02);
            FrameLayout frameLayout = b02.f15941i;
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams();
            marginLayoutParams2.height = C3290b.E();
            marginLayoutParams2.topMargin = C3290b.H();
            marginLayoutParams2.setMarginEnd(frameLayout.getResources().getDimensionPixelSize(R.dimen.dsn) + C3290b.u());
            frameLayout.setLayoutParams(marginLayoutParams2);
            b02.b = sb2;
        }
        return this.mVideoTagView;
    }

    public String getVideoTagContent() {
        return this.mVideoTagStringBuilder.toString();
    }

    @JacocoIgnore(ignore = false, key = "isSupportAudioMapMove", type = 0)
    public VolumeControlPanel getVolumeControlPanel() {
        if (this.mVolumeControlPanel == null && getView() != null) {
            VolumeControlPanel volumeControlPanel = (VolumeControlPanel) getView().findViewById(R.id.volume_control_panel);
            this.mVolumeControlPanel = volumeControlPanel;
            volumeControlPanel.setOnVolumeControlListener(this);
            this.mVolumeControlPanel.setRoundRadius(getResources().getDimension(R.dimen.dmv));
            setVolumeControlPanelIsHorizontal();
            this.mVolumeControlPanel.b(getContext());
        }
        return this.mVolumeControlPanel;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void handleProVideoRecordingSimple(boolean z4) {
        Z.a.i().m("pref_pro_video_recording_simple", z4);
        InterfaceC1065d0.impl().ifPresent(new p0(z4, 1));
        InterfaceC1064d.impl().ifPresent(new C0728t0(z4, 4));
        boolean z7 = C3593b.f29847h;
        C3593b.C0436b.f29857a.e.getClass();
        if (z4) {
            removeViewToTipLayout(getZoomTip());
            if (com.android.camera.data.data.h.J0(this.mCurrentMode)) {
                animateViews(-1, true, (View) this.mAudioGraphContainer);
            }
            if (com.android.camera.data.data.h.I0(this.mCurrentMode)) {
                animateViews(-1, true, (View) this.mLightGraphRootContainer);
            }
            ImageView manualParameterResetTip = getManualParameterResetTip();
            if (manualParameterResetTip != null && manualParameterResetTip.getVisibility() == 0) {
                this.mIsParamResetTipVisibleBeforeProVideoSimple = true;
                manualParameterResetTip.setVisibility(8);
            }
            if (this.mVideoUltraClearTip.getVisibility() == 0) {
                this.mIsVideoUltraClearTipVisibleBeforeProVideoSimple = true;
                O.b bVar = new O.b(this.mVideoUltraClearTip);
                bVar.e = true;
                Completable.create(bVar).subscribe();
            }
            LottieAnimationView proVideoRecordingSimpleView = getProVideoRecordingSimpleView();
            if (proVideoRecordingSimpleView != null) {
                proVideoRecordingSimpleView.setContentDescription(getString(R.string.etu) + ab.b + getString(R.string.et8));
                return;
            }
            return;
        }
        this.mIsMaskCoverVisibleBeforeRecording = false;
        if (com.android.camera.data.data.h.J0(this.mCurrentMode)) {
            animateViews(1, true, (View) this.mAudioGraphContainer);
        }
        if (com.android.camera.data.data.h.I0(this.mCurrentMode)) {
            animateViews(1, true, (View) this.mLightGraphRootContainer);
        }
        checkDependingVisible();
        if (this.mIsParamResetTipVisibleBeforeProVideoSimple && !this.mIsVideoRecording) {
            this.mIsParamResetTipVisibleBeforeProVideoSimple = false;
            ImageView manualParameterResetTip2 = getManualParameterResetTip();
            if (manualParameterResetTip2 != null) {
                manualParameterResetTip2.setVisibility(0);
            }
        }
        if (this.mIsVideoUltraClearTipVisibleBeforeProVideoSimple) {
            this.mIsVideoUltraClearTipVisibleBeforeProVideoSimple = false;
            Completable.create(new O.a(this.mVideoUltraClearTip)).subscribe();
        }
        LottieAnimationView proVideoRecordingSimpleView2 = getProVideoRecordingSimpleView();
        if (proVideoRecordingSimpleView2 != null) {
            proVideoRecordingSimpleView2.setContentDescription(getString(R.string.etu) + ab.b + getString(R.string.eqs));
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportSpeechShutter", type = 0)
    public void hideRecommendDescTip(String str) {
        if (containShortDurationDescriptionTips(str)) {
            removeViewToTipLayout(getRecommendTip());
        }
    }

    @JacocoForceIgnore
    public void hideRecordingTime() {
        if (!this.mIsVideoRecording || isVideoCastIntent()) {
            return;
        }
        AlphaAnimation alphaAnimation = this.mBlingAnimation;
        if (alphaAnimation != null) {
            alphaAnimation.cancel();
        }
        RecordingTimeView recordingTimeView = this.mLlAlertRecordingTimeView;
        if (recordingTimeView != null) {
            recordingTimeView.setVisibility(4);
        }
        TextView textView = this.mAlertRecordingText;
        if (textView != null) {
            textView.setVisibility(4);
        }
    }

    public void hideSwitchTip() {
        removeViewToToastLayout(getToastSwitchTip());
        this.mShortDurationToastTip = "unknow";
        if (this.mTopTipLayout.getVisibility() == 0) {
            this.mTopTipLayout.removeCallbacks(this.mViewHideRunnable);
        }
    }

    @Override // com.android.camera.fragment.BaseFragment
    public int initDegree() {
        if (this.mCurrentMode == 229) {
            return 90;
        }
        return super.initDegree();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void initEndGravityTipLayout() {
        initEndGravityTipLayout(this.mTagFullLayout.getVisibility() == 0);
    }

    @SuppressLint({"RtlHardcoded"})
    public void initLandscapeTopTipLayout(View view, int i10, int i11) {
        if (view == null || C3294f.z()) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        int uiStyle = getUiStyle(i10);
        int i12 = C3290b.p(uiStyle).top;
        int iHeight = C3290b.p(uiStyle).height();
        if (C3290b.L()) {
            layoutParams.topMargin = ((C3294f.f28100f / 2) - C3294f.f28101g) / 2;
        } else {
            layoutParams.topMargin = androidx.appcompat.widget.a.b(iHeight, C3294f.f28101g, 2, i12);
        }
        int iM = com.android.camera.data.data.v.x(i10) ? C3290b.m(false) : 0;
        int dimensionPixelSize = view.getResources().getDimensionPixelSize(R.dimen.dsy);
        if (C3294f.z() && com.android.camera.module.L.b(i10)) {
            if (isLeftBothLandScape(i11)) {
                layoutParams.gravity = 5;
                layoutParams.leftMargin = 0;
                layoutParams.rightMargin = C3290b.u() + dimensionPixelSize + iM;
            } else {
                layoutParams.gravity = 3;
                layoutParams.leftMargin = dimensionPixelSize + iM;
                layoutParams.rightMargin = 0;
            }
        } else if (BaseFragment.isOrientationPositive(i11) || com.android.camera.module.L.h(i10) || BaseFragment.isLeftLandScape(i11) || (C0628t2.f402f.d && i10 == 182)) {
            layoutParams.gravity = 5;
            layoutParams.leftMargin = 0;
            if (C3290b.L()) {
                layoutParams.rightMargin = com.android.camera.data.data.v.i().left + dimensionPixelSize;
            } else {
                int i13 = this.mCurrentMode;
                if (i13 == 229) {
                    view.setLayoutDirection(0);
                    layoutParams.rightMargin = ((dimensionPixelSize + iM) + C3294f.f28101g) - C3290b.p(uiStyle).right;
                } else if (i13 == 212 || i13 == 207 || i13 == 208) {
                    view.setLayoutDirection(0);
                    layoutParams.rightMargin = (iM + C3294f.f28101g) - C3290b.p(uiStyle).right;
                } else {
                    layoutParams.rightMargin = ((C3290b.g(5).width() - com.android.camera.data.data.v.i().width()) / 2) + dimensionPixelSize;
                }
            }
        } else if (BaseFragment.isRightLandScape(i11) || BaseFragment.isOrientationNegative(i11)) {
            layoutParams.gravity = 3;
            if (C3290b.L()) {
                layoutParams.leftMargin = com.android.camera.data.data.v.i().left + dimensionPixelSize;
            } else {
                layoutParams.leftMargin = ((C3290b.g(5).width() - com.android.camera.data.data.v.i().width()) / 2) + dimensionPixelSize;
            }
            layoutParams.rightMargin = 0;
        }
        int i14 = C3294f.f28101g;
        layoutParams.height = i14;
        layoutParams.width = i14;
        view.setLayoutParams(layoutParams);
        view.setTranslationY(0.0f);
        if (com.android.camera.module.L.b(i10)) {
            view.setRotation(isLeftBothLandScape(i11) ? 90.0f : 270.0f);
            return;
        }
        if (com.android.camera.module.L.h(i10) || BaseFragment.isLeftLandScape(i11) || (C0628t2.f402f.d && i10 == 182)) {
            view.setRotation(90.0f);
        } else {
            view.setRotation(i11);
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public void initView(@NonNull View view) {
        super.initView(view);
        this.mIsRTL = Xb.I.b(view.getContext());
        this.mRootLayout = (FrameLayout) view;
        initHandler();
        RecordingTimeView recordingTimeView = (RecordingTimeView) view.findViewById(R.id.ll_alert_recording_time_view);
        this.mLlAlertRecordingTimeView = recordingTimeView;
        this.mOriginalRecordingTimeTipLayoutParams = (FrameLayout.LayoutParams) recordingTimeView.getLayoutParams();
        this.mLlAlertRecordingTimeView.setOnClickListener(new W5.a(this, 2));
        this.mAlertRecordingText = (TextView) view.findViewById(R.id.alert_recording_time_view);
        this.mFastmotionProAlertRecordingText = (TextView) view.findViewById(R.id.fastmotion_pro_alert_recording_time_view);
        this.mAlertMaxRecordingText = (TextView) view.findViewById(R.id.alert_max_recording_time_view);
        this.mAlertRecordingTextNumerator = (TextView) view.findViewById(R.id.alert_recording_numerator_view);
        this.mAlertRecordingTextDenominator = (TextView) view.findViewById(R.id.alert_recording_time_denominator_view);
        this.mAlertRecordingInfinityDenominatorDrawable = getContext().getResources().getDrawable(R.drawable.ic_timerburst_infinity_capture, null);
        this.mAlertRecordingInfinityDenominator = (ImageView) view.findViewById(R.id.alert_recording_time_denominator_infinity_view);
        this.mAlertRecordingText.setVisibility(8);
        this.mFastmotionProAlertRecordingText.setVisibility(8);
        this.mAlertRecordingText.setVisibility(8);
        this.mAlertRecordingTextNumerator.setVisibility(8);
        this.mAlertRecordingTextDenominator.setVisibility(8);
        this.mAlertRecordingInfinityDenominator.setVisibility(8);
        this.mVideoUltraClearTip = (TextView) view.findViewById(R.id.video_ultra_clear_tip);
        this.mVolumeControlAnimationView = (LottieAnimationView) view.findViewById(R.id.volume_silence_strengthen_switch);
        this.mFastmotionIndicatorView = (FastmotionIndicatorView) view.findViewById(R.id.fastmotion_indicator);
        this.mAiAudioTip = (TextView) view.findViewById(R.id.ai_audio_tip);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.end_gravity_tip_layout);
        this.mEndGravityTipLayout = linearLayout;
        linearLayout.setDividerDrawable(getEndGravityTipDividerDrawable());
        this.mEndGravityTipLayout.setShowDividers(2);
        this.mTagFullLayout = (FrameLayout) view.findViewById(R.id.enm);
        this.mStartGravityTipLayout = (LinearLayout) view.findViewById(R.id.start_gravity_layout);
        int i10 = sPendingRecordingTimeState;
        if (i10 != 0) {
            setRecordingTimeState(i10, false);
            setPendingRecordingState(0);
        }
        this.mTopTipLayout = (LinearLayout) view.findViewById(R.id.top_tip_layout);
        this.mTopTipSoftlightLayout = (ViewGroup) view.findViewById(R.id.top_tip_softlight_adjust_view);
        FrameLayout frameLayout = (FrameLayout) view.findViewById(R.id.pro_parameter_light_graph_root_container);
        this.mLightGraphRootContainer = frameLayout;
        frameLayout.setTag(-1);
        FrameLayout frameLayout2 = (FrameLayout) view.findViewById(R.id.pro_parameter_light_graph_container);
        this.mLightGraphContainer = frameLayout2;
        boolean zNeedDrawBorder = MiThemeCompat.getImpl().getOperationHistogram().needDrawBorder();
        int i11 = R.drawable.pro_parameter_graph_background;
        frameLayout2.setBackgroundResource(zNeedDrawBorder ? R.drawable.pro_parameter_graph_border : R.drawable.pro_parameter_graph_background);
        this.mGraphContainer = (LinearLayout) view.findViewById(R.id.pro_parameter_graph_container);
        this.currentComputeMode = !com.android.camera.data.data.o.V(this.mCurrentMode) ? 1 : 0;
        this.mTextureView = (TextureView) view.findViewById(R.id.mishot_gl_textureview);
        this.mLightGraphIndicator = (ImageView) view.findViewById(R.id.pro_parameter_light_graph_indicator);
        this.mTextureView.setSurfaceTextureListener(new k());
        this.mTextureView.setOnClickListener(this);
        FrameLayout frameLayout3 = (FrameLayout) view.findViewById(R.id.pro_parameter_audio_graph_container);
        this.mAudioGraphContainer = frameLayout3;
        if (MiThemeCompat.getImpl().getOperationHistogram().needDrawBorder()) {
            i11 = R.drawable.pro_parameter_graph_border;
        }
        frameLayout3.setBackgroundResource(i11);
        this.mAudioGraphContainer.setTag(-1);
        AudioMapMove audioMapMove = (AudioMapMove) view.findViewById(R.id.audio_map_display);
        this.mAudioMapMove = audioMapMove;
        audioMapMove.setIsHorizontal(true);
        this.mAudioMapMove.setOnAudioMapPressAnimatorListener(this);
        this.mAudioMapMove.setOnClickListener(this);
        this.mRecordTimeRotateManagerOpt = Optional.of(new L(this, this.mOriginalRecordingTimeTipLayoutParams, this.mRootLayout));
        provideRotateItem(null, getDegree());
    }

    public boolean isContainAlertRecommendTip(@StringRes int... iArr) {
        if (this.mTopTipLayout != null && getRecommendTip() != null && this.mTopTipLayout.indexOfChild(getRecommendTip()) != -1 && iArr != null && iArr.length > 0) {
            for (int i10 : iArr) {
                if (i10 > 0 && getResources().getString(i10).equals(getRecommendTip().getText())) {
                    return true;
                }
            }
        }
        return false;
    }

    @JacocoForceIgnore
    public boolean isCurrentRecommendTipText(int i10) {
        String string = getResources().getString(i10);
        if (i10 > 0 && !TextUtils.isEmpty(string) && isShowTopLayoutSpecifyTip(getRecommendTip())) {
            return string.equals(getRecommendTip().getText());
        }
        return false;
    }

    public boolean isFlashShowing() {
        return getToastTopTipLayout() != null && getToastTipFlash() != null && "flash".equals(this.mShortDurationToastTip) && getToastTipFlash().getVisibility() == 0;
    }

    public boolean isHDRShowing() {
        return getToastTopTipLayout() != null && getToastSwitchTip() != null && "hdr".equals(this.mShortDurationToastTip) && getToastSwitchTip().getVisibility() == 0;
    }

    public boolean isLiveRecording() {
        return ((Boolean) R0.impl().map(new C0598n1(15)).orElse(Boolean.FALSE)).booleanValue();
    }

    public boolean isShow() {
        return this.mShow;
    }

    public boolean isShowBacklightSelector() {
        LinearLayout linearLayout = this.mTopTipLayout;
        if (linearLayout == null || linearLayout.indexOfChild(getAiSceneSelectView()) == -1) {
            return false;
        }
        return getResources().getString(R.string.gp2).equals(getAiSceneSelectView().getTextOn());
    }

    public boolean isShowMoonSelector() {
        LinearLayout linearLayout = this.mTopTipLayout;
        if (linearLayout == null || linearLayout.indexOfChild(this.mAiSceneSelectView) == -1) {
            return false;
        }
        return getResources().getString(R.string.ezi).equals(this.mAiSceneSelectView.getTextOn());
    }

    @JacocoForceIgnore
    public boolean isShowTopLayoutSpecifyTip(View view) {
        LinearLayout linearLayout;
        return (view == null || (linearLayout = this.mTopTipLayout) == null || linearLayout.indexOfChild(view) == -1) ? false : true;
    }

    public boolean isSlideSwitchButtonShowing() {
        return (this.mTopTipLayout == null || getSlideSwitchButton() == null || this.mTopTipLayout.indexOfChild(getSlideSwitchButton()) == -1 || getSlideSwitchButton().getVisibility() != 0) ? false : true;
    }

    @JacocoIgnore(ignore = false, key = "isSupportFrontSoftLightAdjust", type = 2)
    public boolean isSoftlightCapsuleShown() {
        ViewGroup viewGroup = this.mTopTipSoftlightLayout;
        return viewGroup != null && viewGroup.getVisibility() == 0 && this.mTopTipSoftlightLayout.getChildCount() > 0;
    }

    public boolean isZoomTipShowing() {
        return (this.mTopTipLayout == null || getZoomTip() == null || this.mTopTipLayout.indexOfChild(getZoomTip()) == -1 || getZoomTip().getVisibility() != 0) ? false : true;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public void notifyAfterFrameAvailable(int i10) {
        super.notifyAfterFrameAvailable(i10);
        s4.e eVar = (s4.e) Z.a.g().v(s4.e.class);
        initWaveformStatus();
        if ((com.android.camera.data.data.h.I0(this.mCurrentMode) && !com.android.camera.data.data.v.K()) || (com.android.camera.data.data.h.I0(this.mCurrentMode) && !eVar.b())) {
            animateViews(1, true, (View) this.mLightGraphRootContainer);
        }
        if (com.android.camera.data.data.h.J0(this.mCurrentMode) && !com.android.camera.data.data.v.K()) {
            animateViews(1, true, (View) this.mAudioGraphContainer);
            setVolumeControlPanelGone(8);
            alertAudioMap(0);
            alertVolumeControlAnimationView(8);
        }
        checkDependingVisible();
    }

    @Override // com.android.camera.fragment.BaseFragment, com.android.camera.fragment.AbstractFragment
    public void notifyLayoutChange() {
        super.notifyLayoutChange();
        updateEndGravityTip();
        updateSimpleView();
        updateVideoTagView();
    }

    @Override // com.android.camera.fragment.AbstractFragment, k3.j
    public void notifyPreviewRectChange(k3.g gVar, Rect rect, float f10, k3.o oVar) {
        super.notifyPreviewRectChange(gVar, rect, f10, oVar);
        LinearLayout linearLayout = this.mGraphContainer;
        if (linearLayout == null) {
            return;
        }
        if (oVar == k3.o.f23227a) {
            Completable.create(new O.b(linearLayout)).subscribe();
        } else if (oVar == k3.o.f23228c) {
            setProParameterGraphMargin(((u0) Z.a.i().v(u0.class)).b());
            Completable.create(new O.a(this.mGraphContainer)).subscribe();
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    @JacocoIgnore(ignore = false, key = "isSupportFlashScreenHalo", type = 0)
    @SuppressLint({"UseCompatLoadingForDrawables"})
    public void notifyThemeChanged(int i10, int i11) {
        LinearLayout toastTopTipLayout = getToastTopTipLayout();
        if (toastTopTipLayout != null) {
            for (int i12 = 0; i12 < toastTopTipLayout.getChildCount(); i12++) {
                View childAt = toastTopTipLayout.getChildAt(i12);
                if (childAt instanceof BGTintTextView) {
                    BGTintTextView bGTintTextView = (BGTintTextView) childAt;
                    bGTintTextView.setBGColor(alertTintColor());
                    bGTintTextView.setTextColor(alterTextColor());
                } else if (childAt instanceof ImageView) {
                    ImageView imageView = (ImageView) childAt;
                    Drawable background = imageView.getBackground();
                    if (background != null) {
                        DrawableCompat.setTint(background, alertTintColor());
                    }
                    Drawable drawable = imageView.getDrawable();
                    if (drawable != null) {
                        DrawableCompat.setTint(drawable, alterTextColor());
                    }
                }
            }
        }
        TextView textView = this.mAlertRecordingText;
        if (textView != null) {
            textView.setTextColor(Y.d.f10231c.a(R.color.top_config_color_mm, true));
        }
        TextView textView2 = this.mAlertMaxRecordingText;
        if (textView2 != null) {
            textView2.setTextColor(Y.d.f10231c.a(R.color.top_config_color_mm, true));
        }
        Y.a aVar = Y.a.f10219f;
        if (aVar.b) {
            this.mAlertMaxRecordingText.setCompoundDrawablesWithIntrinsicBounds(ResourcesCompat.getDrawable(getResources(), R.drawable.live_master_time_line_light, null), (Drawable) null, (Drawable) null, (Drawable) null);
        } else {
            this.mAlertMaxRecordingText.setCompoundDrawablesRelativeWithIntrinsicBounds(ResourcesCompat.getDrawable(getResources(), R.drawable.live_master_time_line, null), (Drawable) null, (Drawable) null, (Drawable) null);
        }
        refreshSlideSwitchButton();
        ImageView manualParameterDescriptionTip = getManualParameterDescriptionTip();
        if (manualParameterDescriptionTip != null && !isVideoCastIntent()) {
            Y.d.f10231c.f(manualParameterDescriptionTip, R.color.vector_picker, true);
            if (aVar.b) {
                manualParameterDescriptionTip.setBackgroundResource(0);
            } else {
                manualParameterDescriptionTip.setBackgroundResource(R.drawable.ic_parameter_description_entrance_normal_shadow);
            }
        }
        StrokeAdaptiveTextView zoomTip = getZoomTip();
        if (zoomTip != null) {
            zoomTip.setEnableStroke(!aVar.m());
            zoomTip.setTextColor(Y.d.f10231c.a(R.color.top_config_color_mm, true));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i10;
        if (isEnableClick()) {
            if (Z3.a.b()) {
                Log.d(this.TAG, "cameraAction.isDoingAction return", new Object[0]);
                return;
            }
            switch (view.getId()) {
                case R.id.audio_map_display /* 2131427499 */:
                    AudioMapMove audioMapMove = getAudioMapMove();
                    if (audioMapMove != null) {
                        audioMapMove.setVisibility(8);
                    }
                    this.mVolumeControlAnimationView.setVisibility(0);
                    VolumeControlPanel volumeControlPanel = getVolumeControlPanel();
                    if (volumeControlPanel != null) {
                        volumeControlPanel.setVisibility(0);
                    }
                    this.mHandler.postDelayed(this.mRunnable, 2000L);
                    break;
                case R.id.esp_feature_tip /* 2131428047 */:
                    V3.B bA = V3.B.a();
                    if (bA != null) {
                        bA.i7(181);
                    }
                    break;
                case R.id.manually_parameter_description_tip /* 2131428627 */:
                    LogU.i(this.TAG, String.format(Locale.ENGLISH, "onClick manually_parameter_description_tip: currentMode=0x%x", Integer.valueOf(this.mCurrentMode)));
                    if (!isVideoCastIntent()) {
                        g.a parameterDescriptionTip = TopBarUtils.getParameterDescriptionTip();
                        parameterDescriptionTip.getClass();
                        parameterDescriptionTip.e.onClick(view);
                    } else {
                        V3.B bA2 = V3.B.a();
                        if (bA2 != null && ((i10 = this.mCurrentMode) == 184 || i10 == 203)) {
                            bA2.x5(0);
                        }
                        InterfaceC1088p.impl().ifPresent(new C1524k(view, 0));
                    }
                    break;
                case R.id.mishot_gl_textureview /* 2131428700 */:
                    this.currentComputeMode = 0;
                    e0.q qVarF = Z.a.f();
                    int i11 = this.currentComputeMode;
                    qVarF.f();
                    qVarF.o(i11, "pref_compute_render_mode");
                    qVarF.b();
                    this.mTextureView.setVisibility(8);
                    getHistogramView().setVisibility(0);
                    this.mLightGraphIndicator.setImageResource(R.drawable.top_alert_pro_parameter_histogram_selected_view);
                    G4.a.e("attr_histogram", "on", "click", "none");
                    break;
                case R.id.reset_manually_parameter_tip /* 2131429108 */:
                    LogU.i(this.TAG, "onClick reset_manually_parameter_tip");
                    G4.a.c(167, "reset_params_click", "none");
                    if (this.mAlertDialog == null) {
                        V3.B.impl().ifPresent(new W1(this, 8));
                        break;
                    }
                    break;
                case R.id.rgb_histogram /* 2131429122 */:
                    this.currentComputeMode = 1;
                    e0.q qVarF2 = Z.a.f();
                    int i12 = this.currentComputeMode;
                    qVarF2.f();
                    qVarF2.o(i12, "pref_compute_render_mode");
                    qVarF2.b();
                    this.mTextureView.setVisibility(0);
                    getHistogramView().setVisibility(8);
                    this.mLightGraphIndicator.setImageResource(R.drawable.top_alert_pro_parameter_waveform_selected_view);
                    G4.a.e("attr_oscillogram", "on", "click", "none");
                    break;
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Log.d(this.TAG, "onStart", new Object[0]);
        showRecordingTime();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        int i10;
        LinearLayout linearLayout;
        super.onStop();
        clear(true, true);
        if (this.mOnGlobalLayoutListener != null && (linearLayout = this.mEndGravityTipLayout) != null && linearLayout.getViewTreeObserver() != null) {
            this.mEndGravityTipLayout.getViewTreeObserver().removeOnGlobalLayoutListener(this.mOnGlobalLayoutListener);
        }
        AlertDialog alertDialog = this.mAlertDialog;
        if (alertDialog != null) {
            alertDialog.dismiss();
            this.mAlertDialog = null;
        }
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        AlphaAnimation alphaAnimation = this.mBlingAnimation;
        if (alphaAnimation != null) {
            alphaAnimation.cancel();
            this.mBlingAnimation = null;
        }
        TextView textView = this.mAlertRecordingText;
        if (textView != null) {
            textView.setVisibility(8);
        }
        TextView textView2 = this.mFastmotionProAlertRecordingText;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        TextView textView3 = this.mAlertMaxRecordingText;
        if (textView3 != null && (i10 = this.mCurrentMode) != 190 && i10 != 183) {
            textView3.setVisibility(8);
        }
        this.mIsAlertAnim = true;
        TextView textView4 = this.mAlertRecordingTextNumerator;
        if (textView4 != null) {
            textView4.setVisibility(8);
        }
        TextView textView5 = this.mAlertRecordingTextDenominator;
        if (textView5 != null) {
            textView5.setVisibility(8);
        }
        ImageView imageView = this.mAlertRecordingInfinityDenominator;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    @JacocoIgnore(ignore = false, key = "isLightingVersion1", type = 2)
    public int parseLightingRes(int i10) {
        if (i10 == 3) {
            return R.string.fou;
        }
        if (i10 == 4) {
            return R.string.fov;
        }
        if (i10 != 5) {
            return -1;
        }
        return R.string.fot;
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public void provideAnimateElement(int i10, List<Completable> list, int i11) {
        if ((i11 & 256) == 256 || (i11 & 512) == 512) {
            super.provideAnimateElement(i10, list, i11);
            this.mIsAlertAnim = false;
            return;
        }
        int i12 = this.mCurrentMode;
        this.mIsAlertAnim = true;
        boolean z4 = i12 != i10 && isActualModeChange(i12, i10);
        Log.d(this.TAG, C0644w3.i("provideAnimateElement ", i11), new Object[0]);
        if (i11 == 4) {
            this.mIsVideoRecording = false;
            setRecordingTimeState(2, false);
        } else if (this.mIsVideoRecording) {
            setRecordingTimeState(z4 ? 2 : 3, false);
        }
        super.provideAnimateElement(i10, list, i11);
        if (i12 == 229 || i10 == 229) {
            provideRotateItem(null, getDegree());
        }
        if (list != null || i11 == 4) {
            clear(z4, false);
        }
        if (i11 != 512 && getVideoTag() != null && this.mVideoTagView.f15941i.getVisibility() == 0) {
            B0 b02 = this.mVideoTagView;
            b02.getClass();
            Log.d("VideoTagView", "handleTagRecordingStop: ", new Object[0]);
            b02.f15938f = false;
            b02.f15936a = 0;
            b02.f15939g = false;
            Bg.l.u(CameraSchedulers.sMainThreadScheduler, new RunnableC0648x2(b02, 20));
        }
        setShow(true);
        updateEndGravityTip();
        updateSimpleView();
        updateVideoTagView();
        updateTopAlertLayout();
        if (this.mCurrentMode != 180) {
            animateViews(-1, list, this.mAudioGraphContainer);
        }
        int i13 = this.mCurrentMode;
        if (i13 == 180 || i13 == 167) {
            return;
        }
        animateViews(-1, list, this.mLightGraphRootContainer);
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public void provideRotateItem(List<View> list, int i10) {
        if (this.mCurrentMode == 229) {
            super.provideRotateItem(list, 90);
        } else {
            super.provideRotateItem(list, i10);
        }
        initEndGravityTipLayout();
        if (this.mCurrentMode != 164) {
            if (list != null) {
                list.add(this.mManualParameterDescriptionTip);
                list.add(this.mManualParameterResetTip);
                list.add(this.mESPFeatureTip);
                list.add(this.mGraphContainer);
                if (!com.android.camera.data.data.h.h1()) {
                    list.add(getProVideoRecordingSimpleView());
                }
            } else {
                ImageView imageView = this.mManualParameterDescriptionTip;
                if (imageView != null) {
                    imageView.setRotation(i10);
                }
                ImageView imageView2 = this.mManualParameterResetTip;
                if (imageView2 != null) {
                    imageView2.setRotation(i10);
                }
                ColorImageView colorImageView = this.mESPFeatureTip;
                if (colorImageView != null) {
                    colorImageView.setRotation(i10);
                }
                LinearLayout linearLayout = this.mGraphContainer;
                if (linearLayout != null) {
                    linearLayout.setRotation(i10);
                }
            }
        }
        updateTopAlertLayout();
        this.mRecordTimeRotateManagerOpt.ifPresent(new C0741x1(this, 18));
    }

    @Override // com.android.camera.VolumeControlPanel.a
    @JacocoIgnore(ignore = false, key = "isSupportAudioMapMove", type = 0)
    public void putVolumeControlValue(float f10) {
        this.mVolumeControlValue = f10;
    }

    @MainThread
    public void refreshHistogramStatsView() {
        FrameLayout frameLayout;
        HistogramView histogramView = getHistogramView();
        if (histogramView == null || (frameLayout = this.mLightGraphRootContainer) == null || frameLayout.getVisibility() != 0) {
            return;
        }
        histogramView.invalidate();
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public void register(S3.f fVar) {
        super.register(fVar);
        if (this.mTopAlerImp == null) {
            this.mTopAlerImp = TopAlertImp.create(getContext(), this);
        }
        this.mTopAlerImp.registerProtocol();
    }

    public void removeFastmotionTipResetRunnable() {
        this.mFastmotionTipContentDescription = "";
        this.mHandler.removeCallbacks(this.mFastmotionTipAnnounceRunnable);
        this.mHandler.removeCallbacks(this.mFastmotionTipToResetRunnable);
    }

    public void removeHandlerCallBack() {
        this.mHandler.removeCallbacks(this.mRunnable);
    }

    @Override // com.android.camera.VolumeControlPanel.a
    @JacocoIgnore(ignore = false, key = "isSupportAudioMapMove", type = 0)
    public void removePostDelayedTime() {
        this.mHandler.removeCallbacks(this.mRunnable);
    }

    public void removeZoomTipRestRunnable() {
        this.mZoomTipContentDescription = "";
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.removeCallbacks(this.mZoomTipAnnounceRunnable);
            this.mHandler.removeCallbacks(this.mZoomTipToResetRunnable);
        }
    }

    public void resetSlideSwitchIndex() {
        getSlideSwitchButton().l(0, true);
    }

    public void setAlertAnim(boolean z4) {
        this.mIsAlertAnim = z4;
    }

    @JacocoIgnore(ignore = false, key = "isSupportAudioMapMove", type = 0)
    public void setAudioMapMoveVolumeValue(float[] fArr) {
        Bg.l.u(CameraSchedulers.sMainThreadScheduler, new Dd.c(5, this, fArr));
    }

    @JacocoIgnore(ignore = false, key = "isSupportAudioMapMove", type = 0)
    public void setAudioMapVisibility(int i10) {
        LottieAnimationView lottieAnimationView;
        AudioMapMove audioMapMove = getAudioMapMove();
        if (audioMapMove != null) {
            if (i10 == 0 && (lottieAnimationView = this.mVolumeControlAnimationView) != null && lottieAnimationView.getVisibility() != 8) {
                this.mVolumeControlAnimationView.setVisibility(8);
            }
            audioMapMove.setVisibility(i10);
        }
    }

    @Override // com.android.camera.VolumeControlPanel.a
    @JacocoIgnore(ignore = false, key = "isSupportAudioMapMove", type = 0)
    public void setPostDelayedTime() {
        this.mHandler.postDelayed(this.mRunnable, 2000L);
    }

    @JacocoIgnore(ignore = false, key = "isSupportAudioMapMove", type = 0)
    public void setPressAudioMapMoveAnimator(VolumeControlPanel volumeControlPanel) {
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 0.99f);
        alphaAnimation.setInterpolator(new Ui.u());
        alphaAnimation.setDuration(300L);
        if (volumeControlPanel == null || volumeControlPanel.getVisibility() != 8) {
            return;
        }
        volumeControlPanel.startAnimation(alphaAnimation);
        volumeControlPanel.setVisibility(0);
        AudioMapMove audioMapMove = getAudioMapMove();
        if (audioMapMove != null) {
            audioMapMove.setVisibility(8);
        }
    }

    @Override // com.android.camera.AudioMapMove.a
    @JacocoIgnore(ignore = false, key = "isSupportAudioMapMove", type = 0)
    public void setPressAudioMapPressAnimator() {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (D.a.b()) {
            return;
        }
        this.mHandler.postDelayed(this.mRunnable, 2000L);
        VolumeControlPanel volumeControlPanel = getVolumeControlPanel();
        setPressAudioMapMoveAnimator(volumeControlPanel);
        this.mVolumeControlAnimationView.setVisibility(0);
        if (volumeControlPanel != null) {
            volumeControlPanel.setVisibility(0);
        }
        removePostDelayedTime();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x018c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setRecordingTimeState(int i10, boolean z4) {
        int i11;
        AlphaAnimation alphaAnimation;
        int i12;
        int i13 = 1;
        String str = this.TAG;
        StringBuilder sbG = Mf.f.g(i10, " setRecordingTimeState ", "   mCurrentMode: ");
        sbG.append(this.mCurrentMode);
        int i14 = 0;
        Log.d(str, sbG.toString(), new Object[0]);
        if (i10 == 1) {
            this.mIsVideoRecording = true;
            this.mLlAlertRecordingTimeView.setVisibility(0);
            this.mRecordTimeRotateManagerOpt.ifPresent(new C1517d(this, i13));
            s4.e eVar = (s4.e) Z.a.g().v(s4.e.class);
            int i15 = this.mCurrentMode;
            if (i15 != 167) {
                if (i15 == 169 || i15 == 172 || i15 == 180) {
                    ImageView manualParameterDescriptionTip = getManualParameterDescriptionTip();
                    ImageView manualParameterResetTip = getManualParameterResetTip();
                    int i16 = this.mCurrentMode;
                    if (i16 == 180) {
                        if (manualParameterResetTip == null || manualParameterResetTip.getVisibility() != 0) {
                            i11 = 4;
                        } else {
                            i11 = 4;
                            manualParameterResetTip.setVisibility(4);
                            this.mIsParameterResetVisibleBeforeRecording = true;
                        }
                        if (manualParameterDescriptionTip != null && manualParameterDescriptionTip.getVisibility() == 0) {
                            manualParameterDescriptionTip.setVisibility(i11);
                            Log.d(this.TAG, "camerapicker: setRecordingTimeState->MODE_PRO_VIDEO:camerapicker gone", new Object[0]);
                            this.mIsParameterDescriptionVisibleBeforeRecording = true;
                        }
                        if (z4) {
                            this.mAlertRecordingText.setVisibility(8);
                            this.mFastmotionProAlertRecordingText.setVisibility(8);
                            this.mLlAlertRecordingTimeView.setVisibility(8);
                        } else {
                            this.mAlertRecordingText.setText(Ti.b.e(0L));
                        }
                        if (isVideoCastIntent()) {
                            alertCastVideoHint(8, R.string.guu);
                            if (manualParameterDescriptionTip != null) {
                                manualParameterDescriptionTip.setVisibility(8);
                            }
                            Log.d(this.TAG, "camerapicker:setRecordingTimeState:videocast：camerapicker gone", new Object[0]);
                        }
                    } else {
                        if (i16 == 169) {
                            boolean z7 = C3593b.f29847h;
                            C3593b c3593b = C3593b.C0436b.f29857a;
                            if (c3593b.q0() || c3593b.r0()) {
                            }
                            if (z4) {
                            }
                            if (isVideoCastIntent()) {
                            }
                        }
                        int i17 = this.mCurrentMode;
                        if (i17 == 187 || i17 == 227 || i17 == 191) {
                            this.mAlertRecordingText.setFontFeatureSettings("tnum");
                            if (manualParameterDescriptionTip != null && manualParameterDescriptionTip.getVisibility() == 0) {
                                manualParameterDescriptionTip.setVisibility(4);
                                this.mIsParameterDescriptionVisibleBeforeRecording = true;
                                Log.d(this.TAG, "camerapicker: setRecordingTimeState->MODE_PRO_AMBILIGHT:camerapicker gone", new Object[0]);
                            }
                            Log.d(this.TAG, "camerapicker: setRecordingTimeState->MODE_FAST_MOTION:camerapicker gone", new Object[0]);
                        }
                        if (z4) {
                        }
                        if (isVideoCastIntent()) {
                        }
                    }
                } else if (i15 == 183) {
                    this.mAlertRecordingText.setText(Ti.b.e(Integer.parseInt(((C2188a) Z.a.g().v(C2188a.class)).getComponentValue(this.mCurrentMode))));
                } else if (i15 != 187) {
                    if (i15 == 217) {
                        this.mAlertRecordingText.setText("00:10");
                    } else if (i15 != 227) {
                        if (i15 == 190) {
                            this.mAlertMaxRecordingText.setVisibility(0);
                            Rc.a.impl().ifPresent(new C1519f(this, i14));
                        } else if (i15 != 191) {
                            if (i15 == 203) {
                                this.mAlertRecordingText.setText("00:15");
                            } else if (i15 != 204 && i15 != 207 && i15 != 208) {
                                switch (i15) {
                                    case 161:
                                        break;
                                    case 162:
                                        break;
                                    case 163:
                                        if (!eVar.b()) {
                                            ColorImageView eSPFeatureTip = getESPFeatureTip();
                                            if (eSPFeatureTip != null && eSPFeatureTip.getVisibility() == 0) {
                                                eSPFeatureTip.setVisibility(4);
                                                this.mIsESPFeatureTipVisibleBeforeRecording = true;
                                            }
                                            this.mAlertRecordingText.setText("00:15");
                                            updateFlashForPhotoRecording(true);
                                        } else {
                                            this.mAlertRecordingText.setVisibility(8);
                                            this.mFastmotionProAlertRecordingText.setVisibility(8);
                                            this.mAlertRecordingTextNumerator.setVisibility(0);
                                            int iD = com.android.camera.data.data.s.d();
                                            this.mAlertRecordingTextNumerator.setText(String.valueOf(eVar.a()));
                                            this.mAlertRecordingTextNumerator.setTextColor(Y.d.f10231c.a(R.color.recording_time_numerator, true));
                                            this.mAlertRecordingTextDenominator.setVisibility(0);
                                            this.mAlertRecordingTextDenominator.setTextColor(Y.d.f10231c.a(R.color.recording_time_denominator_cv, true));
                                            if (!eVar.c()) {
                                                this.mAlertRecordingTextDenominator.setText("/" + iD);
                                            } else {
                                                this.mAlertRecordingTextDenominator.setText("/");
                                                DrawableCompat.setTint(this.mAlertRecordingInfinityDenominatorDrawable, Y.d.f10231c.a(R.color.top_alert_recording_infinity_denominator_cv, true));
                                                this.mAlertRecordingInfinityDenominator.setImageDrawable(this.mAlertRecordingInfinityDenominatorDrawable);
                                                this.mAlertRecordingInfinityDenominator.setVisibility(0);
                                            }
                                        }
                                        break;
                                    default:
                                        switch (i15) {
                                            case 212:
                                                this.mAlertRecordingText.setText("00:10");
                                                break;
                                        }
                                        break;
                                }
                            }
                        }
                    }
                }
            } else if (eVar.b()) {
                this.mAlertRecordingText.setVisibility(8);
                this.mFastmotionProAlertRecordingText.setVisibility(8);
                this.mAlertRecordingTextNumerator.setVisibility(0);
                this.mAlertRecordingTextDenominator.setVisibility(0);
                int iD2 = com.android.camera.data.data.s.d();
                this.mAlertRecordingTextNumerator.setText(String.valueOf(eVar.a()));
                this.mAlertRecordingTextNumerator.setTextColor(Y.d.f10231c.a(R.color.recording_time_numerator, true));
                this.mAlertRecordingTextDenominator.setTextColor(getContext().getResources().getColor(R.color.vv_progress_bg_color));
                if (eVar.c()) {
                    this.mAlertRecordingTextDenominator.setText("/");
                    DrawableCompat.setTint(this.mAlertRecordingInfinityDenominatorDrawable, Y.d.f10231c.a(R.color.top_alert_recording_infinity_denominator_cv, true));
                    this.mAlertRecordingInfinityDenominator.setImageDrawable(this.mAlertRecordingInfinityDenominatorDrawable);
                    this.mAlertRecordingInfinityDenominator.setVisibility(0);
                } else {
                    this.mAlertRecordingTextDenominator.setText("/" + iD2);
                }
            }
            ColorImageView eSPFeatureTip2 = getESPFeatureTip();
            if (eSPFeatureTip2 != null && eSPFeatureTip2.getVisibility() == 0) {
                eSPFeatureTip2.setVisibility(4);
                this.mIsESPFeatureTipVisibleBeforeRecording = true;
            }
            this.mFastmotionProAlertRecordingText.setText("");
            if (!z4 && !eVar.b()) {
                Completable.create(new O.a(this.mAlertRecordingText)).subscribe();
                int i18 = this.mCurrentMode;
                if (i18 == 169 || i18 == 208) {
                    this.mFastmotionProAlertRecordingText.setText("00:00");
                    Completable.create(new O.a(this.mFastmotionProAlertRecordingText)).subscribe();
                }
            }
        } else if (i10 == 2) {
            this.mIsVideoRecording = false;
            this.mLlAlertRecordingTimeView.setVisibility(8);
            this.mAlertRecordingTextNumerator.setVisibility(8);
            this.mAlertRecordingTextDenominator.setVisibility(8);
            this.mAlertRecordingInfinityDenominator.setVisibility(8);
            this.mAlertMaxRecordingText.setVisibility(8);
            this.mRecordTimeRotateManagerOpt.ifPresent(new C1520g(this, i14));
            ImageView manualParameterDescriptionTip2 = getManualParameterDescriptionTip();
            ImageView manualParameterResetTip2 = getManualParameterResetTip();
            if (isVideoCastIntent()) {
                alertCastVideoHint(8, R.string.guu);
                if (manualParameterDescriptionTip2 != null) {
                    manualParameterDescriptionTip2.setVisibility(8);
                }
                Log.d(this.TAG, "camerapicker:setRecordingTimeState:videocast-stop：gone", new Object[0]);
            }
            if (this.mIsESPFeatureTipVisibleBeforeRecording) {
                this.mIsESPFeatureTipVisibleBeforeRecording = false;
                ColorImageView eSPFeatureTip3 = getESPFeatureTip();
                if (eSPFeatureTip3 != null) {
                    eSPFeatureTip3.setVisibility(0);
                }
            }
            int i19 = this.mCurrentMode;
            if (i19 == 180) {
                if (this.mIsParameterResetVisibleBeforeRecording) {
                    this.mIsParameterResetVisibleBeforeRecording = false;
                    if (manualParameterResetTip2 != null) {
                        manualParameterResetTip2.setVisibility(0);
                    }
                }
                if (this.mIsParameterDescriptionVisibleBeforeRecording) {
                    this.mIsParameterDescriptionVisibleBeforeRecording = false;
                    if (manualParameterDescriptionTip2 != null) {
                        manualParameterDescriptionTip2.setVisibility(0);
                    }
                }
                alphaAnimation = this.mBlingAnimation;
                if (alphaAnimation != null) {
                    alphaAnimation.cancel();
                }
                if (this.mAlertRecordingText.getVisibility() != 0 || this.mAlertRecordingText.getAlpha() == 0.0f) {
                    O.b.e(this.mAlertRecordingText);
                } else {
                    Completable.create(new O.b(this.mAlertRecordingText)).subscribe();
                }
                i12 = this.mCurrentMode;
                if (i12 != 169 || i12 == 208) {
                    O.b bVar = new O.b(this.mFastmotionProAlertRecordingText);
                    bVar.e = true;
                    Completable.create(bVar).subscribe();
                }
                if (this.mCurrentMode == 190) {
                    this.mAlertRecordingText.setText("0:00");
                }
                updateFlashForPhotoRecording(false);
            } else {
                if (i19 == 169) {
                    boolean z10 = C3593b.f29847h;
                    C3593b c3593b2 = C3593b.C0436b.f29857a;
                    if (c3593b2.q0() || c3593b2.r0()) {
                    }
                    alphaAnimation = this.mBlingAnimation;
                    if (alphaAnimation != null) {
                    }
                    if (this.mAlertRecordingText.getVisibility() != 0) {
                        O.b.e(this.mAlertRecordingText);
                        i12 = this.mCurrentMode;
                        if (i12 != 169) {
                            O.b bVar2 = new O.b(this.mFastmotionProAlertRecordingText);
                            bVar2.e = true;
                            Completable.create(bVar2).subscribe();
                            if (this.mCurrentMode == 190) {
                            }
                            updateFlashForPhotoRecording(false);
                        }
                    }
                }
                int i20 = this.mCurrentMode;
                if ((i20 == 187 || i20 == 227) && this.mIsParameterDescriptionVisibleBeforeRecording) {
                    this.mIsParameterDescriptionVisibleBeforeRecording = false;
                    if (manualParameterDescriptionTip2 != null) {
                        manualParameterDescriptionTip2.setVisibility(0);
                    }
                }
                alphaAnimation = this.mBlingAnimation;
                if (alphaAnimation != null) {
                }
                if (this.mAlertRecordingText.getVisibility() != 0) {
                }
            }
        } else if (i10 == 3) {
            if (isVideoCastIntent()) {
                alertCastVideoHint(0, R.string.guu);
                ImageView manualParameterDescriptionTip3 = getManualParameterDescriptionTip();
                if (manualParameterDescriptionTip3 != null) {
                    manualParameterDescriptionTip3.setVisibility(0);
                }
                Log.d(this.TAG, "camerapicker:setRecordingTimeState:videocast-stop：show", new Object[0]);
            }
            if (this.mBlingAnimation == null) {
                AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
                this.mBlingAnimation = alphaAnimation2;
                alphaAnimation2.setDuration(400L);
                this.mBlingAnimation.setStartOffset(100L);
                this.mBlingAnimation.setInterpolator(new DecelerateInterpolator());
                this.mBlingAnimation.setRepeatMode(2);
                this.mBlingAnimation.setRepeatCount(-1);
            }
            this.mAlertRecordingText.startAnimation(this.mBlingAnimation);
        } else if (i10 == 4) {
            if (isVideoCastIntent()) {
                alertCastVideoHint(8, R.string.guu);
                ImageView manualParameterDescriptionTip4 = getManualParameterDescriptionTip();
                if (manualParameterDescriptionTip4 != null) {
                    manualParameterDescriptionTip4.setVisibility(8);
                }
                Log.d(this.TAG, "camerapicker:setRecordingTimeState:videocast-resume：gone", new Object[0]);
            }
            AlphaAnimation alphaAnimation3 = this.mBlingAnimation;
            if (alphaAnimation3 != null) {
                alphaAnimation3.cancel();
            }
        }
        this.mAlertRecordingText.setTextColor(Y.d.f10231c.a(R.color.top_config_color_mm, true));
    }

    public void setShow(boolean z4) {
        this.mShow = z4;
    }

    @Override // com.android.camera.VolumeControlPanel.a
    @JacocoIgnore(ignore = false, key = "isSupportAudioMapMove", type = 0)
    public void setSilenceUpSwitchTarget(boolean z4) {
        this.mVolumeControlAnimationView.cancelAnimation();
        this.mVolumeControlAnimationView.setScale(0.34f);
        this.mVolumeControlAnimationView.setAnimation(z4 ? R.raw.volume_silence : R.raw.volume_up);
        this.mVolumeControlAnimationView.setProgress(0.9f);
        this.mVolumeControlAnimationView.playAnimation();
        AudioMapMove audioMapMove = getAudioMapMove();
        if (audioMapMove == null || audioMapMove.getVisibility() != 8) {
            return;
        }
        this.mVolumeControlAnimationView.setVisibility(0);
    }

    @Override // com.android.camera.AudioMapMove.a
    @JacocoIgnore(ignore = false, key = "isSupportAudioMapMove", type = 0)
    public void setUpAudioMapPressAnimator() {
        setPostDelayedTime();
    }

    public void setViewTopMargin(View view, int i10) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        marginLayoutParams.topMargin = i10;
        view.setLayoutParams(marginLayoutParams);
        ViewCompat.setTranslationY(view, 0.0f);
    }

    @JacocoIgnore(ignore = false, key = "isSupportAudioMapMove", type = 0)
    public void setVolumeControlAnimationViewVisibility(int i10) {
        LottieAnimationView lottieAnimationView = this.mVolumeControlAnimationView;
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(i10);
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportAudioMapMove", type = 0)
    public void setVolumeControlPanelGone(int i10) {
        VolumeControlPanel volumeControlPanel = getVolumeControlPanel();
        if (volumeControlPanel != null) {
            volumeControlPanel.setVisibility(i10);
        }
    }

    public void setVolumeControlPanelIsHorizontal() {
        this.mVolumeControlPanel.setIsHorizontal(true);
    }

    @JacocoIgnore(ignore = false, key = "isSupportAudioMapMove", type = 0)
    public void setVolumeControlPanelVisibility(int i10) {
        VolumeControlPanel volumeControlPanel = getVolumeControlPanel();
        if (volumeControlPanel != null) {
            volumeControlPanel.setVisibility(i10);
        }
    }

    @Override // com.android.camera.AudioMapMove.a
    @JacocoIgnore(ignore = false, key = "isSupportAiAudioNew", type = 0)
    public void setVolumeControlValue(float f10) {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (D.a.b()) {
            return;
        }
        if (this.mVolumeControlValue - f10 <= getResources().getDimensionPixelSize(R.dimen.dt5) && com.android.camera.data.data.j.q() && com.android.camera.data.data.j.l(this.mCurrentMode) <= 0.0f) {
            com.android.camera.data.data.j.s0(false);
            setSilenceUpSwitchTarget(true);
        } else if (this.mVolumeControlValue - f10 > getResources().getDimensionPixelSize(R.dimen.dt5) && !com.android.camera.data.data.j.q()) {
            com.android.camera.data.data.j.s0(true);
            setSilenceUpSwitchTarget(false);
        }
        VolumeControlPanel volumeControlPanel = getVolumeControlPanel();
        if (volumeControlPanel != null) {
            volumeControlPanel.setValue(f10);
        }
    }

    public void showMishotLeftTips(boolean z4) {
    }

    public void showRecordingTime() {
        if (this.mIsVideoRecording) {
            RecordingTimeView recordingTimeView = this.mLlAlertRecordingTimeView;
            if (recordingTimeView != null) {
                recordingTimeView.setVisibility(0);
            }
            TextView textView = this.mAlertRecordingText;
            if (textView != null) {
                AlphaAnimation alphaAnimation = this.mBlingAnimation;
                if (alphaAnimation != null) {
                    textView.startAnimation(alphaAnimation);
                }
                this.mAlertRecordingText.setVisibility(0);
            }
        }
    }

    public void showRightPart(boolean z4) {
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    public boolean supportAnimationComposite() {
        return false;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        TopAlertImp topAlertImp = this.mTopAlerImp;
        if (topAlertImp != null) {
            topAlertImp.unRegisterProtocol();
        }
    }

    public void updateAudioMapUI() {
        if (com.android.camera.data.data.h.J0(this.mCurrentMode)) {
            animateViews(1, true, (View) this.mAudioGraphContainer);
            setVolumeControlPanelGone(8);
            alertAudioMap(0);
            alertVolumeControlAnimationView(8);
        } else {
            animateViews(-1, false, (View) this.mAudioGraphContainer);
        }
        checkDependingVisible();
    }

    public void updateEndGravityTip() {
        LinearLayout linearLayout = this.mEndGravityTipLayout;
        if (linearLayout != null) {
            ViewTreeObserver viewTreeObserver = linearLayout.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnGlobalLayoutListener(this.mOnGlobalLayoutListener);
            }
            viewTreeObserver.addOnGlobalLayoutListener(this.mOnGlobalLayoutListener);
        }
    }

    public void updateFastmotionProRecordingTime(String str, String str2) {
        setTimeContentDescription(this.mAlertRecordingText, str);
        setTimeContentDescription(this.mFastmotionProAlertRecordingText, str2);
        this.mAlertRecordingText.setText(str);
        this.mFastmotionProAlertRecordingText.setText(str2);
    }

    public void updateHistogramStatsData(int[] iArr) {
        HistogramView histogramView = getHistogramView();
        if (histogramView != null) {
            System.arraycopy(iArr, 0, histogramView.e, 0, 256);
        }
    }

    public void updateHistogramUI() {
        if (com.android.camera.data.data.h.I0(this.mCurrentMode)) {
            animateViews(1, true, (View) this.mLightGraphRootContainer);
            refreshHistogramStatsView();
        } else {
            animateViews(-1, false, (View) this.mLightGraphRootContainer);
        }
        checkDependingVisible();
    }

    @JacocoIgnore(ignore = false, key = "supportLyingDirectHint", type = 0)
    public void updateLyingDirectHint(boolean z4) {
        if (z4 && this.mTopTipLayout.indexOfChild(getLyingDirectHintText()) == -1) {
            addViewToTipLayout(getLyingDirectHintText(), new RunnableC0556f(this, 15), new F0(1));
        } else {
            if (z4 || this.mTopTipLayout.indexOfChild(getLyingDirectHintText()) == -1) {
                return;
            }
            removeViewToTipLayout(getLyingDirectHintText());
        }
    }

    @JacocoIgnore(ignore = false, key = "supportProVideo", type = 0)
    public void updateProVideoRecordingSimpleView(boolean z4) {
        LottieAnimationView proVideoRecordingSimpleView = getProVideoRecordingSimpleView();
        if (proVideoRecordingSimpleView != null) {
            if (z4) {
                proVideoRecordingSimpleView.setVisibility(0);
                proVideoRecordingSimpleView.setContentDescription(getString(R.string.etu) + ab.b + getString(R.string.eqs));
                return;
            }
            proVideoRecordingSimpleView.setVisibility(8);
            if (com.android.camera.data.data.v.K()) {
                if (this.mCurrentMode != 180) {
                    Z.a.i().m("pref_pro_video_recording_simple", false);
                }
                InterfaceC1065d0.impl().ifPresent(new com.android.camera.features.mode.capture.i(5));
                G0.impl().ifPresent(new C0693i0(this, 10));
                this.mIsMaskCoverVisibleBeforeRecording = false;
                if (com.android.camera.data.data.h.I0(this.mCurrentMode)) {
                    animateViews(1, true, (View) this.mLightGraphRootContainer);
                }
                if (com.android.camera.data.data.h.J0(this.mCurrentMode)) {
                    animateViews(1, true, (View) this.mAudioGraphContainer);
                }
                checkDependingVisible();
                if (this.mIsVideoUltraClearTipVisibleBeforeProVideoSimple) {
                    this.mIsVideoUltraClearTipVisibleBeforeProVideoSimple = false;
                    Completable.create(new O.a(this.mVideoUltraClearTip)).subscribe();
                }
            }
        }
    }

    public void updateRecordingTime(String str) {
        setTimeContentDescription(this.mAlertRecordingText, str);
        this.mAlertRecordingText.setText(str);
    }

    public void updateRecordingTimeStyle(boolean z4) {
        if (!z4) {
            this.mAlertRecordingText.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        } else if (getContext() == null || !Xb.I.b(getContext())) {
            this.mAlertRecordingText.setCompoundDrawablesWithIntrinsicBounds(R.drawable.v6_ic_video_recordtime_indicator, 0, 0, 0);
        } else {
            this.mAlertRecordingText.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.v6_ic_video_recordtime_indicator, 0);
        }
    }

    public void updateSimpleView() {
        LottieAnimationView proVideoRecordingSimpleView = getProVideoRecordingSimpleView();
        if (this.mCurrentMode != 180 || proVideoRecordingSimpleView == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) proVideoRecordingSimpleView.getLayoutParams();
        if (C3290b.P()) {
            layoutParams.topMargin = C3290b.D(getContext());
            layoutParams.setMarginStart(getResources().getDimensionPixelSize(R.dimen.d4k) + ((C3290b.g(5).width() - com.android.camera.data.data.v.i().width()) / 2));
        } else {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.e.getClass();
            layoutParams.gravity = GravityCompat.START;
            layoutParams.topMargin = ((C3290b.E() - getResources().getDimensionPixelSize(R.dimen.db5)) / 2) + C3290b.H();
            layoutParams.setMarginStart(getResources().getDimensionPixelSize(R.dimen.db4) + ((C3290b.g(11).width() - C3290b.F(getContext())) / 2));
        }
        proVideoRecordingSimpleView.setLayoutParams(layoutParams);
    }

    public void updateTopAlertLayout() {
        if (C3290b.T() || C3290b.X()) {
            updateTopAlertLayoutForSimpleMode(this.mTopTipLayout, this.mCurrentMode, getDegree());
        } else if (!C3290b.Y() && !C3294f.z() && (com.android.camera.module.L.b(this.mCurrentMode) || isBothLandscapeMode() || isLeftLandscapeMode() || isLandScape() || (C0628t2.f402f.d && this.mCurrentMode == 182))) {
            initLandscapeTopTipLayout(this.mTopTipLayout, this.mCurrentMode, getDegree());
            checkChildMargin(true);
        } else if (C3290b.P()) {
            initLaptopTopTipLayout(this.mTopTipLayout, this.mCurrentMode);
            checkChildMargin(false);
        } else {
            initPortraitTopTipLayout(this.mTopTipLayout, this.mCurrentMode);
            checkChildMargin(false);
        }
        initProParameterGraph();
    }

    public void updateTopAlertLayoutForRecording(Boolean bool) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mTopTipLayout.getLayoutParams();
        if (bool.booleanValue()) {
            layoutParams.topMargin = getResources().getDimensionPixelOffset(R.dimen.dha) + C3290b.D(getContext());
        } else {
            layoutParams.topMargin = C3290b.D(getContext());
        }
        this.mTopTipLayout.setLayoutParams(layoutParams);
    }

    public void updateVideoTagView() {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.mTagFullLayout.getLayoutParams();
        marginLayoutParams.height = C3290b.E();
        if (C3290b.P()) {
            marginLayoutParams.topMargin = this.mTagFullLayout.getResources().getDimensionPixelSize(R.dimen.dsp) + C3290b.H();
            if (C3290b.W()) {
                marginLayoutParams.setMarginEnd(this.mTagFullLayout.getResources().getDimensionPixelSize(R.dimen.dsn) + C3290b.u() + ((C3290b.g(5).width() - com.android.camera.data.data.v.i().width()) / 2));
            } else {
                marginLayoutParams.setMarginEnd(this.mTagFullLayout.getResources().getDimensionPixelSize(R.dimen.dsn) + (C3290b.F(getContext()) - C3290b.l()));
            }
        } else {
            marginLayoutParams.topMargin = this.mTagFullLayout.getResources().getDimensionPixelSize(R.dimen.dsp) + C3290b.H();
            marginLayoutParams.setMarginEnd(this.mTagFullLayout.getResources().getDimensionPixelSize(R.dimen.dsn) + C3290b.u());
        }
        this.mTagFullLayout.setLayoutParams(marginLayoutParams);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public void updateView(View view, @Nullable Bundle bundle) {
        super.updateView(view, bundle);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mRootLayout.getLayoutParams();
        layoutParams.height = -2;
        layoutParams.width = -1;
        this.mRootLayout.setLayoutParams(layoutParams);
        this.mRecordTimeRotateManagerOpt.ifPresent(new C1519f(this, 1));
        setViewTopMargin(this.mEndGravityTipLayout, getAlertTopMargin());
        setViewTopMargin(this.mStartGravityTipLayout, getAlertStartGravityTipLayoutTopMargin());
        setViewStartMargin(this.mStartGravityTipLayout, getResources().getDimensionPixelSize(R.dimen.dmy));
        updateTopAlertLayout();
        HistogramView histogramView = getHistogramView();
        if (histogramView != null) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) histogramView.getLayoutParams();
            layoutParams2.width = -1;
            layoutParams2.height = -1;
            layoutParams2.topMargin = (int) 0.0f;
            layoutParams2.bottomMargin = (int) 0.0f;
            layoutParams2.leftMargin = (int) 0.0f;
            layoutParams2.rightMargin = (int) 0.0f;
            histogramView.setLayoutParams(layoutParams2);
            histogramView.setBackground(null);
        }
        updateEndGravityTip();
        updateSimpleView();
        updateVideoTagView();
        refreshSlideSwitchButton();
        setProParameterGraphMargin(((u0) Z.a.i().v(u0.class)).b());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private void addViewToTipLayout(View view, boolean z4, int i10, int i11, LinearLayout.LayoutParams layoutParams, int i12, boolean z7) {
        LinearLayout linearLayout;
        if (view == null || (linearLayout = this.mTopTipLayout) == null || linearLayout.indexOfChild(view) != -1) {
            return;
        }
        if (!z4 || !this.mIsAlertAnim) {
            this.mTopTipLayout.setLayoutTransition(null);
        } else if (this.mTopTipLayout.getLayoutTransition() != customStubViewTransition(i10, i11)) {
            this.mTopTipLayout.setLayoutTransition(customStubViewTransition(i10, i11));
        }
        addTextViewShadowStyle(view);
        try {
            if (i12 < 0) {
                this.mTopTipLayout.addView(view);
            } else {
                this.mTopTipLayout.addView(view, i12);
            }
        } catch (Exception unused) {
            Log.w(this.TAG, "The specified child already has a parent. You must call removeView() on the child's parent first", new Object[0]);
        }
        if (layoutParams == null) {
            layoutParams = new LinearLayout.LayoutParams(-2, -2);
            int dimension = (int) getResources().getDimension(R.dimen.dpu);
            layoutParams.leftMargin = dimension;
            layoutParams.rightMargin = dimension;
            if (z7 || (C3290b.W() && isLiveRecording())) {
                layoutParams.topMargin = dimension * 2;
                Log.d(this.TAG, " layoutParams " + layoutParams.topMargin, new Object[0]);
            }
            view.setPadding(getResources().getDimensionPixelSize(R.dimen.dpt), getResources().getDimensionPixelSize(R.dimen.dpx), getResources().getDimensionPixelSize(R.dimen.dpt), getResources().getDimensionPixelSize(R.dimen.dpx));
        }
        if (view instanceof TextView) {
            if (isAlertWidthLimitNeeded()) {
                int width = C3294f.f28101g;
                LinearLayout linearLayout2 = this.mGraphContainer;
                if (linearLayout2 != null) {
                    width = C3294f.f28101g - ((this.mGraphContainer.getWidth() + (Xb.I.d(linearLayout2) ? C3294f.f28101g - this.mGraphContainer.getRight() : this.mGraphContainer.getLeft())) * 2);
                }
                int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.dpw);
                if (width <= 0) {
                    width = dimensionPixelSize;
                }
                ((TextView) view).setMaxWidth(Math.min(width, dimensionPixelSize));
            } else {
                ((TextView) view).setMaxWidth(Integer.MAX_VALUE);
            }
        }
        view.setLayoutParams(layoutParams);
        if (C0628t2.f402f.d) {
            view.setOnClickListener(new R1.a(this, 2));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private void addViewToToastLayout(View view, boolean z4, int i10) {
        LinearLayout toastTopTipLayout = getToastTopTipLayout();
        if (view == null || toastTopTipLayout == null || toastTopTipLayout.indexOfChild(view) != -1) {
            return;
        }
        if (!C3290b.b() && toastTopTipLayout.getChildCount() >= 4) {
            this.mShortDurationToastTip = "unknow";
            removeViewToToastLayout(getToastSwitchTip(), false);
        }
        if (z4 && this.mIsAlertAnim) {
            if (toastTopTipLayout.getLayoutTransition() == null || toastTopTipLayout.getLayoutTransition() != customToastLayoutTransition()) {
                setToastTipLayoutParams(true);
            }
            if (this.mTopTipLayout.getLayoutTransition() != customStubViewTransition(300, 200)) {
                this.mTopTipLayout.setLayoutTransition(customStubViewTransition(300, 200));
            }
        } else {
            setToastTipLayoutParams(false);
            this.mTopTipLayout.setLayoutTransition(null);
        }
        S3.j.impl().ifPresent(new E0(this, 10));
        addTextViewShadowStyle(view);
        if (i10 < 0) {
            toastTopTipLayout.addView(view);
        } else {
            toastTopTipLayout.addView(view, i10);
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        layoutParams.width = -2;
        layoutParams.height = -2;
        view.setLayoutParams(layoutParams);
        if (C0628t2.f402f.d) {
            view.setOnClickListener(new N2.a(this, 1));
        }
        if (toastTopTipLayout.getChildCount() > 0) {
            toastTopTipLayout.setVisibility(0);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @SuppressLint({"ResourceType"})
    public void alertTopHint(int i10, @StringRes int i11, long j10) {
        String string;
        if (i11 > 0 && i10 == 0) {
            this.mTopHintTextResource = i11;
        } else if (i10 == 8) {
            this.mTopHintTextResource = 0;
        }
        if (this.mTopHintTextResource == 0) {
            string = null;
            i10 = 8;
        } else {
            string = getString(i11);
        }
        updateTopHint(i10, string, j10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void initEndGravityTipLayout(boolean z4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.mEndGravityTipLayout.getLayoutParams();
        if (C3290b.P()) {
            setViewEndMargin(this.mEndGravityTipLayout, C3290b.W() ? (C3290b.p(((u0) Z.a.i().v(u0.class)).b()).width() - getResources().getDimensionPixelSize(R.dimen.dms)) - getResources().getDimensionPixelSize(R.dimen.dqk) : C3290b.p(((u0) Z.a.i().v(u0.class)).b()).left + getWidthGapMargin());
            setViewTopMargin(this.mEndGravityTipLayout, C3290b.D(getContext()) + getHeightGapMargin());
            return;
        }
        if (C3290b.N()) {
            marginLayoutParams.topMargin = getAlertTopMargin() - getResources().getDimensionPixelOffset(R.dimen.dc4);
            marginLayoutParams.setMarginEnd(getResources().getDimensionPixelSize(R.dimen.dn7) + ((C3290b.g(5).width() - com.android.camera.data.data.v.i().width()) / 2));
            this.mEndGravityTipLayout.setLayoutParams(marginLayoutParams);
            return;
        }
        if (C3290b.T()) {
            animateViews(1, (List<Completable>) null, this.mEndGravityTipLayout);
            marginLayoutParams.topMargin = getAlertTopMargin() - getResources().getDimensionPixelOffset(R.dimen.dc4);
            if (this.mIsRTL) {
                marginLayoutParams.setMarginEnd((C3294f.f28101g - getResources().getDimensionPixelSize(R.dimen.dqk)) - getResources().getDimensionPixelSize(R.dimen.bf0));
            } else {
                marginLayoutParams.setMarginEnd(getResources().getDimensionPixelSize(R.dimen.bf0));
            }
            this.mEndGravityTipLayout.setLayoutParams(marginLayoutParams);
            return;
        }
        if (!C3290b.X()) {
            if (!C3290b.U()) {
                updateDefaultTipLayout(getDegree());
                return;
            } else {
                setViewEndMargin(this.mEndGravityTipLayout, C1056g.a(getContext(), 4, C3294f.f28108n).getMarginEnd() + getWidthGapMargin());
                setViewTopMargin(this.mEndGravityTipLayout, getAlertTopMargin() + getHeightGapMargin());
                return;
            }
        }
        animateViews(1, (List<Completable>) null, this.mEndGravityTipLayout);
        marginLayoutParams.topMargin = getResources().getDimensionPixelOffset(R.dimen.dc3);
        if (this.mIsRTL) {
            marginLayoutParams.setMarginEnd(getResources().getDimensionPixelSize(R.dimen.bf1));
        } else {
            marginLayoutParams.setMarginEnd((C3294f.f28101g - getResources().getDimensionPixelSize(R.dimen.dqk)) - getResources().getDimensionPixelSize(R.dimen.bf1));
        }
        this.mEndGravityTipLayout.setLayoutParams(marginLayoutParams);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void removeViewToTipLayout(View view, boolean z4) {
        LinearLayout linearLayout;
        if (view == null || (linearLayout = this.mTopTipLayout) == null || linearLayout.indexOfChild(view) == -1) {
            return;
        }
        if (!z4 || !this.mIsAlertAnim) {
            this.mTopTipLayout.setLayoutTransition(null);
        } else if (this.mTopTipLayout.getLayoutTransition() != customStubViewTransition(300, 200)) {
            this.mTopTipLayout.setLayoutTransition(customStubViewTransition(300, 200));
        }
        this.mTopTipLayout.removeView(view);
        this.mIsAlertAnim = true;
        if (this.mTopTipLayout.getChildCount() <= 0) {
            this.mTopTipLayout.removeAllViews();
            S3.j.impl().ifPresent(new i1(10));
        }
    }

    public void alertTopBarOperationalTip(String str, int i10, CharSequence charSequence, long j10) {
        if ((i10 == 0 || str.equals(this.mShortDurationOperationalTip)) && charSequence != null) {
            if (i10 == 0 && !this.mShortDurationOperationalTip.equals(str) && !this.mShortDurationOperationalTip.equals("unknow")) {
                this.mShortDurationOperationalTip = "unknow";
                removeViewToTipLayout(getTopBarOperationalTip());
            }
            this.mHandler.removeCallbacks(this.mTopBarOperationalTipRunnable);
            if (i10 == 0) {
                this.mShortDurationOperationalTip = str;
                getTopBarOperationalTip().setText(charSequence);
                getTopBarOperationalTip().setContentDescription(charSequence);
                addViewToTipLayout(getTopBarOperationalTip(), true, 300, 200, null, 1);
                if (j10 >= 0) {
                    this.mHandler.postDelayed(this.mTopBarOperationalTipRunnable, j10);
                    return;
                }
                return;
            }
            if (charSequence.equals(getTopBarOperationalTip().getText())) {
                this.mShortDurationOperationalTip = "unknow";
                removeViewToTipLayout(getTopBarOperationalTip());
            }
        }
    }

    public void alertVideoUltraClear(int i10, String str, boolean z4) {
        if (this.mVideoUltraClearTip.getVisibility() == 8 && i10 == 8) {
            return;
        }
        if (i10 == 0 && z4) {
            this.mVideoUltraClearTip.setVisibility(i10);
            ViewCompat.setAlpha(this.mVideoUltraClearTip, 0.0f);
            ViewCompat.animate(this.mVideoUltraClearTip).alpha(1.0f).setDuration(320L).start();
        } else {
            this.mVideoUltraClearTip.setVisibility(i10);
        }
        if (C3290b.M()) {
            S3.j.impl().ifPresent(new com.android.camera.fragment.s(2, (byte) 0));
        } else {
            S3.j.impl().ifPresent(new C0740x0(this, 12));
        }
        if (i10 == 0) {
            this.mVideoUltraClearTip.setTextSize(0, getResources().getDimensionPixelSize(R.dimen.doi));
            this.mVideoUltraClearTip.setTextSize(2, 13.74f);
            if (str != null && str.equalsIgnoreCase(getString(R.string.guv))) {
                this.mVideoUltraClearTip.setText((CharSequence) null);
                this.mVideoUltraClearTip.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.avd_video_cclock_logo, 0);
            } else if (str != null && str.equalsIgnoreCase(getString(R.string.gwe))) {
                this.mVideoUltraClearTip.setText((CharSequence) null);
                this.mVideoUltraClearTip.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.avd_true_colour_logo, 0);
            } else {
                this.mVideoUltraClearTip.setText(str);
                this.mVideoUltraClearTip.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            }
            this.mVideoUltraClearTip.setContentDescription(str);
        }
        updateEndGravityTip();
    }

    @SuppressLint({"ResourceType"})
    public void alertRecommendTipHint(int i10, @StringRes int i11, long j10) {
        alertRecommendTipHint(i10, i11 <= 0 ? null : getString(i11), j10);
    }

    @SuppressLint({"ResourceType"})
    public void alertRecommendTipHintIfAccessible(int i10, @StringRes int i11, long j10) {
        alertRecommendTipHintIfAccessible(i10, i11 <= 0 ? null : getString(i11), j10);
    }

    public void alertRecommendDescTip(String str, int i10, String str2, long j10) {
        if ((i10 == 0 || str.equals(this.mShortDurationDescriptionTip)) && !TextUtils.isEmpty(str2)) {
            if (i10 == 0 && !this.mShortDurationDescriptionTip.equals("unknow")) {
                this.mShortDurationDescriptionTip = "unknow";
                removeViewToTipLayout(getRecommendTip());
            }
            this.mHandler.removeCallbacks(this.mAlertRecommendDescRunable);
            if (i10 == 0) {
                this.mShortDurationDescriptionTip = str;
                getRecommendTip().setText(str2);
                getRecommendTip().setContentDescription(str2);
                addViewToTipLayout(getRecommendTip());
                if (j10 >= 0) {
                    ((v) this.mAlertRecommendDescRunable).getClass();
                    this.mHandler.postDelayed(this.mAlertRecommendDescRunable, j10);
                    return;
                }
                return;
            }
            if (str2.equals(getRecommendTip().getText())) {
                this.mShortDurationDescriptionTip = "unknow";
                removeViewToTipLayout(getRecommendTip());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeViewToToastLayout(View view) {
        removeViewToToastLayout(view, true);
    }

    private void addViewToTipLayout(View view) {
        addViewToTipLayout(view, true, 300, 200, null, -1);
    }

    private void addViewToTipLayout(View view, boolean z4, LinearLayout.LayoutParams layoutParams, Runnable runnable, Runnable runnable2) {
        LinearLayout linearLayout;
        if (view == null || (linearLayout = this.mTopTipLayout) == null || linearLayout.indexOfChild(view) != -1) {
            return;
        }
        if (z4 && this.mIsAlertAnim) {
            if (this.mTopTipLayout.getLayoutTransition() != customStubViewTransition(300, 200)) {
                this.mTopTipLayout.setLayoutTransition(customStubViewTransition(300, 200));
            }
        } else {
            this.mTopTipLayout.setLayoutTransition(null);
        }
        if (runnable != null) {
            runnable.run();
        }
        S3.j.impl().ifPresent(new C0713o(this, 12));
        addTextViewShadowStyle(view);
        try {
            this.mTopTipLayout.addView(view);
        } catch (IllegalStateException unused) {
            Log.w(this.TAG, "The specified child already has a parent. You must call removeView() on the child's parent first", new Object[0]);
        }
        if (layoutParams == null) {
            layoutParams = new LinearLayout.LayoutParams(-2, -2);
        }
        view.setLayoutParams(layoutParams);
        if (runnable2 != null) {
            runnable2.run();
        }
        if (C0628t2.f402f.d) {
            view.setOnClickListener(new H1.f(this, 2));
        }
    }

    /* JADX DEBUG: Method merged with bridge method: lambda$getProVideoRecordingSimpleView$1(Landroid/view/View;)V */
    /* JADX INFO: Access modifiers changed from: private */
    @JacocoIgnore(ignore = false, key = "supportProVideo", type = 0)
    /* JADX INFO: renamed from: handleProVideoRecordingSimple, reason: merged with bridge method [inline-methods] */
    public void lambda$getProVideoRecordingSimpleView$1(View view) {
        LottieAnimationView proVideoRecordingSimpleView = getProVideoRecordingSimpleView();
        if (proVideoRecordingSimpleView == null) {
            return;
        }
        boolean zK = com.android.camera.data.data.v.K();
        StringBuilder sb2 = new StringBuilder("handleProVideoRecordingSimple ");
        sb2.append(!zK);
        LogU.i(this.TAG, sb2.toString());
        handleProVideoRecordingSimple(!zK);
        if (C0628t2.f402f.d && isAdded()) {
            proVideoRecordingSimpleView.sendAccessibilityEvent(32768);
        }
    }

    private void addViewToTipLayout(View view, Runnable runnable, Runnable runnable2) {
        addViewToTipLayout(view, true, null, runnable, runnable2);
    }
}
