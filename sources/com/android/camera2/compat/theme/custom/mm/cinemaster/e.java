package com.android.camera2.compat.theme.custom.mm.cinemaster;

import P5.C1017q0;
import java.util.function.IntPredicate;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e implements IntPredicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17280a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e(Object obj, int i10) {
        this.f17280a = i10;
        this.b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCineManuallyExtra.ie(com.android.camera.data.data.c, int):boolean */
    @Override // java.util.function.IntPredicate
    public final boolean test(int i10) {
        switch (this.f17280a) {
            case 0:
                return FragmentCineManuallyExtra.lambda$isCompentDataValid$1((com.android.camera.data.data.c) this.b, i10);
            case 1:
                return i10 == ((com.android.camera.data.data.c) this.b).getDisplayTitleString();
            default:
                return i10 != ((C1017q0) this.b).f7516X;
        }
    }
}
