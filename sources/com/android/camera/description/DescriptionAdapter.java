package com.android.camera.description;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.fragment.CommonRecyclerViewHolder;
import com.android.camera.module.LongExposureModule;
import com.android.camera.ui.FastmotionTextureVideoView;
import com.android.camera.ui.MaskCircleCornerView;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.android.material.shape.ShapeAppearanceModel;
import java.util.ArrayList;
import r0.c;
import s0.C3294f;

/* JADX INFO: loaded from: classes.dex */
public class DescriptionAdapter extends RecyclerView.Adapter<CommonRecyclerViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f12855a;

    public DescriptionAdapter(ArrayList arrayList) {
        this.f12855a = arrayList;
    }

    public static void e(LinearLayout linearLayout, String str, int i10, String str2) {
        Context context = linearLayout.getContext();
        if (str != null) {
            TextView textView = new TextView(context, null, 0, R.style.h4s);
            textView.setId(R.id.description_item_subtitle);
            linearLayout.addView(textView);
        }
        if (i10 == -1 && str2 == null) {
            return;
        }
        TextView textView2 = new TextView(context, null, 0, R.style.h4t);
        textView2.setId(R.id.description_item_summary);
        linearLayout.addView(textView2);
    }

    public static void f(View view) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        int dimensionPixelOffset = view.getResources().getDimensionPixelOffset(R.dimen.bm3);
        layoutParams.setMargins(0, dimensionPixelOffset, 0, dimensionPixelOffset);
        view.setLayoutParams(layoutParams);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.f12855a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i10) {
        return i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i10) {
        int i11;
        a aVar = (a) this.f12855a.get(i10);
        int i12 = aVar.f12881a;
        View view = ((CommonRecyclerViewHolder) viewHolder).itemView;
        String str = aVar.b;
        if (i12 != -1 || str != null) {
            TextView textView = (TextView) view.findViewById(R.id.description_item_title);
            if (i12 != -1) {
                textView.setText(i12);
            } else {
                textView.setText(str);
            }
            textView.setTypeface(Typeface.create(Typeface.create("misans-normal", 0), LongExposureModule.NEXT_UPDATE_DELAY, false));
            f(textView);
        }
        String str2 = aVar.f12882c;
        if (str2 != null) {
            TextView textView2 = (TextView) view.findViewById(R.id.description_item_subtitle);
            textView2.setText(str2);
            textView2.setTypeface(Typeface.create(Typeface.create("misans-normal", 0), 450, false));
            f(textView2);
        }
        int i13 = aVar.d;
        String str3 = aVar.e;
        if (i13 != -1 || str3 != null) {
            TextView textView3 = (TextView) view.findViewById(R.id.description_item_summary);
            if (i13 != -1) {
                textView3.setText(i13);
            } else {
                textView3.setText(str3);
            }
            textView3.setTypeface(Typeface.create(Typeface.create("misans-normal", 0), 400, false));
            f(textView3);
        }
        int i14 = aVar.f12883f;
        if (i14 != -1) {
            ShapeableImageView shapeableImageView = (ShapeableImageView) view.findViewById(R.id.description_item_image);
            shapeableImageView.setImageResource(i14);
            f(shapeableImageView);
        }
        int i15 = aVar.f12884g;
        if (i15 == -1 || (i11 = aVar.f12885h) == -1) {
            return;
        }
        Resources resources = view.getResources();
        f(view.findViewById(R.id.description_item_video));
        FastmotionTextureVideoView fastmotionTextureVideoView = (FastmotionTextureVideoView) view.findViewById(R.id.e85);
        MaskCircleCornerView maskCircleCornerView = (MaskCircleCornerView) view.findViewById(R.id.description_item_video_view_mask);
        ImageView imageView = (ImageView) view.findViewById(R.id.description_item_video_cover);
        float dimensionPixelSize = (C3294f.f28101g - (resources.getDimensionPixelSize(R.dimen.bm8) * 2)) / aVar.f12886i;
        maskCircleCornerView.getClass();
        maskCircleCornerView.f16418c = 1.0f;
        maskCircleCornerView.d = 1.0f;
        maskCircleCornerView.e = 1.0f;
        maskCircleCornerView.invalidate();
        ViewGroup.LayoutParams layoutParams = fastmotionTextureVideoView.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) maskCircleCornerView.getLayoutParams();
        int i16 = (int) dimensionPixelSize;
        layoutParams.height = i16;
        layoutParams2.height = i16;
        layoutParams3.height = i16;
        imageView.setVisibility(0);
        imageView.setBackgroundResource(i11);
        fastmotionTextureVideoView.setVisibility(0);
        fastmotionTextureVideoView.setLoop(true);
        fastmotionTextureVideoView.setVideoURI(Uri.parse("android.resource://" + view.getContext().getPackageName() + "/" + i15));
        fastmotionTextureVideoView.setMediaPlayerCallback(new c(imageView));
        fastmotionTextureVideoView.d();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public final RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        View viewD = androidx.appcompat.widget.a.d(viewGroup, R.layout.e86, viewGroup, false);
        LinearLayout linearLayout = (LinearLayout) viewD;
        a aVar = (a) this.f12855a.get(i10);
        Context context = linearLayout.getContext();
        if (aVar.f12881a != -1 || aVar.b != null) {
            TextView textView = new TextView(context, null, 0, R.style.h4u);
            textView.setId(R.id.description_item_title);
            linearLayout.addView(textView);
        }
        String str = aVar.f12882c;
        int i11 = aVar.d;
        String str2 = aVar.e;
        boolean z4 = aVar.f12887j;
        if (!z4) {
            e(linearLayout, str, i11, str2);
        }
        if (aVar.f12883f != -1) {
            ShapeableImageView shapeableImageView = new ShapeableImageView(context, null, 0);
            shapeableImageView.setScaleType(ImageView.ScaleType.FIT_XY);
            shapeableImageView.setAdjustViewBounds(true);
            shapeableImageView.setShapeAppearanceModel(ShapeAppearanceModel.builder().setAllCornerSizes(15.0f).build());
            shapeableImageView.setId(R.id.description_item_image);
            linearLayout.addView(shapeableImageView);
        }
        if (aVar.f12884g != -1 && aVar.f12885h != -1) {
            linearLayout.addView(LayoutInflater.from(linearLayout.getContext()).inflate(R.layout.e85, (ViewGroup) linearLayout, false));
        }
        if (z4) {
            e(linearLayout, str, i11, str2);
        }
        return new CommonRecyclerViewHolder(viewD);
    }
}
