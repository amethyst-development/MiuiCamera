package miuix.appcompat.widget;

import Ih.f;
import Ih.g;
import Ih.h;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.BlurMaskFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatButton;
import miuix.animation.Folme;
import miuix.animation.FolmeEase;
import miuix.animation.IFolme;
import miuix.animation.base.AnimConfig;
import miuix.animation.listener.TransitionListener;
import miuix.animation.property.ColorProperty;
import miuix.smooth.SmoothContainerDrawable2;
import miuix.theme.token.MaterialDayNightToken;
import miuix.theme.token.MaterialToken;
import miuix.view.i;
import oh.C3113a;

/* JADX INFO: loaded from: classes6.dex */
public class Button extends AppCompatButton implements miuix.view.b {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final a f25555l = new a("btnTextColorInAnim");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f25556a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ColorStateList f25557c;

    @Nullable
    public final i d;

    @Nullable
    public g e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public f f25558f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public Rh.b f25559g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f25560h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AnimConfig f25561i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public IFolme f25562j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final c f25563k;

    public class a extends ColorProperty<Button> {
        @Override // miuix.animation.property.ColorProperty, miuix.animation.property.IIntValueProperty
        public final int getIntValue(Object obj) {
            return ((Button) obj).getCurrentTextColorInAnim();
        }

        @Override // miuix.animation.property.ColorProperty, miuix.animation.property.IIntValueProperty
        public final void setIntValue(Object obj, int i10) {
            Button button = (Button) obj;
            super.setIntValue(button, i10);
            button.setCurrentTextColorInAnim(i10);
        }
    }

    public class b extends TransitionListener {
        public b() {
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onComplete(Object obj) {
            super.onComplete(obj);
            Button.this.a();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean zN = bc.f.n();
            Button button = Button.this;
            button.f25562j = zN ? null : Folme.use((View) button);
        }
    }

    public class d implements i.a {
        public d() {
        }

        @Override // miuix.view.i.a
        public final boolean a() {
            return Button.this.f25556a;
        }

        @Override // miuix.view.i.a
        @Nullable
        public final f.b b(boolean z4) {
            Button button = Button.this;
            g gVar = button.e;
            if (gVar == null) {
                return null;
            }
            f fVarB = gVar.b(z4);
            f.b bVar = fVarB == null ? null : fVarB.f3797c;
            f fVarB2 = button.e.b(z4);
            f.c cVar = fVarB2 != null ? fVarB2.f3796a : null;
            if (bVar != null || cVar == null) {
                return bVar;
            }
            f.b bVar2 = new f.b();
            bVar2.f3816a = 0;
            bVar2.b = cVar;
            return bVar2;
        }

        @Override // miuix.view.i.a
        public final void d(boolean z4) {
        }

        @Override // miuix.view.i.a
        public final void e(boolean z4) {
            Button button = Button.this;
            button.f25560h = z4;
            Drawable background = button.getBackground();
            if (background != null) {
                if (background instanceof LayerDrawable) {
                    background = ((LayerDrawable) background).getDrawable(0);
                    if (background instanceof SmoothContainerDrawable2) {
                        background = ((SmoothContainerDrawable2) background).a();
                    }
                }
                if (background != null) {
                    background.setAlpha(button.f25560h ? 0 : 255);
                }
                button.invalidate();
            }
        }

        @Override // miuix.view.i.a
        @Nullable
        public final Drawable getBackground() {
            a aVar = Button.f25555l;
            Button.this.getClass();
            return null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Button(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, C3113a.c.buttonStyle);
    }

    public final void a() {
        ColorStateList colorStateList;
        if (this.f25562j == null || (colorStateList = this.f25557c) == null) {
            return;
        }
        super.setTextColor(colorStateList);
        this.f25557c = null;
    }

    public final void b() {
        boolean z4;
        boolean z7;
        Button button = this;
        g gVar = button.e;
        if (gVar == null) {
            return;
        }
        boolean z10 = button.f25556a;
        f fVarB = gVar.b(z10);
        button.f25558f = fVarB;
        if (fVarB == null || !Ih.d.a(getContext())) {
            button.i(false);
            button.setEnableBlur(false);
            Ih.c.a(this);
            return;
        }
        button.setEnableBlur(true);
        i iVar = button.d;
        if (iVar != null && button.f25558f.f3797c != null) {
            if (iVar.f26629g) {
                iVar.c();
                iVar.d();
            } else {
                iVar.c();
                button.i(true);
            }
        }
        f.a aVar = button.f25558f.e;
        if (aVar == null) {
            z4 = z10;
            Ih.c.a(this);
        } else if (Ih.d.f3794a.booleanValue()) {
            float f10 = getResources().getDisplayMetrics().density;
            z4 = z10;
            button = this;
            Ih.c.b(button, new float[]{(aVar.f3798a * f10) + 0.5f, aVar.b, aVar.f3799c, aVar.d, aVar.e, aVar.f3800f, (aVar.f3801g * f10) + 0.5f, aVar.f3802h, aVar.f3803i, aVar.f3804j, aVar.f3805k, aVar.f3806l, aVar.f3807m, aVar.f3808n, aVar.f3809o, aVar.f3810p, aVar.f3811q, aVar.f3812r, aVar.f3813s, aVar.f3814t, aVar.f3815u});
        } else {
            z4 = z10;
        }
        f fVar = button.f25558f;
        if (fVar == null) {
            return;
        }
        f.d dVar = fVar.d;
        if (dVar == null) {
            Rh.b bVar = button.f25559g;
            if (bVar == null || !bVar.f8303l) {
                return;
            }
            bVar.a(button, false);
            return;
        }
        Rh.b bVar2 = button.f25559g;
        if (bVar2 != null) {
            int i10 = dVar.f3818a;
            BlurMaskFilter.Blur blur = BlurMaskFilter.Blur.NORMAL;
            bVar2.b = new Rh.a(i10, i10, dVar.b, dVar.f3819c, dVar.d, dVar.e);
            bVar2.d(bVar2.d, bVar2.f8295a.getResources().getDisplayMetrics().density, bVar2.b);
            bVar2.f8303l = bVar2.f8298g > 0.0f;
            Rh.b bVar3 = button.f25559g;
            bVar3.a(button, bVar3.f8303l);
            return;
        }
        Context context = getContext();
        BlurMaskFilter.Blur blur2 = BlurMaskFilter.Blur.NORMAL;
        float f11 = dVar.b;
        float f12 = dVar.e;
        int i11 = dVar.f3818a;
        Rh.b bVar4 = new Rh.b(context, new Rh.a(i11, i11, f11, dVar.f3819c, dVar.d, f12), z4);
        button.f25559g = bVar4;
        Rh.a aVar2 = bVar4.b;
        if (aVar2 != null) {
            z7 = true;
            if (!aVar2.f8294g) {
                aVar2.f8294g = true;
            }
        } else {
            z7 = true;
        }
        if (bVar4.f8296c) {
            if (bVar4.f8303l != z7) {
                bVar4.a(button, z7);
            }
            Rh.b bVar5 = button.f25559g;
            if (bVar5.f8296c) {
                int i12 = bVar5.f8302k;
                float f13 = bVar5.e;
                float f14 = bVar5.f8297f;
                float f15 = bVar5.f8298g;
                Rh.a aVar3 = bVar5.b;
                h.b(this, i12, f13, f14, f15, aVar3.f8293f, aVar3.f8294g);
            }
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        if (this.f25562j == null) {
            super.drawableStateChanged();
            return;
        }
        int currentTextColor = getCurrentTextColor();
        super.drawableStateChanged();
        int currentTextColor2 = getCurrentTextColor();
        ColorStateList colorStateList = this.f25557c;
        if (colorStateList != null) {
            currentTextColor2 = colorStateList.getColorForState(getDrawableState(), this.f25557c.getDefaultColor());
        }
        if (currentTextColor != currentTextColor2) {
            this.b = currentTextColor;
            if (this.f25562j == null) {
                return;
            }
            if (this.f25557c == null) {
                this.f25557c = getTextColors();
            }
            this.f25562j.state().to(f25555l, Integer.valueOf(currentTextColor2), this.f25561i);
        }
    }

    @Nullable
    public f getCurrentMaterial() {
        return this.f25558f;
    }

    public int getCurrentTextColorInAnim() {
        return this.b;
    }

    @Nullable
    public g getMaterial() {
        return this.e;
    }

    @Override // miuix.view.b
    public final void i(boolean z4) {
        i iVar = this.d;
        if (iVar != null) {
            iVar.i(z4);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        b();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        IFolme iFolme = this.f25562j;
        if (iFolme != null) {
            iFolme.state().cancel();
        }
        removeCallbacks(this.f25563k);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        setMeasuredDimension(Math.min(getMaxWidth(), getMeasuredWidth()), getMeasuredHeight());
    }

    public void setCurrentTextColorInAnim(int i10) {
        if (this.f25562j == null || this.b == i10) {
            return;
        }
        this.b = i10;
        super.setTextColor(i10);
    }

    public void setEnableBlur(boolean z4) {
        i iVar = this.d;
        if (iVar != null) {
            iVar.e(z4);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setMaterial(@Nullable MaterialToken materialToken) {
        setMaterial(g.a(new MaterialDayNightToken(materialToken)));
    }

    public void setSupportBlur(boolean z4) {
        i iVar = this.d;
        if (iVar != null) {
            iVar.d = z4;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.TextView
    public void setTextColor(int i10) {
        IFolme iFolme = this.f25562j;
        if (iFolme != null) {
            iFolme.state().cancel();
            a();
        }
        super.setTextColor(i10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public Button(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f25560h = false;
        this.f25561i = new AnimConfig().setEase(FolmeEase.spring(1.0f, 0.35f)).addListeners(new b());
        c cVar = new c();
        this.f25563k = cVar;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3113a.m.MiuixButton, i10, C3113a.l.Widget_Button);
        this.f25556a = typedArrayObtainStyledAttributes.getBoolean(C3113a.m.MiuixButton_isLightTheme, true);
        typedArrayObtainStyledAttributes.recycle();
        if (Ih.d.f3794a.booleanValue()) {
            this.d = new i(context, this, false, false, new d());
            setSupportBlur(true);
        } else {
            this.d = null;
            this.f25560h = false;
        }
        post(cVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void setMaterial(@Nullable MaterialDayNightToken materialDayNightToken) {
        setMaterial(g.a(materialDayNightToken));
    }

    public void setMaterial(@Nullable f fVar) {
        setMaterial(new g(fVar));
    }

    public void setMaterial(@Nullable g gVar) {
        i iVar = this.d;
        if (iVar == null ? false : iVar.d) {
            if (gVar == null) {
                this.e = null;
                i(false);
                Ih.c.a(this);
            } else {
                this.e = gVar;
                b();
            }
        }
    }

    @Override // android.widget.TextView
    public void setTextColor(ColorStateList colorStateList) {
        IFolme iFolme = this.f25562j;
        if (iFolme != null) {
            iFolme.state().cancel();
            a();
        }
        super.setTextColor(colorStateList);
    }
}
