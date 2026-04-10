package com.xiaomi.microfilm.vlog.mode;

import A.C0594m2;
import V1.C1055f;
import android.util.SparseArray;
import b0.D;
import c1.AbstractC1414c;
import c1.j;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera2.compat.theme.custom.mm.top.TopBarUtils;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import java.util.ArrayList;
import java.util.List;
import okio.Utf8;
import r2.g;
import s0.C3290b;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends AbstractC1414c {

    public class a implements j {
        @Override // c1.j
        public final int g() {
            return 0;
        }
    }

    @Override // c1.AbstractC1414c, c1.l
    public final ArrayList a() {
        ArrayList arrayList = new ArrayList();
        j jVarF = f();
        if (C3290b.U() && jVarF.e()) {
            arrayList.add(this.d.b());
            arrayList.add(this.d.c());
        }
        if (((D) Z.a.a().v(D.class)).G()) {
            g.a flashItemBuilder = TopConfigItemUtil.INSTANCE.getFlashItemBuilder();
            C0594m2.o(flashItemBuilder, flashItemBuilder, arrayList);
        }
        g.a closeItemBuilder = TopBarUtils.getCloseItemBuilder(179);
        C0594m2.o(closeItemBuilder, closeItemBuilder, arrayList);
        return arrayList;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final C1055f c() {
        return null;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final SparseArray<List<Integer>> d() {
        super.d();
        m(8, Utf8.REPLACEMENT_CODE_POINT);
        m(2, PsExtractor.VIDEO_STREAM_MASK);
        m(1, PsExtractor.VIDEO_STREAM_MASK);
        m(6, PsExtractor.VIDEO_STREAM_MASK);
        m(4, PsExtractor.VIDEO_STREAM_MASK);
        return this.b;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final j f() {
        if (this.f11613h == null) {
            this.f11613h = new a();
        }
        return this.f11613h;
    }

    @Override // c1.k
    @JacocoForceIgnore
    public final int getModuleId() {
        return 179;
    }
}
