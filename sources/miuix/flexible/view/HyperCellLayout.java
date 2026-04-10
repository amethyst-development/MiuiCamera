package miuix.flexible.view;

import A.N2;
import Mh.c;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import miuix.flexible.template.SimpleMarkTemplate;

/* JADX INFO: loaded from: classes6.dex */
public class HyperCellLayout extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final miuix.flexible.template.b f25664a;

    public static class a extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f25665a;
        public float b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f25666c;
        public int d;
        public int e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f25667f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f25668g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f25669h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f25670i;

        public a(int i10, int i11) {
            super(i10, i11);
            this.d = 0;
            this.f25670i = 0;
        }

        public final void a(int i10, int i11, int i12) {
            setMarginStart(i10);
            setMarginEnd(i12);
            ((ViewGroup.MarginLayoutParams) this).topMargin = i11;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = 0;
        }
    }

    public interface b {
    }

    public HyperCellLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c.HyperCellLayout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == c.HyperCellLayout_template) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    HashMap<String, Class<? extends miuix.flexible.template.b>> map = miuix.flexible.template.c.f25662a;
                    miuix.flexible.template.b bVar = null;
                    if (!TextUtils.isEmpty(string)) {
                        try {
                            Class cls = miuix.flexible.template.c.f25662a.get(string);
                            Constructor constructor = (cls == null ? context.getClassLoader().loadClass(string).asSubclass(miuix.flexible.template.b.class) : cls).getConstructor(null);
                            constructor.setAccessible(true);
                            bVar = (miuix.flexible.template.b) constructor.newInstance(null);
                        } catch (ClassNotFoundException e) {
                            throw new IllegalStateException(N2.g("Can't find template: ", string), e);
                        } catch (IllegalAccessException e2) {
                            throw new IllegalStateException(N2.g("Can't access non-public constructor ", string), e2);
                        } catch (InstantiationException | InvocationTargetException e4) {
                            throw new IllegalStateException(N2.g("Could not instantiate the template: ", string), e4);
                        } catch (NoSuchMethodException e7) {
                            throw new IllegalStateException(N2.g("Error creating template ", string), e7);
                        }
                    }
                    this.f25664a = bVar;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        if (this.f25664a == null) {
            this.f25664a = new SimpleMarkTemplate();
        }
        this.f25664a.init(this, context, attributeSet);
    }

    public final <T extends View> T a(int i10) {
        if (i10 == -1) {
            return null;
        }
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            T t10 = (T) getChildAt(i11);
            ViewGroup.LayoutParams layoutParams = t10.getLayoutParams();
            if ((layoutParams instanceof a) && ((a) layoutParams).f25669h == i10) {
                return t10;
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof a;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new a(-2, -2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        a aVar = new a(layoutParams);
        aVar.d = 0;
        aVar.f25670i = 0;
        return aVar;
    }

    public int getLevel() {
        return this.f25664a.getLevel();
    }

    public miuix.flexible.template.b getTemplate() {
        return this.f25664a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f25664a.onAttachedToWindow(this);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f25664a.onConfigurationChanged(this, configuration);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f25664a.onDetachedFromWindow(this);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f25664a.onFinishInflate(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i10, int i11, int i12, int i13) {
        this.f25664a.onLayout(this, z4, i10, i11, i12, i13);
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        int[] iArrOnMeasure = this.f25664a.onMeasure(this, i10, i11);
        setMeasuredDimension(iArrOnMeasure[0], iArrOnMeasure[1]);
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        this.f25664a.onViewAdded(this, view);
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.f25664a.onViewRemoved(this, view);
    }

    public void setLevelCallback(b bVar) {
        this.f25664a.setLevelCallback(bVar);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        a aVar = new a(context, attributeSet);
        aVar.d = 0;
        aVar.f25670i = 0;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c.HyperCellLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == c.HyperCellLayout_Layout_mark) {
                    int i11 = typedArrayObtainStyledAttributes.getInt(index, 1);
                    aVar.f25665a = i11;
                    if (i11 < 1) {
                        throw new IllegalArgumentException("Layout Parameter 'mark' can not be smaller than 1");
                    }
                } else if (index == c.HyperCellLayout_Layout_node_weight) {
                    aVar.b = typedArrayObtainStyledAttributes.getFloat(index, 0.0f);
                } else if (index == c.HyperCellLayout_Layout_group_weight) {
                    aVar.f25666c = typedArrayObtainStyledAttributes.getFloat(index, 0.0f);
                } else if (index == c.HyperCellLayout_Layout_android_layout_gravity) {
                    aVar.d = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == c.HyperCellLayout_Layout_node_order) {
                    aVar.e = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == c.HyperCellLayout_Layout_node_priority) {
                    aVar.f25667f = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == c.HyperCellLayout_Layout_group_priority) {
                    aVar.f25668g = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == c.HyperCellLayout_Layout_area_id) {
                    aVar.f25669h = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                } else if (index == c.HyperCellLayout_Layout_custom_params) {
                    aVar.f25670i = typedArrayObtainStyledAttributes.getInt(index, 0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        return aVar;
    }
}
