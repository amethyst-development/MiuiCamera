package com.android.camera2.compat.theme.custom.mm.top;

import android.util.SparseArray;
import androidx.core.view.GravityCompat;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class TopConfigDataProcessing implements ITopConfigDataProcessing<List<r2.g>, SparseArray<List<r2.g>>> {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: processTopConfigData(Ljava/lang/Object;)Ljava/lang/Object; */
    @Override // com.android.camera2.compat.theme.custom.mm.top.ITopConfigDataProcessing
    public SparseArray<List<r2.g>> processTopConfigData(List<r2.g> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        SparseArray<List<r2.g>> sparseArray = new SparseArray<>();
        for (r2.g gVar : list) {
            int i10 = gVar.f27819a;
            if (i10 == 17) {
                arrayList2.add(gVar);
            } else if (i10 == 8388611) {
                arrayList.add(gVar);
            } else if (i10 == 8388613) {
                arrayList3.add(gVar);
            }
        }
        sparseArray.put(GravityCompat.START, arrayList);
        sparseArray.put(17, arrayList2);
        sparseArray.put(GravityCompat.END, arrayList3);
        return sparseArray;
    }
}
