package O5;

import A.O;
import android.util.Size;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.math.MathUtils;
import com.android.camera.log.Log;
import java.util.LinkedHashMap;
import miuix.animation.Folme;
import miuix.animation.base.AnimConfig;
import miuix.animation.utils.VelocityMonitor;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public final class h implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5996a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f5997c;

    public h(k kVar) {
        this.f5997c = kVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0289 A[ORIG_RETURN, RETURN] */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int iC;
        boolean z4;
        String str;
        int rawX = (int) motionEvent.getRawX();
        int rawY = (int) motionEvent.getRawY();
        int action = motionEvent.getAction();
        k kVar = this.f5997c;
        if (action == 0) {
            c cVar = kVar.f6018v;
            cVar.f5984g = true;
            cVar.f5989l.clear();
            this.f5996a = rawX;
            this.b = rawY;
            return true;
        }
        if (action != 1) {
            if (action == 2) {
                if (!kVar.f6018v.f5984g) {
                    return false;
                }
                int i10 = rawX - this.f5996a;
                int i11 = rawY - this.b;
                int translationX = (int) (view.getTranslationX() + i10);
                int translationY = (int) (view.getTranslationY() + i11);
                c cVar2 = kVar.f6018v;
                cVar2.getClass();
                Log.d("RegionHelper", "updateTranslation " + translationX + " " + translationY, new Object[0]);
                cVar2.f5981a = translationX;
                int i12 = c.f5979m;
                cVar2.d = MathUtils.clamp(translationY, 0 - i12, cVar2.e + i12);
                float f10 = (float) cVar2.f5981a;
                View view2 = cVar2.f5986i;
                view2.setTranslationX(f10);
                view2.setTranslationY(cVar2.d);
                cVar2.f5989l.update(cVar2.f5981a, cVar2.d);
                Folme.useValue("TARGET_X").setFlags(1L).setTo("TARGET_X_TAG", Integer.valueOf(cVar2.f5981a));
                Folme.useValue("TARGET_Y").setFlags(1L).setTo("TARGET_Y_TAG", Integer.valueOf(cVar2.d));
                this.f5996a = rawX;
                this.b = rawY;
                return true;
            }
            if (action != 3) {
                return false;
            }
        }
        c cVar3 = kVar.f6018v;
        if (!cVar3.f5984g) {
            return false;
        }
        cVar3.f5984g = false;
        VelocityMonitor velocityMonitor = cVar3.f5989l;
        float velocity = velocityMonitor.getVelocity(0);
        float velocity2 = velocityMonitor.getVelocity(1);
        int iM = cVar3.f5988k ? C3290b.m(false) : 0;
        int i13 = cVar3.f5981a;
        int i14 = cVar3.b - iM;
        int i15 = c.f5979m;
        Size size = cVar3.f5985h;
        if (i13 < (i14 - i15) - (size.getWidth() / 3)) {
            iC = ((cVar3.b - iM) - (i15 * 2)) - size.getWidth();
        } else {
            if (cVar3.f5981a <= (size.getWidth() / 3) + i15 + iM) {
                iC = (velocity <= 2000.0f && (velocity < -2000.0f || cVar3.f5981a < cVar3.f5982c)) ? cVar3.b : 0;
                z4 = false;
                int i16 = velocity2 <= 2000.0f ? cVar3.e : (velocity2 >= -2000.0f && cVar3.d >= cVar3.f5983f) ? cVar3.e : 0;
                Log.d("RegionHelper", O.c(K2.j.j("moveToEdge mSpeedX: ", velocity, ", mSpeedY: ", velocity2, ", destX: "), iC, i16, ", destY: "), new Object[0]);
                str = (iC == 0 || i16 != 0) ? (iC == 0 || i16 <= 0) ? (iC < 0 || i16 != 0) ? (iC < 0 || i16 <= 0) ? null : "LEFT_BOTTOM" : "LEFT_TOP" : "RIGHT_BOTTOM" : "RIGHT_TOP";
                if (str != null) {
                    Ib.i iVar = new Ib.i();
                    iVar.f3746a = "key_zoom_map";
                    Ib.g gVar = new Ib.g();
                    gVar.f3742a = new LinkedHashMap();
                    gVar.b = new LinkedHashMap();
                    gVar.e = new LinkedHashMap();
                    iVar.b = gVar;
                    iVar.c(str, "attr_zoom_map_move_window");
                    iVar.d();
                }
                Folme.useValue("TARGET_X").setFlags(1L).setTo("TARGET_X_TAG", Integer.valueOf(cVar3.f5981a)).to("TARGET_X_TAG", Integer.valueOf(iC), new AnimConfig().setEase(-2, 0.7f, 0.5f).addListeners(new a(0, cVar3, Boolean.valueOf(z4))));
                Folme.useValue("TARGET_Y").setFlags(1L).setTo("TARGET_Y_TAG", Integer.valueOf(cVar3.d)).to("TARGET_Y_TAG", Integer.valueOf(i16), new AnimConfig().setEase(-2, 0.7f, 0.5f).addListeners(new b(cVar3)));
                if (z4) {
                    return true;
                }
                Ib.i iVar2 = new Ib.i();
                iVar2.f3746a = "key_zoom_map";
                Ib.g gVar2 = new Ib.g();
                gVar2.f3742a = new LinkedHashMap();
                gVar2.b = new LinkedHashMap();
                gVar2.e = new LinkedHashMap();
                iVar2.b = gVar2;
                iVar2.c("value_zoom_map_remove_window", "attr_operate_state");
                iVar2.d();
                Log.d("ZoomMap", "hidden pip window", new Object[0]);
                kVar.f6019w.set(true);
                kVar.f6006j.set(false);
                return true;
            }
            iC = K2.j.c(i15, 2, size.getWidth(), iM);
        }
        z4 = true;
        if (velocity2 <= 2000.0f) {
        }
        Log.d("RegionHelper", O.c(K2.j.j("moveToEdge mSpeedX: ", velocity, ", mSpeedY: ", velocity2, ", destX: "), iC, i16, ", destY: "), new Object[0]);
        if (iC == 0) {
        }
        if (str != null) {
        }
        Folme.useValue("TARGET_X").setFlags(1L).setTo("TARGET_X_TAG", Integer.valueOf(cVar3.f5981a)).to("TARGET_X_TAG", Integer.valueOf(iC), new AnimConfig().setEase(-2, 0.7f, 0.5f).addListeners(new a(0, cVar3, Boolean.valueOf(z4))));
        Folme.useValue("TARGET_Y").setFlags(1L).setTo("TARGET_Y_TAG", Integer.valueOf(cVar3.d)).to("TARGET_Y_TAG", Integer.valueOf(i16), new AnimConfig().setEase(-2, 0.7f, 0.5f).addListeners(new b(cVar3)));
        if (z4) {
        }
    }
}
