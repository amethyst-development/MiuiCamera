package com.android.camera.guide;

import Ui.g;
import Xb.I;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.a;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.android.camera.R;
import com.android.camera.fragment.CommonRecyclerViewHolder;
import com.xiaomi.camera.basic.Global;
import d3.j;
import g6.C2634a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class BannerAdapterFull extends BannerAdapter {
    public final HashMap<Integer, CommonRecyclerViewHolder> b;

    public BannerAdapterFull(@NonNull ArrayList arrayList) {
        super(arrayList);
        this.b = new HashMap<>();
    }

    public static void h(int i10, View view) {
        view.animate().cancel();
        view.setAlpha(0.0f);
        view.setTranslationX(i10);
        view.animate().alpha(1.0f).translationX(0.0f).setDuration(600L).setInterpolator(new g()).start();
    }

    @Override // com.android.camera.guide.BannerAdapter
    public final int f(int i10) {
        e();
        return i10;
    }

    @Override // com.android.camera.guide.BannerAdapter
    public final void g(int i10, boolean z4, View view) {
        View view2;
        if (view == null) {
            HashMap<Integer, CommonRecyclerViewHolder> map = this.b;
            if (map.get(Integer.valueOf(i10)) == null) {
                view2 = null;
            } else {
                CommonRecyclerViewHolder commonRecyclerViewHolder = map.get(Integer.valueOf(i10));
                Objects.requireNonNull(commonRecyclerViewHolder);
                view2 = commonRecyclerViewHolder.itemView;
            }
            view = view2;
        }
        if (view != null) {
            int dimensionPixelSize = view.getContext().getResources().getDimensionPixelSize(R.dimen.bze);
            if (!z4) {
                dimensionPixelSize = -dimensionPixelSize;
            }
            h(dimensionPixelSize, view.findViewById(R.id.guide_title));
            h(dimensionPixelSize, view.findViewById(R.id.guide_content));
            h(dimensionPixelSize, view.findViewById(R.id.guide_image));
            LottieAnimationView lottieAnimationView = (LottieAnimationView) view.findViewById(R.id.guide_image);
            lottieAnimationView.setProgress(0.0f);
            lottieAnimationView.playAnimation();
        }
    }

    @Override // com.android.camera.guide.BannerAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return e();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
    @Override // com.android.camera.guide.BannerAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public final CommonRecyclerViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new CommonRecyclerViewHolder(a.d(viewGroup, R.layout.efc, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(@NonNull RecyclerView.ViewHolder viewHolder) {
        CommonRecyclerViewHolder commonRecyclerViewHolder = (CommonRecyclerViewHolder) viewHolder;
        super.onViewAttachedToWindow(commonRecyclerViewHolder);
        g(commonRecyclerViewHolder.getBindingAdapterPosition(), !I.b(Global.getApplication()), commonRecyclerViewHolder.itemView);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V */
    @Override // com.android.camera.guide.BannerAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(@NonNull CommonRecyclerViewHolder commonRecyclerViewHolder, int i10) {
        this.b.put(Integer.valueOf(i10), commonRecyclerViewHolder);
        commonRecyclerViewHolder.itemView.setTag(Integer.valueOf(i10));
        e();
        TextView textView = (TextView) commonRecyclerViewHolder.itemView.findViewById(R.id.guide_title);
        TextView textView2 = (TextView) commonRecyclerViewHolder.itemView.findViewById(R.id.guide_content);
        ArrayList arrayList = this.f15405a;
        ((j) arrayList.get(i10)).getClass();
        textView.setText((CharSequence) null);
        ((j) arrayList.get(i10)).getClass();
        textView2.setText((CharSequence) null);
        C2634a.g(textView);
        C2634a.i(textView2, null, 400);
        LottieAnimationView lottieAnimationView = (LottieAnimationView) commonRecyclerViewHolder.itemView.findViewById(R.id.guide_image);
        ((j) arrayList.get(i10)).getClass();
        ((j) arrayList.get(i10)).getClass();
        lottieAnimationView.setAnimation(0);
        ((j) arrayList.get(i10)).getClass();
        lottieAnimationView.setRepeatCount(0);
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) lottieAnimationView.getLayoutParams();
        ((j) arrayList.get(i10)).getClass();
        layoutParams.horizontalBias = 0.0f;
    }
}
