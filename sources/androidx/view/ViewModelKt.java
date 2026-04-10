package androidx.view;

import Eg.D0;
import Eg.E0;
import Eg.F;
import Eg.X;
import Jg.p;
import Lg.c;
import af.InterfaceC1191h;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u0014\u0010\u0001\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0001\u0010\u0002\"\u0015\u0010\u0007\u001a\u00020\u0004*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"", "JOB_KEY", "Ljava/lang/String;", "Landroidx/lifecycle/ViewModel;", "LEg/F;", "getViewModelScope", "(Landroidx/lifecycle/ViewModel;)LEg/F;", "viewModelScope", "lifecycle-viewmodel-ktx_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ViewModelKt {
    private static final String JOB_KEY = "androidx.lifecycle.ViewModelCoroutineScope.JOB_KEY";

    public static final F getViewModelScope(ViewModel viewModel) {
        F f10 = (F) viewModel.getTag(JOB_KEY);
        if (f10 != null) {
            return f10;
        }
        D0 d0A = E0.a();
        c cVar = X.f2441a;
        return (F) viewModel.setTagIfAbsent(JOB_KEY, new CloseableCoroutineScope(InterfaceC1191h.a.C0167a.d(d0A, p.f4119a.k())));
    }
}
