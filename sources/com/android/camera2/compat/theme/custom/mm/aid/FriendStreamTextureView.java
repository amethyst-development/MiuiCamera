package com.android.camera2.compat.theme.custom.mm.aid;

import A.E2;
import A.RunnableC0571i;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.TextureView;
import android.widget.TextView;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.cinemaster.view.BaseStreamTextureView;
import java.util.Objects;
import miuix.animation.Folme;
import miuix.animation.base.AnimConfig;
import miuix.animation.controller.AnimState;
import miuix.animation.property.ViewProperty;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public class FriendStreamTextureView extends BaseStreamTextureView {
    public static final int RETRY_COUNT_MAX = 2;
    private static final String TAG = "FriendStreamTextureView";
    private int currentUiStyle;
    private boolean isSupportedRealSquare;
    private int retryCount;
    private DisplayActionOnVideoListener videoListener;

    public interface DisplayActionOnVideoListener {
        void onStreamingError();

        void onStreamingReConnect();

        void onVideoRenderStart();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public FriendStreamTextureView(Context context, String str) {
        super(context, str, "");
        this.currentUiStyle = 0;
        this.retryCount = 0;
    }

    @JacocoForceIgnore
    private void updateTextureViewSize(int i10, int i11) {
        float f10 = (this.mStreamWidth * 4) / 3.0f;
        float f11 = i10;
        float f12 = i11;
        Matrix matrix = new Matrix();
        matrix.preTranslate((i10 - ((int) f10)) >> 1, (i11 - this.mStreamHeight) >> 1);
        matrix.preScale(f10 / f11, this.mStreamHeight / f12);
        float fMax = Math.max(f11 / f10, f12 / this.mStreamHeight);
        matrix.postScale(fMax, fMax, i10 >> 1, i11 >> 1);
        this.mTextureView.setTransform(matrix);
        this.mTextureView.invalidate();
    }

    @Override // com.android.camera2.compat.theme.custom.mm.cinemaster.view.BaseStreamTextureView
    public void configureTransform() {
        if (this.currentUiStyle == 4) {
            if (this.isSupportedRealSquare) {
                return;
            }
            Log.d(TAG, "configureTransform: UI_STYLE_1_1 updateTextureViewSize", new Object[0]);
            updateTextureViewSize(this.mTextureView.getWidth(), this.mTextureView.getHeight());
            return;
        }
        int width = getWidth() / 2;
        int height = getHeight() / 2;
        Matrix matrix = new Matrix();
        matrix.setScale(1.0f, 1.0f, width, height);
        this.mTextureView.setTransform(matrix);
        this.mTextureView.setScaleY(1.0f);
    }

    public void fitRatio(int i10) {
        this.currentUiStyle = i10;
        Rect rectP = C3290b.p(i10);
        Folme.useAt(this).state().to(new AnimState("change").add(ViewProperty.f24433X, rectP.left).add(ViewProperty.f24434Y, rectP.top).add(ViewProperty.HEIGHT, rectP.height()).add(ViewProperty.WIDTH, rectP.width()), new AnimConfig[0]);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.cinemaster.view.BaseStreamTextureView
    public int getLayoutRes() {
        return R.layout.ef3;
    }

    @JacocoForceIgnore
    public TextureView getTextureView() {
        return this.mTextureView;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.cinemaster.view.BaseStreamTextureView
    public void initView(Context context) {
        super.initView(context);
        this.tvDebug = (TextView) findViewById(R.id.tv_debug);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.cinemaster.view.BaseStreamTextureView, y9.h.a
    @JacocoForceIgnore
    public boolean onError(int i10, int i11) {
        int i12 = this.retryCount;
        if (i12 >= 2 || !(i11 == -110 || i10 == -10000)) {
            this.retryCount = 0;
            Handler handler = this.mHandler;
            DisplayActionOnVideoListener displayActionOnVideoListener = this.videoListener;
            Objects.requireNonNull(displayActionOnVideoListener);
            handler.post(new RunnableC0571i(displayActionOnVideoListener, 22));
            return super.onError(i10, i11);
        }
        this.retryCount = i12 + 1;
        Log.d(TAG, "onError: retry " + this.retryCount, new Object[0]);
        reStartPlay();
        Handler handler2 = this.mHandler;
        DisplayActionOnVideoListener displayActionOnVideoListener2 = this.videoListener;
        Objects.requireNonNull(displayActionOnVideoListener2);
        handler2.post(new E2(displayActionOnVideoListener2, 18));
        return true;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.cinemaster.view.BaseStreamTextureView, y9.h.b
    public void onPrepared() {
        this.retryCount = 0;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.cinemaster.view.BaseStreamTextureView, y9.h.c
    public void onVideoRenderStart() {
        super.onVideoRenderStart();
        DisplayActionOnVideoListener displayActionOnVideoListener = this.videoListener;
        if (displayActionOnVideoListener != null) {
            displayActionOnVideoListener.onVideoRenderStart();
        }
    }

    @JacocoForceIgnore
    public void reStartPlay() {
        if (this.mTextureView.isAvailable()) {
            this.surfaceTexture = this.mTextureView.getSurfaceTexture();
            Surface surface = new Surface(this.surfaceTexture);
            this.mSurface = surface;
            this.player.f(surface);
            this.player.d();
            this.player.g();
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.cinemaster.view.BaseStreamTextureView
    @JacocoForceIgnore
    public void setLabelText(String str) {
        this.mDeviceName = str;
    }

    public void setSupportedRealSquare(boolean z4) {
        this.isSupportedRealSquare = z4;
    }

    public void setVideoListener(DisplayActionOnVideoListener displayActionOnVideoListener) {
        this.videoListener = displayActionOnVideoListener;
    }

    @JacocoForceIgnore
    public FriendStreamTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.currentUiStyle = 0;
        this.retryCount = 0;
    }

    @JacocoForceIgnore
    public FriendStreamTextureView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.currentUiStyle = 0;
        this.retryCount = 0;
    }
}
