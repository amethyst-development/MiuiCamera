package miuix.pickerwidget.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import java.util.Locale;
import li.C2928a;
import li.e;
import li.f;
import li.h;
import mi.C2989a;
import pi.ViewOnClickListenerC3168b;

/* JADX INFO: loaded from: classes6.dex */
public class TimePicker extends FrameLayout {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a f26075k = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f26076a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final NumberPicker f26077c;
    public final NumberPicker d;
    public final NumberPicker e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Button f26078f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f26079g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public b f26080h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C2989a f26081i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Locale f26082j;

    public class a implements b {
    }

    public interface b {
    }

    public TimePicker(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f26079g = true;
        setCurrentLocale(Locale.getDefault());
        ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(f.miuix_appcompat_time_picker, (ViewGroup) this, true);
        NumberPicker numberPicker = (NumberPicker) findViewById(e.hour);
        this.f26077c = numberPicker;
        numberPicker.setOnValueChangedListener(new miuix.pickerwidget.widget.b(this));
        int i10 = e.number_picker_input;
        ((EditText) numberPicker.findViewById(i10)).setImeOptions(5);
        NumberPicker numberPicker2 = (NumberPicker) findViewById(e.minute);
        this.d = numberPicker2;
        numberPicker2.setMinValue(0);
        numberPicker2.setMaxValue(59);
        numberPicker2.setOnLongPressUpdateInterval(100L);
        numberPicker2.setFormatter(NumberPicker.f25992V0);
        numberPicker2.setOnValueChangedListener(new c(this));
        ((EditText) numberPicker2.findViewById(i10)).setImeOptions(5);
        View viewFindViewById = findViewById(e.amPm);
        if (viewFindViewById instanceof Button) {
            this.e = null;
            Button button = (Button) viewFindViewById;
            this.f26078f = button;
            button.setOnClickListener(new ViewOnClickListenerC3168b(this));
        } else {
            this.f26078f = null;
            NumberPicker numberPicker3 = (NumberPicker) viewFindViewById;
            this.e = numberPicker3;
            numberPicker3.setMinValue(0);
            numberPicker3.setMaxValue(1);
            numberPicker3.setDisplayedValues(mi.b.a(getContext()).f24180a.getStringArray(C2928a.am_pms));
            numberPicker3.setOnValueChangedListener(new d(this));
            ((EditText) numberPicker3.findViewById(i10)).setImeOptions(6);
        }
        if (getContext().getString(h.fmt_time_12hour_pm).startsWith("a")) {
            ViewGroup viewGroup = (ViewGroup) findViewById(e.timePickerLayout);
            viewGroup.removeView(viewFindViewById);
            viewGroup.addView(viewFindViewById, 0);
        }
        c();
        b();
        setOnTimeChangedListener(f26075k);
        setCurrentHour(Integer.valueOf(this.f26081i.w(18)));
        setCurrentMinute(Integer.valueOf(this.f26081i.w(20)));
        if (!this.f26079g) {
            setEnabled(false);
        }
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }

    private void setCurrentLocale(Locale locale) {
        if (locale.equals(this.f26082j)) {
            return;
        }
        this.f26082j = locale;
        if (this.f26081i == null) {
            this.f26081i = new C2989a();
        }
    }

    public final void a() {
        sendAccessibilityEvent(4);
        b bVar = this.f26080h;
        if (bVar != null) {
            getCurrentHour().intValue();
            getCurrentMinute().intValue();
            bVar.getClass();
        }
    }

    public final void b() {
        boolean z4 = this.f26076a;
        Button button = this.f26078f;
        NumberPicker numberPicker = this.e;
        if (!z4) {
            int i10 = !this.b ? 1 : 0;
            if (numberPicker != null) {
                numberPicker.setValue(i10);
                numberPicker.setVisibility(0);
            } else {
                button.setText(mi.b.a(getContext()).f24180a.getStringArray(C2928a.am_pms)[i10]);
                button.setVisibility(0);
            }
        } else if (numberPicker != null) {
            numberPicker.setVisibility(8);
        } else {
            button.setVisibility(8);
        }
        sendAccessibilityEvent(4);
    }

    public final void c() {
        boolean z4 = this.f26076a;
        NumberPicker numberPicker = this.f26077c;
        if (z4) {
            numberPicker.setMinValue(0);
            numberPicker.setMaxValue(23);
            numberPicker.setFormatter(NumberPicker.f25992V0);
        } else {
            numberPicker.setMinValue(1);
            numberPicker.setMaxValue(12);
            numberPicker.setFormatter(null);
        }
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.View
    public int getBaseline() {
        return this.f26077c.getBaseline();
    }

    public Integer getCurrentHour() {
        int value = this.f26077c.getValue();
        return this.f26076a ? Integer.valueOf(value) : this.b ? Integer.valueOf(value % 12) : Integer.valueOf((value % 12) + 12);
    }

    public Integer getCurrentMinute() {
        return Integer.valueOf(this.d.getValue());
    }

    @Override // android.view.View
    public final boolean isEnabled() {
        return this.f26079g;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        setCurrentLocale(configuration.locale);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(TimePicker.class.getName());
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(TimePicker.class.getName());
    }

    @Override // android.view.View
    public final void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        int i10 = this.f26076a ? 44 : 28;
        this.f26081i.G(18, getCurrentHour().intValue());
        this.f26081i.G(20, getCurrentMinute().intValue());
        accessibilityEvent.getText().add(mi.c.a(getContext(), this.f26081i.f24178a, i10));
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setCurrentHour(Integer.valueOf(savedState.f26083a));
        setCurrentMinute(Integer.valueOf(savedState.b));
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        return new SavedState(super.onSaveInstanceState(), getCurrentHour().intValue(), getCurrentMinute().intValue());
    }

    public void set24HourView(Boolean bool) {
        if (this.f26076a == bool.booleanValue()) {
            return;
        }
        this.f26076a = bool.booleanValue();
        Integer currentHour = getCurrentHour();
        currentHour.intValue();
        c();
        setCurrentHour(currentHour);
        b();
    }

    public void setCurrentHour(Integer num) {
        if (num == null || num.equals(getCurrentHour())) {
            return;
        }
        if (!this.f26076a) {
            if (num.intValue() >= 12) {
                this.b = false;
                if (num.intValue() > 12) {
                    num = Integer.valueOf(num.intValue() - 12);
                }
            } else {
                this.b = true;
                if (num.intValue() == 0) {
                    num = 12;
                }
            }
            b();
        }
        this.f26077c.setValue(num.intValue());
        a();
    }

    public void setCurrentMinute(Integer num) {
        if (num.equals(getCurrentMinute())) {
            return;
        }
        this.d.setValue(num.intValue());
        a();
    }

    @Override // android.view.View
    public void setEnabled(boolean z4) {
        if (this.f26079g == z4) {
            return;
        }
        super.setEnabled(z4);
        this.d.setEnabled(z4);
        this.f26077c.setEnabled(z4);
        NumberPicker numberPicker = this.e;
        if (numberPicker != null) {
            numberPicker.setEnabled(z4);
        } else {
            this.f26078f.setEnabled(z4);
        }
        this.f26079g = z4;
    }

    public void setOnTimeChangedListener(b bVar) {
        this.f26080h = bVar;
    }

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26083a;
        public final int b;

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
        public SavedState(Parcelable parcelable, int i10, int i11) {
            super(parcelable);
            this.f26083a = i10;
            this.b = i11;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f26083a);
            parcel.writeInt(this.b);
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.f26083a = parcel.readInt();
            this.b = parcel.readInt();
        }
    }
}
