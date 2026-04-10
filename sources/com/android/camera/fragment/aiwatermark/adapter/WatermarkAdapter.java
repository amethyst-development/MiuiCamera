package com.android.camera.fragment.aiwatermark.adapter;

import H.m;
import Ib.i;
import V3.B;
import V3.InterfaceC1058a;
import V3.InterfaceC1060b;
import Z.a;
import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.android.camera.R;
import com.android.camera.fragment.beauty.BaseImageTextAdapter;
import f0.C2300b;
import java.util.List;
import miuix.appcompat.app.AlertDialog;

/* JADX INFO: loaded from: classes2.dex */
public class WatermarkAdapter extends BaseImageTextAdapter<m> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2300b f13515a;
    public final FragmentActivity b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AlertDialog f13516c;

    public class WatermarkHolder extends BaseImageTextAdapter<m>.BaseImageTextViewHolder {
        public WatermarkHolder(View view) {
            super(view);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, int] */
        @Override // com.android.camera.fragment.beauty.BaseImageTextAdapter.BaseImageTextViewHolder
        public final void setData(m mVar, int i10) {
            m mVar2 = mVar;
            this.mItemImageView.setImageResource(mVar2.f3229h);
            int i11 = mVar2.b;
            if (i11 == 11 || i11 == 12) {
                this.mItemImageView.setBackgroundResource(R.drawable.water_moon_item_bg);
            }
            View view = this.itemView;
            int iIntValue = mVar2.f3228g.intValue();
            WatermarkAdapter watermarkAdapter = WatermarkAdapter.this;
            watermarkAdapter.setAccessible(view, iIntValue, ((BaseImageTextAdapter) watermarkAdapter).mSelectedIndex == i10);
        }
    }

    public WatermarkAdapter(Context context, int i10, List<m> list, Fragment fragment) {
        super(context, list);
        this.f13516c = null;
        this.mSelectedIndex = i10;
        LayoutInflater.from(context);
        this.f13515a = (C2300b) a.i().v(C2300b.class);
        this.b = fragment.getActivity();
    }

    @Override // com.android.camera.fragment.beauty.BaseImageTextAdapter
    public final int getLayoutResourceId(int i10) {
        return R.layout.eo4;
    }

    public final void j(String str, int i10, m mVar) {
        boolean zEquals = TextUtils.equals(str, "ai_trigger");
        C2300b c2300b = this.f13515a;
        if (zEquals || TextUtils.equals(c2300b.i(), "ai_trigger")) {
            InterfaceC1060b interfaceC1060bA = InterfaceC1060b.a();
            if (interfaceC1060bA != null) {
                interfaceC1060bA.Za();
            }
            B bA = B.a();
            if (bA != null) {
                bA.Yh();
            }
        }
        if (!(c2300b.f21783h == 188) || TextUtils.equals(c2300b.f21779a, String.valueOf(11))) {
            c2300b.b = str;
        } else {
            c2300b.f21780c = str;
        }
        boolean zEquals2 = TextUtils.equals(((m) this.mList.get(i10)).f3225a, "ai_trigger");
        ((C2300b) a.i().v(C2300b.class)).e = zEquals2;
        if (zEquals2) {
            B.a().Uh(true);
        } else {
            InterfaceC1058a interfaceC1058aA = InterfaceC1058a.a();
            if (interfaceC1058aA != null) {
                interfaceC1058aA.X4(mVar);
            }
        }
        notifyItemChanged(i10, Boolean.FALSE);
        k(i10, true);
        int iIntValue = Integer.valueOf(c2300b.f21779a).intValue();
        if (iIntValue == 11 || iIntValue == 12) {
            G4.a.e("attr_super_moon_effect_select", str, "click", "none");
            return;
        }
        i iVarA = i.a.a("ai_watermark");
        iVarA.c("ai_watermark_select", "attr_operate_state");
        iVarA.d();
        i iVarA2 = i.a.a("ai_watermark");
        iVarA2.c(str, "ai_watermark_select");
        iVarA2.d();
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void k(int i10, boolean z4) {
        this.mSelectedIndex = i10;
        if (z4) {
            scrollIfNeed(i10);
        } else {
            notifyDataSetChanged();
        }
    }

    @Override // com.android.camera.fragment.beauty.BaseImageTextAdapter
    public final BaseImageTextAdapter<m>.BaseImageTextViewHolder onCreateBaseRecyclerViewHolder(@NonNull View view, int i10) {
        return new WatermarkHolder(view);
    }
}
