package miuix.appcompat.app;

import android.view.ActionMode;
import androidx.view.OnBackPressedCallback;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends OnBackPressedCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f24633a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, boolean z4) {
        super(z4);
        this.f24633a = dVar;
    }

    @Override // androidx.view.OnBackPressedCallback
    public final void handleOnBackPressed() {
        d dVar = this.f24633a;
        dVar.getClass();
        ActionMode actionMode = dVar.d;
        if (actionMode != null) {
            actionMode.finish();
        }
    }
}
