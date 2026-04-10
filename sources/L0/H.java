package L0;

import A.B2;
import android.graphics.Point;
import android.graphics.Rect;
import com.android.camera.log.Log;
import java.util.Collection;
import miuix.animation.Folme;
import miuix.animation.base.AnimConfig;
import miuix.animation.listener.TransitionListener;
import miuix.animation.listener.UpdateInfo;
import miuix.animation.utils.VelocityMonitor;
import s0.C3294f;

/* JADX INFO: loaded from: classes.dex */
public final class H {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f4508g = C3294f.b(4.364f);
    public I2.p e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final G f4509a = new G();
    public boolean b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f4510c = 0.0f;
    public float d = 0.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final VelocityMonitor f4511f = new VelocityMonitor();

    public class a extends TransitionListener {
        public a() {
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onUpdate(Object obj, Collection<UpdateInfo> collection) {
            int intValue = UpdateInfo.findByName(collection, "xSpeed_tag").getIntValue();
            G g2 = H.this.f4509a;
            synchronized (g2) {
                g2.f4506a = intValue;
            }
            H.this.e.b();
        }
    }

    public class b extends TransitionListener {
        public b() {
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onUpdate(Object obj, Collection<UpdateInfo> collection) {
            int intValue = UpdateInfo.findByName(collection, "ySpeed_tag").getIntValue();
            G g2 = H.this.f4509a;
            synchronized (g2) {
                g2.b = intValue;
            }
            H.this.e.b();
        }
    }

    public H(Rect rect) {
        Log.d("RegionHelper", B2.f(rect, "RegionHelper: "), new Object[0]);
        c(rect);
    }

    public final Rect a(A a10) {
        G g2 = this.f4509a;
        Rect rectA = g2.a();
        switch (a10.ordinal()) {
            case 1:
                Point pointB = g2.b();
                return new Rect(rectA.left + pointB.x, rectA.top + pointB.y, ((int) (rectA.width() * 0.3333f)) + rectA.left + pointB.x, ((int) (rectA.height() * 0.3333f)) + rectA.top + pointB.y);
            case 2:
                return new Rect((rectA.width() / 4) + rectA.left, (rectA.height() / 2) + rectA.top + 5, ((rectA.width() * 3) / 4) + rectA.left, rectA.height() + rectA.top);
            case 3:
                return new Rect((rectA.width() / 4) + rectA.left, rectA.top, ((rectA.width() * 3) / 4) + rectA.left, ((rectA.height() / 2) + rectA.top) - 5);
            case 4:
                int i10 = rectA.left;
                return new Rect(i10, rectA.top, rectA.width() + i10, (rectA.height() / 2) + rectA.top);
            case 5:
                return new Rect(rectA.left, (rectA.height() / 2) + rectA.top, rectA.width() + rectA.left, rectA.height() + rectA.top);
            case 6:
                return new Rect(rectA.left, rectA.top, rectA.width() + rectA.left, rectA.height() + rectA.top);
            default:
                int size = M0.f.f().f5072a.size();
                int i11 = size <= 8 ? 2 : 3;
                int i12 = a10.f4496a;
                int i13 = i12 - 20;
                int i14 = i13 / i11;
                int i15 = i13 % i11;
                boolean z4 = size == i12 + (-19);
                Rect rectA2 = g2.a();
                int iWidth = rectA2.width();
                int i16 = f4508g;
                int i17 = (iWidth - ((i11 - 1) * i16)) / i11;
                int i18 = (size - 1) / i11;
                int iHeight = (rectA2.height() - (i18 * i16)) / (i18 + 1);
                int i19 = (i15 * i17) + (i15 * i16) + rectA2.left;
                int i20 = (i14 * iHeight) + (i16 * i14) + rectA2.top;
                return z4 ? new Rect(i19, i20, rectA2.right, iHeight + i20) : new Rect(i19, i20, i17 + i19, iHeight + i20);
        }
    }

    public final void b() {
        Rect rect;
        float velocity = this.f4511f.getVelocity(0);
        float velocity2 = this.f4511f.getVelocity(1);
        Log.d("RegionHelper", "moveToEdge xSpeed: " + velocity + "ySpeed: " + velocity2, new Object[0]);
        G g2 = this.f4509a;
        synchronized (g2) {
            rect = new Rect(g2.d);
        }
        Point pointB = this.f4509a.b();
        int i10 = velocity > 2000.0f ? rect.right : (velocity <= -2000.0f || pointB.x < rect.centerX()) ? rect.left : rect.right;
        int i11 = velocity2 > 2000.0f ? rect.bottom : (velocity2 <= -2000.0f || pointB.y < rect.centerY()) ? rect.top : rect.bottom;
        Folme.useValue("xSpeed").setFlags(1L).setTo("xSpeed_tag", Integer.valueOf(pointB.x)).to("xSpeed_tag", Integer.valueOf(i10), new AnimConfig().setEase(-2, 0.7f, 0.5f).addListeners(new a()));
        Folme.useValue("ySpeed").setFlags(1L).setTo("ySpeed_tag", Integer.valueOf(pointB.y)).to("ySpeed_tag", Integer.valueOf(i11), new AnimConfig().setEase(-2, 0.7f, 0.5f).addListeners(new b()));
    }

    public final void c(Rect rect) {
        G g2 = this.f4509a;
        synchronized (g2) {
            g2.f4507c.set(rect);
        }
        G g10 = this.f4509a;
        synchronized (g10) {
            Rect rect2 = g10.d;
            int i10 = G.e;
            rect2.set(new Rect(i10, i10, (rect.width() - ((int) (rect.width() * 0.3333f))) - i10, (rect.height() - ((int) (rect.height() * 0.3333f))) - G.f4505f));
            if (g10.f4506a == 0) {
                g10.f4506a = g10.d.right;
            }
        }
    }
}
