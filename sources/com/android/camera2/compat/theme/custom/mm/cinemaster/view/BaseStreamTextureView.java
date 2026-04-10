package com.android.camera2.compat.theme.custom.mm.cinemaster.view;

import A.B2;
import A.N2;
import Wb.f;
import Xb.G;
import android.content.Context;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.ui.VerticalLabelView;
import tb.C3377a;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;
import y9.h;
import y9.i;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseStreamTextureView extends RelativeLayout implements TextureView.SurfaceTextureListener, h.d, h.b, h.a, View.OnCapturedPointerListener, h.c {
    private static final boolean SHOW_DEBUG_TEXT = f.c("camera.debug.showStreamInfo", false);
    private String TAG;
    protected VerticalLabelView cameraSignView;
    private final DebugRunnable debugRunnable;
    protected String mDeviceName;
    protected final Handler mHandler;
    protected String mIp;
    protected int mStreamHeight;
    protected int mStreamWidth;
    protected Surface mSurface;
    protected TextureView mTextureView;
    protected y9.e player;
    protected SurfaceTexture surfaceTexture;
    protected TextView tvDebug;

    @JacocoForceIgnore
    public class DebugRunnable implements Runnable {
        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR (r1v0 com.android.camera2.compat.theme.custom.mm.cinemaster.view.BaseStreamTextureView) A[MD:(com.android.camera2.compat.theme.custom.mm.cinemaster.view.BaseStreamTextureView):void (m)] (LINE:1) call: com.android.camera2.compat.theme.custom.mm.cinemaster.view.BaseStreamTextureView.DebugRunnable.<init>(com.android.camera2.compat.theme.custom.mm.cinemaster.view.BaseStreamTextureView):void type: THIS */
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public /* synthetic */ DebugRunnable(BaseStreamTextureView baseStreamTextureView, int i10) {
            this();
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseStreamTextureView.this.tvDebug.setText(BaseStreamTextureView.this.player.b());
            BaseStreamTextureView.this.tvDebug.setVisibility(0);
            BaseStreamTextureView baseStreamTextureView = BaseStreamTextureView.this;
            baseStreamTextureView.mHandler.postDelayed(baseStreamTextureView.debugRunnable, 500L);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        private DebugRunnable() {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public BaseStreamTextureView(Context context, String str, String str2) {
        this(context, null);
        this.mIp = str;
        this.TAG = "STV(" + C3377a.d(this.mIp) + ")";
        this.mDeviceName = str2;
        initView(context);
    }

    @JacocoForceIgnore
    private void startDebugUpdate() {
        if (SHOW_DEBUG_TEXT) {
            stopDebugUpdate();
            this.mHandler.postDelayed(this.debugRunnable, 1000L);
        }
    }

    @JacocoForceIgnore
    private void stopDebugUpdate() {
        if (SHOW_DEBUG_TEXT) {
            this.mHandler.removeCallbacks(this.debugRunnable);
        }
    }

    public abstract void configureTransform();

    public String getIp() {
        return this.mIp;
    }

    public String getLabel() {
        return this.mDeviceName;
    }

    public abstract int getLayoutRes();

    public y9.e getPlayer() {
        return this.player;
    }

    public void initView(Context context) {
        View.inflate(context, getLayoutRes(), this);
        this.mTextureView = (TextureView) findViewById(R.id.ttv_steam_view);
        this.cameraSignView = (VerticalLabelView) findViewById(R.id.tv_camera_sign);
        setOnCapturedPointerListener(this);
        y9.e eVar = new y9.e(this.mIp);
        this.player = eVar;
        eVar.f30335m = this;
        eVar.f30332j = this;
        eVar.f30333k = this;
        eVar.f30334l = this;
        eVar.d();
    }

    public boolean isPlaying() {
        IjkMediaPlayer ijkMediaPlayer;
        y9.e eVar = this.player;
        return (eVar == null || (ijkMediaPlayer = eVar.f30328f) == null || !ijkMediaPlayer.isPlaying()) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mTextureView.setSurfaceTextureListener(this);
        if (this.mTextureView.isAvailable()) {
            this.surfaceTexture = this.mTextureView.getSurfaceTexture();
            Surface surface = new Surface(this.surfaceTexture);
            this.mSurface = surface;
            this.player.f(surface);
            this.player.g();
        }
    }

    @Override // android.view.View.OnCapturedPointerListener
    public boolean onCapturedPointer(View view, MotionEvent motionEvent) {
        return false;
    }

    @JacocoForceIgnore
    public boolean onError(int i10, int i11) {
        Log.d(this.TAG, N2.g("onError: ", i.a(i11)), new Object[0]);
        return false;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
    }

    public void onPrepared() {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(@NonNull SurfaceTexture surfaceTexture, int i10, int i11) {
        Log.d(this.TAG, B2.e(i10, i11, "onSurfaceTextureAvailable: width = ", ",height = "), new Object[0]);
        if (this.mSurface == null) {
            this.surfaceTexture = surfaceTexture;
            Surface surface = new Surface(this.surfaceTexture);
            this.mSurface = surface;
            this.player.f(surface);
            this.player.g();
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(@NonNull SurfaceTexture surfaceTexture) {
        Log.d(this.TAG, "onSurfaceTextureDestroyed: ", new Object[0]);
        this.player.e();
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(@NonNull SurfaceTexture surfaceTexture, int i10, int i11) {
        G.a();
        configureTransform();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(@NonNull SurfaceTexture surfaceTexture) {
    }

    public void onVideoRenderStart() {
        startDebugUpdate();
        this.mTextureView.setRenderEffect(null);
    }

    @Override // y9.h.d
    public void onVideoSizeChanged(int i10, int i11) {
        this.mStreamHeight = i11;
        this.mStreamWidth = i10;
    }

    public void pausePlay() {
        this.mTextureView.setRenderEffect(RenderEffect.createBlurEffect(150.0f, 160.0f, Shader.TileMode.CLAMP));
        y9.e eVar = this.player;
        if (eVar == null || eVar.f30328f == null) {
            return;
        }
        Log.d(eVar.e, "player pause", new Object[0]);
        eVar.f30328f.pause();
    }

    public void resumePlay() {
        if (this.mTextureView.isAvailable()) {
            this.surfaceTexture = this.mTextureView.getSurfaceTexture();
            Surface surface = new Surface(this.surfaceTexture);
            this.mSurface = surface;
            this.player.f(surface);
            this.player.g();
            this.mTextureView.setRenderEffect(null);
        }
    }

    public abstract void setLabelText(String str);

    public BaseStreamTextureView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BaseStreamTextureView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.mHandler = new Handler(Looper.getMainLooper());
        this.debugRunnable = new DebugRunnable(this, 0);
    }
}
