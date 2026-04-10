package com.android.camera.preferences.tintcolor;

import A.B2;
import A.C0589l2;
import K2.j;
import Xe.m;
import Xe.u;
import Xe.w;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import com.android.camera.R;
import com.android.camera.data.data.o;
import com.android.camera.fragment.settings.common.TintColorFragment;
import com.android.camera.log.Log;
import com.android.camera.ui.color.ColorPickerView;
import f5.InterfaceC2335a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import vi.q;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 \u001e2\u00020\u00012\u00020\u0002:\u0001\u001eB1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u001aH\u0016J\u000e\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u0014J\u0006\u0010\u001d\u001a\u00020\u0016R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/android/camera/preferences/tintcolor/TintColorSelectorPreference;", "Landroidx/preference/Preference;", "Lmiuix/preference/PreferenceStyle;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "colorPickerView", "Lcom/android/camera/ui/color/ColorPickerView;", "colorPickListener", "Lcom/android/camera/ui/color/ColorPickListener;", "colorResData", "", "", "tintColorUpdater", "Lcom/android/camera/preferences/tintcolor/TintColorUpdater;", "onBindViewHolder", "", "holder", "Landroidx/preference/PreferenceViewHolder;", "isTouchAnimationEnable", "", "enabledCardStyle", "setTintColorUpdater", "release", "Companion", "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TintColorSelectorPreference extends Preference implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ColorPickerView f15861a;
    public final a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f15862c;
    public TintColorFragment d;

    public final class a implements InterfaceC2335a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f15863a;
        public final /* synthetic */ TintColorSelectorPreference b;

        public a(Context context, TintColorSelectorPreference tintColorSelectorPreference) {
            this.f15863a = context;
            this.b = tintColorSelectorPreference;
        }

        /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
        @Override // f5.InterfaceC2335a
        public final void a(int i10, int i11) {
            String strA = P3.a.a(i10);
            TintColorSelectorPreference tintColorSelectorPreference = this.b;
            int color = this.f15863a.getColor(((int[]) tintColorSelectorPreference.f15862c.get(i10))[i11]);
            TintColorFragment tintColorFragment = tintColorSelectorPreference.d;
            if (tintColorFragment != null) {
                tintColorFragment.mi(color, strA);
            }
            StringBuilder sbB = C0589l2.b(i10, i11, "group ", " item ", " picked, name: ");
            sbB.append(strA);
            Log.d("TintColorSelectorPreference", sbB.toString(), new Object[0]);
        }

        /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
        @Override // f5.InterfaceC2335a
        public final void b(int i10) {
            String strA = P3.a.a(i10);
            TintColorSelectorPreference tintColorSelectorPreference = this.b;
            int color = this.f15863a.getColor(((int[]) tintColorSelectorPreference.f15862c.get(i10))[2]);
            TintColorFragment tintColorFragment = tintColorSelectorPreference.d;
            if (tintColorFragment != null) {
                tintColorFragment.mi(color, strA);
            }
            Log.d("TintColorSelectorPreference", j.g(i10, "group ", " picked"), new Object[0]);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TintColorSelectorPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 12);
        l.f(context, "context");
    }

    @Override // vi.InterfaceC3562b
    public final boolean a() {
        return false;
    }

    @Override // vi.q
    public final boolean f() {
        return false;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v6, resolved type: B */
    /* JADX DEBUG: Multi-variable search result rejected for r5v4, resolved type: A */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.lang.Object, java.util.List] */
    @Override // androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder holder) {
        We.j jVar;
        l.f(holder, "holder");
        super.onBindViewHolder(holder);
        View viewFindViewById = holder.findViewById(R.id.color_picker);
        l.d(viewFindViewById, "null cannot be cast to non-null type com.android.camera.ui.color.ColorPickerView");
        ColorPickerView colorPickerView = (ColorPickerView) viewFindViewById;
        this.f15861a = colorPickerView;
        ?? colorResData = this.f15862c;
        int iX = o.x();
        l.f(colorResData, "colorResData");
        colorPickerView.f16879o = colorResData;
        colorPickerView.f16898y = 2;
        if (colorResData.isEmpty()) {
            jVar = new We.j(0, Integer.valueOf(colorPickerView.f16898y));
        } else {
            Object obj = colorPickerView.f16879o;
            if (obj == null) {
                l.n("colorResData");
                throw null;
            }
            int size = ((Collection) obj).size();
            int i10 = 0;
            loop1: while (true) {
                if (i10 >= size) {
                    jVar = new We.j(0, Integer.valueOf(colorPickerView.f16898y));
                    break;
                }
                ?? r10 = colorPickerView.f16879o;
                if (r10 == 0) {
                    l.n("colorResData");
                    throw null;
                }
                int length = ((int[]) r10.get(i10)).length - 1;
                for (int i11 = 0; i11 < length; i11++) {
                    Context context = colorPickerView.getContext();
                    ?? r13 = colorPickerView.f16879o;
                    if (r13 == 0) {
                        l.n("colorResData");
                        throw null;
                    }
                    if (iX == context.getColor(((int[]) r13.get(i10))[i11])) {
                        Log.d("ColorPickerView", B2.e(i10, i11, "group index is ", ", depth index is "), new Object[0]);
                        jVar = new We.j(Integer.valueOf(i10), Integer.valueOf(i11));
                        break loop1;
                    }
                }
                i10++;
            }
        }
        colorPickerView.f16878n0 = ((Number) jVar.f9910a).intValue();
        int iIntValue = ((Number) jVar.b).intValue();
        colorPickerView.f16880o0 = iIntValue;
        colorPickerView.k(colorPickerView.f16878n0, iIntValue, iX);
        Iterable iterable = (Iterable) colorResData;
        ArrayList arrayList = new ArrayList(m.y(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((int[]) it.next())[2]));
        }
        colorPickerView.f16877n = u.r0(arrayList);
        colorPickerView.h();
        if (colorPickerView.g(colorPickerView.f16878n0) != null) {
            colorPickerView.a((r0.left - colorPickerView.f16864g0) - colorPickerView.f16853W);
        }
        colorPickerView.invalidate();
        Log.d("ColorPickerView", B2.e(colorPickerView.f16878n0, colorPickerView.f16880o0, "groupIndex = ", " depthIndex = "), new Object[0]);
        ColorPickerView colorPickerView2 = this.f15861a;
        if (colorPickerView2 == null) {
            l.n("colorPickerView");
            throw null;
        }
        colorPickerView2.setColorPickListener(this.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public TintColorSelectorPreference(Context context, AttributeSet attributeSet, int i10) {
        int i11 = 0;
        attributeSet = (i10 & 2) != 0 ? null : attributeSet;
        l.f(context, "context");
        super(context, attributeSet, 0, R.attr.amj);
        this.f15862c = w.f10168a;
        setLayoutResource(R.layout.efs);
        Collection<int[]> collectionValues = P3.a.f6499a.values();
        l.e(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                m.E();
                throw null;
            }
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.v1()) {
                if (i11 >= 0) {
                    arrayList.add(obj);
                }
            } else if (i11 >= 1) {
            }
            i11 = i12;
        }
        this.f15862c = u.t0(arrayList);
        this.b = new a(context, this);
    }
}
