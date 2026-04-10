package miuix.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.widget.Checkable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.preference.Preference;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import vi.C3560A;
import vi.f;
import vi.s;

/* JADX INFO: loaded from: classes6.dex */
public class MultiChoicePreferenceCategory extends androidx.preference.PreferenceCategory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence[] f26284a;
    public final CharSequence[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CharSequence[] f26285c;
    public final HashSet d;
    public final Context e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f26286f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f26287g;

    public static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public HashSet f26288a;

        public class a implements Parcelable.Creator<SavedState> {
            /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
            @Override // android.os.Parcelable.Creator
            public final SavedState createFromParcel(Parcel parcel) {
                SavedState savedState = new SavedState(parcel);
                int i10 = parcel.readInt();
                savedState.f26288a = new HashSet();
                String[] strArr = new String[i10];
                parcel.readStringArray(strArr);
                Collections.addAll(savedState.f26288a, strArr);
                return savedState;
            }

            /* JADX DEBUG: Return type fixed from 'java.lang.Object[]' to match base method */
            @Override // android.os.Parcelable.Creator
            public final SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(@NonNull Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f26288a.size());
            HashSet hashSet = this.f26288a;
            parcel.writeStringArray((String[]) hashSet.toArray(new String[hashSet.size()]));
        }
    }

    public class a implements f {
        public a() {
        }

        @Override // vi.f
        public final boolean a(BaseCheckBoxPreference baseCheckBoxPreference, Object obj) {
            Preference preference = MultiChoicePreferenceCategory.this;
            Preference.OnPreferenceClickListener onPreferenceClickListener = preference.getOnPreferenceClickListener();
            if (onPreferenceClickListener == null) {
                return true;
            }
            Preference parent = baseCheckBoxPreference.getParent() instanceof RadioSetPreferenceCategory ? baseCheckBoxPreference.getParent() : baseCheckBoxPreference;
            if (parent.getOnPreferenceChangeListener() == null || parent.getOnPreferenceChangeListener().onPreferenceChange(parent, obj)) {
                MultiChoicePreferenceCategory.h(baseCheckBoxPreference).toggle();
            }
            onPreferenceClickListener.onPreferenceClick(preference);
            return true;
        }

        @Override // vi.f
        public final void b(BaseCheckBoxPreference baseCheckBoxPreference) {
            MultiChoicePreferenceCategory multiChoicePreferenceCategory = MultiChoicePreferenceCategory.this;
            multiChoicePreferenceCategory.getClass();
            c cVarH = MultiChoicePreferenceCategory.h(baseCheckBoxPreference);
            HashSet hashSet = new HashSet(multiChoicePreferenceCategory.d);
            if (cVarH.f26290a.isChecked()) {
                MultiChoicePreference multiChoicePreference = cVarH.b;
                if (hashSet.contains(multiChoicePreference.f26283i)) {
                    return;
                } else {
                    hashSet.add(multiChoicePreference.f26283i);
                }
            } else {
                MultiChoicePreference multiChoicePreference2 = cVarH.b;
                if (!hashSet.contains(multiChoicePreference2.f26283i)) {
                    return;
                } else {
                    hashSet.remove(multiChoicePreference2.f26283i);
                }
            }
            multiChoicePreferenceCategory.setValues(hashSet);
        }
    }

    public static abstract class b implements Checkable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public MultiChoicePreference f26290a;

        @Override // android.widget.Checkable
        public final boolean isChecked() {
            return this.f26290a.isChecked();
        }

        @Override // android.widget.Checkable
        public final void setChecked(boolean z4) {
            this.f26290a.setChecked(z4);
        }

        @Override // android.widget.Checkable
        public final void toggle() {
            setChecked(!this.f26290a.isChecked());
        }
    }

    public static class c extends b {
        public MultiChoicePreference b;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MultiChoicePreferenceCategory(Context context, AttributeSet attributeSet) {
        int i10 = s.choiceCategoryPreferenceStyle;
        super(context, attributeSet, i10, 0);
        this.d = new HashSet();
        this.f26287g = new a();
        this.e = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3560A.ChoicePreferenceCategory, i10, 0);
        this.f26284a = typedArrayObtainStyledAttributes.getTextArray(C3560A.ChoicePreferenceCategory_android_entries);
        this.f26285c = typedArrayObtainStyledAttributes.getTextArray(C3560A.ChoicePreferenceCategory_android_entryValues);
        this.b = typedArrayObtainStyledAttributes.getTextArray(C3560A.ChoicePreferenceCategory_summaries);
        this.f26286f = typedArrayObtainStyledAttributes.getBoolean(C3560A.ChoicePreferenceCategory_cardGroupEnabled, true);
        typedArrayObtainStyledAttributes.recycle();
    }

    public static c h(Preference preference) {
        if (!(preference instanceof MultiChoicePreference)) {
            throw new IllegalArgumentException("Only SingleChoicePreference can be added to MultiChoicePreferenceCategory");
        }
        MultiChoicePreference multiChoicePreference = (MultiChoicePreference) preference;
        c cVar = new c();
        cVar.f26290a = multiChoicePreference;
        cVar.b = multiChoicePreference;
        return cVar;
    }

    @Override // androidx.preference.PreferenceGroup
    public final boolean addPreference(@NonNull Preference preference) {
        c cVarH = h(preference);
        boolean zAddPreference = super.addPreference(preference);
        if (zAddPreference) {
            cVarH.b.f26281g = this.f26287g;
        }
        if (this.d.contains(((MultiChoicePreference) preference).f26283i)) {
            cVarH.setChecked(true);
        }
        return zAddPreference;
    }

    @Override // androidx.preference.PreferenceGroup, androidx.preference.Preference
    public final void onAttached() {
        super.onAttached();
        CharSequence[] charSequenceArr = this.f26284a;
        int length = charSequenceArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            String str = (String) charSequenceArr[i10];
            String str2 = (String) this.f26285c[i10];
            MultiChoicePreference multiChoicePreference = new MultiChoicePreference(this.e, null);
            multiChoicePreference.setTitle(str);
            multiChoicePreference.f26283i = str2;
            CharSequence[] charSequenceArr2 = this.b;
            if (charSequenceArr2 != null) {
                multiChoicePreference.setSummary((String) charSequenceArr2[i10]);
            }
            addPreference(multiChoicePreference);
        }
    }

    @Override // androidx.preference.PreferenceGroup, androidx.preference.Preference
    public final void onRestoreInstanceState(@Nullable Parcelable parcelable) {
        if (parcelable == null || !parcelable.getClass().equals(SavedState.class)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setValues(savedState.f26288a);
    }

    @Override // androidx.preference.PreferenceGroup, androidx.preference.Preference
    @NonNull
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        if (isPersistent()) {
            return parcelableOnSaveInstanceState;
        }
        SavedState savedState = new SavedState(parcelableOnSaveInstanceState);
        savedState.f26288a = this.d;
        return savedState;
    }

    @Override // androidx.preference.Preference
    public final void onSetInitialValue(@Nullable Object obj) {
        setValues(getPersistedStringSet((Set) obj));
    }

    public final void setValues(Set<String> set) {
        HashSet hashSet = this.d;
        hashSet.clear();
        hashSet.addAll(set);
        persistStringSet(set);
        notifyChanged();
    }
}
