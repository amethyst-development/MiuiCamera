package com.android.camera.fragment.beauty;

/* JADX INFO: loaded from: classes2.dex */
public final class A extends C {
    @Override // com.android.camera.fragment.beauty.C, com.android.camera2.compat.theme.custom.mm.manually.BaseUserWorkspace
    public final String getFolderName() {
        int i10 = this.f13632a;
        if (i10 != -1) {
            return i10 == 0 ? "StarCapture" : "StarCapture100";
        }
        throw new RuntimeException("portrait star unknown intent type");
    }
}
