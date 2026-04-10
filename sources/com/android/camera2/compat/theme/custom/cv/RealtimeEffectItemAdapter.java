package com.android.camera2.compat.theme.custom.cv;

import Ge.c;
import Ge.f;
import M.i;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.fragment.BaseFilterItemAdapter;
import com.android.camera.fragment.BaseHeaderFilterItemAdapter;
import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes2.dex */
public class RealtimeEffectItemAdapter extends BaseHeaderFilterItemAdapter {
    private static final String TAG = "RealtimeEffectItemAdapter";
    protected c mEglCore;
    protected boolean mSupportRealtimeEffect;

    public class EffectRealtimeItemHolderCV extends BaseFilterItemAdapter.EffectItemHolder {
        protected TextureView mTextureView;
        private SurfaceRealTimeTextureListener textureListener;

        public EffectRealtimeItemHolderCV(View view, c cVar) {
            super(view);
            TextureView textureView = (TextureView) view.findViewById(R.id.effect_item_realtime);
            this.mTextureView = textureView;
            if (textureView != null) {
                SurfaceRealTimeTextureListener surfaceRealTimeTextureListener = new SurfaceRealTimeTextureListener(cVar);
                this.textureListener = surfaceRealTimeTextureListener;
                this.mTextureView.setSurfaceTextureListener(surfaceRealTimeTextureListener);
            }
        }

        public f getEglSurface() {
            SurfaceRealTimeTextureListener surfaceRealTimeTextureListener = this.textureListener;
            if (surfaceRealTimeTextureListener != null) {
                return surfaceRealTimeTextureListener.mEglSurface;
            }
            return null;
        }
    }

    public static class SurfaceRealTimeTextureListener implements TextureView.SurfaceTextureListener {
        private final c mEglCore;
        public f mEglSurface;

        public SurfaceRealTimeTextureListener(c cVar) {
            this.mEglCore = cVar;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(@NonNull SurfaceTexture surfaceTexture, int i10, int i11) {
            c cVar = this.mEglCore;
            if (cVar == null || cVar.d) {
                return;
            }
            this.mEglSurface = new f(cVar, surfaceTexture, (int[]) null);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(@NonNull SurfaceTexture surfaceTexture) {
            synchronized (this) {
                try {
                    f fVar = this.mEglSurface;
                    if (fVar != null) {
                        fVar.d();
                        this.mEglSurface = null;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            Log.d(RealtimeEffectItemAdapter.TAG, "onSurfaceTextureDestroyed", new Object[0]);
            return false;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(@NonNull SurfaceTexture surfaceTexture, int i10, int i11) {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(@NonNull SurfaceTexture surfaceTexture) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public RealtimeEffectItemAdapter(Context context, com.android.camera.data.data.c cVar, boolean z4) {
        super(context, cVar);
        this.mSupportRealtimeEffect = z4;
    }

    @Override // com.android.camera.fragment.BaseHeaderFilterItemAdapter
    public void onBindViewNormalHolder(RecyclerView.ViewHolder viewHolder, int i10) {
        int i11 = i10 - 1;
        ((BaseFilterItemAdapter.EffectItemHolder) viewHolder).bindEffectIndex(i11, this.mComponentDataList.get(i11));
        if (this.mSupportRealtimeEffect) {
            viewHolder.itemView.findViewById(R.id.effect_item_realtime).setRotation(this.mDisplayRotation);
        }
    }

    @Override // com.android.camera.fragment.BaseHeaderFilterItemAdapter
    public RecyclerView.ViewHolder onCustomCreateViewHolder(View view) {
        RecyclerView.ViewHolder effectRealtimeItemHolderCV = this.mSupportRealtimeEffect ? new EffectRealtimeItemHolderCV(view, this.mEglCore) : new BaseFilterItemAdapter.EffectStillItemHolder(this, view);
        view.setOnClickListener(this.mOnClickListener);
        i.e(view);
        return effectRealtimeItemHolderCV;
    }

    @Override // com.android.camera.fragment.BaseHeaderFilterItemAdapter
    public RecyclerView.ViewHolder onHeaderOrFooterHolder(ViewGroup viewGroup) {
        Space space = new Space(viewGroup.getContext());
        Log.d(TAG, "[onCreateViewHolder] h&f", new Object[0]);
        return this.mSupportRealtimeEffect ? new EffectRealtimeItemHolderCV(space, this.mEglCore) : new BaseFilterItemAdapter.EffectStillItemHolder(this, space);
    }

    @Override // com.android.camera.fragment.BaseHeaderFilterItemAdapter
    public boolean supportRealtimeEffect() {
        return this.mSupportRealtimeEffect;
    }

    public RealtimeEffectItemAdapter(Context context, com.android.camera.data.data.c cVar, boolean z4, c cVar2) {
        super(context, cVar);
        this.mSupportRealtimeEffect = z4;
        this.mEglCore = cVar2;
    }
}
