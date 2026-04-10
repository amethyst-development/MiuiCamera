package miuix.visual.check;

import Xi.b;
import Yi.c;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatTextView;
import java.lang.ref.WeakReference;
import java.util.Collection;
import miuix.animation.Folme;
import miuix.animation.IStateStyle;
import miuix.animation.listener.TransitionListener;
import miuix.animation.listener.UpdateInfo;
import miuix.animation.property.ColorProperty;

/* JADX INFO: loaded from: classes7.dex */
public class VisualCheckedTextView extends AppCompatTextView implements b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int[] f26651h = {R.attr.state_checked};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f26652i = {-16842912};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f26653a;
    public final a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IStateStyle f26654c;
    public final IStateStyle d;
    public final ColorProperty e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f26655f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f26656g;

    public static class a extends TransitionListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public WeakReference<VisualCheckedTextView> f26657a;

        @Override // miuix.animation.listener.TransitionListener
        public final void onUpdate(Object obj, Collection<UpdateInfo> collection) {
            super.onUpdate(obj, collection);
            VisualCheckedTextView visualCheckedTextView = this.f26657a.get();
            UpdateInfo updateInfoFindByName = UpdateInfo.findByName(collection, "checkedTextView");
            if (visualCheckedTextView == null || updateInfoFindByName == null) {
                return;
            }
            visualCheckedTextView.setTextColor(updateInfoFindByName.getIntValue());
        }
    }

    public VisualCheckedTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f26655f = getTextColors().getColorForState(f26652i, getResources().getColor(Yi.a.visual_check_textview_unchecked_text_color));
        this.f26656g = getTextColors().getColorForState(f26651h, getResources().getColor(Yi.a.visual_check_textview_checked_text_color));
        a aVar = new a();
        aVar.f26657a = new WeakReference<>(this);
        this.b = aVar;
        this.e = new ColorProperty("checkedTextView");
        Folme.clean("text_color_checked");
        Folme.clean("text_color_unchecked");
        this.f26654c = Folme.useValue("text_color_checked").setFlags(1L);
        this.d = Folme.useValue("text_color_unchecked").setFlags(1L);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c.TextAppearance, 0, 0);
        try {
            int i10 = c.TextAppearance_android_textColor;
            if (typedArrayObtainStyledAttributes.hasValue(i10)) {
                typedArrayObtainStyledAttributes.getResourceId(i10, 0);
            }
            typedArrayObtainStyledAttributes.recycle();
        } catch (Throwable th2) {
            if (typedArrayObtainStyledAttributes != null) {
                try {
                    typedArrayObtainStyledAttributes.recycle();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    @Override // Xi.b
    public final void a(boolean z4) {
        this.f26653a = z4;
        if (z4) {
            setTextColor(this.f26656g);
        } else {
            setTextColor(this.f26655f);
        }
    }

    @Override // Xi.b
    public final void b(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 6) {
            boolean z4 = this.f26653a;
            a aVar = this.b;
            int i10 = this.f26656g;
            int i11 = this.f26655f;
            ColorProperty colorProperty = this.e;
            if (z4) {
                this.d.setTo(colorProperty, Integer.valueOf(i10)).to(colorProperty, Integer.valueOf(i11), aVar);
            } else {
                this.f26654c.setTo(colorProperty, Integer.valueOf(i11)).to(colorProperty, Integer.valueOf(i10), aVar);
            }
        }
    }
}
