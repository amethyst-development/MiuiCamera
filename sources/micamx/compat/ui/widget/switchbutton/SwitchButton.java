package micamx.compat.ui.widget.switchbutton;

import Bg.h;
import We.s;
import Xe.m;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewGroupKt;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.xiaomi.onetrack.b.e;
import hh.C2722b;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import micamx.compat.ui.widget.switchbutton.SwitchButton;
import rf.C3247e;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\b\u0017\u0018\u00002\u00020\u0001:\u0001aJ\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0016\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u001e\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010$\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010\nR$\u0010,\u001a\u0004\u0018\u00010%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R$\u00104\u001a\u0004\u0018\u00010-8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\"\u00108\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010 \u001a\u0004\b6\u0010\"\"\u0004\b7\u0010\nR\"\u0010<\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010 \u001a\u0004\b:\u0010\"\"\u0004\b;\u0010\nR\"\u0010@\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010 \u001a\u0004\b>\u0010\"\"\u0004\b?\u0010\nR\"\u0010D\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010 \u001a\u0004\bB\u0010\"\"\u0004\bC\u0010\nR\"\u0010H\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010\u0011\u001a\u0004\bF\u0010\u0013\"\u0004\bG\u0010\u0015R\"\u0010L\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010\u0011\u001a\u0004\bJ\u0010\u0013\"\u0004\bK\u0010\u0015R\"\u0010P\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010 \u001a\u0004\bN\u0010\"\"\u0004\bO\u0010\nR\"\u0010X\u001a\u00020Q8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\"\u0010`\u001a\u00020Y8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_¨\u0006b"}, d2 = {"Lmicamx/compat/ui/widget/switchbutton/SwitchButton;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lmicamx/compat/ui/widget/switchbutton/SwitchButton$a;", "adapter", "LWe/s;", "setAdapter", "(Lmicamx/compat/ui/widget/switchbutton/SwitchButton$a;)V", "", "index", "setSelectedIndex", "(I)V", "Landroid/view/View;", "targetView", "setBackgroundViewPosition", "(Landroid/view/View;)V", "", "c", "F", "getTextSize", "()F", "setTextSize", "(F)V", "textSize", "", "d", "Ljava/lang/String;", "getTextFontFamily", "()Ljava/lang/String;", "setTextFontFamily", "(Ljava/lang/String;)V", "textFontFamily", "e", "I", "getTextFontWeight", "()I", "setTextFontWeight", "textFontWeight", "Landroid/graphics/Typeface;", "f", "Landroid/graphics/Typeface;", "getTextTypeface", "()Landroid/graphics/Typeface;", "setTextTypeface", "(Landroid/graphics/Typeface;)V", "textTypeface", "Landroid/text/TextUtils$TruncateAt;", "g", "Landroid/text/TextUtils$TruncateAt;", "getTextEllipsize", "()Landroid/text/TextUtils$TruncateAt;", "setTextEllipsize", "(Landroid/text/TextUtils$TruncateAt;)V", "textEllipsize", "h", "getTextColor", "setTextColor", "textColor", "i", "getSelectResourceColor", "setSelectResourceColor", "selectResourceColor", "j", "getDefaultBackgroundColor", "setDefaultBackgroundColor", "defaultBackgroundColor", "k", "getSelectBackgroundColor", "setSelectBackgroundColor", "selectBackgroundColor", e.f19985a, "getOuterCornerRadius", "setOuterCornerRadius", "outerCornerRadius", "m", "getInnerCornerRadius", "setInnerCornerRadius", "innerCornerRadius", "n", "getSwitchPadding", "setSwitchPadding", "switchPadding", "LYg/c;", "o", "LYg/c;", "getTextViewAttributes", "()LYg/c;", "setTextViewAttributes", "(LYg/c;)V", "textViewAttributes", "LYg/a;", TtmlNode.TAG_P, "LYg/a;", "getImageViewAttributes", "()LYg/a;", "setImageViewAttributes", "(LYg/a;)V", "imageViewAttributes", "a", "uicompat_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SuppressLint({"CustomViewStyleable"})
public class SwitchButton extends ConstraintLayout {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ int f24268q = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f24269a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public float textSize;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public String textFontFamily;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public int textFontWeight;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public Typeface textTypeface;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public TextUtils.TruncateAt textEllipsize;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public int textColor;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public int selectResourceColor;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    public int defaultBackgroundColor;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public int selectBackgroundColor;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    public float outerCornerRadius;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    public float innerCornerRadius;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    public int switchPadding;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    public Yg.c textViewAttributes;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    public Yg.a imageViewAttributes;

    public static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<Object> f24282a;
        public SwitchButton b;

        /* JADX INFO: renamed from: micamx.compat.ui.widget.switchbutton.SwitchButton$a$a, reason: collision with other inner class name */
        public interface InterfaceC0341a {
        }

        public a(List<? extends Object> items) {
            l.f(items, "items");
            this.f24282a = items;
            if (items.size() < 2) {
                throw new IllegalArgumentException("Items size must be greater than or equal to 2");
            }
        }

        public abstract void a(View view, boolean z4, boolean z7);
    }

    public /* synthetic */ class b extends k implements lf.l<View, s> {
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final s invoke(View view) {
            final View p02 = view;
            l.f(p02, "p0");
            final SwitchButton switchButton = (SwitchButton) this.receiver;
            int i10 = SwitchButton.f24268q;
            switchButton.getClass();
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: hh.a
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator animation) {
                    int i11 = SwitchButton.f24268q;
                    SwitchButton this$0 = switchButton;
                    l.f(this$0, "this$0");
                    View targetView = p02;
                    l.f(targetView, "$targetView");
                    l.f(animation, "animation");
                    animation.getAnimatedFraction();
                    throw null;
                }
            });
            valueAnimatorOfFloat.setDuration(200L);
            valueAnimatorOfFloat.start();
            return s.f9920a;
        }
    }

    public /* synthetic */ class c extends k implements lf.l<View, s> {
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final s invoke(View view) {
            View p02 = view;
            l.f(p02, "p0");
            ((SwitchButton) this.receiver).setBackgroundViewPosition(p02);
            return s.f9920a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setBackgroundViewPosition(View targetView) {
        targetView.getLeft();
        targetView.getTop();
        targetView.getRight();
        targetView.getBottom();
        throw null;
    }

    public final int getDefaultBackgroundColor() {
        return this.defaultBackgroundColor;
    }

    public final Yg.a getImageViewAttributes() {
        return this.imageViewAttributes;
    }

    public final float getInnerCornerRadius() {
        return this.innerCornerRadius;
    }

    public final float getOuterCornerRadius() {
        return this.outerCornerRadius;
    }

    public final int getSelectBackgroundColor() {
        return this.selectBackgroundColor;
    }

    public final int getSelectResourceColor() {
        return this.selectResourceColor;
    }

    public final int getSwitchPadding() {
        return this.switchPadding;
    }

    public final int getTextColor() {
        return this.textColor;
    }

    public final TextUtils.TruncateAt getTextEllipsize() {
        return this.textEllipsize;
    }

    public final String getTextFontFamily() {
        return this.textFontFamily;
    }

    public final int getTextFontWeight() {
        return this.textFontWeight;
    }

    public final float getTextSize() {
        return this.textSize;
    }

    public final Typeface getTextTypeface() {
        return this.textTypeface;
    }

    public final Yg.c getTextViewAttributes() {
        return this.textViewAttributes;
    }

    public final void i(View view, boolean z4) {
        a aVar;
        int i10 = this.b;
        int i11 = 0;
        if (i10 != 0 && (aVar = this.f24269a) != null) {
            View childAt = getChildAt(i10);
            l.e(childAt, "getChildAt(selectedIndex)");
            aVar.a(childAt, false, z4);
        }
        a aVar2 = this.f24269a;
        if (aVar2 != null) {
            aVar2.a(view, true, z4);
        }
        (z4 ? new b(1, this, SwitchButton.class, "animateBackgroundTransition", "animateBackgroundTransition(Landroid/view/View;)V", 0) : new c(1, this, SwitchButton.class, "setBackgroundViewPosition", "setBackgroundViewPosition(Landroid/view/View;)V", 0)).invoke(view);
        h<View> children = ViewGroupKt.getChildren(this);
        l.f(children, "<this>");
        Iterator<View> it = children.iterator();
        while (true) {
            if (!it.hasNext()) {
                i11 = -1;
                break;
            }
            View next = it.next();
            if (i11 < 0) {
                m.E();
                throw null;
            }
            if (view.equals(next)) {
                break;
            } else {
                i11++;
            }
        }
        this.b = i11;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i10, int i11, int i12, int i13) {
        super.onLayout(z4, i10, i11, i12, i13);
        View childAt = getChildAt(this.b);
        l.e(childAt, "getChildAt(selectedIndex)");
        i(childAt, false);
    }

    public final void setAdapter(a adapter) {
        l.f(adapter, "adapter");
        this.f24269a = adapter;
        adapter.b = this;
        int i10 = this.defaultBackgroundColor;
        if (i10 != 0) {
            setBackgroundColor(i10);
        }
        setOutlineProvider(new C2722b(this.outerCornerRadius));
        setClipToOutline(true);
        int i11 = this.switchPadding;
        setPadding(i11, i11, i11, i11);
        throw null;
    }

    public final void setDefaultBackgroundColor(int i10) {
        this.defaultBackgroundColor = i10;
    }

    public final void setImageViewAttributes(Yg.a aVar) {
        l.f(aVar, "<set-?>");
        this.imageViewAttributes = aVar;
    }

    public final void setInnerCornerRadius(float f10) {
        this.innerCornerRadius = f10;
    }

    public final void setOuterCornerRadius(float f10) {
        this.outerCornerRadius = f10;
    }

    public final void setSelectBackgroundColor(int i10) {
        this.selectBackgroundColor = i10;
    }

    public final void setSelectResourceColor(int i10) {
        this.selectResourceColor = i10;
    }

    public final void setSelectedIndex(int index) {
        int iS = C3247e.s(index + 1, 1, getChildCount() - 1);
        this.b = iS;
        View childAt = getChildAt(iS);
        l.e(childAt, "getChildAt(selectedIndex)");
        i(childAt, false);
    }

    public final void setSwitchPadding(int i10) {
        this.switchPadding = i10;
    }

    public final void setTextColor(int i10) {
        this.textColor = i10;
    }

    public final void setTextEllipsize(TextUtils.TruncateAt truncateAt) {
        this.textEllipsize = truncateAt;
    }

    public final void setTextFontFamily(String str) {
        this.textFontFamily = str;
    }

    public final void setTextFontWeight(int i10) {
        this.textFontWeight = i10;
    }

    public final void setTextSize(float f10) {
        this.textSize = f10;
    }

    public final void setTextTypeface(Typeface typeface) {
        this.textTypeface = typeface;
    }

    public final void setTextViewAttributes(Yg.c cVar) {
        l.f(cVar, "<set-?>");
        this.textViewAttributes = cVar;
    }
}
