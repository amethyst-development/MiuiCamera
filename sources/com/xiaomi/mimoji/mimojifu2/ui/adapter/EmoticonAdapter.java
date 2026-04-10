package com.xiaomi.mimoji.mimojifu2.ui.adapter;

import L2.k;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import rd.C3241a;

/* JADX INFO: loaded from: classes6.dex */
public class EmoticonAdapter extends RecyclerView.Adapter<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference<Context> f19518a;
    public final ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean[] f19519c;
    public final RequestOptions d;
    public final k e;

    public static class a extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ImageView f19520a;
        public final CheckBox b;

        public a(View view) {
            super(view);
            this.f19520a = (ImageView) view.findViewById(R.id.emotion_item_img);
            this.b = (CheckBox) view.findViewById(R.id.emotion_item_sel_checkbox);
        }
    }

    public EmoticonAdapter(Context context, k kVar, ArrayList arrayList) {
        String[] strArr = C3241a.f27957a;
        this.f19519c = new boolean[12];
        this.b = arrayList;
        this.e = kVar;
        this.f19518a = new WeakReference<>(context);
        this.d = new RequestOptions().diskCacheStrategy(DiskCacheStrategy.NONE);
    }

    public final ArrayList e() {
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        while (true) {
            boolean[] zArr = this.f19519c;
            if (i10 >= zArr.length) {
                return arrayList;
            }
            if (zArr[i10]) {
                arrayList.add(Integer.valueOf(i10));
            }
            i10++;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        ArrayList arrayList = this.b;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i10) {
        String string;
        a aVar = (a) viewHolder;
        int layoutPosition = aVar.getLayoutPosition();
        int[] iArr = C3241a.f27958c;
        ImageView imageView = aVar.f19520a;
        String string2 = imageView.getContext().getResources().getString(iArr[i10]);
        String string3 = imageView.getContext().getResources().getString(R.string.eu1);
        String string4 = imageView.getContext().getResources().getString(R.string.eu2);
        ArrayList arrayList = this.b;
        boolean zIsEmpty = TextUtils.isEmpty((CharSequence) arrayList.get(layoutPosition));
        CheckBox checkBox = aVar.b;
        if (zIsEmpty) {
            checkBox.setChecked(false);
            string = string2 + ", " + string4;
        } else {
            boolean z4 = this.f19519c[layoutPosition];
            checkBox.setChecked(z4);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(string2);
            sb2.append(", ");
            if (!z4) {
                string3 = string4;
            }
            sb2.append(string3);
            string = sb2.toString();
            Glide.with(imageView).load((String) arrayList.get(layoutPosition)).apply((BaseRequestOptions<?>) this.d).into(imageView);
        }
        imageView.setContentDescription(string);
        imageView.setOnClickListener(new com.xiaomi.mimoji.mimojifu2.ui.adapter.a(this, layoutPosition));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public final RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new a(LayoutInflater.from(this.f19518a.get()).inflate(R.layout.ec9, viewGroup, false));
    }
}
