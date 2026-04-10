package com.xiaomi.milab.videosdk;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.util.Log;
import android.view.Surface;
import android.view.TextureView;
import com.xiaomi.milab.videosdk.interfaces.SurfaceCreatedCallback;

/* JADX INFO: loaded from: classes6.dex */
public class XmsTextureView extends TextureView implements TextureView.SurfaceTextureListener {
    private static String TAG = "com.xiaomi.milab.videosdk.XmsTextureView";
    public int height;
    private boolean isCreated;
    private Surface mSurface;
    private SurfaceCreatedCallback surfaceCreatedLister;
    public int width;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public XmsTextureView(Context context) {
        super(context);
        this.isCreated = false;
        setSurfaceTextureListener(this);
    }

    public Surface getSurface() {
        return this.mSurface;
    }

    public boolean isCreated() {
        return this.isCreated;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
        Log.i(TAG, "onSurfaceTextureAvailable width " + i10 + " height" + i11);
        this.isCreated = true;
        this.mSurface = new Surface(surfaceTexture);
        this.width = i10;
        this.height = i11;
        SurfaceCreatedCallback surfaceCreatedCallback = this.surfaceCreatedLister;
        if (surfaceCreatedCallback != null) {
            surfaceCreatedCallback.SurfaceCreated();
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
        Log.i(TAG, "onSurfaceTextureSizeChanged width " + i10 + " height" + i11);
        this.width = i10;
        this.height = i11;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    public void setCreatedLister(SurfaceCreatedCallback surfaceCreatedCallback) {
        this.surfaceCreatedLister = surfaceCreatedCallback;
    }

    public void setSurface(Surface surface) {
        this.mSurface = surface;
    }

    public XmsTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.isCreated = false;
        setSurfaceTextureListener(this);
    }

    public XmsTextureView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.isCreated = false;
        setSurfaceTextureListener(this);
    }

    public XmsTextureView(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.isCreated = false;
        setSurfaceTextureListener(this);
    }
}
