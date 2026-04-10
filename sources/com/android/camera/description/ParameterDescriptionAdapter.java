package com.android.camera.description;

import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.data.data.d;
import com.android.camera.fragment.CommonRecyclerViewHolder;
import com.android.camera.fragment.beauty.LinearLayoutManagerWrapper;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ParameterDescriptionAdapter extends RecyclerView.Adapter<CommonRecyclerViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f12871a;
    public final ArrayList b;

    public static class ParameterDescriptionContentAdapter extends RecyclerView.Adapter<CommonRecyclerViewHolder> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public List<d> f12872a;

        public ParameterDescriptionContentAdapter() {
            throw null;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemCount() {
            return this.f12872a.size() - 1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i10) {
            CommonRecyclerViewHolder commonRecyclerViewHolder = (CommonRecyclerViewHolder) viewHolder;
            d dVar = this.f12872a.get(i10 + 1);
            ((ImageView) commonRecyclerViewHolder.getView(R.id.parameter_description_content_icon)).setImageResource(dVar.f12793c);
            ((TextView) commonRecyclerViewHolder.getView(R.id.parameter_description_content_text)).setText(dVar.f12799k);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        public final RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
            View viewD = androidx.appcompat.widget.a.d(viewGroup, R.layout.ebr, viewGroup, false);
            ImageView imageView = (ImageView) viewD.findViewById(R.id.parameter_description_content_icon);
            ((TextView) viewD.findViewById(R.id.parameter_description_content_text)).setTypeface(Typeface.create("mipro-regular", 0));
            imageView.setColorFilter(viewD.getResources().getColor(R.color.description_content_icon_color, null));
            return new CommonRecyclerViewHolder(viewD);
        }
    }

    public static class ParameterDescriptionMultiViewHolder extends CommonRecyclerViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final TextView f12873a;
        public final RecyclerView b;

        public ParameterDescriptionMultiViewHolder(View view) {
            super(view);
            TextView textView = (TextView) view.findViewById(R.id.parameter_description_multi_title);
            this.f12873a = textView;
            RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.parameter_description_list);
            this.b = recyclerView;
            textView.setTypeface(Typeface.create("mipro-medium", 0));
            LinearLayoutManagerWrapper linearLayoutManagerWrapper = new LinearLayoutManagerWrapper(view.getContext(), "parameter_description_list");
            linearLayoutManagerWrapper.setScrollEnabled(false);
            linearLayoutManagerWrapper.setReverseLayout(false);
            linearLayoutManagerWrapper.setOrientation(1);
            recyclerView.setLayoutManager(linearLayoutManagerWrapper);
            recyclerView.setNestedScrollingEnabled(false);
        }
    }

    public static class ParameterDescriptionSingleViewHolder extends CommonRecyclerViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ImageView f12874a;
        public final TextView b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final TextView f12875c;

        public ParameterDescriptionSingleViewHolder(View view) {
            super(view);
            ImageView imageView = (ImageView) view.findViewById(R.id.parameter_description_icon);
            this.f12874a = imageView;
            TextView textView = (TextView) view.findViewById(R.id.parameter_description_title);
            this.b = textView;
            TextView textView2 = (TextView) view.findViewById(R.id.parameter_description_content);
            this.f12875c = textView2;
            textView.setTypeface(Typeface.create("mipro-medium", 0));
            textView2.setTypeface(Typeface.create("mipro-regular", 0));
            imageView.setColorFilter(view.getResources().getColor(R.color.description_content_icon_color, null));
            LinearLayoutManagerWrapper linearLayoutManagerWrapper = new LinearLayoutManagerWrapper(view.getContext(), "parameter_description_list");
            linearLayoutManagerWrapper.setScrollEnabled(false);
            linearLayoutManagerWrapper.setReverseLayout(false);
            linearLayoutManagerWrapper.setOrientation(1);
        }
    }

    public ParameterDescriptionAdapter(ArrayList arrayList, ArrayList arrayList2) {
        this.f12871a = arrayList;
        this.b = arrayList2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.f12871a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i10) {
        return ((Integer) this.b.get(i10)).intValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i10) {
        CommonRecyclerViewHolder commonRecyclerViewHolder = (CommonRecyclerViewHolder) viewHolder;
        boolean z4 = commonRecyclerViewHolder instanceof ParameterDescriptionSingleViewHolder;
        ArrayList arrayList = this.f12871a;
        if (z4) {
            d dVar = (d) ((List) arrayList.get(i10)).get(0);
            ParameterDescriptionSingleViewHolder parameterDescriptionSingleViewHolder = (ParameterDescriptionSingleViewHolder) commonRecyclerViewHolder;
            parameterDescriptionSingleViewHolder.f12874a.setImageResource(dVar.f12793c);
            parameterDescriptionSingleViewHolder.b.setText(dVar.f12799k);
            parameterDescriptionSingleViewHolder.f12875c.setText(dVar.f12804p);
            return;
        }
        if (commonRecyclerViewHolder instanceof ParameterDescriptionMultiViewHolder) {
            List<d> list = (List) arrayList.get(i10);
            ParameterDescriptionMultiViewHolder parameterDescriptionMultiViewHolder = (ParameterDescriptionMultiViewHolder) commonRecyclerViewHolder;
            parameterDescriptionMultiViewHolder.f12873a.setText(list.get(0).f12799k);
            ParameterDescriptionContentAdapter parameterDescriptionContentAdapter = new ParameterDescriptionContentAdapter();
            parameterDescriptionContentAdapter.f12872a = list;
            parameterDescriptionMultiViewHolder.b.setAdapter(parameterDescriptionContentAdapter);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public final RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return i10 != 1 ? new ParameterDescriptionSingleViewHolder(androidx.appcompat.widget.a.d(viewGroup, R.layout.ebs, viewGroup, false)) : new ParameterDescriptionMultiViewHolder(androidx.appcompat.widget.a.d(viewGroup, R.layout.ebq, viewGroup, false));
    }
}
