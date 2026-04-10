package miuix.appcompat.internal.view.menu.action;

import Ih.f;
import Ih.g;
import Zh.h;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import miuix.appcompat.internal.view.menu.action.b;
import oh.C3113a;

/* JADX INFO: loaded from: classes6.dex */
public class EndActionMenuView extends b {
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f25301f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f25302g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f25303h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f25304i;

    public EndActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f25301f = 0;
        this.f25302g = 0;
        this.f25303h = 0;
        this.f25304i = 0;
        super.setBackground(null);
        this.f25302g = context.getResources().getDimensionPixelSize(C3113a.f.miuix_appcompat_action_end_menu_button_gap);
        this.f25303h = context.getResources().getDimensionPixelSize(C3113a.f.miuix_appcompat_action_bar_title_view_padding_horizontal);
        this.f25301f = context.getResources().getDimensionPixelSize(C3113a.f.miuix_appcompat_action_button_max_width);
    }

    private int getActionMenuItemCount() {
        return getChildCount();
    }

    @Override // miuix.appcompat.internal.view.menu.action.b, miuix.appcompat.internal.view.menu.i
    public final boolean b(int i10) {
        b.a aVar = (b.a) getChildAt(i10).getLayoutParams();
        if (aVar != null && aVar.f25390a) {
            return false;
        }
        super.b(i10);
        return true;
    }

    @Override // miuix.appcompat.internal.view.menu.action.b
    public int getCollapsedHeight() {
        return this.e;
    }

    @Override // miuix.appcompat.internal.view.menu.action.b
    @Nullable
    public /* bridge */ /* synthetic */ f getCurrentMaterial() {
        return null;
    }

    @Override // miuix.appcompat.internal.view.menu.action.b
    @Nullable
    public /* bridge */ /* synthetic */ g getMaterial() {
        return null;
    }

    @Override // miuix.view.b
    public final void i(boolean z4) {
    }

    @Override // miuix.appcompat.internal.view.menu.action.b
    public final b.a j(@NonNull View view) {
        b.a aVarH = b.h(view.getLayoutParams());
        aVarH.f25390a = true;
        return aVarH;
    }

    @Override // miuix.appcompat.internal.view.menu.action.b
    public final void l(int i10, float f10, boolean z4, boolean z7) {
        setAlpha(b.f(f10, z4, z7));
        float fG = g(f10, z4, z7);
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            getChildAt(i11).setTranslationY(fG);
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i10, int i11, int i12, int i13) {
        int i14 = i13 - i11;
        int childCount = getChildCount();
        int measuredWidth = this.f25303h;
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt = getChildAt(i15);
            h.e(this, childAt, measuredWidth, 0, childAt.getMeasuredWidth() + measuredWidth, i14);
            measuredWidth += childAt.getMeasuredWidth() + this.f25302g;
        }
    }

    @Override // miuix.appcompat.internal.view.menu.action.b, android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        int childCount = getChildCount();
        int actionMenuItemCount = getActionMenuItemCount();
        this.f25304i = actionMenuItemCount;
        if (childCount == 0 || actionMenuItemCount == 0) {
            this.e = 0;
            setMeasuredDimension(0, 0);
            return;
        }
        int size = View.MeasureSpec.getSize(i10);
        int iMin = Math.min(size / this.f25304i, this.f25301f);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, Integer.MIN_VALUE);
        int iMin2 = 0;
        int iMax = 0;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            measureChildWithMargins(childAt, iMakeMeasureSpec, 0, i11, 0);
            iMin2 += Math.min(childAt.getMeasuredWidth(), iMin);
            iMax = Math.max(iMax, childAt.getMeasuredHeight());
        }
        int i13 = (this.f25304i - 1) * this.f25302g;
        int i14 = this.f25303h;
        if (i14 + iMin2 + i13 > size) {
            this.f25302g = 0;
        }
        this.e = iMax;
        setMeasuredDimension(iMin2 + i13 + i14, iMax);
    }

    @Override // miuix.appcompat.internal.view.menu.action.b
    public void setEnableBlur(boolean z4) {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // miuix.appcompat.internal.view.menu.action.b
    public /* bridge */ /* synthetic */ void setMaterial(@Nullable f fVar) {
    }

    @Override // miuix.appcompat.internal.view.menu.action.b
    public void setSupportBlur(boolean z4) {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // miuix.appcompat.internal.view.menu.action.b
    public /* bridge */ /* synthetic */ void setMaterial(@Nullable g gVar) {
    }
}
