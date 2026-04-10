package com.android.camera.ui;

import A.E3;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import com.android.camera.R;
import com.android.camera.ui.AbstractC1571c;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.xiaomi.camera.basic.Global;
import java.util.ArrayList;
import java.util.List;
import s0.C3290b;
import s5.C3316a;
import s5.C3317b;

/* JADX INFO: loaded from: classes2.dex */
public class CombineSlideView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final K f16018a;
    public final View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FrameLayout f16019c;
    public final FrameLayout d;
    public final ColorImageView e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ColorImageView f16020f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f16021g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f16022h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f16023i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f16024j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f16025k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f16026l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f16027m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f16028n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f16029o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public AbstractC1571c.b f16030p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f16031q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public C3316a[] f16032r;

    public CombineSlideView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, -1, -1);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, E3.BaseHorizontalZoomView);
        boolean z4 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        AbstractC1571c.b bVar = AbstractC1571c.b.f16843a;
        this.f16030p = z4 ? AbstractC1571c.b.b : bVar;
        typedArrayObtainStyledAttributes.recycle();
        this.f16031q = Xb.I.b(context) || this.f16030p != bVar;
        this.f16025k = getResources().getDimensionPixelSize(R.dimen.dfz);
        this.f16026l = getResources().getDimensionPixelSize(R.dimen.d6b);
        this.f16027m = getResources().getDimensionPixelSize(R.dimen.dk2);
        this.f16028n = getResources().getDimensionPixelSize(R.dimen.dk0);
        this.f16029o = getResources().getDimensionPixelSize(R.dimen.dk1);
        K seekbarDecoration = MiThemeCompat.getImpl().getOperationSeekbar().getSeekbarDecoration(context);
        this.f16018a = seekbarDecoration;
        this.b = seekbarDecoration.g();
        this.f16019c = new FrameLayout(context);
        this.d = new FrameLayout(context);
        this.e = new ColorImageView(context);
        this.f16020f = new ColorImageView(context);
        this.f16019c.setId(R.id.layout_combine_left);
        this.d.setId(R.id.layout_combine_right);
        this.e.setId(R.id.combine_left_image);
        this.f16020f.setId(R.id.combine_right_image);
        this.e.setFocusable(false);
        this.f16020f.setFocusable(false);
        this.f16023i = C3290b.l();
        this.f16024j = getResources().getDimensionPixelSize(R.dimen.dhr);
        addView(this.b, new FrameLayout.LayoutParams(-2, -2));
        setLayoutType(this.f16030p);
        addView(this.e, new FrameLayout.LayoutParams(-2, -2));
        this.e.setVisibility(8);
        addView(this.f16019c, new FrameLayout.LayoutParams(-2, -2));
        this.f16019c.setVisibility(8);
        addView(this.f16020f, new FrameLayout.LayoutParams(-2, -2));
        this.f16020f.setVisibility(8);
        addView(this.d, new FrameLayout.LayoutParams(-2, -2));
        this.d.setVisibility(8);
    }

    private int[] getVisiableLeftAndRight() {
        C3316a[] c3316aArr = this.f16032r;
        if (c3316aArr == null) {
            return new int[]{0, 0};
        }
        int i10 = 0;
        int i11 = 0;
        for (C3316a c3316a : c3316aArr) {
            if (c3316a.f28240h) {
                int i12 = c3316a.d;
                int i13 = c3316a.f28239g;
                if (i12 == 1) {
                    i10 = i13;
                } else if (i12 == 2) {
                    i11 = i13;
                }
            }
        }
        return new int[]{i10 == 0 ? 0 : i10 + this.f16027m, i11 != 0 ? i11 + this.f16027m : 0};
    }

    public final ArrayList a(int i10) {
        C3316a c3316a;
        this.f16018a.e(i10);
        ArrayList arrayList = new ArrayList();
        if (this.e.getVisibility() == 0) {
            arrayList.add(this.e);
        } else if (this.f16019c.getVisibility() == 0) {
            int iIntValue = ((Integer) this.f16019c.getTag()).intValue();
            C3316a[] c3316aArr = this.f16032r;
            int length = c3316aArr.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    c3316a = null;
                    break;
                }
                c3316a = c3316aArr[i11];
                if (c3316a.f28236a == iIntValue) {
                    break;
                }
                i11++;
            }
            List<View> list = ((C3317b) c3316a).f28261q;
            if (list != null) {
                arrayList.addAll(list);
            }
        }
        if (this.f16020f.getVisibility() == 0) {
            arrayList.add(this.f16020f);
        }
        return arrayList;
    }

    @Override // android.view.View
    public final void announceForAccessibility(CharSequence charSequence) {
        this.b.announceForAccessibility(charSequence);
    }

    public final void b(J j10, float f10, C3316a... c3316aArr) {
        int i10;
        c();
        if (c3316aArr != null) {
            this.f16032r = c3316aArr;
            int length = c3316aArr.length;
            int i11 = 0;
            i10 = 0;
            while (i11 < length) {
                C3316a c3316a = c3316aArr[i11];
                if (this.f16031q) {
                    c3316a.d = c3316a.d == 2 ? 1 : 2;
                }
                int i12 = c3316a.f28241i;
                g(c3316a);
                i11++;
                i10 = i12;
            }
        } else {
            i10 = 0;
        }
        e();
        this.f16018a.a(j10, i10);
        this.f16018a.d(f10, false);
    }

    public final void c() {
        this.f16020f.setVisibility(8);
        this.e.setVisibility(8);
        this.f16019c.setVisibility(8);
        this.d.setVisibility(8);
        this.f16019c.removeAllViews();
        this.d.removeAllViews();
        this.f16021g = 0;
        this.f16022h = 0;
    }

    public final void d(int i10, float f10) {
        if (i10 == 0) {
            this.b.setAlpha(f10);
            return;
        }
        C3316a[] c3316aArr = this.f16032r;
        if (c3316aArr == null) {
            return;
        }
        for (C3316a c3316a : c3316aArr) {
            if (c3316a.f28236a == i10 && !(c3316a instanceof C3317b)) {
                (c3316a.d == 2 ? this.f16020f : this.e).setAlpha(f10);
                return;
            }
        }
    }

    public final void e() {
        if (this.f16023i == 0 || this.f16024j == 0) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.b.getLayoutParams();
        int[] visiableLeftAndRight = getVisiableLeftAndRight();
        if (this.f16030p != AbstractC1571c.b.f16843a) {
            marginLayoutParams.width = this.f16023i;
            int i10 = this.f16024j;
            int i11 = visiableLeftAndRight[0];
            int i12 = visiableLeftAndRight[1];
            marginLayoutParams.height = (i10 - i11) - i12;
            marginLayoutParams.topMargin = i11;
            marginLayoutParams.bottomMargin = i12;
            marginLayoutParams.setMarginStart(0);
            marginLayoutParams.setMarginEnd(0);
        } else {
            marginLayoutParams.height = this.f16024j;
            int i13 = this.f16023i;
            int i14 = visiableLeftAndRight[0];
            marginLayoutParams.width = (i13 - i14) - visiableLeftAndRight[1];
            marginLayoutParams.topMargin = 0;
            marginLayoutParams.bottomMargin = 0;
            marginLayoutParams.setMarginStart(i14);
            marginLayoutParams.setMarginEnd(visiableLeftAndRight[1]);
        }
        this.b.setLayoutParams(marginLayoutParams);
        j(visiableLeftAndRight);
    }

    public final void f(ColorImageView colorImageView, C3316a c3316a) {
        if (c3316a.b != 0) {
            String string = Global.getApplication().getString(c3316a.b);
            if (c3316a.e) {
                StringBuilder sbG = androidx.constraintlayout.core.a.g(string);
                sbG.append(c3316a.f28238f ? Global.getApplication().getString(R.string.et8) : Global.getApplication().getString(R.string.eqs));
                string = sbG.toString();
            }
            colorImageView.setContentDescription(string);
        }
        Drawable drawable = AppCompatResources.getDrawable(getContext(), c3316a.f28243k);
        if (c3316a.f28242j != 0 && c3316a.f28238f) {
            drawable = AppCompatResources.getDrawable(getContext(), c3316a.f28242j);
        }
        colorImageView.clearColorFilter();
        MiThemeCompat.getImpl().getOperationSeekbar().setSeekbarButtonBackground(colorImageView, c3316a);
        colorImageView.setImageDrawable(drawable);
        if (c3316a.f28236a == 7) {
            colorImageView.setAlpha(c3316a.f28238f ? 1.0f : 0.5f);
            colorImageView.setEnabled(c3316a.f28238f);
        } else if (c3316a.f28242j == 0) {
            int iA = Y.d.f10231c.a(R.color.top_config_color_mm, c3316a.f28245m);
            if (c3316a.f28238f) {
                iA = com.android.camera.data.data.o.x();
            }
            colorImageView.setColorFilter(Y.a.c(iA, true));
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void g(C3316a c3316a) {
        View view;
        int i10 = c3316a.d;
        FrameLayout frameLayout = i10 == 2 ? this.d : this.f16019c;
        ColorImageView colorImageView = i10 == 2 ? this.f16020f : this.e;
        int i11 = c3316a.f28239g;
        if (i10 == 2) {
            this.f16022h = i11;
        } else {
            this.f16021g = i11;
        }
        if (c3316a instanceof C3317b) {
            if (!c3316a.f28240h) {
                frameLayout.setVisibility(8);
                return;
            }
            colorImageView.setVisibility(8);
            View viewInflate = LayoutInflater.from(getContext()).inflate(((C3317b) c3316a).f28260p, (ViewGroup) null, false);
            frameLayout.removeAllViews();
            frameLayout.addView(viewInflate);
            frameLayout.setTag(Integer.valueOf(c3316a.f28236a));
            frameLayout.setVisibility(0);
            view = viewInflate;
        } else {
            if (!c3316a.f28240h) {
                colorImageView.setVisibility(8);
                return;
            }
            colorImageView.setVisibility(0);
            frameLayout.setTag(null);
            frameLayout.setVisibility(8);
            frameLayout.removeAllViews();
            f(colorImageView, c3316a);
            view = colorImageView;
        }
        view.setTag(c3316a);
        view.setRotation(c3316a.f28241i);
        view.setOnClickListener(c3316a.f28247o);
        C3316a.b bVar = c3316a.f28246n;
        if (bVar != null) {
            bVar.a(view);
            bVar.c(view);
        }
        int i12 = c3316a.b;
        if (i12 != 0) {
            String string = Global.getApplication().getString(i12);
            if (c3316a.e) {
                StringBuilder sbG = androidx.constraintlayout.core.a.g(string);
                sbG.append(c3316a.f28238f ? Global.getApplication().getString(R.string.et8) : Global.getApplication().getString(R.string.eqs));
                string = sbG.toString();
            }
            view.setContentDescription(string);
        }
    }

    public J getDrawAdapter() {
        return this.f16018a.i();
    }

    public View getSlideView() {
        return this.b;
    }

    public final void h(int i10, boolean z4) {
        C3316a[] c3316aArr = this.f16032r;
        if (c3316aArr == null) {
            return;
        }
        for (C3316a c3316a : c3316aArr) {
            if (c3316a.f28236a == i10 && !(c3316a instanceof C3317b)) {
                ColorImageView colorImageView = c3316a.d == 2 ? this.f16020f : this.e;
                if (z4 == c3316a.f28238f) {
                    return;
                }
                c3316a.f28238f = z4;
                f(colorImageView, c3316a);
            }
        }
    }

    public final void i(int i10, boolean z4) {
        if (this.f16032r == null) {
            return;
        }
        K k10 = this.f16018a;
        AbstractC1571c.a aVarI = k10 != null ? k10.i() : null;
        for (C3316a c3316a : this.f16032r) {
            if (c3316a.f28236a == i10) {
                c3316a.f28240h = z4;
                if (aVarI != null) {
                    c3316a.f28241i = aVarI.getRotate();
                }
                g(c3316a);
            }
        }
        e();
    }

    @Override // android.view.View
    public final boolean isEnabled() {
        return this.b.isEnabled();
    }

    public final void j(int[] iArr) {
        int i10 = iArr[0];
        if ((i10 == 0 || iArr[1] != 0) && (i10 != 0 || iArr[1] == 0)) {
            this.f16018a.b(0.0f);
        } else {
            this.f16018a.b((i10 > 0 ? -i10 : iArr[1]) / 2.0f);
        }
    }

    public final void k(float f10, boolean z4) {
        this.f16018a.d(f10, z4);
    }

    public final void l(boolean z4) {
        C3316a[] c3316aArr = this.f16032r;
        if (c3316aArr != null) {
            for (C3316a c3316a : c3316aArr) {
                c3316a.f28245m = z4;
                g(c3316a);
            }
        }
        K k10 = this.f16018a;
        if (k10 != null) {
            k10.h(z4);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i10, int i11, int i12, int i13) {
        int childCount = getChildCount();
        if (childCount == 0) {
            return;
        }
        int[] visiableLeftAndRight = getVisiableLeftAndRight();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            int measuredWidth = childAt.getMeasuredWidth();
            int measuredHeight = childAt.getMeasuredHeight();
            AbstractC1571c.b bVar = this.f16030p;
            if (bVar == AbstractC1571c.b.f16844c) {
                if (childAt == this.e || childAt == this.f16019c) {
                    int i15 = this.f16025k;
                    int i16 = this.f16027m;
                    childAt.layout(i15, i16, measuredWidth + i15, measuredHeight + i16);
                } else if (childAt == this.f16020f || childAt == this.d) {
                    int i17 = this.f16025k;
                    int i18 = this.f16024j;
                    int i19 = this.f16027m;
                    childAt.layout(i17, (i18 - i19) - measuredHeight, measuredWidth + i17, i18 - i19);
                } else if (childAt == this.b) {
                    childAt.layout(0, visiableLeftAndRight[0], this.f16023i, this.f16024j - visiableLeftAndRight[1]);
                    j(visiableLeftAndRight);
                }
            } else if (bVar == AbstractC1571c.b.b) {
                if (childAt == this.e || childAt == this.f16019c) {
                    int i20 = this.f16026l;
                    int i21 = this.f16027m;
                    childAt.layout(i20, i21, measuredWidth + i20, measuredHeight + i21);
                } else if (childAt == this.f16020f || childAt == this.d) {
                    int i22 = this.f16026l;
                    int i23 = this.f16024j;
                    int i24 = this.f16027m;
                    childAt.layout(i22, (i23 - i24) - measuredHeight, measuredWidth + i22, i23 - i24);
                } else if (childAt == this.b) {
                    childAt.layout(0, visiableLeftAndRight[0], this.f16023i, this.f16024j - visiableLeftAndRight[1]);
                    j(visiableLeftAndRight);
                }
            } else if (childAt == this.e || childAt == this.f16019c) {
                int i25 = this.f16027m;
                int i26 = this.f16024j;
                int i27 = this.f16028n;
                childAt.layout(i25, (i26 - i27) - measuredHeight, measuredWidth + i25, i26 - i27);
            } else if (childAt == this.f16020f || childAt == this.d) {
                int i28 = this.f16023i;
                int i29 = this.f16027m;
                int i30 = (i28 - i29) - measuredWidth;
                int i31 = this.f16024j;
                int i32 = this.f16028n;
                childAt.layout(i30, (i31 - i32) - measuredHeight, i28 - i29, i31 - i32);
            } else if (childAt == this.b) {
                childAt.layout(visiableLeftAndRight[0], 0, this.f16023i - visiableLeftAndRight[1], this.f16024j);
                j(visiableLeftAndRight);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        AbstractC1571c.b bVar = this.f16030p;
        AbstractC1571c.b bVar2 = AbstractC1571c.b.f16843a;
        if ((bVar != bVar2 ? View.MeasureSpec.getMode(i11) : View.MeasureSpec.getMode(i10)) != 1073741824) {
            super.onMeasure(i10, i11);
        } else {
            int size = View.MeasureSpec.getSize(i10);
            int size2 = View.MeasureSpec.getSize(i11);
            setMeasuredDimension(size, size2);
            if (this.f16030p != bVar2) {
                this.f16024j = size2;
                if (size <= 0) {
                    size = getResources().getDimensionPixelSize(R.dimen.d6d);
                }
                this.f16023i = size;
            } else {
                this.f16023i = size;
                if (size2 <= 0) {
                    size2 = getResources().getDimensionPixelSize(R.dimen.dhr);
                }
                this.f16024j = size2;
            }
        }
        int childCount = getChildCount();
        if (childCount == 0) {
            return;
        }
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (childAt == this.e || childAt == this.f16019c) {
                childAt.measure(this.f16021g, this.f16029o);
            } else if (childAt == this.f16020f || childAt == this.d) {
                childAt.measure(this.f16022h, this.f16029o);
            } else if (childAt == this.b) {
                int[] visiableLeftAndRight = getVisiableLeftAndRight();
                if (this.f16030p != bVar2) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(this.f16023i, 1073741824), View.MeasureSpec.makeMeasureSpec((this.f16024j - visiableLeftAndRight[0]) - visiableLeftAndRight[1], 1073741824));
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec((this.f16023i - visiableLeftAndRight[0]) - visiableLeftAndRight[1], 1073741824), View.MeasureSpec.makeMeasureSpec(this.f16024j, 1073741824));
                }
            }
        }
    }

    @Override // android.view.View
    public void setContentDescription(CharSequence charSequence) {
        super.setContentDescription(charSequence);
        K k10 = this.f16018a;
        if (k10 != null) {
            k10.setContentDescription(charSequence);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z4) {
        this.b.setEnabled(z4);
        if (this.e.getVisibility() == 0) {
            this.e.setEnabled(z4);
        } else if (this.f16019c.getVisibility() == 0) {
            this.f16019c.setEnabled(z4);
        }
        if (this.f16020f.getVisibility() == 0) {
            this.f16020f.setEnabled(z4);
        } else if (this.d.getVisibility() == 0) {
            this.d.setEnabled(z4);
        }
    }

    public void setLayoutType(AbstractC1571c.b bVar) {
        this.f16030p = bVar;
        this.f16023i = 0;
        this.f16024j = 0;
        this.f16018a.c(bVar);
        AbstractC1571c.b bVar2 = this.f16030p;
        boolean z4 = this.f16031q;
        boolean z7 = Xb.I.b(getContext()) || bVar2 != AbstractC1571c.b.f16843a;
        this.f16031q = z7;
        if (z4 == z7 || this.f16032r == null) {
            return;
        }
        c();
        for (C3316a c3316a : this.f16032r) {
            int i10 = 2;
            if (c3316a.d == 2) {
                i10 = 1;
            }
            c3316a.d = i10;
            g(c3316a);
        }
    }

    public void setListener(@NonNull AbstractC1571c.e eVar) {
        this.f16018a.f(eVar);
    }

    public void setRotate(int i10) {
        this.f16018a.e(i10);
    }
}
