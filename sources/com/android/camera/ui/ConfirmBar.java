package com.android.camera.ui;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.StringRes;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.android.camera.R;
import kotlin.Metadata;
import miuix.appcompat.app.AlertDialog;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u0000 $2\u00020\u0001:\u0001$B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u0011\u001a\u00020\u000bJ\b\u0010\u0012\u001a\u0004\u0018\u00010\u0010J(\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aJ\u000e\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u0007J\u0010\u0010\u001e\u001a\u00020\u00142\b\u0010\u001f\u001a\u0004\u0018\u00010\u0018J\u000e\u0010 \u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u0007J\u0010\u0010!\u001a\u00020\u00142\b\b\u0001\u0010\"\u001a\u00020\u0007J\u000e\u0010#\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/android/camera/ui/ConfirmBar;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "btnConfirm", "Landroid/widget/ImageButton;", "btnCancel", "title", "Landroid/widget/TextView;", "exitDialog", "Lmiuix/appcompat/app/AlertDialog;", "getBtnCancel", "getExitDialog", "setCancelCallback", "", "params", "Landroid/os/Bundle;", "exitCb", "Ljava/lang/Runnable;", "isEdited", "Lkotlin/Function0;", "", "setCancelImageColor", "color", "setConfirmCallback", "callback", "setConfirmImageColor", "setTitle", "titleRes", "setTitleTextColor", "Companion", "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ConfirmBar extends ConstraintLayout {
    public static final /* synthetic */ int e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageButton f16033a;
    public final ImageButton b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f16034c;
    public AlertDialog d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ConfirmBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        kotlin.jvm.internal.l.f(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setCancelCallback$lambda$5$lambda$4$lambda$2(ConfirmBar confirmBar) {
        AlertDialog alertDialog = confirmBar.d;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
    }

    /* JADX INFO: renamed from: getBtnCancel, reason: from getter */
    public final ImageButton getB() {
        return this.b;
    }

    /* JADX INFO: renamed from: getExitDialog, reason: from getter */
    public final AlertDialog getD() {
        return this.d;
    }

    public final void setCancelImageColor(int color) {
        Drawable drawable = this.b.getDrawable();
        if (drawable != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
        }
    }

    public final void setConfirmCallback(Runnable callback) {
        this.f16033a.setOnClickListener(new ViewOnClickListenerC1579j(callback, 0));
    }

    public final void setConfirmImageColor(int color) {
        Drawable drawable = this.f16033a.getDrawable();
        if (drawable != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
        }
    }

    public final void setTitle(@StringRes int titleRes) {
        this.f16034c.setText(getContext().getString(titleRes));
    }

    public final void setTitleTextColor(int color) {
        this.f16034c.setTextColor(color);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: Illegal instructions before constructor call */
    public ConfirmBar(Context context, AttributeSet attributeSet, int i10, int i11) {
        attributeSet = (i10 & 2) != 0 ? null : attributeSet;
        kotlin.jvm.internal.l.f(context, "context");
        super(context, attributeSet, 0);
        LayoutInflater.from(context).inflate(R.layout.efi, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.btn_confirm);
        kotlin.jvm.internal.l.e(viewFindViewById, "findViewById(...)");
        this.f16033a = (ImageButton) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.btn_cancel);
        kotlin.jvm.internal.l.e(viewFindViewById2, "findViewById(...)");
        this.b = (ImageButton) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.b23);
        kotlin.jvm.internal.l.e(viewFindViewById3, "findViewById(...)");
        this.f16034c = (TextView) viewFindViewById3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.bjn);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.bjo);
        setPadding(dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize, dimensionPixelSize2);
    }
}
