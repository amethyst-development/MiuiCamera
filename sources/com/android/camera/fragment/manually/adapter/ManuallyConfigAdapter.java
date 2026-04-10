package com.android.camera.fragment.manually.adapter;

import A.B2;
import A.C0589l2;
import A.C0644w3;
import A.X;
import A3.H2;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.TtsSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.StringRes;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.recyclerview.widget.RecyclerView;
import b0.A0;
import b0.B0;
import b0.C1299g0;
import b0.C1301h0;
import b0.C1311m0;
import b0.D0;
import b0.E0;
import b0.F0;
import b0.U0;
import com.android.camera.R;
import com.android.camera.data.data.o;
import com.android.camera.data.data.r;
import com.android.camera.fragment.CommonRecyclerViewHolder;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.MiThemeCompat;
import g6.C2634a;
import i2.C2751g;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public class ManuallyConfigAdapter extends RecyclerView.Adapter<CommonRecyclerViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View.OnClickListener f14335a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<C2751g> f14336c;

    @StringRes
    public int d;
    public boolean e;

    public static class PadItemPadding extends RecyclerView.ItemDecoration {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f14337a;
        public final int b;

        public PadItemPadding(Context context) {
            if (context != null) {
                this.f14337a = context.getResources().getDimensionPixelSize(R.dimen.d5w);
                this.b = context.getResources().getDimensionPixelSize(R.dimen.d5v);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            int itemCount = recyclerView.getAdapter().getItemCount();
            if (C3290b.U()) {
                int i10 = itemCount - 1;
                int i11 = this.f14337a;
                int i12 = childAdapterPosition == i10 ? 0 : i11;
                if (childAdapterPosition == 0) {
                    i11 = 0;
                }
                rect.set(this.b, i12, 0, i11);
            }
        }
    }

    public ManuallyConfigAdapter(int i10, View.OnClickListener onClickListener, List<C2751g> list) {
        this.b = i10;
        this.f14335a = onClickListener;
        this.f14336c = list;
    }

    public static void e(boolean z4, ArrayList arrayList, int i10, int i11) {
        int i12;
        int iMax;
        int i13;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int iF = X.f(R.dimen.d7t);
        Log.d("ManuallyConfigAdapter", B2.e(i11, iF, "totalWidth : ", ",recyclerviewMargin is "), new Object[0]);
        int i14 = 0;
        int i15 = 0;
        for (int i16 = 0; i16 < arrayList.size(); i16++) {
            int i17 = ((C2751g) arrayList.get(i16)).f22574a;
            if (i17 > i14) {
                i14 = i17;
            }
            i15 += i17;
        }
        if (i10 == 0) {
            int size = ((i11 - i15) - (i14 - ((C2751g) H2.f(1, arrayList)).f22574a)) / (arrayList.size() - 1);
            Locale locale = Locale.ENGLISH;
            Log.d("ManuallyConfigAdapter", C0644w3.k(C0589l2.b(i10, i14, "degree :", ", max design size : ", ", total width : "), i15, ", avg margin : ", size, "."), new Object[0]);
            int i18 = 0;
            while (i18 < arrayList.size()) {
                C2751g c2751g = (C2751g) arrayList.get(i18);
                int i19 = i14 - c2751g.f22574a;
                int i20 = i18 == 0 ? iF : size - (i14 - ((C2751g) arrayList.get(i18 - 1)).f22574a);
                if (i20 < 0) {
                    i13 = 0;
                    Log.w("ManuallyConfigAdapter", "total width too short to layout item.", new Object[0]);
                    i20 = 0;
                } else {
                    i13 = 0;
                }
                c2751g.f22578h = i13;
                c2751g.f22577g = i13;
                c2751g.f22576f = i13;
                if (z4) {
                    c2751g.d = i13;
                    c2751g.e = i20;
                } else {
                    c2751g.e = i13;
                    c2751g.d = i20;
                }
                c2751g.f22575c = i14;
                if (MiThemeCompat.getImpl().getOperationManual().supportLCDetail()) {
                    c2751g.b = i14;
                } else {
                    c2751g.b = i14 + i20;
                }
                c2751g.f22579i = i10;
                Locale locale2 = Locale.ENGLISH;
                Log.d("ManuallyConfigAdapter", X.g(i19, i20, "item padding : ", ", margin : ", "."), new Object[0]);
                i18++;
            }
            return;
        }
        if (i10 != 180) {
            int size2 = (i11 - (arrayList.size() * i14)) / (arrayList.size() - 1);
            Locale locale3 = Locale.ENGLISH;
            int i21 = 0;
            Log.d("ManuallyConfigAdapter", C0644w3.k(C0589l2.b(i10, i14, "degree :", ", max design size : ", ", total width : "), i15, ", avg margin : ", size2, "."), new Object[0]);
            for (int i22 = 0; i22 < arrayList.size(); i22++) {
                C2751g c2751g2 = (C2751g) arrayList.get(i22);
                c2751g2.f22577g = i21;
                c2751g2.d = i21;
                c2751g2.e = i21;
                c2751g2.f22575c = i14;
                c2751g2.b = i14;
                if (z4) {
                    c2751g2.f22578h = i10 == 90 ? 0 : C3290b.A() - i14;
                } else {
                    c2751g2.f22578h = i10 == 90 ? C3290b.A() - i14 : 0;
                }
                c2751g2.f22576f = size2;
                c2751g2.f22579i = i10;
                Locale locale4 = Locale.ENGLISH;
                i21 = 0;
                Log.d("ManuallyConfigAdapter", K2.j.g(size2, "margin : ", "."), new Object[0]);
            }
            return;
        }
        int i23 = i14 - ((C2751g) arrayList.get(0)).f22574a;
        int size3 = ((i11 - i15) - i23) / (arrayList.size() - 1);
        Locale locale5 = Locale.ENGLISH;
        Log.d("ManuallyConfigAdapter", C0644w3.k(C0589l2.b(i10, i14, "degree :", ", max design size : ", ", total width : "), i15, ", avg margin : ", size3, "."), new Object[0]);
        int i24 = 0;
        while (i24 < arrayList.size()) {
            C2751g c2751g3 = (C2751g) arrayList.get(i24);
            int i25 = i14 - c2751g3.f22574a;
            int i26 = i24 == 0 ? -Math.min(iF, i25) : 0;
            if (i24 == arrayList.size() - 1) {
                iMax = i23;
                i12 = 0;
            } else {
                i12 = 0;
                iMax = Math.max(0, size3 - (i14 - ((C2751g) arrayList.get(i24 + 1)).f22574a));
            }
            c2751g3.f22578h = i12;
            if (z4) {
                c2751g3.d = i12;
                c2751g3.e = iMax;
            } else {
                c2751g3.e = i12;
                c2751g3.d = iMax;
            }
            c2751g3.f22577g = i26;
            c2751g3.f22575c = i14;
            if (MiThemeCompat.getImpl().getOperationManual().supportLCDetail()) {
                c2751g3.b = iMax + i14;
            } else {
                c2751g3.b = iMax + i14;
            }
            c2751g3.f22576f = 0;
            c2751g3.f22579i = i10;
            Locale locale6 = Locale.ENGLISH;
            Log.d("ManuallyConfigAdapter", X.g(i25, i26, "item padding : ", ", margin : ", "."), new Object[0]);
            i24++;
        }
    }

    public static void f(ImageView imageView, TextView textView, TextView textView2, boolean z4, boolean z7, boolean z10, int i10, Drawable drawable, Drawable drawable2) {
        imageView.setVisibility(z4 ? 0 : 8);
        float f10 = z10 ? 0.36f : 1.0f;
        if (!z7 || z10) {
            drawable = drawable2;
        }
        boolean zEquals = drawable.getConstantState().equals(imageView.getDrawable().getConstantState());
        if (imageView.getVisibility() == 0 && !zEquals) {
            imageView.setImageDrawable(drawable);
        }
        if (f10 != textView2.getAlpha()) {
            textView2.setAlpha(f10);
            textView.setAlpha(f10);
            imageView.setAlpha(f10);
        }
        textView.setTextColor(z7 ? i10 : -1);
        textView.setActivated(z7);
        if (!z7) {
            i10 = -1;
        }
        textView2.setTextColor(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<C2751g> list = this.f14336c;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: com.android.camera.data.data.c */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean isProParamAutoMode(com.android.camera.data.data.c cVar) {
        if ((cVar instanceof B0) || (cVar instanceof C1301h0) || (cVar instanceof C1299g0)) {
            return false;
        }
        if (cVar instanceof D0) {
            return ((D0) cVar).j();
        }
        if ((cVar instanceof C1311m0) || (cVar instanceof E0) || (cVar instanceof U0) || (cVar instanceof A0) || (cVar instanceof F0)) {
            return ((r) cVar).a();
        }
        int i10 = this.b;
        return cVar.getComponentValue(i10).equals(cVar.getDefaultValue(i10));
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v3, resolved type: com.android.camera.data.data.c */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @SuppressLint({"ResourceType"})
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i10) {
        CharSequence charSequenceB;
        ImageView imageView;
        boolean z4;
        int i11;
        CommonRecyclerViewHolder commonRecyclerViewHolder = (CommonRecyclerViewHolder) viewHolder;
        C2751g c2751g = this.f14336c.get(i10);
        if (!this.e) {
            View view = commonRecyclerViewHolder.itemView;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(c2751g.b, c2751g.f22575c);
            view.setPadding(c2751g.d, view.getPaddingTop(), c2751g.e, view.getPaddingBottom());
            layoutParams.setMarginStart(c2751g.f22577g);
            layoutParams.topMargin = c2751g.f22578h;
            layoutParams.setMarginEnd(c2751g.f22576f);
            view.setLayoutParams(layoutParams);
            view.setRotation(c2751g.f22579i);
        }
        com.android.camera.data.data.c cVar = c2751g.f22580j;
        M.i.j(0.98f, commonRecyclerViewHolder.itemView);
        commonRecyclerViewHolder.itemView.setOnClickListener(this.f14335a);
        commonRecyclerViewHolder.itemView.setTag(cVar);
        LinearLayout linearLayout = (LinearLayout) commonRecyclerViewHolder.getView(R.id.manually_item_layout);
        TextView textView = (TextView) commonRecyclerViewHolder.getView(R.id.manually_item_value);
        C2634a.d(textView, MiThemeCompat.getImpl().getOperationCommon().getCustomFont());
        ImageView imageView2 = (ImageView) commonRecyclerViewHolder.getView(R.id.manually_item_value_image);
        TextView textView2 = (TextView) commonRecyclerViewHolder.getView(R.id.manually_item_key);
        C2634a.d(textView2, MiThemeCompat.getImpl().getOperationCommon().getCustomFont());
        int iX = o.x();
        Drawable drawable = AppCompatResources.getDrawable(commonRecyclerViewHolder.itemView.getContext(), R.drawable.ic_professional_parameter_auto_normal);
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        Drawable drawable2 = AppCompatResources.getDrawable(commonRecyclerViewHolder.itemView.getContext(), R.drawable.ic_professional_parameter_auto_normal);
        if (drawable2 != null) {
            drawable2.setColorFilter(Y.a.e(iX, true));
            drawable2.setBounds(0, 0, drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight());
        }
        boolean zDisableUpdate = cVar.disableUpdate();
        boolean z7 = cVar.getDisplayTitleString() == this.d;
        int displayTitleString = cVar.getDisplayTitleString();
        int i12 = this.b;
        if (displayTitleString > 0) {
            textView2.setText(cVar.getDisplayTitleString());
            if (cVar.disableUpdate() && !cVar.mIsKeepValueWhenDisabled) {
                if (!(cVar instanceof C1311m0) && !(cVar instanceof A0) && !(cVar instanceof F0)) {
                    commonRecyclerViewHolder.itemView.setEnabled(false);
                    linearLayout.setVisibility(0);
                    textView.setText(cVar.getDefaultValueDisplayString(i12));
                    f(imageView2, textView, textView2, isProParamAutoMode(cVar), z7, zDisableUpdate, iX, drawable2, drawable);
                    return;
                }
                r rVar = (r) cVar;
                commonRecyclerViewHolder.itemView.setEnabled(true);
                linearLayout.setVisibility(0);
                textView.setText(rVar.b(i12));
                f(imageView2, textView, textView2, rVar.a(), z7, zDisableUpdate, iX, drawable2, drawable);
                return;
            }
            commonRecyclerViewHolder.itemView.setEnabled(true);
        }
        if (linearLayout.getVisibility() != 0) {
            linearLayout.setVisibility(0);
        }
        View view2 = commonRecyclerViewHolder.itemView;
        boolean zEquals = cVar.getComponentValue(i12).equals(cVar.getDefaultValue(i12));
        switch (cVar.getDisplayTitleString()) {
            case R.string.g5x /* 2132020073 */:
                C1311m0 c1311m0 = (C1311m0) cVar;
                charSequenceB = ((zEquals && c1311m0.f21876n0) || !c1311m0.mIsDisplayStringFromResourceId) ? c1311m0.b(i12) : view2.getResources().getString(c1311m0.getValueDisplayString(i12));
                break;
            case R.string.g70 /* 2132020174 */:
                D0 d02 = (D0) cVar;
                charSequenceB = (!zEquals || !d02.j()) ? !cVar.mIsDisplayStringFromResourceId ? cVar.getValueDisplayStringNotFromResource(i12) : view2.getResources().getString(cVar.getValueDisplayString(i12)) : d02.h(d02.f11195k);
                break;
            case R.string.g_d /* 2132020335 */:
                F0 f02 = (F0) cVar;
                charSequenceB = (!zEquals || !f02.e) ? !f02.mIsDisplayStringFromResourceId ? f02.getValueDisplayStringNotFromResource(i12) : view2.getResources().getString(f02.getValueDisplayString(i12)) : Integer.valueOf(f02.d) + "";
                break;
            case R.string.g_w /* 2132020370 */:
            case R.string.gbw /* 2132020553 */:
            case R.string.gbx /* 2132020555 */:
                charSequenceB = cVar.getValueDisplayStringNotFromResource(i12);
                break;
            case R.string.gd6 /* 2132020638 */:
                U0 u02 = (U0) cVar;
                charSequenceB = !u02.f11234a ? u02.getValueDisplayStringNotFromResource(i12) : Integer.valueOf(u02.b) + "K";
                break;
            case R.string.geb /* 2132020734 */:
                A0 a02 = (A0) cVar;
                charSequenceB = (!zEquals || !a02.e) ? !a02.mIsDisplayStringFromResourceId ? a02.getValueDisplayStringNotFromResource(i12) : view2.getResources().getString(a02.getValueDisplayString(i12)) : a02.b(i12) + "";
                break;
            case R.string.gf7 /* 2132020789 */:
                charSequenceB = !zEquals ? view2.getResources().getString(R.string.gee) : view2.getResources().getString(R.string.gec);
                break;
            default:
                charSequenceB = "";
                break;
        }
        if (TextUtils.isEmpty(charSequenceB)) {
            if (cVar.getDisplayTitleString() != R.string.gf7) {
                textView.setText("");
            } else if (cVar.disableUpdate()) {
                textView.setText(commonRecyclerViewHolder.itemView.getContext().getString(R.string.ged));
            } else {
                textView.setText(com.android.camera.data.data.h.x(commonRecyclerViewHolder.itemView.getContext(), Integer.parseInt(cVar.getComponentValue(i12))));
            }
            textView.setVisibility(8);
            int valueSelectedDrawable = cVar.getValueSelectedDrawable(i12);
            int valueSelectedShadowDrawable = cVar.getValueSelectedShadowDrawable(i12);
            if (valueSelectedDrawable == -1 || valueSelectedShadowDrawable == -1) {
                return;
            }
            imageView2.setVisibility(0);
            imageView2.setActivated(z7);
            textView.setBackground(null);
        } else {
            textView.setVisibility(0);
            textView.setText(charSequenceB);
        }
        String string = cVar.getContentDescriptionString() > 0 ? commonRecyclerViewHolder.itemView.getContext().getString(cVar.getContentDescriptionString()) : textView2.getText().toString();
        String string2 = textView.getText().toString();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) string);
        spannableStringBuilder.append((CharSequence) " ");
        try {
            i11 = iX;
            try {
                TtsSpan ttsSpanBuild = new TtsSpan.CardinalBuilder().setNumber(Long.parseLong(string2)).build();
                SpannableString spannableString = new SpannableString(string2);
                z4 = z7;
                imageView = imageView2;
                try {
                    spannableString.setSpan(ttsSpanBuild, 0, string2.length(), 33);
                    spannableStringBuilder2.append((CharSequence) spannableString);
                    spannableStringBuilder.append((CharSequence) spannableString);
                } catch (NumberFormatException unused) {
                    spannableStringBuilder.append((CharSequence) string2);
                }
            } catch (NumberFormatException unused2) {
                imageView = imageView2;
                z4 = z7;
            }
        } catch (NumberFormatException unused3) {
            imageView = imageView2;
            z4 = z7;
            i11 = iX;
        }
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) commonRecyclerViewHolder.itemView.getContext().getString(R.string.esq));
        commonRecyclerViewHolder.itemView.setContentDescription(spannableStringBuilder);
        textView.setContentDescription(spannableStringBuilder2);
        textView2.setContentDescription(string);
        boolean zIsProParamAutoMode = isProParamAutoMode(cVar);
        if (zDisableUpdate) {
            commonRecyclerViewHolder.itemView.setEnabled(false);
        }
        f(imageView, textView, textView2, zIsProParamAutoMode, z4, zDisableUpdate, i11, drawable2, drawable);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new CommonRecyclerViewHolder(androidx.appcompat.widget.a.d(viewGroup, R.layout.ebx, viewGroup, false));
    }
}
