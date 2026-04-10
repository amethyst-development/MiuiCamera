package com.android.camera.fragment.mode.more;

import Y.a;
import Y.d;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.android.camera.R;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import m.C2932d;
import m.C2933e;
import m.p;
import r.C3203e;
import z.c;

/* JADX INFO: loaded from: classes2.dex */
public class ModeViewHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f14430a;
    public final TextView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LottieAnimationView f14431c;
    public final int d;

    public ModeViewHolder(@NonNull View view, int i10) {
        super(view);
        ImageView imageView = (ImageView) view.findViewById(R.id.mode_icon);
        this.f14430a = imageView;
        TextView textView = (TextView) view.findViewById(R.id.mode_name);
        this.b = textView;
        this.f14431c = (LottieAnimationView) view.findViewById(R.id.mode_download_icon);
        Resources resources = view.getResources();
        if (i10 != 5) {
            this.d = resources.getDimensionPixelSize(R.dimen.cwx);
            return;
        }
        textView.setVisibility(8);
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.cx2);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.cx0);
        int dimensionPixelSize3 = resources.getDimensionPixelSize(R.dimen.cwy);
        int i11 = (int) ((dimensionPixelSize3 - dimensionPixelSize) / 2.0f);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) imageView.getLayoutParams();
        layoutParams.width = dimensionPixelSize2;
        layoutParams.height = dimensionPixelSize3;
        layoutParams.topMargin = resources.getDimensionPixelSize(R.dimen.cwz);
        imageView.setPadding(0, i11, 0, i11);
        imageView.setContentDescription(resources.getString(R.string.fyc));
    }

    public final void c(boolean z4) {
        TextView textView = this.b;
        if (textView == null) {
            return;
        }
        Context context = textView.getContext();
        if (!z4) {
            this.f14431c.setVisibility(8);
            return;
        }
        this.f14431c.enableMergePathsForKitKatAndAbove(true);
        C2932d c2932d = C2933e.d(Global.getApplication().getApplicationContext(), R.raw.ic_mode_downloading_cv).f23988a;
        if (c2932d != null) {
            this.f14431c.setComposition(c2932d);
            this.f14431c.setRepeatCount(-1);
            this.f14431c.addValueCallback(new C3203e("**"), p.f23986y, (c<ColorFilter>) new c(new PorterDuffColorFilter(d.f10231c.a(R.color.more_mode_edit_mode_list_text_color, a.f10219f.h()), PorterDuff.Mode.SRC_ATOP)));
        }
        LottieAnimationView lottieAnimationView = this.f14431c;
        if (lottieAnimationView != null) {
            lottieAnimationView.cancelAnimation();
            this.f14431c.setProgress(0.0f);
            this.f14431c.setVisibility(0);
            int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R.dimen.cud) - (this.d * 2);
            this.b.setMaxWidth(dimensionPixelOffset);
            Log.d("ModeViewHolder", "needDownload: nameWidth = " + dimensionPixelOffset + " mDownloadIconSize = " + this.d, new Object[0]);
        }
    }

    public final void d() {
        TextView textView = this.b;
        if (textView.getTag() == null || ((Integer) textView.getTag()).intValue() != 2) {
            textView.setTag(2);
            e(0);
        }
    }

    public final void e(int i10) {
        this.f14431c.setVisibility(8);
        TextView textView = this.b;
        textView.setText(i10 + "%");
        textView.setFontFeatureSettings("tnum");
        textView.setTag(Integer.valueOf(i10));
    }

    public final void f() {
        TextView textView = this.b;
        if (textView.getTag() == null || ((Integer) textView.getTag()).intValue() != 1) {
            textView.setTag(1);
            textView.setText(R.string.fhd);
        }
    }
}
