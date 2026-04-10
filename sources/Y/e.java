package Y;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.graphics.drawable.DrawableCompat;
import com.android.camera.data.data.o;

/* JADX INFO: loaded from: classes.dex */
public final class e {
    public static ColorStateList a(int i10) {
        return new ColorStateList(new int[][]{new int[]{R.attr.state_selected}, new int[0]}, new int[]{o.x(), i10});
    }

    public static void b(int i10, View view) {
        Drawable drawable = AppCompatResources.getDrawable(view.getContext(), i10);
        if (drawable == null) {
            return;
        }
        DrawableCompat.setTint(drawable, o.x());
        view.setBackground(drawable);
    }
}
