package A;

import Bf.InterfaceC0749b;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.text.TextUtils;
import com.android.camera.log.Log;
import com.faceunity.toolbox.utils.FULogger;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import ef.C2271b;
import h8.InterfaceC2691b;
import hg.C2718b;
import java.lang.reflect.Method;
import java.util.Collection;
import m6.C2960b;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class M2 implements Ad.e, InterfaceC2691b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile float f108a;
    public static String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f109c;

    public static boolean b(String str) {
        return str == null || str.length() == 0;
    }

    public static void c(Throwable th2, Throwable exception) {
        kotlin.jvm.internal.l.f(th2, "<this>");
        kotlin.jvm.internal.l.f(exception, "exception");
        if (th2 != exception) {
            C2271b.f21688a.a(th2, exception);
        }
    }

    public static final Cf.h e(Cf.h first, Cf.h second) {
        kotlin.jvm.internal.l.f(first, "first");
        kotlin.jvm.internal.l.f(second, "second");
        return first.isEmpty() ? second : second.isEmpty() ? first : new Cf.k(first, second);
    }

    public static boolean f(InterfaceC0749b callableMemberDescriptor) {
        kotlin.jvm.internal.l.f(callableMemberDescriptor, "callableMemberDescriptor");
        if (!Kf.j.d.contains(callableMemberDescriptor.getName())) {
            return false;
        }
        if (!Xe.u.O(Kf.j.f4459c, C2718b.c(callableMemberDescriptor)) || !callableMemberDescriptor.e().isEmpty()) {
            if (!yf.j.z(callableMemberDescriptor)) {
                return false;
            }
            Collection<? extends InterfaceC0749b> overriddenDescriptors = callableMemberDescriptor.k();
            kotlin.jvm.internal.l.e(overriddenDescriptors, "overriddenDescriptors");
            Collection<? extends InterfaceC0749b> collection = overriddenDescriptors;
            if (collection.isEmpty()) {
                return false;
            }
            for (InterfaceC0749b it : collection) {
                kotlin.jvm.internal.l.e(it, "it");
                if (f(it)) {
                }
            }
            return false;
        }
        return true;
    }

    public static void g(String str, String str2) {
        Log.i(str, str2, new Object[0]);
    }

    public static boolean h() {
        return f109c > 0 || (f108a >= 0.0f && !TextUtils.isEmpty(b));
    }

    public static void i(ValueAnimator valueAnimator) {
        try {
            Method method = ValueAnimator.class.getMethod("overrideDurationScale", Float.TYPE);
            method.setAccessible(true);
            method.invoke(valueAnimator, Float.valueOf(1.0f));
        } catch (Exception unused) {
        }
    }

    public static void j(String str) {
        if (h()) {
            android.util.Log.d("AutoDensity", str);
        }
    }

    public static String k(Rect rect) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(TtmlNode.LEFT, rect.left);
            jSONObject.put("top", rect.top);
            jSONObject.put(TtmlNode.RIGHT, rect.right);
            jSONObject.put("bottom", rect.bottom);
            return jSONObject.toString();
        } catch (JSONException unused) {
            return "";
        }
    }

    @Override // Ad.e
    public void a(String path) {
        kotlin.jvm.internal.l.f(path, "path");
    }

    @Override // h8.InterfaceC2691b
    public C2960b d(int i10) {
        if (i10 == 12) {
            return new C2960b();
        }
        return null;
    }

    @Override // Ad.e
    public void onError(String str) {
        FULogger.e("KIT_EditorViewModel", new Vb.c(str, 1));
    }
}
