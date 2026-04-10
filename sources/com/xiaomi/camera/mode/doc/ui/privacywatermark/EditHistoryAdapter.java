package com.xiaomi.camera.mode.doc.ui.privacywatermark;

import Sa.d;
import Sa.f;
import ab.ViewOnClickListenerC1173a;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.jacoco.JacocoForceIgnore;
import java.util.ArrayList;
import java.util.List;
import miuix.animation.Folme;
import miuix.animation.ITouchStyle;
import miuix.animation.base.AnimConfig;
import miuix.appcompat.app.AppCompatActivity;

/* JADX INFO: loaded from: classes5.dex */
public class EditHistoryAdapter extends ListAdapter<String, ViewHolder> {
    public static final a b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AppCompatActivity f18501a;

    public static class ViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final TextView f18502a;

        public ViewHolder(@NonNull View view) {
            super(view);
            this.f18502a = (TextView) view.findViewById(d.history_item);
        }
    }

    public class a extends DiffUtil.ItemCallback<String> {
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        @JacocoForceIgnore
        public final boolean areContentsTheSame(@NonNull String str, @NonNull String str2) {
            return str.equals(str2);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        @JacocoForceIgnore
        public final boolean areItemsTheSame(@NonNull String str, @NonNull String str2) {
            return str.equals(str2);
        }
    }

    public interface b {
        void wc(String str);
    }

    public EditHistoryAdapter() {
        super(b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i10) {
        ViewHolder viewHolder2 = (ViewHolder) viewHolder;
        String item = getItem(i10);
        viewHolder2.f18502a.setText(item);
        View view = viewHolder2.itemView;
        Folme.useAt(view).touch().setScale(1.0f, ITouchStyle.TouchType.DOWN).handleTouchOf(view, new AnimConfig[0]);
        viewHolder2.itemView.setOnClickListener(new ViewOnClickListenerC1173a(0, this, item));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public final RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new ViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(f.item_privacy_watermark_edit_history, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.ListAdapter
    public final void submitList(@Nullable List<String> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            arrayList.addAll(list);
        }
        super.submitList(arrayList);
    }
}
