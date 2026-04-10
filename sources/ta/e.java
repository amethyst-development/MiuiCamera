package ta;

import android.view.View;
import androidx.core.view.ViewCompat;
import java.util.function.BiConsumer;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class e implements BiConsumer {
    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        ViewCompat.setImportantForAccessibility((View) obj, ((Integer) obj2).intValue());
    }
}
