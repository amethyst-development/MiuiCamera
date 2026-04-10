package com.android.camera.fragment.zoomring;

import A.B2;
import A.C0644w3;
import M.i;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.recyclerview.widget.RecyclerView;
import cc.C1439d;
import com.android.camera.R;
import com.android.camera.data.data.o;
import com.android.camera.features.mode.street.ui.BaseFragmentStreetZoomRing;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.MiThemeCompat;
import g6.C2634a;
import w7.C3593b;
import y7.C3698a;

/* JADX INFO: loaded from: classes2.dex */
public class ZoomRingAdapter extends RecyclerView.Adapter<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f15372a;
    public SparseArray<C3698a> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BaseFragmentStreetZoomRing f15373c;
    public int d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public BaseFragmentStreetZoomRing f15374f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f15375g;

    public static class a extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final TextView f15376a;
        public final TextView b;

        public a(@NonNull View view) {
            super(view);
            this.b = (TextView) view.findViewById(R.id.street_zoom_ring_item_unit);
            this.f15376a = (TextView) view.findViewById(R.id.street_zoom_ring_item_number);
        }
    }

    public ZoomRingAdapter() {
        throw null;
    }

    @JacocoForceIgnore
    public final int e(int i10) {
        SparseArray<C3698a> sparseArray = this.b;
        if (sparseArray == null) {
            Log.w("ZoomRingAdapter", "zoom ratio array is null!", new Object[0]);
            return -1;
        }
        int iIndexOfKey = sparseArray.indexOfKey(i10);
        if (iIndexOfKey < 0) {
            boolean z4 = C3593b.f29847h;
            iIndexOfKey = sparseArray.indexOfKey(C3593b.C0436b.f29857a.i());
        }
        Log.d("ZoomRingAdapter", B2.e(i10, iIndexOfKey, "getPosition focalLength = ", " res = "), new Object[0]);
        return iIndexOfKey;
    }

    @JacocoForceIgnore
    public final void f(int i10, int i11, boolean z4, boolean z7) {
        Log.d("ZoomRingAdapter", "updateSelectedFocalLength focalLength = " + i10 + " vibrate = " + z4 + " callListener = true byUser = " + z7, new Object[0]);
        SparseArray<C3698a> sparseArray = this.b;
        if (sparseArray == null) {
            Log.w("ZoomRingAdapter", "zoom ratio array is null!", new Object[0]);
            return;
        }
        if (sparseArray.indexOfKey(i10) == -1) {
            return;
        }
        BaseFragmentStreetZoomRing baseFragmentStreetZoomRing = this.f15373c;
        if (baseFragmentStreetZoomRing != null) {
            this.d = i10;
            baseFragmentStreetZoomRing.Gd(i10, i10, i11, z7);
        }
        if (z4) {
            Log.d("ZoomRingAdapter", C0644w3.i("updateSelectedFocalLength vibrate focal length = ", i10), new Object[0]);
            if (Z3.a.h()) {
                return;
            }
            C1439d.f().k();
        }
    }

    public final void g(int i10, int i11, boolean z4, boolean z7) {
        Log.d("ZoomRingAdapter", C0644w3.i("moveToPosition focalLength = ", i10), new Object[0]);
        if (this.d == i10) {
            return;
        }
        int iE = e(i10);
        if (iE == -1) {
            Log.w("ZoomRingAdapter", "the selected position is invalid!", new Object[0]);
            return;
        }
        int iE2 = e(this.d);
        f(i10, i11, z4, z7);
        if (iE2 >= 0) {
            notifyItemChanged(iE2);
        }
        if (iE >= 0) {
            notifyItemChanged(iE);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        SparseArray<C3698a> sparseArray = this.b;
        if (sparseArray != null) {
            return sparseArray.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i10) {
        a aVar = (a) viewHolder;
        SparseArray<C3698a> sparseArray = this.b;
        if (sparseArray == null) {
            Log.w("ZoomRingAdapter", "zoom ratio array is null!", new Object[0]);
            return;
        }
        View view = aVar.itemView;
        float rotation = view.getRotation();
        float f10 = this.e;
        if (rotation != f10) {
            view.setRotation(f10);
        }
        int iE = e(this.d);
        int iKeyAt = sparseArray.keyAt(i10);
        String strValueOf = String.valueOf(iKeyAt);
        TextView textView = aVar.f15376a;
        textView.setText(strValueOf);
        C2634a.d(textView, MiThemeCompat.getImpl().getOperationCommon().getCustomFont());
        String customFont = MiThemeCompat.getImpl().getOperationCommon().getCustomFont();
        TextView textView2 = aVar.b;
        C2634a.d(textView2, customFont);
        int i11 = this.f15375g;
        Context context = this.f15372a;
        if (i11 == 229) {
            boolean z4 = iE == i10;
            boolean z7 = C3593b.f29847h;
            C3593b.C0436b.f29857a.E();
            if (z4) {
                Drawable drawable = AppCompatResources.getDrawable(context, R.drawable.bg_equip_street_ring_item_selected);
                drawable.setColorFilter(Y.a.e(o.x(), true));
                view.setBackground(drawable);
            } else {
                view.setBackground(null);
            }
            textView.setTextSize(0, context.getResources().getDimensionPixelSize(R.dimen.djg));
            textView2.setVisibility(0);
            textView.setTextColor(context.getColor(R.color.white));
            view.setSelected(z4);
        } else {
            textView.setTextSize(0, context.getResources().getDimensionPixelSize(R.dimen.djg));
            textView2.setVisibility(0);
            if (iE == i10) {
                textView.setTextColor(o.x());
                textView2.setTextColor(o.x());
                view.setBackgroundResource(R.drawable.bg_street_ring_item_selected);
                view.setSelected(true);
            } else {
                textView.setTextColor(context.getColor(R.color.white));
                textView2.setTextColor(context.getColor(R.color.white));
                view.setBackground(null);
                view.setSelected(false);
            }
        }
        view.setTag(Integer.valueOf(iKeyAt));
        view.setContentDescription(context.getString(R.string.ex4, strValueOf));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public final RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        View viewInflate = LayoutInflater.from(this.f15372a).inflate(R.layout.eme, viewGroup, false);
        viewInflate.setOnClickListener(this.f15374f);
        i.f(viewInflate, null);
        return new a(viewInflate);
    }
}
