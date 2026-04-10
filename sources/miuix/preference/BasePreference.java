package miuix.preference;

import Zh.d;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import vi.C3560A;
import vi.g;
import vi.q;
import vi.r;
import vi.s;

/* JADX INFO: loaded from: classes6.dex */
public class BasePreference extends Preference implements q, g, r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f26221a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f26222c;
    public boolean d;
    public int e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public BasePreference(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        h(attributeSet);
    }

    @Override // vi.InterfaceC3562b
    public boolean a() {
        return this.b;
    }

    @Override // vi.r
    public final int b() {
        return this.e;
    }

    @Override // vi.g
    public final boolean c() {
        return this.d;
    }

    @Override // vi.q
    public boolean f() {
        return this.f26222c;
    }

    public final void h(AttributeSet attributeSet) {
        int i10 = d.i(s.preferenceCardStyleEnable, getContext(), 1);
        boolean z4 = i10 == 2 || (Ec.a.j() > 1 && i10 == 1);
        if (attributeSet == null) {
            this.f26221a = true;
            this.b = true;
            this.f26222c = z4;
            this.d = true;
            this.e = 0;
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C3560A.BasePreference);
        this.f26221a = typedArrayObtainStyledAttributes.getBoolean(C3560A.BasePreference_clickable, true);
        this.b = typedArrayObtainStyledAttributes.getBoolean(C3560A.BasePreference_touchAnimationEnable, true);
        this.f26222c = typedArrayObtainStyledAttributes.getBoolean(C3560A.BasePreference_cardEnable, z4);
        this.d = typedArrayObtainStyledAttributes.getBoolean(C3560A.BasePreference_accessibilityEnable, true);
        this.e = typedArrayObtainStyledAttributes.getInteger(C3560A.BasePreference_groupItemType, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public void onBindViewHolder(@NonNull PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        preferenceViewHolder.itemView.setClickable(this.f26221a);
    }

    public BasePreference(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        h(attributeSet);
    }
}
