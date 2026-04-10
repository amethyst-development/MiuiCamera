package miuix.pickerwidget.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Locale;
import li.C2928a;
import li.e;
import li.f;
import li.h;
import li.i;
import li.j;
import mi.C2989a;
import miuix.pickerwidget.widget.NumberPicker;
import ni.C3064a;

/* JADX INFO: loaded from: classes6.dex */
public class DatePicker extends FrameLayout {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static String[] f25956p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static String[] f25957q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static String[] f25958r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static String f25959s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinearLayout f25960a;
    public final NumberPicker b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final NumberPicker f25961c;
    public final NumberPicker d;
    public Locale e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String[] f25962f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public char[] f25963g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final SimpleDateFormat f25964h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f25965i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C2989a f25966j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C2989a f25967k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C2989a f25968l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C2989a f25969m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f25970n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f25971o;

    /* JADX WARN: Illegal instructions before constructor call */
    public DatePicker(Context context, AttributeSet attributeSet) {
        int i10;
        String[] strArr;
        int i11 = li.b.datePickerStyle;
        super(context, attributeSet, i11);
        this.f25964h = new SimpleDateFormat("MM/dd/yyyy");
        this.f25970n = true;
        this.f25971o = false;
        if (f25956p == null) {
            f25956p = mi.b.a(getContext()).f24180a.getStringArray(C2928a.chinese_days);
        }
        if (f25957q == null) {
            f25957q = mi.b.a(getContext()).f24180a.getStringArray(C2928a.chinese_months);
            Resources resources = getContext().getResources();
            int i12 = 0;
            while (true) {
                strArr = f25957q;
                if (i12 >= strArr.length) {
                    break;
                }
                StringBuilder sb2 = new StringBuilder();
                String[] strArr2 = f25957q;
                sb2.append(strArr2[i12]);
                sb2.append(resources.getString(h.chinese_month));
                strArr2[i12] = sb2.toString();
                i12++;
            }
            f25958r = new String[strArr.length + 1];
        }
        if (f25959s == null) {
            f25959s = mi.b.a(getContext()).f24180a.getStringArray(C2928a.chinese_leap_months)[1];
        }
        C2989a c2989a = new C2989a();
        this.f25966j = c2989a;
        this.f25967k = new C2989a();
        this.f25968l = new C2989a();
        C2989a c2989a2 = new C2989a();
        this.f25969m = c2989a2;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j.DatePicker, i11, i.Widget_DatePicker);
        boolean z4 = typedArrayObtainStyledAttributes.getBoolean(j.DatePicker_spinnersShown, true);
        int i13 = typedArrayObtainStyledAttributes.getInt(j.DatePicker_startYear, 1900);
        int i14 = typedArrayObtainStyledAttributes.getInt(j.DatePicker_endYear, 2100);
        String string = typedArrayObtainStyledAttributes.getString(j.DatePicker_minDate);
        String string2 = typedArrayObtainStyledAttributes.getString(j.DatePicker_maxDate);
        int i15 = f.miuix_appcompat_date_picker;
        this.f25971o = typedArrayObtainStyledAttributes.getBoolean(j.DatePicker_lunarCalendar, false);
        boolean z7 = typedArrayObtainStyledAttributes.getBoolean(j.DatePicker_showYear, true);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(j.DatePicker_showMonth, true);
        boolean z11 = typedArrayObtainStyledAttributes.getBoolean(j.DatePicker_showDay, true);
        typedArrayObtainStyledAttributes.recycle();
        setCurrentLocale(Locale.getDefault());
        ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(i15, (ViewGroup) this, true);
        a aVar = new a(this);
        this.f25960a = (LinearLayout) findViewById(e.pickers);
        NumberPicker numberPicker = (NumberPicker) findViewById(e.day);
        this.b = numberPicker;
        numberPicker.setOnLongPressUpdateInterval(100L);
        numberPicker.setOnValueChangedListener(aVar);
        if (!z11) {
            numberPicker.setVisibility(8);
        }
        NumberPicker numberPicker2 = (NumberPicker) findViewById(e.month);
        this.f25961c = numberPicker2;
        numberPicker2.setMinValue(0);
        numberPicker2.setMaxValue(this.f25965i - 1);
        numberPicker2.setDisplayedValues(this.f25962f);
        numberPicker2.setOnLongPressUpdateInterval(200L);
        numberPicker2.setOnValueChangedListener(aVar);
        if (!z10) {
            numberPicker2.setVisibility(8);
        }
        NumberPicker numberPicker3 = (NumberPicker) findViewById(e.year);
        this.d = numberPicker3;
        numberPicker3.setOnLongPressUpdateInterval(100L);
        numberPicker3.setOnValueChangedListener(aVar);
        if (!z7) {
            numberPicker3.setVisibility(8);
        }
        if (numberPicker != null && numberPicker3 != null) {
            numberPicker.setFormatter(NumberPicker.f25992V0);
            numberPicker3.setFormatter(new NumberPicker.e());
        }
        if (z4) {
            i10 = 1;
            setSpinnersShown(z4);
        } else {
            i10 = 1;
            setSpinnersShown(true);
        }
        c2989a2.J(System.currentTimeMillis(), this.f25971o);
        e(c2989a2.w(i10), c2989a2.w(5), c2989a2.w(9));
        g();
        c2989a.J(0L, this.f25971o);
        if (TextUtils.isEmpty(string)) {
            if (!b("1/31/1900", c2989a)) {
                c2989a.H(i13, 0, 1);
            }
        } else if (!b(string, c2989a)) {
            c2989a.H(i13, 0, 1);
        }
        setMinDate(c2989a.f24178a);
        c2989a.J(0L, this.f25971o);
        if (TextUtils.isEmpty(string2) || !b(string2, c2989a)) {
            c2989a.H(i14, 11, 31);
        }
        setMaxDate(c2989a.f24178a);
        c();
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }

    public static int a(C2989a c2989a, boolean z4) {
        if (!z4) {
            return c2989a.w(5);
        }
        int iW = c2989a.w(6);
        int iA = C2989a.A(c2989a.f24179c[2]);
        return iA >= 0 ? (c2989a.f24179c[8] != 1 && iW <= iA) ? iW : iW + 1 : iW;
    }

    public static void f(NumberPicker numberPicker, int i10, int i11) {
        ((TextView) numberPicker.findViewById(e.number_picker_input)).setImeOptions(i11 < i10 + (-1) ? 5 : 6);
    }

    private void setCurrentLocale(Locale locale) {
        NumberPicker numberPicker;
        if (locale.equals(this.e)) {
            return;
        }
        this.e = locale;
        this.f25965i = this.f25966j.x(5) + 1;
        d();
        NumberPicker numberPicker2 = this.b;
        if (numberPicker2 == null || (numberPicker = this.d) == null) {
            return;
        }
        numberPicker2.setFormatter(NumberPicker.f25992V0);
        numberPicker.setFormatter(new NumberPicker.e());
    }

    public final boolean b(String str, C2989a c2989a) {
        try {
            c2989a.J(this.f25964h.parse(str).getTime(), this.f25971o);
            return true;
        } catch (ParseException unused) {
            Log.w("DatePicker", "Date: " + str + " not in format: MM/dd/yyyy");
            return false;
        }
    }

    public final void c() {
        LinearLayout linearLayout = this.f25960a;
        linearLayout.removeAllViews();
        char[] dateFormatOrder = this.f25963g;
        if (dateFormatOrder == null) {
            dateFormatOrder = DateFormat.getDateFormatOrder(getContext());
        }
        int length = dateFormatOrder.length;
        for (int i10 = 0; i10 < length; i10++) {
            char c6 = dateFormatOrder[i10];
            if (c6 == 'M') {
                NumberPicker numberPicker = this.f25961c;
                linearLayout.addView(numberPicker);
                f(numberPicker, length, i10);
            } else if (c6 == 'd') {
                NumberPicker numberPicker2 = this.b;
                linearLayout.addView(numberPicker2);
                f(numberPicker2, length, i10);
            } else {
                if (c6 != 'y') {
                    throw new IllegalArgumentException();
                }
                NumberPicker numberPicker3 = this.d;
                linearLayout.addView(numberPicker3);
                f(numberPicker3, length, i10);
            }
        }
    }

    public final void d() {
        int i10 = 0;
        if (this.f25971o) {
            int iA = C2989a.A(this.f25969m.f24179c[2]);
            if (iA < 0) {
                this.f25962f = f25957q;
                return;
            }
            String[] strArr = f25958r;
            this.f25962f = strArr;
            int i11 = iA + 1;
            System.arraycopy(f25957q, 0, strArr, 0, i11);
            String[] strArr2 = f25957q;
            System.arraycopy(strArr2, iA, this.f25962f, i11, strArr2.length - iA);
            this.f25962f[i11] = f25959s + this.f25962f[i11];
            return;
        }
        if (com.xiaomi.onetrack.h.d.a.f20309r.equals(this.e.getLanguage().toLowerCase())) {
            this.f25962f = mi.b.a(getContext()).f24180a.getStringArray(C2928a.months_short);
            return;
        }
        this.f25962f = new String[12];
        while (true) {
            String[] strArr3 = this.f25962f;
            if (i10 >= strArr3.length) {
                return;
            }
            int i12 = i10 + 1;
            strArr3[i10] = C3064a.a(NumberPicker.f25992V0.f26066a, i12);
            i10 = i12;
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

    public final void e(int i10, int i11, int i12) {
        this.f25969m.H(i10, i11, i12);
        C2989a c2989a = this.f25969m;
        C2989a c2989a2 = this.f25967k;
        long j10 = c2989a.f24178a;
        long j11 = c2989a2.f24178a;
        if (j10 < j11) {
            c2989a.J(j11, this.f25971o);
            return;
        }
        long j12 = this.f25968l.f24178a;
        if (j10 > j12) {
            c2989a.J(j12, this.f25971o);
        }
    }

    public final void g() {
        boolean z4 = this.f25971o;
        NumberPicker numberPicker = this.d;
        NumberPicker numberPicker2 = this.b;
        NumberPicker numberPicker3 = this.f25961c;
        if (z4) {
            numberPicker2.setLabel(null);
            numberPicker3.setLabel(null);
            numberPicker.setLabel(null);
        } else {
            numberPicker2.setLabel(getContext().getString(h.date_picker_label_day));
            numberPicker3.setLabel(getContext().getString(h.date_picker_label_month));
            numberPicker.setLabel(getContext().getString(h.date_picker_label_year));
        }
        numberPicker2.setDisplayedValues(null);
        numberPicker2.setMinValue(1);
        boolean z7 = this.f25971o;
        C2989a c2989a = this.f25969m;
        numberPicker2.setMaxValue(z7 ? c2989a.x(10) : c2989a.x(9));
        numberPicker2.setWrapSelectorWheel(true);
        numberPicker3.setDisplayedValues(null);
        numberPicker3.setMinValue(0);
        int i10 = 11;
        if (this.f25971o && C2989a.A(c2989a.f24179c[2]) >= 0) {
            i10 = 12;
        }
        numberPicker3.setMaxValue(i10);
        numberPicker3.setWrapSelectorWheel(true);
        int i11 = this.f25971o ? 2 : 1;
        int iW = c2989a.w(i11);
        C2989a c2989a2 = this.f25967k;
        if (iW == c2989a2.w(i11)) {
            numberPicker3.setMinValue(a(c2989a2, this.f25971o));
            numberPicker3.setWrapSelectorWheel(false);
            int i12 = this.f25971o ? 6 : 5;
            if (c2989a.w(i12) == c2989a2.w(i12)) {
                numberPicker2.setMinValue(this.f25971o ? c2989a2.w(10) : c2989a2.w(9));
                numberPicker2.setWrapSelectorWheel(false);
            }
        }
        int iW2 = c2989a.w(i11);
        C2989a c2989a3 = this.f25968l;
        if (iW2 == c2989a3.w(i11)) {
            numberPicker3.setMaxValue(a(c2989a3, this.f25971o));
            numberPicker3.setWrapSelectorWheel(false);
            numberPicker3.setDisplayedValues(null);
            int i13 = this.f25971o ? 6 : 5;
            if (c2989a.w(i13) == c2989a3.w(i13)) {
                numberPicker2.setMaxValue(this.f25971o ? c2989a3.w(10) : c2989a3.w(9));
                numberPicker2.setWrapSelectorWheel(false);
            }
        }
        numberPicker3.setDisplayedValues((String[]) Arrays.copyOfRange(this.f25962f, numberPicker3.getMinValue(), this.f25962f.length));
        if (this.f25971o) {
            numberPicker2.setDisplayedValues((String[]) Arrays.copyOfRange(f25956p, numberPicker2.getMinValue() - 1, f25956p.length));
        }
        int i14 = this.f25971o ? 2 : 1;
        numberPicker.setMinValue(c2989a2.w(i14));
        numberPicker.setMaxValue(c2989a3.w(i14));
        numberPicker.setWrapSelectorWheel(false);
        if (this.f25971o) {
            numberPicker.setValue(c2989a.w(2));
            numberPicker3.setValue(a(c2989a, true));
            numberPicker2.setValue(c2989a.w(10));
        } else {
            numberPicker.setValue(c2989a.w(1));
            numberPicker3.setValue(c2989a.w(5));
            numberPicker2.setValue(c2989a.w(9));
        }
    }

    public int getDayOfMonth() {
        return this.f25969m.w(this.f25971o ? 10 : 9);
    }

    public long getMaxDate() {
        return this.f25968l.f24178a;
    }

    public long getMinDate() {
        return this.f25967k.f24178a;
    }

    public int getMonth() {
        boolean z4 = this.f25971o;
        C2989a c2989a = this.f25969m;
        if (z4) {
            return c2989a.f24179c[8] == 1 ? c2989a.w(6) + 12 : c2989a.w(6);
        }
        return c2989a.w(5);
    }

    public boolean getSpinnersShown() {
        return this.f25960a.isShown();
    }

    public int getYear() {
        return this.f25969m.w(this.f25971o ? 2 : 1);
    }

    @Override // android.view.View
    public final boolean isEnabled() {
        return this.f25970n;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        setCurrentLocale(configuration.locale);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(DatePicker.class.getName());
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(DatePicker.class.getName());
    }

    @Override // android.view.View
    public final void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.getText().add(mi.c.a(getContext(), this.f25969m.f24178a, 896));
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        e(savedState.f25972a, savedState.b, savedState.f25973c);
        boolean z4 = this.f25971o;
        boolean z7 = savedState.d;
        if (z4 != z7) {
            this.f25971o = z7;
            d();
        }
        g();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        C2989a c2989a = this.f25969m;
        return new SavedState(parcelableOnSaveInstanceState, c2989a.w(1), c2989a.w(5), c2989a.w(9), this.f25971o);
    }

    public void setDateFormatOrder(char[] cArr) {
        this.f25963g = cArr;
        c();
    }

    @Override // android.view.View
    public void setEnabled(boolean z4) {
        if (this.f25970n == z4) {
            return;
        }
        super.setEnabled(z4);
        this.b.setEnabled(z4);
        this.f25961c.setEnabled(z4);
        this.d.setEnabled(z4);
        this.f25970n = z4;
    }

    public void setLunarMode(boolean z4) {
        if (z4 != this.f25971o) {
            this.f25971o = z4;
            d();
            g();
        }
    }

    public void setMaxDate(long j10) {
        boolean z4 = this.f25971o;
        C2989a c2989a = this.f25966j;
        c2989a.J(j10, z4);
        int iW = c2989a.w(1);
        C2989a c2989a2 = this.f25968l;
        if (iW == c2989a2.w(1) && c2989a.w(12) == c2989a2.w(12)) {
            return;
        }
        c2989a2.J(j10, this.f25971o);
        C2989a c2989a3 = this.f25969m;
        long j11 = c2989a3.f24178a;
        long j12 = c2989a2.f24178a;
        if (j11 > j12) {
            c2989a3.J(j12, this.f25971o);
            d();
        }
        g();
    }

    public void setMinDate(long j10) {
        boolean z4 = this.f25971o;
        C2989a c2989a = this.f25966j;
        c2989a.J(j10, z4);
        int iW = c2989a.w(1);
        C2989a c2989a2 = this.f25967k;
        if (iW == c2989a2.w(1) && c2989a.w(12) == c2989a2.w(12)) {
            return;
        }
        c2989a2.J(j10, this.f25971o);
        C2989a c2989a3 = this.f25969m;
        long j11 = c2989a3.f24178a;
        long j12 = c2989a2.f24178a;
        if (j11 < j12) {
            c2989a3.J(j12, this.f25971o);
            d();
        }
        g();
    }

    public void setSpinnersShown(boolean z4) {
        this.f25960a.setVisibility(z4 ? 0 : 8);
    }

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f25972a;
        public final int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f25973c;
        public final boolean d;

        public class a implements Parcelable.Creator<SavedState> {
            /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
            @Override // android.os.Parcelable.Creator
            public final SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            /* JADX DEBUG: Return type fixed from 'java.lang.Object[]' to match base method */
            @Override // android.os.Parcelable.Creator
            public final SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public SavedState(Parcelable parcelable, int i10, int i11, int i12, boolean z4) {
            super(parcelable);
            this.f25972a = i10;
            this.b = i11;
            this.f25973c = i12;
            this.d = z4;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f25972a);
            parcel.writeInt(this.b);
            parcel.writeInt(this.f25973c);
            parcel.writeInt(this.d ? 1 : 0);
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.f25972a = parcel.readInt();
            this.b = parcel.readInt();
            this.f25973c = parcel.readInt();
            this.d = parcel.readInt() == 1;
        }
    }
}
