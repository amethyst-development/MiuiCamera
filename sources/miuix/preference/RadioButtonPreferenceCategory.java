package miuix.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.Checkable;
import androidx.preference.Preference;
import vi.C3560A;
import vi.f;
import vi.s;

/* JADX INFO: loaded from: classes6.dex */
public class RadioButtonPreferenceCategory extends androidx.preference.PreferenceCategory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f26334a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f26335c;

    public class a implements f {
        public a() {
        }

        /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: miuix.preference.BaseCheckBoxPreference */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r7v1, types: [android.widget.Checkable, androidx.preference.Preference] */
        @Override // vi.f
        public final boolean a(BaseCheckBoxPreference baseCheckBoxPreference, Object obj) {
            boolean zIsChecked = ((Checkable) baseCheckBoxPreference).isChecked();
            RadioButtonPreferenceCategory radioButtonPreferenceCategory = RadioButtonPreferenceCategory.this;
            Preference.OnPreferenceClickListener onPreferenceClickListener = radioButtonPreferenceCategory.getOnPreferenceClickListener();
            if (onPreferenceClickListener != null) {
                Preference parent = baseCheckBoxPreference.getParent() instanceof RadioSetPreferenceCategory ? baseCheckBoxPreference.getParent() : baseCheckBoxPreference;
                d dVar = radioButtonPreferenceCategory.f26334a;
                if ((dVar == null || parent != dVar.a()) && (parent.getOnPreferenceChangeListener() == null || parent.getOnPreferenceChangeListener().onPreferenceChange(parent, obj))) {
                    d dVarH = RadioButtonPreferenceCategory.h(baseCheckBoxPreference);
                    if (!dVarH.f26337a.isChecked()) {
                        dVarH.setChecked(true);
                        radioButtonPreferenceCategory.j(dVarH);
                        radioButtonPreferenceCategory.i(dVarH);
                    }
                }
                onPreferenceClickListener.onPreferenceClick(radioButtonPreferenceCategory);
            }
            return !zIsChecked;
        }

        @Override // vi.f
        public final void b(BaseCheckBoxPreference baseCheckBoxPreference) {
            RadioButtonPreferenceCategory radioButtonPreferenceCategory = RadioButtonPreferenceCategory.this;
            radioButtonPreferenceCategory.getClass();
            d dVarH = RadioButtonPreferenceCategory.h(baseCheckBoxPreference);
            radioButtonPreferenceCategory.j(dVarH);
            radioButtonPreferenceCategory.i(dVarH);
        }
    }

    public class b extends d {
        public final RadioSetPreferenceCategory b;

        public b(RadioSetPreferenceCategory radioSetPreferenceCategory) {
            super(radioSetPreferenceCategory);
            this.b = radioSetPreferenceCategory;
        }

        @Override // miuix.preference.RadioButtonPreferenceCategory.d
        public final Preference a() {
            return this.b;
        }

        @Override // miuix.preference.RadioButtonPreferenceCategory.d
        public final void b(a aVar) {
            this.b.f26338a = aVar;
        }

        @Override // miuix.preference.RadioButtonPreferenceCategory.d, android.widget.Checkable
        public final void setChecked(boolean z4) {
            super.setChecked(z4);
            RadioButtonPreference radioButtonPreference = this.b.f26340f;
            if (radioButtonPreference != null) {
                radioButtonPreference.setChecked(z4);
            }
        }
    }

    public class c extends d {
        public RadioButtonPreference b;

        @Override // miuix.preference.RadioButtonPreferenceCategory.d
        public final Preference a() {
            return this.b;
        }

        @Override // miuix.preference.RadioButtonPreferenceCategory.d
        public final void b(a aVar) {
            this.b.f26327i = aVar;
        }
    }

    public abstract class d implements Checkable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Preference f26337a;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: android.widget.Checkable */
        /* JADX WARN: Multi-variable type inference failed */
        public d(Checkable checkable) {
            this.f26337a = (Preference) checkable;
        }

        public abstract Preference a();

        public abstract void b(a aVar);

        /* JADX WARN: Type inference failed for: r0v1, types: [android.widget.Checkable, androidx.preference.Preference] */
        @Override // android.widget.Checkable
        public final boolean isChecked() {
            return this.f26337a.isChecked();
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [android.widget.Checkable, androidx.preference.Preference] */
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
        @Override // android.widget.Checkable
        public void setChecked(boolean z4) {
            this.f26337a.setChecked(z4);
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [android.widget.Checkable, androidx.preference.Preference] */
        @Override // android.widget.Checkable
        public final void toggle() {
            setChecked(!this.f26337a.isChecked());
        }
    }

    public RadioButtonPreferenceCategory(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, s.preferenceCategoryRadioStyle);
        this.f26334a = null;
        this.f26335c = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3560A.RadioButtonPreferenceCategory);
        this.b = typedArrayObtainStyledAttributes.getBoolean(C3560A.RadioButtonPreferenceCategory_toCardGroup, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    public static d h(Preference preference) {
        if (!(preference instanceof RadioButtonPreference)) {
            if (preference instanceof RadioSetPreferenceCategory) {
                return new b((RadioSetPreferenceCategory) preference);
            }
            throw new IllegalArgumentException("Only RadioButtonPreference or RadioSetPreferenceCategory can be added to RadioButtonPreferenceCategory");
        }
        if (preference.getParent() instanceof RadioSetPreferenceCategory) {
            return new b((RadioSetPreferenceCategory) preference.getParent());
        }
        RadioButtonPreference radioButtonPreference = (RadioButtonPreference) preference;
        c cVar = new c(radioButtonPreference);
        cVar.b = radioButtonPreference;
        return cVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.widget.Checkable, androidx.preference.Preference] */
    @Override // androidx.preference.PreferenceGroup
    public final boolean addPreference(Preference preference) {
        d dVarH = h(preference);
        boolean zAddPreference = super.addPreference(preference);
        if (zAddPreference) {
            dVarH.b(this.f26335c);
        }
        if (dVarH.f26337a.isChecked()) {
            if (this.f26334a != null) {
                throw new IllegalStateException("Already has a checked item, please check state of new add preference");
            }
            this.f26334a = dVarH;
        }
        return zAddPreference;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.widget.Checkable, androidx.preference.Preference] */
    public final void i(d dVar) {
        if (dVar.f26337a.isChecked()) {
            int preferenceCount = getPreferenceCount();
            for (int i10 = 0; i10 < preferenceCount && getPreference(i10) != dVar.a(); i10++) {
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.widget.Checkable, androidx.preference.Preference] */
    public final void j(d dVar) {
        if (dVar.f26337a.isChecked()) {
            d dVar2 = this.f26334a;
            if (dVar2 != null && dVar2.a() != dVar.a()) {
                this.f26334a.setChecked(false);
            }
            this.f26334a = dVar;
        }
    }

    @Override // androidx.preference.PreferenceGroup
    public final void removeAll() {
        super.removeAll();
        this.f26334a = null;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [android.widget.Checkable, androidx.preference.Preference] */
    @Override // androidx.preference.PreferenceGroup
    public final boolean removePreference(Preference preference) {
        d dVarH = h(preference);
        boolean zRemovePreference = super.removePreference(preference);
        if (zRemovePreference) {
            dVarH.b(null);
            if (dVarH.f26337a.isChecked()) {
                dVarH.setChecked(false);
                this.f26334a = null;
            }
        }
        return zRemovePreference;
    }
}
