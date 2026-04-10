package com.android.camera.features.mode.street.ui;

import A.C0542c0;
import A.C0655z;
import A.H0;
import A.N0;
import A.P1;
import A.W3;
import A.Z3;
import A3.C0690h1;
import A3.C0740x0;
import A3.C0741x1;
import Bg.t;
import C3.C0774b;
import Eg.B;
import F1.C0863b;
import H4.c;
import I2.C0886c;
import Ib.g;
import L0.C0921m;
import L0.C0927t;
import L0.T;
import M.i;
import O1.C0969c;
import O1.s;
import O1.u;
import O1.v;
import V3.InterfaceC1065d0;
import V3.e1;
import V3.j1;
import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorListenerAdapter;
import b0.B0;
import b0.C1289b0;
import b0.C1329w;
import cc.C1439d;
import com.android.camera.ActivityBase;
import com.android.camera.R;
import com.android.camera.data.data.d;
import com.android.camera.data.data.h;
import com.android.camera.data.data.o;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.MiThemeCompat;
import f0.d0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import miuix.animation.ITouchStyle;
import miuix.animation.listener.TransitionListener;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0014J\b\u0010\u0014\u001a\u00020\u0011H\u0014J*\u0010\u0015\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u0019H\u0016J\u0010\u0010\u001c\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0017J\u0010\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u0019H\u0016J\b\u0010\u001f\u001a\u00020\rH\u0016J\b\u0010 \u001a\u00020\rH\u0016J\b\u0010!\u001a\u00020\rH\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\""}, d2 = {"Lcom/android/camera/features/mode/street/ui/FragmentEquipStreetNew;", "Lcom/android/camera/features/mode/street/ui/BaseFragmentEquipStreet;", "<init>", "()V", "mFocusBt", "Landroid/widget/TextView;", "mEvBt", "mFilterBt", "Landroid/widget/ImageView;", "mCvTypeBt", "getLogTag", "", "initView", "", "v", "Landroid/view/View;", "fragmentId", "", "getFragmentId", "()I", "getLayoutResourceId", "updateThumbnail", "thumbnail", "Lcom/android/camera/Thumbnail;", "animation", "", "abInThumbnailHashCode", "needUpdateViewIfNull", "onClick", "updateFilterHint", "show", "updateFocusButton", "updateEVButton", "updateFilterButton", "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FragmentEquipStreetNew extends BaseFragmentEquipStreet {

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public TextView f13241W;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public TextView f13242Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public ImageView f13243Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public ImageView f13244a0;

    public static final class a extends TransitionListener {
        @Override // miuix.animation.listener.TransitionListener
        public final void onBegin(Object toTag) {
            l.f(toTag, "toTag");
            if ((toTag instanceof ITouchStyle.TouchType) && toTag == ITouchStyle.TouchType.DOWN) {
                C1439d.f().k();
            }
        }
    }

    @Override // V3.H
    public final void Xg() {
        boolean zIsSwitchOn = ((C1289b0) C0542c0.g(C1289b0.class)).isSwitchOn(229);
        TextView textView = this.f13241W;
        l.c(textView);
        textView.setText(zIsSwitchOn ? R.string.gec : R.string.gee);
        TextView textView2 = this.f13241W;
        if (textView2 != null) {
            textView2.setTextColor(zIsSwitchOn ? getResources().getColor(R.color.white, null) : o.x());
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 180;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.eaj;
    }

    @Override // com.android.camera.features.mode.street.ui.BaseFragmentEquipStreet, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    public final String getLogTag() {
        return "FragmentEquipStreetNew";
    }

    @Override // com.android.camera.features.mode.street.ui.BaseFragmentEquipStreet, com.android.camera.features.mode.street.ui.BaseFragmentStreetZoomRing, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(View v2) {
        l.f(v2, "v");
        super.initView(v2);
        View viewFindViewById = v2.findViewById(R.id.equip_street_top_focus);
        l.d(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
        this.f13241W = (TextView) viewFindViewById;
        View viewFindViewById2 = v2.findViewById(R.id.equip_street_top_ev);
        l.d(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
        this.f13242Y = (TextView) viewFindViewById2;
        TextView textView = this.f13241W;
        l.c(textView);
        textView.setOnClickListener(this);
        TextView textView2 = this.f13242Y;
        l.c(textView2);
        textView2.setOnClickListener(this);
        this.f13243Z = (ImageView) v2.findViewById(R.id.equip_street_bottom_filter);
        ImageView imageView = (ImageView) v2.findViewById(R.id.equip_street_bottom_cvtype);
        this.f13244a0 = imageView;
        if (imageView != null) {
            C1329w c1329w = this.f13218r;
            l.c(c1329w);
            d dVarH = c1329w.h();
            imageView.setImageResource(dVarH != null ? dVarH.f12793c : -1);
        }
        ImageView imageView2 = this.f13243Z;
        if (imageView2 != null) {
            imageView2.setOnClickListener(this);
        }
        ImageView imageView3 = this.f13244a0;
        if (imageView3 != null) {
            imageView3.setOnClickListener(this);
        }
        i.k(new a(), this.f13241W, this.f13242Y, this.f13243Z, this.f13244a0);
        Xg();
        k9();
        s2();
        provideAnimateElement(229, null, 2);
    }

    @Override // V3.H
    public final void k9() {
        String componentValue = ((B0) C0542c0.g(B0.class)).getComponentValue(229);
        l.e(componentValue, "getComponentValue(...)");
        float f10 = Float.parseFloat(componentValue);
        TextView textView = this.f13242Y;
        if (textView != null) {
            textView.setTextColor(f10 == 0.0f ? getResources().getColor(R.color.white, null) : o.x());
        }
    }

    @Override // com.android.camera.features.mode.street.ui.BaseFragmentEquipStreet, com.android.camera.features.mode.street.ui.BaseFragmentStreetZoomRing, android.view.View.OnClickListener
    @SuppressLint({"NonConstantResourceId"})
    public final void onClick(View v2) {
        l.f(v2, "v");
        super.onClick(v2);
        if (isEnableClick()) {
            switch (v2.getId()) {
                case R.id.equip_street_bottom_cvtype /* 2131428032 */:
                    e1 e1VarA = e1.a();
                    if (e1VarA != null) {
                        e1VarA.onCvClick(v2);
                    }
                    Ib.i iVar = new Ib.i();
                    iVar.f3746a = "key_common";
                    g gVar = new g();
                    gVar.f3742a = new LinkedHashMap();
                    gVar.b = new LinkedHashMap();
                    gVar.e = new LinkedHashMap();
                    iVar.b = gVar;
                    iVar.b(new c());
                    iVar.d();
                    ImageView imageView = this.f13244a0;
                    if (imageView != null) {
                        C1329w c1329w = this.f13218r;
                        l.c(c1329w);
                        d dVarH = c1329w.h();
                        imageView.setImageResource(dVarH != null ? dVarH.f12793c : -1);
                    }
                    break;
                case R.id.equip_street_bottom_filter /* 2131428034 */:
                    j1.impl().filter(new C0927t(new v(0), 1)).ifPresent(new C0741x1(new t(1), 5));
                    if (!((Boolean) InterfaceC1065d0.impl().map(new C0969c(new B(2), 1)).orElse(Boolean.FALSE)).booleanValue()) {
                        d0 d0Var = (d0) Z.a.i().v(d0.class);
                        l.c(d0Var);
                        if (d0Var.P()) {
                            List<d> listFilterShineForBeauty = MiThemeCompat.getImpl().getOperationNewTopMenu().filterShineForBeauty(d0Var.k(), false);
                            String str = d0Var.b.get(4);
                            String strB = d0Var.B(4);
                            Iterator<d> it = listFilterShineForBeauty.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (l.a(it.next().f12804p, strB)) {
                                        str = strB;
                                    }
                                }
                            }
                            d0Var.M(listFilterShineForBeauty, 4, str);
                        } else {
                            ArrayList arrayListF = d0Var.F();
                            String str2 = ((d) arrayListF.get(0)).f12804p;
                            if (arrayListF.size() > 1) {
                                str2 = ((d) arrayListF.get(1)).f12804p;
                            }
                            String strB2 = d0Var.B(5);
                            Iterator it2 = arrayListF.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    if (l.a(((d) it2.next()).f12804p, strB2)) {
                                        str2 = strB2;
                                    }
                                }
                            }
                            d0Var.M(arrayListF, 5, str2);
                        }
                        InterfaceC1065d0.impl().ifPresent(new P1(new C0863b(1), 5));
                    } else {
                        InterfaceC1065d0.impl().ifPresent(new C0690h1(new C0886c(1), 5));
                    }
                    break;
                case R.id.equip_street_top_ev /* 2131428041 */:
                    j1.impl().filter(new C0921m(new u(0), 2)).ifPresent(new N0(new C0774b(2), 10));
                    InterfaceC1065d0.impl().ifPresent(new C0655z(new Bg.o(5), 10));
                    break;
                case R.id.equip_street_top_focus /* 2131428042 */:
                    j1.impl().filter(new T(new J2.b(2), 1)).ifPresent(new H0(new s(0), 6));
                    InterfaceC1065d0.impl().ifPresent(new C0740x0(new O1.t(0), 5));
                    break;
            }
        }
    }

    @Override // com.android.camera.features.mode.street.ui.BaseFragmentEquipStreet, V3.H
    public final void q0(W3 w32, boolean z4, int i10, boolean z7) {
        if (isAdded()) {
            Context context = getContext();
            ActivityBase activityBase = context instanceof ActivityBase ? (ActivityBase) context : null;
            if (Z.a.f().f21572q) {
                if (i10 != (activityBase != null ? activityBase.hashCode() : 0)) {
                    return;
                }
            }
            l.c(activityBase);
            Z3 z3Vi = activityBase.Vi();
            l.e(z3Vi, "getThumbnailUpdater(...)");
            if (z3Vi.f224a != w32) {
                z3Vi.g(w32, false, false, true);
                Log.d(this.TAG, "inconsistent thumbnail", new Object[0]);
            }
            if (w32 == null) {
                if (z7) {
                    Log.d(this.TAG, "updateThumbnail: remove image", new Object[0]);
                    ImageView imageView = this.f13217q;
                    l.c(imageView);
                    imageView.setBackgroundResource(R.drawable.bg_equip_street_top_menu_new);
                    ImageView imageView2 = this.f13217q;
                    l.c(imageView2);
                    imageView2.setImageDrawable(ResourcesCompat.getDrawable(getResources(), R.drawable.equipstreet_thumbnail_bg_new, null));
                    return;
                }
                return;
            }
            w32.n();
            Log.d(this.TAG, "updateThumbnail: update image: " + w32, new Object[0]);
            ImageView imageView3 = this.f13217q;
            l.c(imageView3);
            imageView3.setBackground(null);
            ImageView imageView4 = this.f13217q;
            l.c(imageView4);
            imageView4.setImageBitmap(w32.b);
            if (z4) {
                ImageView imageView5 = this.f13217q;
                l.c(imageView5);
                imageView5.setAlpha(0.3f);
                ImageView imageView6 = this.f13217q;
                l.c(imageView6);
                imageView6.setScaleX(1.3f);
                ImageView imageView7 = this.f13217q;
                l.c(imageView7);
                imageView7.setScaleY(1.3f);
                ImageView imageView8 = this.f13217q;
                l.c(imageView8);
                ViewCompat.animate(imageView8).alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setListener(new ViewPropertyAnimatorListenerAdapter() { // from class: com.android.camera.features.mode.street.ui.FragmentEquipStreetNew$updateThumbnail$1
                    @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
                    public final void onAnimationCancel(View view) {
                        l.f(view, "view");
                        super.onAnimationCancel(view);
                        FragmentEquipStreetNew fragmentEquipStreetNew = this.f13245a;
                        ImageView imageView9 = fragmentEquipStreetNew.f13217q;
                        l.c(imageView9);
                        imageView9.setAlpha(1.0f);
                        ImageView imageView10 = fragmentEquipStreetNew.f13217q;
                        l.c(imageView10);
                        imageView10.setScaleX(1.0f);
                        ImageView imageView11 = fragmentEquipStreetNew.f13217q;
                        l.c(imageView11);
                        imageView11.setScaleY(1.0f);
                    }
                }).setDuration(80L).start();
            }
        }
    }

    @Override // com.android.camera.features.mode.street.ui.BaseFragmentEquipStreet
    public final void rf(boolean z4) {
        ImageView imageView = this.f13219s;
        l.c(imageView);
        imageView.setVisibility(4);
    }

    @Override // V3.H
    public final void s2() {
        if (h.K() == P0.d.f6479w) {
            ImageView imageView = this.f13243Z;
            if (imageView != null) {
                imageView.setColorFilter(getResources().getColor(R.color.white, null));
                return;
            }
            return;
        }
        ImageView imageView2 = this.f13243Z;
        if (imageView2 != null) {
            imageView2.setColorFilter(o.x());
        }
    }
}
