package com.android.camera.features.mode.street.ui;

import A.A;
import A.B;
import A.C0534a2;
import A.C0558f1;
import A.C0563g1;
import A.P0;
import A3.H0;
import C3.C;
import H4.c;
import Ib.g;
import M.i;
import V3.InterfaceC1065d0;
import V3.e1;
import V3.j1;
import android.annotation.SuppressLint;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import b0.C1289b0;
import cc.C1439d;
import com.android.camera.R;
import com.android.camera.data.data.d;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import f0.d0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import miuix.animation.ITouchStyle;
import miuix.animation.listener.TransitionListener;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentEquipStreet extends BaseFragmentEquipStreet {

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public TextView f13236W;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public TextView f13237Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public TextView f13238Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public LinearLayout f13239a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public TextView f13240b0;

    public class a extends TransitionListener {
        @Override // miuix.animation.listener.TransitionListener
        public final void onBegin(Object obj) {
            if (obj != null && (obj instanceof ITouchStyle.TouchType) && obj == ITouchStyle.TouchType.DOWN) {
                C1439d.f().k();
            }
        }
    }

    @Override // V3.H
    public final void Xg() {
        boolean zIsSwitchOn = ((C1289b0) Z.a.a().v(C1289b0.class)).isSwitchOn(229);
        TextView textView = this.f13236W;
        if (textView != null) {
            textView.setText(zIsSwitchOn ? R.string.gec : R.string.gee);
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 180;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.eai;
    }

    @Override // com.android.camera.features.mode.street.ui.BaseFragmentEquipStreet, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentEquipStreet";
    }

    @Override // com.android.camera.features.mode.street.ui.BaseFragmentEquipStreet, com.android.camera.features.mode.street.ui.BaseFragmentStreetZoomRing, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.f13236W = (TextView) view.findViewById(R.id.equip_street_top_focus);
        this.f13237Y = (TextView) view.findViewById(R.id.equip_street_top_ev);
        this.f13236W.setOnClickListener(this);
        this.f13237Y.setOnClickListener(this);
        this.f13238Z = (TextView) view.findViewById(R.id.equip_street_bottom_filter);
        this.f13239a0 = (LinearLayout) view.findViewById(R.id.equip_street_bottom_cvtype);
        TextView textView = (TextView) view.findViewById(R.id.equip_street_cvtype_value);
        this.f13240b0 = textView;
        textView.setText(this.f13218r.getComponentValue(this.mCurrentMode) == SessionDescription.SUPPORTED_SDP_VERSION ? R.string.fis : R.string.fir);
        this.f13238Z.setOnClickListener(this);
        this.f13239a0.setOnClickListener(this);
        i.k(new a(), this.f13236W, this.f13237Y, this.f13238Z, this.f13239a0);
        Xg();
        provideAnimateElement(this.mCurrentMode, null, 2);
    }

    @Override // V3.H
    public final void k9() {
    }

    @Override // com.android.camera.features.mode.street.ui.BaseFragmentEquipStreet, com.android.camera.features.mode.street.ui.BaseFragmentStreetZoomRing, android.view.View.OnClickListener
    @SuppressLint({"NonConstantResourceId"})
    public final void onClick(View view) {
        super.onClick(view);
        if (isEnableClick()) {
            switch (view.getId()) {
                case R.id.equip_street_bottom_cvtype /* 2131428032 */:
                    e1 e1VarA = e1.a();
                    if (e1VarA != null) {
                        e1VarA.onCvClick(view);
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
                    this.f13240b0.setText(this.f13218r.getComponentValue(this.mCurrentMode) == SessionDescription.SUPPORTED_SDP_VERSION ? R.string.fis : R.string.fir);
                    break;
                case R.id.equip_street_bottom_filter /* 2131428034 */:
                    j1.impl().filter(new C(3)).ifPresent(new A.C(23));
                    if (!((Boolean) InterfaceC1065d0.impl().map(new H0(6)).orElse(Boolean.FALSE)).booleanValue()) {
                        d0 d0Var = (d0) Z.a.i().v(d0.class);
                        if (d0Var.P()) {
                            List<d> listFilterShineForBeauty = MiThemeCompat.getImpl().getOperationNewTopMenu().filterShineForBeauty(d0Var.k(), false);
                            String str = d0Var.b.get(4);
                            String strB = d0Var.B(4);
                            Iterator<d> it = listFilterShineForBeauty.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (it.next().f12804p.equals(strB)) {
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
                                    if (((d) it2.next()).f12804p.equals(strB2)) {
                                        str2 = strB2;
                                    }
                                }
                            }
                            d0Var.M(arrayListF, 5, str2);
                        }
                        InterfaceC1065d0.impl().ifPresent(new C0558f1(24));
                    } else {
                        InterfaceC1065d0.impl().ifPresent(new C0534a2(23));
                    }
                    break;
                case R.id.equip_street_top_ev /* 2131428041 */:
                    j1.impl().filter(new C(3)).ifPresent(new A(28));
                    InterfaceC1065d0.impl().ifPresent(new B(26));
                    break;
                case R.id.equip_street_top_focus /* 2131428042 */:
                    j1.impl().filter(new C(3)).ifPresent(new C0563g1(22));
                    InterfaceC1065d0.impl().ifPresent(new P0(23));
                    break;
            }
        }
    }

    @Override // V3.H
    public final void s2() {
    }
}
