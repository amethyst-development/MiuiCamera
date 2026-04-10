package s8;

import E2.x;
import Xe.k;
import android.app.Application;
import android.content.res.Resources;
import androidx.annotation.RestrictTo;
import com.android.camera.CameraAppImpl;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.Set;
import kotlin.jvm.internal.l;
import r8.C3229a;

/* JADX INFO: renamed from: s8.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class C3320a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Set<Integer> f28293a;
    public static Set<Integer> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Application f28294c;

    static {
        CameraAppImpl cameraAppImpl = x.f2128a;
        if (cameraAppImpl != null) {
            f28294c = cameraAppImpl;
        } else {
            l.n(MimeTypes.BASE_TYPE_APPLICATION);
            throw null;
        }
    }

    public static final Set<Integer> a(Resources resources) {
        l.f(resources, "resources");
        Set<Integer> set = b;
        if (set != null) {
            return set;
        }
        int[] intArray = resources.getIntArray(C3229a.magic_resource_white_list);
        l.e(intArray, "getIntArray(...)");
        Set<Integer> setU = k.U(intArray);
        b = setU;
        return setU;
    }

    public static final Set<Integer> b(Resources resources) {
        l.f(resources, "resources");
        Set<Integer> set = f28293a;
        if (set != null) {
            return set;
        }
        int[] intArray = resources.getIntArray(C3229a.magic_string_white_list);
        l.e(intArray, "getIntArray(...)");
        Set<Integer> setU = k.U(intArray);
        f28293a = setU;
        return setU;
    }
}
