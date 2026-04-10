package miuix.recyclerview.widget;

import A.C0589l2;
import A.RunnableC0650y;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.R;
import androidx.recyclerview.widget.SpringRecyclerView;
import ci.C1470b;

/* JADX INFO: loaded from: classes6.dex */
public class RecyclerView extends SpringRecyclerView {
    private static final int MIN_FLING_VELOCITY = 300;
    private final Ai.a mGetSpeedForDynamicRefreshRate;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public RecyclerView(@NonNull Context context) {
        this(context, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0032  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        Ai.a aVar = this.mGetSpeedForDynamicRefreshRate;
        if (aVar != null && Build.VERSION.SDK_INT >= 30) {
            if (C1470b.f11936a) {
                C1470b.a().getClass();
                if (!C1470b.b()) {
                    aVar.f1019n = null;
                } else if (aVar.f1019n == null) {
                    Ai.c cVar = new Ai.c();
                    aVar.f1019n = cVar;
                    if (!cVar.b(aVar.f1018m)) {
                        aVar.f1019n = null;
                    }
                }
                Ai.c cVar2 = aVar.f1019n;
                if (cVar2 != null) {
                    if (motionEvent.getActionMasked() == 0) {
                        cVar2.d = true;
                        int i10 = cVar2.f1027h;
                        int i11 = cVar2.f1023a[0];
                        if (i10 != i11) {
                            cVar2.f1027h = i11;
                            C1470b c1470bA = C1470b.a();
                            int i12 = cVar2.f1023a[0];
                            c1470bA.getClass();
                            C1470b.c(i12, cVar2);
                        }
                        cVar2.f1025f = true;
                        cVar2.e = false;
                        cVar2.a(cVar2.f1030k.getResources().getDisplayMetrics().density);
                    } else if (motionEvent.getActionMasked() == 1) {
                        cVar2.f1028i.postDelayed(new RunnableC0650y(cVar2, 3), 800L);
                    }
                } else if (aVar.f1009a) {
                    if (motionEvent.getActionMasked() == 0) {
                        aVar.b = true;
                        int i13 = Ai.a.f1006p[0];
                        aVar.f1013h = i13;
                        aVar.f1011f = 0;
                        aVar.a(i13, true);
                        aVar.e = true;
                        aVar.f1015j = false;
                    } else if (motionEvent.getActionMasked() == 1) {
                        aVar.b = false;
                    }
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public boolean fling(int i10, int i11) {
        if (Math.abs(i10) < 300) {
            i10 = 0;
        }
        if (Math.abs(i11) < 300) {
            i11 = 0;
        }
        if (i10 == 0 && i11 == 0) {
            return false;
        }
        return super.fling(i10, i11);
    }

    @Override // android.view.View
    public void onFocusChanged(boolean z4, int i10, @Nullable Rect rect) {
        super.onFocusChanged(z4, i10, rect);
        Ai.a aVar = this.mGetSpeedForDynamicRefreshRate;
        if (aVar == null || Build.VERSION.SDK_INT < 30) {
            return;
        }
        Ai.c cVar = aVar.f1019n;
        if (cVar == null) {
            if (aVar.f1009a) {
                aVar.e = z4;
                aVar.f1015j = true;
                aVar.a(Ai.a.f1006p[0], false);
                return;
            }
            return;
        }
        cVar.f1025f = z4;
        cVar.e = true;
        C1470b c1470bA = C1470b.a();
        int i11 = cVar.f1023a[0];
        c1470bA.getClass();
        C1470b.c(i11, cVar);
    }

    @Override // androidx.recyclerview.widget.SpringRecyclerView, androidx.recyclerview.widget.RecyclerView
    public void onScrollStateChanged(int i10) {
        super.onScrollStateChanged(i10);
        Ai.a aVar = this.mGetSpeedForDynamicRefreshRate;
        if (aVar == null || Build.VERSION.SDK_INT < 30) {
            return;
        }
        Ai.c cVar = aVar.f1019n;
        if (cVar != null) {
            if (cVar.e || cVar.d || cVar.f1026g != 2) {
                cVar.f1026g = i10;
                return;
            } else {
                cVar.f1026g = i10;
                return;
            }
        }
        if (aVar.f1009a) {
            if (aVar.f1015j || aVar.b || aVar.f1016k != 2) {
                aVar.f1016k = i10;
                return;
            }
            aVar.f1016k = i10;
            if ((canScrollVertically(-1) && canScrollVertically(1)) || (canScrollHorizontally(-1) && canScrollVertically(1))) {
                int[] iArr = Ai.a.f1006p;
                aVar.a(iArr[iArr.length - 1], false);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x011c  */
    @Override // androidx.recyclerview.widget.RecyclerView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onScrolled(int i10, int i11) {
        int i12;
        Ai.a aVar = this.mGetSpeedForDynamicRefreshRate;
        if (aVar != null && Build.VERSION.SDK_INT >= 30) {
            int dragFlingVelocityX = getDragFlingVelocityX();
            int dragFlingVelocityY = getDragFlingVelocityY();
            Ai.c cVar = aVar.f1019n;
            if (cVar != null) {
                if (Ai.c.f1022l) {
                    StringBuilder sbB = C0589l2.b(dragFlingVelocityX, dragFlingVelocityY, "calculateSpeed---> velocityX:", " velocityY:", " isTouch:");
                    sbB.append(cVar.d);
                    Log.d("MiMotionHelper", sbB.toString());
                }
                if (cVar.d) {
                    i12 = cVar.f1023a[0];
                } else {
                    int iMax = Math.max(Math.abs(dragFlingVelocityX), Math.abs(dragFlingVelocityY));
                    i12 = cVar.f1023a[r1.length - 1];
                    if (!cVar.f1025f || cVar.e) {
                        i12 = cVar.f1027h;
                    } else if (iMax != 0) {
                        int i13 = 0;
                        while (true) {
                            int[] iArr = cVar.b;
                            if (i13 >= iArr.length) {
                                break;
                            }
                            if (iMax > iArr[i13]) {
                                i12 = cVar.f1023a[i13];
                                break;
                            }
                            i13++;
                        }
                        int i14 = cVar.f1027h;
                        if (i12 >= i14) {
                            int[] iArr2 = cVar.f1023a;
                            if (i14 == iArr2[iArr2.length - 1] && i12 == iArr2[0]) {
                                cVar.f1027h = i12;
                            }
                        }
                    }
                }
                cVar.f1028i.post(new Ai.b(cVar, i12, 0));
            } else if (aVar.f1009a && ((i10 != 0 || i11 != 0) && !aVar.b)) {
                int iMax2 = Math.max(Math.abs(i10), Math.abs(i11));
                int i15 = Ai.a.f1006p[r2.length - 1];
                if (!aVar.e || aVar.f1015j) {
                    i15 = -1;
                    if (i15 != -1) {
                        aVar.a(i15, false);
                    }
                } else {
                    if (iMax2 != 0) {
                        if (aVar.f1011f == 0) {
                            aVar.f1014i = 0L;
                            aVar.f1012g = System.currentTimeMillis();
                        }
                        int i16 = aVar.f1011f + 1;
                        aVar.f1011f = i16;
                        aVar.f1014i += (long) iMax2;
                        if (i16 >= 3) {
                            int iAbs = Math.abs(Math.round(aVar.f1014i / ((System.currentTimeMillis() - aVar.f1012g) / 1000.0f)));
                            aVar.f1011f = 0;
                            int i17 = 0;
                            while (true) {
                                int[] iArr3 = Ai.a.f1007q;
                                if (i17 >= iArr3.length) {
                                    break;
                                }
                                if (iAbs > iArr3[i17]) {
                                    i15 = Ai.a.f1006p[i17];
                                    break;
                                }
                                i17++;
                            }
                            int i18 = aVar.f1013h;
                            if (i15 >= i18) {
                                int[] iArr4 = Ai.a.f1006p;
                                if (i18 != iArr4[iArr4.length - 1] || i15 != iArr4[0]) {
                                }
                            }
                            aVar.f1013h = i15;
                        }
                    }
                    if (i15 != -1) {
                    }
                }
            }
        }
        super.onScrolled(i10, i11);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public RecyclerView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.recyclerViewStyle);
    }

    public RecyclerView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        setItemAnimator(new MiuiDefaultItemAnimator());
        if (Build.VERSION.SDK_INT > 30) {
            this.mGetSpeedForDynamicRefreshRate = new Ai.a(this);
        } else {
            this.mGetSpeedForDynamicRefreshRate = null;
        }
    }
}
