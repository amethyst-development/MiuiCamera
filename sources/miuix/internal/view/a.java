package miuix.internal.view;

import android.content.res.Resources;
import android.graphics.drawable.AnimatedStateListDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableContainer;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes6.dex */
@RequiresApi(api = 21)
public class a extends AnimatedStateListDrawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C0349a f25675a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public a() {
        this.f25675a = a();
    }

    public C0349a a() {
        return new C0349a();
    }

    @Override // android.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        return true;
    }

    @Override // android.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f25675a;
    }

    @Override // android.graphics.drawable.AnimatedStateListDrawable, android.graphics.drawable.StateListDrawable, android.graphics.drawable.DrawableContainer
    public final void setConstantState(@NonNull DrawableContainer.DrawableContainerState drawableContainerState) {
        super.setConstantState(drawableContainerState);
        if (this.f25675a == null) {
            this.f25675a = a();
        }
        this.f25675a.f25676a = drawableContainerState;
    }

    /* JADX INFO: renamed from: miuix.internal.view.a$a, reason: collision with other inner class name */
    public static class C0349a extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Drawable.ConstantState f25676a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f25677c;
        public int d;
        public int e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f25678f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f25679g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f25680h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f25681i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f25682j;

        public Drawable a(Resources resources, Resources.Theme theme, C0349a c0349a) {
            return new a(resources, theme, c0349a);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final boolean canApplyTheme() {
            Drawable.ConstantState constantState = this.f25676a;
            if (constantState == null) {
                return false;
            }
            return constantState.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final int getChangingConfigurations() {
            Drawable.ConstantState constantState = this.f25676a;
            if (constantState == null) {
                return -1;
            }
            return constantState.getChangingConfigurations();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable() {
            if (this.f25676a == null) {
                return null;
            }
            return a(null, null, this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable(Resources resources) {
            if (this.f25676a == null) {
                return null;
            }
            return a(resources, null, this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
            if (this.f25676a == null) {
                return null;
            }
            return a(resources, theme, this);
        }
    }

    public a(Resources resources, Resources.Theme theme, C0349a c0349a) {
        Drawable drawableNewDrawable;
        if (c0349a != null) {
            if (resources == null) {
                drawableNewDrawable = c0349a.f25676a.newDrawable();
            } else if (theme == null) {
                drawableNewDrawable = c0349a.f25676a.newDrawable(resources);
            } else {
                drawableNewDrawable = c0349a.f25676a.newDrawable(resources, theme);
            }
            if (drawableNewDrawable != null) {
                c0349a.f25676a = drawableNewDrawable.getConstantState();
            }
            setConstantState((DrawableContainer.DrawableContainerState) c0349a.f25676a);
            onStateChange(getState());
            jumpToCurrentState();
            C0349a c0349a2 = this.f25675a;
            c0349a2.b = c0349a.b;
            c0349a2.f25677c = c0349a.f25677c;
            c0349a2.d = c0349a.d;
            c0349a2.f25682j = c0349a.f25682j;
            return;
        }
        Log.e("miuix.internal.view.a", "checkWidgetConstantState is null ,but it can't be null", null);
    }
}
