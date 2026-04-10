package e6;

import android.hardware.camera2.CaptureRequest;
import android.util.Pair;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import d6.J;
import d6.K;
import java.util.ArrayList;
import java.util.StringJoiner;

/* JADX INFO: loaded from: classes2.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21650a;
    public ArrayList b;

    public static void a(ArrayList arrayList, CaptureRequest.Builder builder) {
        if (arrayList == null) {
            Log.i("UiRelatedMeta", "setMetaValue: the source data  is null and return", new Object[0]);
            return;
        }
        Log.d("UiRelatedMeta", "setMetaValue: will copy size: " + arrayList.size(), new Object[0]);
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            Pair pair = (Pair) arrayList.get(i10);
            K.e(builder, (J) pair.first, (byte[]) pair.second);
        }
    }

    @JacocoForceIgnore
    public final String toString() {
        return new StringJoiner(", ", "UiRelatedMeta[", "]").add("mLength=" + this.f21650a).add("mVendorTags=" + this.b).toString();
    }
}
