package wh;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import yh.d;

/* JADX INFO: renamed from: wh.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3608b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f29956a;
    public LinearLayout b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d f29957c;
    public d d;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f29958f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f29959g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public a f29960h;

    /* JADX INFO: renamed from: wh.b$a */
    public class a implements View.OnTouchListener {
        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            return !view.isClickable();
        }
    }

    public final void a(CharSequence charSequence) {
        this.d.setText(charSequence);
        this.d.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
    }

    public final void b(CharSequence charSequence) {
        this.f29957c.setText(charSequence);
        this.b.setEnabled(!TextUtils.isEmpty(charSequence));
    }

    public final void c(int i10) {
        if (this.e || i10 != 0) {
            this.b.setVisibility(i10);
        } else {
            this.b.setVisibility(4);
        }
    }
}
