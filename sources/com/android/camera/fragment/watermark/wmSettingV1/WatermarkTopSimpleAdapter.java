package com.android.camera.fragment.watermark.wmSettingV1;

import A3.H2;
import F2.g;
import F2.h;
import M.i;
import Y.d;
import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.data.data.o;
import com.android.camera.log.Log;
import com.xiaomi.cam.watermark.b;
import com.xiaomi.camera.basic.Global;
import g6.C2634a;
import java.util.ArrayList;
import java.util.Objects;
import n9.C3012E;

/* JADX INFO: loaded from: classes2.dex */
public class WatermarkTopSimpleAdapter extends RecyclerView.Adapter<ViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f15075a;
    public final Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList<TextView> f15076c = new ArrayList<>();
    public final int d = o.x();

    public static class ViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ImageView f15077a;
        public final TextView b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final View f15078c;

        public ViewHolder(@NonNull View view) {
            super(view);
            this.f15078c = view;
            this.f15077a = (ImageView) view.findViewById(R.id.extra_tootle_item_image);
            TextView textView = (TextView) view.findViewById(R.id.extra_tootle_item_text);
            this.b = textView;
            C2634a.g(textView);
        }
    }

    public WatermarkTopSimpleAdapter(Context context, ArrayList arrayList) {
        this.f15075a = arrayList;
        this.b = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.f15075a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @SuppressLint({"ClickableViewAccessibility"})
    public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, @SuppressLint({"RecyclerView"}) int i10) {
        ViewHolder viewHolder2 = (ViewHolder) viewHolder;
        g gVar = (g) this.f15075a.get(i10);
        int i11 = gVar.e;
        if (i11 > 0) {
            viewHolder2.f15077a.setImageResource(i11);
        }
        boolean zEquals = false;
        if (gVar.d != null) {
            Log.d("WatermarkTopAdapter", "onBindViewHolder: " + gVar.d, new Object[0]);
            viewHolder2.b.setText(gVar.d);
        }
        this.f15076c.add(viewHolder2.b);
        ImageView imageView = viewHolder2.f15077a;
        TextView textView = viewHolder2.b;
        View view = viewHolder2.itemView;
        String str = gVar.f2660g;
        C3012E c3012e = C3012E.f26691a;
        if (C3012E.f()) {
            b bVarA = c3012e.a();
            Objects.requireNonNull(bVarA);
            if (str.equals(bVarA.G())) {
                zEquals = true;
            }
        } else {
            zEquals = "watermark_off".equals(str);
        }
        imageView.setColorFilter(zEquals ? this.d : d.f10231c.a(R.color.icon_foreground_normal_cv, true));
        textView.setTextColor(zEquals ? this.d : d.f10231c.a(R.color.menu_text_normal, true));
        String string = gVar.d;
        boolean zF = C3012E.f();
        Context context = this.b;
        if (!zF) {
            string = context.getString(R.string.gcs);
        }
        if (view != null) {
            StringBuilder sbI = H2.i(string, ", ");
            sbI.append(zEquals ? context.getString(R.string.eu1) : "");
            view.setContentDescription(sbI.toString());
        }
        viewHolder2.f15078c.setOnTouchListener(new h());
        viewHolder2.f15078c.setOnClickListener(null);
        viewHolder2.f15078c.setOnClickListener(new a(this, gVar));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public final RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        View viewInflate = LayoutInflater.from(Global.getContext()).inflate(R.layout.edq, viewGroup, false);
        int dimensionPixelSize = this.b.getResources().getDimensionPixelSize(R.dimen.dox);
        ViewGroup.LayoutParams layoutParams = viewInflate.getLayoutParams();
        layoutParams.width = (int) (r2.getResources().getDimensionPixelSize(R.dimen.dp8) * 0.9f);
        layoutParams.height = (int) (dimensionPixelSize * 0.9f);
        viewInflate.setLayoutParams(layoutParams);
        i.f(viewInflate, null);
        return new ViewHolder(viewInflate);
    }
}
