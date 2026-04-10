package com.android.camera.panorama.direction;

import android.annotation.SuppressLint;
import android.util.Size;
import com.android.camera.jacoco.JacocoForceIgnore;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"NewApi"})
public class DirectionFunction {
    public static final int DIRECTION_DOWN = 3;
    public static final int DIRECTION_LEFT = 0;
    public static final int DIRECTION_NONE = -1;
    public static final int DIRECTION_RIGHT = 1;
    public static final int DIRECTION_UP = 2;
    private final int mAngle;
    protected int mDirection = -1;
    private final int mInputHeight;
    private final int mInputWidth;
    private final int mMaxHeight;
    private final int mMaxWidth;
    private final float mScale;

    public DirectionFunction(int i10, int i11, int i12, int i13, float f10, int i14) {
        this.mInputWidth = i10;
        this.mInputHeight = i11;
        this.mScale = f10;
        this.mAngle = i14;
        this.mMaxWidth = i12;
        this.mMaxHeight = i13;
    }

    public boolean enabled() {
        return false;
    }

    @JacocoForceIgnore
    public int getAngle() {
        return this.mAngle;
    }

    public int getDirection() {
        return this.mDirection;
    }

    @JacocoForceIgnore
    public Size getHorizontalPreviewSize() {
        float f10 = this.mMaxWidth;
        float f11 = this.mScale;
        int i10 = (int) (f10 / f11);
        int i11 = this.mAngle;
        return new Size(i10 & (-2), ((int) (((90 == i11 || 270 == i11) ? this.mInputWidth : this.mInputHeight) / f11)) & (-2));
    }

    @JacocoForceIgnore
    public Size getPreviewSize() {
        return new Size(this.mInputWidth, this.mInputHeight);
    }

    @JacocoForceIgnore
    public float getScale() {
        return this.mScale;
    }

    @JacocoForceIgnore
    public Size getVerticalPreviewSize() {
        float f10 = this.mMaxHeight;
        float f11 = this.mScale;
        int i10 = (int) (f10 / f11);
        int i11 = this.mAngle;
        return new Size(((int) (((90 == i11 || 270 == i11) ? this.mInputHeight : this.mInputWidth) / f11)) & (-2), i10 & (-2));
    }
}
