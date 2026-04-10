package com.android.camera.shutterstyle;

import A.I0;
import A.b4;
import M.i;
import Xb.p;
import android.annotation.SuppressLint;
import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Rect;
import android.net.Uri;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.data.data.o;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.log.Log;
import com.bumptech.glide.Glide;
import com.xiaomi.camera.basic.Global;
import e0.q;
import f3.C2333f;
import i4.b;
import i4.c;
import java.util.ArrayList;
import miuix.appcompat.app.AlertDialog;

/* JADX INFO: loaded from: classes2.dex */
public class CustomShutterAdapter extends RecyclerView.Adapter<ViewHolder> implements View.OnClickListener, View.OnLongClickListener {
    public final BaseFragment b;
    public boolean d;
    public a e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public RecyclerView f15875f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public AlertDialog f15876g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f15878i;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f15874c = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f15877h = R.drawable.circle_border_selected;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f15873a = c.a();

    public static class SpacesItemDecoration extends RecyclerView.ItemDecoration {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f15879a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f15880c;
        public int d;
        public boolean e;

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
            int i10;
            int i11;
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            boolean z4 = this.e;
            int i12 = this.f15879a;
            if (childAdapterPosition == 0 && (i11 = this.f15880c) != 0) {
                rect.left = z4 ? i11 - i12 : i11 + i12;
                rect.right = i12;
                return;
            }
            if (childAdapterPosition == recyclerView.getAdapter().getItemCount() - 1 && (i10 = this.d) != 0) {
                rect.left = i12;
                if (!z4) {
                    i12 = i10;
                }
                rect.right = i12;
                return;
            }
            if (i12 != 0) {
                rect.left = i12;
                rect.right = i12;
            }
            int i13 = this.b;
            if (i13 != 0) {
                rect.top = i13;
                rect.bottom = i13;
            }
        }
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public TextView f15881a;
        public ImageView b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ImageView f15882c;
        public ImageView d;
    }

    public interface a {
        void C9(int i10, b bVar, boolean z4);
    }

    public CustomShutterAdapter(BaseFragment baseFragment) {
        this.b = baseFragment;
    }

    public final int e() {
        for (int i10 = 0; i10 < this.f15873a.size(); i10++) {
            if (TextUtils.equals(o.u(), ((b) this.f15873a.get(i10)).d)) {
                return i10;
            }
        }
        return 0;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void f(int i10, boolean z4, boolean z7) {
        String str = ((b) this.f15873a.get(i10)).d;
        q qVarF = Z.a.f();
        qVarF.f();
        qVarF.q("pref_shutter_button_type_key", str);
        qVarF.b();
        int i11 = this.f15874c;
        this.f15874c = i10;
        String str2 = ((b) this.f15873a.get(i10)).d;
        str2.getClass();
        switch (str2) {
            case "custom_shutter_custom1":
            case "custom_shutter_custom2":
            case "custom_shutter_custom3":
            case "custom_shutter_custom4":
                this.d = true;
                break;
        }
        if (!z4) {
            notifyDataSetChanged();
            return;
        }
        int i12 = this.f15874c;
        if (i11 > -1) {
            notifyItemChanged(i11, Boolean.FALSE);
        }
        if (i12 > -1) {
            notifyItemChanged(i12, Boolean.TRUE);
        }
        if (z7) {
            G4.a.e("attr_shutter_pic", o.u(), "click", "panel_menu");
        } else {
            G4.a.b(o.u(), "attr_shutter_pic");
        }
    }

    public final void g(Uri uri) {
        int size = this.f15873a.size() - 1;
        String[] strArr = c.f22584a;
        int i10 = 0;
        while (true) {
            if (i10 >= 4) {
                break;
            }
            String str = strArr[i10];
            if (TextUtils.isEmpty(o.f(str))) {
                o.v0(str, uri.toString());
                break;
            }
            i10++;
        }
        this.f15873a = c.a();
        f(size, false, false);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.f15873a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(@NonNull RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        this.f15875f = recyclerView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i10) {
        boolean z4;
        ImageView imageView;
        ViewHolder viewHolder2 = (ViewHolder) viewHolder;
        b bVar = (b) this.f15873a.get(i10);
        viewHolder2.f15881a.setText(bVar.f22583c);
        ImageView imageView2 = viewHolder2.b;
        String str = bVar.b;
        if (str != null) {
            Glide.with(viewHolder2.itemView.getContext()).load(Uri.parse(str)).into(imageView2);
        } else {
            imageView2.setImageResource(bVar.f22582a);
        }
        int i11 = this.f15877h;
        ImageView imageView3 = viewHolder2.f15882c;
        imageView3.setImageResource(i11);
        int i12 = this.f15874c;
        z4 = i10 == i12;
        imageView3.setVisibility(i10 == i12 ? 0 : 8);
        viewHolder2.itemView.setTag(Integer.valueOf(i10));
        Integer numValueOf = Integer.valueOf(i10);
        imageView = viewHolder2.d;
        imageView.setTag(numValueOf);
        String str2 = bVar.d;
        str2.getClass();
        switch (str2) {
            case "custom_shutter_custom1":
            case "custom_shutter_custom2":
            case "custom_shutter_custom3":
            case "custom_shutter_custom4":
                if (z4 && this.d) {
                    imageView.setVisibility(0);
                    imageView.setOnClickListener(this);
                    return;
                }
                break;
        }
        imageView.setVisibility(8);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int width;
        int iIntValue = ((Integer) view.getTag()).intValue();
        b bVar = (b) this.f15873a.get(iIntValue);
        this.d = false;
        int id2 = view.getId();
        BaseFragment baseFragment = this.b;
        if (id2 == R.id.icon_remove) {
            AlertDialog alertDialogB = p.b(baseFragment.getContext(), baseFragment.getString(R.string.gsj), null, baseFragment.getString(R.string.fqs), new N9.c(this, iIntValue), null, null, baseFragment.getString(R.string.ffo), new I0(5));
            this.f15876g = alertDialogB;
            alertDialogB.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: i4.a
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    this.f22581a.f15876g = null;
                }
            });
            return;
        }
        if (TextUtils.equals(bVar.d, "custom_shutter_more")) {
            if (this.f15873a.size() >= 11) {
                b4.e(baseFragment.getContext(), view.getResources().getString(R.string.gsi, 4), false);
                return;
            }
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("image/*");
            try {
                intent.putExtra("pick-upper-bound", 1);
                intent.putExtra("pick-owner", true);
                intent.putExtra("pick_close_type", 3);
                intent.setPackage("com.miui.gallery");
                baseFragment.startActivityForResult(intent, 110);
                return;
            } catch (ActivityNotFoundException e) {
                Log.e("ImageCrop", "miui gallery was not found: " + e, new Object[0]);
                b4.c(Global.getContext(), C2333f.toast_handle_not_found, false);
                return;
            }
        }
        if (this.f15874c == iIntValue) {
            Log.d("CustomShutterAdapter", "disable click, same index:" + this.f15874c, new Object[0]);
            return;
        }
        if (this.f15875f == null) {
            Log.w("CustomShutterAdapter", "mRecyclerView not attach!", new Object[0]);
        } else {
            int iE = e();
            if (iE == 0 || iIntValue == 0) {
                width = (((iIntValue - iE) - 1) * this.f15875f.getChildAt(1).getWidth()) + this.f15875f.getChildAt(0).getWidth();
            } else {
                width = (iIntValue - iE) * this.f15875f.getChildAt(1).getWidth();
            }
            this.f15875f.smoothScrollBy(width, 0);
        }
        a aVar = this.e;
        if (aVar != null) {
            aVar.C9(iIntValue, bVar, true);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.e81, viewGroup, false);
        viewInflate.setOnClickListener(this);
        viewInflate.setOnLongClickListener(this);
        if (this.f15878i) {
            i.e(viewInflate);
        }
        ViewHolder viewHolder = new ViewHolder(viewInflate);
        viewHolder.f15881a = (TextView) viewInflate.findViewById(R.id.shutter_button_item_name);
        viewHolder.b = (ImageView) viewInflate.findViewById(R.id.shutter_button_item_icon);
        viewHolder.f15882c = (ImageView) viewInflate.findViewById(R.id.indicator_outer);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.icon_remove);
        viewHolder.d = imageView;
        imageView.setImageResource(c4.i.f11670a.p());
        return viewHolder;
    }

    @Override // android.view.View.OnLongClickListener
    @SuppressLint({"NotifyDataSetChanged"})
    public final boolean onLongClick(View view) {
        return false;
    }
}
