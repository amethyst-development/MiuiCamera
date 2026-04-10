package miuix.preference;

import A.B2;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.Switch;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.preference.PreferenceViewHolder;
import bh.ViewOnClickListenerC1401a;
import mi.C2989a;
import mi.c;
import miuix.pickerwidget.widget.DateTimePicker;
import miuix.slidingwidget.widget.SlidingButton;
import vi.C3560A;
import vi.D;
import vi.E;
import vi.s;
import vi.w;

/* JADX INFO: loaded from: classes6.dex */
public class StretchablePickerPreference extends StretchableWidgetPreference {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C2989a f26362o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final DateTimePicker.b f26363p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Context f26364q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f26365r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f26366s;

    public class a extends AccessibilityDelegateCompat {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ SlidingButton f26367a;
        public final /* synthetic */ TextView b;

        public a(SlidingButton slidingButton, TextView textView) {
            this.f26367a = slidingButton;
            this.b = textView;
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public final void onInitializeAccessibilityNodeInfo(@NonNull View view, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.setCheckable(true);
            accessibilityNodeInfoCompat.setClassName(Switch.class.getName());
            accessibilityNodeInfoCompat.setChecked(this.f26367a.isChecked());
            accessibilityNodeInfoCompat.setContentDescription(this.b.getText());
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public StretchablePickerPreference(Context context, AttributeSet attributeSet) {
        int i10 = s.stretchablePickerPreferenceStyle;
        super(context, attributeSet, i10);
        this.f26362o = new C2989a();
        this.f26364q = context;
        DateTimePicker.b bVar = new DateTimePicker.b();
        bVar.f25989a = context.getApplicationContext();
        this.f26363p = bVar;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3560A.StretchablePickerPreference, i10, 0);
        this.f26365r = typedArrayObtainStyledAttributes.getBoolean(C3560A.StretchablePickerPreference_show_lunar, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void i(long j10, boolean z4) {
        Context context = this.f26364q;
        if (!z4) {
            this.f26371i.setText(c.a(context, j10, 908));
            return;
        }
        C2989a c2989a = this.f26362o;
        this.f26371i.setText(B2.g(this.f26363p.a(c2989a.w(1), c2989a.w(5), c2989a.w(9)), " ", c.a(context, j10, 12)));
    }

    @Override // miuix.preference.StretchableWidgetPreference, miuix.preference.BasePreference, androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        boolean z4;
        View view = preferenceViewHolder.itemView;
        FrameLayout frameLayout = (FrameLayout) view.findViewById(w.lunar_layout);
        DateTimePicker dateTimePicker = (DateTimePicker) view.findViewById(w.datetime_picker);
        SlidingButton slidingButton = (SlidingButton) view.findViewById(w.lunar_button);
        TextView textView = (TextView) view.findViewById(w.lunar_text);
        if (!this.f26365r) {
            frameLayout.setVisibility(8);
        } else if (textView != null) {
            if (TextUtils.isEmpty(null)) {
                z4 = false;
            } else {
                textView.setText((CharSequence) null);
                z4 = true;
            }
            frameLayout.setFocusable(z4);
            slidingButton.setFocusable(!z4);
            if (z4) {
                frameLayout.setOnClickListener(new ViewOnClickListenerC1401a(1, this, slidingButton, dateTimePicker));
                if (this.d) {
                    textView.setImportantForAccessibility(2);
                    slidingButton.setImportantForAccessibility(2);
                    ViewCompat.setAccessibilityDelegate(frameLayout, new a(slidingButton, textView));
                }
            } else {
                frameLayout.setOnClickListener(null);
            }
        }
        dateTimePicker.setMinuteInterval(0);
        dateTimePicker.getTimeInMillis();
        super.onBindViewHolder(preferenceViewHolder);
        slidingButton.setOnPerformCheckedChangeListener(new E(this, dateTimePicker));
        i(dateTimePicker.getTimeInMillis(), this.f26366s);
        dateTimePicker.setOnTimeChangedListener(new D(this));
    }
}
