package androidx.view.contextaware;

import Eg.InterfaceC0839i;
import af.InterfaceC1188e;
import android.content.Context;
import kotlin.Metadata;
import lf.l;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"androidx/activity/contextaware/ContextAwareKt$withContextAvailable$2$listener$1", "Landroidx/activity/contextaware/OnContextAvailableListener;", "Landroid/content/Context;", "context", "LWe/s;", "onContextAvailable", "(Landroid/content/Context;)V", "activity_release"}, k = 1, mv = {1, 8, 0}, xi = 176)
public final class ContextAwareKt$withContextAvailable$2$listener$1 implements OnContextAvailableListener {
    final /* synthetic */ InterfaceC0839i<R> $co;
    final /* synthetic */ l<Context, R> $onContextAvailable;

    public ContextAwareKt$withContextAvailable$2$listener$1(InterfaceC0839i<R> interfaceC0839i, l<Context, R> lVar) {
        this.$co = interfaceC0839i;
        this.$onContextAvailable = lVar;
    }

    @Override // androidx.view.contextaware.OnContextAvailableListener
    public void onContextAvailable(Context context) {
        Object objA;
        kotlin.jvm.internal.l.f(context, "context");
        InterfaceC1188e interfaceC1188e = this.$co;
        try {
            objA = this.$onContextAvailable.invoke(context);
        } catch (Throwable th2) {
            objA = We.l.a(th2);
        }
        interfaceC1188e.resumeWith(objA);
    }
}
