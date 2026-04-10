package b0;

import L0.C0923o;
import L0.C0927t;
import P5.C0996g;
import Xb.C1113c;
import android.util.Range;
import androidx.annotation.StringRes;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.camera.basic.Global;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public final class F0 extends com.android.camera.data.data.c implements com.android.camera.data.data.r<Integer, Integer>, com.android.camera.data.data.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f11208a;
    public com.android.camera.data.data.d[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.android.camera.data.data.d[] f11209c;
    public int d;
    public boolean e;

    public static boolean g(int i10) {
        return !((V) Z.a.a().v(V.class)).g(i10);
    }

    @Override // com.android.camera.data.data.r
    public final boolean a() {
        return this.e;
    }

    @Override // com.android.camera.data.data.r
    public final String b(int i10) {
        return String.valueOf(this.e ? this.d : Integer.parseInt(getComponentValue(i10)));
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x080c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x084d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0873  */
    @Override // com.android.camera.data.data.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(com.android.camera.data.data.t tVar) {
        int i10;
        String str;
        String str2;
        String str3;
        F0 f02;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        com.android.camera.data.data.d[] dVarArr;
        F0 f03;
        Range<Integer> rangeX;
        int i11;
        com.android.camera.data.data.t tVar2 = tVar;
        int i12 = tVar2.f12821a;
        C0996g c0996g = tVar2.f12822c;
        if (isSupportMode(i12)) {
            this.f11208a = !g(i12);
            ArrayList arrayList = new ArrayList();
            if (i12 == 180) {
                i10 = i12;
                str = SessionDescription.SUPPORTED_SDP_VERSION;
                str2 = "1000";
                str3 = "500";
                f02 = this;
                str4 = "1600";
                str5 = "640";
                str6 = "320";
                str7 = "3200";
                str8 = "2000";
                str9 = "2500";
                str10 = "1250";
            } else if (i12 == 164) {
                i10 = i12;
                str = SessionDescription.SUPPORTED_SDP_VERSION;
                str2 = "1000";
                str3 = "500";
                f02 = this;
                str4 = "1600";
                str5 = "640";
                str6 = "320";
                str10 = "1250";
                str8 = "2000";
                str9 = "2500";
                str7 = "3200";
            } else {
                dVarArr = this.b;
                if (dVarArr != null) {
                    i10 = i12;
                    str = SessionDescription.SUPPORTED_SDP_VERSION;
                    f02 = this;
                } else {
                    boolean z4 = C3593b.f29847h;
                    C3593b c3593b = C3593b.C0436b.f29857a;
                    if (c3593b.E1() || c3593b.e.E6()) {
                        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
                        i10 = i12;
                        dVar.f12793c = -1;
                        dVar.d = -1;
                        dVar.e = -1;
                        dVar.f12794f = -1;
                        dVar.f12797i = -1;
                        dVar.f12798j = -1;
                        dVar.f12814z = 0;
                        dVar.f12804p = SessionDescription.SUPPORTED_SDP_VERSION;
                        dVar.f12799k = O9.f.pref_camera_iso_entry_auto_abbr;
                        com.android.camera.data.data.d dVar2 = new com.android.camera.data.data.d();
                        str = SessionDescription.SUPPORTED_SDP_VERSION;
                        dVar2.f12793c = -1;
                        dVar2.d = -1;
                        dVar2.e = -1;
                        dVar2.f12794f = -1;
                        dVar2.f12797i = -1;
                        dVar2.f12798j = -1;
                        dVar2.f12814z = 0;
                        dVar2.f12804p = "50";
                        dVar2.f12799k = O9.f.pref_camera_iso_entry_iso50;
                        com.android.camera.data.data.d dVar3 = new com.android.camera.data.data.d();
                        dVar3.f12793c = -1;
                        dVar3.d = -1;
                        dVar3.e = -1;
                        dVar3.f12794f = -1;
                        dVar3.f12797i = -1;
                        dVar3.f12798j = -1;
                        dVar3.f12814z = 0;
                        dVar3.f12804p = "64";
                        dVar3.f12799k = O9.f.pref_camera_iso_entry_iso64;
                        com.android.camera.data.data.d dVar4 = new com.android.camera.data.data.d();
                        dVar4.f12793c = -1;
                        dVar4.d = -1;
                        dVar4.e = -1;
                        dVar4.f12794f = -1;
                        dVar4.f12797i = -1;
                        dVar4.f12798j = -1;
                        dVar4.f12814z = 0;
                        dVar4.f12804p = "80";
                        dVar4.f12799k = O9.f.pref_camera_iso_entry_iso80;
                        com.android.camera.data.data.d dVar5 = new com.android.camera.data.data.d();
                        dVar5.f12793c = -1;
                        dVar5.d = -1;
                        dVar5.e = -1;
                        dVar5.f12794f = -1;
                        dVar5.f12797i = -1;
                        dVar5.f12798j = -1;
                        dVar5.f12814z = 0;
                        dVar5.f12804p = "100";
                        dVar5.f12799k = O9.f.pref_camera_iso_entry_iso100;
                        com.android.camera.data.data.d dVar6 = new com.android.camera.data.data.d();
                        dVar6.f12793c = -1;
                        dVar6.d = -1;
                        dVar6.e = -1;
                        dVar6.f12794f = -1;
                        dVar6.f12797i = -1;
                        dVar6.f12798j = -1;
                        dVar6.f12814z = 0;
                        dVar6.f12804p = "125";
                        dVar6.f12799k = O9.f.pref_camera_iso_entry_iso125;
                        com.android.camera.data.data.d dVar7 = new com.android.camera.data.data.d();
                        dVar7.f12793c = -1;
                        dVar7.d = -1;
                        dVar7.e = -1;
                        dVar7.f12794f = -1;
                        dVar7.f12797i = -1;
                        dVar7.f12798j = -1;
                        dVar7.f12814z = 0;
                        dVar7.f12804p = "160";
                        dVar7.f12799k = O9.f.pref_camera_iso_entry_iso160;
                        com.android.camera.data.data.d dVar8 = new com.android.camera.data.data.d();
                        dVar8.f12793c = -1;
                        dVar8.d = -1;
                        dVar8.e = -1;
                        dVar8.f12794f = -1;
                        dVar8.f12797i = -1;
                        dVar8.f12798j = -1;
                        dVar8.f12814z = 0;
                        dVar8.f12804p = "200";
                        dVar8.f12799k = O9.f.pref_camera_iso_entry_iso200;
                        com.android.camera.data.data.d dVar9 = new com.android.camera.data.data.d();
                        dVar9.f12793c = -1;
                        dVar9.d = -1;
                        dVar9.e = -1;
                        dVar9.f12794f = -1;
                        dVar9.f12797i = -1;
                        dVar9.f12798j = -1;
                        dVar9.f12814z = 0;
                        dVar9.f12804p = "250";
                        dVar9.f12799k = O9.f.pref_camera_iso_entry_iso250;
                        com.android.camera.data.data.d dVar10 = new com.android.camera.data.data.d();
                        dVar10.f12793c = -1;
                        dVar10.d = -1;
                        dVar10.e = -1;
                        dVar10.f12794f = -1;
                        dVar10.f12797i = -1;
                        dVar10.f12798j = -1;
                        dVar10.f12814z = 0;
                        dVar10.f12804p = "320";
                        dVar10.f12799k = O9.f.pref_camera_iso_entry_iso320;
                        com.android.camera.data.data.d dVar11 = new com.android.camera.data.data.d();
                        dVar11.f12793c = -1;
                        dVar11.d = -1;
                        dVar11.e = -1;
                        dVar11.f12794f = -1;
                        dVar11.f12797i = -1;
                        dVar11.f12798j = -1;
                        dVar11.f12814z = 0;
                        dVar11.f12804p = "400";
                        dVar11.f12799k = O9.f.pref_camera_iso_entry_iso400;
                        com.android.camera.data.data.d dVar12 = new com.android.camera.data.data.d();
                        dVar12.f12793c = -1;
                        dVar12.d = -1;
                        dVar12.e = -1;
                        dVar12.f12794f = -1;
                        dVar12.f12797i = -1;
                        dVar12.f12798j = -1;
                        dVar12.f12814z = 0;
                        dVar12.f12804p = "500";
                        dVar12.f12799k = O9.f.pref_camera_iso_entry_iso500;
                        com.android.camera.data.data.d dVar13 = new com.android.camera.data.data.d();
                        dVar13.f12793c = -1;
                        dVar13.d = -1;
                        dVar13.e = -1;
                        dVar13.f12794f = -1;
                        dVar13.f12797i = -1;
                        dVar13.f12798j = -1;
                        dVar13.f12814z = 0;
                        dVar13.f12804p = "640";
                        dVar13.f12799k = O9.f.pref_camera_iso_entry_iso640;
                        com.android.camera.data.data.d dVar14 = new com.android.camera.data.data.d();
                        dVar14.f12793c = -1;
                        dVar14.d = -1;
                        dVar14.e = -1;
                        dVar14.f12794f = -1;
                        dVar14.f12797i = -1;
                        dVar14.f12798j = -1;
                        dVar14.f12814z = 0;
                        dVar14.f12804p = "800";
                        dVar14.f12799k = O9.f.pref_camera_iso_entry_iso800;
                        com.android.camera.data.data.d dVar15 = new com.android.camera.data.data.d();
                        dVar15.f12793c = -1;
                        dVar15.d = -1;
                        dVar15.e = -1;
                        dVar15.f12794f = -1;
                        dVar15.f12797i = -1;
                        dVar15.f12798j = -1;
                        dVar15.f12814z = 0;
                        dVar15.f12804p = "1000";
                        dVar15.f12799k = O9.f.pref_camera_iso_entry_iso1000;
                        com.android.camera.data.data.d dVar16 = new com.android.camera.data.data.d();
                        dVar16.f12793c = -1;
                        dVar16.d = -1;
                        dVar16.e = -1;
                        dVar16.f12794f = -1;
                        dVar16.f12797i = -1;
                        dVar16.f12798j = -1;
                        dVar16.f12814z = 0;
                        dVar16.f12804p = "1250";
                        dVar16.f12799k = O9.f.pref_camera_iso_entry_iso1250;
                        com.android.camera.data.data.d dVar17 = new com.android.camera.data.data.d();
                        dVar17.f12793c = -1;
                        dVar17.d = -1;
                        dVar17.e = -1;
                        dVar17.f12794f = -1;
                        dVar17.f12797i = -1;
                        dVar17.f12798j = -1;
                        dVar17.f12814z = 0;
                        dVar17.f12804p = "1600";
                        dVar17.f12799k = O9.f.pref_camera_iso_entry_iso1600;
                        com.android.camera.data.data.d dVar18 = new com.android.camera.data.data.d();
                        dVar18.f12793c = -1;
                        dVar18.d = -1;
                        dVar18.e = -1;
                        dVar18.f12794f = -1;
                        dVar18.f12797i = -1;
                        dVar18.f12798j = -1;
                        dVar18.f12814z = 0;
                        dVar18.f12804p = "2000";
                        dVar18.f12799k = O9.f.pref_camera_iso_entry_iso2000;
                        com.android.camera.data.data.d dVar19 = new com.android.camera.data.data.d();
                        dVar19.f12793c = -1;
                        dVar19.d = -1;
                        dVar19.e = -1;
                        dVar19.f12794f = -1;
                        dVar19.f12797i = -1;
                        dVar19.f12798j = -1;
                        dVar19.f12814z = 0;
                        dVar19.f12804p = "2500";
                        dVar19.f12799k = O9.f.pref_camera_iso_entry_iso2500;
                        com.android.camera.data.data.d dVar20 = new com.android.camera.data.data.d();
                        dVar20.f12793c = -1;
                        dVar20.d = -1;
                        dVar20.e = -1;
                        dVar20.f12794f = -1;
                        dVar20.f12797i = -1;
                        dVar20.f12798j = -1;
                        dVar20.f12814z = 0;
                        dVar20.f12804p = "3200";
                        dVar20.f12799k = O9.f.pref_camera_iso_entry_iso3200;
                        com.android.camera.data.data.d dVar21 = new com.android.camera.data.data.d();
                        dVar21.f12793c = -1;
                        dVar21.d = -1;
                        dVar21.e = -1;
                        dVar21.f12794f = -1;
                        dVar21.f12797i = -1;
                        dVar21.f12798j = -1;
                        dVar21.f12814z = 0;
                        dVar21.f12804p = "4000";
                        dVar21.f12799k = O9.f.pref_camera_iso_entry_iso4000;
                        com.android.camera.data.data.d dVar22 = new com.android.camera.data.data.d();
                        dVar22.f12793c = -1;
                        dVar22.d = -1;
                        dVar22.e = -1;
                        dVar22.f12794f = -1;
                        dVar22.f12797i = -1;
                        dVar22.f12798j = -1;
                        dVar22.f12814z = 0;
                        dVar22.f12804p = "5000";
                        dVar22.f12799k = O9.f.pref_camera_iso_entry_iso5000;
                        com.android.camera.data.data.d dVar23 = new com.android.camera.data.data.d();
                        dVar23.f12793c = -1;
                        dVar23.d = -1;
                        dVar23.e = -1;
                        dVar23.f12794f = -1;
                        dVar23.f12797i = -1;
                        dVar23.f12798j = -1;
                        dVar23.f12814z = 0;
                        dVar23.f12804p = "6400";
                        dVar23.f12799k = O9.f.pref_camera_iso_entry_iso6400;
                        com.android.camera.data.data.d dVar24 = new com.android.camera.data.data.d();
                        dVar24.f12793c = -1;
                        dVar24.d = -1;
                        dVar24.e = -1;
                        dVar24.f12794f = -1;
                        dVar24.f12797i = -1;
                        dVar24.f12798j = -1;
                        dVar24.f12814z = 0;
                        dVar24.f12804p = "12800";
                        dVar24.f12799k = O9.f.pref_camera_iso_entry_iso12800;
                        com.android.camera.data.data.d dVar25 = new com.android.camera.data.data.d();
                        dVar25.f12793c = -1;
                        dVar25.d = -1;
                        dVar25.e = -1;
                        dVar25.f12794f = -1;
                        dVar25.f12797i = -1;
                        dVar25.f12798j = -1;
                        dVar25.f12814z = 0;
                        dVar25.f12804p = "25000";
                        dVar25.f12799k = O9.f.pref_camera_iso_entry_iso25000;
                        com.android.camera.data.data.d dVar26 = new com.android.camera.data.data.d();
                        dVar26.f12793c = -1;
                        dVar26.d = -1;
                        dVar26.e = -1;
                        dVar26.f12794f = -1;
                        dVar26.f12797i = -1;
                        dVar26.f12798j = -1;
                        dVar26.f12814z = 0;
                        dVar26.f12804p = "50000";
                        dVar26.f12799k = O9.f.pref_camera_iso_entry_iso50000;
                        com.android.camera.data.data.d[] dVarArr2 = {dVar, dVar2, dVar3, dVar4, dVar5, dVar6, dVar7, dVar8, dVar9, dVar10, dVar11, dVar12, dVar13, dVar14, dVar15, dVar16, dVar17, dVar18, dVar19, dVar20, dVar21, dVar22, dVar23, dVar24, dVar25, dVar26};
                        f02 = this;
                        f02.b = dVarArr2;
                    } else {
                        com.android.camera.data.data.d dVar27 = new com.android.camera.data.data.d();
                        dVar27.f12793c = -1;
                        dVar27.d = -1;
                        dVar27.e = -1;
                        dVar27.f12794f = -1;
                        dVar27.f12797i = -1;
                        dVar27.f12798j = -1;
                        dVar27.f12814z = 0;
                        dVar27.f12804p = SessionDescription.SUPPORTED_SDP_VERSION;
                        dVar27.f12799k = O9.f.pref_camera_iso_entry_auto_abbr;
                        com.android.camera.data.data.d dVar28 = new com.android.camera.data.data.d();
                        dVar28.f12793c = -1;
                        dVar28.d = -1;
                        dVar28.e = -1;
                        dVar28.f12794f = -1;
                        dVar28.f12797i = -1;
                        dVar28.f12798j = -1;
                        dVar28.f12814z = 0;
                        dVar28.f12804p = "100";
                        dVar28.f12799k = O9.f.pref_camera_iso_entry_iso100;
                        com.android.camera.data.data.d dVar29 = new com.android.camera.data.data.d();
                        dVar29.f12793c = -1;
                        dVar29.d = -1;
                        dVar29.e = -1;
                        dVar29.f12794f = -1;
                        dVar29.f12797i = -1;
                        dVar29.f12798j = -1;
                        dVar29.f12814z = 0;
                        dVar29.f12804p = "200";
                        dVar29.f12799k = O9.f.pref_camera_iso_entry_iso200;
                        com.android.camera.data.data.d dVar30 = new com.android.camera.data.data.d();
                        dVar30.f12793c = -1;
                        dVar30.d = -1;
                        dVar30.e = -1;
                        dVar30.f12794f = -1;
                        dVar30.f12797i = -1;
                        dVar30.f12798j = -1;
                        dVar30.f12814z = 0;
                        dVar30.f12804p = "400";
                        dVar30.f12799k = O9.f.pref_camera_iso_entry_iso400;
                        com.android.camera.data.data.d dVar31 = new com.android.camera.data.data.d();
                        dVar31.f12793c = -1;
                        dVar31.d = -1;
                        dVar31.e = -1;
                        dVar31.f12794f = -1;
                        dVar31.f12797i = -1;
                        dVar31.f12798j = -1;
                        dVar31.f12814z = 0;
                        dVar31.f12804p = "800";
                        dVar31.f12799k = O9.f.pref_camera_iso_entry_iso800;
                        com.android.camera.data.data.d dVar32 = new com.android.camera.data.data.d();
                        dVar32.f12793c = -1;
                        dVar32.d = -1;
                        dVar32.e = -1;
                        dVar32.f12794f = -1;
                        dVar32.f12797i = -1;
                        dVar32.f12798j = -1;
                        dVar32.f12814z = 0;
                        dVar32.f12804p = "1600";
                        dVar32.f12799k = O9.f.pref_camera_iso_entry_iso1600;
                        com.android.camera.data.data.d dVar33 = new com.android.camera.data.data.d();
                        dVar33.f12793c = -1;
                        dVar33.d = -1;
                        dVar33.e = -1;
                        dVar33.f12794f = -1;
                        dVar33.f12797i = -1;
                        dVar33.f12798j = -1;
                        dVar33.f12814z = 0;
                        dVar33.f12804p = "3200";
                        dVar33.f12799k = O9.f.pref_camera_iso_entry_iso3200;
                        this.b = new com.android.camera.data.data.d[]{dVar27, dVar28, dVar29, dVar30, dVar31, dVar32, dVar33};
                        i10 = i12;
                        str = SessionDescription.SUPPORTED_SDP_VERSION;
                        f02 = this;
                    }
                    dVarArr = f02.b;
                }
                f03 = f02;
                arrayList.add(dVarArr[0]);
                rangeX = c0996g.x();
                if (rangeX != null) {
                    int iIntValue = ((Integer) rangeX.getLower()).intValue();
                    int iN = Hg.g.n(((Integer) rangeX.getUpper()).intValue());
                    for (int i13 = 1; i13 < dVarArr.length; i13++) {
                        com.android.camera.data.data.d dVar34 = dVarArr[i13];
                        int i14 = Integer.parseInt(dVar34.f12804p);
                        if (i13 == 0 || (iIntValue <= i14 && i14 <= iN)) {
                            arrayList.add(dVar34);
                        }
                    }
                }
                f03.mItems = Collections.unmodifiableList(arrayList);
                if (f03.mItems.isEmpty()) {
                    i11 = i10;
                } else {
                    i11 = i10;
                    if (!f03.mItems.stream().filter(new C0927t(super.getComponentValue(i11), 3)).findAny().isPresent()) {
                        f03.setComponentValue(i11, str);
                    }
                }
            }
            com.android.camera.data.data.d[] dVarArr3 = f02.f11209c;
            if (dVarArr3 != null) {
                dVarArr = dVarArr3;
                f03 = f02;
                arrayList.add(dVarArr[0]);
                rangeX = c0996g.x();
                if (rangeX != null) {
                }
                f03.mItems = Collections.unmodifiableList(arrayList);
                if (f03.mItems.isEmpty()) {
                }
            } else {
                com.android.camera.data.data.d dVar35 = new com.android.camera.data.data.d();
                dVar35.f12793c = -1;
                dVar35.d = -1;
                dVar35.e = -1;
                dVar35.f12794f = -1;
                dVar35.f12797i = -1;
                dVar35.f12798j = -1;
                dVar35.f12814z = 0;
                dVar35.f12804p = str;
                dVar35.f12799k = O9.f.pref_camera_iso_entry_auto_abbr;
                com.android.camera.data.data.d dVar36 = new com.android.camera.data.data.d();
                dVar36.f12793c = -1;
                dVar36.d = -1;
                dVar36.e = -1;
                dVar36.f12794f = -1;
                dVar36.f12797i = -1;
                dVar36.f12798j = -1;
                dVar36.f12814z = 0;
                dVar36.f12804p = "50";
                dVar36.f12799k = O9.f.pref_camera_iso_entry_iso50;
                com.android.camera.data.data.d dVar37 = new com.android.camera.data.data.d();
                dVar37.f12793c = -1;
                dVar37.d = -1;
                dVar37.e = -1;
                dVar37.f12794f = -1;
                dVar37.f12797i = -1;
                dVar37.f12798j = -1;
                dVar37.f12814z = 0;
                dVar37.f12804p = "64";
                dVar37.f12799k = O9.f.pref_camera_iso_entry_iso64;
                com.android.camera.data.data.d dVar38 = new com.android.camera.data.data.d();
                dVar38.f12793c = -1;
                dVar38.d = -1;
                dVar38.e = -1;
                dVar38.f12794f = -1;
                dVar38.f12797i = -1;
                dVar38.f12798j = -1;
                dVar38.f12814z = 0;
                dVar38.f12804p = "80";
                dVar38.f12799k = O9.f.pref_camera_iso_entry_iso80;
                com.android.camera.data.data.d dVar39 = new com.android.camera.data.data.d();
                dVar39.f12793c = -1;
                dVar39.d = -1;
                dVar39.e = -1;
                dVar39.f12794f = -1;
                dVar39.f12797i = -1;
                dVar39.f12798j = -1;
                dVar39.f12814z = 0;
                dVar39.f12804p = "100";
                dVar39.f12799k = O9.f.pref_camera_iso_entry_iso100;
                com.android.camera.data.data.d dVar40 = new com.android.camera.data.data.d();
                dVar40.f12793c = -1;
                dVar40.d = -1;
                dVar40.e = -1;
                dVar40.f12794f = -1;
                dVar40.f12797i = -1;
                dVar40.f12798j = -1;
                dVar40.f12814z = 0;
                dVar40.f12804p = "125";
                dVar40.f12799k = O9.f.pref_camera_iso_entry_iso125;
                com.android.camera.data.data.d dVar41 = new com.android.camera.data.data.d();
                dVar41.f12793c = -1;
                dVar41.d = -1;
                dVar41.e = -1;
                dVar41.f12794f = -1;
                dVar41.f12797i = -1;
                dVar41.f12798j = -1;
                dVar41.f12814z = 0;
                dVar41.f12804p = "160";
                dVar41.f12799k = O9.f.pref_camera_iso_entry_iso160;
                com.android.camera.data.data.d dVar42 = new com.android.camera.data.data.d();
                dVar42.f12793c = -1;
                dVar42.d = -1;
                dVar42.e = -1;
                dVar42.f12794f = -1;
                dVar42.f12797i = -1;
                dVar42.f12798j = -1;
                dVar42.f12814z = 0;
                dVar42.f12804p = "200";
                dVar42.f12799k = O9.f.pref_camera_iso_entry_iso200;
                com.android.camera.data.data.d dVar43 = new com.android.camera.data.data.d();
                dVar43.f12793c = -1;
                dVar43.d = -1;
                dVar43.e = -1;
                dVar43.f12794f = -1;
                dVar43.f12797i = -1;
                dVar43.f12798j = -1;
                dVar43.f12814z = 0;
                dVar43.f12804p = "250";
                dVar43.f12799k = O9.f.pref_camera_iso_entry_iso250;
                com.android.camera.data.data.d dVar44 = new com.android.camera.data.data.d();
                dVar44.f12793c = -1;
                dVar44.d = -1;
                dVar44.e = -1;
                dVar44.f12794f = -1;
                dVar44.f12797i = -1;
                dVar44.f12798j = -1;
                dVar44.f12814z = 0;
                dVar44.f12804p = str6;
                dVar44.f12799k = O9.f.pref_camera_iso_entry_iso320;
                com.android.camera.data.data.d dVar45 = new com.android.camera.data.data.d();
                dVar45.f12793c = -1;
                dVar45.d = -1;
                dVar45.e = -1;
                dVar45.f12794f = -1;
                dVar45.f12797i = -1;
                dVar45.f12798j = -1;
                dVar45.f12814z = 0;
                dVar45.f12804p = "400";
                dVar45.f12799k = O9.f.pref_camera_iso_entry_iso400;
                com.android.camera.data.data.d dVar46 = new com.android.camera.data.data.d();
                dVar46.f12793c = -1;
                dVar46.d = -1;
                dVar46.e = -1;
                dVar46.f12794f = -1;
                dVar46.f12797i = -1;
                dVar46.f12798j = -1;
                dVar46.f12814z = 0;
                dVar46.f12804p = str3;
                dVar46.f12799k = O9.f.pref_camera_iso_entry_iso500;
                com.android.camera.data.data.d dVar47 = new com.android.camera.data.data.d();
                dVar47.f12793c = -1;
                dVar47.d = -1;
                dVar47.e = -1;
                dVar47.f12794f = -1;
                dVar47.f12797i = -1;
                dVar47.f12798j = -1;
                dVar47.f12814z = 0;
                dVar47.f12804p = str5;
                dVar47.f12799k = O9.f.pref_camera_iso_entry_iso640;
                com.android.camera.data.data.d dVar48 = new com.android.camera.data.data.d();
                dVar48.f12793c = -1;
                dVar48.d = -1;
                dVar48.e = -1;
                dVar48.f12794f = -1;
                dVar48.f12797i = -1;
                dVar48.f12798j = -1;
                dVar48.f12814z = 0;
                dVar48.f12804p = "800";
                dVar48.f12799k = O9.f.pref_camera_iso_entry_iso800;
                com.android.camera.data.data.d dVar49 = new com.android.camera.data.data.d();
                dVar49.f12793c = -1;
                dVar49.d = -1;
                dVar49.e = -1;
                dVar49.f12794f = -1;
                dVar49.f12797i = -1;
                dVar49.f12798j = -1;
                dVar49.f12814z = 0;
                dVar49.f12804p = str2;
                dVar49.f12799k = O9.f.pref_camera_iso_entry_iso1000;
                com.android.camera.data.data.d dVar50 = new com.android.camera.data.data.d();
                dVar50.f12793c = -1;
                dVar50.d = -1;
                dVar50.e = -1;
                dVar50.f12794f = -1;
                dVar50.f12797i = -1;
                dVar50.f12798j = -1;
                dVar50.f12814z = 0;
                dVar50.f12804p = str10;
                dVar50.f12799k = O9.f.pref_camera_iso_entry_iso1250;
                com.android.camera.data.data.d dVar51 = new com.android.camera.data.data.d();
                dVar51.f12793c = -1;
                dVar51.d = -1;
                dVar51.e = -1;
                dVar51.f12794f = -1;
                dVar51.f12797i = -1;
                dVar51.f12798j = -1;
                dVar51.f12814z = 0;
                dVar51.f12804p = str4;
                dVar51.f12799k = O9.f.pref_camera_iso_entry_iso1600;
                com.android.camera.data.data.d dVar52 = new com.android.camera.data.data.d();
                dVar52.f12793c = -1;
                dVar52.d = -1;
                dVar52.e = -1;
                dVar52.f12794f = -1;
                dVar52.f12797i = -1;
                dVar52.f12798j = -1;
                dVar52.f12814z = 0;
                dVar52.f12804p = str8;
                dVar52.f12799k = O9.f.pref_camera_iso_entry_iso2000;
                com.android.camera.data.data.d dVar53 = new com.android.camera.data.data.d();
                dVar53.f12793c = -1;
                dVar53.d = -1;
                dVar53.e = -1;
                dVar53.f12794f = -1;
                dVar53.f12797i = -1;
                dVar53.f12798j = -1;
                dVar53.f12814z = 0;
                dVar53.f12804p = str9;
                dVar53.f12799k = O9.f.pref_camera_iso_entry_iso2500;
                com.android.camera.data.data.d dVar54 = new com.android.camera.data.data.d();
                dVar54.f12793c = -1;
                dVar54.d = -1;
                dVar54.e = -1;
                dVar54.f12794f = -1;
                dVar54.f12797i = -1;
                dVar54.f12798j = -1;
                dVar54.f12814z = 0;
                dVar54.f12804p = str7;
                dVar54.f12799k = O9.f.pref_camera_iso_entry_iso3200;
                com.android.camera.data.data.d dVar55 = new com.android.camera.data.data.d();
                dVar55.f12793c = -1;
                dVar55.d = -1;
                dVar55.e = -1;
                dVar55.f12794f = -1;
                dVar55.f12797i = -1;
                dVar55.f12798j = -1;
                dVar55.f12814z = 0;
                dVar55.f12804p = "4000";
                dVar55.f12799k = O9.f.pref_camera_iso_entry_iso4000;
                com.android.camera.data.data.d dVar56 = new com.android.camera.data.data.d();
                dVar56.f12793c = -1;
                dVar56.d = -1;
                dVar56.e = -1;
                dVar56.f12794f = -1;
                dVar56.f12797i = -1;
                dVar56.f12798j = -1;
                dVar56.f12814z = 0;
                dVar56.f12804p = "5000";
                dVar56.f12799k = O9.f.pref_camera_iso_entry_iso5000;
                com.android.camera.data.data.d dVar57 = new com.android.camera.data.data.d();
                dVar57.f12793c = -1;
                dVar57.d = -1;
                dVar57.e = -1;
                dVar57.f12794f = -1;
                dVar57.f12797i = -1;
                dVar57.f12798j = -1;
                dVar57.f12814z = 0;
                dVar57.f12804p = "6400";
                dVar57.f12799k = O9.f.pref_camera_iso_entry_iso6400;
                com.android.camera.data.data.d dVar58 = new com.android.camera.data.data.d();
                dVar58.f12793c = -1;
                dVar58.d = -1;
                dVar58.e = -1;
                dVar58.f12794f = -1;
                dVar58.f12797i = -1;
                dVar58.f12798j = -1;
                dVar58.f12814z = 0;
                dVar58.f12804p = "12800";
                dVar58.f12799k = O9.f.pref_camera_iso_entry_iso12800;
                com.android.camera.data.data.d dVar59 = new com.android.camera.data.data.d();
                dVar59.f12793c = -1;
                dVar59.d = -1;
                dVar59.e = -1;
                dVar59.f12794f = -1;
                dVar59.f12797i = -1;
                dVar59.f12798j = -1;
                dVar59.f12814z = 0;
                dVar59.f12804p = "25000";
                dVar59.f12799k = O9.f.pref_camera_iso_entry_iso25000;
                com.android.camera.data.data.d dVar60 = new com.android.camera.data.data.d();
                dVar60.f12793c = -1;
                dVar60.d = -1;
                dVar60.e = -1;
                dVar60.f12794f = -1;
                dVar60.f12797i = -1;
                dVar60.f12798j = -1;
                dVar60.f12814z = 0;
                dVar60.f12804p = "50000";
                dVar60.f12799k = O9.f.pref_camera_iso_entry_iso50000;
                com.android.camera.data.data.d[] dVarArr4 = {dVar35, dVar36, dVar37, dVar38, dVar39, dVar40, dVar41, dVar42, dVar43, dVar44, dVar45, dVar46, dVar47, dVar48, dVar49, dVar50, dVar51, dVar52, dVar53, dVar54, dVar55, dVar56, dVar57, dVar58, dVar59, dVar60};
                f03 = this;
                f03.f11209c = dVarArr4;
                dVarArr = dVarArr4;
                arrayList.add(dVarArr[0]);
                rangeX = c0996g.x();
                if (rangeX != null) {
                }
                f03.mItems = Collections.unmodifiableList(arrayList);
                if (f03.mItems.isEmpty()) {
                }
            }
        } else {
            this.f11208a = true;
            this.mItems = Collections.unmodifiableList(Collections.emptyList());
            f03 = this;
            i11 = i12;
        }
        if (com.android.camera.data.data.r.d(i11)) {
            f03.h(i11, f03.getComponentValue(i11));
        } else {
            f03.e = false;
        }
    }

    @Override // com.android.camera.data.data.c
    public final boolean checkValueValid(int i10, String str) {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        return C1113c.c(str, Global.getApplication().getResources().getStringArray((c3593b.E1() || c3593b.e.E6()) ? O9.a.pref_camera_iso_entryvalues_new : O9.a.pref_camera_iso_entryvalues));
    }

    @Override // com.android.camera.data.data.c
    public final boolean disableUpdate() {
        return this.f11208a;
    }

    @Override // com.android.camera.data.data.r
    public final String e(int i10) {
        if (this.mItems != null && this.mItems.size() >= 2 && this.d >= Float.parseFloat(this.mItems.get(1).f12804p) && this.d <= Float.parseFloat(this.mItems.get(this.mItems.size() - 1).f12804p)) {
            for (int i11 = 0; i11 < this.mItems.size() - 1; i11++) {
                if (this.d > Float.parseFloat(this.mItems.get(i11).f12804p)) {
                    int i12 = i11 + 1;
                    if (this.d <= Float.parseFloat(this.mItems.get(i12).f12804p)) {
                        float f10 = (this.d - Float.parseFloat(this.mItems.get(i11).f12804p)) / (Float.parseFloat(this.mItems.get(i12).f12804p) - Float.parseFloat(this.mItems.get(i11).f12804p));
                        if (i11 == 0 || f10 >= 0.5f) {
                            return this.mItems.get(i12).f12804p;
                        }
                        if (f10 < 0.5f) {
                            return this.mItems.get(i11).f12804p;
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        return SessionDescription.SUPPORTED_SDP_VERSION;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final String getComponentValue(int i10) {
        if (this.f11208a) {
            return SessionDescription.SUPPORTED_SDP_VERSION;
        }
        String componentValue = super.getComponentValue(i10);
        List<com.android.camera.data.data.d> list = this.mItems;
        return (list == null || list.isEmpty() || !list.stream().filter(new C0923o(componentValue, 1)).findAny().isPresent()) ? SessionDescription.SUPPORTED_SDP_VERSION : componentValue;
    }

    @Override // com.android.camera.data.data.c
    public final int getContentDescriptionString() {
        return O9.f.parameter_iso_title;
    }

    @Override // com.android.camera.data.data.c
    public final String getDefaultValue(int i10) {
        return SessionDescription.SUPPORTED_SDP_VERSION;
    }

    @Override // com.android.camera.data.data.c
    @StringRes
    @JacocoForceIgnore
    public final int getDefaultValueDisplayString(int i10) {
        return O9.f.pref_camera_iso_entry_auto_abbr;
    }

    @Override // com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        return O9.f.pref_camera_iso_title_abbr;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        return this.mItems;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return i10 != 164 ? i10 != 169 ? i10 != 180 ? "pref_qc_camera_iso_key" : "pref_qc_pro_video_camera_iso_key" : "pref_qc_fastmotion_pro_camera_iso_key" : "pref_qc_cinemaster_pro_camera_iso_key";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentManuallyISO";
    }

    public final void h(int i10, String str) {
        this.e = SessionDescription.SUPPORTED_SDP_VERSION.equals(str);
        D0 d02 = (D0) Z.a.a().v(D0.class);
        if (d02.f11192h) {
            this.e = (this.e && !d02.i()) || d02.i();
        }
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSupportMode(int i10) {
        return i10 == 164 || i10 == 167 || i10 == 169 || i10 == 180;
    }

    @Override // com.android.camera.data.data.c
    public final void reset(int i10) {
        super.reset(i10);
        h(i10, getComponentValue(i10));
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final void resetComponentValue(int i10) {
        setComponentValue(i10, SessionDescription.SUPPORTED_SDP_VERSION);
    }
}
