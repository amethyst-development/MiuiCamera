package Y;

import A.B2;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.VectorDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.StyleRes;
import androidx.core.graphics.drawable.DrawableCompat;
import com.android.camera.CameraAppImpl;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import g6.C2634a;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile d f10231c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f10232a;
    public String b;

    public d(CameraAppImpl cameraAppImpl) {
        this.f10232a = cameraAppImpl.getApplicationContext();
    }

    public static Drawable b(Drawable drawable, int i10) {
        Drawable drawableMutate = DrawableCompat.wrap(drawable).mutate();
        DrawableCompat.setTint(drawableMutate, i10);
        return drawableMutate;
    }

    @JacocoForceIgnore
    public static void d(ImageView imageView, int i10) {
        imageView.setBackgroundResource(R.drawable.vector_drawable_right_angle_timer_burst_cv);
        Drawable background = imageView.getBackground();
        if (background instanceof ShapeDrawable) {
            ((ShapeDrawable) background).getPaint().setColor(i10);
            return;
        }
        if (background instanceof GradientDrawable) {
            ((GradientDrawable) background).setColor(i10);
            return;
        }
        if (background instanceof ColorDrawable) {
            ((ColorDrawable) background).setColor(i10);
            return;
        }
        if (background instanceof VectorDrawable) {
            ((VectorDrawable) background).setTint(i10);
            return;
        }
        if (!(background instanceof InsetDrawable)) {
            imageView.setBackgroundResource(R.drawable.vector_drawable_right_angle_timer_burst_cv);
            return;
        }
        Drawable drawable = ((InsetDrawable) background).getDrawable();
        if (drawable instanceof GradientDrawable) {
            ((GradientDrawable) drawable).setColor(i10);
        }
    }

    public static void e(TextView textView, @StyleRes int i10) {
        if (textView == null) {
            return;
        }
        boolean zIsBold = textView.getTypeface() != null ? textView.getTypeface().isBold() : false;
        textView.setTextAppearance(i10);
        if (!zIsBold) {
            C2634a.i(textView, null, 600);
        } else {
            if (C2634a.i(textView, null, 700)) {
                return;
            }
            textView.setTypeface(null, 1);
        }
    }

    @ColorInt
    public final int a(@ColorRes int i10, boolean z4) {
        Context context = this.f10232a;
        Resources resources = context.getResources();
        if (!TextUtils.isEmpty(this.b) && z4) {
            String packageName = context.getPackageName();
            String resourceEntryName = resources.getResourceEntryName(i10);
            String str = this.b;
            if (!TextUtils.isEmpty(str)) {
                resourceEntryName = B2.g(resourceEntryName, "_", str);
            }
            try {
                return resources.getColor(resources.getIdentifier(resourceEntryName, context.getResources().getResourceTypeName(i10), packageName), null);
            } catch (Resources.NotFoundException e) {
                e.fillInStackTrace();
            }
        }
        return resources.getColor(i10, null);
    }

    @JacocoForceIgnore
    public final void c(View view, @DrawableRes int i10, @ColorRes int i11, boolean z4) {
        view.setBackgroundResource(i10);
        Drawable background = view.getBackground();
        if (background instanceof ShapeDrawable) {
            ((ShapeDrawable) background).getPaint().setColor(a(i11, z4));
            return;
        }
        if (background instanceof GradientDrawable) {
            ((GradientDrawable) background).setColor(a(i11, z4));
            return;
        }
        if (background instanceof ColorDrawable) {
            ((ColorDrawable) background).setColor(a(i11, z4));
            return;
        }
        if (background instanceof VectorDrawable) {
            ((VectorDrawable) background).setTint(a(i11, z4));
            return;
        }
        if (!(background instanceof InsetDrawable)) {
            view.setBackgroundResource(i10);
            return;
        }
        Drawable drawable = ((InsetDrawable) background).getDrawable();
        if (drawable instanceof GradientDrawable) {
            ((GradientDrawable) drawable).setColor(a(i11, z4));
        }
    }

    public final void f(ImageView imageView, @ColorRes int i10, boolean z4) {
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            drawable.setColorFilter(a(i10, z4), PorterDuff.Mode.SRC_IN);
        }
    }
}
