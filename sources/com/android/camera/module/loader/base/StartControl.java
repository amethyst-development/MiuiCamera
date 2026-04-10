package com.android.camera.module.loader.base;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class StartControl {
    private int mLastMode;
    private boolean mNeedBlurAnimation;
    private final int mTargetMode;
    private int mTransMode = 160;
    private int mResetType = 2;
    private int mViewConfigType = 1;
    private boolean isRecording = false;
    private boolean mNeedSwitch = true;

    private StartControl(int i10) {
        this.mTargetMode = i10;
    }

    public static StartControl create(int i10) {
        return new StartControl(i10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean needReset(int i10) {
        return i10 == 4 || i10 == 32;
    }

    public int getLastMode() {
        return this.mLastMode;
    }

    public int getResetType() {
        return this.mResetType;
    }

    public int getTargetMode() {
        return this.mTargetMode;
    }

    public int getTransMode() {
        return this.mTransMode;
    }

    public int getViewConfigType() {
        return this.mViewConfigType;
    }

    public boolean isNeedBlurAnimation() {
        return this.mNeedBlurAnimation;
    }

    public boolean isNeedSwitch() {
        return this.mNeedSwitch;
    }

    public boolean isRecording() {
        return this.isRecording;
    }

    public boolean needNotifyUI() {
        return getViewConfigType() != 3;
    }

    public StartControl setLastMode(int i10) {
        this.mLastMode = i10;
        return this;
    }

    public StartControl setNeedBlurAnimation(boolean z4) {
        this.mNeedBlurAnimation = z4;
        return this;
    }

    public StartControl setNeedSwitch(boolean z4) {
        this.mNeedSwitch = z4;
        return this;
    }

    public StartControl setRecording(boolean z4) {
        this.isRecording = z4;
        return this;
    }

    public StartControl setResetType(int i10) {
        this.mResetType = i10;
        return this;
    }

    public StartControl setTransMode(int i10) {
        this.mTransMode = i10;
        return this;
    }

    public StartControl setViewConfigType(int i10) {
        this.mViewConfigType = i10;
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public boolean needReset() {
        return needReset(getResetType());
    }
}
