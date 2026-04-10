package miuix.pickerwidget.widget;

import A.C0644w3;
import A.X;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.StateListDrawable;
import android.media.SoundPool;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.method.NumberKeyListener;
import android.util.ArrayMap;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.DecelerateInterpolator;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Scroller;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.ViewUtils;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import com.market.sdk.utils.Constants$Properties;
import java.util.Arrays;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicInteger;
import miuix.view.HapticCompat;
import ni.C3064a;
import oi.C3114a;
import pi.ViewOnFocusChangeListenerC3167a;

/* JADX INFO: loaded from: classes6.dex */
public class NumberPicker extends LinearLayout {

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    public static final AtomicInteger f25991U0 = new AtomicInteger(0);

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    public static final e f25992V0 = new e(0);

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    public static final char[] f25993W0 = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9'};

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public final int f25994A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public String f25995B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public float f25996C0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public int f25997D0;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public int f25998E0;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public float f25999F0;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public int f26000G0;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public final int f26001H0;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    public float f26002I0;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    public float f26003J0;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    public final int f26004K0;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    public final int f26005L0;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    public final int f26006M0;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    public final int f26007N0;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public final int f26008O0;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    public CharSequence f26009P0;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    public float f26010Q0;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    public String f26011R0;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    public String f26012S0;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    public boolean f26013T0;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public int f26014V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public int f26015W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26016a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final Scroller f26017a0;
    public final int b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final Scroller f26018b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f26019c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f26020c0;
    public j d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public i f26021d0;
    public final EditText e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public b f26022e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f26023f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public a f26024f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f26025g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public float f26026g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f26027h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public long f26028h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f26029i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public float f26030i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f26031j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public VelocityTracker f26032j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f26033k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final int f26034k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f26035l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final int f26036l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f26037m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final int f26038m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String[] f26039n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public boolean f26040n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f26041o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final boolean f26042o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f26043p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final int f26044p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f26045q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public int f26046q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public g f26047r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public boolean f26048r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public c f26049s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public boolean f26050s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f26051t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public int f26052t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final SparseArray<String> f26053u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public int f26054u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public boolean f26055v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int[] f26056w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public boolean f26057w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Paint f26058x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public final h f26059x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f26060y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public int f26061y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public final Paint f26062z0;

    public static class CustomEditText extends AppCompatEditText {
        public CustomEditText(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        @Override // android.widget.TextView
        public final void onEditorAction(int i10) {
            super.onEditorAction(i10);
            if (i10 == 6) {
                clearFocus();
            }
        }
    }

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            NumberPicker.this.f26048r0 = true;
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f26064a;

        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean z4 = this.f26064a;
            AtomicInteger atomicInteger = NumberPicker.f25991U0;
            NumberPicker numberPicker = NumberPicker.this;
            numberPicker.a(z4);
            numberPicker.postDelayed(this, numberPicker.f26051t);
        }
    }

    public interface c {
    }

    public class d extends NumberKeyListener {
        public d() {
        }

        @Override // android.text.method.NumberKeyListener, android.text.InputFilter
        public final CharSequence filter(CharSequence charSequence, int i10, int i11, Spanned spanned, int i12, int i13) {
            NumberPicker numberPicker = NumberPicker.this;
            if (numberPicker.f26039n == null) {
                CharSequence charSequenceFilter = super.filter(charSequence, i10, i11, spanned, i12, i13);
                if (charSequenceFilter == null) {
                    charSequenceFilter = charSequence.subSequence(i10, i11);
                }
                String str = String.valueOf(spanned.subSequence(0, i12)) + ((Object) charSequenceFilter) + ((Object) spanned.subSequence(i13, spanned.length()));
                return "".equals(str) ? str : (numberPicker.f(str) > numberPicker.f26043p || str.length() > String.valueOf(numberPicker.f26043p).length()) ? "" : charSequenceFilter;
            }
            String strValueOf = String.valueOf(charSequence.subSequence(i10, i11));
            if (TextUtils.isEmpty(strValueOf)) {
                return "";
            }
            String str2 = String.valueOf(spanned.subSequence(0, i12)) + ((Object) strValueOf) + ((Object) spanned.subSequence(i13, spanned.length()));
            String lowerCase = String.valueOf(str2).toLowerCase();
            for (String str3 : numberPicker.f26039n) {
                if (str3.toLowerCase().startsWith(lowerCase)) {
                    int length = str2.length();
                    int length2 = str3.length();
                    i iVar = numberPicker.f26021d0;
                    if (iVar == null) {
                        numberPicker.f26021d0 = numberPicker.new i();
                    } else {
                        numberPicker.removeCallbacks(iVar);
                    }
                    i iVar2 = numberPicker.f26021d0;
                    iVar2.f26069a = length;
                    iVar2.b = length2;
                    numberPicker.post(iVar2);
                    return str3.subSequence(i12, str3.length());
                }
            }
            return "";
        }

        @Override // android.text.method.NumberKeyListener
        public final char[] getAcceptedChars() {
            return NumberPicker.f25993W0;
        }

        @Override // android.text.method.KeyListener
        public final int getInputType() {
            return 1;
        }
    }

    public interface f {
    }

    public interface g {
        void a(NumberPicker numberPicker, int i10, int i11);
    }

    public class h implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f26067a;
        public int b;

        public h() {
        }

        public final void a() {
            this.b = 0;
            this.f26067a = 0;
            NumberPicker numberPicker = NumberPicker.this;
            numberPicker.removeCallbacks(this);
            if (numberPicker.f26055v0) {
                numberPicker.f26055v0 = false;
                numberPicker.invalidate(0, numberPicker.f26054u0, numberPicker.getRight(), numberPicker.getBottom());
            }
            if (numberPicker.f26057w0) {
                numberPicker.f26057w0 = false;
                numberPicker.invalidate(0, 0, numberPicker.getRight(), numberPicker.f26052t0);
            }
        }

        /* JADX WARN: Type inference failed for: r5v10, types: [boolean, byte] */
        /* JADX WARN: Type inference failed for: r5v6, types: [boolean, byte] */
        @Override // java.lang.Runnable
        public final void run() {
            int i10 = this.b;
            NumberPicker numberPicker = NumberPicker.this;
            if (i10 == 1) {
                int i11 = this.f26067a;
                if (i11 == 1) {
                    numberPicker.f26055v0 = true;
                    numberPicker.invalidate(0, numberPicker.f26054u0, numberPicker.getRight(), numberPicker.getBottom());
                    return;
                } else {
                    if (i11 != 2) {
                        return;
                    }
                    numberPicker.f26057w0 = true;
                    numberPicker.invalidate(0, 0, numberPicker.getRight(), numberPicker.f26052t0);
                    return;
                }
            }
            if (i10 != 2) {
                return;
            }
            int i12 = this.f26067a;
            if (i12 == 1) {
                if (!numberPicker.f26055v0) {
                    numberPicker.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                }
                numberPicker.f26055v0 = (byte) (!numberPicker.f26055v0 ? 1 : 0);
                numberPicker.invalidate(0, numberPicker.f26054u0, numberPicker.getRight(), numberPicker.getBottom());
                return;
            }
            if (i12 != 2) {
                return;
            }
            if (!numberPicker.f26057w0) {
                numberPicker.postDelayed(this, ViewConfiguration.getPressedStateDuration());
            }
            numberPicker.f26057w0 = (byte) (!numberPicker.f26057w0 ? 1 : 0);
            numberPicker.invalidate(0, 0, numberPicker.getRight(), numberPicker.f26052t0);
        }
    }

    public class i implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f26069a;
        public int b;

        public i() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i10 = this.b;
            NumberPicker numberPicker = NumberPicker.this;
            if (i10 < numberPicker.e.length()) {
                numberPicker.e.setSelection(this.f26069a, this.b);
            }
        }
    }

    public static class j extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f26071a = new a();

        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final CopyOnWriteArraySet f26072a = new CopyOnWriteArraySet();
            public SoundPool b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f26073c;
            public long d;
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            SoundPool soundPool;
            super.handleMessage(message);
            int i10 = message.what;
            a aVar = f26071a;
            if (i10 == 0) {
                Context context = (Context) message.obj;
                int i11 = message.arg1;
                if (aVar.b == null) {
                    SoundPool soundPool2 = new SoundPool(1, 1, 0);
                    aVar.b = soundPool2;
                    aVar.f26073c = soundPool2.load(context, li.g.number_picker_value_change, 1);
                }
                aVar.f26072a.add(Integer.valueOf(i11));
                return;
            }
            if (i10 == 1) {
                aVar.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                SoundPool soundPool3 = aVar.b;
                if (soundPool3 == null || jCurrentTimeMillis - aVar.d <= 50) {
                    return;
                }
                soundPool3.play(aVar.f26073c, 1.0f, 1.0f, 0, 0, 1.0f);
                aVar.d = jCurrentTimeMillis;
                return;
            }
            if (i10 != 2) {
                return;
            }
            int i12 = message.arg1;
            CopyOnWriteArraySet copyOnWriteArraySet = aVar.f26072a;
            if (copyOnWriteArraySet.remove(Integer.valueOf(i12)) && copyOnWriteArraySet.isEmpty() && (soundPool = aVar.b) != null) {
                soundPool.release();
                aVar.b = null;
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NumberPicker(Context context, AttributeSet attributeSet) {
        int i10 = li.b.numberPickerStyle;
        super(context, attributeSet, i10);
        this.f26016a = f25991U0.incrementAndGet();
        this.b = 1;
        this.f26019c = 2;
        this.f26031j = 400;
        this.f26051t = 300L;
        this.f26053u = new SparseArray<>();
        this.f26056w = new int[3];
        this.f26014V = Integer.MIN_VALUE;
        this.f26046q0 = 0;
        this.f26061y0 = -1;
        this.f26003J0 = 0.8f;
        this.f26010Q0 = 1.0f;
        this.f26013T0 = true;
        float f10 = getResources().getDisplayMetrics().density;
        this.b = getResources().getDimensionPixelOffset(li.d.miuix_appcompat_number_picker_label_margin_left);
        this.f26019c = getResources().getDimensionPixelOffset(li.d.miuix_appcompat_number_picker_label_margin_top);
        Resources resources = getResources();
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, li.j.NumberPicker, i10, li.i.Widget_NumberPicker_DayNight);
        this.f26009P0 = typedArrayObtainStyledAttributes.getText(li.j.NumberPicker_android_text);
        this.f25997D0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(li.j.NumberPicker_textSizeHighlight, resources.getDimensionPixelOffset(li.d.miuix_appcompat_number_picker_text_size_highlight_normal));
        this.f25998E0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(li.j.NumberPicker_textSizeHint, resources.getDimensionPixelOffset(li.d.miuix_appcompat_number_picker_text_size_hint_normal));
        this.f26000G0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(li.j.NumberPicker_android_labelTextSize, resources.getDimensionPixelOffset(li.d.miuix_appcompat_number_picker_label_text_size));
        this.f26006M0 = typedArrayObtainStyledAttributes.getColor(li.j.NumberPicker_android_textColorHighlight, resources.getColor(li.c.miuix_appcompat_default_number_picker_highlight_color));
        this.f26007N0 = typedArrayObtainStyledAttributes.getColor(li.j.NumberPicker_android_textColorHint, resources.getColor(li.c.miuix_appcompat_default_number_picker_hint_color));
        this.f26008O0 = typedArrayObtainStyledAttributes.getColor(li.j.NumberPicker_labelTextColor, resources.getColor(li.c.miuix_appcompat_number_picker_label_color));
        this.f25994A0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(li.j.NumberPicker_labelPadding, resources.getDimensionPixelOffset(li.d.miuix_appcompat_number_picker_label_padding));
        typedArrayObtainStyledAttributes.recycle();
        this.f26001H0 = this.f26000G0;
        this.f26004K0 = this.f25997D0;
        this.f26005L0 = this.f25998E0;
        h();
        this.f26042o0 = true;
        this.f26044p0 = (int) TypedValue.applyDimension(1, 2.0f, getResources().getDisplayMetrics());
        this.f26023f = (int) (45.0f * f10);
        this.f26025g = -1;
        this.f26027h = (int) (f10 * 202.0f);
        this.f26029i = -1;
        this.f26031j = -1;
        this.f26033k = true;
        this.f26059x0 = new h();
        setWillNotDraw(false);
        ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(li.f.miuix_appcompat_number_picker_layout, (ViewGroup) this, true);
        EditText editText = (EditText) findViewById(li.e.number_picker_input);
        this.e = editText;
        editText.setOnFocusChangeListener(new ViewOnFocusChangeListenerC3167a(this));
        editText.setFilters(new InputFilter[]{new d()});
        editText.setRawInputType(2);
        editText.setImeOptions(6);
        editText.setVisibility(4);
        editText.setGravity(GravityCompat.START);
        editText.setScaleX(0.0f);
        editText.setSaveEnabled(false);
        editText.setPadding(this.f25994A0, editText.getPaddingTop(), this.f25994A0, editText.getPaddingRight());
        i();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f26034k0 = viewConfiguration.getScaledTouchSlop();
        this.f26036l0 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f26038m0 = viewConfiguration.getScaledMaximumFlingVelocity() / 8;
        this.f26035l = (int) editText.getTextSize();
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setTextSize(this.f25997D0);
        paint.setTypeface(editText.getTypeface());
        paint.setColor(editText.getTextColors().getColorForState(LinearLayout.ENABLED_STATE_SET, -1));
        this.f26058x = paint;
        Paint paint2 = new Paint();
        this.f26062z0 = paint2;
        paint2.setAntiAlias(true);
        this.f26062z0.setFakeBoldText(true);
        this.f26062z0.setColor(this.f26008O0);
        this.f26062z0.setTextSize(this.f26000G0);
        this.f26017a0 = new Scroller(getContext(), null, true);
        this.f26018b0 = new Scroller(getContext(), new DecelerateInterpolator(2.5f));
        s();
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }

    public static int e(float f10, int i10, boolean z4) {
        if (f10 >= 1.0f) {
            return i10;
        }
        return (((int) (z4 ? ((-f10) * Color.alpha(i10)) + Color.alpha(i10) : f10 * Color.alpha(i10))) << 24) | (i10 & ViewCompat.MEASURED_SIZE_MASK);
    }

    public static int m(int i10, int i11) {
        if (i11 == -1) {
            return i10;
        }
        int size = View.MeasureSpec.getSize(i10);
        int mode = View.MeasureSpec.getMode(i10);
        if (mode == Integer.MIN_VALUE) {
            return View.MeasureSpec.makeMeasureSpec(Math.min(size, i11), 1073741824);
        }
        if (mode == 0) {
            return View.MeasureSpec.makeMeasureSpec(i11, 1073741824);
        }
        if (mode == 1073741824) {
            return i10;
        }
        throw new IllegalArgumentException(C0644w3.i("Unknown measure mode: ", mode));
    }

    public final void a(boolean z4) {
        if (!this.f26042o0) {
            if (z4) {
                q(this.f26045q + 1, true);
                return;
            } else {
                q(this.f26045q - 1, true);
                return;
            }
        }
        this.e.setVisibility(4);
        Scroller scroller = this.f26017a0;
        if (!n(scroller)) {
            n(this.f26018b0);
        }
        this.f26020c0 = 0;
        if (z4) {
            scroller.startScroll(0, 0, 0, -this.f26060y, 300);
        } else {
            scroller.startScroll(0, 0, 0, this.f26060y, 300);
        }
        invalidate();
    }

    public final void b(int i10) {
        String strD;
        SparseArray<String> sparseArray = this.f26053u;
        if (sparseArray.get(i10) != null) {
            return;
        }
        int i11 = this.f26041o;
        if (i10 < i11 || i10 > this.f26043p) {
            strD = "";
        } else {
            String[] strArr = this.f26039n;
            strD = strArr != null ? strArr[i10 - i11] : d(i10);
        }
        sparseArray.put(i10, strD);
    }

    public final boolean c() {
        int i10 = this.f26014V - this.f26015W;
        if (i10 == 0) {
            return false;
        }
        this.f26020c0 = 0;
        int iAbs = Math.abs(i10);
        int i11 = this.f26060y;
        if (iAbs > i11 / 2) {
            if (i10 > 0) {
                i11 = -i11;
            }
            i10 += i11;
        }
        this.f26018b0.startScroll(0, 0, 0, i10, 800);
        invalidate();
        return true;
    }

    @Override // android.view.View
    public final void computeScroll() {
        Scroller scroller;
        Scroller scroller2 = this.f26017a0;
        if (scroller2.isFinished()) {
            scroller = this.f26018b0;
            if (scroller.isFinished()) {
                return;
            }
        } else {
            scroller = scroller2;
        }
        scroller.computeScrollOffset();
        int currY = scroller.getCurrY();
        if (this.f26020c0 == 0) {
            this.f26020c0 = scroller.getStartY();
        }
        scrollBy(0, currY - this.f26020c0);
        this.f26020c0 = currY;
        if (!scroller.isFinished()) {
            invalidate();
            return;
        }
        if (scroller == scroller2) {
            if (!c()) {
                s();
            }
            o(0);
        } else if (this.f26046q0 != 1) {
            s();
        }
    }

    public final String d(int i10) {
        c cVar = this.f26049s;
        return cVar != null ? C3064a.a(((e) cVar).f26066a, i10) : C3064a.a(-1, i10);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x004c, code lost:
    
        requestFocus();
        r5.f26061y0 = r0;
        p();
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x005a, code lost:
    
        if (r5.f26017a0.isFinished() == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x005c, code lost:
    
        if (r0 != 20) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x005e, code lost:
    
        r6 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0060, code lost:
    
        r6 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0061, code lost:
    
        a(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0064, code lost:
    
        return true;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 19 || keyCode == 20) {
            if (this.f26042o0) {
                int action = keyEvent.getAction();
                if (action != 0) {
                    if (action == 1 && this.f26061y0 == keyCode) {
                        this.f26061y0 = -1;
                        return true;
                    }
                } else if (!this.f26040n0) {
                }
            }
        } else if (keyCode == 23 || keyCode == 66) {
            p();
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        getParent().requestDisallowInterceptTouchEvent(true);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1 || actionMasked == 3) {
            p();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1 || actionMasked == 3) {
            p();
        }
        return super.dispatchTrackballEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        r();
    }

    public final int f(String str) {
        try {
            if (this.f26039n == null) {
                return Integer.parseInt(str);
            }
            for (int i10 = 0; i10 < this.f26039n.length; i10++) {
                str = str.toLowerCase();
                if (this.f26039n[i10].toLowerCase().startsWith(str)) {
                    return this.f26041o + i10;
                }
            }
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return this.f26041o;
        }
    }

    public final int g(int i10) {
        int i11 = this.f26043p;
        if (i10 > i11) {
            int i12 = this.f26041o;
            return (((i10 - i11) % (i11 - i12)) + i12) - 1;
        }
        int i13 = this.f26041o;
        return i10 < i13 ? (i11 - ((i13 - i10) % (i11 - i13))) + 1 : i10;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return NumberPicker.class.getName();
    }

    @Override // android.view.View
    public float getBottomFadingEdgeStrength() {
        return 0.9f;
    }

    public String getDisplayedMaxText() {
        String str = this.f25995B0;
        return str == null ? "" : str;
    }

    public float getDisplayedMaxTextWidth() {
        Paint paint = this.f26058x;
        float textSize = paint.getTextSize();
        paint.setTextSize(this.f26004K0);
        float fMeasureText = paint.measureText(getDisplayedMaxText());
        paint.setTextSize(textSize);
        return fMeasureText;
    }

    public String[] getDisplayedValues() {
        return this.f26039n;
    }

    public float getLabelWidth() {
        if (TextUtils.isEmpty(this.f26009P0) || l()) {
            return 0.0f;
        }
        return this.f26062z0.measureText(this.f26009P0.toString());
    }

    public int getMarginLabelLeft() {
        return this.b;
    }

    public int getMaxValue() {
        return this.f26043p;
    }

    public int getMinValue() {
        return this.f26041o;
    }

    public int getOriginTextSizeHighlight() {
        return this.f26004K0;
    }

    public int getOriginTextSizeHint() {
        return this.f26005L0;
    }

    public float getOriginalLabelWidth() {
        if (TextUtils.isEmpty(this.f26009P0) || l()) {
            return 0.0f;
        }
        float textSize = this.f26062z0.getTextSize();
        this.f26062z0.setTextSize(this.f26001H0);
        float fMeasureText = this.f26062z0.measureText(this.f26009P0.toString());
        this.f26062z0.setTextSize(textSize);
        return fMeasureText;
    }

    public int getTextSizeHighlight() {
        return this.f25997D0;
    }

    public int getTextSizeHint() {
        return this.f25998E0;
    }

    @Override // android.view.View
    public float getTopFadingEdgeStrength() {
        return 0.9f;
    }

    public int getValue() {
        return this.f26045q;
    }

    public boolean getWrapSelectorWheel() {
        return this.f26040n0;
    }

    public final void h() {
        Looper looper;
        if (this.d == null) {
            ArrayMap arrayMap = C3114a.f27260a;
            synchronized (C3114a.class) {
                try {
                    ArrayMap arrayMap2 = C3114a.f27260a;
                    C3114a.C0373a c0373a = (C3114a.C0373a) arrayMap2.get("NumberPicker_sound_play");
                    if (c0373a == null) {
                        c0373a = new C3114a.C0373a();
                        arrayMap2.put("NumberPicker_sound_play", c0373a);
                    } else {
                        c0373a.b++;
                    }
                    looper = c0373a.f27261a.getLooper();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            j jVar = new j(looper);
            this.d = jVar;
            Context applicationContext = getContext().getApplicationContext();
            Message messageObtainMessage = jVar.obtainMessage(0, this.f26016a, 0);
            messageObtainMessage.obj = applicationContext;
            jVar.sendMessage(messageObtainMessage);
        }
    }

    public final void i() {
        this.f26002I0 = getContext().getResources().getDimensionPixelSize(li.d.miuix_label_text_size_small);
        this.f25999F0 = getContext().getResources().getDimensionPixelSize(li.d.miuix_text_size_small);
    }

    public final void j() {
        k();
        int length = this.f26056w.length;
        int i10 = this.f26035l;
        float bottom = (getBottom() - getTop()) - (length * i10);
        if (bottom < 0.0f) {
            bottom = 0.0f;
        }
        int length2 = (int) ((bottom / r0.length) + 0.5f);
        this.f26037m = length2;
        this.f26060y = i10 + length2;
        EditText editText = this.e;
        int top = (editText.getTop() + editText.getBaseline()) - this.f26060y;
        this.f26014V = top;
        this.f26015W = top;
        s();
    }

    public final void k() {
        this.f26053u.clear();
        int value = getValue();
        int i10 = 0;
        while (true) {
            int[] iArr = this.f26056w;
            if (i10 >= iArr.length) {
                return;
            }
            int iG = (i10 - 1) + value;
            if (this.f26040n0) {
                iG = g(iG);
            }
            iArr[i10] = iG;
            b(iG);
            i10++;
        }
    }

    public final boolean l() {
        Class<?> cls;
        if (this.f26012S0 == null) {
            try {
                cls = Class.forName("android.os.SystemProperties");
            } catch (Exception e2) {
                Log.e("ReflectUtil", "Cant find class ".concat("android.os.SystemProperties"), e2);
                cls = null;
            }
            this.f26012S0 = (String) Ec.a.f(cls, "get", new Class[]{String.class, String.class}, Constants$Properties.RO_PRODUCT_MOD_DEVICE, "");
        }
        return this.f26012S0.endsWith("_global");
    }

    public final boolean n(Scroller scroller) {
        scroller.forceFinished(true);
        int finalY = scroller.getFinalY() - scroller.getCurrY();
        int i10 = this.f26014V - ((this.f26015W + finalY) % this.f26060y);
        if (i10 == 0) {
            return false;
        }
        int iAbs = Math.abs(i10);
        int i11 = this.f26060y;
        if (iAbs > i11 / 2) {
            i10 = i10 > 0 ? i10 - i11 : i10 + i11;
        }
        scrollBy(0, finalY + i10);
        return true;
    }

    public final void o(int i10) {
        if (this.f26046q0 == i10) {
            return;
        }
        if (i10 == 0) {
            String str = this.f26011R0;
            if (str != null) {
                EditText editText = this.e;
                if (!str.equals(editText.getText().toString())) {
                    editText.setText(this.f26011R0);
                }
            }
            this.f26011R0 = null;
            j jVar = this.d;
            if (jVar != null) {
                jVar.removeMessages(1);
            }
        }
        this.f26046q0 = i10;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        h();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        i();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j jVar = this.d;
        if (jVar != null) {
            jVar.sendMessage(jVar.obtainMessage(2, this.f26016a, 0));
            this.d = null;
        }
        p();
        ArrayMap arrayMap = C3114a.f27260a;
        synchronized (C3114a.class) {
            ArrayMap arrayMap2 = C3114a.f27260a;
            C3114a.C0373a c0373a = (C3114a.C0373a) arrayMap2.get("NumberPicker_sound_play");
            if (c0373a != null) {
                int i10 = c0373a.b - 1;
                c0373a.b = i10;
                if (i10 == 0) {
                    arrayMap2.remove("NumberPicker_sound_play");
                    c0373a.f27261a.quitSafely();
                }
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        float f10;
        float fMin;
        if (!this.f26042o0) {
            super.onDraw(canvas);
            return;
        }
        float right = (((getRight() - getLeft()) + getPaddingLeft()) - getPaddingRight()) / 2;
        float f11 = this.f26014V + this.f26060y;
        float f12 = this.f26015W;
        SparseArray<String> sparseArray = this.f26053u;
        for (int i10 : this.f26056w) {
            String str = sparseArray.get(i10);
            float fAbs = Math.abs(f11 - f12) / this.f26060y;
            int i11 = this.f25997D0;
            float f13 = i11;
            float f14 = this.f25999F0;
            Paint paint = this.f26058x;
            if (f13 > f14) {
                i11 = (int) f14;
            } else {
                float width = getWidth() / paint.measureText(str);
                if (width < 1.0f) {
                    i11 = (int) (this.f25997D0 * width);
                }
            }
            int i12 = this.f25998E0;
            float f15 = i11;
            int i13 = (int) (f15 * 0.85f);
            if (i12 > i13) {
                i12 = i13;
            }
            float f16 = fAbs >= 1.0f ? i12 : ((i12 - i11) * fAbs) + f15;
            paint.setTextSize(f16);
            paint.setColor(e(fAbs, this.f26007N0, false));
            float fE = X.e(f16, i12, 2.0f, f12);
            canvas.drawText(str, right, fE, paint);
            if (fAbs < 1.0f) {
                paint.setColor(e(fAbs, this.f26006M0, true));
                canvas.drawText(str, right, fE, paint);
            }
            f12 += this.f26060y;
        }
        if (TextUtils.isEmpty(this.f26009P0) || l()) {
            return;
        }
        float fMeasureText = this.f26062z0.measureText(this.f26009P0.toString());
        boolean zIsLayoutRtl = ViewUtils.isLayoutRtl(this);
        int i14 = this.b;
        if (zIsLayoutRtl) {
            f10 = 2.0f;
            fMin = Math.max(((right - (this.f25996C0 / 2.0f)) - i14) - fMeasureText, 0.0f);
        } else {
            f10 = 2.0f;
            fMin = Math.min((this.f25996C0 / 2.0f) + right + i14, getWidth() - fMeasureText);
        }
        canvas.drawText(this.f26009P0.toString(), fMin, (this.f26000G0 / f10) + (f11 - (this.f25997D0 / f10)) + this.f26019c, this.f26062z0);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (isEnabled()) {
            accessibilityNodeInfo.setScrollable(true);
            accessibilityNodeInfo.addAction(8192);
            accessibilityNodeInfo.addAction(4096);
            int i10 = Build.VERSION.SDK_INT;
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS);
            accessibilityNodeInfo.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(0, this.f26041o - 1, this.f26043p + 1, this.f26045q));
            StringBuilder sb2 = new StringBuilder();
            String[] strArr = this.f26039n;
            sb2.append(strArr == null ? d(this.f26045q) : strArr[this.f26045q - this.f26041o]);
            sb2.append(TextUtils.isEmpty(this.f26009P0) ? "" : this.f26009P0);
            accessibilityNodeInfo.setContentDescription(sb2.toString());
            if (i10 >= 30) {
                accessibilityNodeInfo.setStateDescription(getContext().getString(li.h.miuix_access_state_desc));
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.f26042o0 || !isEnabled() || motionEvent.getActionMasked() != 0) {
            return false;
        }
        p();
        this.e.setVisibility(4);
        float y10 = motionEvent.getY();
        this.f26026g0 = y10;
        this.f26030i0 = y10;
        this.f26028h0 = motionEvent.getEventTime();
        this.f26048r0 = false;
        this.f26050s0 = false;
        float f10 = this.f26026g0;
        float f11 = this.f26052t0;
        h hVar = this.f26059x0;
        if (f10 < f11) {
            if (this.f26046q0 == 0) {
                hVar.a();
                hVar.b = 1;
                hVar.f26067a = 2;
                NumberPicker.this.postDelayed(hVar, ViewConfiguration.getTapTimeout());
            }
        } else if (f10 > this.f26054u0 && this.f26046q0 == 0) {
            hVar.a();
            hVar.b = 1;
            hVar.f26067a = 1;
            NumberPicker.this.postDelayed(hVar, ViewConfiguration.getTapTimeout());
        }
        Scroller scroller = this.f26017a0;
        boolean zIsFinished = scroller.isFinished();
        Scroller scroller2 = this.f26018b0;
        if (!zIsFinished) {
            scroller.forceFinished(true);
            scroller2.forceFinished(true);
            o(0);
        } else if (scroller2.isFinished()) {
            float f12 = this.f26026g0;
            if (f12 < this.f26052t0) {
                long longPressTimeout = ViewConfiguration.getLongPressTimeout();
                Runnable runnable = this.f26022e0;
                if (runnable == null) {
                    this.f26022e0 = new b();
                } else {
                    removeCallbacks(runnable);
                }
                b bVar = this.f26022e0;
                bVar.f26064a = false;
                postDelayed(bVar, longPressTimeout);
            } else if (f12 > this.f26054u0) {
                long longPressTimeout2 = ViewConfiguration.getLongPressTimeout();
                Runnable runnable2 = this.f26022e0;
                if (runnable2 == null) {
                    this.f26022e0 = new b();
                } else {
                    removeCallbacks(runnable2);
                }
                b bVar2 = this.f26022e0;
                bVar2.f26064a = true;
                postDelayed(bVar2, longPressTimeout2);
            } else {
                this.f26050s0 = true;
                Runnable runnable3 = this.f26024f0;
                if (runnable3 == null) {
                    this.f26024f0 = new a();
                } else {
                    removeCallbacks(runnable3);
                }
                postDelayed(this.f26024f0, ViewConfiguration.getLongPressTimeout());
            }
        } else {
            scroller.forceFinished(true);
            scroller2.forceFinished(true);
        }
        return true;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i10, int i11, int i12, int i13) {
        if (!this.f26042o0) {
            super.onLayout(z4, i10, i11, i12, i13);
            return;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        EditText editText = this.e;
        int measuredWidth2 = editText.getMeasuredWidth();
        int measuredHeight2 = editText.getMeasuredHeight();
        int i14 = (measuredWidth - measuredWidth2) / 2;
        int i15 = (measuredHeight - measuredHeight2) / 2;
        editText.layout(i14, i15, measuredWidth2 + i14, measuredHeight2 + i15);
        if (z4) {
            j();
            setVerticalFadingEdgeEnabled(true);
            setFadingEdgeLength(((getBottom() - getTop()) - this.f26035l) / 2);
            int height = getHeight();
            int i16 = this.f26023f;
            int i17 = this.f26044p0;
            int i18 = ((height - i16) / 2) - i17;
            this.f26052t0 = i18;
            this.f26054u0 = K2.j.c(i17, 2, i18, i16);
        }
        float paddingLeft = ((getPaddingLeft() + (getRight() - getLeft())) - getPaddingRight()) / 2.0f;
        if (getLabelWidth() > 0.0f) {
            int i19 = this.f26001H0;
            this.f26000G0 = i19;
            this.f26062z0.setTextSize(i19);
            while (getLabelWidth() + (this.f25996C0 / 2.0f) + paddingLeft + this.b > getWidth()) {
                float f10 = this.f26000G0;
                if (f10 <= this.f26002I0) {
                    break;
                }
                int i20 = (int) (f10 * this.f26003J0);
                this.f26000G0 = i20;
                this.f26062z0.setTextSize(i20);
            }
        }
        Drawable background = getBackground();
        int i21 = this.f26031j + 20;
        if (this.f26013T0 && (background instanceof StateListDrawable)) {
            StateListDrawable stateListDrawable = (StateListDrawable) background;
            int stateCount = stateListDrawable.getStateCount();
            for (int i22 = 0; i22 < stateCount; i22++) {
                Drawable stateDrawable = stateListDrawable.getStateDrawable(i22);
                if (stateDrawable instanceof LayerDrawable) {
                    LayerDrawable layerDrawable = (LayerDrawable) stateDrawable;
                    int numberOfLayers = layerDrawable.getNumberOfLayers();
                    for (int i23 = 0; i23 < numberOfLayers; i23++) {
                        Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(layerDrawable.getId(i23));
                        if (drawableFindDrawableByLayerId instanceof GradientDrawable) {
                            ((GradientDrawable) drawableFindDrawableByLayerId).setSize(getWidth() > i21 ? i21 : getWidth(), getHeight());
                        }
                    }
                }
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        if (!this.f26042o0) {
            super.onMeasure(i10, i11);
            return;
        }
        super.onMeasure(m(i10, this.f26031j), m(i11, this.f26027h));
        int measuredWidth = getMeasuredWidth();
        int i12 = this.f26029i;
        if (i12 != -1) {
            measuredWidth = View.resolveSizeAndState(Math.max(i12, measuredWidth), i10, 0);
        }
        int measuredHeight = getMeasuredHeight();
        int i13 = this.f26025g;
        if (i13 != -1) {
            measuredHeight = View.resolveSizeAndState(Math.max(i13, measuredHeight), i11, 0);
        }
        setMeasuredDimension(measuredWidth, measuredHeight);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0060  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled() || !this.f26042o0) {
            return false;
        }
        if (this.f26032j0 == null) {
            this.f26032j0 = VelocityTracker.obtain();
        }
        this.f26032j0.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int i10 = this.f26034k0;
        if (actionMasked == 1) {
            a aVar = this.f26024f0;
            if (aVar != null) {
                removeCallbacks(aVar);
            }
            b bVar = this.f26022e0;
            if (bVar != null) {
                removeCallbacks(bVar);
            }
            h hVar = this.f26059x0;
            hVar.a();
            VelocityTracker velocityTracker = this.f26032j0;
            int i11 = this.f26038m0;
            velocityTracker.computeCurrentVelocity(1000, i11);
            int yVelocity = (int) velocityTracker.getYVelocity();
            if (Math.abs(yVelocity) >= Math.abs(i11)) {
                yVelocity = (int) (yVelocity * this.f26010Q0);
            }
            int i12 = yVelocity;
            if (Math.abs(i12) > this.f26036l0) {
                this.f26020c0 = 0;
                Scroller scroller = this.f26017a0;
                if (i12 > 0) {
                    scroller.fling(0, 0, 0, i12, 0, 0, 0, Integer.MAX_VALUE);
                } else {
                    scroller.fling(0, Integer.MAX_VALUE, 0, i12, 0, 0, 0, Integer.MAX_VALUE);
                }
                invalidate();
                o(2);
            } else {
                int y10 = (int) motionEvent.getY();
                int iAbs = (int) Math.abs(y10 - this.f26026g0);
                long eventTime = motionEvent.getEventTime() - this.f26028h0;
                if (iAbs > i10 || eventTime >= ViewConfiguration.getLongPressTimeout()) {
                    c();
                } else if (this.f26050s0) {
                    this.f26050s0 = false;
                } else {
                    int i13 = (y10 / this.f26060y) - 1;
                    NumberPicker numberPicker = NumberPicker.this;
                    if (i13 > 0) {
                        a(true);
                        hVar.a();
                        hVar.b = 2;
                        hVar.f26067a = 1;
                        numberPicker.post(hVar);
                    } else if (i13 < 0) {
                        a(false);
                        hVar.a();
                        hVar.b = 2;
                        hVar.f26067a = 2;
                        numberPicker.post(hVar);
                    } else {
                        c();
                    }
                }
                o(0);
            }
            this.f26032j0.recycle();
            this.f26032j0 = null;
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
            }
        } else if (!this.f26048r0) {
            float y11 = motionEvent.getY();
            if (this.f26046q0 == 1) {
                scrollBy(0, (int) (y11 - this.f26030i0));
                invalidate();
            } else if (((int) Math.abs(y11 - this.f26026g0)) > i10) {
                p();
                o(1);
            }
            this.f26030i0 = y11;
        }
        return true;
    }

    public final void p() {
        b bVar = this.f26022e0;
        if (bVar != null) {
            removeCallbacks(bVar);
        }
        i iVar = this.f26021d0;
        if (iVar != null) {
            removeCallbacks(iVar);
        }
        a aVar = this.f26024f0;
        if (aVar != null) {
            removeCallbacks(aVar);
        }
        this.f26059x0.a();
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i10, Bundle bundle) {
        if (super.performAccessibilityAction(i10, bundle)) {
            return true;
        }
        if (!isEnabled()) {
            return false;
        }
        if (i10 != 4096 && i10 != 8192) {
            return false;
        }
        a(i10 == 4096);
        return true;
    }

    public final void q(int i10, boolean z4) {
        int iG = this.f26040n0 ? g(i10) : Math.min(Math.max(i10, this.f26041o), this.f26043p);
        int i11 = this.f26045q;
        if (i11 == iG) {
            return;
        }
        this.f26045q = iG;
        s();
        if (z4) {
            sendAccessibilityEvent(4);
            j jVar = this.d;
            if (jVar != null) {
                jVar.sendMessage(jVar.obtainMessage(1));
            }
            HapticCompat.d(miuix.view.g.f26599C, this, miuix.view.g.f26610k);
            g gVar = this.f26047r;
            if (gVar != null) {
                gVar.a(this, i11, this.f26045q);
            }
        }
        k();
        invalidate();
    }

    public final void r() {
        String str;
        float f10;
        if (this.f26033k) {
            Paint paint = this.f26058x;
            paint.setTextSize(this.f25997D0);
            String[] strArr = this.f26039n;
            int i10 = 0;
            if (strArr == null) {
                float f11 = 0.0f;
                int i11 = 0;
                while (i10 < 9) {
                    float fMeasureText = paint.measureText(String.valueOf(i10));
                    if (fMeasureText > f11) {
                        i11 = i10;
                        f11 = fMeasureText;
                    }
                    i10++;
                }
                int length = d(this.f26043p).length();
                f10 = (int) (length * f11);
                char[] cArr = new char[length];
                Arrays.fill(cArr, (char) (i11 + 48));
                str = new String(cArr);
            } else {
                int length2 = strArr.length;
                String str2 = null;
                float f12 = -1.0f;
                while (i10 < length2) {
                    String str3 = this.f26039n[i10];
                    float fMeasureText2 = paint.measureText(str3);
                    if (fMeasureText2 > f12) {
                        str2 = str3;
                        f12 = fMeasureText2;
                    }
                    i10++;
                }
                str = str2;
                f10 = f12;
            }
            this.f25996C0 = f10;
            this.f25995B0 = str;
            EditText editText = this.e;
            float paddingRight = f10 + editText.getPaddingRight() + editText.getPaddingLeft() + getPaddingLeft() + getPaddingRight();
            if (this.f26031j != paddingRight) {
                int i12 = this.f26029i;
                if (paddingRight > i12) {
                    this.f26031j = (int) paddingRight;
                } else {
                    this.f26031j = i12;
                }
            }
        }
    }

    public final void s() {
        String displayedMaxText = getDisplayedMaxText();
        if (TextUtils.isEmpty(displayedMaxText)) {
            return;
        }
        if (this.f26046q0 != 0) {
            this.f26011R0 = displayedMaxText;
            return;
        }
        EditText editText = this.e;
        if (displayedMaxText.equals(editText.getText().toString())) {
            return;
        }
        editText.setText(displayedMaxText);
    }

    @Override // android.view.View
    public final void scrollBy(int i10, int i11) {
        boolean z4 = this.f26040n0;
        int[] iArr = this.f26056w;
        if (!z4 && i11 > 0 && iArr[1] <= this.f26041o) {
            this.f26015W = this.f26014V;
            return;
        }
        if (!z4 && i11 < 0 && iArr[1] >= this.f26043p) {
            this.f26015W = this.f26014V;
            return;
        }
        this.f26015W += i11;
        while (i11 > 0) {
            int i12 = this.f26015W;
            if (i12 - this.f26014V <= this.f26037m) {
                break;
            }
            this.f26015W = i12 - this.f26060y;
            if (iArr.length - 1 >= 0) {
                System.arraycopy(iArr, 0, iArr, 1, iArr.length - 1);
            }
            int i13 = iArr[1] - 1;
            if (this.f26040n0 && i13 < this.f26041o) {
                i13 = this.f26043p;
            }
            iArr[0] = i13;
            b(i13);
            q(iArr[1], true);
            if (!this.f26040n0 && iArr[1] <= this.f26041o) {
                this.f26015W = this.f26014V;
            }
        }
        while (i11 < 0) {
            int i14 = this.f26015W;
            if (i14 - this.f26014V >= (-this.f26037m)) {
                return;
            }
            this.f26015W = i14 + this.f26060y;
            if (iArr.length - 1 >= 0) {
                System.arraycopy(iArr, 1, iArr, 0, iArr.length - 1);
            }
            int i15 = iArr[iArr.length - 2] + 1;
            if (this.f26040n0 && i15 > this.f26043p) {
                i15 = this.f26041o;
            }
            iArr[iArr.length - 1] = i15;
            b(i15);
            q(iArr[1], true);
            if (!this.f26040n0 && iArr[1] >= this.f26043p) {
                this.f26015W = this.f26014V;
            }
        }
    }

    public void setDisplayedValues(String[] strArr) {
        if (this.f26039n == strArr) {
            return;
        }
        this.f26039n = strArr;
        EditText editText = this.e;
        if (strArr != null) {
            editText.setRawInputType(524289);
        } else {
            editText.setRawInputType(2);
        }
        s();
        k();
        r();
    }

    public void setFormatter(c cVar) {
        if (cVar == this.f26049s) {
            return;
        }
        this.f26049s = cVar;
        k();
        s();
    }

    public void setLabel(String str) {
        CharSequence charSequence = this.f26009P0;
        if ((charSequence != null || str == null) && (charSequence == null || charSequence.equals(str))) {
            return;
        }
        this.f26009P0 = str;
        invalidate();
    }

    public void setLabelTextSizeThreshold(float f10) {
        this.f26002I0 = Math.max(f10, 0.0f);
    }

    public void setLabelTextSizeTrimFactor(float f10) {
        if (f10 <= 0.0f || f10 >= 1.0f) {
            return;
        }
        this.f26003J0 = f10;
    }

    public void setMaxFlingSpeedFactor(float f10) {
        if (f10 >= 0.0f) {
            this.f26010Q0 = f10;
        }
    }

    public void setMaxValue(int i10) {
        if (this.f26043p == i10) {
            return;
        }
        if (i10 < 0) {
            throw new IllegalArgumentException("maxValue must be >= 0");
        }
        this.f26043p = i10;
        if (i10 < this.f26045q) {
            this.f26045q = i10;
        }
        setWrapSelectorWheel(i10 - this.f26041o > this.f26056w.length);
        k();
        s();
        r();
        invalidate();
    }

    public void setMeasureBackgroundEnabled(boolean z4) {
        this.f26013T0 = z4;
    }

    public void setMinValue(int i10) {
        if (this.f26041o == i10) {
            return;
        }
        if (i10 < 0) {
            throw new IllegalArgumentException("minValue must be >= 0");
        }
        this.f26041o = i10;
        if (i10 > this.f26045q) {
            this.f26045q = i10;
        }
        setWrapSelectorWheel(this.f26043p - i10 > this.f26056w.length);
        k();
        s();
        r();
        invalidate();
    }

    public void setOnLongPressUpdateInterval(long j10) {
        this.f26051t = j10;
    }

    public void setOnScrollListener(f fVar) {
    }

    public void setOnValueChangedListener(g gVar) {
        this.f26047r = gVar;
    }

    public void setTextSizeHighlight(int i10) {
        this.f25997D0 = i10;
        Paint paint = this.f26058x;
        paint.setTextSize(i10);
        this.f25996C0 = paint.measureText(this.f25995B0);
        j();
        invalidate();
    }

    public void setTextSizeHint(int i10) {
        this.f25998E0 = i10;
        invalidate();
    }

    public void setTextSizeTrimFactor(float f10) {
    }

    public void setValue(int i10) {
        q(i10, false);
    }

    public void setWrapSelectorWheel(boolean z4) {
        boolean z7 = this.f26043p - this.f26041o >= this.f26056w.length;
        if ((!z4 || z7) && z4 != this.f26040n0) {
            this.f26040n0 = z4;
        }
        k();
        invalidate();
    }

    public static class e implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26066a = -1;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public e() {
        }

        public e(int i10) {
        }
    }
}
