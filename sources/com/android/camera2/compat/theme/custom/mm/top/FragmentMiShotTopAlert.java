package com.android.camera2.compat.theme.custom.mm.top;

import A.C0598n1;
import A.C0628t2;
import V3.InterfaceC1065d0;
import V3.InterfaceC1082m;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.SurfaceTexture;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.GravityCompat;
import com.android.camera.AudioMapMove;
import com.android.camera.R;
import com.android.camera.VolumeControlPanel;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.fragment.top.FragmentTopAlert;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.ui.BatteryView;
import com.android.camera.ui.HistogramView;
import com.arcsoft.camera.wideselfie.ArcWideSelfieDef;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.engine.Log;
import com.xiaomi.onetrack.util.ab;
import io.reactivex.Completable;
import j6.C2796a;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class FragmentMiShotTopAlert extends FragmentTopAlert implements View.OnClickListener {
    private static final String FONT_MISANS_PATH = Wb.f.b("ro.miui.ui.font.mi_font_path", "/system/fonts/MiSansVF.ttf");
    private static final String TAG = "FragmentMiShotTopAlert";
    private FrameLayout audioMainLayout;
    private int currentComputeMode;
    private int lastDegree;
    private ImageView littlePointView;
    private BatteryReceiver mBatteryReceiver;
    private BatteryView mBatteryView;
    private TextView mCalculateTimeTextView;
    private ImageView mCloseView;
    private FrameLayout mComputeLayout;
    private TextView mDolbyView;
    private ImageView mEisView;
    private V1.m mExtraConfigContainer;
    private HistogramView mHistogramView;
    private boolean mIsNormalLayout;
    private LinearLayout mLeftTips;
    private ImageView mLogView;
    private LinearLayout mMiShotAlertContent;
    private LinearLayout mMiShotAlertLayout;
    private LinearLayout mNormalRecordingLayout;
    private TextView mNormalRecordingTextView;
    private LinearLayout mPadRecordingLayout;
    private TextView mPadRecordingTextView;
    private boolean mRTL;
    private LinearLayout mRecordingLayout;
    private TextView mRecordingTextView;
    private List<View> mRotateViews;
    private SurfaceTexture mSurfaceTexture;
    private TextureView mTextureView;
    private LinearLayout mTipLayout;
    private AudioMapMove mishotAudioMapMove;
    private LinearLayout rightLayout;

    public class BatteryReceiver extends BroadcastReceiver {
        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR (r1v0 com.android.camera2.compat.theme.custom.mm.top.FragmentMiShotTopAlert) A[MD:(com.android.camera2.compat.theme.custom.mm.top.FragmentMiShotTopAlert):void (m)] (LINE:1) call: com.android.camera2.compat.theme.custom.mm.top.FragmentMiShotTopAlert.BatteryReceiver.<init>(com.android.camera2.compat.theme.custom.mm.top.FragmentMiShotTopAlert):void type: THIS */
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public /* synthetic */ BatteryReceiver(FragmentMiShotTopAlert fragmentMiShotTopAlert, int i10) {
            this();
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            BatteryView batteryView = FragmentMiShotTopAlert.this.mBatteryView;
            batteryView.f15954a = intent.getIntExtra(com.xiaomi.onetrack.b.a.d, 0) / intent.getIntExtra("scale", 100);
            batteryView.invalidate();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        private BatteryReceiver() {
        }
    }

    private void applyViewsRotate(int i10) {
        List<View> list = this.mRotateViews;
        if (list == null || list.size() == 0) {
            return;
        }
        Iterator<View> it = this.mRotateViews.iterator();
        while (it.hasNext()) {
            it.next().setRotation(i10);
        }
    }

    public static Typeface getRecordTextTypeface() {
        String str = FONT_MISANS_PATH;
        return new File(str).exists() ? new Typeface.Builder(str).setFontVariationSettings("'wght' 400").build() : Typeface.create(com.google.android.exoplayer2.C.SANS_SERIF_NAME, 0);
    }

    @JacocoForceIgnore
    private void initPadOrFoldRotation(boolean z4) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mMiShotAlertLayout.getLayoutParams();
        layoutParams.width = -1;
        ((LinearLayout.LayoutParams) this.mMiShotAlertContent.getLayoutParams()).topMargin = getResources().getDimensionPixelSize(R.dimen.cg4);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.mLeftTips.getLayoutParams();
        this.mCloseView.setVisibility(8);
        layoutParams2.setMarginStart(0);
        int iH = z4 ? C3290b.H() : getResources().getDimensionPixelSize(R.dimen.dr6);
        int iB = K2.j.b(1, C3294f.f28101g, 2);
        if (C3294f.f28108n) {
            if (this.mExtraConfigContainer != null) {
                showRightPart2(true);
            }
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.mTipLayout.getLayoutParams();
            layoutParams3.topMargin = z4 ? getResources().getDimensionPixelSize(R.dimen.cfv) : getResources().getDimensionPixelSize(R.dimen.doy);
            this.mTipLayout.setLayoutParams(layoutParams3);
            LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) this.mRecordingTextView.getLayoutParams();
            layoutParams4.gravity = 1;
            layoutParams4.setMarginEnd(0);
            layoutParams4.setMarginStart(0);
            layoutParams4.topMargin = 0;
            this.mRecordingTextView.setLayoutParams(layoutParams4);
            FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) this.mRecordingLayout.getLayoutParams();
            layoutParams5.gravity = 1;
            layoutParams5.width = -2;
            layoutParams5.topMargin = 0;
            layoutParams4.setMarginEnd(getResources().getDimensionPixelSize(R.dimen.cfx));
            iB = getResources().getDimensionPixelSize(R.dimen.cga);
            this.mCloseView.setVisibility(0);
            layoutParams2.setMarginStart(getResources().getDimensionPixelSize(R.dimen.cfq));
            layoutParams5.topMargin = z4 ? C3290b.G() : getResources().getDimensionPixelSize(R.dimen.cfp);
            this.mRecordingLayout.setLayoutParams(layoutParams5);
        } else {
            iH = z4 ? C3290b.G() : getResources().getDimensionPixelSize(R.dimen.cft);
            if (this.mExtraConfigContainer != null) {
                showRightPart2(false);
            }
            FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) this.mTipLayout.getLayoutParams();
            layoutParams6.topMargin = getResources().getDimensionPixelSize(R.dimen.cg8);
            this.mTipLayout.setLayoutParams(layoutParams6);
            LinearLayout.LayoutParams layoutParams7 = (LinearLayout.LayoutParams) this.mRecordingTextView.getLayoutParams();
            layoutParams7.setMarginStart(0);
            layoutParams7.topMargin = getResources().getDimensionPixelSize(R.dimen.cg4) + iH;
            layoutParams7.gravity = 48;
            layoutParams7.setMarginEnd(getResources().getDimensionPixelSize(R.dimen.cg4) + iB);
            this.mRecordingTextView.setLayoutParams(layoutParams7);
            FrameLayout.LayoutParams layoutParams8 = (FrameLayout.LayoutParams) this.mRecordingLayout.getLayoutParams();
            layoutParams8.gravity = GravityCompat.END;
            layoutParams8.width = -1;
            layoutParams8.topMargin = 0;
            this.mRecordingLayout.setLayoutParams(layoutParams8);
        }
        layoutParams.topMargin = iH;
        layoutParams.setMarginStart(iB);
        layoutParams.setMarginEnd(iB);
        this.mMiShotAlertLayout.setLayoutParams(layoutParams);
        this.mLeftTips.setLayoutParams(layoutParams2);
    }

    private void initRotateViews() {
        this.mRotateViews.add(this.mTextureView);
        this.mRotateViews.add(this.mHistogramView);
        this.mRotateViews.add(this.littlePointView);
        this.mRotateViews.add(this.mDolbyView);
        this.mRotateViews.add(this.audioMainLayout);
        this.mRotateViews.add(this.mBatteryView);
        this.mRotateViews.add(this.mEisView);
        this.mRotateViews.add(this.mCalculateTimeTextView);
        this.mRotateViews.add(this.mLogView);
        this.mRotateViews.add(this.mRecordingTextView);
        this.mRotateViews.add(this.mTipLayout);
        V1.m mVar = this.mExtraConfigContainer;
        if (mVar != null) {
            List<View> list = this.mRotateViews;
            for (int i10 = 0; i10 < mVar.f8930a; i10++) {
                list.add(mVar.d.getChildAt(i10));
            }
        }
    }

    private void initTopAlertRotation(boolean z4, View view, int i10, int i11) {
        if (view == null || C3294f.z()) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.mRecordingTextView.getLayoutParams();
        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) this.mRecordingLayout.getLayoutParams();
        layoutParams3.gravity = 16;
        layoutParams3.width = -2;
        this.mRecordingLayout.setLayoutParams(layoutParams3);
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.mTipLayout.getLayoutParams();
        LinearLayout toastTopTipLayout = getToastTopTipLayout();
        if (toastTopTipLayout != null) {
            LinearLayout.LayoutParams layoutParams5 = (LinearLayout.LayoutParams) toastTopTipLayout.getLayoutParams();
            layoutParams5.bottomMargin = getResources().getDimensionPixelSize(R.dimen.cfx);
            toastTopTipLayout.setLayoutParams(layoutParams5);
        }
        int i12 = C3290b.p(getUiStyle(i10)).top;
        layoutParams.topMargin = i12;
        if (!z4) {
            if (this.mExtraConfigContainer != null) {
                showRightPart2(false);
            }
            if (this.mRTL) {
                showLeftPart(true);
            }
            if (this.mLeftTips.getVisibility() == 4) {
                this.mLeftTips.setVisibility(0);
            }
            layoutParams2.gravity = 48;
            layoutParams2.setMarginStart(getResources().getDimensionPixelSize(R.dimen.bbf));
            this.mRecordingTextView.setLayoutParams(layoutParams2);
            if (i11 == 0) {
                this.mRecordingLayout.setPadding(0, 0, 0, 0);
            } else if (i11 == 180) {
                if (this.mRTL) {
                    this.mRecordingLayout.setPadding(0, getResources().getDimensionPixelSize(R.dimen.cg_), getResources().getDimensionPixelSize(R.dimen.bvc), 0);
                } else {
                    this.mRecordingLayout.setPadding(getResources().getDimensionPixelSize(R.dimen.bvc), getResources().getDimensionPixelSize(R.dimen.cg_), 0, 0);
                }
            }
            layoutParams4.setMarginEnd(0);
            layoutParams4.topMargin = getResources().getDimensionPixelSize(R.dimen.cg8);
            this.mTipLayout.setLayoutParams(layoutParams4);
            view.setPadding(0, 0, 0, 0);
            int i13 = C3294f.f28101g;
            layoutParams.width = i13;
            layoutParams.height = i13;
            view.setLayoutParams(layoutParams);
            view.setRotation(0.0f);
            if (i11 == 0) {
                applyViewsRotate(this.lastDegree == 270 ? CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY : 0);
                return;
            } else {
                if (i11 == 180) {
                    applyViewsRotate(180);
                    return;
                }
                return;
            }
        }
        if (this.mExtraConfigContainer != null) {
            if (!((Boolean) InterfaceC1065d0.impl().map(new A3.C0(13)).orElse(Boolean.FALSE)).booleanValue() || this.mRTL) {
                showRightPart2(true);
            } else {
                this.mExtraConfigContainer.b(2, true);
            }
        }
        layoutParams2.gravity = 16;
        layoutParams2.setMarginStart(getResources().getDimensionPixelSize(R.dimen.cg6));
        this.mRecordingTextView.setLayoutParams(layoutParams2);
        LinearLayout.LayoutParams layoutParams6 = (LinearLayout.LayoutParams) this.rightLayout.getLayoutParams();
        if (i11 == 90) {
            this.mRecordingLayout.setPadding(0, 0, 0, 0);
            layoutParams6.setMarginStart(0);
        } else if (i11 == 270) {
            if (this.mRTL) {
                this.mRecordingLayout.setPadding(0, getResources().getDimensionPixelSize(R.dimen.cg_), getResources().getDimensionPixelSize(R.dimen.bvc), 0);
            } else {
                this.mRecordingLayout.setPadding(getResources().getDimensionPixelSize(R.dimen.bvc), getResources().getDimensionPixelSize(R.dimen.cg_), 0, 0);
            }
            layoutParams6.setMarginStart(-getResources().getDimensionPixelSize(R.dimen.bvc));
        }
        Resources resources = getResources();
        boolean z7 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        layoutParams4.setMarginEnd(resources.getDimensionPixelSize(C3593b.T() ? R.dimen.cfs : R.dimen.cfr));
        layoutParams4.topMargin = getResources().getDimensionPixelSize(R.dimen.cg8);
        this.mTipLayout.setLayoutParams(layoutParams4);
        if (this.mRTL) {
            view.setPadding(0, 0, getResources().getDimensionPixelSize(R.dimen.cg3), 0);
            layoutParams.topMargin = -i12;
        } else {
            view.setPadding(0, C3294f.f28100f - C3294f.f28101g, 0, 0);
        }
        applyViewsRotate(BaseFragment.isLeftLandScape(i11) ? 0 : 180);
        int i14 = C3294f.f28100f;
        layoutParams.width = i14;
        layoutParams.height = i14;
        view.setLayoutParams(layoutParams);
        view.setTranslationY(0.0f);
        view.setRotation(90.0f);
    }

    @JacocoIgnore(ignore = false, key = "isSupportWaveform", type = 0)
    private void initWaveformStatus() {
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.t1()) {
            return;
        }
        this.mTextureView.setVisibility(8);
        this.mHistogramView.setVisibility(0);
        this.currentComputeMode = 0;
        this.mHistogramView.setClickable(false);
        this.littlePointView.setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initRightPartConfigs$2(ViewGroup viewGroup, int i10, InterfaceC1082m interfaceC1082m) {
        this.mExtraConfigContainer = interfaceC1082m.gd(viewGroup, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean lambda$initTopAlertRotation$0(InterfaceC1065d0 interfaceC1065d0) {
        return Boolean.valueOf(!interfaceC1065d0.u0(7).isEmpty());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setAudioMapMoveVolumeValue$1(float[] fArr) {
        AudioMapMove audioMapMove = this.mishotAudioMapMove;
        if (audioMapMove != null) {
            audioMapMove.b((int) fArr[0], (int) fArr[1]);
        }
    }

    private void showRightPart2(boolean z4) {
        if (this.mIsVideoRecording || com.android.camera.data.data.v.K()) {
            this.mExtraConfigContainer.b(1, z4);
        } else {
            this.mExtraConfigContainer.b(0, z4);
        }
    }

    @Override // com.android.camera.fragment.top.FragmentTopAlert
    public void alertParameterDescriptionTip(int i10, boolean z4) {
    }

    @Override // com.android.camera.fragment.top.FragmentTopAlert
    public void alertVideoUltraClear(int i10, String str, boolean z4) {
        if (this.mDolbyView.getVisibility() == 8 && i10 == 8) {
            return;
        }
        if (i10 != 0) {
            this.mDolbyView.setVisibility(8);
            return;
        }
        this.mDolbyView.setTextSize(0, getResources().getDimensionPixelSize(R.dimen.doi));
        this.mDolbyView.setTextSize(2, 13.74f);
        if (str != null && str.equalsIgnoreCase(getString(R.string.guv))) {
            this.mDolbyView.setText((CharSequence) null);
            this.mDolbyView.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_video_cclock_topbar_on, 0);
            return;
        }
        if (str != null && str.equalsIgnoreCase(getString(R.string.gwe))) {
            this.mDolbyView.setVisibility(i10);
            this.mDolbyView.setText((CharSequence) null);
            this.mDolbyView.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.avd_true_colour_logo, 0);
            this.mDolbyView.setContentDescription(str);
            return;
        }
        if (str != null && !str.equalsIgnoreCase("LOG") && !str.equalsIgnoreCase("HLG")) {
            this.mDolbyView.setVisibility(0);
            this.mDolbyView.setText(str);
            this.mDolbyView.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        } else {
            if (str == null || !str.equalsIgnoreCase("LOG")) {
                return;
            }
            this.mDolbyView.setVisibility(8);
            this.mDolbyView.setText((CharSequence) null);
            this.mDolbyView.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        }
    }

    @Override // com.android.camera.fragment.top.FragmentTopAlert
    public void clear(boolean z4, boolean z7) {
        Log.d(TAG, "clear");
        super.clear(z4, z7);
        if (z4 && this.mMiShotAlertLayout.getVisibility() == 0) {
            this.mMiShotAlertLayout.setVisibility(8);
            this.mPadRecordingLayout.setVisibility(8);
        }
    }

    public void clearDolby() {
        TextView textView = this.mDolbyView;
        if (textView == null || textView.getVisibility() == 8 || com.android.camera.data.data.h.b1() || com.android.camera.data.data.h.t0()) {
            return;
        }
        this.mDolbyView.setText("");
        this.mDolbyView.setVisibility(8);
    }

    @Override // com.android.camera.fragment.top.FragmentTopAlert
    public AudioMapMove getAudioMapMove() {
        this.mishotAudioMapMove.setIsHorizontal(false);
        return this.mishotAudioMapMove;
    }

    @Override // com.android.camera.fragment.top.FragmentTopAlert
    public int getComputeMode() {
        return this.currentComputeMode;
    }

    @Override // com.android.camera.fragment.top.FragmentTopAlert, com.android.camera.fragment.AbstractFragment
    public int getLayoutResourceId() {
        return R.layout.edm;
    }

    @Override // com.android.camera.fragment.top.FragmentTopAlert
    public SurfaceTexture getOutputSurface() {
        return this.mSurfaceTexture;
    }

    @Override // com.android.camera.fragment.top.FragmentTopAlert
    public com.android.camera.ui.B0 getVideoTag() {
        return null;
    }

    @Override // com.android.camera.fragment.top.FragmentTopAlert
    public void handleProVideoRecordingSimple(boolean z4) {
        super.handleProVideoRecordingSimple(z4);
        if (this.mCurrentMode != 164) {
            return;
        }
        updateConfigItem(ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB24_R6G6B6);
        if (!this.mRTL || !((Boolean) V3.j1.impl().map(new C0598n1(0)).orElse(Boolean.FALSE)).booleanValue()) {
            showLeftPart(!z4);
        }
        this.mExtraConfigContainer.b((this.mIsVideoRecording || z4) ? 1 : 0, isLandScape() || C3294f.f28108n);
    }

    public void initRightPartConfigs(ViewGroup viewGroup, int i10) {
        InterfaceC1082m.impl().ifPresent(new com.android.camera.fragment.J(this, viewGroup, i10));
    }

    @Override // com.android.camera.fragment.top.FragmentTopAlert, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public void initView(@NonNull View view) {
        this.mMiShotAlertLayout = (LinearLayout) view.findViewById(R.id.mishot_top_alert_layout);
        this.mMiShotAlertContent = (LinearLayout) view.findViewById(R.id.mishot_topalert_content);
        this.mBatteryView = (BatteryView) view.findViewById(R.id.mishot_battery_view);
        this.mLogView = (ImageView) view.findViewById(R.id.mishot_log_view);
        this.mEisView = (ImageView) view.findViewById(R.id.mishot_eis_view);
        this.mCalculateTimeTextView = (TextView) view.findViewById(R.id.mishot_calculate_time_textview);
        this.currentComputeMode = 0;
        this.mComputeLayout = (FrameLayout) view.findViewById(R.id.mishot_topalert_compute);
        TextureView textureView = (TextureView) view.findViewById(R.id.mishot_gl_textureview);
        this.mTextureView = textureView;
        textureView.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: com.android.camera2.compat.theme.custom.mm.top.FragmentMiShotTopAlert.1
            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
                FragmentMiShotTopAlert.this.mSurfaceTexture = surfaceTexture;
                FragmentMiShotTopAlert.this.mSurfaceTexture.setDefaultBufferSize(i10, i11);
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
                return false;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
                if (FragmentMiShotTopAlert.this.mSurfaceTexture == null) {
                    FragmentMiShotTopAlert.this.mSurfaceTexture = surfaceTexture;
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
                if (FragmentMiShotTopAlert.this.mSurfaceTexture == null) {
                    FragmentMiShotTopAlert.this.mSurfaceTexture = surfaceTexture;
                }
            }
        });
        this.mTextureView.setOnClickListener(this);
        HistogramView histogramView = (HistogramView) view.findViewById(R.id.mishot_histogramview);
        this.mHistogramView = histogramView;
        histogramView.setOnClickListener(this);
        ImageView imageView = (ImageView) view.findViewById(R.id.mishot_close_view);
        this.mCloseView = imageView;
        imageView.setOnClickListener(this);
        this.mCloseView.setContentDescription(getString(R.string.f9y) + ab.b + getString(R.string.ere));
        this.littlePointView = (ImageView) view.findViewById(R.id.waveform_or_histogram_view);
        initWaveformStatus();
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        this.mIsNormalLayout = !C3593b.T() || isBothLandscapeMode() || isLeftLandscapeMode() || isLandScape() || !C3290b.b();
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.mishot_right_layout);
        this.rightLayout = linearLayout;
        initRightPartConfigs(linearLayout, this.mIsNormalLayout ? GravityCompat.START : GravityCompat.END);
        this.mNormalRecordingTextView = (TextView) view.findViewById(R.id.mishot_recording_time_view);
        this.mNormalRecordingLayout = (LinearLayout) view.findViewById(R.id.mishot_recording_layout);
        this.mPadRecordingTextView = (TextView) view.findViewById(R.id.mishot_recording_time_view_pad);
        LinearLayout linearLayout2 = (LinearLayout) view.findViewById(R.id.mishot_recording_layout_pad);
        this.mPadRecordingLayout = linearLayout2;
        if (this.mIsNormalLayout) {
            this.mRecordingLayout = this.mNormalRecordingLayout;
            this.mRecordingTextView = this.mNormalRecordingTextView;
            linearLayout2.setVisibility(8);
        } else {
            this.mRecordingLayout = linearLayout2;
            this.mRecordingTextView = this.mPadRecordingTextView;
            this.mNormalRecordingLayout.setVisibility(8);
        }
        this.mRecordingTextView.setTypeface(getRecordTextTypeface());
        if (C0628t2.f402f.d) {
            this.mRecordingTextView.setContentDescription("00:00:00");
        }
        updateRecordingTimeStyle(false);
        this.mDolbyView = (TextView) view.findViewById(R.id.mishot_dolby_view);
        this.mLeftTips = (LinearLayout) view.findViewById(R.id.mishot_left_tips);
        this.mTipLayout = (LinearLayout) view.findViewById(R.id.mishot_top_tips);
        this.audioMainLayout = (FrameLayout) view.findViewById(R.id.pro_parameter_audio_graph);
        super.initView(view);
        AudioMapMove audioMapMove = (AudioMapMove) view.findViewById(R.id.audio_map_display);
        this.mishotAudioMapMove = audioMapMove;
        audioMapMove.setIsHorizontal(false);
        this.mishotAudioMapMove.setOnAudioMapPressAnimatorListener(this);
        VolumeControlPanel volumeControlPanel = (VolumeControlPanel) view.findViewById(R.id.volume_control_panel);
        this.mVolumeControlPanel = volumeControlPanel;
        volumeControlPanel.setOnVolumeControlListener(this);
        this.mVolumeControlPanel.setRoundRadius(getResources().getDimension(R.dimen.dmv));
        setVolumeControlPanelIsHorizontal();
        this.mVolumeControlPanel.b(getContext());
        this.audioMainLayout.setVisibility(C3594c.f29859c ? 8 : 0);
        this.lastDegree = getDegree();
        this.mRotateViews = new ArrayList();
        initRotateViews();
    }

    @JacocoForceIgnore
    public boolean isCineExtraConfigsVisible(int i10) {
        boolean z4 = isBothLandscapeMode() || isLeftLandscapeMode() || isLandScape();
        V1.m mVar = this.mExtraConfigContainer;
        if (mVar != null) {
            LinearLayout linearLayout = z4 ? mVar.d : mVar.f8931c;
            if (linearLayout != null && linearLayout.getVisibility() == 0) {
                int i11 = 0;
                while (true) {
                    if (i11 >= mVar.f8930a) {
                        break;
                    }
                    ImageView imageView = (ImageView) linearLayout.getChildAt(i11);
                    if (((r2.g) mVar.b.get(i11)).f27820c != i10) {
                        i11++;
                    } else if (imageView.getVisibility() == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // com.android.camera.fragment.top.FragmentTopAlert, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public void notifyAfterFrameAvailable(int i10) {
        super.notifyAfterFrameAvailable(i10);
        V1.m mVar = this.mExtraConfigContainer;
        if (mVar != null) {
            for (int i11 = 0; i11 < mVar.f8930a; i11++) {
                mVar.c(i11);
            }
        }
    }

    @Override // com.android.camera.fragment.top.FragmentTopAlert, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
        switch (view.getId()) {
            case R.id.mishot_close_view /* 2131428697 */:
                V3.B bA = V3.B.a();
                if (bA != null) {
                    bA.i7(217);
                }
                break;
            case R.id.mishot_gl_textureview /* 2131428700 */:
                this.currentComputeMode = 0;
                this.littlePointView.setImageDrawable(getContext().getDrawable(R.drawable.top_alert_pro_parameter_waveform_selected_view));
                this.mTextureView.setVisibility(8);
                this.mHistogramView.setVisibility(0);
                G4.a.e("attr_histogram", "on", "click", "none");
                break;
            case R.id.mishot_histogramview /* 2131428701 */:
                this.currentComputeMode = 1;
                this.littlePointView.setImageDrawable(getContext().getDrawable(R.drawable.top_alert_pro_parameter_histogram_selected_view));
                this.mTextureView.setVisibility(0);
                this.mHistogramView.setVisibility(8);
                G4.a.e("attr_oscillogram", "on", "click", "none");
                break;
        }
    }

    @Override // V3.InterfaceC1061b0
    public /* bridge */ /* synthetic */ void onContainerAnimationEnd(int i10, int i11, boolean z4, boolean z7) {
    }

    @Override // V3.InterfaceC1061b0
    public /* bridge */ /* synthetic */ void onContainerVisibilityChange(int i10, int i11, boolean z4) {
    }

    @Override // com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        getContext().unregisterReceiver(this.mBatteryReceiver);
    }

    @Override // com.android.camera.fragment.BaseFragment, com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.mBatteryReceiver = new BatteryReceiver(this, 0);
        getContext().registerReceiver(this.mBatteryReceiver, new IntentFilter("android.intent.action.BATTERY_CHANGED"), C2796a.d());
        this.mRTL = Xb.I.b(getContext());
    }

    @Override // com.android.camera.fragment.top.FragmentTopAlert, com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public void provideAnimateElement(int i10, List<Completable> list, int i11) {
        Log.d(TAG, "provideAnimateElement");
        super.provideAnimateElement(i10, list, i11);
        if (this.mMiShotAlertLayout.getVisibility() != 0) {
            this.mMiShotAlertLayout.setVisibility(0);
            this.mRecordingLayout.setVisibility(0);
        }
        int i12 = -1;
        animateViews((!com.android.camera.data.data.o.X(this.mCurrentMode) || com.android.camera.data.data.v.K()) ? -1 : 1, false, (View) this.mLogView);
        if (com.android.camera.data.data.h.C0() && !com.android.camera.data.data.v.K()) {
            i12 = 1;
        }
        animateViews(i12, false, (View) this.mEisView);
        clearDolby();
    }

    @Override // com.android.camera.fragment.top.FragmentTopAlert
    public void refreshHistogramStatsView() {
        if (this.mHistogramView.getVisibility() == 0) {
            this.mHistogramView.invalidate();
        }
    }

    @Override // com.android.camera.fragment.top.FragmentTopAlert
    public void setAudioMapMoveVolumeValue(float[] fArr) {
        Bg.l.u(CameraSchedulers.sMainThreadScheduler, new Be.f(9, this, fArr));
    }

    @Override // com.android.camera.fragment.top.FragmentTopAlert
    public void setRecordingTimeState(int i10, boolean z4) {
        if (i10 == 1) {
            this.mIsVideoRecording = true;
            updateRecordingTimeStyle(true);
        } else {
            if (i10 != 2) {
                return;
            }
            this.mIsVideoRecording = false;
            updateRecordingTimeStyle(false);
            this.mRecordingTextView.setText("00:00:00:00");
        }
    }

    @Override // com.android.camera.fragment.top.FragmentTopAlert
    public void setVolumeControlPanelIsHorizontal() {
        this.mVolumeControlPanel.setIsHorizontal(false);
    }

    public void showLeftPart(boolean z4) {
        if (z4 && com.android.camera.data.data.v.K()) {
            return;
        }
        animateViews(z4 ? 1 : -1, z4, this.mComputeLayout);
        boolean z7 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (!C3594c.f29859c) {
            animateViews(z4 ? 1 : -1, z4, this.audioMainLayout);
        }
        animateViews(z4 ? 1 : -1, z4, this.mCalculateTimeTextView);
        animateViews((com.android.camera.data.data.o.X(this.mCurrentMode) && z4) ? 1 : -1, z4, this.mLogView);
        animateViews((com.android.camera.data.data.h.C0() && z4) ? 1 : -1, z4, this.mEisView);
        animateViews(z4 ? 1 : -1, z4, this.mBatteryView);
        animateViews(z4 ? 1 : -1, z4, this.mLeftTips);
    }

    @Override // com.android.camera.fragment.top.FragmentTopAlert
    public void showMishotLeftTips(boolean z4) {
        if (!isLandScape() || this.mRTL) {
            return;
        }
        this.mLeftTips.setVisibility(z4 ? 0 : 4);
    }

    @JacocoForceIgnore
    public void showOrHideCineExtraConfigItem(int i10, boolean z4) {
        boolean z7 = isBothLandscapeMode() || isLeftLandscapeMode() || isLandScape();
        V1.m mVar = this.mExtraConfigContainer;
        if (mVar != null) {
            LinearLayout linearLayout = z7 ? mVar.d : mVar.f8931c;
            if (linearLayout == null || linearLayout.getVisibility() != 0) {
                return;
            }
            for (int i11 = 0; i11 < mVar.f8930a; i11++) {
                ImageView imageView = (ImageView) linearLayout.getChildAt(i11);
                if (((r2.g) mVar.b.get(i11)).f27820c == i10) {
                    imageView.setVisibility(z4 ? 0 : 4);
                }
            }
        }
    }

    @Override // com.android.camera.fragment.top.FragmentTopAlert
    public void showRightPart(boolean z4) {
        if (isLandScape()) {
            if (this.mRTL) {
                showLeftPart(z4);
                return;
            }
            V1.m mVar = this.mExtraConfigContainer;
            if (mVar != null) {
                if (this.mIsVideoRecording) {
                    mVar.b(z4 ? 1 : 2, true);
                } else {
                    mVar.b(z4 ? 0 : 2, true);
                }
            }
        }
    }

    public void updateCalculateTime(int i10) {
        TextView textView = this.mCalculateTimeTextView;
        if (textView != null) {
            textView.setText(i10 + "\nmin");
            if (C0628t2.f402f.d) {
                this.mCalculateTimeTextView.setContentDescription(getResources().getQuantityString(R.plurals.ep7, i10, Integer.valueOf(i10)));
            }
        }
    }

    public void updateConfigItem(int i10) {
        V1.m mVar = this.mExtraConfigContainer;
        if (mVar != null) {
            boolean z4 = i10 == 260;
            for (int i11 = 0; i11 < mVar.f8930a; i11++) {
                int i12 = ((r2.g) mVar.b.get(i11)).f27820c;
                if (z4 && 263 == i12) {
                    ImageView imageView = (ImageView) mVar.f8931c.getChildAt(i11);
                    int iA = Y.d.f10231c.a(R.color.top_config_color_mm, true);
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    imageView.setColorFilter(iA, mode);
                    ((ImageView) mVar.d.getChildAt(i11)).setColorFilter(Y.d.f10231c.a(R.color.top_config_color_mm, true), mode);
                }
                if (i10 == i12) {
                    mVar.c(i11);
                    return;
                }
            }
        }
    }

    @Override // com.android.camera.fragment.top.FragmentTopAlert
    public void updateHistogramStatsData(int[] iArr) {
        HistogramView histogramView = this.mHistogramView;
        if (histogramView != null) {
            System.arraycopy(iArr, 0, histogramView.e, 0, 256);
        }
    }

    @Override // com.android.camera.fragment.top.FragmentTopAlert
    public void updateRecordingTime(String str) {
        TextView textView = this.mRecordingTextView;
        if (textView != null) {
            textView.setText(str);
            if (C0628t2.f402f.d) {
                this.mRecordingTextView.setContentDescription(str.substring(0, str.lastIndexOf(":")));
            }
        }
    }

    @Override // com.android.camera.fragment.top.FragmentTopAlert
    public void updateRecordingTimeStyle(boolean z4) {
        V1.m mVar = this.mExtraConfigContainer;
        if (mVar != null) {
            mVar.b(z4 ? 1 : 0, isLandScape() || C3294f.f28108n);
        }
        if (!z4) {
            LinearLayout linearLayout = this.mLeftTips;
            if (linearLayout != null && linearLayout.getVisibility() != 0 && !com.android.camera.data.data.v.K()) {
                showMishotLeftTips(true);
            }
            if (this.mCloseView.getVisibility() == 4) {
                this.mCloseView.setVisibility(0);
            }
            this.mRecordingTextView.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            this.mRecordingTextView.setTextColor(getResources().getColor(R.color.mishot_in_recording_alert_color, null));
            return;
        }
        if (this.mCloseView.getVisibility() == 0) {
            this.mCloseView.setVisibility(4);
        }
        ImageView manualParameterResetTip = getManualParameterResetTip();
        if (manualParameterResetTip != null && manualParameterResetTip.getVisibility() == 0) {
            manualParameterResetTip.setVisibility(4);
        }
        if (getContext() == null || !this.mRTL) {
            this.mRecordingTextView.setCompoundDrawablesWithIntrinsicBounds(R.drawable.v6_ic_video_recordtime_indicator, 0, 0, 0);
        } else {
            this.mRecordingTextView.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.v6_ic_video_recordtime_indicator, 0);
        }
        this.mRecordingTextView.setTextColor(getResources().getColor(R.color.mishot_in_recording_alert_color, null));
    }

    @Override // com.android.camera.fragment.top.FragmentTopAlert
    public void updateTopAlertLayout() {
        int i10 = 0;
        boolean z4 = isBothLandscapeMode() || isLeftLandscapeMode() || isLandScape();
        if (this.mIsNormalLayout) {
            initTopAlertRotation(z4, this.mMiShotAlertLayout, this.mCurrentMode, getDegree());
        } else {
            boolean z7 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            initPadOrFoldRotation(C3594c.f29859c);
        }
        V1.m mVar = this.mExtraConfigContainer;
        if (mVar != null) {
            Context context = getContext();
            if (mVar.f8931c != null) {
                Resources resources = context.getResources();
                int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.cfw);
                int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.dn9);
                int dimensionPixelSize3 = resources.getDimensionPixelSize(R.dimen.cfy);
                while (true) {
                    int i11 = mVar.f8930a;
                    if (i10 >= i11) {
                        break;
                    }
                    int iMin = i10 == 0 ? (((Math.min(C3290b.g(5).width(), C3290b.g(5).height()) - dimensionPixelSize3) / 2) - (((mVar.f8930a / 2) - 1) * (dimensionPixelSize + dimensionPixelSize2))) - dimensionPixelSize2 : i10 == i11 / 2 ? dimensionPixelSize3 : dimensionPixelSize;
                    View childAt = mVar.f8931c.getChildAt(i10);
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
                    layoutParams.setMarginStart(iMin);
                    layoutParams.gravity = 16;
                    childAt.setLayoutParams(layoutParams);
                    i10++;
                }
            }
        }
        this.lastDegree = getDegree();
    }

    @Override // com.android.camera.fragment.top.FragmentTopAlert, com.android.camera.fragment.AbstractFragment
    public void updateView(View view, @Nullable Bundle bundle) {
        Log.d(TAG, "updateView");
        updateTopAlertLayout();
        clearDolby();
        int i10 = -1;
        animateViews((!com.android.camera.data.data.o.X(this.mCurrentMode) || com.android.camera.data.data.v.K()) ? -1 : 1, false, (View) this.mLogView);
        if (com.android.camera.data.data.h.C0() && !com.android.camera.data.data.v.K()) {
            i10 = 1;
        }
        animateViews(i10, false, (View) this.mEisView);
    }
}
