package N0;

import A.C0561g;
import A.C0627t1;
import A3.C0;
import A3.C0665b0;
import A3.C0737w0;
import L0.C0921m;
import L0.EnumC0933z;
import L0.F;
import L0.InterfaceC0915g;
import L0.X;
import N0.c;
import N0.h;
import S3.g;
import V3.G;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.widget.ExploreByTouchHelper;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.faceunity.core.camera.FUCameraConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;
import s0.C3290b;
import s0.C3294f;
import s0.C3299k;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
@JacocoForceIgnore
public final class g extends ExploreByTouchHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5588a;
    public final Point b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f5589c;
    public c.a d;

    public g(@NonNull c cVar) {
        super(cVar);
        this.b = new Point();
        this.f5589c = cVar;
    }

    public static F a() {
        return (F) g.a.f8386a.d(G.class).map(new C0737w0(7)).map(new C0(3)).orElse(null);
    }

    public static Optional b() {
        return g.a.f8386a.d(G.class).map(new C0737w0(7)).map(new C0665b0(6)).map(new C0561g(6));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    @Override // androidx.customview.widget.ExploreByTouchHelper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int getVirtualViewAt(float f10, float f11) {
        int i10;
        Point point = this.b;
        point.set((int) f10, (int) f11);
        int rotation = this.f5589c.getDisplay().getRotation();
        if (rotation == 0) {
            i10 = 0;
        } else if (rotation == 1) {
            i10 = 90;
        } else if (rotation == 2) {
            i10 = 180;
        } else if (rotation == 3) {
            i10 = FUCameraConstants.FRONT_CAMERA_ORIENTATION;
        }
        final Point pointG = X.g(point, i10);
        C3593b.C0436b.f29857a.n0();
        if (!b().isPresent()) {
            return 0;
        }
        ArrayList arrayList = (ArrayList) b().get();
        Optional optionalFindAny = arrayList.stream().filter(new Predicate() { // from class: N0.d
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                this.f5584a.getClass();
                Rect rectI = ((InterfaceC0915g) obj).i(g.a());
                if (rectI != null) {
                    Point point2 = pointG;
                    if (rectI.contains(point2.x, point2.y)) {
                        return true;
                    }
                }
                return false;
            }
        }).findAny();
        if (optionalFindAny.isPresent()) {
            EnumC0933z enumC0933zC = ((InterfaceC0915g) optionalFindAny.get()).c();
            int iOrdinal = ((InterfaceC0915g) optionalFindAny.get()).q().ordinal();
            if (iOrdinal == 1) {
                this.f5588a = 0;
            } else if (iOrdinal != 6) {
                this.f5588a = enumC0933zC != EnumC0933z.b ? 4 : 3;
            } else {
                this.f5588a = 5;
            }
        } else {
            this.f5588a = ((Integer) arrayList.stream().filter(new C0921m(pointG, 1)).findFirst().map(new C0627t1(5)).orElse(0)).intValue();
        }
        return this.f5588a;
    }

    @Override // androidx.customview.widget.ExploreByTouchHelper
    public final void getVisibleVirtualViews(List<Integer> list) {
        h hVarA = h.d.a();
        if (hVarA != null) {
            list.clear();
            if (hVarA.f5590a) {
                if (hVarA.b) {
                    list.add(1);
                    list.add(5);
                    list.add(2);
                    return;
                } else {
                    list.add(2);
                    list.add(5);
                    list.add(1);
                    return;
                }
            }
            if (hVarA.b) {
                list.add(1);
                list.add(3);
                list.add(2);
                list.add(4);
                return;
            }
            list.add(2);
            list.add(4);
            list.add(1);
            list.add(3);
        }
    }

    @Override // androidx.customview.widget.ExploreByTouchHelper
    public final boolean onPerformActionForVirtualView(int i10, int i11, @Nullable Bundle bundle) {
        h hVarA = h.d.a();
        if (i11 == 16 && hVarA != null) {
            if (i10 == 3 || i10 == 4) {
                hVarA.f5590a = true;
                hVarA.b = i10 == 3;
            } else if (i10 == 5) {
                hVarA.f5590a = false;
            }
            Point point = this.b;
            PointF pointF = new PointF(point);
            MotionEvent motionEventObtain = MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis() + 100, 0, pointF.x, pointF.y, 0);
            this.d.n(motionEventObtain);
            motionEventObtain.recycle();
            PointF pointF2 = new PointF(point);
            MotionEvent motionEventObtain2 = MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis() + 100, 1, pointF2.x, pointF2.y, 0);
            this.d.n(motionEventObtain2);
            motionEventObtain2.recycle();
            sendEventForVirtualView(i10, 65536);
            this.f5589c.sendAccessibilityEvent(2048);
            sendEventForVirtualView(-1, 32768);
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.n0();
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f4  */
    @Override // androidx.customview.widget.ExploreByTouchHelper
    @JacocoForceIgnore
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onPopulateNodeForVirtualView(int i10, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        Rect rect;
        int i11;
        boolean zO0;
        String string;
        Rect rect2 = new Rect();
        rect2.setEmpty();
        h.a aVar = h.d;
        c cVar = this.f5589c;
        if (i10 == 0) {
            rect2.set(0, 0, 0, 0);
        } else {
            boolean z4 = C3593b.f29847h;
            C3593b c3593b = C3593b.C0436b.f29857a;
            c3593b.n0();
            if (i10 == 3 || i10 == 4 || i10 == 5) {
                Optional optionalFlatMap = b().flatMap(new e(i10, 0));
                if (optionalFlatMap.isPresent()) {
                    h hVarA = aVar.a();
                    if (((InterfaceC0915g) optionalFlatMap.get()).i(a()) != null) {
                        rect2.set(((InterfaceC0915g) optionalFlatMap.get()).i(a()));
                        if (hVarA != null && ((hVarA.b && i10 == 3 && ((InterfaceC0915g) optionalFlatMap.get()).c() == EnumC0933z.b) || (!hVarA.b && i10 == 3 && ((InterfaceC0915g) optionalFlatMap.get()).c() == EnumC0933z.f4625a))) {
                            hVarA.f5591c = rect2;
                        }
                    } else if (hVarA != null && (rect = hVarA.f5591c) != null) {
                        rect2.set(rect);
                    }
                }
            } else {
                b().ifPresent(new f(i10, rect2));
            }
            if (rect2.isEmpty()) {
                rect2.set(0, 0, 0, 0);
            } else {
                int rotation = cVar.getDisplay().getRotation();
                if (rotation == 0) {
                    i11 = 0;
                    zO0 = c3593b.o0();
                    boolean z7 = C3294f.z();
                    if (zO0) {
                        rect2 = z7 ? C3299k.d(C3290b.g(5), rect2, i11) : new Rect(rect2);
                    } else {
                        Ec.a.m();
                        rect2 = C3299k.d(C3294f.h(1), rect2, i11);
                    }
                } else {
                    if (rotation == 1) {
                        i11 = 90;
                    } else if (rotation == 2) {
                        i11 = 180;
                    } else if (rotation == 3) {
                        i11 = FUCameraConstants.FRONT_CAMERA_ORIENTATION;
                    }
                    zO0 = c3593b.o0();
                    boolean z72 = C3294f.z();
                    if (zO0) {
                    }
                }
            }
        }
        accessibilityNodeInfoCompat.setBoundsInParent(rect2);
        if (i10 == 0) {
            string = "";
        } else {
            boolean z10 = C3593b.f29847h;
            C3593b.C0436b.f29857a.n0();
            if (i10 == 1) {
                string = cVar.getResources().getString(R.string.etn);
            } else if (i10 == 2) {
                string = cVar.getResources().getString(R.string.etq);
            } else if (i10 == 3) {
                string = cVar.getResources().getString(R.string.etn) + cVar.getResources().getString(R.string.etp);
            } else if (i10 == 4) {
                string = cVar.getResources().getString(R.string.etq) + cVar.getResources().getString(R.string.etp);
            } else if (i10 == 5) {
                h hVarA2 = aVar.a();
                if (hVarA2 == null) {
                    string = cVar.getResources().getString(R.string.etr);
                } else if (hVarA2.b) {
                    string = cVar.getResources().getString(R.string.etn) + cVar.getResources().getString(R.string.etr);
                } else {
                    string = cVar.getResources().getString(R.string.etq) + cVar.getResources().getString(R.string.etr);
                }
            }
        }
        accessibilityNodeInfoCompat.setContentDescription(string);
        if (i10 == 3 || i10 == 4 || i10 == 5) {
            accessibilityNodeInfoCompat.addAction(16);
            accessibilityNodeInfoCompat.setClickable(true);
        }
        if (accessibilityNodeInfoCompat.getText() == null && accessibilityNodeInfoCompat.getContentDescription() == null) {
            accessibilityNodeInfoCompat.setText("");
            accessibilityNodeInfoCompat.setContentDescription("");
        }
        Rect rect3 = new Rect();
        accessibilityNodeInfoCompat.getBoundsInParent(rect3);
        if (rect3.equals(new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE))) {
            accessibilityNodeInfoCompat.setBoundsInParent(new Rect(0, 0, 0, 0));
        }
        accessibilityNodeInfoCompat.getBoundsInParent(rect3);
    }
}
