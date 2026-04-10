package miuix.internal.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.ViewUtils;
import miuix.appcompat.widget.Button;
import oh.C3113a;

/* JADX INFO: loaded from: classes6.dex */
public class GroupButton extends Button {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int[] f25710n = {C3113a.c.state_first_v};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int[] f25711o = {C3113a.c.state_middle_v};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int[] f25712p = {C3113a.c.state_last_v};

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int[] f25713q = {C3113a.c.state_first_h};

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int[] f25714r = {C3113a.c.state_middle_h};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int[] f25715s = {C3113a.c.state_last_h};

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int[] f25716t = {C3113a.c.state_single_h};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f25717m;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public GroupButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i10) {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup != null && (viewGroup instanceof LinearLayout)) {
            int orientation = ((LinearLayout) viewGroup).getOrientation();
            int iIndexOfChild = viewGroup.indexOfChild(this);
            int i11 = 0;
            boolean z4 = true;
            boolean z7 = true;
            for (int i12 = 0; i12 < viewGroup.getChildCount(); i12++) {
                if (viewGroup.getChildAt(i12).getVisibility() == 0) {
                    i11++;
                    if (i12 < iIndexOfChild) {
                        z4 = false;
                    }
                    if (i12 > iIndexOfChild) {
                        z7 = false;
                    }
                }
            }
            boolean z10 = i11 == 1;
            int[] iArr = f25716t;
            if (orientation == 1) {
                int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 2);
                View.mergeDrawableStates(iArrOnCreateDrawableState, iArr);
                if (!z10) {
                    if (z4) {
                        View.mergeDrawableStates(iArrOnCreateDrawableState, f25710n);
                    } else if (z7) {
                        View.mergeDrawableStates(iArrOnCreateDrawableState, f25712p);
                    } else {
                        View.mergeDrawableStates(iArrOnCreateDrawableState, f25711o);
                    }
                }
                return iArrOnCreateDrawableState;
            }
            boolean zIsLayoutRtl = ViewUtils.isLayoutRtl(this);
            int[] iArrOnCreateDrawableState2 = super.onCreateDrawableState(i10 + 1);
            if (z10) {
                View.mergeDrawableStates(iArrOnCreateDrawableState2, iArr);
            } else {
                int[] iArr2 = f25713q;
                int[] iArr3 = f25715s;
                if (z4) {
                    if (zIsLayoutRtl) {
                        iArr2 = iArr3;
                    }
                    View.mergeDrawableStates(iArrOnCreateDrawableState2, iArr2);
                } else if (z7) {
                    if (!zIsLayoutRtl) {
                        iArr2 = iArr3;
                    }
                    View.mergeDrawableStates(iArrOnCreateDrawableState2, iArr2);
                } else {
                    View.mergeDrawableStates(iArrOnCreateDrawableState2, f25714r);
                }
            }
            return iArrOnCreateDrawableState2;
        }
        return super.onCreateDrawableState(i10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public GroupButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3113a.m.GroupButton, i10, 0);
        try {
            int i11 = C3113a.m.GroupButton_primaryButton;
            if (typedArrayObtainStyledAttributes.hasValue(i11)) {
                this.f25717m = typedArrayObtainStyledAttributes.getBoolean(i11, false);
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
