package com.android.camera.fragment.watermark.wmSettingV1;

import A.O;
import F2.f;
import H2.g;
import L9.r;
import M.i;
import N3.d;
import V3.i1;
import Xb.C1116f;
import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.res.ResourcesCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import b3.C1342b;
import b3.C1345e;
import com.android.camera.ActivityBase;
import com.android.camera.R;
import com.android.camera.data.data.o;
import com.android.camera.fragment.settings.PreferenceExtraActivity;
import com.android.camera.fragment.top.X;
import com.android.camera.fragment.watermark.wmSettingV1.WatermarkTopAdapter;
import com.android.camera.fragment.watermark.wmSettingV1.view.CustomBorderImageView;
import com.android.camera.fragment.watermark.wmSettingV1.view.WatermarkItemCheckBox;
import com.android.camera.fragment.watermark.wmSettingV2.WmGalleryFragment;
import com.android.camera.fragment.watermark.wmSettingV2.WmSettingActivity;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import j6.C2802g;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.function.BiConsumer;
import kotlin.jvm.internal.l;
import ma.C2972a;
import miuix.visual.check.BorderLayout;
import n9.C3012E;
import q3.b;

/* JADX INFO: loaded from: classes2.dex */
public class WatermarkTopAdapter extends RecyclerView.Adapter<ViewHolder> implements F2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public X f15071a;
    public ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Context f15072c;
    public RecyclerView d;

    public static class ViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final CustomBorderImageView f15073a;
        public final ImageView b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final TextView f15074c;
        public final WatermarkItemCheckBox d;
        public final View e;

        public ViewHolder(@NonNull View view) {
            super(view);
            this.e = view;
            WatermarkItemCheckBox watermarkItemCheckBox = (WatermarkItemCheckBox) view.findViewById(R.id.watermark_top_item_cb);
            this.d = watermarkItemCheckBox;
            this.b = (ImageView) view.findViewById(R.id.top_edit);
            this.f15073a = (CustomBorderImageView) view.findViewById(R.id.top_image);
            this.f15074c = (TextView) view.findViewById(R.id.top_text);
            watermarkItemCheckBox.setBorderLayout((BorderLayout) view.findViewById(R.id.top_border));
        }
    }

    public WatermarkTopAdapter() {
        throw null;
    }

    public static void g(Bitmap bitmap, ImageView imageView) {
        Context context = Global.getContext();
        if (context == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
        Drawable drawable = context.getDrawable(R.drawable.ic_watermark_top_item_edit);
        int intrinsicWidth = drawable != null ? drawable.getIntrinsicWidth() : 0;
        int dimensionPixelSize = (int) ((context.getResources().getDimensionPixelSize(R.dimen.e02) / bitmap.getHeight()) * bitmap.getWidth());
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.dzu);
        layoutParams.setMargins((dimensionPixelSize - dimensionPixelSize2) - intrinsicWidth, dimensionPixelSize2, 0, 0);
    }

    @Override // F2.a
    @SuppressLint({"NotifyDataSetChanged"})
    public final void Z6() {
        final String str;
        Log.d("WatermarkTopAdapter", "onPunchInLocationChanged: ", new Object[0]);
        if (this.f15072c == null) {
            return;
        }
        Application context = Global.getApplication();
        l.f(context, "context");
        final boolean z4 = d.c() && b.h(context) && o.Y();
        Log.d("WatermarkTopAdapter", O.b("onPunchInLocationChanged->isAllowShowLocation->", z4), new Object[0]);
        Location locationB = b.j().f27599a.b();
        if (locationB == null) {
            Log.d("WatermarkTopAdapter", "updateLocationData->currentLocation is null!", new Object[0]);
        }
        final String strD = C2972a.d(locationB);
        l.f(Global.getApplication(), "context");
        if (locationB == null) {
            Log.w("LocationUtil", "getNormalLocationAddress->location is null!", new Object[0]);
            str = "";
        } else {
            String str2 = g.c.f3288a.f3280a;
            l.e(str2, "getLocationAddress(...)");
            Log.d("LocationUtil", "getNormalLocationAddress: address is ".concat(str2), new Object[0]);
            str = str2;
        }
        if (strD == null) {
            Log.d("WatermarkTopAdapter", "updateLocationData->locationLatlng or locationAddress is null!", new Object[0]);
            return;
        }
        Log.d("WatermarkTopAdapter", "updateLocationData->latlng:$locationLatlng, address:$locationAddress", new Object[0]);
        for (F2.g gVar : this.b) {
            final com.xiaomi.cam.watermark.b bVar = gVar.f2659f;
            if (bVar != null && bVar.l().f28812c.f30045k.contains("preview")) {
                if (bVar.o().equals("location_address_list")) {
                    int iJ = bVar.f18248f.j();
                    if (iJ < 1) {
                        bVar.h(false);
                    } else {
                        String strD2 = C1345e.d(iJ, false);
                        if (z4) {
                            bVar.P(Global.getApplication(), iJ, strD2);
                        } else {
                            bVar.h(false);
                        }
                    }
                } else {
                    if (z4) {
                        bVar.Q(this.f15072c, strD, str);
                    } else {
                        bVar.h(false);
                    }
                    if (bVar.y()) {
                        bVar.f18248f.o().forEach(new BiConsumer() { // from class: F2.d
                            @Override // java.util.function.BiConsumer
                            public final void accept(Object obj, Object obj2) {
                                String str3 = (String) obj;
                                String str4 = (String) obj2;
                                String strSubstring = str3.substring(str3.lastIndexOf(95) + 1);
                                boolean z7 = z4;
                                com.xiaomi.cam.watermark.b bVar2 = bVar;
                                if (z7) {
                                    bVar2.U(Global.getApplication(), strSubstring, strD, str);
                                } else if (str4.equals("off") || str4.equals("location_latlng") || str4.equals("location_address")) {
                                    bVar2.i(strSubstring, false);
                                }
                            }
                        });
                    }
                }
                C1342b.a(new Callable() { // from class: F2.e
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return bVar.t(this.f2654a.f15072c);
                    }
                }, new f(0, this, gVar));
            }
        }
        notifyDataSetChanged();
    }

    @SuppressLint({"ClassSimpleName"})
    public final void e() {
        g.c.f3288a.g(getClass().getSimpleName());
        if (this.f15072c != null) {
            this.f15072c = null;
        }
    }

    public final void f(int i10) {
        ArrayList<F2.g> arrayList = this.b;
        for (F2.g gVar : arrayList) {
            gVar.f2657a = gVar == arrayList.get(i10);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    public final void h(int i10, Bitmap bitmap) {
        if (i10 >= 0) {
            ArrayList arrayList = this.b;
            if (i10 >= arrayList.size()) {
                return;
            }
            ((F2.g) arrayList.get(i10)).f2658c = bitmap;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, @SuppressLint({"RecyclerView"}) final int i10) {
        Context context;
        int i11;
        Drawable drawable;
        final ViewHolder viewHolder2 = (ViewHolder) viewHolder;
        if (this.f15072c == null) {
            return;
        }
        final F2.g gVar = (F2.g) this.b.get(i10);
        Log.d("WatermarkTopAdapter", "onBindViewHolder: name > " + gVar.f2660g, new Object[0]);
        Bitmap bitmap = gVar.f2658c;
        if (bitmap == null) {
            return;
        }
        viewHolder2.f15073a.setRoundBackground(bitmap);
        CustomBorderImageView customBorderImageView = viewHolder2.f15073a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) customBorderImageView.getLayoutParams();
        int dimensionPixelSize = this.f15072c.getResources().getDimensionPixelSize(R.dimen.e02);
        layoutParams.height = dimensionPixelSize;
        layoutParams.width = (bitmap.getWidth() * dimensionPixelSize) / bitmap.getHeight();
        customBorderImageView.setLayoutParams(layoutParams);
        TextView textView = viewHolder2.f15074c;
        textView.setSelected(true);
        String str = gVar.d;
        WatermarkItemCheckBox watermarkItemCheckBox = viewHolder2.d;
        if (str != null) {
            Log.d("WatermarkTopAdapter", "onBindViewHolder: ".concat(str), new Object[0]);
            textView.setText(str);
            watermarkItemCheckBox.setContentDescription(str);
        }
        boolean z4 = gVar.f2657a;
        ImageView imageView = viewHolder2.b;
        if (z4) {
            if (!gVar.b) {
                imageView.setVisibility(0);
            }
            watermarkItemCheckBox.setChecked(true);
            watermarkItemCheckBox.setContentDescription(this.f15072c.getString(R.string.gwx, str));
        } else {
            imageView.setVisibility(8);
            watermarkItemCheckBox.setChecked(false);
            watermarkItemCheckBox.setContentDescription(str);
        }
        Y.a aVar = Y.a.f10219f;
        if (aVar.m()) {
            imageView.setImageResource(R.drawable.ic_watermark_top_item_edit_flash);
            textView.setTextColor(this.f15072c.getColor(R.color.watermark_top_item_text_color_flash));
        } else {
            imageView.setImageResource(R.drawable.ic_watermark_top_item_edit);
            textView.setTextColor(this.f15072c.getColor(R.color.white));
        }
        g(gVar.f2658c, imageView);
        C3012E c3012e = C3012E.f26691a;
        boolean z7 = C3012E.f() && r.c();
        View view = viewHolder2.e;
        if (z7) {
            i.i(view);
        } else {
            i.d(view);
        }
        boolean zM = aVar.m();
        boolean z10 = gVar.f2657a;
        float f10 = z7 ? 1.0f : 0.3f;
        if (view != null) {
            view.setAlpha(f10);
        }
        if (watermarkItemCheckBox != null && watermarkItemCheckBox.d != null && (drawable = ResourcesCompat.getDrawable(watermarkItemCheckBox.getResources(), R.drawable.preference_watermark_item_top_visual_check_border, watermarkItemCheckBox.getContext().getTheme())) != null) {
            if (zM) {
                drawable.setColorFilter(Y.a.e(o.x(), false));
            } else {
                drawable.clearColorFilter();
            }
            watermarkItemCheckBox.d.setBackground(drawable);
            drawable.setAlpha(z10 ? 255 : 0);
        }
        Context context2 = this.f15072c;
        textView.setTextColor(zM ? context2.getColor(R.color.watermark_top_item_text_color_flash) : context2.getColor(R.color.white));
        if (zM) {
            context = this.f15072c;
            i11 = R.color.watermark_top_item_border_color_flash;
        } else {
            context = this.f15072c;
            i11 = R.color.watermark_top_item_border_color;
        }
        customBorderImageView.setBorderColor(context.getColor(i11));
        view.getWidth();
        view.setOnClickListener(new View.OnClickListener() { // from class: F2.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i12 = 1;
                WatermarkTopAdapter watermarkTopAdapter = this.f2648a;
                watermarkTopAdapter.getClass();
                C3012E c3012e2 = C3012E.f26691a;
                if (C3012E.f() && r.c()) {
                    int size = watermarkTopAdapter.b.size() - 1;
                    X x2 = watermarkTopAdapter.f15071a;
                    int i13 = i10;
                    if (i13 == size) {
                        x2.b();
                        String name = WmGalleryFragment.class.getName();
                        ActivityBase activityBase = x2.f14883a.getActivity() instanceof ActivityBase ? (ActivityBase) x2.f14883a.getActivity() : null;
                        if (activityBase != null) {
                            activityBase.yh(M9.c.b);
                            Intent intent = new Intent(activityBase, (Class<?>) PreferenceExtraActivity.class);
                            intent.putExtra("target_tag", name);
                            if (C1116f.n(activityBase.getIntent())) {
                                C1116f.w(intent, true);
                            }
                            intent.putExtra("from_where", activityBase.Zh());
                            Log.d("WatermarkTopMenu", "WatermarkTopMenu->startActivity->go to WmGalleryFragment", new Object[0]);
                            x2.f14883a.startActivity(intent);
                            G4.a.e("attr_select_watermark", "more", "click", "panel_menu");
                        }
                        watermarkTopAdapter.e();
                        return;
                    }
                    int i14 = 0;
                    while (true) {
                        ArrayList arrayList = watermarkTopAdapter.b;
                        if (i14 >= arrayList.size()) {
                            i14 = 0;
                            break;
                        } else if (((g) arrayList.get(i14)).f2657a) {
                            break;
                        } else {
                            i14++;
                        }
                    }
                    g gVar2 = gVar;
                    if (i13 == i14) {
                        x2.b();
                        ActivityBase activityBase2 = (ActivityBase) x2.f14883a.getActivity();
                        if (activityBase2 != null) {
                            Intent intent2 = new Intent(activityBase2, (Class<?>) WmSettingActivity.class);
                            if (C1116f.n(activityBase2.getIntent())) {
                                C1116f.w(intent2, true);
                            }
                            if (C2802g.e()) {
                                Log.d("WatermarkTopMenu", "isOnSecureLockScreen", new Object[0]);
                                C2802g.b(activityBase2).subscribe(new Qc.i(x2, intent2, i12));
                            } else {
                                Log.d("WatermarkTopMenu", "WatermarkTopMenu->startActivity->go to WmSettingFragment", new Object[0]);
                                x2.f14883a.startActivity(intent2);
                            }
                        }
                        watermarkTopAdapter.e();
                        G4.a.e("attr_goto_watermark_edit", gVar2.f2659f.l().f28812c.a(), "click", "panel_menu");
                        return;
                    }
                    if (i14 != i13) {
                        RecyclerView recyclerView = watermarkTopAdapter.d;
                        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
                        if (linearLayoutManager != null) {
                            LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(recyclerView.getContext());
                            linearSmoothScroller.setTargetPosition(i13);
                            linearLayoutManager.startSmoothScroll(linearSmoothScroller);
                        }
                    }
                    watermarkTopAdapter.f(i13);
                    C3012E.q(gVar2.f2661h);
                    G4.a.e("attr_select_watermark", gVar2.f2659f.l().f28812c.a(), "click", "panel_menu");
                    WatermarkTopAdapter.ViewHolder viewHolder3 = viewHolder2;
                    watermarkTopAdapter.notifyItemChanged(i14, viewHolder3.d);
                    watermarkTopAdapter.notifyItemChanged(i13, viewHolder3.d);
                    WatermarkTopAdapter.g(gVar2.f2658c, viewHolder3.b);
                    S3.b.impl().ifPresent(new i1(8));
                }
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public final RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new ViewHolder(androidx.appcompat.widget.a.d(viewGroup, R.layout.eo_, viewGroup, false));
    }
}
