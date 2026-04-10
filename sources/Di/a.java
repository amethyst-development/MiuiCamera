package Di;

import Fi.a;
import Ih.n;
import android.graphics.Point;
import android.util.Log;
import androidx.core.view.InputDeviceCompat;
import androidx.fragment.app.FragmentTransaction;

/* JADX INFO: loaded from: classes6.dex */
public final class a {
    public static int a(int i10, int i11) {
        if (i10 <= 640) {
            return 1;
        }
        if (i10 >= 960) {
            return 3;
        }
        return i11 > 550 ? 2 : 1;
    }

    public static a.C0037a b(n nVar) {
        a.C0037a c0037a = new a.C0037a();
        Point point = nVar.f3835c;
        c0037a.f2964c = point.x;
        c0037a.d = point.y;
        Point point2 = nVar.d;
        c0037a.e = point2.x;
        c0037a.f2965f = point2.y;
        c0037a.f2963a = nVar.f3836f;
        int i10 = nVar.f3837g;
        int i11 = 4103;
        if (i10 != 0) {
            switch (i10) {
                case FragmentTransaction.TRANSIT_FRAGMENT_OPEN /* 4097 */:
                    i11 = FragmentTransaction.TRANSIT_FRAGMENT_OPEN;
                    break;
                case InputDeviceCompat.SOURCE_TOUCHSCREEN /* 4098 */:
                    i11 = InputDeviceCompat.SOURCE_TOUCHSCREEN;
                    break;
                case FragmentTransaction.TRANSIT_FRAGMENT_FADE /* 4099 */:
                    i11 = FragmentTransaction.TRANSIT_FRAGMENT_MATCH_ACTIVITY_OPEN;
                    break;
                default:
                    switch (i10) {
                        case 8192:
                            i11 = 8192;
                            break;
                        case 8193:
                            i11 = 8193;
                            break;
                        case 8194:
                            i11 = 8194;
                            break;
                        case 8195:
                            i11 = 8195;
                            break;
                        case 8196:
                            i11 = 8196;
                            break;
                        default:
                            Log.w("MiuixWarning", "Unknown window mode for : " + Integer.toHexString(i10));
                            break;
                    }
                    break;
            }
        }
        c0037a.b = i11;
        c0037a.f2966g = nVar.e;
        return c0037a;
    }
}
