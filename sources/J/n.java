package J;

import android.graphics.Rect;
import android.util.Size;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.xiaomi.onetrack.util.ab;

/* JADX INFO: loaded from: classes.dex */
public abstract class n implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f3848a;
    public final ViewGroup b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Rect f3849c;
    public Rect d = new Rect();
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3850f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3851g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3852h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public StringBuilder f3853i;

    public n(ViewGroup viewGroup, View.OnTouchListener onTouchListener) {
        View viewFindViewById = viewGroup.findViewById(d());
        this.f3848a = viewFindViewById;
        if (viewFindViewById == null) {
            this.f3848a = ((ViewStub) viewGroup.findViewById(getId())).inflate();
        }
        this.f3848a.setOnTouchListener(onTouchListener);
        this.b = (ViewGroup) this.f3848a.findViewById(R.id.rotate_layout);
        this.f3853i = new StringBuilder();
    }

    public static int j(TextView textView, float f10, float f11) {
        if (f10 <= f11) {
            return 1;
        }
        float fMeasureText = textView.getPaint().measureText("中");
        if (f10 % fMeasureText != 0.0f || f11 % fMeasureText != 0.0f) {
            f10 += fMeasureText;
        }
        return (int) ((f10 / f11) + 1.0f);
    }

    @Override // J.e
    @JacocoForceIgnore
    public FrameLayout.LayoutParams b(float f10, int i10, H.m mVar, Rect rect) {
        return (FrameLayout.LayoutParams) this.f3848a.getLayoutParams();
    }

    @Override // J.e
    public void c(float f10, int i10, H.m mVar, Rect rect) {
        View view = this.f3848a;
        ViewGroup viewGroup = this.b;
        if (viewGroup == null) {
            view.setRotation(i10);
            return;
        }
        Rect rect2 = this.f3849c;
        if (rect2 == null) {
            this.f3849c = new Rect(viewGroup.getLeft(), viewGroup.getTop(), viewGroup.getRight(), viewGroup.getBottom());
            LogU.i("TextItemLayout", "setRotation: init rotate layout location = " + this.f3849c);
        } else {
            rect2.right += this.f3851g;
            rect2.bottom += this.f3852h;
        }
        Rect rect3 = this.f3849c;
        int i11 = rect3.left;
        int i12 = rect3.top;
        int iHeight = rect3.height() + i11;
        Rect rect4 = this.f3849c;
        Rect rect5 = new Rect(i11, i12, iHeight, rect4.width() + rect4.top);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) viewGroup.getLayoutParams();
        if (i10 == 90 || i10 == 270) {
            Rect rect6 = new Rect();
            rect6.left = Math.round(((rect5.left + rect5.right) - rect5.height()) / 2.0f);
            rect6.top = Math.round(((rect5.top + rect5.bottom) - rect5.width()) / 2.0f);
            rect6.right = Math.round((rect5.height() + (rect5.left + rect5.right)) / 2.0f);
            rect6.bottom = Math.round((rect5.width() + (rect5.top + rect5.bottom)) / 2.0f);
            rect5.set(rect6);
            layoutParams2.setMarginStart(rect5.left);
            layoutParams2.topMargin = rect5.top;
            layoutParams2.width = rect5.width();
            layoutParams2.height = rect5.height();
            layoutParams.width = rect5.height();
            layoutParams.height = rect5.width();
        } else {
            layoutParams2.setMarginStart(this.f3849c.left);
            Rect rect7 = this.f3849c;
            layoutParams2.topMargin = rect7.top;
            layoutParams2.width = rect7.width();
            layoutParams2.height = this.f3849c.height();
            layoutParams.width = this.f3849c.width();
            layoutParams.height = this.f3849c.height();
        }
        viewGroup.setLayoutParams(layoutParams2);
        view.setLayoutParams(layoutParams);
        l(layoutParams.gravity, rect, new Size(layoutParams.width, layoutParams.height));
        viewGroup.setRotation(i10);
    }

    @Override // J.e
    public void e(H.m mVar, float f10, int i10, boolean z4) {
        mVar.b(this.f3848a, f10, this.d.width(), this.d.height(), 0);
    }

    @Override // J.e
    public void f(H.m mVar) {
        this.f3848a.setContentDescription(this.f3853i);
        this.f3853i.setLength(0);
    }

    @Override // J.e
    public View g() {
        return null;
    }

    @Override // J.e
    public final View getLayout() {
        return this.f3848a;
    }

    @Override // J.e
    public final int[] h(float f10) {
        Rect rect = this.d;
        return new int[]{(int) (rect.left * f10), (int) (rect.top * f10), (int) (rect.right * f10), (int) (rect.bottom * f10)};
    }

    @Override // J.e
    @JacocoForceIgnore
    public boolean i() {
        return true;
    }

    public final void k(TextView textView, String str) {
        if (str == null) {
            Log.w("TextItemLayout", "warning text is null please check", new Object[0]);
            return;
        }
        textView.setText(str);
        StringBuilder sb2 = this.f3853i;
        sb2.append(str);
        sb2.append(ab.b);
        this.f3853i = sb2;
    }

    public void l(int i10, Rect rect, Size size) {
        if (rect == null) {
            return;
        }
        this.d.setEmpty();
        if ((8388615 & i10) == 8388613) {
            this.d.left = rect.width() - size.getWidth();
        } else if ((i10 & 7) == 1) {
            this.d.left = Math.round((rect.width() - size.getWidth()) / 2.0f);
        }
        int i11 = i10 & 112;
        if (i11 == 80) {
            this.d.top = rect.height() - size.getHeight();
        } else if (i11 == 16) {
            this.d.top = Math.round((rect.height() - size.getHeight()) / 2.0f);
        }
        Rect rect2 = this.d;
        rect2.right = size.getWidth() + rect2.left;
        Rect rect3 = this.d;
        rect3.bottom = size.getHeight() + rect3.top;
    }
}
