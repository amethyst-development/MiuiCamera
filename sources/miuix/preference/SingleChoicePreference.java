package miuix.preference;

import Zh.d;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.view.ViewCompat;
import androidx.preference.PreferenceViewHolder;
import com.xiaomi.microfilm.vlog.vv.s;
import miuix.preference.SingleChoicePreferenceCategory;
import miuix.view.HapticCompat;
import miuix.view.g;
import oh.C3113a;
import vi.C;
import vi.C3560A;
import vi.InterfaceC3562b;
import vi.i;
import vi.u;
import vi.v;

/* JADX INFO: loaded from: classes6.dex */
public class SingleChoicePreference extends BaseCheckBoxPreference implements Checkable, InterfaceC3562b, i {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f26342f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public SingleChoicePreferenceCategory.a f26343g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public View f26344h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f26345i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f26346j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Context f26347k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f26348l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public s f26349m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public CompoundButton f26350n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f26351o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f26352p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f26353q;

    /* JADX WARN: Illegal instructions before constructor call */
    public SingleChoicePreference(Context context, AttributeSet attributeSet) {
        int i10 = vi.s.singleChoicePreferenceStyle;
        boolean z4 = false;
        super(context, attributeSet, i10, 0);
        this.f26352p = true;
        this.f26347k = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3560A.ChoicePreference, i10, 0);
        this.f26345i = typedArrayObtainStyledAttributes.getString(C3560A.ChoicePreference_android_value);
        int i11 = d.i(vi.s.preferenceCardStyleEnable, context, 1);
        this.f26348l = i11;
        if (i11 == 2 || (Ec.a.j() > 1 && i11 == 1)) {
            z4 = true;
        }
        this.f26346j = z4;
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // miuix.preference.BaseCheckBoxPreference, vi.InterfaceC3562b
    public final boolean a() {
        return -1 == this.f26348l || this.f26346j;
    }

    @Override // androidx.preference.Preference
    public final boolean callChangeListener(Object obj) {
        SingleChoicePreferenceCategory.a aVar = this.f26343g;
        boolean z4 = (aVar != null ? aVar.a(this, obj) : true) && super.callChangeListener(obj);
        if (!z4 && this.f26342f) {
            this.f26342f = false;
        }
        return z4;
    }

    @Override // vi.i
    public final void e(int i10) {
        if (this.f26346j) {
            return;
        }
        int dimension = i10 + ((int) this.f26347k.getResources().getDimension(u.miuix_preference_item_margin_start));
        ((LayerDrawable) this.f26344h.getBackground()).setLayerInset(0, dimension, 0, dimension, 0);
        Drawable foreground = this.f26344h.getForeground();
        if (foreground instanceof LayerDrawable) {
            ((LayerDrawable) foreground).setLayerInset(0, dimension, 0, dimension, 0);
        }
    }

    @Override // androidx.preference.Preference
    public final void notifyChanged() {
        super.notifyChanged();
        int i10 = this.f26353q;
        if (i10 > 0) {
            this.f26353q = i10 - 1;
        }
        this.f26351o = true;
        SingleChoicePreferenceCategory.a aVar = this.f26343g;
        if (aVar != null) {
            aVar.b(this);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v4, resolved type: android.view.View */
    /* JADX DEBUG: Multi-variable search result rejected for r1v3, resolved type: android.view.View */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // miuix.preference.BaseCheckBoxPreference, androidx.preference.CheckBoxPreference, androidx.preference.Preference
    public final void onBindViewHolder(@NonNull PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        View view = preferenceViewHolder.itemView;
        this.f26344h = view;
        if (!(-1 == this.f26348l) && !this.f26346j) {
            Context context = getContext();
            int i10 = d.d(getContext(), C3113a.c.isLightTheme, true) ? v.miuix_preference_single_choice_foregorund_light : v.miuix_preference_single_choice_foregorund_dark;
            Drawable drawable = ResourcesCompat.getDrawable(context.getResources(), v.miuix_preference_single_choice_background, context.getTheme());
            Drawable drawable2 = ResourcesCompat.getDrawable(context.getResources(), i10, context.getTheme());
            view.setBackground(drawable);
            view.setForeground(drawable2);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f26344h.getLayoutParams();
            marginLayoutParams.setMargins(marginLayoutParams.leftMargin, 0, marginLayoutParams.rightMargin, (int) (context.getResources().getDisplayMetrics().density * 12.0f));
        }
        View viewFindViewById = view.findViewById(R.id.title);
        if (viewFindViewById instanceof Checkable) {
            ((Checkable) viewFindViewById).setChecked(isChecked());
        }
        View viewFindViewById2 = view.findViewById(R.id.summary);
        if (viewFindViewById2 instanceof Checkable) {
            ((Checkable) viewFindViewById2).setChecked(isChecked());
        }
        View viewFindViewById3 = view.findViewById(R.id.checkbox);
        if (viewFindViewById3 != null && (viewFindViewById3 instanceof CompoundButton) && isChecked()) {
            CompoundButton compoundButton = (CompoundButton) viewFindViewById3;
            this.f26350n = compoundButton;
            boolean z4 = this.f26342f;
            Drawable buttonDrawable = compoundButton.getButtonDrawable();
            if (buttonDrawable instanceof StateListDrawable) {
                Drawable current = buttonDrawable.getCurrent();
                if (current instanceof AnimatedVectorDrawable) {
                    AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) current;
                    if (z4) {
                        if (animatedVectorDrawable.isRunning()) {
                            animatedVectorDrawable.stop();
                            animatedVectorDrawable.reset();
                        }
                        animatedVectorDrawable.start();
                    } else if (!animatedVectorDrawable.isRunning()) {
                        if (this.f26353q <= 0 && this.f26351o && !this.f26352p) {
                            animatedVectorDrawable.start();
                            s sVar = new s(animatedVectorDrawable, 11);
                            this.f26349m = sVar;
                            compoundButton.post(sVar);
                        } else {
                            animatedVectorDrawable.start();
                            animatedVectorDrawable.stop();
                        }
                        this.f26353q = 0;
                        this.f26352p = false;
                        this.f26351o = false;
                    }
                }
            }
            this.f26342f = false;
        }
        if (this.d) {
            if (viewFindViewById3 != null) {
                viewFindViewById3.setImportantForAccessibility(2);
            }
            ViewCompat.setAccessibilityDelegate(this.f26344h, new C(this, viewFindViewById, viewFindViewById2));
        }
    }

    @Override // androidx.preference.TwoStatePreference, androidx.preference.Preference
    public final void onClick() {
        View view;
        this.f26342f = true;
        this.f26353q = 2;
        this.f26352p = false;
        super.onClick();
        if (!this.f26342f || (view = this.f26344h) == null) {
            return;
        }
        HapticCompat.performHapticFeedbackAsync(view, g.f26597A, g.f26605f);
    }

    @Override // androidx.preference.Preference
    public final void onDetached() {
        super.onDetached();
        CompoundButton compoundButton = this.f26350n;
        if (compoundButton != null) {
            compoundButton.removeCallbacks(this.f26349m);
            this.f26350n = null;
        }
        this.f26349m = null;
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        super.setChecked(!isChecked());
    }
}
