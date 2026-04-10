package com.android.camera.ui;

import A.C0589l2;
import A.C0644w3;
import A.E2;
import V3.InterfaceC1108z0;
import android.content.Context;
import android.graphics.Paint;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import c3.ViewOnClickListenerC1423g;
import cc.C1439d;
import com.android.camera.R;
import com.android.camera.fragment.modeselector.FragmentModeSelector;
import com.android.camera.log.Log;
import com.android.camera.ui.ModeSelectView;
import com.android.camera2.compat.theme.MiThemeCompat;
import j6.C2796a;
import java.util.List;
import java.util.Optional;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public class ModeSelectView extends RecyclerView implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ int f16419o = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List<com.android.camera.data.data.d> f16420a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16421c;
    public ModeSelectAdapter<ModeSelectViewHolder> d;
    public ModeLayoutManager e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ModeSnapHelper f16422f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public FragmentModeSelector f16423g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f16424h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f16425i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f16426j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f16427k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f16428l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f16429m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f16430n;

    public class ModeLayoutManager extends LinearLayoutManager {
        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
            try {
                super.onLayoutChildren(recycler, state);
            } catch (IndexOutOfBoundsException | NullPointerException e) {
                Log.w("ModeSelectView", e);
            }
        }
    }

    public class ModeSelectAdapter<T extends ModeSelectViewHolder> extends RecyclerView.Adapter<ModeSelectViewHolder> {
        public ModeSelectAdapter() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemCount() {
            return ModeSelectView.this.f16420a.size() + 2;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemViewType(int i10) {
            return (i10 < 1 || i10 >= getItemCount() - 1) ? 1 : 0;
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x0084  */
        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i10) {
            boolean z4;
            ModeSelectViewHolder modeSelectViewHolder = (ModeSelectViewHolder) viewHolder;
            int itemViewType = getItemViewType(i10);
            ModeSelectView modeSelectView = ModeSelectView.this;
            if (itemViewType != 0) {
                if (itemViewType != 1) {
                    return;
                }
                modeSelectViewHolder.itemView.setLayoutParams(!V3.A0.isVerType() ? new RecyclerView.LayoutParams((modeSelectView.b(modeSelectView.f16428l) + modeSelectView.f16429m) - r5.c.k(modeSelectView.getContext()), -1) : new RecyclerView.LayoutParams(0, (modeSelectView.getResources().getDimensionPixelSize(R.dimen.bon) / 5) * 2));
                return;
            }
            StrokeAdaptiveTextView strokeAdaptiveTextView = modeSelectViewHolder.f16432a;
            if (strokeAdaptiveTextView != null) {
                strokeAdaptiveTextView.setText(modeSelectView.getItemText(i10));
                if (i10 <= 0) {
                    Log.w("ModeSelectView", C0644w3.i("isItemSelected fail, pos is ", i10), new Object[0]);
                } else {
                    if (Integer.parseInt(modeSelectView.f16420a.get(i10 - 1).f12804p) == modeSelectView.b) {
                        z4 = true;
                    }
                    modeSelectView.j(z4, strokeAdaptiveTextView);
                    if (ModeSelectView.e()) {
                        float textWidth = strokeAdaptiveTextView.getTextWidth();
                        ViewGroup.LayoutParams layoutParams = modeSelectView.getLayoutParams();
                        int minimumWidth = modeSelectView.getMinimumWidth();
                        int paddingRight = modeSelectView.getPaddingRight();
                        if (textWidth > minimumWidth - paddingRight) {
                            Log.d("ModeSelectView", "textWidth = " + textWidth + " minWidth = " + minimumWidth + " paddingRight = " + paddingRight, new Object[0]);
                            layoutParams.width = (int) Math.max(textWidth + ((float) paddingRight), (float) layoutParams.width);
                            modeSelectView.setLayoutParams(layoutParams);
                        }
                    }
                }
                z4 = false;
                modeSelectView.j(z4, strokeAdaptiveTextView);
                if (ModeSelectView.e()) {
                }
            }
            View view = modeSelectViewHolder.itemView;
            int i11 = 163;
            if (modeSelectView.getAdapter() != null && i10 != 0 && i10 != modeSelectView.getAdapter().getItemCount()) {
                i11 = Integer.parseInt(modeSelectView.f16420a.get(i10 - 1).f12804p);
            }
            view.setTag(Integer.valueOf(i11));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        public final RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
            ModeSelectView modeSelectView = ModeSelectView.this;
            if (i10 == 1) {
                View view = new View(modeSelectView.getContext());
                Log.d("ModeSelectView", "[onCreateViewHolder] h&f", new Object[0]);
                return new ModeSelectViewHolder(modeSelectView, view);
            }
            FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(modeSelectView.getContext()).inflate(R.layout.mode_select_item, viewGroup, false);
            frameLayout.setOnClickListener(new ViewOnClickListenerC1423g(this, 1));
            return new ModeSelectViewHolder(modeSelectView, frameLayout);
        }
    }

    public class ModeSelectViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final StrokeAdaptiveTextView f16432a;

        public ModeSelectViewHolder(@NonNull ModeSelectView modeSelectView, View view) {
            super(view);
            StrokeAdaptiveTextView strokeAdaptiveTextView = (StrokeAdaptiveTextView) view.findViewById(R.id.mode_select_item);
            this.f16432a = strokeAdaptiveTextView;
            if (strokeAdaptiveTextView == null) {
                Log.d("ModeSelectView", "ModeSelectViewHolder: h&f", new Object[0]);
                return;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) strokeAdaptiveTextView.getLayoutParams();
            modeSelectView.getClass();
            if (ModeSelectView.e()) {
                int modeSelectorItemGap = modeSelectView.getModeSelectorItemGap();
                layoutParams.topMargin = modeSelectorItemGap;
                layoutParams.bottomMargin = modeSelectorItemGap;
            } else {
                int modeSelectorItemGap2 = modeSelectView.getModeSelectorItemGap();
                layoutParams.leftMargin = modeSelectorItemGap2;
                layoutParams.rightMargin = modeSelectorItemGap2;
                layoutParams.gravity = C3290b.Y() ? 17 : 16;
            }
            layoutParams.height = -2;
            layoutParams.width = -2;
            RecyclerView.LayoutParams layoutParams2 = (RecyclerView.LayoutParams) view.getLayoutParams();
            if (ModeSelectView.e()) {
                ((ViewGroup.MarginLayoutParams) layoutParams2).width = -1;
                ((ViewGroup.MarginLayoutParams) layoutParams2).height = -2;
            } else {
                ((ViewGroup.MarginLayoutParams) layoutParams2).width = -2;
                ((ViewGroup.MarginLayoutParams) layoutParams2).height = -1;
            }
        }
    }

    public class ModeSnapHelper extends LinearSnapHelper {
        public ModeSnapHelper() {
        }

        @Override // androidx.recyclerview.widget.SnapHelper
        public final int[] calculateScrollDistance(int i10, int i11) {
            int[] iArr = new int[2];
            ModeSelectView modeSelectView = ModeSelectView.this;
            View viewFindSnapView = super.findSnapView(modeSelectView.e);
            if (viewFindSnapView != null) {
                if (modeSelectView.e.canScrollHorizontally()) {
                    int width = viewFindSnapView.getWidth();
                    if (i10 <= 0) {
                        width = -width;
                    }
                    iArr[0] = width;
                } else {
                    int height = viewFindSnapView.getHeight();
                    if (i11 <= 0) {
                        height = -height;
                    }
                    iArr[1] = height;
                }
            }
            return iArr;
        }
    }

    public interface a {
        void a(ModeSelectViewHolder modeSelectViewHolder, boolean z4);
    }

    public ModeSelectView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16424h = false;
        this.f16429m = 100;
        this.f16430n = false;
    }

    public static int c(View view) {
        Object tag = view.getTag();
        if (tag != null) {
            return ((Integer) tag).intValue();
        }
        return 160;
    }

    public static boolean e() {
        return C3290b.U() || C3290b.P();
    }

    public final Optional<View> a(int i10) {
        Optional<View> optionalEmpty = Optional.empty();
        if (this.e == null) {
            return optionalEmpty;
        }
        for (int i11 = 0; i11 < this.e.getChildCount(); i11++) {
            View childAt = this.e.getChildAt(i11);
            if (c(childAt) == i10) {
                return Optional.of(childAt);
            }
        }
        return optionalEmpty;
    }

    public final int b(int i10) {
        int iMeasureText;
        TextView textView = (TextView) LayoutInflater.from(getContext()).inflate(R.layout.mode_select_item, (ViewGroup) null, false).findViewById(R.id.mode_select_item);
        Paint.FontMetrics fontMetrics = textView.getPaint().getFontMetrics();
        int iCeil = (int) Math.ceil(fontMetrics.descent - fontMetrics.ascent);
        int modeSelectorItemGap = getModeSelectorItemGap();
        if (e()) {
            i10 = C3290b.P() ? getResources().getDimensionPixelSize(R.dimen.bon) : getMeasuredHeight();
            iMeasureText = (modeSelectorItemGap * 2) + iCeil;
        } else {
            iMeasureText = (modeSelectorItemGap * 2) + ((int) textView.getPaint().measureText(getItemText(getSelectPos())));
        }
        return (i10 - iMeasureText) / 2;
    }

    public final int d(int i10) {
        int i11 = 0;
        for (int i12 = 0; i12 < this.f16420a.size(); i12++) {
            if (Integer.parseInt(this.f16420a.get(i12).f12804p) == i10) {
                return i12 + 1;
            }
            if (163 == Integer.parseInt(this.f16420a.get(i12).f12804p)) {
                i11 = i12 + 1;
            }
        }
        return i11;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0011  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1) {
                this.f16426j = false;
            } else if (action != 2) {
                if (action == 3) {
                }
            }
            return super.dispatchTouchEvent(motionEvent);
        }
        this.f16426j = true;
        InterfaceC1108z0 interfaceC1108z0A = InterfaceC1108z0.a();
        if (interfaceC1108z0A != null && !interfaceC1108z0A.p1()) {
            Log.v("ModeSelectView", "dispatchTouchEvent skip.");
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void f(int i10) {
        int iR = e0.p.r(i10);
        if (this.b != iR) {
            this.b = iR;
            this.f16421c = iR;
        }
        int iD = d(iR);
        int iB = b(this.f16428l);
        StringBuilder sbB = C0589l2.b(iD, iB, "moveToPosition select pos = ", ", offset = ", ", mode = ");
        sbB.append(iR);
        Log.d("ModeSelectView", sbB.toString(), new Object[0]);
        this.e.scrollToPositionWithOffset(iD, iB);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final boolean fling(int i10, int i11) {
        boolean zFling = super.fling(i10, i11);
        if (this.f16425i) {
            return false;
        }
        this.f16427k = true;
        return zFling;
    }

    public final void g(boolean z4) {
        this.e.scrollToPositionWithOffset(d(this.b), b(this.f16428l));
        if (this.d == null || !z4) {
            return;
        }
        ModeSelectAdapter<ModeSelectViewHolder> modeSelectAdapter = new ModeSelectAdapter<>();
        this.d = modeSelectAdapter;
        setAdapter(modeSelectAdapter);
    }

    public int getCurSelectMode() {
        return this.b;
    }

    public final String getItemText(int i10) {
        if (i10 <= 0) {
            Log.w("ModeSelectView", C0644w3.i("getItemText fail, pos is ", i10), new Object[0]);
            return "";
        }
        List<com.android.camera.data.data.d> list = this.f16420a;
        if (list == null || list.isEmpty()) {
            Log.w("ModeSelectView", "getItemText fail, mItems is empty", new Object[0]);
            return "";
        }
        com.android.camera.data.data.d dVar = this.f16420a.get(i10 - 1);
        if (dVar.f12799k != -1) {
            return getContext().getString(dVar.f12799k);
        }
        String str = dVar.f12802n;
        if (str != null) {
            return str;
        }
        throw new IllegalStateException("can't find mode text.");
    }

    public int getModeSelectorItemGap() {
        return e() ? getResources().getDimensionPixelSize(R.dimen.bp1) : C3290b.Y() ? getResources().getDimensionPixelSize(R.dimen.dfa) : C3290b.Z() ? getResources().getDimensionPixelSize(R.dimen.bpd) : getResources().getDimensionPixelSize(R.dimen.cv_);
    }

    public int getSelectPos() {
        return d(this.b);
    }

    public final void h(int i10, a aVar) {
        ModeSelectViewHolder modeSelectViewHolder;
        if (this.f16420a == null || this.e == null) {
            return;
        }
        int i11 = 0;
        while (i11 < this.f16420a.size()) {
            i11++;
            View viewFindViewByPosition = this.e.findViewByPosition(i11);
            if (viewFindViewByPosition != null && (modeSelectViewHolder = (ModeSelectViewHolder) findContainingViewHolder(viewFindViewByPosition)) != null && modeSelectViewHolder.f16432a != null) {
                aVar.a(modeSelectViewHolder, c(viewFindViewByPosition) == i10);
            }
        }
    }

    public final void i(final int i10, final boolean z4) {
        h(i10, new a(z4, i10) { // from class: com.android.camera.ui.M
            public final /* synthetic */ boolean b;

            @Override // com.android.camera.ui.ModeSelectView.a
            public final void a(ModeSelectView.ModeSelectViewHolder modeSelectViewHolder, boolean z7) {
                int i11 = ModeSelectView.f16419o;
                ModeSelectView modeSelectView = this.f16416a;
                modeSelectView.getClass();
                boolean z10 = this.b;
                if (!z7) {
                    if (z10) {
                        modeSelectViewHolder.f16432a.setSelected(false);
                    }
                    modeSelectView.j(false, modeSelectViewHolder.f16432a);
                } else if (z10) {
                    C1439d.f().a();
                    modeSelectView.j(true, modeSelectViewHolder.f16432a);
                } else {
                    if (modeSelectViewHolder.f16432a.isSelected()) {
                        return;
                    }
                    modeSelectView.j(true, modeSelectViewHolder.f16432a);
                }
            }
        });
    }

    public final void j(boolean z4, StrokeAdaptiveTextView strokeAdaptiveTextView) {
        MiThemeCompat.getImpl().getOperationTab().updateTextState(this.f16430n, getScrollState() == 1, z4, strokeAdaptiveTextView);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        getViewTreeObserver().removeOnGlobalLayoutListener(this);
        if (this.f16424h) {
            return;
        }
        Log.d("ModeSelectView", "onGlobalLayout mCurMode " + this.b, new Object[0]);
        f(this.b);
        post(new E2(this, 16));
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.d == null) {
            return;
        }
        accessibilityNodeInfo.setScrollable(true);
        int iD = d(this.b);
        if (isEnabled() && canScrollHorizontally(-1)) {
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
        }
        if (isEnabled() && canScrollHorizontally(1)) {
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
        }
        accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS);
        accessibilityNodeInfo.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(0, -1.0f, this.d.getItemCount(), iD));
        accessibilityNodeInfo.setContentDescription(getItemText(getSelectPos()));
        C2796a.f(accessibilityNodeInfo, getContext().getString(R.string.eu1));
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void onScrollStateChanged(int i10) {
        StringBuilder sbG = Mf.f.g(i10, "onScrollStateChanged state = ", " mInit = ");
        sbG.append(this.f16424h);
        sbG.append(", mIsTouched = ");
        sbG.append(this.f16426j);
        Log.d("ModeSelectView", sbG.toString(), new Object[0]);
        if (!this.f16424h) {
            Log.w("ModeSelectView", "onScrollStateChanged: view not init!", new Object[0]);
            return;
        }
        if (i10 != 0) {
            return;
        }
        int i11 = this.b;
        View viewFindSnapView = this.f16422f.findSnapView(this.e);
        if (viewFindSnapView == null) {
            Log.d("ModeSelectView", "target is null???", new Object[0]);
        } else {
            int iC = c(viewFindSnapView);
            if (iC != 160) {
                i11 = iC;
            }
        }
        if (this.b != i11) {
            this.f16425i = false;
            this.f16426j = false;
            Log.d("ModeSelectView", A.O.c(new StringBuilder("mode change , mCurMode = "), this.b, i11, ", newMode = "), new Object[0]);
            this.b = i11;
            FragmentModeSelector fragmentModeSelector = this.f16423g;
            if (fragmentModeSelector != null) {
                fragmentModeSelector.mf(i11, getItemText(getSelectPos()));
            } else {
                Log.w("ModeSelectView", "mode selected listener is null!", new Object[0]);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void onScrolled(int i10, int i11) {
        int i12;
        super.onScrolled(i10, i11);
        if (!this.f16424h) {
            Log.w("ModeSelectView", "onScrolled: view not init!", new Object[0]);
            return;
        }
        int i13 = this.f16421c;
        int i14 = 0;
        while (true) {
            if (i14 >= this.f16420a.size()) {
                i12 = this.f16421c;
                break;
            }
            if (Integer.parseInt(this.f16420a.get(i14).f12804p) == i13) {
                i12 = this.f16421c;
                View viewFindSnapView = this.f16422f.findSnapView(this.e);
                if (viewFindSnapView == null) {
                    Log.d("ModeSelectView", "target is null???", new Object[0]);
                } else {
                    int iC = c(viewFindSnapView);
                    if (iC != 160) {
                        i12 = iC;
                    }
                }
            } else {
                i14++;
            }
        }
        int i15 = this.b;
        if (i15 == i12) {
            i(i15, false);
        }
        if (i12 == this.f16421c) {
            return;
        }
        Log.d("ModeSelectView", "onScrolled 1", new Object[0]);
        this.f16421c = i12;
        this.f16425i = true;
        this.f16426j = false;
        if (getScrollState() != 2 || this.f16427k) {
            this.f16427k = false;
            Log.d("ModeSelectView", C0644w3.i("onScrolled selected mode is ", i12), new Object[0]);
            i(i12, true);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        InterfaceC1108z0 interfaceC1108z0A;
        if (motionEvent.getAction() != 0 || (interfaceC1108z0A = InterfaceC1108z0.a()) == null || interfaceC1108z0A.p1()) {
            return super.onTouchEvent(motionEvent);
        }
        Log.v("ModeSelectView", "onTouchEvent skip.");
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0037  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean performAccessibilityAction(int i10, Bundle bundle) {
        int minFlingVelocity;
        if (!isEnabled()) {
            return false;
        }
        if (i10 != 4096) {
            if (i10 != 8192) {
                return super.performAccessibilityAction(i10, bundle);
            }
            minFlingVelocity = (canScrollHorizontally(-1) || canScrollVertically(-1)) ? (-getMinFlingVelocity()) - 1 : 0;
        } else if (canScrollHorizontally(1) || canScrollVertically(1)) {
            minFlingVelocity = getMinFlingVelocity() + 1;
        }
        if (minFlingVelocity == 0) {
            return false;
        }
        smoothScrollBy(minFlingVelocity, minFlingVelocity, null, Integer.MIN_VALUE);
        return true;
    }

    public void setChangeColor(boolean z4) {
        this.f16430n = z4;
    }

    @Override // android.view.View
    public void setEnabled(boolean z4) {
        super.setEnabled(z4);
    }

    public void setItems(List<com.android.camera.data.data.d> list) {
        this.f16420a = list;
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        Log.d("ModeSelectView", A.S.g(3, new StringBuilder("setVisibility: ")), new Object[0]);
        super.setVisibility(i10);
    }
}
