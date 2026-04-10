package miuix.flexible.template;

import Ih.k;
import Nh.b;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import miuix.flexible.template.AbstractMarkTemplate;
import miuix.flexible.template.level.FontLevelSupplier;
import miuix.flexible.view.HyperCellLayout;

/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractMarkTemplate implements b, b.a {
    protected static final int NOT_SET = Integer.MAX_VALUE;
    protected Context mContext;
    protected float mDensity;
    protected int mLevel;
    private HyperCellLayout.b mLevelCallback;
    private Oh.a mLevelSupplier;
    private Nh.c mViewList;
    private int mGravity = 0;
    private boolean mFinishInflate = false;
    private int mColumnSpacing = 0;
    private int mRowSpacing = 0;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void addAuxiliaryView(ViewGroup viewGroup, Context context, int i10) {
        addAuxiliaryView(viewGroup, context, i10, 0, 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static HyperCellLayout.a generateAuxiliaryLayoutParams(int i10) {
        return generateAuxiliaryLayoutParams(i10, 0, 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static HyperCellLayout.a generateLayoutParams(int i10, float f10, float f11, int i11, int i12) {
        return generateLayoutParams(i10, f10, f11, i11, i12, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ int lambda$measureViewList$0(Nh.d dVar, Nh.d dVar2) {
        return getViewNodePriority(dVar2) - getViewNodePriority(dVar);
    }

    private void layoutViewList(Nh.c cVar, boolean z4, int i10, int i11, int i12) {
        char c6;
        int i13;
        int marginStart;
        int i14;
        int i15;
        int i16;
        int i17;
        int iB;
        int iB2;
        int iB3;
        int i18 = i11 + cVar.f5893c;
        int i19 = i12 + cVar.d;
        ArrayList<Nh.d> arrayList = new ArrayList(cVar.f5891g);
        int i20 = 1;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            Nh.d dVar = (Nh.d) arrayList.get(size);
            View view = dVar.b;
            if (view != null) {
                int i21 = getChildViewLayoutParamsSafe(view).d;
                int i22 = cVar.f5890f;
                if ((i22 == 1 && (i21 & 7) == 5) || (i22 == 0 && (i21 & 112) == 80)) {
                    arrayList.remove(size);
                    arrayList.add(dVar);
                }
            }
        }
        int i23 = i11;
        int i24 = i12;
        int i25 = i18;
        int i26 = i19;
        for (Nh.d dVar2 : arrayList) {
            if (dVar2 instanceof Nh.c) {
                Nh.c cVar2 = (Nh.c) dVar2;
                HyperCellLayout.a childViewLayoutParamsSafe = getChildViewLayoutParamsSafe(((Nh.d) cVar2.f5891g.get(0)).b);
                int i27 = cVar.f5890f;
                if (i27 == i20 && (childViewLayoutParamsSafe.d & 112) == 16) {
                    iB3 = androidx.appcompat.widget.a.b(cVar.d, cVar2.d, 2, i24);
                    iB2 = i23;
                } else {
                    iB2 = (i27 == 0 && (childViewLayoutParamsSafe.d & 7) == i20) ? androidx.appcompat.widget.a.b(cVar.f5893c, cVar2.f5893c, 2, i23) : i23;
                    iB3 = i24;
                }
                layoutViewList(cVar2, z4, i10, iB2, iB3);
                if (cVar.f5890f == i20) {
                    i23 += cVar2.f5893c + this.mColumnSpacing;
                } else {
                    i24 += cVar2.d + this.mRowSpacing;
                }
            } else {
                View view2 = dVar2.b;
                if (view2 != null && view2.getVisibility() != 8) {
                    View view3 = dVar2.b;
                    HyperCellLayout.a childViewLayoutParamsSafe2 = getChildViewLayoutParamsSafe(view3);
                    int marginStart2 = childViewLayoutParamsSafe2.getMarginStart() + i23;
                    int measuredHeight = ((ViewGroup.MarginLayoutParams) childViewLayoutParamsSafe2).topMargin + i24;
                    if (cVar.f5890f == i20) {
                        if ((childViewLayoutParamsSafe2.d & 7) == 5) {
                            marginStart2 = (i25 - view3.getMeasuredWidth()) - childViewLayoutParamsSafe2.getMarginEnd();
                            i25 -= dVar2.f5893c + this.mColumnSpacing;
                        } else {
                            i23 += dVar2.f5893c + this.mColumnSpacing;
                        }
                        int i28 = childViewLayoutParamsSafe2.d & 112;
                        if (i28 == 80) {
                            iB = ((cVar.d + i24) - view3.getMeasuredHeight()) - ((ViewGroup.MarginLayoutParams) childViewLayoutParamsSafe2).bottomMargin;
                        } else if (i28 == 16) {
                            iB = androidx.appcompat.widget.a.b(cVar.d, dVar2.d, 2, i24) + ((ViewGroup.MarginLayoutParams) childViewLayoutParamsSafe2).topMargin;
                        } else {
                            marginStart = marginStart2;
                            i14 = measuredHeight;
                            i15 = i26;
                            i13 = 1;
                            c6 = 'P';
                        }
                        marginStart = marginStart2;
                        i16 = i23;
                        i15 = i26;
                        i13 = 1;
                        c6 = 'P';
                        i14 = iB;
                        int i29 = i25;
                        int i30 = i24;
                        i17 = i13;
                        layoutChildView(view3, z4, i10, marginStart, i14, view3.getMeasuredWidth() + marginStart, view3.getMeasuredHeight() + i14);
                        i23 = i16;
                        i24 = i30;
                        i25 = i29;
                        i26 = i15;
                    } else {
                        c6 = 'P';
                        if ((childViewLayoutParamsSafe2.d & 112) == 80) {
                            measuredHeight = (i26 - view3.getMeasuredHeight()) - ((ViewGroup.MarginLayoutParams) childViewLayoutParamsSafe2).bottomMargin;
                            i26 -= dVar2.d + this.mRowSpacing;
                        } else {
                            i24 += dVar2.d + this.mRowSpacing;
                        }
                        int i31 = childViewLayoutParamsSafe2.d & 7;
                        if (i31 == 5) {
                            marginStart = ((cVar.f5893c + i23) - view3.getMeasuredWidth()) - childViewLayoutParamsSafe2.getMarginEnd();
                            i14 = measuredHeight;
                            i15 = i26;
                            i13 = 1;
                        } else {
                            i13 = 1;
                            marginStart = i31 == 1 ? childViewLayoutParamsSafe2.getMarginStart() + androidx.appcompat.widget.a.b(cVar.f5893c, dVar2.f5893c, 2, i23) : marginStart2;
                            i14 = measuredHeight;
                            i15 = i26;
                        }
                    }
                    i16 = i23;
                    int i292 = i25;
                    int i302 = i24;
                    i17 = i13;
                    layoutChildView(view3, z4, i10, marginStart, i14, view3.getMeasuredWidth() + marginStart, view3.getMeasuredHeight() + i14);
                    i23 = i16;
                    i24 = i302;
                    i25 = i292;
                    i26 = i15;
                }
                i20 = i17;
            }
            i17 = i20;
            c6 = 'P';
            i20 = i17;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void measureChildView(Nh.d dVar, int i10, int i11, int i12, int i13) {
        int marginStart;
        int marginEnd;
        int i14;
        int i15;
        int i16;
        View view = dVar.b;
        HyperCellLayout.a childViewLayoutParamsSafe = getChildViewLayoutParamsSafe(view);
        if (childViewLayoutParamsSafe != null) {
            int i17 = ((ViewGroup.MarginLayoutParams) childViewLayoutParamsSafe).width;
            if (i17 == -1) {
                marginStart = i10 - childViewLayoutParamsSafe.getMarginStart();
                marginEnd = childViewLayoutParamsSafe.getMarginEnd();
            } else {
                if (i17 != -2) {
                    i12 = 1073741824;
                    i14 = ((ViewGroup.MarginLayoutParams) childViewLayoutParamsSafe).height;
                    if (i14 != -1) {
                        i15 = i11 - ((ViewGroup.MarginLayoutParams) childViewLayoutParamsSafe).topMargin;
                        i16 = ((ViewGroup.MarginLayoutParams) childViewLayoutParamsSafe).bottomMargin;
                    } else {
                        if (i14 != -2) {
                            i13 = 1073741824;
                            view.measure(View.MeasureSpec.makeMeasureSpec(i17, i12), View.MeasureSpec.makeMeasureSpec(i14, i13));
                            int marginEnd2 = childViewLayoutParamsSafe.getMarginEnd() + childViewLayoutParamsSafe.getMarginStart() + view.getMeasuredWidth();
                            int measuredHeight = view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) childViewLayoutParamsSafe).topMargin + ((ViewGroup.MarginLayoutParams) childViewLayoutParamsSafe).bottomMargin;
                            dVar.f5893c = marginEnd2;
                            dVar.d = measuredHeight;
                        }
                        i13 = (i13 == 1073741824 || i13 == Integer.MIN_VALUE) ? Integer.MIN_VALUE : 0;
                        i15 = i11 - ((ViewGroup.MarginLayoutParams) childViewLayoutParamsSafe).topMargin;
                        i16 = ((ViewGroup.MarginLayoutParams) childViewLayoutParamsSafe).bottomMargin;
                    }
                    i14 = i15 - i16;
                    view.measure(View.MeasureSpec.makeMeasureSpec(i17, i12), View.MeasureSpec.makeMeasureSpec(i14, i13));
                    int marginEnd22 = childViewLayoutParamsSafe.getMarginEnd() + childViewLayoutParamsSafe.getMarginStart() + view.getMeasuredWidth();
                    int measuredHeight2 = view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) childViewLayoutParamsSafe).topMargin + ((ViewGroup.MarginLayoutParams) childViewLayoutParamsSafe).bottomMargin;
                    dVar.f5893c = marginEnd22;
                    dVar.d = measuredHeight2;
                }
                i12 = (i12 == 1073741824 || i12 == Integer.MIN_VALUE) ? Integer.MIN_VALUE : 0;
                marginStart = i10 - childViewLayoutParamsSafe.getMarginStart();
                marginEnd = childViewLayoutParamsSafe.getMarginEnd();
            }
            i17 = marginStart - marginEnd;
            i14 = ((ViewGroup.MarginLayoutParams) childViewLayoutParamsSafe).height;
            if (i14 != -1) {
            }
            i14 = i15 - i16;
            view.measure(View.MeasureSpec.makeMeasureSpec(i17, i12), View.MeasureSpec.makeMeasureSpec(i14, i13));
            int marginEnd222 = childViewLayoutParamsSafe.getMarginEnd() + childViewLayoutParamsSafe.getMarginStart() + view.getMeasuredWidth();
            int measuredHeight22 = view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) childViewLayoutParamsSafe).topMargin + ((ViewGroup.MarginLayoutParams) childViewLayoutParamsSafe).bottomMargin;
            dVar.f5893c = marginEnd222;
            dVar.d = measuredHeight22;
        }
    }

    private void measureViewList(Nh.c cVar, Nh.c cVar2, int i10, int i11, int i12, int i13) {
        int iMax;
        int i14;
        int i15;
        int iMax2;
        int iMax3;
        int i16;
        int i17;
        int iMax4;
        ArrayList<Nh.d> arrayList = new ArrayList();
        ArrayList<Nh.d> arrayList2 = new ArrayList(cVar2.f5891g);
        Collections.sort(arrayList2, new Comparator() { // from class: miuix.flexible.template.a
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return this.f25661a.lambda$measureViewList$0((Nh.d) obj, (Nh.d) obj2);
            }
        });
        float f10 = 0.0f;
        float f11 = 0.0f;
        int i18 = 0;
        int i19 = 0;
        for (Nh.d dVar : arrayList2) {
            float f12 = dVar.e;
            if (f12 > f10) {
                f11 += f12;
                arrayList.add(dVar);
            } else {
                int i20 = cVar2.f5890f;
                int i21 = i20 == 1 ? i10 - i18 : i10;
                int i22 = i20 == 1 ? i11 : i11 - i19;
                if (dVar instanceof Nh.c) {
                    Nh.c cVar3 = (Nh.c) dVar;
                    measureViewList(cVar2, cVar3, i21, i22, i12, i13);
                    if (cVar2.f5890f == 1) {
                        iMax3 = cVar3.f5893c + this.mColumnSpacing + i18;
                        iMax4 = Math.max(i19, cVar3.d);
                        i18 = iMax3;
                        i19 = iMax4;
                        f10 = 0.0f;
                    } else {
                        iMax3 = Math.max(i18, cVar3.f5893c);
                        i16 = cVar3.d;
                        i17 = this.mRowSpacing;
                        iMax4 = i16 + i17 + i19;
                        i18 = iMax3;
                        i19 = iMax4;
                        f10 = 0.0f;
                    }
                } else {
                    View view = dVar.b;
                    if (view != null && view.getVisibility() != 8) {
                        measureChildView(dVar, i21, i22, i12, i13);
                        if (cVar2.f5890f == 1) {
                            iMax3 = dVar.f5893c + this.mColumnSpacing + i18;
                            iMax4 = Math.max(i19, dVar.d);
                            i18 = iMax3;
                            i19 = iMax4;
                        } else {
                            iMax3 = Math.max(i18, dVar.f5893c);
                            i16 = dVar.d;
                            i17 = this.mRowSpacing;
                            iMax4 = i16 + i17 + i19;
                            i18 = iMax3;
                            i19 = iMax4;
                        }
                    }
                    f10 = 0.0f;
                }
            }
        }
        if (!arrayList.isEmpty()) {
            int size = (i10 - i18) - ((arrayList.size() - 1) * this.mColumnSpacing);
            int size2 = (i11 - i19) - ((arrayList.size() - 1) * this.mRowSpacing);
            for (Nh.d dVar2 : arrayList) {
                int i23 = cVar2.f5890f;
                int i24 = i23 == 1 ? (int) ((size * dVar2.e) / f11) : i10;
                int i25 = i23 == 1 ? i11 : (int) ((size2 * dVar2.e) / f11);
                if (dVar2 instanceof Nh.c) {
                    Nh.c cVar4 = (Nh.c) dVar2;
                    measureViewList(cVar2, cVar4, i24, i25, i12, i13);
                    if (cVar2.f5890f == 1) {
                        iMax = cVar4.f5893c + this.mColumnSpacing + i18;
                        iMax2 = Math.max(i19, cVar4.d);
                        i18 = iMax;
                        i19 = iMax2;
                    } else {
                        iMax = Math.max(i18, cVar4.f5893c);
                        i14 = cVar4.d;
                        i15 = this.mRowSpacing;
                        iMax2 = i14 + i15 + i19;
                        i18 = iMax;
                        i19 = iMax2;
                    }
                } else {
                    View view2 = dVar2.b;
                    if (view2 != null && view2.getVisibility() != 8) {
                        measureChildView(dVar2, i24, i25, i12, i13);
                        if (cVar2.f5890f == 1) {
                            iMax = dVar2.f5893c + this.mColumnSpacing + i18;
                            iMax2 = Math.max(i19, dVar2.d);
                            i18 = iMax;
                            i19 = iMax2;
                        } else {
                            iMax = Math.max(i18, dVar2.f5893c);
                            i14 = dVar2.d;
                            i15 = this.mRowSpacing;
                            iMax2 = i14 + i15 + i19;
                            i18 = iMax;
                            i19 = iMax2;
                        }
                    }
                }
            }
        }
        boolean z4 = cVar2.e > 0.0f;
        if (cVar2.f5890f == 1) {
            i18 -= this.mColumnSpacing;
        } else {
            i19 -= this.mRowSpacing;
        }
        if (z4 && i12 == 1073741824 && (cVar == null || cVar.f5890f == 1)) {
            i18 = i10;
        }
        cVar2.f5893c = i18;
        if (z4 && i13 == 1073741824 && (cVar == null || cVar.f5890f == 0)) {
            i19 = i11;
        }
        cVar2.d = i19;
        for (Nh.d dVar3 : cVar2.f5891g) {
            if (dVar3 instanceof Nh.c) {
                Nh.c cVar5 = (Nh.c) dVar3;
                if (cVar2.f5890f != 1 || cVar5.d >= cVar2.d) {
                    if (cVar2.f5890f != 0 && cVar5.f5893c < cVar2.f5893c && hasMatchParentChild(cVar5, 1)) {
                        measureViewList(cVar2, cVar5, cVar2.f5893c, cVar5.d, 1073741824, 1073741824);
                    }
                } else if (hasMatchParentChild(cVar5, 0)) {
                    measureViewList(cVar2, cVar5, cVar5.f5893c, cVar2.d, 1073741824, 1073741824);
                } else if (cVar2.f5890f != 0) {
                }
            } else {
                View view3 = dVar3.b;
                if (view3 != null && view3.getVisibility() != 8) {
                    HyperCellLayout.a childViewLayoutParamsSafe = getChildViewLayoutParamsSafe(dVar3.b);
                    if (((ViewGroup.MarginLayoutParams) childViewLayoutParamsSafe).height == -1 && cVar2.f5890f == 1) {
                        int i26 = dVar3.d;
                        int i27 = cVar2.d;
                        if (i26 < i27) {
                            measureChildView(dVar3, dVar3.f5893c, i27, 1073741824, 1073741824);
                        }
                    }
                    if (((ViewGroup.MarginLayoutParams) childViewLayoutParamsSafe).width == -1 && cVar2.f5890f == 0) {
                        int i28 = dVar3.f5893c;
                        int i29 = cVar2.f5893c;
                        if (i28 < i29) {
                            measureChildView(dVar3, i29, dVar3.d, 1073741824, 1073741824);
                        }
                    }
                }
            }
        }
    }

    public void applyLevel() {
    }

    public void buildViewTree(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        View[] viewArr = new View[childCount];
        for (int i10 = 0; i10 < childCount; i10++) {
            viewArr[i10] = viewGroup.getChildAt(i10);
        }
        Arrays.sort(viewArr, new Comparator() { // from class: Nh.a
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                AbstractMarkTemplate abstractMarkTemplate = this.f5889a;
                return abstractMarkTemplate.getOrder((View) obj) - abstractMarkTemplate.getOrder((View) obj2);
            }
        });
        Nh.c cVar = new Nh.c();
        cVar.f5892a = 1;
        cVar.e = 1.0f;
        cVar.f5890f = 1;
        Nh.b.a(viewArr, 0, cVar, this);
        this.mViewList = cVar;
    }

    public Oh.a createLevelSupplier() {
        return new FontLevelSupplier(this.mContext);
    }

    public int dp2px(float f10) {
        return k.b(this.mDensity, f10);
    }

    public View findViewByAreaId(ViewGroup viewGroup, int i10) {
        if (viewGroup instanceof HyperCellLayout) {
            return ((HyperCellLayout) viewGroup).a(i10);
        }
        return null;
    }

    public HyperCellLayout.a getChildViewLayoutParamsSafe(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof HyperCellLayout.a) {
            return (HyperCellLayout.a) layoutParams;
        }
        throw new IllegalArgumentException("LayoutParams " + layoutParams + " of child view " + view + " is not instance of HyperCellLayout.LayoutParams! Context is " + view.getContext());
    }

    public int getColumnSpacing() {
        return this.mColumnSpacing;
    }

    public int getGravity() {
        return this.mGravity;
    }

    @Override // Nh.b.a
    public float getGroupWeight(View view) {
        HyperCellLayout.a childViewLayoutParamsSafe = getChildViewLayoutParamsSafe(view);
        return (childViewLayoutParamsSafe.f25670i & 1024) != 0 ? childViewLayoutParamsSafe.f25666c : getLayoutParams(view).f25666c;
    }

    public abstract HyperCellLayout.a getLayoutParams(View view);

    @Override // miuix.flexible.template.b
    public final int getLevel() {
        int level = this.mLevelSupplier.getLevel();
        this.mLevel = level;
        return level;
    }

    @Override // Nh.b.a
    public int getMark(View view) {
        return getLayoutParams(view).f25665a;
    }

    @Override // Nh.b.a
    public int getOrder(View view) {
        return getLayoutParams(view).e;
    }

    public int getRowSpacing() {
        return this.mRowSpacing;
    }

    public int getViewNodePriority(Nh.d dVar) {
        View view = dVar.b;
        if (view != null) {
            return getChildViewLayoutParamsSafe(view).f25667f;
        }
        if (dVar instanceof Nh.c) {
            return getViewNodePriority((Nh.d) ((Nh.c) dVar).f5891g.get(0));
        }
        return 0;
    }

    @Override // Nh.b.a
    public float getWeight(View view) {
        HyperCellLayout.a childViewLayoutParamsSafe = getChildViewLayoutParamsSafe(view);
        return (childViewLayoutParamsSafe.f25670i & 512) != 0 ? childViewLayoutParamsSafe.b : getLayoutParams(view).b;
    }

    public boolean hasMatchParentChild(Nh.c cVar, int i10) {
        for (Nh.d dVar : cVar.f5891g) {
            if (!(dVar instanceof Nh.c)) {
                View view = dVar.b;
                if (view != null) {
                    HyperCellLayout.a childViewLayoutParamsSafe = getChildViewLayoutParamsSafe(view);
                    if (i10 == 1) {
                        if (((ViewGroup.MarginLayoutParams) childViewLayoutParamsSafe).width == -1) {
                            return true;
                        }
                    } else if (((ViewGroup.MarginLayoutParams) childViewLayoutParamsSafe).height == -1) {
                        return true;
                    }
                } else {
                    continue;
                }
            } else if (hasMatchParentChild((Nh.c) dVar, i10)) {
                return true;
            }
        }
        return false;
    }

    @Override // miuix.flexible.template.b
    public void init(ViewGroup viewGroup, Context context, AttributeSet attributeSet) {
        this.mContext = context;
        this.mDensity = context.getResources().getDisplayMetrics().density;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Mh.c.HyperCellLayout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == Mh.c.HyperCellLayout_android_gravity) {
                    this.mGravity = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == Mh.c.HyperCellLayout_column_spacing) {
                    this.mColumnSpacing = (int) (typedArrayObtainStyledAttributes.getDimension(index, 0.0f) + 0.5f);
                } else if (index == Mh.c.HyperCellLayout_row_spacing) {
                    this.mRowSpacing = (int) (typedArrayObtainStyledAttributes.getDimension(index, 0.0f) + 0.5f);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.mLevelSupplier = createLevelSupplier();
    }

    public void layoutChildView(View view, boolean z4, int i10, int i11, int i12, int i13, int i14) {
        int i15 = z4 ? i10 - i13 : i11;
        if (z4) {
            i13 = i10 - i11;
        }
        view.layout(i15, i12, i13, i14);
    }

    public void onAddAuxiliaryViews(ViewGroup viewGroup) {
    }

    @Override // miuix.flexible.template.b
    public void onAttachedToWindow(ViewGroup viewGroup) {
    }

    @Override // miuix.flexible.template.b
    public void onConfigurationChanged(ViewGroup viewGroup, Configuration configuration) {
        float f10 = this.mContext.getResources().getDisplayMetrics().density;
        int i10 = this.mLevel;
        getLevel();
        if (this.mFinishInflate) {
            if (Math.abs(f10 - this.mDensity) > 0.001f || i10 != this.mLevel) {
                onPreBuildViewTree(viewGroup);
                buildViewTree(viewGroup);
                viewGroup.requestLayout();
                if (i10 != this.mLevel) {
                    applyLevel();
                }
            }
        }
    }

    @Override // miuix.flexible.template.b
    public void onDetachedFromWindow(ViewGroup viewGroup) {
    }

    @Override // miuix.flexible.template.b
    public void onFinishInflate(ViewGroup viewGroup) {
        onAddAuxiliaryViews(viewGroup);
        onPreBuildViewTree(viewGroup);
        buildViewTree(viewGroup);
        this.mFinishInflate = true;
        applyLevel();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0067  */
    @Override // miuix.flexible.template.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onLayout(ViewGroup viewGroup, boolean z4, int i10, int i11, int i12, int i13) {
        int paddingBottom;
        int iB;
        if (this.mViewList != null) {
            boolean z7 = viewGroup.getLayoutDirection() == 1;
            int i14 = i12 - i10;
            int i15 = i13 - i11;
            int paddingStart = viewGroup.getPaddingStart();
            int paddingTop = viewGroup.getPaddingTop();
            int i16 = this.mGravity;
            int i17 = i16 & 112;
            int i18 = i16 & 7;
            if (i17 != 16) {
                if (i17 == 80) {
                    paddingBottom = (i15 - this.mViewList.d) - viewGroup.getPaddingBottom();
                }
                if (i18 != 1) {
                    iB = androidx.appcompat.widget.a.b((i14 - viewGroup.getPaddingStart()) - viewGroup.getPaddingEnd(), this.mViewList.f5893c, 2, viewGroup.getPaddingStart());
                } else {
                    if (i18 == 5) {
                        paddingStart = (i14 - this.mViewList.f5893c) - viewGroup.getPaddingEnd();
                    }
                    iB = paddingStart;
                }
                layoutViewList(this.mViewList, z7, i14, iB, paddingBottom);
            }
            paddingTop = androidx.appcompat.widget.a.b((i15 - viewGroup.getPaddingTop()) - viewGroup.getPaddingBottom(), this.mViewList.d, 2, viewGroup.getPaddingTop());
            paddingBottom = paddingTop;
            if (i18 != 1) {
            }
            layoutViewList(this.mViewList, z7, i14, iB, paddingBottom);
        }
    }

    @Override // miuix.flexible.template.b
    public int[] onMeasure(ViewGroup viewGroup, int i10, int i11) {
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        int mode = View.MeasureSpec.getMode(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        Nh.c cVar = this.mViewList;
        if (cVar == null) {
            return new int[]{viewGroup.getMinimumWidth(), viewGroup.getMinimumHeight()};
        }
        measureViewList(null, cVar, (size - viewGroup.getPaddingStart()) - viewGroup.getPaddingEnd(), (size2 - viewGroup.getPaddingTop()) - viewGroup.getPaddingBottom(), mode, mode2);
        if (mode != 1073741824) {
            size = viewGroup.getPaddingStart() + this.mViewList.f5893c + viewGroup.getPaddingEnd();
        }
        if (mode2 != 1073741824) {
            size2 = viewGroup.getPaddingBottom() + viewGroup.getPaddingTop() + this.mViewList.d;
        }
        return new int[]{Math.max(size, viewGroup.getMinimumWidth()), Math.max(size2, viewGroup.getMinimumHeight())};
    }

    public void onPreBuildViewTree(ViewGroup viewGroup) {
    }

    @Override // miuix.flexible.template.b
    public void onViewAdded(ViewGroup viewGroup, View view) {
        if (this.mFinishInflate) {
            onPreBuildViewTree(viewGroup);
            buildViewTree(viewGroup);
        }
    }

    @Override // miuix.flexible.template.b
    public void onViewRemoved(ViewGroup viewGroup, View view) {
        if (this.mFinishInflate) {
            onPreBuildViewTree(viewGroup);
            buildViewTree(viewGroup);
        }
    }

    public void setColumnSpacing(int i10) {
        this.mColumnSpacing = i10;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setGravity(HyperCellLayout.a aVar, HyperCellLayout.a aVar2) {
        int i10;
        if ((aVar.f25670i & 1) != 0 || (i10 = aVar2.d) == Integer.MAX_VALUE) {
            return;
        }
        aVar.d = i10;
    }

    @Override // miuix.flexible.template.b
    public void setLevelCallback(HyperCellLayout.b bVar) {
        applyLevel();
    }

    public void setMargin(HyperCellLayout.a aVar, HyperCellLayout.a aVar2) {
        int i10;
        int i11;
        if ((aVar.f25670i & 2) == 0 && aVar2.getMarginStart() != Integer.MAX_VALUE) {
            aVar.setMarginStart(dp2px(aVar2.getMarginStart()));
        }
        int i12 = aVar.f25670i;
        if ((i12 & 4) == 0 && aVar2.getMarginEnd() != Integer.MAX_VALUE) {
            aVar.setMarginEnd(dp2px(aVar2.getMarginEnd()));
        }
        if ((i12 & 8) == 0 && (i11 = ((ViewGroup.MarginLayoutParams) aVar2).topMargin) != Integer.MAX_VALUE) {
            ((ViewGroup.MarginLayoutParams) aVar).topMargin = dp2px(i11);
        }
        if ((i12 & 16) != 0 || (i10 = ((ViewGroup.MarginLayoutParams) aVar2).bottomMargin) == Integer.MAX_VALUE) {
            return;
        }
        ((ViewGroup.MarginLayoutParams) aVar).bottomMargin = dp2px(i10);
    }

    public void setPriority(HyperCellLayout.a aVar, HyperCellLayout.a aVar2) {
        int i10;
        int i11;
        int i12 = aVar.f25670i;
        if ((i12 & 128) == 0 && (i11 = aVar2.f25667f) != Integer.MAX_VALUE) {
            aVar.f25667f = i11;
        }
        if ((i12 & 256) != 0 || (i10 = aVar2.f25668g) == Integer.MAX_VALUE) {
            return;
        }
        aVar.f25668g = i10;
    }

    public void setRowSpacing(int i10) {
        this.mRowSpacing = i10;
    }

    public void setWidthHeight(HyperCellLayout.a aVar, HyperCellLayout.a aVar2) {
        int i10;
        int i11;
        int i12 = aVar.f25670i;
        if ((i12 & 32) == 0 && (i11 = ((ViewGroup.MarginLayoutParams) aVar2).width) != Integer.MAX_VALUE) {
            ((ViewGroup.MarginLayoutParams) aVar).width = i11;
        }
        if ((i12 & 64) != 0 || (i10 = ((ViewGroup.MarginLayoutParams) aVar2).height) == Integer.MAX_VALUE) {
            return;
        }
        ((ViewGroup.MarginLayoutParams) aVar).height = i10;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static void addAuxiliaryView(ViewGroup viewGroup, Context context, int i10, int i11, int i12) {
        View view = new View(context);
        view.setWillNotDraw(true);
        HyperCellLayout.a aVarGenerateAuxiliaryLayoutParams = generateAuxiliaryLayoutParams(i10, i11, i12);
        aVarGenerateAuxiliaryLayoutParams.f25669h = i10;
        viewGroup.addView(view, aVarGenerateAuxiliaryLayoutParams);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static HyperCellLayout.a generateAuxiliaryLayoutParams(int i10, int i11, int i12) {
        HyperCellLayout.a aVar = new HyperCellLayout.a(i11, i12);
        aVar.f25669h = i10;
        return aVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static HyperCellLayout.a generateLayoutParams(int i10, float f10, float f11, int i11, int i12, int i13, int i14, int i15, int i16) {
        HyperCellLayout.a aVar = new HyperCellLayout.a(0, 0);
        aVar.f25665a = i10;
        aVar.b = f10;
        aVar.f25666c = f11;
        aVar.d = i11;
        aVar.e = i12;
        aVar.setMarginStart(i13);
        aVar.setMarginEnd(i15);
        ((ViewGroup.MarginLayoutParams) aVar).topMargin = i14;
        ((ViewGroup.MarginLayoutParams) aVar).bottomMargin = i16;
        return aVar;
    }

    public void setGravity(int i10) {
        this.mGravity = i10;
    }
}
