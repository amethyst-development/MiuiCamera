package com.android.camera.features.mode.cinematic;

import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.android.camera.R;
import com.android.camera.fragment.beauty.BaseImageTextAdapter;
import com.android.camera.ui.FastmotionTextureVideoView;
import com.android.camera2.compat.theme.custom.cv.cvlens.CvLensAdapter;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public class CinematicDollyAdapter extends CvLensAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13067a;

    public class DollyHolder extends CvLensAdapter.CvLensHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final FastmotionTextureVideoView f13068a;
        public final ImageView b;

        public class a implements FastmotionTextureVideoView.i {
            public a() {
            }

            @Override // com.android.camera.ui.FastmotionTextureVideoView.i
            public final void a(int i10) {
                if (i10 == 3) {
                    DollyHolder.this.b.setVisibility(8);
                }
            }

            @Override // com.android.camera.ui.FastmotionTextureVideoView.i
            public final void stop() {
                DollyHolder.this.b.setVisibility(0);
            }
        }

        public DollyHolder(View view) {
            super(view);
            int i10 = CinematicDollyAdapter.this.f13067a;
            if (i10 == 1) {
                this.mItemImageView.setVisibility(0);
                return;
            }
            if (i10 == 2) {
                ImageView imageView = (ImageView) view.findViewById(R.id.effect_item_video_cover);
                this.b = imageView;
                imageView.setVisibility(0);
                this.f13068a = (FastmotionTextureVideoView) view.findViewById(R.id.effect_item_video);
                this.mItemImageView.setVisibility(8);
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: setData(Ljava/lang/Object;I)V */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.android.camera2.compat.theme.custom.cv.cvlens.CvLensAdapter.CvLensHolder, com.android.camera.fragment.beauty.BaseImageTextAdapter.BaseImageTextViewHolder
        public final void setData(com.android.camera.data.data.d dVar, int i10) {
            super.setData(dVar, i10);
            CinematicDollyAdapter cinematicDollyAdapter = CinematicDollyAdapter.this;
            int i11 = cinematicDollyAdapter.f13067a;
            if (i11 == 1) {
                this.mItemImageView.setImageResource(dVar.f12794f);
                this.mItemImageView.setVisibility(0);
                return;
            }
            if (i11 == 2) {
                int i12 = dVar.f12794f;
                ImageView imageView = this.b;
                imageView.setImageResource(i12);
                imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                FastmotionTextureVideoView fastmotionTextureVideoView = this.f13068a;
                fastmotionTextureVideoView.setLoop(true);
                fastmotionTextureVideoView.setScaleType(1);
                fastmotionTextureVideoView.setVideoURI(Uri.parse("android.resource://" + ((BaseImageTextAdapter) cinematicDollyAdapter).mContext.getPackageName() + "/" + dVar.f12793c));
                fastmotionTextureVideoView.setMediaPlayerCallback(new a());
                if (((BaseImageTextAdapter) cinematicDollyAdapter).mSelectedIndex == i10) {
                    fastmotionTextureVideoView.setVisibility(0);
                    fastmotionTextureVideoView.d();
                    return;
                }
                imageView.setVisibility(0);
                if (fastmotionTextureVideoView.a()) {
                    fastmotionTextureVideoView.f16194m.removeMessages(1);
                    fastmotionTextureVideoView.f16194m.obtainMessage(3).sendToTarget();
                }
            }
        }
    }

    @Override // com.android.camera2.compat.theme.custom.cv.cvlens.CvLensAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i10) {
        return i10 == 0 ? 1 : 2;
    }

    @Override // com.android.camera2.compat.theme.custom.cv.cvlens.CvLensAdapter, com.android.camera.fragment.beauty.BaseImageTextAdapter
    public final int getLayoutResourceId(int i10) {
        return (i10 != 1 || C3290b.U()) ? R.layout.e_i : R.layout.egh;
    }

    @Override // com.android.camera2.compat.theme.custom.cv.cvlens.CvLensAdapter, com.android.camera.fragment.beauty.BaseImageTextAdapter
    public final BaseImageTextAdapter<com.android.camera.data.data.d>.BaseImageTextViewHolder onCreateBaseRecyclerViewHolder(@NonNull View view, int i10) {
        return i10 == 1 ? new CvLensAdapter.CvLensHolder(view) : new DollyHolder(view);
    }
}
