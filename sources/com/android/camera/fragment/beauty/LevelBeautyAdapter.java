package com.android.camera.fragment.beauty;

import A.C0611q;
import A.C0628t2;
import A.D1;
import V3.R0;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.ui.ColorImageView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class LevelBeautyAdapter extends RecyclerView.Adapter<b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13644a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13645c;
    public ArrayList d;
    public C1493l e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public RecyclerView f13646f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ArgbEvaluator f13647g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public FragmentActivity f13648h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f13649i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f13650j;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f13651a;
        public final String b;

        public a(String str) {
            this.b = str;
        }
    }

    public class b extends RecyclerView.ViewHolder implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final LevelBeautyAdapter f13652a;
        public final ColorImageView b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final TextView f13653c;
        public final ImageView d;

        public b(View view, LevelBeautyAdapter levelBeautyAdapter) {
            super(view);
            this.f13652a = levelBeautyAdapter;
            this.f13653c = (TextView) view.findViewById(R.id.second_text);
            this.d = (ImageView) view.findViewById(R.id.second_image);
            ColorImageView colorImageView = (ColorImageView) view.findViewById(R.id.second_base);
            this.b = colorImageView;
            colorImageView.setIsNeedTransparent(false, true);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) colorImageView.getLayoutParams();
            marginLayoutParams.setMarginStart(LevelBeautyAdapter.this.f13645c);
            marginLayoutParams.setMarginEnd(LevelBeautyAdapter.this.f13645c);
            view.setOnClickListener(this);
            M.i.e(view);
        }

        public final void c(View view, int i10, boolean z4) {
            LevelBeautyAdapter levelBeautyAdapter = LevelBeautyAdapter.this;
            StringBuilder sb2 = new StringBuilder(levelBeautyAdapter.f13648h.getString(R.string.f43));
            sb2.append(i10 == 0 ? levelBeautyAdapter.f13648h.getString(R.string.fkq) : Integer.valueOf(i10));
            if (z4) {
                sb2.append(", ");
                sb2.append(levelBeautyAdapter.f13648h.getString(R.string.eu1));
            }
            view.setContentDescription(sb2.toString());
            if (z4 && C0628t2.f402f.d) {
                view.postDelayed(new D1(view, 16), 100L);
            }
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            int adapterPosition;
            int i10;
            LevelBeautyAdapter levelBeautyAdapter = LevelBeautyAdapter.this;
            if (!levelBeautyAdapter.f13649i || ((Boolean) R0.impl().map(new C0611q(15)).orElse(Boolean.TRUE)).booleanValue() || (adapterPosition = getAdapterPosition()) == (i10 = levelBeautyAdapter.f13644a)) {
                return;
            }
            levelBeautyAdapter.b = i10;
            levelBeautyAdapter.f13644a = adapterPosition;
            b bVar = (b) levelBeautyAdapter.f13646f.findViewHolderForAdapterPosition(i10);
            b bVar2 = (b) levelBeautyAdapter.f13646f.findViewHolderForAdapterPosition(levelBeautyAdapter.f13644a);
            if (bVar != null) {
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat.setDuration(100L);
                valueAnimatorOfFloat.setInterpolator(new u(this, bVar.b, bVar.f13653c, bVar.d));
                valueAnimatorOfFloat.start();
                c(bVar.itemView, levelBeautyAdapter.b, false);
            }
            if (bVar2 != null) {
                ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat2.setDuration(100L);
                valueAnimatorOfFloat2.setInterpolator(new v(this, bVar2.b, bVar2.f13653c, bVar2.d));
                valueAnimatorOfFloat2.start();
                c(bVar2.itemView, levelBeautyAdapter.f13644a, true);
            }
            C1493l c1493l = this.f13652a.e;
            if (c1493l != null) {
                c1493l.onItemClick(null, this.itemView, getAdapterPosition(), getItemId());
            }
        }
    }

    public LevelBeautyAdapter() {
        throw null;
    }

    public static int e() {
        return com.android.camera.data.data.j.T() ? Color.argb(0.15f, 1.0f, 1.0f, 1.0f) : Color.argb(0.3f, 0.0f, 0.0f, 0.0f);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.d.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        this.f13646f = recyclerView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i10) {
        b bVar = (b) viewHolder;
        a aVar = (a) this.d.get(i10);
        bVar.getClass();
        boolean zIsEmpty = TextUtils.isEmpty(aVar.b);
        ImageView imageView = bVar.d;
        TextView textView = bVar.f13653c;
        LevelBeautyAdapter levelBeautyAdapter = LevelBeautyAdapter.this;
        if (zIsEmpty) {
            textView.setVisibility(8);
            imageView.setVisibility(0);
            imageView.setImageResource(aVar.f13651a);
        } else {
            textView.setVisibility(0);
            imageView.setVisibility(8);
            textView.setTextSize(0, levelBeautyAdapter.f13648h.getResources().getDimensionPixelSize(R.dimen.bbs));
            textView.setText(aVar.b);
        }
        textView.setAlpha(1.0f);
        textView.setTextColor(i10 == levelBeautyAdapter.f13644a ? -16777216 : -1);
        bVar.b.setColor(i10 == levelBeautyAdapter.f13644a ? com.android.camera.data.data.o.x() : e());
        ((ColorImageView) imageView).setColor(i10 == levelBeautyAdapter.f13644a ? -16777216 : -1);
        bVar.c(bVar.itemView, i10, i10 == levelBeautyAdapter.f13644a);
        ViewCompat.setRotation(bVar.itemView, this.f13650j);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new b(androidx.appcompat.widget.a.d(viewGroup, R.layout.e79, viewGroup, false), this);
    }
}
