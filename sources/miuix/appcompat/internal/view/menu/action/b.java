package miuix.appcompat.internal.view.menu.action;

import Ih.g;
import android.animation.Animator;
import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import miuix.appcompat.internal.view.menu.d;
import miuix.appcompat.internal.view.menu.f;
import miuix.appcompat.internal.view.menu.i;

/* JADX INFO: loaded from: classes6.dex */
public abstract class b extends LinearLayout implements d.c, i, miuix.view.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public miuix.appcompat.internal.view.menu.d f25388a;
    public miuix.appcompat.internal.view.menu.action.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0347b f25389c;
    public boolean d;

    public static class a extends LinearLayout.LayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @ViewDebug.ExportedProperty
        public boolean f25390a;
    }

    /* JADX INFO: renamed from: miuix.appcompat.internal.view.menu.action.b$b, reason: collision with other inner class name */
    public class C0347b implements Animator.AnimatorListener {
        public C0347b() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
        }
    }

    public b(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = false;
        setBaselineAligned(false);
        this.f25389c = new C0347b();
        setLayoutAnimation(null);
    }

    public static float f(float f10, boolean z4, boolean z7) {
        int i10;
        if (z4 && z7) {
            return 1.0f;
        }
        if (z4) {
            i10 = (int) ((1.0f - f10) * 10.0f);
        } else {
            if (!z7) {
                return 1.0f;
            }
            i10 = (int) (f10 * 10.0f);
        }
        return i10 / 10.0f;
    }

    public static a h(ViewGroup.LayoutParams layoutParams) {
        if (!(layoutParams instanceof a)) {
            a aVar = new a(-2, -2);
            aVar.f25390a = false;
            return aVar;
        }
        a aVar2 = (a) layoutParams;
        a aVar3 = new a(aVar2);
        aVar3.f25390a = aVar2.f25390a;
        return aVar3;
    }

    @Override // miuix.appcompat.internal.view.menu.d.c
    public final boolean a(f fVar, int i10) {
        return this.f25388a.q(fVar, i10);
    }

    public boolean b(int i10) {
        View childAt = getChildAt(i10);
        childAt.clearAnimation();
        removeView(childAt);
        return true;
    }

    @Override // miuix.appcompat.internal.view.menu.i
    public final void c(miuix.appcompat.internal.view.menu.d dVar) {
        this.f25388a = dVar;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams != null && (layoutParams instanceof a);
    }

    public boolean d() {
        return false;
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    public void e() {
    }

    public final float g(float f10, boolean z4, boolean z7) {
        float collapsedHeight = getCollapsedHeight();
        if (z4 && z7) {
            f10 = ((double) f10) < 0.5d ? f10 * 2.0f : (1.0f - f10) * 2.0f;
        } else if (z7) {
            f10 = 1.0f - f10;
        }
        return f10 * collapsedHeight;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        a aVar = new a(-2, -2);
        aVar.f25390a = false;
        return aVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return h(layoutParams);
    }

    public abstract int getCollapsedHeight();

    @Nullable
    public /* bridge */ /* synthetic */ Ih.f getCurrentMaterial() {
        return null;
    }

    @Nullable
    public /* bridge */ /* synthetic */ g getMaterial() {
        return null;
    }

    public miuix.appcompat.internal.view.menu.action.a getPresenter() {
        return this.b;
    }

    public int getWindowAnimations() {
        return 0;
    }

    public a j(@NonNull View view) {
        a aVar = new a(-2, -2);
        aVar.f25390a = true;
        return aVar;
    }

    public boolean k() {
        return false;
    }

    public void l(int i10, float f10, boolean z4, boolean z7) {
        setAlpha(f(f10, z4, z7));
        float fG = g(f10, z4, z7);
        if (!z4 || !z7 || getTranslationY() != 0.0f) {
            setTranslationY(fG);
        }
        int i11 = 0;
        while (true) {
            b bVar = b.this;
            if (i11 >= bVar.getChildCount()) {
                return;
            }
            bVar.getChildAt(i11).setTranslationY(fG);
            i11++;
        }
    }

    public void m() {
    }

    public void n() {
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        miuix.appcompat.internal.view.menu.action.a aVar = this.b;
        if (aVar != null) {
            aVar.b();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b.n(false);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        if (getChildCount() == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(i10, i11);
        }
    }

    public abstract /* synthetic */ void setEnableBlur(boolean z4);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* bridge */ /* synthetic */ void setMaterial(@Nullable Ih.f fVar) {
    }

    public void setOverflowReserved(boolean z4) {
    }

    public void setPresenter(miuix.appcompat.internal.view.menu.action.a aVar) {
        this.b = aVar;
    }

    public abstract /* synthetic */ void setSupportBlur(boolean z4);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ LinearLayout.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return h(layoutParams);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* bridge */ /* synthetic */ void setMaterial(@Nullable g gVar) {
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final LinearLayout.LayoutParams generateDefaultLayoutParams() {
        a aVar = new a(-2, -2);
        aVar.f25390a = false;
        return aVar;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final LinearLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }
}
