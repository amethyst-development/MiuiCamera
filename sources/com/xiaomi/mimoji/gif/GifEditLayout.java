package com.xiaomi.mimoji.gif;

import A.S;
import A.W;
import Tc.t;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextPaint;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.android.camera.ActivityBase;
import com.android.camera.R;
import com.android.camera.log.Log;
import g6.C2634a;
import gd.C2645d;
import gd.e;
import java.io.File;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class GifEditLayout extends FrameLayout implements View.OnClickListener, View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ImageView f19472a;
    public FrameLayout b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Typeface f19473c;
    public a d;
    public LimitInputEditText e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public AdaptiveEditText f19474f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public InputMethodManager f19475g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Rect f19476h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f19477i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public StringBuilder f19478j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f19479k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f19480l;

    public class a implements TextWatcher {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f19481a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f19482c;
        public int d;
        public int e;

        public a() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            int i10;
            GifEditLayout gifEditLayout = GifEditLayout.this;
            int lineCount = gifEditLayout.e.getLineCount();
            String string = gifEditLayout.e.getText().toString();
            int i11 = 8;
            if (lineCount > 8 || (lineCount > 1 && "\n".equals(string))) {
                gifEditLayout.e.setText(S.i(string, 1, 0));
                LimitInputEditText limitInputEditText = gifEditLayout.e;
                limitInputEditText.setSelection(limitInputEditText.getText().length());
                return;
            }
            if (editable == null) {
                gifEditLayout.f19474f.setText("");
                return;
            }
            if (!gifEditLayout.f19479k) {
                if (editable.toString().equals(gifEditLayout.f19477i)) {
                    return;
                }
                gifEditLayout.e.setText(gifEditLayout.f19477i);
                return;
            }
            if (editable.length() > 0) {
                TextPaint paint = gifEditLayout.f19474f.getPaint();
                paint.setStrokeWidth(12.0f);
                paint.setStyle(Paint.Style.STROKE);
            } else {
                TextPaint paint2 = gifEditLayout.f19474f.getPaint();
                paint2.setStrokeWidth(3.0f);
                paint2.setStyle(Paint.Style.STROKE);
            }
            try {
                StringBuilder sb2 = gifEditLayout.f19478j;
                sb2.delete(0, sb2.length());
                this.e = 0;
                int i12 = 0;
                boolean z4 = false;
                int i13 = 0;
                while (true) {
                    if (i12 >= editable.length()) {
                        break;
                    }
                    char cCharAt = editable.charAt(i12);
                    if (cCharAt != '\n') {
                        int i14 = this.e + (((cCharAt < 'a' || cCharAt > 'z') && (cCharAt < 'A' || cCharAt > 'Z') && (cCharAt < '0' || cCharAt > '9')) ? 2 : 1);
                        this.e = i14;
                        if (i14 > 32) {
                            this.e = 32;
                            break;
                        }
                        gifEditLayout.f19478j.append(cCharAt);
                        if (!z4 && this.e >= 16 && i12 != editable.length() - 1) {
                            gifEditLayout.f19478j.append('\n');
                            z4 = true;
                            i13 = i12;
                        }
                    }
                    i12++;
                }
                if (editable.length() == 0) {
                    gifEditLayout.f19480l = true;
                    gifEditLayout.b.setBackgroundResource(R.drawable.shape_gif_edit_words);
                }
                ImageView imageView = gifEditLayout.f19472a;
                if (editable.length() != 0 && gifEditLayout.f19480l) {
                    i11 = 0;
                }
                imageView.setVisibility(i11);
                String string2 = gifEditLayout.f19478j.toString();
                if (this.e != 0 && !string2.equals(gifEditLayout.f19474f.getText().toString())) {
                    gifEditLayout.f19474f.setText(string2);
                    gifEditLayout.e.setText(string2);
                    if (gifEditLayout.f19478j.indexOf(String.valueOf('\n')) != -1 && this.f19481a <= i13 && (i10 = this.f19482c) != 0 && this.b != i10) {
                        this.d++;
                    }
                    int iMin = Math.min(this.d, string2.length());
                    this.d = iMin;
                    gifEditLayout.e.setSelection(iMin);
                    return;
                }
                if (this.f19481a == i13 + 1 && this.f19482c == 0 && this.b == 1) {
                    gifEditLayout.f19478j.deleteCharAt(i13);
                    String string3 = gifEditLayout.f19478j.toString();
                    gifEditLayout.f19474f.setText(string3);
                    gifEditLayout.e.setText(string3);
                    gifEditLayout.e.setSelection(i13);
                } else if (this.e == 32 && !string2.equals(string)) {
                    gifEditLayout.e.setText(string2);
                    gifEditLayout.e.setSelection(string2.length());
                }
                if (this.e == 0) {
                    gifEditLayout.f19474f.setText("");
                }
            } catch (Exception e) {
                Log.w("MIMOJI_GifEditLayout", e);
            }
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            GifEditLayout gifEditLayout = GifEditLayout.this;
            if (gifEditLayout.f19479k) {
                gifEditLayout.f19477i = charSequence == null ? "" : charSequence.toString();
            }
            if (i12 != i11) {
                if (i12 == 0) {
                    this.d = (i10 - i11) + 1;
                } else if (i10 == 0 && this.e == 32) {
                    this.d--;
                } else {
                    this.d = i10 + i12;
                }
            }
            this.f19481a = i10;
            this.b = i11;
            this.f19482c = i12;
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            Log.e("MIMOJI_GifEditLayout", ((Object) charSequence) + "", new Object[0]);
        }
    }

    public GifEditLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f19476h = new Rect();
        this.f19477i = "";
        b();
        b();
    }

    public final void a(boolean z4) {
        if (c()) {
            this.f19475g.hideSoftInputFromWindow(this.e.getWindowToken(), 0);
        }
        if (z4) {
            return;
        }
        if (this.e.getText() == null || this.e.getText().length() == 0) {
            this.e.clearFocus();
            return;
        }
        this.f19480l = false;
        this.f19472a.setVisibility(8);
        this.b.setBackgroundResource(R.color.transparent);
        this.e.clearFocus();
    }

    public final void b() {
        Typeface typeface;
        if (getChildCount() > 0) {
            removeAllViews();
        }
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.eaz, (ViewGroup) this, true);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.image_delete_gif_txt);
        this.f19472a = imageView;
        imageView.setOnClickListener(this);
        this.b = (FrameLayout) viewInflate.findViewById(R.id.fl_border);
        this.e = (LimitInputEditText) viewInflate.findViewById(R.id.edit_gif_words);
        this.f19474f = (AdaptiveEditText) viewInflate.findViewById(R.id.edit_gif_fake_words);
        this.f19475g = (InputMethodManager) getContext().getSystemService("input_method");
        String strH = W.h(new StringBuilder(), t.d, "fonts/FZMiaoWuJW.ttf");
        HashMap<String, Typeface> map = C2634a.f22219a;
        synchronized (C2634a.class) {
            try {
                HashMap<String, Typeface> map2 = C2634a.f22219a;
                if (!map2.containsKey(strH)) {
                    map2.put(strH, Typeface.createFromFile(new File(strH)));
                }
                typeface = map2.get(strH);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f19473c = typeface;
        setIsAllowInput(true);
        this.e.setBackgroundColor(getResources().getColor(R.color.transparent, null));
        this.e.setTypeface(this.f19473c);
        this.e.setVerticalScrollBarEnabled(false);
        this.e.setVerticalFadingEdgeEnabled(false);
        this.e.setHintTextColor(getResources().getColor(R.color.white_alpha_60, null));
        this.e.setTextSize(35.0f);
        this.e.setMaxLines(8);
        if (this.d == null) {
            this.d = new a();
        }
        this.e.addTextChangedListener(this.d);
        this.e.setOnTouchListener(this);
        this.e.setOnEditorActionListener(new C2645d());
        this.e.setFilters(new InputFilter[]{new e()});
        this.f19474f.setBackgroundColor(getResources().getColor(R.color.transparent, null));
        this.f19474f.setMaxLines(8);
        this.f19474f.setTypeface(this.f19473c);
        this.f19474f.setClickable(false);
        TextPaint paint = this.f19474f.getPaint();
        paint.setStrokeWidth(3.0f);
        paint.setStyle(Paint.Style.STROKE);
        this.f19474f.setTextColor(Color.parseColor("#1F1F1F"));
        this.f19474f.setTextSize(35.0f);
        this.f19480l = true;
        StringBuilder sb2 = this.f19478j;
        if (sb2 == null) {
            this.f19478j = new StringBuilder();
        } else {
            sb2.delete(0, sb2.length());
        }
        this.e.setText("");
        this.f19474f.setText("");
    }

    public final boolean c() {
        int height = ((ActivityBase) getContext()).getWindow().getDecorView().getHeight();
        View decorView = ((ActivityBase) getContext()).getWindow().getDecorView();
        Rect rect = this.f19476h;
        decorView.getWindowVisibleDisplayFrame(rect);
        return (height * 2) / 3 > rect.bottom;
    }

    public String getResult() {
        return this.f19474f.getText().toString();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view.getId() == R.id.image_delete_gif_txt) {
            this.e.setText("");
            this.f19474f.setText("");
        }
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (!this.f19479k) {
            return true;
        }
        if (motionEvent.getAction() != 0 || view.getId() != R.id.edit_gif_words) {
            return false;
        }
        if (!this.f19480l) {
            this.f19480l = true;
            this.b.setBackgroundResource(R.drawable.shape_gif_edit_words);
            this.f19472a.setVisibility(this.e.length() <= 0 ? 8 : 0);
            return true;
        }
        if (!c()) {
            this.f19475g.showSoftInput(this.e, 2);
            this.f19475g.toggleSoftInput(2, 1);
            this.e.requestFocus();
            LimitInputEditText limitInputEditText = this.e;
            limitInputEditText.setSelection(limitInputEditText.length());
        }
        return false;
    }

    public void setIsAllowInput(boolean z4) {
        this.f19479k = z4;
        if (z4) {
            return;
        }
        this.e.clearFocus();
    }
}
