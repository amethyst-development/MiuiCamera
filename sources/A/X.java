package A;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.PowerManager;
import android.os.SystemClock;
import android.view.View;
import androidx.constraintlayout.core.state.Interpolator;
import androidx.constraintlayout.core.state.Transition;
import com.android.camera.R;
import com.android.camera.guide.DualScreenManager;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.StarRating;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.continuity.netbus.c;
import com.xiaomi.continuity.netbus.d;
import java.io.IOException;
import r2.C3211a;
import r2.g;
import s5.C3316a;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class X implements Interpolator, C3316a.b, z.e, g.b, Bundleable.Creator, DualScreenManager.a, d.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f207a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [androidx.constraintlayout.core.state.Transition.getInterpolator(int, java.lang.String):androidx.constraintlayout.core.state.Interpolator, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getLoficItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getWatermarkItemBuilder():r2.g$a, com.google.android.exoplayer2.StarRating.<clinit>():void, com.xiaomi.continuity.netbus.NetBusManager.<init>(android.content.Context):void] */
    public /* synthetic */ X(int i10) {
        this.f207a = i10;
    }

    public static float e(float f10, float f11, float f12, float f13) {
        return ((f10 - f11) / f12) + f13;
    }

    public static int f(int i10) {
        return Global.getApplication().getResources().getDimensionPixelSize(i10);
    }

    public static String g(int i10, int i11, String str, String str2, String str3) {
        return str + i10 + str2 + i11 + str3;
    }

    public static String h(IOException iOException, StringBuilder sb2) {
        sb2.append(iOException.getMessage());
        return sb2.toString();
    }

    public static String i(String str, String str2, String str3) {
        StringBuffer stringBuffer = new StringBuffer(str);
        stringBuffer.append(str2);
        stringBuffer.append(str3);
        return stringBuffer.toString();
    }

    public static String j(Throwable th2, StringBuilder sb2) {
        sb2.append(th2.getMessage());
        return sb2.toString();
    }

    public static void k(int i10, String str, String str2) {
        LogU.i(str2, str + i10);
    }

    public static void l(Class cls, StringBuffer stringBuffer, String str) {
        stringBuffer.append(cls.getName());
        stringBuffer.append(str);
    }

    public static void m(Class cls, StringBuilder sb2, String str) {
        sb2.append(cls.getName());
        sb2.append(str);
    }

    public static void n(StringBuilder sb2, String str, String str2, String str3) {
        sb2.append(str);
        sb2.append(str2);
        sb2.append(str3);
    }

    public static void o(StringBuilder sb2, String str, String str2, String str3, String str4) {
        sb2.append(str);
        sb2.append(str2);
        sb2.append(str3);
        sb2.append(str4);
    }

    @Override // s5.C3316a.b
    public void a(View view) {
        M.i.f(view, null);
    }

    @Override // com.xiaomi.continuity.netbus.d.b
    public Object asInterface(IBinder iBinder) {
        int i10 = c.a.f18663a;
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.xiaomi.continuity.netbus.INetBusService");
        if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof com.xiaomi.continuity.netbus.c)) {
            return (com.xiaomi.continuity.netbus.c) iInterfaceQueryLocalInterface;
        }
        c.a.C0268a c0268a = new c.a.C0268a();
        c0268a.f18664a = iBinder;
        return c0268a;
    }

    @Override // com.android.camera.guide.DualScreenManager.a
    public void b() {
        Log.d("DualScreenManager", "handleAuthorizeListener", new Object[0]);
        G0.b.b.a().a("goMainScreen", true);
        PowerManager powerManager = (PowerManager) Global.getContext().getSystemService("power");
        try {
            Class<?> cls = powerManager.getClass();
            Class cls2 = Long.TYPE;
            Class cls3 = Integer.TYPE;
            Ci.a.e(cls, powerManager, "wakeUp", new Class[]{cls2, cls3, String.class, cls3}, Long.valueOf(SystemClock.uptimeMillis()), 2, "rearDisplayPreview", 0);
        } catch (Exception e) {
            Log.e("Fw36ReflectionUtil", W.d(e, "reflect exception: "), new Object[0]);
        }
        DualScreenManager.f(0, false);
    }

    @Override // z.e
    public Object d(z.b bVar) {
        return new PorterDuffColorFilter(com.android.camera.data.data.o.x(), PorterDuff.Mode.SRC_ATOP);
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.exoplayer2.StarRating.b(android.os.Bundle):com.google.android.exoplayer2.StarRating */
    @Override // com.google.android.exoplayer2.Bundleable.Creator
    public Bundleable fromBundle(Bundle bundle) {
        return StarRating.fromBundle(bundle);
    }

    @Override // androidx.constraintlayout.core.state.Interpolator
    public float getInterpolation(float f10) {
        return Transition.lambda$getInterpolator$4(f10);
    }

    @Override // r2.g.b
    public C3211a updateResource(int i10) {
        switch (this.f207a) {
            case 10:
                return TopConfigItemUtil.getWatermarkItemBuilder$lambda$500(i10);
            case 11:
                return TopConfigItemUtil.getLoficItemBuilder$lambda$287(i10);
            default:
                c4.j jVar = c4.i.f11670a;
                int iG = jVar.G();
                int iA = jVar.A(com.android.camera.data.data.v.P(i10));
                boolean zP = com.android.camera.data.data.v.P(i10);
                C3211a c3211a = new C3211a();
                c3211a.f27802a = iG;
                c3211a.b = iA;
                c3211a.f27803c = R.string.fdh;
                c3211a.f27804f = null;
                c3211a.f27805g = zP;
                c3211a.f27806h = true;
                c3211a.f27807i = null;
                c3211a.d = -1;
                c3211a.e = null;
                c3211a.f27808j = false;
                c3211a.f27809k = true;
                return c3211a;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A.f.run():void] */
    public /* synthetic */ X(DualScreenManager dualScreenManager) {
        this.f207a = 13;
    }
}
