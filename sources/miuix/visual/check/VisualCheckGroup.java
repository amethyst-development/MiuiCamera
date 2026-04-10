package miuix.visual.check;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import miuix.visual.check.VisualCheckBox;

/* JADX INFO: loaded from: classes7.dex */
public class VisualCheckGroup extends Xi.a {
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f26646f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public final a f26647g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public b f26648h;

    public class a implements VisualCheckBox.a {
        public a() {
        }
    }

    public interface b {
        void c(VisualCheckGroup visualCheckGroup, @IdRes int i10);
    }

    public class c implements ViewGroup.OnHierarchyChangeListener {
        public c() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public final void onChildViewAdded(View view, View view2) {
            VisualCheckGroup visualCheckGroup = VisualCheckGroup.this;
            if (view == visualCheckGroup && (view2 instanceof VisualCheckBox)) {
                if (view2.getId() == -1) {
                    view2.setId(View.generateViewId());
                }
                ((VisualCheckBox) view2).setOnCheckedChangeWidgetListener(visualCheckGroup.f26647g);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public final void onChildViewRemoved(View view, View view2) {
            if (view == VisualCheckGroup.this && (view2 instanceof VisualCheckBox)) {
                ((VisualCheckBox) view2).setOnCheckedChangeWidgetListener(null);
            }
        }
    }

    public VisualCheckGroup(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.e = -1;
        this.f26646f = false;
        super.setOnHierarchyChangeListener(new c());
        this.f26647g = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Yi.c.VisualCheckGroup);
        this.e = typedArrayObtainStyledAttributes.getResourceId(Yi.c.VisualCheckGroup_checkedButton, -1);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCheckedId(@IdRes int i10) {
        this.e = i10;
        b bVar = this.f26648h;
        if (bVar != null) {
            bVar.c(this, i10);
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        int i10 = this.e;
        if (i10 != -1) {
            this.f26646f = true;
            View viewFindViewById = findViewById(i10);
            if (viewFindViewById != null && (viewFindViewById instanceof VisualCheckBox)) {
                ((VisualCheckBox) viewFindViewById).setChecked(true);
            }
            this.f26646f = false;
            setCheckedId(this.e);
        }
    }

    public void setOnCheckedChangeListener(b bVar) {
        this.f26648h = bVar;
    }
}
