package com.android.camera.description;

import D5.b;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.description.FragmentWatermarkDescription;
import ja.e;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class WatermarkDescriptionAdapter extends RecyclerView.Adapter<WatermarkViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f12878a;
    public final ArrayList b;

    public static class WatermarkViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final TextView f12879a;
        public final ImageView b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final TextView f12880c;
        public final TextView d;

        public WatermarkViewHolder(@NonNull View view) {
            super(view);
            this.f12879a = (TextView) view.findViewById(R.id.sample_desc);
            this.b = (ImageView) view.findViewById(R.id.sample_image);
            this.f12880c = (TextView) view.findViewById(R.id.sample_tip);
            this.d = (TextView) view.findViewById(R.id.unsupported_action_tip);
        }
    }

    public WatermarkDescriptionAdapter(Context context, ArrayList arrayList) {
        this.f12878a = context;
        this.b = arrayList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i10) {
        WatermarkViewHolder watermarkViewHolder = (WatermarkViewHolder) viewHolder;
        ArrayList arrayList = this.b;
        FragmentWatermarkDescription.a aVar = (FragmentWatermarkDescription.a) arrayList.get(i10);
        watermarkViewHolder.f12879a.setText(aVar.f12870a);
        ImageView imageView = watermarkViewHolder.b;
        imageView.postInvalidate();
        imageView.setImageBitmap(aVar.b);
        int size = arrayList.size() - 1;
        TextView textView = watermarkViewHolder.d;
        TextView textView2 = watermarkViewHolder.f12880c;
        if (i10 != size) {
            textView2.setVisibility(8);
            textView.setVisibility(8);
            return;
        }
        textView2.setVisibility(0);
        textView2.setText(b.a().b.f23840a.f23044a ? e.watermark_choose_one_tip_westcoast : e.watermark_choose_one_tip);
        textView.setVisibility(0);
        b.a().b.getClass();
        textView.setText(e.watermark_leica_unsupported_action_v2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public final RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new WatermarkViewHolder(LayoutInflater.from(this.f12878a).inflate(R.layout.ent, viewGroup, false));
    }
}
