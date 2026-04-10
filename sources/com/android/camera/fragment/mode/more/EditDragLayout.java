package com.android.camera.fragment.mode.more;

import A.C0628t2;
import K2.j;
import Xb.I;
import android.content.Context;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import cc.C1439d;
import com.android.camera.R;
import com.android.camera.data.data.d;
import com.android.camera.log.Log;
import j2.InterfaceC2787a;
import k2.C2828a;
import k2.C2829b;
import k2.C2830c;
import k2.C2830c.a;
import k2.C2833f;
import k2.C2835h;
import miuix.animation.Folme;
import miuix.animation.base.AnimConfig;
import miuix.springback.view.SpringBackLayout;

/* JADX INFO: loaded from: classes2.dex */
public class EditDragLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C2833f f14401a;
    public RecyclerView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public RecyclerView f14402c;
    public DragCommonModeRecycleView d;
    public ViewGroup e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ViewGroup f14403f;

    public EditDragLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, 0);
    }

    public final void a(@NonNull RecyclerView.ViewHolder viewHolder, d dVar, String str, RecyclerView recyclerView) {
        char c6;
        C2833f c2833f = this.f14401a;
        if (c2833f.d) {
            return;
        }
        c2833f.e = "edit_mode_invalid_tag";
        c2833f.f23153f = null;
        View view = viewHolder.itemView;
        int adapterPosition = viewHolder.getAdapterPosition();
        Log.d("ItemDragHelper", j.g(adapterPosition, " the ", " item start to be drag "), new Object[0]);
        C2835h c2835h = c2833f.f23151a;
        if (dVar != null) {
            c2835h.f23162a = dVar;
        }
        boolean z4 = viewHolder.getItemViewType() != 10;
        if (z4) {
            viewHolder.itemView.setVisibility(4);
        }
        if (!z4) {
            Log.d("ItemDragHelper", j.g(adapterPosition, " the ", " item is NON_MOVABLE "), new Object[0]);
            return;
        }
        C1439d.f().c();
        EditDragLayout editDragLayout = c2833f.b;
        if (editDragLayout.getMoreModesListContainer() == null) {
            c2833f.f23157j = editDragLayout.getMoreModesList().getBottom();
            c2833f.f23158k = editDragLayout.getMoreModesList().getRight();
        } else {
            c2833f.f23157j = editDragLayout.getMoreModesListContainer().getBottom();
            c2833f.f23158k = editDragLayout.getMoreModesListContainer().getRight();
            ((SpringBackLayout) editDragLayout.getMoreModesListContainer()).setEnabled(false);
        }
        Log.d("ItemDragHelper", "setDragState: true", new Object[0]);
        c2833f.d = true;
        c2833f.e = str;
        c2833f.f23153f = recyclerView;
        Log.d("ItemDragHelper", " moveIfNecessary : the origin recycleView posTag when drag start is : ".concat(str), new Object[0]);
        c2833f.f23154g = adapterPosition;
        PointF pointF = new PointF(c2833f.f23155h, c2833f.f23156i);
        boolean zE = c2833f.e();
        C2830c c2830c = c2833f.f23152c;
        c2830c.d = editDragLayout;
        c2830c.f23129f = view.getPaddingLeft();
        c2830c.f23130g = view.getPaddingTop();
        if ("edit_more_mode_tag".equals(str)) {
            c2830c.f23129f = Math.abs(view.getMeasuredWidth() - editDragLayout.getContext().getResources().getDimensionPixelOffset(R.dimen.cws)) / 2;
        }
        int[] iArr = new int[2];
        c2830c.d.getLocationInWindow(iArr);
        C2830c.a aVar = c2830c.new a(view.getContext(), dVar, str, zE);
        aVar.setTag(dVar.f12804p);
        c2830c.f23127a = aVar;
        aVar.b(str);
        c2830c.d.addView(c2830c.f23127a);
        C2830c.a aVar2 = c2830c.f23127a;
        aVar2.getClass();
        Folme.clean("anim2");
        Folme.useValue("anim2").setTo("bgScale", Float.valueOf(0.8f)).to("bgScale", Float.valueOf(1.0f), new AnimConfig().setEase(-2, 0.9f, 0.3f).addListeners(new C2829b(aVar2)));
        int[] iArr2 = new int[2];
        view.getLocationOnScreen(iArr2);
        int height = view.getHeight() - view.getWidth();
        int width = view.getWidth() + view.getHeight();
        int rotation = (int) view.getRotation();
        if (rotation == 90) {
            c6 = 0;
            iArr2[0] = iArr2[0] - (width / 2);
            iArr2[1] = iArr2[1] - (height / 2);
        } else if (rotation == 180) {
            c6 = 0;
            iArr2[0] = iArr2[0] - view.getWidth();
            iArr2[1] = iArr2[1] - view.getHeight();
        } else if (rotation != 270) {
            c6 = 0;
        } else {
            c6 = 0;
            iArr2[0] = (height / 2) + iArr2[0];
            iArr2[1] = iArr2[1] - (width / 2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) c2830c.f23127a.getLayoutParams();
        if (c2830c.e) {
            iArr2[c6] = iArr2[c6] + ((int) c2830c.f23127a.f23141n);
            marginLayoutParams.rightMargin = ((c2830c.d.getWidth() - iArr2[c6]) - iArr[c6]) - c2830c.f23129f;
        } else {
            marginLayoutParams.leftMargin = (iArr2[c6] - iArr[c6]) + c2830c.f23129f;
        }
        int i10 = iArr2[1];
        marginLayoutParams.topMargin = (i10 - iArr[1]) + c2830c.f23130g;
        c2830c.b = (int) (pointF.x - iArr2[0]);
        c2830c.f23128c = (int) (pointF.y - i10);
        Log.d("DragFloatViewHelper", "createView: leftMargin = " + marginLayoutParams.leftMargin + " topMargin = " + marginLayoutParams.topMargin + " offsetX = " + c2830c.b + " offsetY = " + c2830c.f23128c, new Object[0]);
        if (C0628t2.f402f.d) {
            c2830c.f23127a.setAccessibilityDelegate(new C2828a(editDragLayout, dVar));
            c2830c.f23127a.setFocusableInTouchMode(true);
            c2830c.f23127a.setImportantForAccessibility(1);
            c2830c.f23127a.requestFocus();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0119  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z4;
        EditDragLayout editDragLayout;
        RecyclerView.LayoutManager layoutManager;
        C2830c c2830c;
        boolean z7;
        boolean z10;
        EditDragLayout editDragLayout2;
        float top;
        float f10;
        float rawX;
        float f11;
        int i10;
        boolean z11;
        if (motionEvent.getAction() == 3) {
            return super.dispatchTouchEvent(motionEvent);
        }
        C2833f c2833f = this.f14401a;
        EditDragLayout editDragLayout3 = c2833f.b;
        RecyclerView.LayoutManager layoutManager2 = editDragLayout3.getCommonModeRecycleView().getLayoutManager();
        if (layoutManager2 == null) {
            if (!super.dispatchTouchEvent(motionEvent)) {
                return false;
            }
            z4 = true;
        } else {
            boolean z12 = c2833f.d;
            C2830c c2830c2 = c2833f.f23152c;
            if (z12) {
                if (layoutManager2.canScrollHorizontally()) {
                    top = c2830c2.f23128c + editDragLayout3.getTop();
                    f10 = c2833f.f23156i;
                    rawX = motionEvent.getRawY();
                    f11 = c2830c2.f23127a.f23140m;
                    i10 = c2833f.f23157j;
                } else {
                    C2830c.a aVar = c2830c2.f23127a;
                    float left = c2830c2.b + editDragLayout3.getLeft();
                    if (I.b(aVar.getContext())) {
                        left += aVar.f23141n;
                    }
                    top = left;
                    f10 = c2833f.f23155h;
                    rawX = motionEvent.getRawX();
                    f11 = c2830c2.f23127a.f23141n;
                    i10 = c2833f.f23158k;
                }
                float f12 = f11 / 2.0f;
                float f13 = (f10 - top) + f12;
                float f14 = i10;
                float f15 = (rawX - top) + f12;
                boolean z13 = ((f13 > f14 ? 1 : (f13 == f14 ? 0 : -1)) < 0) && ((f14 > f15 ? 1 : (f14 == f15 ? 0 : -1)) <= 0);
                editDragLayout = editDragLayout3;
                if (z13) {
                    z11 = z13;
                    StringBuilder sbJ = j.j("acrossMoreMode2Common: offset = ", top, " lastTouchPoint = ", f10, " eventPoint = ");
                    sbJ.append(rawX);
                    sbJ.append(" currentSideLength = ");
                    sbJ.append(f11);
                    sbJ.append(" moreModeListEdge = ");
                    sbJ.append(i10);
                    layoutManager = layoutManager2;
                    c2830c = c2830c2;
                    Log.i("ItemDragHelper", sbJ.toString(), new Object[0]);
                } else {
                    layoutManager = layoutManager2;
                    c2830c = c2830c2;
                    z11 = z13;
                }
                boolean z14 = ((f13 > f14 ? 1 : (f13 == f14 ? 0 : -1)) > 0) && ((f14 > f15 ? 1 : (f14 == f15 ? 0 : -1)) >= 0);
                if (z14) {
                    StringBuilder sbJ2 = j.j("acrossCommon2MoreMode: offset = ", top, " lastTouchPoint = ", f10, " eventPoint = ");
                    sbJ2.append(rawX);
                    sbJ2.append(" currentSideLength = ");
                    sbJ2.append(f11);
                    sbJ2.append(" moreModeListEdge = ");
                    sbJ2.append(i10);
                    Log.i("ItemDragHelper", sbJ2.toString(), new Object[0]);
                }
                if (z14) {
                    z7 = true;
                    z10 = true;
                } else {
                    z10 = z11;
                    z7 = false;
                }
            } else {
                editDragLayout = editDragLayout3;
                layoutManager = layoutManager2;
                c2830c = c2830c2;
                z7 = false;
                z10 = false;
            }
            c2833f.f23155h = motionEvent.getRawX();
            float rawY = motionEvent.getRawY();
            c2833f.f23156i = rawY;
            if (c2833f.d) {
                int i11 = (int) c2833f.f23155h;
                int i12 = (int) rawY;
                C2830c c2830c3 = c2830c;
                C2830c.a aVar2 = c2830c3.f23127a;
                if (aVar2 != null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) aVar2.getLayoutParams();
                    int[] iArr = new int[2];
                    c2830c3.d.getLocationInWindow(iArr);
                    if (c2830c3.e) {
                        float f16 = c2830c3.f23127a.f23141n;
                        marginLayoutParams.rightMargin = ((c2830c3.d.getWidth() - (i11 - c2830c3.b)) - iArr[0]) - c2830c3.f23129f;
                    } else {
                        marginLayoutParams.leftMargin = ((i11 - c2830c3.b) - iArr[0]) + c2830c3.f23129f;
                    }
                    marginLayoutParams.topMargin = ((i12 - c2830c3.f23128c) - iArr[1]) + c2830c3.f23130g;
                    if (z10) {
                        if (z7) {
                            c2830c3.f23127a.f23146s.setVisibility(0);
                            c2830c3.f23127a.a(true);
                            c2830c3.f23127a.b("edit_more_mode_tag");
                        } else {
                            c2830c3.f23127a.f23146s.setVisibility(8);
                            c2830c3.f23127a.a(false);
                            c2830c3.f23127a.b("edit_common_mode_tag");
                        }
                    }
                    c2830c3.f23127a.requestLayout();
                }
                float f17 = c2833f.f23155h;
                float f18 = c2833f.f23156i;
                layoutManager.canScrollHorizontally();
                layoutManager.canScrollHorizontally();
                c2833f.d(f17, f18);
                RecyclerView recyclerView = c2833f.f23153f;
                if (recyclerView != null) {
                    C2833f.a aVar3 = c2833f.f23159l;
                    recyclerView.removeCallbacks(aVar3);
                    aVar3.run();
                    c2833f.f23153f.invalidate();
                }
                if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3 || motionEvent.getActionMasked() == 4) {
                    if (c2833f.d) {
                        RecyclerView moreModesList = editDragLayout.getMoreModesList();
                        InterfaceC2787a interfaceC2787a = (InterfaceC2787a) moreModesList.getAdapter();
                        if (interfaceC2787a != null) {
                            interfaceC2787a.d(null);
                        }
                        InterfaceC2787a interfaceC2787a2 = (InterfaceC2787a) editDragLayout.getCommonModeRecycleView().getAdapter();
                        if (interfaceC2787a2 != null) {
                            interfaceC2787a2.d(null);
                        }
                        RecyclerView recyclerView2 = c2833f.f23153f;
                        String str = c2833f.e;
                        int i13 = c2833f.f23154g;
                        if (recyclerView2 == null || recyclerView2.getAdapter() == null) {
                            Log.w("OnItemDragListener", "onDragFinish: recyclerView is NULL!", new Object[0]);
                        } else {
                            Log.d("OnItemDragListener", "onDragFinish: the " + str + " itemPos " + i13 + " will be show ", new Object[0]);
                            recyclerView2.getAdapter().notifyItemChanged(i13);
                        }
                        C2830c.a aVar4 = c2830c3.f23127a;
                        if (aVar4 != null && (editDragLayout2 = c2830c3.d) != null) {
                            editDragLayout2.removeView(aVar4);
                        }
                        if (C0628t2.f402f.d) {
                            int[] iArrA = C2833f.a(moreModesList, c2833f.f23154g);
                            moreModesList.announceForAccessibility(String.format(moreModesList.getResources().getString(R.string.fy8), Integer.valueOf(iArrA[0]), Integer.valueOf(iArrA[1])));
                        }
                    }
                    c2833f.e = "edit_mode_invalid_tag";
                    c2833f.f23153f = null;
                    Log.d("ItemDragHelper", "setDragState: false", new Object[0]);
                    c2833f.d = false;
                    if (editDragLayout.getMoreModesListContainer() != null) {
                        z4 = true;
                        ((SpringBackLayout) editDragLayout.getMoreModesListContainer()).setEnabled(true);
                    }
                }
            }
            z4 = true;
        }
        return z4;
    }

    public RecyclerView getCommonModeRecycleView() {
        return this.d;
    }

    public RecyclerView getMoreModesList() {
        return this.f14401a.e() ? this.f14402c : this.b;
    }

    public ViewGroup getMoreModesListContainer() {
        return this.f14401a.e() ? this.f14403f : this.e;
    }
}
