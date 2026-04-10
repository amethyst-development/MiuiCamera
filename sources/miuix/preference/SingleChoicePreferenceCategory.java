package miuix.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.Checkable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.preference.Preference;
import vi.C3560A;
import vi.f;
import vi.s;

/* JADX INFO: loaded from: classes6.dex */
public class SingleChoicePreferenceCategory extends androidx.preference.PreferenceCategory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CharSequence[] f26354a;
    public CharSequence[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CharSequence[] f26355c;
    public String d;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Context f26356f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public b f26357g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f26358h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a f26359i;

    public class a implements f {
        public a() {
        }

        /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: miuix.preference.BaseCheckBoxPreference */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // vi.f
        public final boolean a(BaseCheckBoxPreference baseCheckBoxPreference, Object obj) {
            boolean zIsChecked = ((Checkable) baseCheckBoxPreference).isChecked();
            SingleChoicePreferenceCategory singleChoicePreferenceCategory = SingleChoicePreferenceCategory.this;
            Preference.OnPreferenceClickListener onPreferenceClickListener = singleChoicePreferenceCategory.getOnPreferenceClickListener();
            if (onPreferenceClickListener != null) {
                Preference parent = baseCheckBoxPreference.getParent() instanceof RadioSetPreferenceCategory ? baseCheckBoxPreference.getParent() : baseCheckBoxPreference;
                b bVar = singleChoicePreferenceCategory.f26357g;
                if ((bVar == null || parent != bVar.b) && (parent.getOnPreferenceChangeListener() == null || parent.getOnPreferenceChangeListener().onPreferenceChange(parent, obj))) {
                    singleChoicePreferenceCategory.i(baseCheckBoxPreference);
                }
                onPreferenceClickListener.onPreferenceClick(singleChoicePreferenceCategory);
            }
            return !zIsChecked;
        }

        @Override // vi.f
        public final void b(BaseCheckBoxPreference baseCheckBoxPreference) {
            SingleChoicePreferenceCategory singleChoicePreferenceCategory = SingleChoicePreferenceCategory.this;
            singleChoicePreferenceCategory.getClass();
            b bVarH = SingleChoicePreferenceCategory.h(baseCheckBoxPreference);
            singleChoicePreferenceCategory.k(bVarH);
            singleChoicePreferenceCategory.j(bVarH);
            if (bVarH.f26361a.isChecked()) {
                singleChoicePreferenceCategory.setValue(bVarH.b.f26345i);
            }
        }
    }

    public static class b extends c {
        public SingleChoicePreference b;
    }

    public static abstract class c implements Checkable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public SingleChoicePreference f26361a;

        @Override // android.widget.Checkable
        public final boolean isChecked() {
            return this.f26361a.isChecked();
        }

        @Override // android.widget.Checkable
        public final void setChecked(boolean z4) {
            this.f26361a.setChecked(z4);
        }

        @Override // android.widget.Checkable
        public final void toggle() {
            setChecked(!this.f26361a.isChecked());
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SingleChoicePreferenceCategory(Context context, AttributeSet attributeSet) {
        int i10 = s.choiceCategoryPreferenceStyle;
        super(context, attributeSet, i10, 0);
        this.f26357g = null;
        this.f26359i = new a();
        this.f26356f = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3560A.ChoicePreferenceCategory, i10, 0);
        this.f26354a = typedArrayObtainStyledAttributes.getTextArray(C3560A.ChoicePreferenceCategory_android_entries);
        this.b = typedArrayObtainStyledAttributes.getTextArray(C3560A.ChoicePreferenceCategory_android_entryValues);
        this.f26355c = typedArrayObtainStyledAttributes.getTextArray(C3560A.ChoicePreferenceCategory_summaries);
        this.f26358h = typedArrayObtainStyledAttributes.getBoolean(C3560A.ChoicePreferenceCategory_cardGroupEnabled, true);
        typedArrayObtainStyledAttributes.recycle();
    }

    public static b h(Preference preference) {
        if (!(preference instanceof SingleChoicePreference)) {
            throw new IllegalArgumentException("Only SingleChoicePreference can be added to SingleChoicePreference2");
        }
        SingleChoicePreference singleChoicePreference = (SingleChoicePreference) preference;
        b bVar = new b();
        bVar.f26361a = singleChoicePreference;
        bVar.b = singleChoicePreference;
        return bVar;
    }

    @Override // androidx.preference.PreferenceGroup
    public final boolean addPreference(@NonNull Preference preference) {
        b bVarH = h(preference);
        boolean zAddPreference = super.addPreference(preference);
        if (zAddPreference) {
            bVarH.b.f26343g = this.f26359i;
        }
        if (bVarH.f26361a.isChecked()) {
            if (this.f26357g != null) {
                throw new IllegalStateException("Already has a checked item, please check state of new add preference");
            }
            this.f26357g = bVarH;
        }
        if (TextUtils.equals(this.d, bVarH.b.f26345i)) {
            bVarH.setChecked(true);
        }
        return zAddPreference;
    }

    public final void i(Preference preference) {
        if (preference == null) {
            b bVar = this.f26357g;
            if (bVar != null) {
                bVar.setChecked(false);
            }
            this.f26357g = null;
            return;
        }
        b bVarH = h(preference);
        if (bVarH.f26361a.isChecked()) {
            return;
        }
        bVarH.setChecked(true);
        k(bVarH);
        j(bVarH);
        if (bVarH.f26361a.isChecked()) {
            setValue(bVarH.b.f26345i);
        }
    }

    public final void j(b bVar) {
        if (bVar.f26361a.isChecked()) {
            int preferenceCount = getPreferenceCount();
            for (int i10 = 0; i10 < preferenceCount && getPreference(i10) != bVar.b; i10++) {
            }
        }
    }

    public final void k(b bVar) {
        if (bVar.f26361a.isChecked()) {
            b bVar2 = this.f26357g;
            if (bVar2 != null && bVar2.b != bVar.b) {
                bVar2.setChecked(false);
            }
            this.f26357g = bVar;
        }
    }

    @Override // androidx.preference.PreferenceGroup, androidx.preference.Preference
    public final void onAttached() {
        super.onAttached();
        CharSequence[] charSequenceArr = this.f26354a;
        if (charSequenceArr != null) {
            int length = charSequenceArr.length;
            for (int i10 = 0; i10 < length; i10++) {
                String str = (String) this.f26354a[i10];
                String str2 = (String) this.b[i10];
                SingleChoicePreference singleChoicePreference = new SingleChoicePreference(this.f26356f, null);
                singleChoicePreference.setTitle(str);
                singleChoicePreference.f26345i = str2;
                CharSequence[] charSequenceArr2 = this.f26355c;
                if (charSequenceArr2 != null) {
                    singleChoicePreference.setSummary((String) charSequenceArr2[i10]);
                }
                addPreference(singleChoicePreference);
            }
        }
    }

    @Override // androidx.preference.Preference
    public final void onSetInitialValue(@Nullable Object obj) {
        setValue(getPersistedString((String) obj));
    }

    public final void setValue(String str) {
        boolean zEquals = TextUtils.equals(this.d, str);
        if (zEquals && this.e) {
            return;
        }
        this.d = str;
        this.e = true;
        persistString(str);
        if (zEquals) {
            return;
        }
        notifyChanged();
    }
}
