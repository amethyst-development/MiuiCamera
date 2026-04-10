package androidx.transition;

import android.content.Context;
import android.graphics.Path;
import android.util.AttributeSet;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class PathMotion {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public PathMotion() {
    }

    @NonNull
    public abstract Path getPath(float f10, float f11, float f12, float f13);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public PathMotion(@NonNull Context context, @NonNull AttributeSet attributeSet) {
    }
}
