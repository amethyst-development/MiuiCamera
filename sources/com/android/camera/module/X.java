package com.android.camera.module;

import P5.AbstractC0984a;
import com.android.camera.data.observeable.VMResource;
import com.android.camera.resource.BaseResourceItem;
import io.reactivex.functions.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class X implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15631a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f15632c;

    public /* synthetic */ X(int i10, Object obj, Object obj2) {
        this.f15631a = i10;
        this.b = obj;
        this.f15632c = obj2;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.data.observeable.VMResource.e(com.android.camera.data.observeable.VMResource, com.android.camera.resource.BaseResourceItem, java.lang.Throwable):void */
    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) throws Exception {
        switch (this.f15631a) {
            case 0:
                ((VideoModule) this.b).lambda$initRecordingSetting$25((AbstractC0984a) this.f15632c, (Boolean) obj);
                break;
            default:
                ((VMResource) this.b).lambda$startAndGetDownloadDisposable$4((BaseResourceItem) this.f15632c, (Throwable) obj);
                break;
        }
    }
}
