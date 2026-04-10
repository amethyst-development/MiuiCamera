package com.xiaomi.mimoji.common.module;

import c1.AbstractC1414c;
import java.util.ArrayList;
import java.util.function.IntSupplier;
import k1.C2826a;
import p2.C3132a;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d implements IntSupplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19438a;
    public final /* synthetic */ ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AbstractC1414c f19439c;

    public /* synthetic */ d(AbstractC1414c abstractC1414c, ArrayList arrayList, int i10) {
        this.f19438a = i10;
        this.f19439c = abstractC1414c;
        this.b = arrayList;
    }

    @Override // java.util.function.IntSupplier
    public final int getAsInt() {
        switch (this.f19438a) {
            case 0:
                ArrayList<C3132a> arrayList = this.b;
                ((e) this.f19439c).getClass();
                for (C3132a c3132a : arrayList) {
                    if (c3132a.b == null && c3132a.a() == 3) {
                        return 4;
                    }
                }
                return 3;
            default:
                ArrayList<C3132a> arrayList2 = this.b;
                ((C2826a) this.f19439c).getClass();
                for (C3132a c3132a2 : arrayList2) {
                    if (c3132a2.b == null && c3132a2.a() == 1) {
                        return 2;
                    }
                }
                return 1;
        }
    }
}
