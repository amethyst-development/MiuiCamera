package miuix.flexible.template;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import miuix.flexible.template.level.FontLevelSupplier;
import miuix.flexible.view.HyperCellLayout;

/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractAreaMappingTemplate implements b {
    protected Context mContext;
    private boolean mIsViewStub = true;
    private HyperCellLayout.b mLevelCallback;
    private Oh.a mLevelSupplier;
    private ViewGroup mRoot;

    private void layoutChildView(View view, boolean z4, int i10, int i11, int i12, int i13, int i14) {
        int i15 = z4 ? i10 - i13 : i11;
        if (z4) {
            i13 = i10 - i11;
        }
        view.layout(i15, i12, i13, i14);
    }

    private void replaceSelfWithView(View view, ViewGroup viewGroup, ViewGroup viewGroup2) {
        int iIndexOfChild = viewGroup2.indexOfChild(viewGroup);
        viewGroup2.removeViewInLayout(viewGroup);
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        if (layoutParams != null) {
            viewGroup2.addView(view, iIndexOfChild, layoutParams);
        } else {
            viewGroup2.addView(view, iIndexOfChild);
        }
    }

    public void applyLevel() {
    }

    public Oh.a createLevelSupplier() {
        return new FontLevelSupplier(this.mContext);
    }

    public View findViewByAreaId(ViewGroup viewGroup, int i10) {
        if (viewGroup instanceof HyperCellLayout) {
            return ((HyperCellLayout) viewGroup).a(i10);
        }
        return null;
    }

    @Override // miuix.flexible.template.b
    public int getLevel() {
        return this.mLevelSupplier.getLevel();
    }

    public abstract int getTemplateResId();

    @Override // miuix.flexible.template.b
    public void init(ViewGroup viewGroup, Context context, AttributeSet attributeSet) {
        this.mContext = context;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Mh.c.HyperCellLayout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == Mh.c.HyperCellLayout_viewStub) {
                    this.mIsViewStub = typedArrayObtainStyledAttributes.getBoolean(index, false);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.mLevelSupplier = createLevelSupplier();
        this.mRoot = (ViewGroup) LayoutInflater.from(context).inflate(getTemplateResId(), viewGroup, false);
    }

    @Override // miuix.flexible.template.b
    public void onAttachedToWindow(ViewGroup viewGroup) {
        if (this.mIsViewStub) {
            ViewGroup viewGroup2 = (ViewGroup) viewGroup.getParent();
            replaceSelfWithView(this.mRoot, viewGroup, viewGroup2);
            onFinishLayoutMapping(viewGroup2);
        }
    }

    @Override // miuix.flexible.template.b
    public void onConfigurationChanged(ViewGroup viewGroup, Configuration configuration) {
    }

    @Override // miuix.flexible.template.b
    public void onDetachedFromWindow(ViewGroup viewGroup) {
    }

    @Override // miuix.flexible.template.b
    public void onFinishInflate(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        View[] viewArr = new View[childCount];
        for (int i10 = 0; i10 < childCount; i10++) {
            viewArr[i10] = viewGroup.getChildAt(i10);
        }
        for (int i11 = 0; i11 < childCount; i11++) {
            View view = viewArr[i11];
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            ViewGroup viewGroup2 = (ViewGroup) this.mRoot.findViewById(((HyperCellLayout.a) layoutParams).f25669h);
            if (viewGroup2 != null) {
                if (view.getParent() != null) {
                    ((ViewGroup) view.getParent()).removeView(view);
                }
                viewGroup2.removeAllViews();
                viewGroup2.addView(view, layoutParams);
            }
        }
        if (!this.mIsViewStub) {
            viewGroup.addView(this.mRoot);
            onFinishLayoutMapping(viewGroup);
        }
        applyLevel();
    }

    public void onFinishLayoutMapping(ViewGroup viewGroup) {
    }

    @Override // miuix.flexible.template.b
    public void onLayout(ViewGroup viewGroup, boolean z4, int i10, int i11, int i12, int i13) {
        if (z4) {
            int childCount = viewGroup.getChildCount();
            boolean z7 = viewGroup.getLayoutDirection() == 1;
            int i14 = i12 - i10;
            for (int i15 = 0; i15 < childCount; i15++) {
                int paddingStart = viewGroup.getPaddingStart();
                int paddingTop = viewGroup.getPaddingTop();
                View childAt = viewGroup.getChildAt(i15);
                layoutChildView(childAt, z7, i14, paddingStart, paddingTop, childAt.getMeasuredWidth() + paddingStart, childAt.getMeasuredHeight() + paddingTop);
            }
        }
    }

    @Override // miuix.flexible.template.b
    @NonNull
    public int[] onMeasure(ViewGroup viewGroup, int i10, int i11) {
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        int mode = View.MeasureSpec.getMode(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int childCount = viewGroup.getChildCount();
        int paddingStart = (size - viewGroup.getPaddingStart()) - viewGroup.getPaddingEnd();
        int paddingTop = (size2 - viewGroup.getPaddingTop()) - viewGroup.getPaddingBottom();
        int iMax = 0;
        int iMax2 = 0;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = viewGroup.getChildAt(i12);
            childAt.measure(View.MeasureSpec.makeMeasureSpec(paddingStart, mode), View.MeasureSpec.makeMeasureSpec(paddingTop, mode2));
            iMax = Math.max(iMax, childAt.getMeasuredWidth());
            iMax2 = Math.max(iMax2, childAt.getMeasuredHeight());
        }
        if (mode != 1073741824) {
            size = viewGroup.getPaddingEnd() + viewGroup.getPaddingStart() + iMax;
        }
        if (mode2 != 1073741824) {
            size2 = viewGroup.getPaddingBottom() + viewGroup.getPaddingTop() + iMax2;
        }
        return new int[]{size, size2};
    }

    @Override // miuix.flexible.template.b
    public void onViewAdded(ViewGroup viewGroup, View view) {
    }

    @Override // miuix.flexible.template.b
    public void onViewRemoved(ViewGroup viewGroup, View view) {
    }

    @Override // miuix.flexible.template.b
    public void setLevelCallback(HyperCellLayout.b bVar) {
        applyLevel();
    }
}
