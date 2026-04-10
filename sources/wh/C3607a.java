package wh;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import yh.c;
import yh.d;

/* JADX INFO: renamed from: wh.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3607a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f29947a;
    public LinearLayout b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c f29948c;
    public d d;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f29949f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f29950g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f29951h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f29952i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f29953j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f29954k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ViewOnTouchListenerC0441a f29955l;

    /* JADX INFO: renamed from: wh.a$a, reason: collision with other inner class name */
    public class ViewOnTouchListenerC0441a implements View.OnTouchListener {
        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            return !view.isClickable();
        }
    }

    public final float a() {
        float f10 = this.f29949f;
        Resources resources = this.f29947a.getResources();
        int measuredHeight = ((this.b.getMeasuredHeight() - this.f29948c.getMeasuredHeight()) - this.d.getPaddingTop()) - this.d.getPaddingBottom();
        if (measuredHeight <= 0) {
            return f10;
        }
        TextPaint textPaint = new TextPaint(this.d.getPaint());
        textPaint.setTextSize(f10);
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        int iCeil = (int) Math.ceil(fontMetrics.descent - fontMetrics.ascent);
        float f11 = f10 / 2.0f;
        float f12 = resources.getDisplayMetrics().scaledDensity;
        while (iCeil > measuredHeight && f10 >= f11) {
            f10 -= f12;
            textPaint.setTextSize(f10);
            Paint.FontMetrics fontMetrics2 = textPaint.getFontMetrics();
            iCeil = (int) Math.ceil(fontMetrics2.descent - fontMetrics2.ascent);
        }
        return f10;
    }

    public final void b(CharSequence charSequence) {
        this.d.setText(charSequence);
        int i10 = TextUtils.isEmpty(charSequence) ? 8 : 0;
        this.d.setVisibility(i10);
        boolean z4 = i10 == 0;
        c cVar = this.f29948c;
        if (cVar == null || !this.f29953j) {
            return;
        }
        if (z4 && cVar.getMaxLines() > 1) {
            this.f29948c.setSingleLine(true);
            this.f29948c.setMaxLines(1);
        } else {
            if (z4 || this.f29948c.getMaxLines() != 1) {
                return;
            }
            this.f29948c.setSingleLine(false);
            this.f29948c.setMaxLines(this.f29954k);
        }
    }

    public final void c(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.f29948c.getText())) {
            return;
        }
        this.f29948c.setText(charSequence);
        this.b.setEnabled(!TextUtils.isEmpty(charSequence));
        this.f29950g = true;
    }
}
