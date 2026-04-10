package r9;

import A.B2;
import A.C0644w3;
import android.util.SparseIntArray;
import com.android.camera.log.Log;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import w7.C3593b;

/* JADX INFO: renamed from: r9.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3231b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f27876a;
    public static final ArrayList b;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(13);
        f27876a = sparseIntArray;
        b = new ArrayList();
        sparseIntArray.append(0, 1);
        sparseIntArray.append(1, 17);
        sparseIntArray.append(20, 2);
        sparseIntArray.append(21, 3);
        sparseIntArray.append(22, 4);
        sparseIntArray.append(23, 5);
        sparseIntArray.append(24, 4);
        sparseIntArray.append(40, 18);
        sparseIntArray.append(60, 513);
        sparseIntArray.append(61, 769);
        sparseIntArray.append(63, 770);
        sparseIntArray.append(80, 515);
        sparseIntArray.append(81, 771);
    }

    public static int a(int i10) {
        List<Integer> listR = F3.f.T().r(i10);
        if (listR == null || listR.size() != 1) {
            Log.i("CameraIdUtil", "use default combinemode", new Object[0]);
            return 513;
        }
        return f27876a.get(listR.get(0).intValue(), 0);
    }

    public static ArrayList b() {
        ArrayList arrayList = b;
        if (arrayList.isEmpty()) {
            boolean z4 = C3593b.f29847h;
            C3593b c3593b = C3593b.C0436b.f29857a;
            if (c3593b.e.F4() && F3.f.T().A() >= 0) {
                arrayList.add(Integer.valueOf(F3.f.T().A()));
            }
            if (F3.f.T().x() >= 0) {
                arrayList.add(Integer.valueOf(F3.f.T().x()));
            }
            if (c3593b.a1() && F3.f.T().j() >= 0) {
                arrayList.add(Integer.valueOf(F3.f.T().j()));
            }
            c3593b.U0();
        }
        return arrayList;
    }

    public static int c(int i10, boolean z4) {
        int iP;
        if (i10 == 1) {
            iP = z4 ? F3.f.T().p() : F3.f.T().A();
        } else if (i10 == 2) {
            iP = z4 ? F3.f.T().m() : F3.f.T().x();
        } else if (i10 == 3) {
            iP = F3.f.T().j();
        } else if (i10 != 4) {
            Log.e("CameraIdUtil", C0644w3.i("invalid satMasterCameraId: ", i10), new Object[0]);
            iP = F3.f.T().x();
        } else {
            iP = F3.f.T().s();
        }
        Locale locale = Locale.ENGLISH;
        Log.d("CameraIdUtil", B2.e(i10, iP, "satCameraId: ", " -> cameraId: "), new Object[0]);
        return iP;
    }
}
