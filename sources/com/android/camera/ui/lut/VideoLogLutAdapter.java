package com.android.camera.ui.lut;

import A.X;
import P0.d;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.android.camera.R;
import com.android.camera.fragment.beauty.BaseImageTextAdapter;
import com.android.camera.log.Log;
import com.android.camera.ui.lut.b;
import com.xiaomi.camera.basic.Global;
import j6.C2797b;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public class VideoLogLutAdapter extends BaseImageTextAdapter<b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public FragmentLut f16942a;

    public class VideoLogLutItemHolder extends BaseImageTextAdapter<b>.BaseImageTextViewHolder implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ImageView f16943a;
        public final ImageView b;

        public VideoLogLutItemHolder(View view) {
            super(view);
            this.f16943a = (ImageView) view.findViewById(R.id.video_log_lut_item_selected_bg);
            this.b = (ImageView) view.findViewById(R.id.video_log_lut_selected_more);
        }

        @Override // com.android.camera.fragment.beauty.BaseImageTextAdapter.BaseImageTextViewHolder, android.view.View.OnClickListener
        public final void onClick(View view) {
            int bindingAdapterPosition = getBindingAdapterPosition();
            VideoLogLutAdapter videoLogLutAdapter = VideoLogLutAdapter.this;
            if (bindingAdapterPosition != ((BaseImageTextAdapter) videoLogLutAdapter).mSelectedIndex) {
                videoLogLutAdapter.f16942a.zh(bindingAdapterPosition);
                int i10 = ((BaseImageTextAdapter) videoLogLutAdapter).mSelectedIndex;
                ((BaseImageTextAdapter) videoLogLutAdapter).mSelectedIndex = bindingAdapterPosition;
                if (bindingAdapterPosition == 1) {
                    ((BaseImageTextAdapter) videoLogLutAdapter).mSelectedIndex = i10;
                    videoLogLutAdapter.f16942a.Zh(bindingAdapterPosition, true);
                    return;
                } else {
                    videoLogLutAdapter.f16942a.Zh(bindingAdapterPosition, true);
                    Boolean bool = Boolean.TRUE;
                    videoLogLutAdapter.notifyItemChanged(i10, bool);
                    videoLogLutAdapter.notifyItemChanged(((BaseImageTextAdapter) videoLogLutAdapter).mSelectedIndex, bool);
                    return;
                }
            }
            if (!this.b.isShown()) {
                videoLogLutAdapter.notifyItemChanged(bindingAdapterPosition, Boolean.TRUE);
                videoLogLutAdapter.f16942a.Zh(bindingAdapterPosition, true);
                return;
            }
            FragmentLut fragmentLut = videoLogLutAdapter.f16942a;
            fragmentLut.f16934i = bindingAdapterPosition;
            if (fragmentLut.e.getVisibility() == 0) {
                fragmentLut.e.setVisibility(8);
                fragmentLut.si(true);
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) fragmentLut.e.getLayoutParams();
            if (C3290b.U()) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) fragmentLut.d.getLayoutParams();
                if (fragmentLut.f16937l) {
                    marginLayoutParams.setMarginStart(fragmentLut.f16929a.getWidth() - (fragmentLut.getResources().getDimensionPixelSize(R.dimen.d6k) + (fragmentLut.getResources().getDimensionPixelSize(R.dimen.dr4) + (view.getRight() + layoutParams.leftMargin))));
                } else {
                    marginLayoutParams.setMarginStart(fragmentLut.getResources().getDimensionPixelSize(R.dimen.d6k) + view.getRight() + layoutParams.leftMargin);
                }
                marginLayoutParams.topMargin = view.getBottom() - fragmentLut.getResources().getDimensionPixelSize(R.dimen.dr3);
            } else {
                if (fragmentLut.f16937l) {
                    marginLayoutParams.setMarginStart(((view.getWidth() - fragmentLut.getResources().getDimensionPixelSize(R.dimen.dr4)) / 2) + ((C3290b.l() - view.getRight()) - ((View) view.getParent()).getLeft()));
                } else {
                    marginLayoutParams.setMarginStart(((view.getWidth() - fragmentLut.getResources().getDimensionPixelSize(R.dimen.dr4)) / 2) + ((View) view.getParent()).getLeft() + view.getLeft());
                }
                marginLayoutParams.bottomMargin = (fragmentLut.getResources().getDimensionPixelSize(R.dimen.dde) + (fragmentLut.getHeight() - fragmentLut.getResources().getDimensionPixelSize(R.dimen.dhw))) - Global.getApplication().getResources().getDimensionPixelSize(R.dimen.bp_);
            }
            fragmentLut.e.setLayoutParams(marginLayoutParams);
            fragmentLut.e.setVisibility(0);
            fragmentLut.si(false);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, int] */
        @Override // com.android.camera.fragment.beauty.BaseImageTextAdapter.BaseImageTextViewHolder
        public final void setData(b bVar, int i10) {
            String string;
            Drawable drawable;
            b bVar2 = bVar;
            b.a aVar = bVar2.d;
            int i11 = aVar.b;
            VideoLogLutAdapter videoLogLutAdapter = VideoLogLutAdapter.this;
            if (i11 == 0) {
                string = this.itemView.getResources().getString(R.string.gaj);
                drawable = this.itemView.getResources().getDrawable(R.drawable.ic_effect_off, null);
            } else if (i11 == 1) {
                string = this.itemView.getResources().getString(R.string.gaa);
                drawable = this.itemView.getResources().getDrawable(R.drawable.ic_pro_video_log_lut_import, null);
            } else if (i11 != 3) {
                string = aVar == null ? null : aVar.f16951f;
                drawable = null;
            } else {
                d dVar = (d) a.e().get((a.f16945a - videoLogLutAdapter.getItemCount()) + i10);
                String string2 = this.itemView.getResources().getString(dVar.f6483c);
                drawable = this.itemView.getResources().getDrawable(dVar.d, null);
                string = string2;
            }
            if (C2797b.d("bo")) {
                this.mNameTextView.setCustomText(string);
            } else {
                this.mNameTextView.setText(string);
            }
            this.itemView.setContentDescription(string);
            if (drawable != null) {
                this.mItemImageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                this.mItemImageView.setImageDrawable(drawable);
            } else {
                String str = bVar2.d.d;
                if (str == null) {
                    this.mItemImageView.setImageDrawable(this.itemView.getResources().getDrawable(R.drawable.log_color_effect_none, null));
                } else {
                    File file = new File(str);
                    if (file.exists()) {
                        try {
                            FileInputStream fileInputStream = new FileInputStream(file);
                            this.mItemImageView.setImageBitmap(BitmapFactory.decodeStream(fileInputStream));
                            this.mItemImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                            fileInputStream.close();
                        } catch (FileNotFoundException e) {
                            this.mItemImageView.setImageDrawable(this.itemView.getResources().getDrawable(R.drawable.log_color_effect_none, null));
                            Log.e("VideoLogLutAdapter", "setImageCover: " + e.getMessage(), new Object[0]);
                        } catch (IOException e2) {
                            Log.e("VideoLogLutAdapter", X.h(e2, new StringBuilder("setImageCover: ")), new Object[0]);
                        }
                    } else {
                        this.mItemImageView.setImageDrawable(this.itemView.getResources().getDrawable(R.drawable.log_color_effect_none, null));
                    }
                }
            }
            int i12 = ((BaseImageTextAdapter) videoLogLutAdapter).mSelectedIndex;
            ImageView imageView = this.b;
            ImageView imageView2 = this.f16943a;
            if (i10 != i12 || i10 == 1) {
                imageView2.setVisibility(4);
                imageView.setVisibility(4);
                this.mIndicator.setVisibility(8);
                return;
            }
            if (i10 == 0 || i10 >= videoLogLutAdapter.getItemCount() - a.f16945a) {
                imageView2.setVisibility(4);
                imageView.setVisibility(4);
            } else {
                imageView2.setVisibility(0);
                imageView.setVisibility(0);
            }
            this.mIndicator.setVisibility(0);
        }
    }

    public VideoLogLutAdapter() {
        throw null;
    }

    @Override // com.android.camera.fragment.beauty.BaseImageTextAdapter
    public final int getLayoutResourceId(int i10) {
        return R.layout.enl;
    }

    @Override // com.android.camera.fragment.beauty.BaseImageTextAdapter
    public final BaseImageTextAdapter<b>.BaseImageTextViewHolder onCreateBaseRecyclerViewHolder(@NonNull View view, int i10) {
        return new VideoLogLutItemHolder(view);
    }
}
