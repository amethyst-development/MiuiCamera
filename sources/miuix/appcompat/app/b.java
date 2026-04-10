package miuix.appcompat.app;

import android.view.Menu;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import miuix.appcompat.internal.app.widget.ActionBarImpl;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public interface b extends v {
    void Ld(@Nullable Menu menu, @Nullable Menu menu2);

    ActionBarImpl Pa();

    void invalidateOptionsMenu();
}
