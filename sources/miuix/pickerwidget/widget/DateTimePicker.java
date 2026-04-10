package miuix.pickerwidget.widget;

import Ih.l;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import androidx.annotation.IntRange;
import java.util.Locale;
import li.e;
import li.f;
import li.h;
import li.j;
import mi.C2989a;
import miuix.pickerwidget.widget.NumberPicker;
import miuix.preference.StretchablePickerPreference;
import ni.C3064a;
import vi.D;

/* JADX INFO: loaded from: classes6.dex */
public class DateTimePicker extends LinearLayout {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static a f25974o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final ThreadLocal<C2989a> f25975p = new ThreadLocal<>();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final ThreadLocal<C2989a> f25976q = new ThreadLocal<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NumberPicker f25977a;
    public final NumberPicker b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final NumberPicker f25978c;
    public String[] d;
    public a e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b f25979f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c f25980g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C2989a f25981h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f25982i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f25983j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public C2989a f25984k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public C2989a f25985l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String[] f25986m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f25987n;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f25988a;
        public boolean b;

        public class a implements Parcelable.Creator<SavedState> {
            /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
            @Override // android.os.Parcelable.Creator
            public final SavedState createFromParcel(Parcel parcel) {
                SavedState savedState = new SavedState(parcel);
                savedState.f25988a = parcel.readLong();
                savedState.b = parcel.readInt() == 1;
                return savedState;
            }

            /* JADX DEBUG: Return type fixed from 'java.lang.Object[]' to match base method */
            @Override // android.os.Parcelable.Creator
            public final SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeLong(this.f25988a);
            parcel.writeInt(this.b ? 1 : 0);
        }
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Context f25989a;

        public a(Context context) {
            this.f25989a = context.getApplicationContext();
        }

        public String a(int i10, int i11, int i12) {
            ThreadLocal<C2989a> threadLocal = DateTimePicker.f25976q;
            C2989a c2989a = threadLocal.get();
            if (c2989a == null) {
                c2989a = new C2989a();
                threadLocal.set(c2989a);
            }
            c2989a.G(1, i10);
            c2989a.G(5, i11);
            c2989a.G(9, i12);
            boolean zEquals = Locale.getDefault().getLanguage().equals(Locale.CHINESE.getLanguage());
            Context context = this.f25989a;
            if (!zEquals) {
                return mi.c.a(context, c2989a.f24178a, 13696);
            }
            String strA = mi.c.a(context, c2989a.f24178a, 4480);
            return strA.replace(" ", "") + " " + mi.c.a(context, c2989a.f24178a, 9216);
        }
    }

    public static class b extends a {
        /* JADX DEBUG: Multi-variable search result rejected for r5v1, resolved type: T */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // miuix.pickerwidget.widget.DateTimePicker.a
        public final String a(int i10, int i11, int i12) {
            ThreadLocal<C2989a> threadLocal = DateTimePicker.f25976q;
            C2989a c2989a = threadLocal.get();
            if (c2989a == null) {
                c2989a = new C2989a();
                threadLocal.set(c2989a);
            }
            c2989a.G(1, i10);
            c2989a.G(5, i11);
            c2989a.G(9, i12);
            int i13 = h.fmt_chinese_date;
            Context context = this.f25989a;
            String string = context.getString(i13);
            l.e eVar = l.b;
            StringBuilder sb2 = (StringBuilder) eVar.a();
            c2989a.v(context, sb2, string);
            String string2 = sb2.toString();
            eVar.b(sb2);
            return string2;
        }
    }

    public interface c {
    }

    public class d implements NumberPicker.g {
        public d() {
        }

        @Override // miuix.pickerwidget.widget.NumberPicker.g
        public final void a(NumberPicker numberPicker, int i10, int i11) {
            DateTimePicker dateTimePicker = DateTimePicker.this;
            if (numberPicker == dateTimePicker.f25977a) {
                dateTimePicker.f25981h.a(12, ((numberPicker.getValue() - dateTimePicker.f25983j) + 5) % 5 != 1 ? -1 : 1);
                dateTimePicker.f25983j = numberPicker.getValue();
            } else {
                NumberPicker numberPicker2 = dateTimePicker.b;
                if (numberPicker == numberPicker2) {
                    dateTimePicker.f25981h.G(18, numberPicker2.getValue());
                } else {
                    NumberPicker numberPicker3 = dateTimePicker.f25978c;
                    if (numberPicker == numberPicker3) {
                        dateTimePicker.f25981h.G(20, numberPicker3.getValue() * dateTimePicker.f25982i);
                    }
                }
            }
            dateTimePicker.b();
            dateTimePicker.f(false);
            dateTimePicker.g();
            dateTimePicker.h();
            dateTimePicker.sendAccessibilityEvent(4);
            c cVar = dateTimePicker.f25980g;
            if (cVar != null) {
                long timeInMillis = dateTimePicker.getTimeInMillis();
                StretchablePickerPreference stretchablePickerPreference = ((D) cVar).f29624a;
                C2989a c2989a = stretchablePickerPreference.f26362o;
                c2989a.f24178a = timeInMillis;
                c2989a.k();
                stretchablePickerPreference.i(timeInMillis, stretchablePickerPreference.f26366s);
                stretchablePickerPreference.notifyChanged();
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DateTimePicker(Context context, AttributeSet attributeSet) {
        int i10 = li.b.dateTimePickerStyle;
        super(context, attributeSet, i10);
        this.f25982i = 1;
        this.f25984k = null;
        this.f25985l = null;
        this.f25986m = null;
        this.f25987n = false;
        f25974o = new a(getContext());
        ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(f.miuix_appcompat_date_time_picker, (ViewGroup) this, true);
        d dVar = new d();
        C2989a c2989a = new C2989a();
        this.f25981h = c2989a;
        a(c2989a, true);
        ThreadLocal<C2989a> threadLocal = f25975p;
        C2989a c2989a2 = threadLocal.get();
        if (c2989a2 == null) {
            c2989a2 = new C2989a();
            threadLocal.set(c2989a2);
        }
        c2989a2.J(0L, this.f25987n);
        NumberPicker numberPicker = (NumberPicker) findViewById(e.day);
        this.f25977a = numberPicker;
        NumberPicker numberPicker2 = (NumberPicker) findViewById(e.hour);
        this.b = numberPicker2;
        NumberPicker numberPicker3 = (NumberPicker) findViewById(e.minute);
        this.f25978c = numberPicker3;
        numberPicker.setOnValueChangedListener(dVar);
        numberPicker.setMaxFlingSpeedFactor(3.0f);
        numberPicker2.setOnValueChangedListener(dVar);
        numberPicker3.setOnValueChangedListener(dVar);
        numberPicker3.setMinValue(0);
        numberPicker3.setMaxValue(59);
        numberPicker2.setFormatter(NumberPicker.f25992V0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j.DateTimePicker, i10, 0);
        this.f25987n = typedArrayObtainStyledAttributes.getBoolean(j.DateTimePicker_lunarCalendar, false);
        typedArrayObtainStyledAttributes.recycle();
        Resources resources = getResources();
        boolean z4 = resources.getConfiguration().getLayoutDirection() == 1;
        boolean zStartsWith = resources.getString(h.fmt_time_12hour_minute).startsWith("h");
        if ((zStartsWith && z4) || (!zStartsWith && !z4)) {
            ViewGroup viewGroup = (ViewGroup) numberPicker2.getParent();
            viewGroup.removeView(numberPicker2);
            viewGroup.addView(numberPicker2, viewGroup.getChildCount());
        }
        b();
        f(true);
        g();
        h();
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }

    public static void c(NumberPicker numberPicker, int i10) {
        String[] displayedValues = numberPicker.getDisplayedValues();
        if (displayedValues == null || displayedValues.length >= i10 + 1) {
            return;
        }
        numberPicker.setDisplayedValues(null);
    }

    public static int d(C2989a c2989a, C2989a c2989a2) {
        C2989a c2989a3 = (C2989a) c2989a.clone();
        C2989a c2989a4 = (C2989a) c2989a2.clone();
        c2989a3.G(18, 0);
        c2989a3.G(20, 0);
        c2989a3.G(21, 0);
        c2989a3.G(22, 0);
        c2989a4.G(18, 0);
        c2989a4.G(20, 0);
        c2989a4.G(21, 0);
        c2989a4.G(22, 0);
        return (int) (((((c2989a3.f24178a / 1000) / 60) / 60) / 24) - ((((c2989a4.f24178a / 1000) / 60) / 60) / 24));
    }

    public final void a(C2989a c2989a, boolean z4) {
        c2989a.G(22, 0);
        c2989a.G(21, 0);
        int iW = c2989a.w(20) % this.f25982i;
        if (iW != 0) {
            if (!z4) {
                c2989a.a(20, -iW);
                return;
            }
            int iW2 = c2989a.w(20);
            int i10 = this.f25982i;
            if ((iW2 + i10) - iW < 60) {
                c2989a.a(20, i10 - iW);
            } else {
                c2989a.a(18, 1);
                c2989a.G(20, 0);
            }
        }
    }

    public final void b() {
        C2989a c2989a = this.f25984k;
        C2989a c2989a2 = this.f25981h;
        if (c2989a != null) {
            long j10 = c2989a.f24178a;
            if (j10 > c2989a2.f24178a) {
                c2989a2.J(j10, this.f25987n);
            }
        }
        C2989a c2989a3 = this.f25985l;
        if (c2989a3 != null) {
            long j11 = c2989a3.f24178a;
            if (j11 < c2989a2.f24178a) {
                c2989a2.J(j11, this.f25987n);
            }
        }
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    public final String e(int i10, int i11, int i12) {
        a aVar = f25974o;
        if (this.f25987n) {
            if (this.f25979f == null) {
                this.f25979f = new b(getContext());
            }
            aVar = this.f25979f;
        }
        a aVar2 = this.e;
        if (aVar2 != null) {
            aVar = aVar2;
        }
        return aVar.a(i10, i11, i12);
    }

    public final void f(boolean z4) {
        String[] strArr;
        C2989a c2989a = this.f25984k;
        C2989a c2989a2 = this.f25981h;
        int iD = c2989a == null ? Integer.MAX_VALUE : d(c2989a2, c2989a);
        C2989a c2989a3 = this.f25985l;
        int iD2 = c2989a3 != null ? d(c2989a3, c2989a2) : Integer.MAX_VALUE;
        NumberPicker numberPicker = this.f25977a;
        if (iD > 1 || iD2 > 1) {
            c(numberPicker, 4);
            numberPicker.setMinValue(0);
            numberPicker.setMaxValue(4);
            if (iD <= 1) {
                numberPicker.setValue(iD);
                this.f25983j = iD;
                numberPicker.setWrapSelectorWheel(false);
            }
            if (iD2 <= 1) {
                int i10 = 4 - iD2;
                this.f25983j = i10;
                numberPicker.setValue(i10);
                numberPicker.setWrapSelectorWheel(false);
            }
            if (iD > 1 && iD2 > 1) {
                numberPicker.setWrapSelectorWheel(true);
            }
        } else {
            int iD3 = d(this.f25985l, this.f25984k);
            c(numberPicker, iD3);
            numberPicker.setMinValue(0);
            numberPicker.setMaxValue(iD3);
            numberPicker.setValue(iD);
            this.f25983j = iD;
            numberPicker.setWrapSelectorWheel(false);
        }
        int maxValue = (numberPicker.getMaxValue() - numberPicker.getMinValue()) + 1;
        if (z4 || (strArr = this.f25986m) == null || strArr.length != maxValue) {
            this.f25986m = new String[maxValue];
        }
        int value = numberPicker.getValue();
        ThreadLocal<C2989a> threadLocal = f25975p;
        C2989a c2989a4 = threadLocal.get();
        if (c2989a4 == null) {
            c2989a4 = new C2989a();
            threadLocal.set(c2989a4);
        }
        c2989a4.J(c2989a2.f24178a, this.f25987n);
        this.f25986m[value] = e(c2989a4.w(1), c2989a4.w(5), c2989a4.w(9));
        for (int i11 = 1; i11 <= 2; i11++) {
            c2989a4.a(12, 1);
            int i12 = (value + i11) % 5;
            String[] strArr2 = this.f25986m;
            if (i12 >= strArr2.length) {
                break;
            }
            strArr2[i12] = e(c2989a4.w(1), c2989a4.w(5), c2989a4.w(9));
        }
        c2989a4.J(c2989a2.f24178a, this.f25987n);
        for (int i13 = 1; i13 <= 2; i13++) {
            c2989a4.a(12, -1);
            int i14 = ((value - i13) + 5) % 5;
            String[] strArr3 = this.f25986m;
            if (i14 >= strArr3.length) {
                break;
            }
            strArr3[i14] = e(c2989a4.w(1), c2989a4.w(5), c2989a4.w(9));
        }
        numberPicker.setDisplayedValues(this.f25986m);
    }

    public final void g() {
        boolean z4;
        C2989a c2989a = this.f25985l;
        C2989a c2989a2 = this.f25981h;
        NumberPicker numberPicker = this.b;
        if (c2989a == null || d(c2989a2, c2989a) != 0) {
            z4 = false;
        } else {
            numberPicker.setMaxValue(this.f25985l.w(18));
            numberPicker.setWrapSelectorWheel(false);
            z4 = true;
        }
        C2989a c2989a3 = this.f25984k;
        if (c2989a3 != null && d(c2989a2, c2989a3) == 0) {
            numberPicker.setMinValue(this.f25984k.w(18));
            numberPicker.setWrapSelectorWheel(false);
            z4 = true;
        }
        if (!z4) {
            numberPicker.setMinValue(0);
            numberPicker.setMaxValue(23);
            numberPicker.setWrapSelectorWheel(true);
        }
        numberPicker.setValue(c2989a2.w(18));
    }

    public long getTimeInMillis() {
        return this.f25981h.f24178a;
    }

    public final void h() {
        boolean z4;
        C2989a c2989a = this.f25985l;
        C2989a c2989a2 = this.f25981h;
        NumberPicker numberPicker = this.f25978c;
        if (c2989a != null && d(c2989a2, c2989a) == 0 && c2989a2.w(18) == this.f25985l.w(18)) {
            int iW = this.f25985l.w(20);
            numberPicker.setMinValue(0);
            numberPicker.setMaxValue(iW / this.f25982i);
            numberPicker.setWrapSelectorWheel(false);
            z4 = true;
        } else {
            z4 = false;
        }
        C2989a c2989a3 = this.f25984k;
        if (c2989a3 != null && d(c2989a2, c2989a3) == 0 && c2989a2.w(18) == this.f25984k.w(18)) {
            numberPicker.setMinValue(this.f25984k.w(20) / this.f25982i);
            numberPicker.setWrapSelectorWheel(false);
            z4 = true;
        }
        if (!z4) {
            int i10 = this.f25982i;
            int i11 = 60 / i10;
            if (60 % i10 == 0) {
                i11--;
            }
            c(numberPicker, i11);
            numberPicker.setMinValue(0);
            numberPicker.setMaxValue(i11);
            numberPicker.setWrapSelectorWheel(true);
        }
        int maxValue = (numberPicker.getMaxValue() - numberPicker.getMinValue()) + 1;
        String[] strArr = this.d;
        if (strArr == null || strArr.length != maxValue) {
            this.d = new String[maxValue];
            for (int i12 = 0; i12 < maxValue; i12++) {
                this.d[i12] = C3064a.a(NumberPicker.f25992V0.f26066a, (numberPicker.getMinValue() + i12) * this.f25982i);
            }
            numberPicker.setDisplayedValues(this.d);
        }
        numberPicker.setValue(c2989a2.w(20) / this.f25982i);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(DateTimePicker.class.getName());
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(DateTimePicker.class.getName());
    }

    @Override // android.view.View
    public final void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.getText().add(mi.c.a(getContext(), this.f25981h.f24178a, 1420));
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        boolean z4 = savedState.b;
        this.f25987n = z4;
        C2989a c2989a = this.f25981h;
        c2989a.J(savedState.f25988a, z4);
        a(c2989a, true);
        b();
        f(true);
        g();
        h();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        long timeInMillis = getTimeInMillis();
        boolean z4 = this.f25987n;
        SavedState savedState = new SavedState(parcelableOnSaveInstanceState);
        savedState.f25988a = timeInMillis;
        savedState.b = z4;
        return savedState;
    }

    public void setDayFormatter(a aVar) {
        this.e = aVar;
        f(true);
    }

    public void setLunarMode(boolean z4) {
        boolean z7 = this.f25987n;
        this.f25987n = z4;
        f(true);
        if (z7 != this.f25987n) {
            this.f25977a.requestLayout();
        }
    }

    public void setMaxDateTime(long j10) {
        if (j10 <= 0) {
            this.f25985l = null;
        } else {
            C2989a c2989a = new C2989a();
            this.f25985l = c2989a;
            c2989a.J(j10, this.f25987n);
            a(this.f25985l, false);
            C2989a c2989a2 = this.f25984k;
            if (c2989a2 != null) {
                long j11 = c2989a2.f24178a;
                C2989a c2989a3 = this.f25985l;
                if (j11 > c2989a3.f24178a) {
                    c2989a3.J(j11, this.f25987n);
                }
            }
        }
        b();
        f(true);
        g();
        h();
    }

    public void setMinDateTime(long j10) {
        if (j10 <= 0) {
            this.f25984k = null;
        } else {
            C2989a c2989a = new C2989a();
            this.f25984k = c2989a;
            c2989a.J(j10, this.f25987n);
            if (this.f25984k.w(21) != 0 || this.f25984k.w(22) != 0) {
                this.f25984k.a(20, 1);
            }
            a(this.f25984k, true);
            C2989a c2989a2 = this.f25985l;
            if (c2989a2 != null) {
                long j11 = c2989a2.f24178a;
                C2989a c2989a3 = this.f25984k;
                if (j11 < c2989a3.f24178a) {
                    c2989a3.J(j11, this.f25987n);
                }
            }
        }
        b();
        f(true);
        g();
        h();
    }

    public void setMinuteInterval(@IntRange(from = 1, to = 30) int i10) {
        if (this.f25982i == i10) {
            return;
        }
        this.f25982i = i10;
        a(this.f25981h, true);
        b();
        g();
        h();
    }

    public void setOnTimeChangedListener(c cVar) {
        this.f25980g = cVar;
    }
}
