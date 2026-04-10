package s5;

import A.C0586l;
import A.C0611q;
import A.C0613q1;
import A.C0627t1;
import A.J;
import A.O0;
import A3.C0665b0;
import A3.C0714o0;
import A3.C0738w1;
import A3.E1;
import A3.Q1;
import A3.V;
import O1.C0969c;
import P5.C0998h;
import S3.g;
import V3.D0;
import a2.t;
import aa.C1170a;
import android.view.GestureDetector;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import com.android.camera.data.data.j;
import com.android.camera.fragment.top.C1537y;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.ui.x0;
import com.android.camera2.compat.theme.custom.mm.top.C1604e0;
import com.android.camera2.compat.theme.custom.mm.top.k1;
import e0.o;
import e0.q;
import i2.C2748d;
import java.util.Optional;
import m2.C2944b;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends GestureDetector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f28274a = 0;
    public static boolean b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f28275c = false;

    public static class a extends GestureDetector.SimpleOnGestureListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f28276a;

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onDown(MotionEvent motionEvent) {
            LogU.i("ZoomTogglePanelGestureDetector", "onGestureDown");
            Optional<U> map = a4.d.impl().map(new C0586l(26));
            Boolean bool = Boolean.FALSE;
            if (((Boolean) map.orElse(bool)).booleanValue()) {
                if (((Integer) a4.d.impl().map(new t(motionEvent, 3)).orElse(-1)).intValue() == -1) {
                    return false;
                }
                i.b = ((Boolean) a4.d.impl().map(new C0714o0(28)).orElse(bool)).booleanValue();
                i.f28275c = false;
                return true;
            }
            if (!((Boolean) a4.b.impl().map(new C0611q(14)).orElse(bool)).booleanValue() || !((Boolean) a4.b.impl().map(new J(24)).orElse(bool)).booleanValue()) {
                return super.onDown(motionEvent);
            }
            if (((Boolean) a4.b.impl().map(new Q1(motionEvent, 4)).orElse(bool)).booleanValue()) {
                a4.b.impl().map(new C1170a(motionEvent, 4));
            }
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
            LogU.i("ZoomTogglePanelGestureDetector", "onFling");
            a4.b.impl().map(new C1604e0(motionEvent2, 2));
            if (!this.f28276a) {
                return super.onFling(motionEvent, motionEvent2, f10, f11);
            }
            this.f28276a = false;
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final void onLongPress(MotionEvent motionEvent) {
            LogU.i("ZoomTogglePanelGestureDetector", "onLongPress");
            q qVarF = Z.a.f();
            int iB = qVarF.B(qVarF.f21573r);
            boolean z4 = !com.android.camera.data.data.h.Q0(iB) || C0998h.z1() || com.android.camera.data.data.h.R0(iB);
            Optional<U> map = a4.d.impl().map(new C0586l(26));
            Boolean bool = Boolean.FALSE;
            if (((Boolean) map.orElse(bool)).booleanValue() && z4 && ((Boolean) a4.d.impl().map(new o(4)).orElse(bool)).booleanValue() && ((Boolean) a4.d.impl().map(new C0627t1(28)).orElse(bool)).booleanValue() && i.b) {
                ((a4.d) g.a.f8386a.c(a4.d.class)).ya();
                i.f28274a = 1;
            }
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
            LogU.i("ZoomTogglePanelGestureDetector", "onScroll");
            q qVarF = Z.a.f();
            int iB = qVarF.B(qVarF.f21573r);
            Optional<U> map = a4.d.impl().map(new o(4));
            Boolean bool = Boolean.FALSE;
            boolean z4 = false;
            if (!((Boolean) map.orElse(bool)).booleanValue() && !((Boolean) a4.b.impl().map(new C0611q(14)).orElse(bool)).booleanValue()) {
                return false;
            }
            if ((((Boolean) a4.b.impl().map(new C0611q(14)).orElse(bool)).booleanValue() && !((Boolean) a4.b.impl().map(new J(24)).orElse(bool)).booleanValue() && (!((Boolean) a4.b.impl().map(new C2748d(4)).orElse(bool)).booleanValue() || !((Boolean) a4.b.impl().map(new C0665b0(26)).orElse(bool)).booleanValue())) || !((Boolean) a4.d.impl().map(new C0627t1(28)).orElse(bool)).booleanValue()) {
                return false;
            }
            boolean zR0 = i.b;
            q qVarF2 = Z.a.f();
            if (com.android.camera.data.data.h.Q0(qVarF2.B(qVarF2.f21573r)) && !C0998h.z1()) {
                zR0 = com.android.camera.data.data.h.R0(iB);
            }
            if (!Z3.a.i() || !j.V()) {
                zR0 = zR0 && !Z3.a.b();
            }
            if (((Boolean) a4.d.impl().map(new C0586l(26)).orElse(bool)).booleanValue() && !i.f28275c) {
                if (zR0 && ((a4.d) g.a.f8386a.c(a4.d.class)).ya()) {
                    z4 = true;
                }
                this.f28276a = z4;
                i.f28275c = z4;
                i.f28274a = 3;
            }
            a4.b.impl().map(new C0613q1(motionEvent2, 2));
            return this.f28276a;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onSingleTapUp(@NonNull MotionEvent motionEvent) {
            LogU.i("ZoomTogglePanelGestureDetector", "onSingleTapUp");
            Optional<U> map = a4.d.impl().map(new C0586l(26));
            Boolean bool = Boolean.FALSE;
            if (((Boolean) map.orElse(bool)).booleanValue()) {
                int iIntValue = ((Integer) a4.d.impl().map(new C1537y(motionEvent, 2)).orElse(-1)).intValue();
                if (iIntValue == -1) {
                    return false;
                }
                a4.d.impl().ifPresent(new O0(iIntValue, 3));
            } else if (((Boolean) a4.b.impl().map(new C0611q(14)).orElse(bool)).booleanValue() && ((Boolean) a4.b.impl().map(new J(24)).orElse(bool)).booleanValue()) {
                a4.b.impl().map(new K4.t(motionEvent, 4));
                if (((Boolean) a4.b.impl().map(new C0738w1(motionEvent, 4)).orElse(bool)).booleanValue()) {
                    return true;
                }
            }
            return super.onSingleTapUp(motionEvent);
        }
    }

    @Override // android.view.GestureDetector
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Optional<U> map = D0.impl().map(new V(22));
        Boolean bool = Boolean.FALSE;
        if (((Boolean) map.orElse(bool)).booleanValue()) {
            Log.d("ZoomTogglePanelGestureDetector", "onTouchEvent(): MoreModePopup isExpanded", new Object[0]);
            return false;
        }
        LogU.i("ZoomTogglePanelGestureDetector", "onTouchEvent(): event action = " + motionEvent.getAction() + ", mSlidePanelType = " + f28274a);
        if (((Boolean) a4.d.impl().map(new C0586l(26)).orElse(bool)).booleanValue()) {
            if (((Integer) a4.d.impl().map(new x0(motionEvent, 1)).orElse(-1)).intValue() == -1) {
                Log.d("ZoomTogglePanelGestureDetector", "onTouchEvent(): not in ZoomToggle region", new Object[0]);
                return false;
            }
            if (!((Boolean) a4.d.impl().map(new C2944b(2)).orElse(bool)).booleanValue()) {
                Log.d("ZoomTogglePanelGestureDetector", "onTouchEvent(): ZoomToggle isn't interactive", new Object[0]);
                return true;
            }
            int action = motionEvent.getAction();
            if (action == 0) {
                b = ((Boolean) a4.d.impl().map(new C0714o0(28)).orElse(bool)).booleanValue();
                f28275c = false;
            } else if (action == 1 || action == 3) {
                b = false;
                f28275c = false;
            }
        } else if (((Boolean) a4.b.impl().map(new C0611q(14)).orElse(bool)).booleanValue()) {
            f28275c = false;
            if (!((Boolean) a4.b.impl().map(new J(25)).orElse(bool)).booleanValue()) {
                if (!((Boolean) a4.b.impl().map(new C2748d(4)).orElse(bool)).booleanValue()) {
                    Log.d("ZoomTogglePanelGestureDetector", "onTouchEvent(): ZoomPanel isn't interactive", new Object[0]);
                    return true;
                }
                if (!((Boolean) a4.b.impl().map(new C0665b0(26)).orElse(bool)).booleanValue()) {
                    Log.d("ZoomTogglePanelGestureDetector", "onTouchEvent(): ZoomPanel isn't interactive in NonSAT zooming", new Object[0]);
                    return true;
                }
            }
            int action2 = motionEvent.getAction();
            if (action2 != 0) {
                if (action2 == 1) {
                    f28274a = 0;
                    b = false;
                    if (((Boolean) a4.b.impl().map(new J(24)).orElse(bool)).booleanValue()) {
                        a4.b.impl().map(new Ya.a(motionEvent, 2));
                        if (((Boolean) a4.b.impl().map(new C0969c(motionEvent, 5)).orElse(bool)).booleanValue()) {
                            return true;
                        }
                    }
                } else if (action2 == 2) {
                    int i10 = f28274a;
                    if (i10 == 1) {
                        a4.b.impl().map(new com.xiaomi.mimoji.common.module.g(motionEvent, 1));
                        return true;
                    }
                    if (i10 == 0 && !((Boolean) a4.b.impl().map(new k1(motionEvent, 4)).orElse(bool)).booleanValue()) {
                        return false;
                    }
                } else if (action2 == 3) {
                    b = false;
                }
            } else if (!((Boolean) a4.b.impl().map(new E1(motionEvent, 1)).orElse(bool)).booleanValue()) {
                return false;
            }
        }
        return super.onTouchEvent(motionEvent);
    }
}
