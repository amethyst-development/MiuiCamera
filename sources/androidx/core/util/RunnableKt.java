package androidx.core.util;

import We.s;
import af.InterfaceC1188e;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Laf/e;", "LWe/s;", "Ljava/lang/Runnable;", "asRunnable", "(Laf/e;)Ljava/lang/Runnable;", "core-ktx_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class RunnableKt {
    public static final Runnable asRunnable(InterfaceC1188e<? super s> interfaceC1188e) {
        return new ContinuationRunnable(interfaceC1188e);
    }
}
