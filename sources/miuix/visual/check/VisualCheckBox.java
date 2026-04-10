package miuix.visual.check;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Iterator;
import miuix.view.HapticCompat;
import miuix.view.g;

/* JADX INFO: loaded from: classes7.dex */
public class VisualCheckBox extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f26643a;
    public a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f26644c;

    public interface a {
    }

    public class b implements ViewGroup.OnHierarchyChangeListener {
        public b() {
        }

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: android.view.View */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public final void onChildViewAdded(View view, View view2) {
            VisualCheckBox visualCheckBox = VisualCheckBox.this;
            if (view == visualCheckBox && (view2 instanceof Xi.b)) {
                visualCheckBox.f26644c.add((Xi.b) view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public final void onChildViewRemoved(View view, View view2) {
            VisualCheckBox visualCheckBox = VisualCheckBox.this;
            if (view == visualCheckBox && (view2 instanceof Xi.b)) {
                visualCheckBox.f26644c.remove(view2);
            }
        }
    }

    public VisualCheckBox(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f26644c = new ArrayList();
        setOrientation(1);
        super.setOnHierarchyChangeListener(new b());
    }

    public final CharSequence a() {
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() == 0) {
                if (!TextUtils.isEmpty(childAt.getContentDescription())) {
                    return childAt.getContentDescription();
                }
                if (childAt instanceof TextView) {
                    return ((TextView) childAt).getText();
                }
            }
        }
        return null;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return RadioButton.class.getName();
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        if (TextUtils.isEmpty(getContentDescription())) {
            CharSequence charSequenceA = a();
            if (TextUtils.isEmpty(charSequenceA)) {
                return;
            }
            setContentDescription(charSequenceA);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setChecked(this.f26643a);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClickable(!this.f26643a);
        accessibilityNodeInfo.setCheckable(!this.f26643a);
        accessibilityNodeInfo.setSelected(this.f26643a);
        accessibilityNodeInfo.setChecked(this.f26643a);
        CharSequence charSequenceA = a();
        if (TextUtils.isEmpty(charSequenceA)) {
            return;
        }
        accessibilityNodeInfo.setText(charSequenceA);
    }

    @Override // android.view.View
    public final void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        CharSequence charSequenceA = a();
        if (TextUtils.isEmpty(charSequenceA)) {
            return;
        }
        accessibilityEvent.getText().add(charSequenceA);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ArrayList arrayList = this.f26644c;
        if (arrayList.size() <= 0) {
            return super.onTouchEvent(motionEvent);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((Xi.b) it.next()).b(motionEvent);
        }
        if (motionEvent.getAction() == 1) {
            boolean z4 = this.f26643a;
            if (!z4) {
                setChecked(!z4);
                sendAccessibilityEvent(32768);
            }
            HapticCompat.d(g.f26624y, this, g.f26610k);
        }
        return true;
    }

    @Override // android.view.View
    public final boolean performClick() {
        boolean z4 = this.f26643a;
        if (!z4) {
            setChecked(!z4);
            sendAccessibilityEvent(32768);
        }
        return super.performClick();
    }

    public void setChecked(boolean z4) {
        View viewFindViewById;
        if (this.f26643a != z4) {
            this.f26643a = z4;
            Iterator it = this.f26644c.iterator();
            while (it.hasNext()) {
                ((Xi.b) it.next()).a(z4);
            }
            a aVar = this.b;
            if (aVar != null) {
                VisualCheckGroup visualCheckGroup = VisualCheckGroup.this;
                if (visualCheckGroup.f26646f) {
                    return;
                }
                visualCheckGroup.f26646f = true;
                int i10 = visualCheckGroup.e;
                if (i10 != -1 && (viewFindViewById = visualCheckGroup.findViewById(i10)) != null && (viewFindViewById instanceof VisualCheckBox)) {
                    ((VisualCheckBox) viewFindViewById).setChecked(false);
                }
                visualCheckGroup.f26646f = false;
                visualCheckGroup.setCheckedId(getId());
            }
        }
    }

    public void setOnCheckedChangeWidgetListener(a aVar) {
        this.b = aVar;
    }
}
