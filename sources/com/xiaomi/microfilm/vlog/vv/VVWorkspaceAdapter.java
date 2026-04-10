package com.xiaomi.microfilm.vlog.vv;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.fragment.CommonRecyclerViewHolder;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.LogU;
import com.android.camera.module.C1540c;
import com.android.camera.ui.TextureVideoView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.google.android.material.timepicker.TimeModel;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public class VVWorkspaceAdapter extends RecyclerView.Adapter<CommonRecyclerViewHolder> implements View.OnClickListener, CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List<v> f18980a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public VVWorkspaceActivity f18981c;
    public RequestOptions d;
    public VVWorkspaceActivity e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList f18982f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public VVWorkspaceActivity f18983g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ImageView f18984h;

    public VVWorkspaceAdapter() {
        throw null;
    }

    public final int e() {
        Iterator<v> it = this.f18980a.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            if (it.next().f19029j) {
                i10++;
            }
        }
        return i10;
    }

    public final void f() {
        Iterator it = this.f18982f.iterator();
        while (it.hasNext()) {
            ((w) it.next()).k();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.f18980a.size();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00da  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i10) {
        CommonRecyclerViewHolder commonRecyclerViewHolder = (CommonRecyclerViewHolder) viewHolder;
        commonRecyclerViewHolder.getView(R.id.vv_workspace_image_layout);
        ImageView imageView = (ImageView) commonRecyclerViewHolder.getView(R.id.vv_workspace_image);
        TextureVideoView textureVideoView = (TextureVideoView) commonRecyclerViewHolder.getView(R.id.vv_workspace_video);
        this.f18984h = (ImageView) commonRecyclerViewHolder.getView(R.id.vv_workspace_play);
        TextView textView = (TextView) commonRecyclerViewHolder.getView(R.id.vv_workspace_create_time);
        TextView textView2 = (TextView) commonRecyclerViewHolder.getView(R.id.vv_workspace_hint);
        TextView textView3 = (TextView) commonRecyclerViewHolder.getView(R.id.vv_workspace_shot);
        CheckBox checkBox = (CheckBox) commonRecyclerViewHolder.getView(R.id.vv_workspace_delete);
        v vVar = this.f18980a.get(i10);
        w wVar = (w) this.f18982f.get(i10);
        VVItem vVItem = wVar.e;
        if (vVItem == null) {
            return;
        }
        ImageView imageView2 = this.f18984h;
        wVar.k();
        wVar.b = imageView;
        wVar.f19031a = textureVideoView;
        wVar.f19032c = imageView2;
        this.f18984h.setVisibility(0);
        if (this.b) {
            textView3.setVisibility(8);
            textureVideoView.j();
            checkBox.setVisibility(0);
            checkBox.setChecked(vVar.f19029j);
        } else {
            textView3.setVisibility(0);
            checkBox.setVisibility(8);
            checkBox.setChecked(false);
        }
        String str = vVar.f19026g;
        boolean zIsEmpty = TextUtils.isEmpty(str);
        RequestOptions requestOptions = this.d;
        VVWorkspaceActivity vVWorkspaceActivity = this.e;
        if (zIsEmpty) {
            Glide.with((Activity) vVWorkspaceActivity).load(vVar.a(vVar.d.size() - 1)).apply((BaseRequestOptions<?>) requestOptions).into(imageView);
        } else {
            File file = new File(str);
            if (file.exists() && file.length() >= 50) {
                Object tag = imageView.getTag();
                if (tag != null && (tag instanceof Disposable)) {
                    ((Disposable) tag).dispose();
                    imageView.setTag(null);
                }
                Glide.with((Activity) vVWorkspaceActivity).load(str).apply((BaseRequestOptions<?>) requestOptions).into(imageView);
            }
        }
        textView.setText(DateFormat.format("MM/dd kk:mm", vVar.f19024c).toString());
        Context context = commonRecyclerViewHolder.itemView.getContext();
        textView2.setText(context.getResources().getString(R.string.gwo, vVItem.f18951a, Integer.valueOf(vVItem.f18959l.size()), String.format(Locale.ENGLISH, TimeModel.ZERO_LEADING_NUMBER_FORMAT, Integer.valueOf(Math.abs((int) Math.floor(vVItem.f18961n / 1000.0f))))));
        this.f18984h.setTag(wVar);
        this.f18984h.setOnClickListener(this);
        textureVideoView.setTag(wVar);
        textureVideoView.setOnClickListener(this);
        textView3.setTag(vVar);
        textView3.setOnClickListener(this);
        checkBox.setTag(vVar);
        checkBox.setOnClickListener(this);
        M.i.e(this.f18984h);
        M.i.e(checkBox);
        M.i.n(textView3);
        Drawable drawable = context.getResources().getDrawable(R.drawable.ic_vector_play_cv, null);
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        Drawable drawable2 = context.getResources().getDrawable(R.drawable.ic_vector_play_cv_bg, null);
        drawable2.setBounds(0, 0, drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight());
        this.f18984h.setImageDrawable(new LayerDrawable(new Drawable[]{drawable2, drawable}));
        this.f18984h.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        int dimension = (int) context.getResources().getDimension(R.dimen.bee);
        this.f18984h.getLayoutParams().width = dimension;
        this.f18984h.getLayoutParams().height = dimension;
        this.f18984h.setBackgroundResource(R.drawable.bg_thumbnail_background_full_cv);
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    @JacocoForceIgnore
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z4) {
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int id2 = view.getId();
        VVWorkspaceActivity vVWorkspaceActivity = this.f18981c;
        switch (id2) {
            case R.id.vv_workspace_delete /* 2131429862 */:
                LogU.i("VVWorkspaceAdapter", "onClick: vv_workspace_delete, isEditMode()=" + this.b);
                if (this.b) {
                    v vVar = (v) view.getTag();
                    vVar.f19029j = true ^ vVar.f19029j;
                    notifyDataSetChanged();
                    vVWorkspaceActivity.onClick(view);
                }
                break;
            case R.id.vv_workspace_play /* 2131429868 */:
                VVWorkspaceActivity vVWorkspaceActivity2 = this.f18983g;
                if (vVWorkspaceActivity2 != null) {
                    if (vVWorkspaceActivity2.f18975n == null) {
                        vVWorkspaceActivity2.f18975n = new C1540c();
                    }
                    C1540c c1540c = vVWorkspaceActivity2.f18975n;
                    c1540c.getClass();
                    C1540c.b();
                    c1540c.f15643a = vVWorkspaceActivity2.getVolumeControlStream();
                    vVWorkspaceActivity2.setVolumeControlStream(3);
                }
                LogU.i("VVWorkspaceAdapter", "onClick: vv_workspace_play");
                Ib.i iVar = new Ib.i();
                iVar.f3746a = "key_vlog";
                Ib.g gVar = new Ib.g();
                gVar.f3742a = new LinkedHashMap();
                gVar.b = new LinkedHashMap();
                gVar.e = new LinkedHashMap();
                iVar.b = gVar;
                iVar.c("value_vv_click_workspace_play", "attr_operate_state");
                iVar.d();
                f();
                w wVar = (w) view.getTag();
                if (wVar.i()) {
                    wVar.f19031a.setMediaPlayerCallback(wVar);
                    wVar.f19031a.setImportantForAccessibility(1);
                    TextureVideoView textureVideoView = wVar.f19031a;
                    textureVideoView.setContentDescription(textureVideoView.getContext().getString(R.string.fr_));
                    if (wVar.f19031a.getPreviewSurface() != null) {
                        wVar.j(wVar.f19031a.getPreviewSurface());
                    } else {
                        wVar.f19036i = true;
                    }
                    wVar.b.setVisibility(8);
                    wVar.f19032c.setVisibility(8);
                    break;
                }
                break;
            case R.id.vv_workspace_shot /* 2131429869 */:
                LogU.i("VVWorkspaceAdapter", "onClick: vv_workspace_shot");
                vVWorkspaceActivity.onClick(view);
                break;
            case R.id.vv_workspace_video /* 2131429871 */:
                LogU.i("VVWorkspaceAdapter", "onClick: vv_workspace_video");
                w wVar2 = (w) view.getTag();
                if (wVar2.i() && wVar2.f19032c.getVisibility() != 0) {
                    wVar2.k();
                } else if (this.b) {
                    v vVar2 = wVar2.d;
                    vVar2.f19029j = true ^ vVar2.f19029j;
                    notifyDataSetChanged();
                    vVWorkspaceActivity.onClick(view);
                }
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public final RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new CommonRecyclerViewHolder(LayoutInflater.from(this.e).inflate(R.layout.eef, viewGroup, false));
    }
}
