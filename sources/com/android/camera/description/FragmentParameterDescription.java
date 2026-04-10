package com.android.camera.description;

import A3.H2;
import F3.f;
import P5.C0996g;
import P5.C0998h;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.appcompat.content.res.AppCompatResources;
import b0.D0;
import com.android.camera.R;
import com.android.camera.data.data.d;
import com.android.camera.data.data.j;
import f0.C2308j;
import java.util.ArrayList;
import java.util.Arrays;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public class FragmentParameterDescription extends BaseDescriptionFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList f12862f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ArrayList f12863g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList f12864h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ArrayList f12865i;

    public static void Ma(ArrayList arrayList, ArrayList arrayList2, d dVar) {
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(dVar);
        arrayList.add(arrayList3);
        arrayList2.add(0);
    }

    public final d hb() {
        String str = getString(R.string.fta) + "\n" + getString(R.string.ftb) + "\n" + getString(R.string.ftc);
        d dVar = new d();
        dVar.f12793c = -1;
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12794f = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12799k = -1;
        dVar.f12814z = 0;
        dVar.f12804p = str;
        dVar.f12793c = R.drawable.ic_parameter_metering_mode;
        dVar.f12799k = R.string.g67;
        return dVar;
    }

    @Override // com.android.camera.description.BaseDescriptionFragment
    public final void initView(View view) {
        int i10;
        super.initView(view);
        this.f12847a = "parameter_user_guide";
        CustomDividerItemDecoration customDividerItemDecoration = new CustomDividerItemDecoration(requireContext());
        Drawable drawable = AppCompatResources.getDrawable(requireContext(), R.drawable.description_pro_parameter_item_divider);
        if (drawable != null) {
            customDividerItemDecoration.setDrawable(drawable);
        }
        this.b.addItemDecoration(customDividerItemDecoration);
        if (getContext() != null && (((i10 = this.f12848c) != 167 || this.f12862f == null || this.f12864h == null) && ((i10 != 180 && i10 != 164) || this.f12863g == null || this.f12865i == null))) {
            C0996g c0996gY = f.T().Y();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            if (((D0) Z.a.a().v(D0.class)).f11192h) {
                d dVar = new d();
                dVar.f12793c = -1;
                dVar.d = -1;
                dVar.e = -1;
                dVar.f12794f = -1;
                dVar.f12797i = -1;
                dVar.f12798j = -1;
                dVar.f12814z = 0;
                dVar.f12804p = null;
                dVar.f12799k = R.string.fki;
                d dVar2 = new d();
                dVar2.d = -1;
                dVar2.e = -1;
                dVar2.f12794f = -1;
                dVar2.f12797i = -1;
                dVar2.f12798j = -1;
                dVar2.f12814z = 0;
                dVar2.f12804p = null;
                dVar2.f12793c = R.drawable.ic_parameter_exposure_mode_m;
                dVar2.f12799k = R.string.fkg;
                d dVar3 = new d();
                dVar3.d = -1;
                dVar3.e = -1;
                dVar3.f12794f = -1;
                dVar3.f12797i = -1;
                dVar3.f12798j = -1;
                dVar3.f12814z = 0;
                dVar3.f12804p = null;
                dVar3.f12793c = R.drawable.ic_parameter_exposure_mode_a;
                dVar3.f12799k = R.string.fkf;
                d dVar4 = new d();
                dVar4.d = -1;
                dVar4.e = -1;
                dVar4.f12794f = -1;
                dVar4.f12797i = -1;
                dVar4.f12798j = -1;
                dVar4.f12814z = 0;
                dVar4.f12804p = null;
                dVar4.f12793c = R.drawable.ic_parameter_exposure_mode_s;
                dVar4.f12799k = R.string.fkh;
                arrayList.add(Arrays.asList(dVar, dVar2, dVar3, dVar4));
                arrayList2.add(1);
            }
            int i11 = this.f12848c;
            if (i11 == 167) {
                Ma(arrayList, arrayList2, hb());
                if (C3593b.C0436b.f29857a.e.N3()) {
                    if (C0998h.H1(c0996gY)) {
                        boolean zI1 = C0998h.I1(f.T().Y());
                        d[] dVarArr = new d[zI1 ? 5 : 4];
                        d dVar5 = new d();
                        dVar5.f12793c = -1;
                        dVar5.d = -1;
                        dVar5.e = -1;
                        dVar5.f12794f = -1;
                        dVar5.f12797i = -1;
                        dVar5.f12798j = -1;
                        dVar5.f12814z = 0;
                        dVar5.f12804p = null;
                        dVar5.f12799k = R.string.fs9;
                        dVarArr[0] = dVar5;
                        d dVar6 = new d();
                        dVar6.d = -1;
                        dVar6.e = -1;
                        dVar6.f12794f = -1;
                        dVar6.f12797i = -1;
                        dVar6.f12798j = -1;
                        dVar6.f12814z = 0;
                        dVar6.f12804p = null;
                        dVar6.f12793c = R.drawable.ic_parameter_photography_style_contrast_ratio;
                        dVar6.f12799k = R.string.g3e;
                        dVarArr[1] = dVar6;
                        d dVar7 = new d();
                        dVar7.d = -1;
                        dVar7.e = -1;
                        dVar7.f12794f = -1;
                        dVar7.f12797i = -1;
                        dVar7.f12798j = -1;
                        dVar7.f12814z = 0;
                        dVar7.f12804p = null;
                        dVar7.f12793c = R.drawable.ic_parameter_photography_style_hue;
                        dVar7.f12799k = R.string.g3f;
                        dVarArr[2] = dVar7;
                        if (zI1) {
                            d dVar8 = new d();
                            dVar8.d = -1;
                            dVar8.e = -1;
                            dVar8.f12794f = -1;
                            dVar8.f12797i = -1;
                            dVar8.f12798j = -1;
                            dVar8.f12814z = 0;
                            dVar8.f12804p = null;
                            dVar8.f12793c = R.drawable.ic_parameter_photography_style_saturation;
                            dVar8.f12799k = R.string.g3h;
                            dVarArr[3] = dVar8;
                        }
                        char c6 = zI1 ? (char) 4 : (char) 3;
                        d dVar9 = new d();
                        dVar9.d = -1;
                        dVar9.e = -1;
                        dVar9.f12794f = -1;
                        dVar9.f12797i = -1;
                        dVar9.f12798j = -1;
                        dVar9.f12814z = 0;
                        dVar9.f12804p = null;
                        dVar9.f12793c = R.drawable.ic_parameter_photography_style_sharpness;
                        dVar9.f12799k = R.string.g3i;
                        dVarArr[c6] = dVar9;
                        arrayList.add(Arrays.asList(dVarArr));
                        arrayList2.add(1);
                    } else {
                        String string = getString(R.string.g3g);
                        d dVar10 = new d();
                        dVar10.d = -1;
                        dVar10.e = -1;
                        dVar10.f12794f = -1;
                        dVar10.f12797i = -1;
                        dVar10.f12798j = -1;
                        dVar10.f12814z = 0;
                        dVar10.f12804p = string;
                        dVar10.f12793c = R.drawable.ic_parameter_manual_picturestyle;
                        dVar10.f12799k = R.string.fs8;
                        Ma(arrayList, arrayList2, dVar10);
                    }
                }
                if (C0998h.C2(c0996gY)) {
                    String string2 = C0998h.W2(c0996gY) ? getContext().getString(R.string.g3m, 16, 14, getContext().getString(R.string.ga6)) : getContext().getString(R.string.g3k, getContext().getString(R.string.ga6));
                    d dVar11 = new d();
                    dVar11.d = -1;
                    dVar11.e = -1;
                    dVar11.f12794f = -1;
                    dVar11.f12797i = -1;
                    dVar11.f12798j = -1;
                    dVar11.f12814z = 0;
                    dVar11.f12804p = string2;
                    dVar11.f12793c = R.drawable.ic_parameter_picture_format;
                    dVar11.f12799k = R.string.g3l;
                    Ma(arrayList, arrayList2, dVar11);
                }
            } else if (i11 == 180) {
                C3593b.C0436b.f29857a.c0();
                Ma(arrayList, arrayList2, hb());
                if (!j.V()) {
                    String string3 = getContext().getString(R.string.g3r);
                    d dVar12 = new d();
                    dVar12.d = -1;
                    dVar12.e = -1;
                    dVar12.f12794f = -1;
                    dVar12.f12797i = -1;
                    dVar12.f12798j = -1;
                    dVar12.f12814z = 0;
                    dVar12.f12804p = string3;
                    dVar12.f12793c = R.drawable.ic_parameter_slider_cv;
                    dVar12.f12799k = R.string.g3s;
                    Ma(arrayList, arrayList2, dVar12);
                }
                if (C0998h.w3(c0996gY)) {
                    StringBuilder sbI = H2.i(getContext().getString(R.string.g3b), "\n");
                    sbI.append(getContext().getString(R.string.g3d));
                    String string4 = sbI.toString();
                    d dVar13 = new d();
                    dVar13.d = -1;
                    dVar13.e = -1;
                    dVar13.f12794f = -1;
                    dVar13.f12797i = -1;
                    dVar13.f12798j = -1;
                    dVar13.f12814z = 0;
                    dVar13.f12804p = string4;
                    dVar13.f12793c = R.drawable.ic_parameter_log_cv;
                    dVar13.f12799k = R.string.g3c;
                    Ma(arrayList, arrayList2, dVar13);
                }
            }
            String string5 = getContext().getString(R.string.g30);
            d dVar14 = new d();
            dVar14.d = -1;
            dVar14.e = -1;
            dVar14.f12794f = -1;
            dVar14.f12797i = -1;
            dVar14.f12798j = -1;
            dVar14.f12814z = 0;
            dVar14.f12804p = string5;
            dVar14.f12793c = R.drawable.ic_parameter_ef_split_cv;
            dVar14.f12799k = R.string.g31;
            Ma(arrayList, arrayList2, dVar14);
            String string6 = getContext().getString(R.string.g3p);
            d dVar15 = new d();
            dVar15.d = -1;
            dVar15.e = -1;
            dVar15.f12794f = -1;
            dVar15.f12797i = -1;
            dVar15.f12798j = -1;
            dVar15.f12814z = 0;
            dVar15.f12804p = string6;
            dVar15.f12793c = R.drawable.ic_parameter_wb_cv;
            dVar15.f12799k = R.string.g3q;
            Ma(arrayList, arrayList2, dVar15);
            String string7 = getContext().getString(R.string.g36);
            d dVar16 = new d();
            dVar16.d = -1;
            dVar16.e = -1;
            dVar16.f12794f = -1;
            dVar16.f12797i = -1;
            dVar16.f12798j = -1;
            dVar16.f12814z = 0;
            dVar16.f12804p = string7;
            dVar16.f12793c = R.drawable.ic_parameter_focus_cv;
            dVar16.f12799k = R.string.g37;
            Ma(arrayList, arrayList2, dVar16);
            String string8 = getContext().getString(R.string.g32);
            d dVar17 = new d();
            dVar17.d = -1;
            dVar17.e = -1;
            dVar17.f12794f = -1;
            dVar17.f12797i = -1;
            dVar17.f12798j = -1;
            dVar17.f12814z = 0;
            dVar17.f12804p = string8;
            dVar17.f12793c = R.drawable.ic_parameter_et_cv;
            dVar17.f12799k = R.string.g33;
            Ma(arrayList, arrayList2, dVar17);
            if (((C2308j) Z.a.i().v(C2308j.class)).f21857d0) {
                String string9 = getContext().getString(R.string.g2w);
                d dVar18 = new d();
                dVar18.d = -1;
                dVar18.e = -1;
                dVar18.f12794f = -1;
                dVar18.f12797i = -1;
                dVar18.f12798j = -1;
                dVar18.f12814z = 0;
                dVar18.f12804p = string9;
                dVar18.f12793c = R.drawable.ic_parameter_aperture_mm;
                dVar18.f12799k = R.string.g2x;
                Ma(arrayList, arrayList2, dVar18);
            }
            String string10 = getContext().getString(R.string.g34);
            d dVar19 = new d();
            dVar19.d = -1;
            dVar19.e = -1;
            dVar19.f12794f = -1;
            dVar19.f12797i = -1;
            dVar19.f12798j = -1;
            dVar19.f12814z = 0;
            dVar19.f12804p = string10;
            dVar19.f12793c = R.drawable.ic_parameter_ev_cv;
            dVar19.f12799k = R.string.g35;
            Ma(arrayList, arrayList2, dVar19);
            String string11 = getContext().getString(R.string.g39);
            d dVar20 = new d();
            dVar20.d = -1;
            dVar20.e = -1;
            dVar20.f12794f = -1;
            dVar20.f12797i = -1;
            dVar20.f12798j = -1;
            dVar20.f12814z = 0;
            dVar20.f12804p = string11;
            dVar20.f12793c = R.drawable.ic_parameter_iso_cv;
            dVar20.f12799k = R.string.g3_;
            Ma(arrayList, arrayList2, dVar20);
            if (this.f12848c == 180) {
                C3593b c3593b = C3593b.C0436b.f29857a;
                c3593b.e.getClass();
                if (c3593b.e.A1()) {
                    String string12 = getContext().getString(R.string.g3j);
                    d dVar21 = new d();
                    dVar21.d = -1;
                    dVar21.e = -1;
                    dVar21.f12794f = -1;
                    dVar21.f12797i = -1;
                    dVar21.f12798j = -1;
                    dVar21.f12814z = 0;
                    dVar21.f12804p = string12;
                    dVar21.f12793c = R.drawable.ic_parameter_multi_device_interconnection;
                    dVar21.f12799k = R.string.fe5;
                    Ma(arrayList, arrayList2, dVar21);
                }
            }
            int i12 = this.f12848c;
            if (i12 == 167) {
                this.f12862f = arrayList;
                this.f12864h = arrayList2;
            } else if (i12 == 180) {
                this.f12863g = arrayList;
                this.f12865i = arrayList2;
            }
        }
        this.b.setAdapter(this.f12848c == 167 ? new ParameterDescriptionAdapter(this.f12862f, this.f12864h) : new ParameterDescriptionAdapter(this.f12863g, this.f12865i));
    }
}
