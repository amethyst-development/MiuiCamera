package Y5;

import android.media.ImageReader;
import android.util.SparseArray;
import android.view.Surface;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseArray<e> f10251a = new SparseArray<>(8);

    public static SparseArray<e> b(SparseArray<e> sparseArray) {
        if (sparseArray == null || sparseArray.size() <= 0) {
            Log.e("ImageReaderSurface", "getCopy: no original values", new Object[0]);
            return null;
        }
        SparseArray<e> sparseArray2 = new SparseArray<>(sparseArray.size());
        for (int i10 = 0; i10 < sparseArray.size(); i10++) {
            sparseArray2.put(sparseArray.keyAt(i10), sparseArray.valueAt(i10));
        }
        return sparseArray2;
    }

    public static ArrayList c(SparseArray sparseArray) {
        if (sparseArray == null || sparseArray.size() <= 0) {
            Log.e("ImageReaderSurface", "getSurfaceFromSparseArray: no original values", new Object[0]);
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList(sparseArray.size());
        for (int i10 = 0; i10 < sparseArray.size(); i10++) {
            e eVar = (e) sparseArray.valueAt(i10);
            if (eVar.f10253c) {
                ImageReader imageReader = eVar.e;
                Surface surface = imageReader == null ? null : imageReader.getSurface();
                if (surface != null) {
                    arrayList.add(surface);
                }
            }
        }
        return arrayList;
    }

    @NonNull
    @JacocoForceIgnore
    public static ArrayList d(SparseArray sparseArray) {
        if (sparseArray == null || sparseArray.size() <= 0) {
            Log.e("ImageReaderSurface", "getValueFromSparseArray: no original values", new Object[0]);
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList(sparseArray.size());
        for (int i10 = 0; i10 < sparseArray.size(); i10++) {
            arrayList.add(sparseArray.valueAt(i10));
        }
        return arrayList;
    }

    public final void a(int i10, e eVar) {
        this.f10251a.put(i10, eVar);
    }
}
