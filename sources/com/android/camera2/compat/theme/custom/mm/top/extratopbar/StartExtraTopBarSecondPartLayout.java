package com.android.camera2.compat.theme.custom.mm.top.extratopbar;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.view.GravityCompat;
import com.android.camera.R;
import com.android.camera.ui.C1569b;
import com.android.camera2.compat.theme.custom.mm.top.StrikethroughImageView;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import r2.g;
import r2.h;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public class StartExtraTopBarSecondPartLayout implements IExtraTopBarLayout {
    private LinearLayout mExtraTopBarLayout;
    private List<ExtraTopBarImageViewHolder> mImageViewHodlers = new ArrayList();
    private int mMode;

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$updateData$0(List list, g gVar) {
        if (gVar.f27819a == 2722) {
            list.add(gVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$updateData$1(g gVar, View view) {
        if (Z3.a.b()) {
            return;
        }
        gVar.f27824i.onClick(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$updateData$2(int i10, g gVar) {
        StrikethroughImageView strikethroughImageView = new StrikethroughImageView(this.mExtraTopBarLayout.getContext());
        h hVarUpdateResource = gVar.f27822g.updateResource(i10);
        strikethroughImageView.setTag(gVar);
        ExtraTopBarImageViewHolder extraTopBarImageViewHolder = new ExtraTopBarImageViewHolder(strikethroughImageView);
        this.mImageViewHodlers.add(extraTopBarImageViewHolder);
        extraTopBarImageViewHolder.updateView(hVarUpdateResource);
        strikethroughImageView.setOnClickListener(new K2.a(gVar, 3));
        this.mExtraTopBarLayout.addView(strikethroughImageView);
        ViewGroup.LayoutParams layoutParams = strikethroughImageView.getLayoutParams();
        layoutParams.width = -2;
        layoutParams.height = -2;
        strikethroughImageView.setLayoutParams(layoutParams);
        if (hVarUpdateResource.f27839j == 0) {
            strikethroughImageView.setVisibility(0);
        } else {
            strikethroughImageView.setVisibility(8);
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.extratopbar.IExtraTopBarLayout
    public void getViews(List<StrikethroughImageView> list) {
        for (int i10 = 0; i10 < this.mImageViewHodlers.size(); i10++) {
            list.add((StrikethroughImageView) this.mImageViewHodlers.get(i10).itemView);
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.extratopbar.IExtraTopBarLayout
    public void initView(View view) {
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.start_extra_topbar_second_part);
        this.mExtraTopBarLayout = linearLayout;
        linearLayout.setDividerDrawable(ResourcesCompat.getDrawable(linearLayout.getResources(), R.drawable.extra_top_tip_vertical_divider, null));
        this.mExtraTopBarLayout.setShowDividers(2);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.extratopbar.IExtraTopBarLayout
    public void notifyItemChanged(int i10) {
        for (int i11 = 0; i11 < this.mImageViewHodlers.size(); i11++) {
            Object tag = ((StrikethroughImageView) this.mImageViewHodlers.get(i11).itemView).getTag();
            if (tag != null) {
                g gVar = (g) tag;
                if (gVar.f27820c == i10) {
                    h hVarUpdateResource = gVar.f27822g.updateResource(this.mMode);
                    this.mImageViewHodlers.get(i11).updateView(hVarUpdateResource);
                    if (hVarUpdateResource.f27839j == 0) {
                        this.mImageViewHodlers.get(i11).itemView.setVisibility(0);
                    } else {
                        this.mImageViewHodlers.get(i11).itemView.setVisibility(8);
                    }
                }
            }
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.extratopbar.IExtraTopBarLayout
    public void notifyThemeChanged() {
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.extratopbar.IExtraTopBarLayout
    public void updateData(final int i10, List<g> list, View.OnClickListener onClickListener, IExtraTopBarUIConfig iExtraTopBarUIConfig) {
        this.mMode = i10;
        this.mExtraTopBarLayout.removeAllViews();
        this.mImageViewHodlers.clear();
        if (list == null || list.size() <= 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        list.stream().forEach(new C1569b(1, arrayList));
        if (arrayList.size() <= 0) {
            return;
        }
        arrayList.stream().forEach(new Consumer() { // from class: com.android.camera2.compat.theme.custom.mm.top.extratopbar.d
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f17406a.lambda$updateData$2(i10, (g) obj);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0064  */
    @Override // com.android.camera2.compat.theme.custom.mm.top.extratopbar.IExtraTopBarLayout
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void updateLayout() {
        super.updateLayout();
        if (this.mExtraTopBarLayout != null) {
            Rect rect = new Rect(0, 0, C3294f.f28101g, C3294f.f28100f);
            Rect rectG = C3290b.g(1);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mExtraTopBarLayout.getLayoutParams();
            layoutParams.width = rectG.equals(rect) ? -1 : rectG.width();
            layoutParams.height = rectG.equals(rect) ? -1 : rectG.height();
            layoutParams.setMargins(rectG.left - rect.left, rectG.top - rect.top, rect.right - rectG.right, rect.bottom - rectG.bottom);
            if (!C3290b.N()) {
                boolean z4 = C3593b.f29847h;
                C3593b.C0436b.f29857a.getClass();
                if (C3594c.c()) {
                    layoutParams.topMargin = C3290b.E() + C3290b.H();
                }
            }
            if (C3290b.O() && Z.a.f().K()) {
                layoutParams.gravity = GravityCompat.END;
            } else {
                layoutParams.gravity = GravityCompat.START;
            }
            this.mExtraTopBarLayout.setLayoutParams(layoutParams);
        }
    }
}
