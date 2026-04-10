package com.android.camera2.compat.theme.custom.mm.filter;

import androidx.view.Observer;
import com.xiaomi.camera.base.ui.fragments.BaseFragmentV2;
import com.xiaomi.camera.features.ocr.ui.fragments.FragmentOCR;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements Observer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17298a;
    public final /* synthetic */ BaseFragmentV2 b;

    public /* synthetic */ a(BaseFragmentV2 baseFragmentV2, int i10) {
        this.f17298a = i10;
        this.b = baseFragmentV2;
    }

    @Override // androidx.view.Observer
    public final void onChanged(Object obj) {
        BaseFragmentV2 baseFragmentV2 = this.b;
        switch (this.f17298a) {
            case 0:
                ((BaseFilterFragment) baseFragmentV2).lambda$initCloudFilter$5((ConcurrentHashMap) obj);
                break;
            default:
                float f10 = FragmentOCR.f18371h;
                FragmentOCR fragmentOCR = (FragmentOCR) baseFragmentV2;
                fragmentOCR.getClass();
                if (!((Boolean) obj).booleanValue()) {
                    fragmentOCR.Ff();
                }
                break;
        }
    }
}
