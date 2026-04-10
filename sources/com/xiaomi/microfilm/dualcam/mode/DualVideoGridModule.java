package com.xiaomi.microfilm.dualcam.mode;

import A.C0574i2;
import A.W2;
import Ge.a;
import L0.C0929v;
import L0.EnumC0933z;
import L0.d0;
import M0.f;
import S3.g;
import V3.B;
import V3.B0;
import V3.e1;
import android.content.Context;
import android.content.Intent;
import android.util.Size;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.R;
import com.android.camera.data.data.v;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.android.camera.module.K;
import com.android.camera2.compat.theme.custom.mm.top.C1638v;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.rx.CameraSchedulers;
import f0.C2289B;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import s0.C3290b;
import s0.C3294f;

/* JADX INFO: loaded from: classes6.dex */
public class DualVideoGridModule extends DualVideoModuleBase {
    private ArrayList<M0.i> mSelectDataBak;

    /* JADX INFO: Access modifiers changed from: private */
    public void addBottomControl() {
        View viewInflate;
        int i10 = 3;
        ViewGroup parent = ((B0) g.a.f8386a.c(B0.class)).getParent();
        if (C3294f.f28100f / C3294f.f28101g < 1.6777778f) {
            viewInflate = configBottomContainerForFat(parent);
        } else {
            viewInflate = LayoutInflater.from(Global.getContext()).inflate(R.layout.e8q, parent, true);
            ((ViewGroup.MarginLayoutParams) ((ViewGroup) viewInflate.findViewById(R.id.dual_video_bottom_parent)).getLayoutParams()).height = C3290b.i();
        }
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.dual_video_confirm);
        ImageView imageView2 = (ImageView) viewInflate.findViewById(R.id.dual_video_cancel);
        imageView.setOnClickListener(new R1.a(this, i10));
        imageView2.setOnClickListener(new L2.a(this, i10));
        M.i.n(imageView2);
        M.i.j(0.98f, imageView, imageView2);
        N0.b bVar = this.mRotateAnimator;
        imageView.setRotation(bVar.f5582c);
        bVar.b = bVar.f5582c;
        bVar.f5581a.add(imageView);
        N0.b bVar2 = this.mRotateAnimator;
        imageView2.setRotation(bVar2.f5582c);
        bVar2.b = bVar2.f5582c;
        bVar2.f5581a.add(imageView2);
    }

    private void cancelSelsectAndBackRecording() {
        restoreSelectData();
        confirmAndBackRecording();
        trackDualVideoCommonClick("value_cancel_select");
    }

    @NonNull
    @JacocoForceIgnore
    private View configBottomContainerForFat(ViewGroup viewGroup) {
        View viewInflate = LayoutInflater.from(Global.getContext()).inflate(R.layout.e8r, viewGroup, true);
        ((ViewGroup.MarginLayoutParams) ((ViewGroup) viewInflate.findViewById(R.id.dual_video_bottom_parent)).getLayoutParams()).width = (int) ((C3294f.f28101g - ((C3294f.f28100f / 16.0f) * 9.0f)) / 2.0f);
        return viewInflate;
    }

    private void confirmAndBackRecording() {
        if (switchToRecordWindow(-1)) {
            this.mKeepRecorderWhenSwitching = true;
            showOrHideBottom(true);
        }
    }

    private void copySelectData() {
        if (this.mMultiRecorderManager.a()) {
            if (this.mSelectDataBak == null) {
                this.mSelectDataBak = new ArrayList<>();
            }
            this.mSelectDataBak.clear();
            v.g().b.a().forEach(new c(this, 0));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addBottomControl$0(View view) {
        onCancelViewClicked();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$copySelectData$5(M0.i iVar) {
        this.mSelectDataBak.add(new M0.i(iVar.f5080c, iVar.f5079a, iVar.b));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$releaseRemote$1(f.a aVar) {
        return aVar.a() == EnumC0933z.f4626c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$releaseRemote$2(Long l8) throws Exception {
        Log.d(this.TAG, "releaseRemote: isAnimating, waiting!", new Object[0]);
        releaseRemote();
    }

    private void onCancelViewClicked() {
        cancelSelsectAndBackRecording();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onConfirmClicked(View view) {
        confirmAndBackRecording();
        trackDualVideoCommonClick("value_confirm_select");
    }

    private void restoreSelectData() {
        if (this.mSelectDataBak != null) {
            C2289B c2289bG = v.g();
            ArrayList<M0.i> arrayList = this.mSelectDataBak;
            C2289B.a aVar = c2289bG.b;
            synchronized (aVar) {
                aVar.f21749a.clear();
                aVar.f21749a.addAll(arrayList);
            }
            this.mSelectDataBak.clear();
            this.mSelectDataBak = null;
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportDualVideoCameraChoose", type = 0)
    private void setDualVideoCancelView(Context context, ImageView imageView) {
        imageView.setImageResource(R.drawable.ic_vector_close_cv);
        imageView.setBackgroundResource(R.drawable.bg_thumbnail_background_full_cv);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
        layoutParams.leftMargin = context.getResources().getDimensionPixelOffset(R.dimen.bpx);
        imageView.setLayoutParams(layoutParams);
    }

    @JacocoIgnore(ignore = false, key = "isSupportDualVideoCameraChoose", type = 0)
    private void setDualVideoConfirmIV(Context context, ImageView imageView) {
        int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R.dimen.bpy);
        imageView.getLayoutParams().width = dimensionPixelOffset;
        imageView.getLayoutParams().height = dimensionPixelOffset;
        imageView.setBackgroundResource(R.drawable.bg_dual_video_select_confirm_cv);
        imageView.setImageResource(R.drawable.ic_dual_video_select_confirm_cv);
    }

    private boolean switchToRecordWindow(int i10) {
        Log.d(this.TAG, "switchGridWindowToRecord: ", new Object[0]);
        if (isRenderAnimating() || !this.mMainFrameIsAvailable || getRenderManager().get().f4542p) {
            return false;
        }
        switchThumbnailFunction(false);
        ((C2289B) Z.a.i().v(C2289B.class)).getClass();
        showModeSwitchLayout(false);
        getRenderManager().ifPresent(new d(0));
        getRenderManager().ifPresent(new com.android.camera.features.mode.capture.f(19));
        updateTexSize();
        getRenderManager().ifPresent(new a2.d(20));
        getModuleCallback().Cf().requestRender();
        M9.a.e(this, false, i10);
        return true;
    }

    private void updateTexSize() {
        if (F3.f.T().b0(v.g().h().get(M0.g.MAIN_SOURCE).intValue())) {
            Size size = d0.b;
            updateCameraScreenNailSize(size.getWidth(), size.getHeight());
        } else {
            Size size2 = d0.f4577c;
            updateCameraScreenNailSize(size2.getWidth(), size2.getHeight());
        }
    }

    @JacocoIgnore(ignore = false, key = "isRemoteOnlineSupported", type = 0)
    private void updateTopAlert() {
        B bA = B.a();
        if (bA != null) {
            bA.vh();
        }
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean canDragOutSuspendButton() {
        return false;
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean canMoveWhenProcessing() {
        return false;
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ boolean checkDragBurstEnable(float f10, float f11, boolean z4) {
        return false;
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ boolean checkSnapClickValid() {
        return true;
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, V3.f1
    public /* bridge */ /* synthetic */ boolean getAutoHDRTargetState() {
        return false;
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ long getCaptureStartTime() {
        return -1L;
    }

    @Override // com.android.camera.module.BaseModule
    @NonNull
    public a.j getColorSpaceDescriptionInner() {
        return getTexSrgbDpyP3ColorSpaceDescription();
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ long getDismissPureBlurDelayTime() {
        return 0L;
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, com.android.camera.module.VideoBase, com.android.camera.module.J
    @JacocoForceIgnore
    public /* bridge */ /* synthetic */ c1.o getModuleDeviceParam() {
        return null;
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, V3.f1
    public /* bridge */ /* synthetic */ boolean getNormalHDRTargetState() {
        return true;
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ int getSnapCondition() {
        return 0;
    }

    @Override // com.android.camera.module.VideoBase
    public String getTag() {
        return "DualVideoGridModule";
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isDolbyVisionPreview() {
        return false;
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isDownCapturing() {
        return false;
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isMiLiveRecording() {
        return false;
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isMultiSnapStarted() {
        return false;
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isPendingMultiCapture() {
        return false;
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isPurePreview() {
        return false;
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isTemporary() {
        return false;
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, com.android.camera.module.VideoBase, com.android.camera.module.BaseModule
    public void onActive() {
        super.onActive();
        copySelectData();
        if (this.mMultiRecorderManager.b()) {
            showModeSwitchLayout(false);
            this.mHandler.post(new W2(this, 21));
        } else {
            showModeSwitchLayout(true);
        }
        notifyLayoutTypeToRemoteDevice(1);
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ void onActivityResult(K k10, int i10, int i11, Intent intent) {
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, com.android.camera.module.VideoBase, com.android.camera.module.BaseModule, s3.InterfaceC3313i
    @JacocoForceIgnore
    public boolean onBackPressed() {
        if (!this.mCameraManager.i0()) {
            return false;
        }
        if (this.mModuleStateMgr.isPaused() || this.mCallback.isActivityPaused()) {
            return true;
        }
        if (!this.mMultiRecorderManager.a()) {
            return super.onBackPressed();
        }
        cancelSelsectAndBackRecording();
        return true;
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ void onDrawBlackFrameChanged(boolean z4) {
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, V3.f1
    public /* bridge */ /* synthetic */ void onExtraMenuVisibilityChange(boolean z4) {
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, com.android.camera.module.VideoBase, F3.r.b
    public /* bridge */ /* synthetic */ void onFocusReset() {
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, com.android.camera.module.VideoBase, F3.r.b
    @JacocoForceIgnore
    public /* bridge */ /* synthetic */ void onFocusSnapCanceled() {
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void onShutterButtonCancel(boolean z4) {
    }

    @Override // com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public boolean onShutterButtonClick(int i10) {
        LogK.i(this.TAG, "onShutterButtonClick");
        switchToRecordWindow(2);
        return true;
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void onShutterButtonFocus(boolean z4, int i10) {
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ boolean onShutterDragging() {
        return false;
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void onTouchDownEvent() {
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, com.android.camera.module.VideoBase, F3.r.b
    @JacocoForceIgnore
    public /* bridge */ /* synthetic */ boolean onWaitingFocusFinishedFailed() {
        return false;
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.BaseModule, com.android.camera.module.J
    @JacocoForceIgnore
    public void performKeyClicked(int i10, String str, KeyEvent keyEvent, boolean z4) {
        if (keyEvent.getRepeatCount() == 0 && z4) {
            if (isIgnoreTouchEvent()) {
                Log.w(this.TAG, "ignore volume key", new Object[0]);
            } else if (this.mMultiRecorderManager.b()) {
                confirmAndBackRecording();
            } else {
                super.performKeyClicked(i10, str, keyEvent, true);
            }
        }
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, com.android.camera.module.VideoBase
    public /* bridge */ /* synthetic */ void performKeyLongPress(int i10, boolean z4, @Nullable KeyEvent keyEvent, boolean z7) {
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase
    @JacocoIgnore(ignore = false, key = "isRemoteOnlineSupported", type = 0)
    public void releaseRemote() {
        if (!M0.f.f().f5072a.stream().anyMatch(new M0.c(2)) || this.mModuleStateMgr.isPaused()) {
            return;
        }
        C0929v c0929v = getRenderManager().get().b;
        if (c0929v == null ? false : c0929v.f()) {
            Observable.timer(100L, TimeUnit.MILLISECONDS, CameraSchedulers.sMainThreadScheduler).subscribe(new C0574i2(this, 6));
        } else {
            addOrDelRemoteConfig(false);
            switchRenderRemoteItem();
        }
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean supportEvOverlap() {
        return false;
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase
    @JacocoIgnore(ignore = false, key = "isRemoteOnlineSupported", type = 0)
    public void switchRenderRemoteItem() {
        e1 e1VarA;
        Log.d(this.TAG, "switchRemoteCamera", new Object[0]);
        v.g().j();
        getRenderManager().ifPresent(new Zc.c(21));
        getRenderManager().ifPresent(new C1638v(1));
        if (dc.b.a() && (e1VarA = e1.a()) != null) {
            e1VarA.updateConfigItem(512);
        }
        super.switchRenderRemoteItem();
        updateTopAlert();
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ void updateColorSpace(a.j jVar) {
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ void updateSATZooming(int i10) {
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void updateSnapCondition(int i10) {
    }
}
