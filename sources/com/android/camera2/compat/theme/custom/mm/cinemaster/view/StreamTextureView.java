package com.android.camera2.compat.theme.custom.mm.cinemaster.view;

import A.B2;
import A.D1;
import A.N2;
import A.O;
import A.S;
import A.X3;
import Wb.f;
import Xb.G;
import Xb.I;
import android.animation.LayoutTransition;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.ui.VerticalLabelView;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import miuix.androidbasewidget.widget.ProgressBar;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import s0.C3290b;
import tb.C3377a;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;
import y9.C3706c;
import y9.h;
import y9.i;

/* JADX INFO: loaded from: classes2.dex */
public class StreamTextureView extends RelativeLayout implements TextureView.SurfaceTextureListener, h.d, h.b, h.a, View.OnCapturedPointerListener, C3706c.a, h.c {
    private static final long PLAYBACK_RECOVERY_CYCLE_LENGTH_MS = 2000;
    private static final int PLAYBACK_RECOVERY_MAX_CYCLES = 3;
    private static final boolean SHOW_DEBUG_TEXT = f.c("camera.debug.showStreamInfo", false);
    private String TAG;
    private StrokeTextView cameraParamTextView;
    private VerticalLabelView cameraSignView;
    private final DebugRunnable debugRunnable;
    private ImageView ivBorderView;
    private ProgressBar loading;
    private View mCover;
    private String mDeviceName;
    private final Handler mHandler;
    private String mIp;
    private boolean mIsLandscape;
    private boolean mIsLargeShow;
    private boolean mIsPadOrFold;
    private boolean mIsRecoding;
    private boolean mIsRecovering;
    private boolean mIsRemoteControl;
    private boolean mIsResumed;
    private final Runnable mPlaybackRecoveryTask;
    private int mRecoveryRetries;
    private int mStreamHeight;
    private int mStreamWidth;
    private Surface mSurface;
    private TextureView mTextureView;
    private C3706c player;
    private OnRemoteStateListener remoteStateListener;
    private SurfaceTexture surfaceTexture;
    private TextView tvDebug;
    private TextView tvPlayError;

    @JacocoForceIgnore
    public class DebugRunnable implements Runnable {
        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR (r1v0 com.android.camera2.compat.theme.custom.mm.cinemaster.view.StreamTextureView) A[MD:(com.android.camera2.compat.theme.custom.mm.cinemaster.view.StreamTextureView):void (m)] (LINE:1) call: com.android.camera2.compat.theme.custom.mm.cinemaster.view.StreamTextureView.DebugRunnable.<init>(com.android.camera2.compat.theme.custom.mm.cinemaster.view.StreamTextureView):void type: THIS */
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public /* synthetic */ DebugRunnable(StreamTextureView streamTextureView, int i10) {
            this();
        }

        @Override // java.lang.Runnable
        public void run() {
            StreamTextureView.this.tvDebug.setText(StreamTextureView.this.player.b());
            StreamTextureView.this.tvDebug.setVisibility(0);
            if (StreamTextureView.this.mIsLandscape) {
                StreamTextureView.this.tvDebug.setRotation(0.0f);
            } else {
                StreamTextureView.this.tvDebug.setRotation(90.0f);
            }
            StreamTextureView.this.mHandler.postDelayed(StreamTextureView.this.debugRunnable, 500L);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        private DebugRunnable() {
        }
    }

    public interface OnRemoteStateListener {
        void onRemoteCameraStateChanged(String str, int i10);

        void onRemoteRecordingStateChanged(String str, boolean z4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public StreamTextureView(Context context, String str, String str2, boolean z4, boolean z7, boolean z10) {
        super(context);
        this.TAG = "StreamTextureView";
        this.mRecoveryRetries = 0;
        this.mIsResumed = true;
        this.mHandler = new Handler(Looper.getMainLooper());
        this.mPlaybackRecoveryTask = new X3(this, 16);
        this.debugRunnable = new DebugRunnable(this, 0);
        this.mIp = str;
        this.TAG = "STV(" + C3377a.d(this.mIp) + ")";
        this.mDeviceName = str2;
        this.mIsPadOrFold = z4;
        this.mIsLandscape = z7;
        this.mIsLargeShow = z10;
        initView(context);
    }

    private void configureTransform() {
        if (this.mTextureView == null || this.mStreamWidth == 0 || this.mStreamHeight == 0) {
            return;
        }
        float width = r0.getWidth() / this.mStreamWidth;
        float height = this.mTextureView.getHeight() / this.mStreamHeight;
        Log.d(this.TAG, "updateTextureViewSize: sx = " + width + ",sy = " + height, new Object[0]);
        if (this.mIsLandscape) {
            this.mTextureView.setRotation(-90.0f);
        } else {
            this.mTextureView.setRotation(0.0f);
        }
        Matrix matrix = new Matrix();
        matrix.preTranslate((this.mTextureView.getWidth() - this.mStreamWidth) >> 1, (this.mTextureView.getHeight() - this.mStreamHeight) >> 1);
        matrix.preScale(this.mStreamWidth / this.mTextureView.getWidth(), this.mStreamHeight / this.mTextureView.getHeight());
        if (width >= height) {
            Log.d(this.TAG, "updateTextureViewSize: sx > sy", new Object[0]);
            matrix.postScale(height, height, this.mTextureView.getWidth() >> 1, this.mTextureView.getHeight() >> 1);
        } else {
            Log.d(this.TAG, "updateTextureViewSize: sx < sy", new Object[0]);
            matrix.postScale(width, width, this.mTextureView.getWidth() >> 1, this.mTextureView.getHeight() >> 1);
        }
        this.mTextureView.setTransform(matrix);
        this.mTextureView.invalidate();
        if (!this.mIsLandscape) {
            this.mTextureView.setScaleX(1.0f);
            this.mTextureView.setScaleY(1.0f);
        } else {
            float width2 = this.mTextureView.getWidth() / this.mTextureView.getHeight();
            Log.d(this.TAG, S.e(width2, "updateTextureViewSize: scale = "), new Object[0]);
            this.mTextureView.setScaleX(width2);
            this.mTextureView.setScaleY(width2);
        }
    }

    private void initView(Context context) {
        View.inflate(context, R.layout.e7l, this);
        setLayoutTransition(new LayoutTransition());
        this.mCover = findViewById(R.id.cover);
        this.mTextureView = (TextureView) findViewById(R.id.ttv_steam_view);
        this.cameraSignView = (VerticalLabelView) findViewById(R.id.tv_camera_sign);
        this.ivBorderView = (ImageView) findViewById(R.id.iv_border);
        this.loading = (ProgressBar) findViewById(R.id.loading);
        this.cameraParamTextView = (StrokeTextView) findViewById(R.id.tv_camera_param);
        this.tvPlayError = (TextView) findViewById(R.id.tv_player_error);
        this.tvDebug = (TextView) findViewById(R.id.tv_debug);
        if (!TextUtils.isEmpty(this.mDeviceName)) {
            this.cameraSignView.setText(this.mDeviceName.trim());
        }
        setOnCapturedPointerListener(this);
        refreshSignView(context);
        refreshParamView(context);
        refreshErrorTextView();
        C3706c c3706c = new C3706c(this.mIp);
        this.player = c3706c;
        c3706c.f30335m = this;
        c3706c.f30332j = this;
        c3706c.f30333k = this;
        c3706c.f30314o = this;
        c3706c.f30334l = this;
        this.mTextureView.setSurfaceTextureListener(this);
        this.player.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1() {
        if (this.player != null) {
            Log.d(this.TAG, "try to recovery playback", new Object[0]);
            if (this.mTextureView.isAvailable()) {
                this.surfaceTexture = this.mTextureView.getSurfaceTexture();
                Surface surface = new Surface(this.surfaceTexture);
                this.mSurface = surface;
                this.player.f(surface);
                this.player.d();
                this.player.g();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onError$0(String str) {
        this.tvPlayError.setText(str);
        this.mCover.setVisibility(0);
        startDebugUpdate();
    }

    private void refreshErrorTextView() {
        if (this.mIsPadOrFold && this.mIsLandscape) {
            this.tvPlayError.setRotation(0.0f);
        } else {
            this.tvPlayError.setRotation(90.0f);
        }
        if (this.mIsLargeShow) {
            this.tvPlayError.setTextSize(0, getResources().getDimensionPixelSize(R.dimen.cvt));
        } else {
            this.tvPlayError.setTextSize(0, getResources().getDimensionPixelSize(R.dimen.cvs));
        }
    }

    private void refreshParamView(Context context) {
        if (context == null) {
            return;
        }
        this.cameraParamTextView.setVisibility(0);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.cameraParamTextView.getLayoutParams();
        if (this.mIsPadOrFold && this.mIsLandscape) {
            refreshParamViewLand(context, layoutParams);
        } else {
            refreshParamViewPor(context, layoutParams);
        }
    }

    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    private void refreshParamViewLand(Context context, RelativeLayout.LayoutParams layoutParams) {
        if (I.b(getContext())) {
            layoutParams.removeRule(20);
            layoutParams.addRule(10);
            layoutParams.addRule(21);
        } else {
            layoutParams.addRule(12);
        }
        if (this.mIsLargeShow) {
            layoutParams.leftMargin = C3290b.E() + context.getResources().getDimensionPixelSize(R.dimen.cvr);
            if (I.b(getContext())) {
                layoutParams.topMargin = context.getResources().getDimensionPixelSize(R.dimen.cvp);
            } else {
                layoutParams.bottomMargin = context.getResources().getDimensionPixelSize(R.dimen.cvp);
            }
            this.cameraParamTextView.setTextSize(0, getResources().getDimensionPixelSize(R.dimen.cvt));
        } else {
            layoutParams.leftMargin = context.getResources().getDimensionPixelSize(R.dimen.cvq);
            if (I.b(getContext())) {
                layoutParams.topMargin = context.getResources().getDimensionPixelSize(R.dimen.cvo);
            } else {
                layoutParams.bottomMargin = context.getResources().getDimensionPixelSize(R.dimen.cvo);
            }
            this.cameraParamTextView.setTextSize(0, getResources().getDimensionPixelSize(R.dimen.cvs));
        }
        this.cameraParamTextView.setDirection(2);
    }

    private void refreshParamViewPor(Context context, RelativeLayout.LayoutParams layoutParams) {
        if (I.b(getContext())) {
            layoutParams.removeRule(21);
            layoutParams.addRule(10);
            layoutParams.addRule(20);
        } else {
            layoutParams.removeRule(12);
        }
        if (this.mIsLargeShow) {
            if (I.b(getContext())) {
                layoutParams.rightMargin = context.getResources().getDimensionPixelSize(R.dimen.cvp);
            } else {
                layoutParams.leftMargin = context.getResources().getDimensionPixelSize(R.dimen.cvp);
            }
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.cvr);
            layoutParams.topMargin = dimensionPixelSize;
            if (this.mIsPadOrFold) {
                layoutParams.topMargin = C3290b.E() + dimensionPixelSize;
            }
            this.cameraParamTextView.setTextSize(0, getResources().getDimensionPixelSize(R.dimen.cvt));
        } else {
            if (I.b(getContext())) {
                layoutParams.rightMargin = context.getResources().getDimensionPixelSize(R.dimen.cvo);
            } else {
                layoutParams.leftMargin = context.getResources().getDimensionPixelSize(R.dimen.cvo);
            }
            layoutParams.topMargin = context.getResources().getDimensionPixelSize(R.dimen.cvq);
            this.cameraParamTextView.setTextSize(0, getResources().getDimensionPixelSize(R.dimen.cvs));
        }
        this.cameraParamTextView.setDirection(0);
    }

    private void refreshSignView(Context context) {
        if (context == null) {
            return;
        }
        this.cameraSignView.setVisibility(0);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.cameraSignView.getLayoutParams();
        if (this.mIsPadOrFold && this.mIsLandscape) {
            refreshSignViewLand(context, layoutParams);
        } else {
            refreshSignViewPor(context, layoutParams);
        }
    }

    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    private void refreshSignViewLand(Context context, RelativeLayout.LayoutParams layoutParams) {
        if (this.mIsLargeShow) {
            this.cameraSignView.setTextSize(0, getResources().getDimensionPixelSize(R.dimen.cvx));
            if (I.b(getContext())) {
                layoutParams.bottomMargin = context.getResources().getDimensionPixelSize(R.dimen.cvu);
            } else {
                layoutParams.topMargin = context.getResources().getDimensionPixelSize(R.dimen.cvu);
            }
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.cvv);
            layoutParams.leftMargin = dimensionPixelSize;
            layoutParams.leftMargin = C3290b.E() + dimensionPixelSize;
        } else {
            this.cameraSignView.setTextSize(0, getResources().getDimensionPixelSize(R.dimen.cvw));
            if (I.b(getContext())) {
                layoutParams.bottomMargin = context.getResources().getDimensionPixelSize(R.dimen.cvu) >> 1;
            } else {
                layoutParams.topMargin = context.getResources().getDimensionPixelSize(R.dimen.cvu) >> 1;
            }
            layoutParams.leftMargin = context.getResources().getDimensionPixelSize(R.dimen.cvv) >> 1;
        }
        if (I.b(getContext())) {
            layoutParams.removeRule(10);
            layoutParams.addRule(21);
            layoutParams.addRule(12);
        } else {
            layoutParams.removeRule(21);
            layoutParams.addRule(20);
        }
        this.cameraSignView.setDirection(2);
    }

    private void refreshSignViewPor(Context context, RelativeLayout.LayoutParams layoutParams) {
        if (this.mIsLargeShow) {
            this.cameraSignView.setTextSize(0, getResources().getDimensionPixelSize(R.dimen.cvx));
            layoutParams.topMargin = context.getResources().getDimensionPixelSize(R.dimen.cvv);
            if (I.b(getContext())) {
                layoutParams.leftMargin = context.getResources().getDimensionPixelSize(R.dimen.cvu);
            } else {
                layoutParams.rightMargin = context.getResources().getDimensionPixelSize(R.dimen.cvu);
            }
            if (this.mIsPadOrFold) {
                layoutParams.topMargin = C3290b.E() + layoutParams.topMargin;
            }
        } else {
            this.cameraSignView.setTextSize(0, getResources().getDimensionPixelSize(R.dimen.cvw));
            layoutParams.topMargin = context.getResources().getDimensionPixelSize(R.dimen.cvv) >> 1;
            if (I.b(getContext())) {
                layoutParams.leftMargin = context.getResources().getDimensionPixelSize(R.dimen.cvu) >> 1;
            } else {
                layoutParams.rightMargin = context.getResources().getDimensionPixelSize(R.dimen.cvu) >> 1;
            }
        }
        if (I.b(getContext())) {
            layoutParams.removeRule(12);
            layoutParams.addRule(21);
            layoutParams.addRule(10);
        } else {
            layoutParams.removeRule(20);
            layoutParams.addRule(21);
        }
        this.cameraSignView.setDirection(0);
    }

    @JacocoForceIgnore
    private void startDebugUpdate() {
        if (SHOW_DEBUG_TEXT) {
            stopDebugUpdate();
            this.mHandler.postDelayed(this.debugRunnable, 1000L);
        }
    }

    private void startRecovering() {
        stopRecovering();
        this.mHandler.postDelayed(this.mPlaybackRecoveryTask, 2000L);
    }

    @JacocoForceIgnore
    private void stopDebugUpdate() {
        if (SHOW_DEBUG_TEXT) {
            this.mHandler.removeCallbacks(this.debugRunnable);
        }
    }

    private void stopRecovering() {
        if (this.mHandler.hasCallbacks(this.mPlaybackRecoveryTask)) {
            this.mHandler.removeCallbacks(this.mPlaybackRecoveryTask);
        }
    }

    public String getIp() {
        return this.mIp;
    }

    public String getLabel() {
        return this.mDeviceName;
    }

    public C3706c getPlayer() {
        return this.player;
    }

    public boolean isPlaying() {
        IjkMediaPlayer ijkMediaPlayer;
        C3706c c3706c = this.player;
        return (c3706c == null || (ijkMediaPlayer = c3706c.f30328f) == null || !ijkMediaPlayer.isPlaying()) ? false : true;
    }

    public boolean isRecoding() {
        return this.mIsRecoding;
    }

    public void notifyEventControlRemote(int i10) {
        IjkMediaPlayer ijkMediaPlayer;
        int i11;
        C3706c c3706c = this.player;
        if (c3706c == null || (ijkMediaPlayer = c3706c.f30328f) == null || !ijkMediaPlayer.isPlaying()) {
            return;
        }
        C3706c c3706c2 = this.player;
        c3706c2.i();
        c3706c2.i();
        c3706c2.f30316q.postDelayed(c3706c2.f30320u, 1000L);
        String str = c3706c2.f30313n;
        Log.d(str, "notifyEventControlRemote: state = " + i10, new Object[0]);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("method", "set_recording_state");
            jSONObject.put("params", new JSONArray().put(i10));
            jSONObject.put("version", "1.0");
            synchronized (c3706c2) {
                i11 = c3706c2.f30315p + 1;
                c3706c2.f30315p = i11;
            }
            jSONObject.put(TtmlNode.ATTR_ID, i11);
            c3706c2.h(jSONObject.toString());
        } catch (JSONException e) {
            Log.d(str, "notifyEventControlRemote", e);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        Log.d(this.TAG, "onAttachedToWindow: ", new Object[0]);
        super.onAttachedToWindow();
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

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        stopRecovering();
    }

    @Override // y9.h.a
    public boolean onError(int i10, int i11) {
        Log.d(this.TAG, N2.g("onError: ", i.a(i11)), new Object[0]);
        if (i11 == -110 || (i10 == -10000 && i11 == 0)) {
            Log.d(this.TAG, "onError: resumed = " + this.mIsResumed + ", retries = " + this.mRecoveryRetries, new Object[0]);
            this.mIsRecovering = true;
            if (this.mIsResumed) {
                int i12 = this.mRecoveryRetries + 1;
                this.mRecoveryRetries = i12;
                if (i12 >= 3) {
                    stopRecovering();
                    this.mHandler.post(new D1(this, 25));
                    return false;
                }
                startRecovering();
            }
        }
        this.mHandler.post(new J0.b(7, this, getContext().getString(R.string.f_4, this.mDeviceName)));
        return true;
    }

    @Override // y9.C3706c.a
    public void onMaxConnectionsReached() {
        this.tvPlayError.setText(getResources().getQuantityString(R.plurals.eot, 4, 4));
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
    }

    public void onPause() {
        Log.d(this.TAG, "onPause: recovering = " + this.mIsRecovering, new Object[0]);
        this.mIsResumed = false;
        stopRecovering();
    }

    @Override // y9.h.b
    public void onPrepared() {
        this.loading.setVisibility(8);
        Log.d(this.TAG, "onPrepared: ", new Object[0]);
    }

    @Override // y9.C3706c.a
    public void onRemoteCameraParam(String str) {
        StrokeTextView strokeTextView = this.cameraParamTextView;
        if (strokeTextView != null) {
            strokeTextView.setText(str);
            this.cameraParamTextView.requestLayout();
            this.cameraParamTextView.postInvalidate();
        }
    }

    @Override // y9.C3706c.a
    public void onRemoteRecodingState(boolean z4) {
        if (this.mIsRemoteControl) {
            setIsRecoding(z4);
            OnRemoteStateListener onRemoteStateListener = this.remoteStateListener;
            if (onRemoteStateListener != null) {
                onRemoteStateListener.onRemoteRecordingStateChanged(this.mIp, z4);
            }
        }
    }

    public void onResume() {
        Log.d(this.TAG, "onResume: recovering = " + this.mIsRecovering, new Object[0]);
        this.mIsResumed = true;
        if (this.mIsRecovering) {
            startRecovering();
        }
    }

    public void onStreamingInterrupted() {
        Log.d(this.TAG, "onStreamingInterrupted", new Object[0]);
        OnRemoteStateListener onRemoteStateListener = this.remoteStateListener;
        if (onRemoteStateListener != null) {
            onRemoteStateListener.onRemoteCameraStateChanged(this.mIp, 0);
        }
    }

    @Override // y9.C3706c.a
    public void onStreamingServerExit() {
        Log.d(this.TAG, "onStreamingServerExit", new Object[0]);
        OnRemoteStateListener onRemoteStateListener = this.remoteStateListener;
        if (onRemoteStateListener != null) {
            onRemoteStateListener.onRemoteCameraStateChanged(this.mIp, 0);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(@NonNull SurfaceTexture surfaceTexture, int i10, int i11) {
        Log.d(this.TAG, "onSurfaceTextureAvailable: ", new Object[0]);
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
        this.mIsRecovering = false;
        this.mRecoveryRetries = 0;
        this.mIsResumed = false;
        stopRecovering();
        stopDebugUpdate();
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(@NonNull SurfaceTexture surfaceTexture, int i10, int i11) {
        Log.d(this.TAG, B2.e(i10, i11, "onSurfaceTextureSizeChanged: width = ", ",height = "), new Object[0]);
        G.a();
        configureTransform();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(@NonNull SurfaceTexture surfaceTexture) {
    }

    @Override // y9.h.c
    public void onVideoRenderStart() {
        Log.d(this.TAG, "onPrepared: ", new Object[0]);
        this.mIsRecovering = false;
        this.mRecoveryRetries = 0;
        stopRecovering();
        this.mCover.setVisibility(8);
        TextView textView = this.tvPlayError;
        if (textView != null) {
            textView.setText("");
        }
        startDebugUpdate();
    }

    @Override // y9.h.d
    public void onVideoSizeChanged(int i10, int i11) {
        Log.d(this.TAG, B2.e(i10, i11, "onVideoSizeChanged: width = ", ",height = "), new Object[0]);
        this.mStreamHeight = i11;
        this.mStreamWidth = i10;
        configureTransform();
    }

    public void setIsLandscape(boolean z4) {
        if (this.mIsLandscape != z4) {
            Log.d(this.TAG, O.b("setLandscape: ", z4), new Object[0]);
            this.mIsLandscape = z4;
            refreshSignView(getContext());
            refreshParamView(getContext());
            refreshErrorTextView();
            requestLayout();
        }
    }

    public void setIsPadOrFold(boolean z4) {
        this.mIsPadOrFold = z4;
    }

    public void setIsRecoding(boolean z4) {
        Log.d(this.TAG, O.b("setIsRecoding: ", z4), new Object[0]);
        this.mIsRecoding = z4;
        ImageView imageView = this.ivBorderView;
        if (imageView != null) {
            if (z4) {
                imageView.setVisibility(0);
            } else {
                imageView.setVisibility(8);
            }
        }
    }

    public void setIsRemoteControl(boolean z4) {
        this.mIsRemoteControl = z4;
    }

    public void setLabelText(String str) {
        this.mDeviceName = str;
        VerticalLabelView verticalLabelView = this.cameraSignView;
        if (verticalLabelView == null || str == null) {
            return;
        }
        verticalLabelView.setText(str.trim());
    }

    public void setLabelTextVisible(int i10) {
        VerticalLabelView verticalLabelView = this.cameraSignView;
        if (verticalLabelView != null) {
            verticalLabelView.setVisibility(i10);
        }
    }

    public void setParamTextSizeLarge(boolean z4) {
        Log.d(this.TAG, O.b("setParamTextSizeLarge: ", z4), new Object[0]);
        this.cameraSignView.setVisibility(0);
        if (this.mIsLargeShow != z4) {
            this.mIsLargeShow = z4;
            refreshSignView(getContext());
            refreshParamView(getContext());
            refreshErrorTextView();
            requestLayout();
        }
    }

    public void setParamTextVisible(int i10) {
        StrokeTextView strokeTextView = this.cameraParamTextView;
        if (strokeTextView != null) {
            strokeTextView.setVisibility(i10);
        }
    }

    public void setRemoteStateListener(OnRemoteStateListener onRemoteStateListener) {
        this.remoteStateListener = onRemoteStateListener;
    }

    @JacocoForceIgnore
    public StreamTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.TAG = "StreamTextureView";
        this.mRecoveryRetries = 0;
        this.mIsResumed = true;
        this.mHandler = new Handler(Looper.getMainLooper());
        this.mPlaybackRecoveryTask = new X3(this, 16);
        this.debugRunnable = new DebugRunnable(this, 0);
    }

    @JacocoForceIgnore
    public StreamTextureView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.TAG = "StreamTextureView";
        this.mRecoveryRetries = 0;
        this.mIsResumed = true;
        this.mHandler = new Handler(Looper.getMainLooper());
        this.mPlaybackRecoveryTask = new X3(this, 16);
        this.debugRunnable = new DebugRunnable(this, 0);
    }
}
