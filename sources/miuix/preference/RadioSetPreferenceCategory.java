package miuix.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.Checkable;
import androidx.preference.Preference;
import miuix.preference.RadioButtonPreferenceCategory;
import vi.C3560A;
import vi.f;
import vi.s;

/* JADX INFO: loaded from: classes6.dex */
public class RadioSetPreferenceCategory extends androidx.preference.PreferenceCategory implements Checkable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RadioButtonPreferenceCategory.a f26338a;
    public final a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f26339c;
    public boolean d;
    public final String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public RadioButtonPreference f26340f;

    public class a implements f {
        public a() {
        }

        @Override // vi.f
        public final boolean a(BaseCheckBoxPreference baseCheckBoxPreference, Object obj) {
            RadioButtonPreferenceCategory.a aVar = RadioSetPreferenceCategory.this.f26338a;
            if (aVar != null) {
                return aVar.a(baseCheckBoxPreference, obj);
            }
            return true;
        }

        @Override // vi.f
        public final void b(BaseCheckBoxPreference baseCheckBoxPreference) {
            boolean z4 = baseCheckBoxPreference instanceof RadioButtonPreference;
            RadioSetPreferenceCategory radioSetPreferenceCategory = RadioSetPreferenceCategory.this;
            if (z4) {
                radioSetPreferenceCategory.setChecked(((RadioButtonPreference) baseCheckBoxPreference).isChecked());
            }
            RadioButtonPreferenceCategory.a aVar = radioSetPreferenceCategory.f26338a;
            if (aVar != null) {
                aVar.b(baseCheckBoxPreference);
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public RadioSetPreferenceCategory(Context context, AttributeSet attributeSet) {
        int i10 = s.preferenceCategoryCheckableStyle;
        super(context, attributeSet, i10, 0);
        this.b = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3560A.RadioSetPreferenceCategory, i10, 0);
        this.e = typedArrayObtainStyledAttributes.getString(C3560A.RadioSetPreferenceCategory_primaryKey);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.PreferenceGroup
    public final boolean addPreference(Preference preference) {
        a aVar = this.b;
        String str = this.e;
        if (str == null) {
            if (getPreferenceCount() == 0) {
                if (!(preference instanceof RadioButtonPreference)) {
                    throw new IllegalArgumentException("The first preference must be RadioButtonPreference, if primary key is empty");
                }
                RadioButtonPreference radioButtonPreference = (RadioButtonPreference) preference;
                this.f26340f = radioButtonPreference;
                radioButtonPreference.f26327i = aVar;
            }
        } else if (str.equals(preference.getKey())) {
            RadioButtonPreference radioButtonPreference2 = this.f26340f;
            if (radioButtonPreference2 != null && radioButtonPreference2 != preference) {
                throw new IllegalArgumentException("must not have two primary preference");
            }
            if (!(preference instanceof RadioButtonPreference)) {
                throw new IllegalArgumentException("Primary preference must be RadioButtonPreference");
            }
            RadioButtonPreference radioButtonPreference3 = (RadioButtonPreference) preference;
            this.f26340f = radioButtonPreference3;
            radioButtonPreference3.f26327i = aVar;
        }
        return super.addPreference(preference);
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.f26339c;
    }

    @Override // android.widget.Checkable
    public final void setChecked(boolean z4) {
        if (this.f26339c == z4 && this.d) {
            return;
        }
        this.f26339c = z4;
        this.d = true;
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.f26339c);
    }
}
