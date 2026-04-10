package miuix.preference;

import android.R;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Looper;
import android.os.MessageQueue;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.preference.PreferenceViewHolder;
import com.xiaomi.microfilm.vlog.vv.s;
import miuix.view.HapticCompat;
import miuix.view.g;
import vi.B;
import vi.f;
import vi.x;

/* JADX INFO: loaded from: classes6.dex */
public class RadioButtonPreference extends BaseCheckBoxPreference implements Checkable, MessageQueue.IdleHandler {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f26324f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public View f26325g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f26326h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public f f26327i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public View f26328j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public s f26329k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public CompoundButton f26330l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f26331m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f26332n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f26333o;

    public RadioButtonPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, vi.s.radioButtonPreferenceStyle);
        h(attributeSet);
        this.f26326h = true;
        Looper.myQueue().addIdleHandler(this);
    }

    @Override // androidx.preference.Preference
    public final boolean callChangeListener(Object obj) {
        f fVar = this.f26327i;
        boolean z4 = (fVar != null ? fVar.a(this, obj) : true) && super.callChangeListener(obj);
        if (!z4 && this.f26324f) {
            this.f26324f = false;
        }
        return z4;
    }

    @Override // androidx.preference.Preference
    public final void notifyChanged() {
        super.notifyChanged();
        int i10 = this.f26333o;
        if (i10 > 0) {
            this.f26333o = i10 - 1;
        }
        this.f26331m = true;
        f fVar = this.f26327i;
        if (fVar != null) {
            fVar.b(this);
        }
    }

    @Override // androidx.preference.Preference
    public final void onAttached() {
        super.onAttached();
        this.f26332n = true;
        if (getParent() instanceof RadioSetPreferenceCategory) {
            setLayoutResource(x.miuix_preference_flexible_radiobutton);
        } else {
            setLayoutResource(x.miuix_preference_radiobutton_two_state_background_flexible);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v4, resolved type: android.view.View */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // miuix.preference.BaseCheckBoxPreference, androidx.preference.CheckBoxPreference, androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        View view = preferenceViewHolder.itemView;
        this.f26328j = view;
        View viewFindViewById = view.findViewById(R.id.title);
        this.f26325g = viewFindViewById;
        if (viewFindViewById instanceof TextView) {
            ((TextView) viewFindViewById).setFallbackLineSpacing(this.f26326h);
        }
        KeyEvent.Callback callback = this.f26325g;
        if (callback instanceof Checkable) {
            ((Checkable) callback).setChecked(isChecked());
        }
        View viewFindViewById2 = view.findViewById(R.id.summary);
        if (viewFindViewById2 instanceof Checkable) {
            ((Checkable) viewFindViewById2).setChecked(isChecked());
        }
        View viewFindViewById3 = view.findViewById(R.id.checkbox);
        if (viewFindViewById3 != null && (viewFindViewById3 instanceof CompoundButton) && isChecked()) {
            CompoundButton compoundButton = (CompoundButton) viewFindViewById3;
            this.f26330l = compoundButton;
            boolean z4 = this.f26324f;
            Drawable buttonDrawable = compoundButton.getButtonDrawable();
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
                        if (this.f26333o <= 0 && this.f26331m && !this.f26332n) {
                            animatedVectorDrawable.start();
                            s sVar = new s(animatedVectorDrawable, 11);
                            this.f26329k = sVar;
                            compoundButton.post(sVar);
                        } else {
                            animatedVectorDrawable.start();
                            animatedVectorDrawable.stop();
                        }
                        this.f26333o = 0;
                        this.f26332n = false;
                        this.f26331m = false;
                    }
                }
            }
            this.f26324f = false;
        }
        if (this.d) {
            if (viewFindViewById3 != null) {
                viewFindViewById3.setImportantForAccessibility(2);
            }
            ViewCompat.setAccessibilityDelegate(view, new B(this, viewFindViewById2));
        }
    }

    @Override // androidx.preference.TwoStatePreference, androidx.preference.Preference
    public final void onClick() {
        View view;
        this.f26324f = true;
        this.f26333o = 2;
        this.f26332n = false;
        super.onClick();
        if (!this.f26324f || (view = this.f26328j) == null) {
            return;
        }
        HapticCompat.performHapticFeedbackAsync(view, g.f26597A, g.f26605f);
    }

    @Override // androidx.preference.Preference
    public final void onDetached() {
        super.onDetached();
        Looper.myQueue().removeIdleHandler(this);
        SharedPreferences sharedPreferences = getSharedPreferences();
        if (sharedPreferences != null) {
            sharedPreferences.edit().remove(getKey()).apply();
        }
        CompoundButton compoundButton = this.f26330l;
        if (compoundButton != null) {
            compoundButton.removeCallbacks(this.f26329k);
            this.f26330l = null;
        }
        this.f26329k = null;
    }

    @Override // android.os.MessageQueue.IdleHandler
    public final boolean queueIdle() {
        return false;
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!isChecked());
    }
}
