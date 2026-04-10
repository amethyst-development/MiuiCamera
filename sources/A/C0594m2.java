package A;

import android.os.Bundle;
import androidx.constraintlayout.core.state.Interpolator;
import androidx.constraintlayout.core.state.Transition;
import androidx.fragment.app.Fragment;
import com.android.camera.R;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.DeviceInfo;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import com.google.android.exoplayer2.trackselection.TrackSelectionOverride;
import com.google.android.exoplayer2.util.Consumer;
import java.util.ArrayList;
import java.util.HashMap;
import r2.C3211a;
import r2.g;

/* JADX INFO: renamed from: A.m2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0594m2 implements Interpolator, g.b, Bundleable.Creator, Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f339a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [androidx.constraintlayout.core.state.Transition.getInterpolator(int, java.lang.String):androidx.constraintlayout.core.state.Interpolator, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getCustomShutterItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getFriendModeItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getNewMacroModeItemBuilder():r2.g$a, com.google.android.exoplayer2.DeviceInfo.<clinit>():void, com.google.android.exoplayer2.trackselection.TrackSelectionOverride.<clinit>():void] */
    public /* synthetic */ C0594m2(int i10) {
        this.f339a = i10;
    }

    public static int a(int i10, int i11, int i12) {
        return (Integer.hashCode(i10) + i11) * i12;
    }

    public static Boolean b(String str, boolean z4) {
        return Boolean.valueOf(Z.a.f().g(str, z4));
    }

    public static String c(long j10, String str, StringBuilder sb2) {
        sb2.append(str);
        sb2.append(j10);
        return sb2.toString();
    }

    public static String d(long j10, StringBuilder sb2) {
        sb2.append(System.currentTimeMillis() - j10);
        return sb2.toString();
    }

    public static String e(Object obj, String str) {
        return str + obj;
    }

    public static String f(String str, Fragment fragment, String str2) {
        return str + fragment + str2;
    }

    public static String g(StringBuilder sb2, String str, float f10) {
        sb2.append(f10);
        sb2.append(str);
        return sb2.toString();
    }

    public static String h(StringBuilder sb2, String str, int i10) {
        sb2.append(Integer.toHexString(i10));
        sb2.append(str);
        return sb2.toString();
    }

    public static String i(ArrayList arrayList, StringBuilder sb2) {
        sb2.append(arrayList.size());
        return sb2.toString();
    }

    public static StringBuffer j(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        return stringBuffer;
    }

    public static void k(int i10, String str, String str2) {
        Log.v(str2, str + i10);
    }

    public static void l(int i10, HashMap map, String str, int i11, String str2) {
        map.put(str, Integer.valueOf(i10));
        map.put(str2, Integer.valueOf(i11));
    }

    public static void m(Exception exc, StringBuilder sb2, String str) {
        sb2.append(exc.toString());
        android.util.Log.e(str, sb2.toString());
    }

    public static void n(String str, String str2, String str3) {
        com.google.android.exoplayer2.util.Log.w(str3, str + str2);
    }

    public static void o(g.a aVar, g.a aVar2, ArrayList arrayList) {
        aVar.getClass();
        arrayList.add(new r2.g(aVar2));
    }

    @Override // com.google.android.exoplayer2.util.Consumer
    public void accept(Object obj) {
        ((DrmSessionEventListener.EventDispatcher) obj).drmKeysRemoved();
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.exoplayer2.DeviceInfo.a(android.os.Bundle):com.google.android.exoplayer2.DeviceInfo */
    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.exoplayer2.trackselection.TrackSelectionOverride.a(android.os.Bundle):com.google.android.exoplayer2.trackselection.TrackSelectionOverride */
    @Override // com.google.android.exoplayer2.Bundleable.Creator
    public Bundleable fromBundle(Bundle bundle) {
        switch (this.f339a) {
            case 16:
                return DeviceInfo.lambda$static$0(bundle);
            default:
                return TrackSelectionOverride.lambda$static$0(bundle);
        }
    }

    @Override // androidx.constraintlayout.core.state.Interpolator
    public float getInterpolation(float f10) {
        return Transition.lambda$getInterpolator$5(f10);
    }

    @Override // r2.g.b
    public C3211a updateResource(int i10) {
        switch (this.f339a) {
            case 13:
                return TopConfigItemUtil.getNewMacroModeItemBuilder$lambda$279(i10);
            case 14:
                return TopConfigItemUtil.getCustomShutterItemBuilder$lambda$137(i10);
            case 15:
                return TopConfigItemUtil.getFriendModeItemBuilder$lambda$179(i10);
            default:
                boolean zK = com.android.camera.data.data.o.K();
                C3211a c3211a = new C3211a();
                c3211a.f27802a = R.drawable.ic_vector_config_straighten_top_mm;
                c3211a.b = R.raw.extra_anim_gradienter_top_mm;
                c3211a.f27803c = R.string.fdg;
                c3211a.f27804f = null;
                c3211a.f27805g = zK;
                c3211a.f27806h = true;
                c3211a.f27807i = null;
                c3211a.d = -1;
                c3211a.e = null;
                c3211a.f27808j = false;
                c3211a.f27809k = true;
                return c3211a;
        }
    }
}
