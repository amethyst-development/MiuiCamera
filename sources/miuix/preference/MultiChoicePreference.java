package miuix.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.core.view.ViewCompat;
import androidx.preference.PreferenceViewHolder;
import miuix.preference.MultiChoicePreferenceCategory;
import miuix.view.HapticCompat;
import miuix.view.g;
import vi.C3560A;
import vi.C3565e;
import vi.s;

/* JADX INFO: loaded from: classes6.dex */
public class MultiChoicePreference extends BaseCheckBoxPreference implements Checkable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f26280f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public MultiChoicePreferenceCategory.a f26281g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public View f26282h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f26283i;

    /* JADX WARN: Illegal instructions before constructor call */
    public MultiChoicePreference(Context context, AttributeSet attributeSet) {
        int i10 = s.multiChoicePreferenceStyle;
        super(context, attributeSet, i10, 0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3560A.ChoicePreference, i10, 0);
        this.f26283i = typedArrayObtainStyledAttributes.getString(C3560A.ChoicePreference_android_value);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public final boolean callChangeListener(Object obj) {
        MultiChoicePreferenceCategory.a aVar = this.f26281g;
        if (aVar != null) {
            aVar.a(this, obj);
        }
        boolean zCallChangeListener = super.callChangeListener(obj);
        if (!zCallChangeListener && this.f26280f) {
            this.f26280f = false;
        }
        return zCallChangeListener;
    }

    @Override // androidx.preference.Preference
    public final void notifyChanged() {
        super.notifyChanged();
        MultiChoicePreferenceCategory.a aVar = this.f26281g;
        if (aVar != null) {
            aVar.b(this);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: android.view.View */
    /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: android.view.View */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // miuix.preference.BaseCheckBoxPreference, androidx.preference.CheckBoxPreference, androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        View view = preferenceViewHolder.itemView;
        this.f26282h = view;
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
            boolean z4 = this.f26280f;
            Drawable buttonDrawable = ((CompoundButton) viewFindViewById3).getButtonDrawable();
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
                        animatedVectorDrawable.start();
                        animatedVectorDrawable.stop();
                    }
                }
            }
            this.f26280f = false;
        }
        if (this.d) {
            if (viewFindViewById3 != null) {
                viewFindViewById3.setImportantForAccessibility(2);
            }
            if (viewFindViewById != 0) {
                viewFindViewById.setImportantForAccessibility(2);
            }
            if (viewFindViewById2 != 0) {
                viewFindViewById2.setImportantForAccessibility(2);
            }
            ViewCompat.setAccessibilityDelegate(this.f26282h, new C3565e(this, viewFindViewById, viewFindViewById2));
        }
    }

    @Override // androidx.preference.TwoStatePreference, androidx.preference.Preference
    public final void onClick() {
        View view;
        this.f26280f = true;
        super.onClick();
        if (!this.f26280f || (view = this.f26282h) == null) {
            return;
        }
        HapticCompat.performHapticFeedbackAsync(view, g.f26597A, g.f26605f);
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        super.setChecked(!isChecked());
    }
}
