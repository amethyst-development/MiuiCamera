package com.android.camera2.compat.theme.custom.mm.top;

import android.content.Context;
import com.google.firebase.datastorage.JavaDataStorage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class D0 implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17320a;
    public final /* synthetic */ Object b;

    public /* synthetic */ D0(Object obj, int i10) {
        this.f17320a = i10;
        this.b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.google.firebase.datastorage.JavaDataStorage.a(com.google.firebase.datastorage.JavaDataStorage, android.content.Context):java.util.List */
    @Override // lf.l
    public final Object invoke(Object obj) {
        int i10 = this.f17320a;
        Object obj2 = this.b;
        switch (i10) {
            case 0:
                return TopConfigItemUtil.getVideoQualityItemBuilder$lambda$497$lambda$495$lambda$493((String) obj2, (V3.B) obj);
            default:
                return JavaDataStorage.dataStore_delegate$lambda$0((JavaDataStorage) obj2, (Context) obj);
        }
    }
}
