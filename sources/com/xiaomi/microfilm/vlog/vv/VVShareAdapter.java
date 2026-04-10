package com.xiaomi.microfilm.vlog.vv;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.fragment.CommonRecyclerViewHolder;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class VVShareAdapter extends RecyclerView.Adapter<CommonRecyclerViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List<ResolveInfo> f18963a;
    public final BaseFragment b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f18964c;
    public final int d;
    public final PackageManager e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f18965f;

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: android.view.View$OnClickListener */
    /* JADX WARN: Multi-variable type inference failed */
    public VVShareAdapter(Context context, PackageManager packageManager, List<ResolveInfo> list, View.OnClickListener onClickListener, int i10) {
        this.e = packageManager;
        this.f18963a = list;
        this.b = (BaseFragment) onClickListener;
        this.f18964c = i10;
        this.f18965f = context.getResources().getConfiguration().fontScale > 1.0f;
        this.d = e(context);
    }

    public static int e(Context context) {
        Paint paint = new Paint();
        paint.setTextSize(context.getResources().getDimension(R.dimen.dx4));
        String string = context.getString(R.string.fpv);
        Rect rect = new Rect();
        paint.getTextBounds(string, 0, string.length(), rect);
        return Math.max((int) (((double) rect.height()) * 3.2d), context.getResources().getDimensionPixelSize(R.dimen.dx1));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.f18963a.size();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v2, resolved type: android.view.View */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View$OnClickListener, com.android.camera.fragment.BaseFragment] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i10) {
        CommonRecyclerViewHolder commonRecyclerViewHolder = (CommonRecyclerViewHolder) viewHolder;
        ResolveInfo resolveInfo = this.f18963a.get(i10);
        commonRecyclerViewHolder.itemView.setTag(resolveInfo);
        commonRecyclerViewHolder.itemView.setOnClickListener(this.b);
        ImageView imageView = (ImageView) commonRecyclerViewHolder.getView(R.id.live_share_icon);
        TextView textView = (TextView) commonRecyclerViewHolder.getView(R.id.live_share_name);
        textView.getLayoutParams().height = this.d;
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        PackageManager packageManager = this.e;
        imageView.setImageDrawable(resolveInfo.loadIcon(packageManager));
        textView.setText(resolveInfo.loadLabel(packageManager));
        if (this.f18965f) {
            textView.setSingleLine(true);
            textView.post(new com.google.android.material.search.k(textView, 5));
        } else {
            textView.setMaxLines(2);
            textView.setSingleLine(false);
            textView.setSelected(false);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
        View viewD = androidx.appcompat.widget.a.d(viewGroup, R.layout.eed, viewGroup, false);
        viewD.getLayoutParams().width = this.f18964c;
        M.i.h(viewD);
        return new CommonRecyclerViewHolder(viewD);
    }
}
