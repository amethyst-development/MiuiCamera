package miuix.appcompat.internal.widget;

import A.C0589l2;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import com.xiaomi.onetrack.util.a;
import miuix.core.util.SystemProperties;
import miuix.core.widget.NestedScrollView;
import oh.C3113a;

/* JADX INFO: loaded from: classes6.dex */
public class PairingParentPanel extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AppCompatImageView f25516a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f25517c;
    public NestedScrollView d;
    public final boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f25518f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f25519g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f25520h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f25521i;

    public PairingParentPanel(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.e = false;
        this.f25518f = true;
        this.f25519g = true;
        this.f25520h = false;
        this.f25521i = 0;
        this.b = context.getResources().getDimensionPixelSize(C3113a.f.miuix_appcompat_pairing_dialog_icon_position_margin_top);
        this.f25517c = context.getResources().getDimensionPixelSize(C3113a.f.miuix_appcompat_pairing_dialog_icon_position_margin_horizontal);
        String str = "";
        try {
            String str2 = SystemProperties.get("log.tag.alertdialog.ime.debug.enable");
            if (str2 != null) {
                str = str2;
            }
        } catch (Exception e) {
            Log.i("PairingParentPanel", "can not access property log.tag.alertdialog.ime.enable, undebugable", e);
        }
        Log.d("PairingParentPanel", "Alert dialog ime debugEnable = ".concat(str));
        this.e = TextUtils.equals(a.f20365i, str);
    }

    private int getScrollableAvailableHeight() {
        int measuredHeight;
        ViewGroup viewGroup = (ViewGroup) getParent();
        ViewGroup viewGroup2 = viewGroup != null ? (ViewGroup) viewGroup.getParent() : null;
        ViewGroup viewGroup3 = viewGroup2 instanceof NestedScrollViewExpander ? (ViewGroup) viewGroup2.getParent() : null;
        ViewGroup viewGroup4 = viewGroup3 instanceof NestedScrollViewExpandContainer ? (ViewGroup) viewGroup3.getParent() : null;
        if (viewGroup4 == null) {
            return -1;
        }
        ViewGroup viewGroup5 = (ViewGroup) viewGroup4.findViewById(C3113a.h.pairingCheckboxContainer);
        int measuredHeight2 = 0;
        int measuredHeight3 = (viewGroup5 == null || viewGroup5.getVisibility() != 0) ? 0 : viewGroup5.getMeasuredHeight();
        int paddingBottom = viewGroup4.getPaddingBottom();
        DialogButtonPanel dialogButtonPanel = (DialogButtonPanel) viewGroup4.findViewById(C3113a.h.buttonPanel);
        if (dialogButtonPanel == null || dialogButtonPanel.getVisibility() != 0) {
            this.f25519g = false;
            measuredHeight = 0;
        } else {
            measuredHeight = dialogButtonPanel.getMeasuredHeight();
            this.f25519g = true;
        }
        TextView textView = (TextView) viewGroup4.findViewById(C3113a.h.pairingDialogFeedback);
        if (textView == null || textView.getVisibility() != 0) {
            this.f25520h = false;
        } else {
            measuredHeight2 = textView.getMeasuredHeight();
            this.f25520h = true;
        }
        if (this.e) {
            Log.e("PairingParentPanel", "getScrollableAvailableHeight: dialogParentPanel.height = " + viewGroup4.getMeasuredHeight() + ", dialogParentPanelPaddingBottom = " + paddingBottom + ", buttonPanelHeight = " + measuredHeight + ", feedbackViewHeight = " + measuredHeight2);
        }
        return (((viewGroup4.getMeasuredHeight() - paddingBottom) - measuredHeight3) - measuredHeight) - measuredHeight2;
    }

    public int getScrollExpectedHeight() {
        return this.f25521i;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f25516a = (AppCompatImageView) findViewById(C3113a.h.pairingClosable);
        this.d = (NestedScrollView) findViewById(C3113a.h.pairingScrollView);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i10, int i11, int i12, int i13) {
        super.onLayout(z4, i10, i11, i12, i13);
        if (this.f25516a == null) {
            return;
        }
        boolean z7 = getLayoutDirection() == 1;
        int i14 = this.b;
        int measuredWidth = z7 ? this.f25517c : (getMeasuredWidth() - this.f25516a.getMeasuredWidth()) - this.f25517c;
        AppCompatImageView appCompatImageView = this.f25516a;
        appCompatImageView.layout(measuredWidth, i14, appCompatImageView.getMeasuredWidth() + measuredWidth, this.f25516a.getMeasuredHeight() + i14);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.f25518f) {
            int scrollableAvailableHeight = getScrollableAvailableHeight();
            NestedScrollView nestedScrollView = this.d;
            if (nestedScrollView != null) {
                this.f25521i = nestedScrollView.getMeasuredHeight();
            }
            if (this.e) {
                Log.d("PairingParentPanel", "onMeasure: ==> height = " + getMeasuredHeight() + ", scrollableAvailableHeight = " + scrollableAvailableHeight);
            }
            if (scrollableAvailableHeight <= 0 || getMeasuredHeight() >= scrollableAvailableHeight) {
                return;
            }
            int paddingBottom = scrollableAvailableHeight - ((this.f25519g || this.f25520h) ? getPaddingBottom() : 0);
            setMeasuredDimension(getMeasuredWidth(), scrollableAvailableHeight);
            this.f25521i = paddingBottom;
            if (this.e) {
                StringBuilder sbB = C0589l2.b(scrollableAvailableHeight, paddingBottom, "onMeasure: reMeasure pairingParentPanel height = ", ", scrollViewExpectedHeight = ", ", paddingBottom = ");
                sbB.append(getPaddingBottom());
                sbB.append(", paddingTop = ");
                sbB.append(getPaddingTop());
                Log.d("PairingParentPanel", sbB.toString());
            }
        }
    }

    public void setCustomViewVerticalCenterEnabled(boolean z4) {
        this.f25518f = z4;
    }
}
