package com.android.camera.guide;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.a;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.fragment.CommonRecyclerViewHolder;
import d3.b;
import d3.j;
import g6.C2634a;
import java.util.ArrayList;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public class BannerAdapter extends RecyclerView.Adapter<CommonRecyclerViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f15405a;

    public BannerAdapter(ArrayList arrayList) {
        this.f15405a = arrayList;
        notifyDataSetChanged();
    }

    public final int e() {
        ArrayList arrayList = this.f15405a;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public int f(int i10) {
        return b.a(i10, e(), true);
    }

    public void g(int i10, boolean z4, View view) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        int iE = e();
        int iE2 = e();
        return iE > 1 ? iE2 + 2 : iE2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public CommonRecyclerViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new CommonRecyclerViewHolder(a.d(viewGroup, R.layout.efb, viewGroup, false));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull CommonRecyclerViewHolder commonRecyclerViewHolder, int i10) {
        int iF = f(i10);
        TextView textView = (TextView) commonRecyclerViewHolder.itemView.findViewById(R.id.guide_title);
        TextView textView2 = (TextView) commonRecyclerViewHolder.itemView.findViewById(R.id.guide_content);
        ImageView imageView = (ImageView) commonRecyclerViewHolder.itemView.findViewById(R.id.guide_image);
        CardView cardView = (CardView) commonRecyclerViewHolder.itemView.findViewById(R.id.guide_cardView);
        ArrayList arrayList = this.f15405a;
        imageView.setImageResource(((j) arrayList.get(iF)).f20654a);
        if (((j) arrayList.get(iF)).b == 0) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            textView.setText(((j) arrayList.get(iF)).b);
        }
        textView2.setText(((j) arrayList.get(iF)).f20655c);
        C2634a.g(textView);
        C2634a.g(textView2);
        Resources resources = commonRecyclerViewHolder.itemView.getContext().getResources();
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = textView2.getLayoutParams();
        ViewGroup.LayoutParams layoutParams3 = cardView.getLayoutParams();
        if (C3290b.Y()) {
            layoutParams3.width = resources.getDimensionPixelSize(R.dimen.df4);
            layoutParams3.height = resources.getDimensionPixelSize(R.dimen.df4);
            layoutParams.width = resources.getDimensionPixelSize(R.dimen.df5);
            layoutParams2.width = resources.getDimensionPixelSize(R.dimen.df5);
            textView.setLayoutParams(layoutParams);
            textView2.setLayoutParams(layoutParams2);
            textView2.setTextColor(resources.getColor(R.color.white_alpha_95));
            textView2.setTextSize(0, resources.getDimensionPixelSize(R.dimen.df3));
            cardView.setLayoutParams(layoutParams3);
        } else if (C3290b.Z() || C3290b.L()) {
            layoutParams3.width = resources.getDimensionPixelSize(R.dimen.bza);
            layoutParams3.height = resources.getDimensionPixelSize(R.dimen.bz_);
            layoutParams.width = resources.getDimensionPixelSize(R.dimen.bzp);
            layoutParams2.width = resources.getDimensionPixelSize(R.dimen.bzp);
            textView.setLayoutParams(layoutParams);
            textView2.setLayoutParams(layoutParams2);
            cardView.setLayoutParams(layoutParams3);
        } else if (C3290b.S()) {
            layoutParams3.width = resources.getDimensionPixelSize(R.dimen.bzd);
            layoutParams3.height = resources.getDimensionPixelSize(R.dimen.bz9);
            layoutParams.width = resources.getDimensionPixelSize(R.dimen.bzd);
            layoutParams2.width = resources.getDimensionPixelSize(R.dimen.bzd);
            textView.setLayoutParams(layoutParams);
            textView2.setLayoutParams(layoutParams2);
            cardView.setLayoutParams(layoutParams3);
        }
        if (C3290b.L()) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) commonRecyclerViewHolder.itemView.getLayoutParams();
            marginLayoutParams.rightMargin = 0;
            marginLayoutParams.leftMargin = 0;
            commonRecyclerViewHolder.itemView.setLayoutParams(marginLayoutParams);
        }
    }
}
