package nh;

import android.content.ComponentCallbacks;
import androidx.core.util.Consumer;

/* JADX INFO: renamed from: nh.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class C3061a implements Consumer {
    @Override // androidx.core.util.Consumer
    public final void accept(Object obj) {
        ((ComponentCallbacks) obj).onLowMemory();
    }
}
