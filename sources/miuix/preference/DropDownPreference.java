package miuix.preference;

import A.N2;
import Ih.k;
import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.res.TypedArrayUtils;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import miuix.appcompat.widget.Spinner;
import miuix.flexible.view.HyperCellLayout;
import oh.C3113a;
import ph.C3166a;
import uh.C3432b;
import vi.C3560A;
import vi.s;
import vi.w;
import vi.x;

/* JADX INFO: loaded from: classes6.dex */
public class DropDownPreference extends BasePreference {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final Class<?>[] f26228t = {Context.class, AttributeSet.class};

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final CharSequence[] f26229u = new CharSequence[0];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C3432b f26230f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayAdapter f26231g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f26232h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f26233i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Spinner f26234j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CharSequence[] f26235k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public CharSequence[] f26236l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public PreferenceViewHolder f26237m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f26238n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float f26239o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f26240p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Handler f26241q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public AdapterView.OnItemClickListener f26242r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final a f26243s;

    public static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f26244a;

        public class a implements Parcelable.Creator<SavedState> {
            /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
            @Override // android.os.Parcelable.Creator
            public final SavedState createFromParcel(Parcel parcel) {
                SavedState savedState = new SavedState(parcel);
                savedState.f26244a = parcel.readString();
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
            parcel.writeString(this.f26244a);
        }
    }

    public class a implements AdapterView.OnItemSelectedListener {

        /* JADX INFO: renamed from: miuix.preference.DropDownPreference$a$a, reason: collision with other inner class name */
        public class RunnableC0352a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ String f26246a;

            /* JADX DEBUG: Incorrect args count in method signature: ()V */
            public RunnableC0352a(String str) {
                this.f26246a = str;
            }

            @Override // java.lang.Runnable
            public final void run() {
                a aVar = a.this;
                String str = DropDownPreference.this.f26232h;
                String str2 = this.f26246a;
                if (str2.equals(str) || !DropDownPreference.this.callChangeListener(str2)) {
                    return;
                }
                DropDownPreference.this.setValue(str2);
            }
        }

        public a() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public final void onItemSelected(AdapterView<?> adapterView, View view, int i10, long j10) {
            View view2;
            CharSequence[] charSequenceArr;
            DropDownPreference dropDownPreference = DropDownPreference.this;
            PreferenceViewHolder preferenceViewHolder = dropDownPreference.f26237m;
            if (preferenceViewHolder != null && (view2 = preferenceViewHolder.itemView) != null && (view2 instanceof HyperCellLayout) && dropDownPreference.f26238n) {
                CharSequence charSequence = (i10 < 0 || (charSequenceArr = dropDownPreference.f26235k) == null || i10 >= charSequenceArr.length) ? null : charSequenceArr[i10];
                TextView textView = (TextView) view2.findViewById(R.id.text1);
                if (textView != null) {
                    textView.setText(charSequence);
                }
            }
            if (i10 >= 0) {
                CharSequence[] charSequenceArr2 = dropDownPreference.f26236l;
                if (i10 < charSequenceArr2.length) {
                    dropDownPreference.f26241q.post(new RunnableC0352a((String) charSequenceArr2[i10]));
                    return;
                }
            }
            Log.d("DropDownPreference", "Illegal Position In Entry Values' Array. ");
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public final void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            DropDownPreference.this.f26230f.notifyDataSetChanged();
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ PreferenceViewHolder f26248a;

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public c(PreferenceViewHolder preferenceViewHolder) {
            this.f26248a = preferenceViewHolder;
        }

        @Override // java.lang.Runnable
        public final void run() {
            View view;
            TextView textView;
            DropDownPreference dropDownPreference = DropDownPreference.this;
            dropDownPreference.getClass();
            PreferenceViewHolder preferenceViewHolder = this.f26248a;
            if (preferenceViewHolder != null && (view = preferenceViewHolder.itemView) != null && (view instanceof HyperCellLayout) && dropDownPreference.f26238n && (textView = (TextView) view.findViewById(R.id.text1)) != null) {
                textView.setText((CharSequence) dropDownPreference.f26234j.getSelectedItem());
            }
            dropDownPreference.f26234j.setOnItemSelectedListener(dropDownPreference.f26243s);
        }
    }

    public class d implements Spinner.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ PreferenceViewHolder f26249a;

        public d(PreferenceViewHolder preferenceViewHolder) {
            this.f26249a = preferenceViewHolder;
        }
    }

    public class e implements View.OnTouchListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ PreferenceViewHolder f26250a;

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public e(PreferenceViewHolder preferenceViewHolder) {
            this.f26250a = preferenceViewHolder;
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() == 0) {
                view.setPressed(true);
            }
            if (motionEvent.getAction() == 1) {
                PreferenceViewHolder preferenceViewHolder = this.f26250a;
                preferenceViewHolder.itemView.setActivated(true);
                DropDownPreference dropDownPreference = DropDownPreference.this;
                Spinner spinner = dropDownPreference.f26234j;
                if (spinner != null) {
                    spinner.performClick();
                    dropDownPreference.f26234j.setActivated(false);
                }
                TextView textView = (TextView) preferenceViewHolder.itemView.findViewById(R.id.title);
                if (textView != null) {
                    textView.setActivated(false);
                }
                TextView textView2 = (TextView) preferenceViewHolder.itemView.findViewById(R.id.summary);
                if (textView2 != null) {
                    textView2.setActivated(false);
                }
            }
            return false;
        }
    }

    public static class f extends C3166a {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public CharSequence[] f26251g;
    }

    public static class g implements C3432b.InterfaceC0411b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final DropDownPreference f26252a;

        public g(DropDownPreference dropDownPreference) {
            this.f26252a = dropDownPreference;
        }

        @Override // uh.C3432b.InterfaceC0411b
        public final boolean a(int i10) {
            DropDownPreference dropDownPreference = this.f26252a;
            CharSequence[] charSequenceArr = dropDownPreference.f26236l;
            if (i10 < charSequenceArr.length && i10 >= 0) {
                return TextUtils.equals(dropDownPreference.f26232h, charSequenceArr[i10]);
            }
            Log.e("DropDownPreference", "pos out of entries' length.");
            return false;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DropDownPreference(Context context, AttributeSet attributeSet) {
        int[] iArr;
        int i10 = s.dropdownPreferenceStyle;
        super(context, attributeSet, i10, 0);
        this.f26238n = false;
        this.f26239o = Float.MAX_VALUE;
        this.f26240p = true;
        this.f26241q = new Handler();
        this.f26243s = new a();
        int[] iArr2 = C3560A.DropDownPreference;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr2, i10, 0);
        String string = typedArrayObtainStyledAttributes.getString(C3560A.DropDownPreference_adapter);
        boolean z4 = typedArrayObtainStyledAttributes.getBoolean(C3560A.DropDownPreference_dimVisible, true);
        int i11 = C3560A.DropDownPreference_iconOnlyEnabled;
        typedArrayObtainStyledAttributes.getBoolean(i11, false);
        typedArrayObtainStyledAttributes.recycle();
        if (TextUtils.isEmpty(string)) {
            f fVar = new f(context, 0);
            fVar.e = false;
            fVar.d = LayoutInflater.from(context);
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i10, 0);
            fVar.f27582a = TypedArrayUtils.getTextArray(typedArrayObtainStyledAttributes2, C3560A.DropDownPreference_entries, 0);
            fVar.f26251g = TypedArrayUtils.getTextArray(typedArrayObtainStyledAttributes2, C3560A.DropDownPreference_entryValues, 0);
            fVar.b = TypedArrayUtils.getTextArray(typedArrayObtainStyledAttributes2, C3560A.DropDownPreference_entrySummaries, 0);
            fVar.e = TypedArrayUtils.getBoolean(typedArrayObtainStyledAttributes2, i11, 0, false);
            int resourceId = typedArrayObtainStyledAttributes2.getResourceId(C3560A.DropDownPreference_entryIcons, -1);
            typedArrayObtainStyledAttributes2.recycle();
            if (resourceId > 0) {
                TypedArray typedArrayObtainTypedArray = context.getResources().obtainTypedArray(resourceId);
                iArr = new int[typedArrayObtainTypedArray.length()];
                for (int i12 = 0; i12 < typedArrayObtainTypedArray.length(); i12++) {
                    iArr[i12] = typedArrayObtainTypedArray.getResourceId(i12, 0);
                }
                typedArrayObtainTypedArray.recycle();
            } else {
                iArr = null;
            }
            if (iArr == null) {
                fVar.f27583c = null;
            } else {
                Drawable[] drawableArr = new Drawable[iArr.length];
                Resources resources = fVar.getContext().getResources();
                for (int i13 = 0; i13 < iArr.length; i13++) {
                    int i14 = iArr[i13];
                    if (i14 > 0) {
                        drawableArr[i13] = resources.getDrawable(i14);
                    } else {
                        drawableArr[i13] = null;
                    }
                }
                fVar.f27583c = drawableArr;
            }
            this.f26231g = fVar;
        } else {
            try {
                Constructor constructor = context.getClassLoader().loadClass(string).asSubclass(ArrayAdapter.class).getConstructor(f26228t);
                constructor.setAccessible(true);
                this.f26231g = (ArrayAdapter) constructor.newInstance(context, attributeSet);
            } catch (ClassNotFoundException e2) {
                throw new IllegalStateException(N2.g("Can't find Adapter: ", string), e2);
            } catch (IllegalAccessException e4) {
                throw new IllegalStateException(N2.g("Can't access non-public constructor ", string), e4);
            } catch (InstantiationException | InvocationTargetException e7) {
                throw new IllegalStateException(N2.g("Could not instantiate the Adapter: ", string), e7);
            } catch (NoSuchMethodException e10) {
                throw new IllegalStateException(N2.g("Error creating Adapter ", string), e10);
            }
        }
        this.f26230f = new C3432b(getContext(), C3113a.j.miuix_appcompat_simple_spinner_layout_integrated, this.f26231g, new g(this));
        ArrayAdapter arrayAdapter = this.f26231g;
        if (arrayAdapter instanceof f) {
            f fVar2 = (f) arrayAdapter;
            this.f26235k = fVar2.f27582a;
            this.f26236l = fVar2.f26251g;
        } else {
            int count = arrayAdapter.getCount();
            this.f26235k = new CharSequence[arrayAdapter.getCount()];
            for (int i15 = 0; i15 < count; i15++) {
                this.f26235k[i15] = arrayAdapter.getItem(i15).toString();
            }
            this.f26236l = this.f26235k;
        }
        this.f26240p = z4;
    }

    @Override // androidx.preference.Preference
    public final void notifyChanged() {
        super.notifyChanged();
        if (this.f26230f != null) {
            this.f26241q.post(new b());
        }
    }

    @Override // androidx.preference.Preference
    public final void onAttached() {
        super.onAttached();
        this.f26238n = k.e(getContext()) == 2;
        int layoutResource = getLayoutResource();
        int i10 = x.miuix_preference_flexible_layout;
        if (layoutResource == i10 || layoutResource == x.miuix_dropdown_preference_flexible_layout) {
            if (this.f26238n) {
                i10 = x.miuix_dropdown_preference_flexible_layout;
            }
            setLayoutResource(i10);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c3  */
    @Override // miuix.preference.BasePreference, androidx.preference.Preference
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        AdapterView.OnItemClickListener onItemClickListener;
        float f10;
        this.f26237m = preferenceViewHolder;
        int i10 = 0;
        this.f26238n = k.e(getContext()) == 2;
        if (this.f26230f.f28840a.getCount() > 0) {
            this.f26234j = (Spinner) preferenceViewHolder.itemView.findViewById(w.spinner);
            View view = preferenceViewHolder.itemView;
            if (view != null && (view instanceof HyperCellLayout) && this.f26238n) {
                this.f26230f = new C3432b(getContext(), x.miuix_appcompat_simple_spinner_flexible_layout_integrated, this.f26231g, new g(this));
            }
            this.f26234j.setImportantForAccessibility(2);
            Spinner spinner = this.f26234j;
            spinner.setClickable(false);
            spinner.setLongClickable(false);
            spinner.setContextClickable(false);
            this.f26234j.setAdapter((SpinnerAdapter) this.f26230f);
            this.f26234j.setOnItemSelectedListener(null);
            Spinner spinner2 = this.f26234j;
            String str = this.f26232h;
            if (this.f26236l != null) {
                while (true) {
                    CharSequence[] charSequenceArr = this.f26236l;
                    if (i10 >= charSequenceArr.length) {
                        break;
                    } else if (TextUtils.equals(charSequenceArr[i10], str)) {
                        break;
                    } else {
                        i10++;
                    }
                }
                spinner2.setSelection(i10);
                this.f26234j.post(new c(preferenceViewHolder));
                this.f26234j.setOnSpinnerDismissListener(new d(preferenceViewHolder));
                onItemClickListener = this.f26242r;
                if (onItemClickListener != null) {
                    this.f26234j.setOnItemClickListener(onItemClickListener);
                }
                if (this.f26240p) {
                    Spinner spinner3 = this.f26234j;
                    spinner3.setWindowManagerFlags(spinner3.getWindowManagerFlag() & (-3));
                } else {
                    Spinner spinner4 = this.f26234j;
                    spinner4.setWindowManagerFlags(spinner4.getWindowManagerFlag() | 2);
                }
                f10 = this.f26239o;
                if (f10 != Float.MAX_VALUE) {
                    this.f26234j.setDimAmount(f10);
                }
            } else {
                i10 = -1;
                spinner2.setSelection(i10);
                this.f26234j.post(new c(preferenceViewHolder));
                this.f26234j.setOnSpinnerDismissListener(new d(preferenceViewHolder));
                onItemClickListener = this.f26242r;
                if (onItemClickListener != null) {
                }
                if (this.f26240p) {
                }
                f10 = this.f26239o;
                if (f10 != Float.MAX_VALUE) {
                }
            }
        }
        preferenceViewHolder.itemView.setOnTouchListener(new e(preferenceViewHolder));
        super.onBindViewHolder(preferenceViewHolder);
    }

    @Override // androidx.preference.Preference
    public Object onGetDefaultValue(TypedArray typedArray, int i10) {
        return typedArray.getString(i10);
    }

    @Override // androidx.preference.Preference
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable == null || !parcelable.getClass().equals(SavedState.class)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setValue(savedState.f26244a);
    }

    @Override // androidx.preference.Preference
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        if (isPersistent()) {
            return parcelableOnSaveInstanceState;
        }
        SavedState savedState = new SavedState(parcelableOnSaveInstanceState);
        savedState.f26244a = this.f26232h;
        return savedState;
    }

    @Override // androidx.preference.Preference
    public final void onSetInitialValue(Object obj) {
        setValue(getPersistedString((String) obj));
    }

    @Override // androidx.preference.Preference
    public final void performClick(View view) {
        Spinner spinner = this.f26234j;
        if (spinner != null) {
            spinner.performClick();
            Log.d("DropDownPreference", "trigger from perform click");
        }
    }

    public final void setValue(String str) {
        boolean zEquals = TextUtils.equals(this.f26232h, str);
        if (zEquals && this.f26233i) {
            return;
        }
        this.f26232h = str;
        this.f26233i = true;
        persistString(str);
        if (zEquals) {
            return;
        }
        notifyChanged();
    }
}
