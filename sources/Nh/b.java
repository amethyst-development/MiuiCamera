package Nh;

import android.view.View;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import miuix.flexible.template.AbstractMarkTemplate;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    public interface a {
        float getGroupWeight(View view);

        int getMark(View view);

        int getOrder(View view);

        float getWeight(View view);
    }

    public static int a(@NonNull View[] viewArr, int i10, @NonNull c cVar, @NonNull AbstractMarkTemplate abstractMarkTemplate) {
        int i11 = cVar.f5892a;
        while (i10 < viewArr.length) {
            int mark = abstractMarkTemplate.getMark(viewArr[i10]);
            int i12 = mark % 2 == 0 ? 0 : 1;
            float weight = abstractMarkTemplate.getWeight(viewArr[i10]);
            float groupWeight = abstractMarkTemplate.getGroupWeight(viewArr[i10]);
            View view = viewArr[i10];
            ArrayList arrayList = cVar.f5891g;
            if (mark != i11) {
                if (mark <= i11) {
                    if (mark > 0) {
                        break;
                    }
                } else {
                    c cVar2 = new c();
                    cVar2.f5892a = mark;
                    cVar2.f5890f = i12;
                    cVar2.e = groupWeight;
                    arrayList.add(cVar2);
                    i10 = a(viewArr, i10, cVar2, abstractMarkTemplate);
                }
            } else {
                d dVar = new d();
                dVar.f5892a = mark;
                dVar.b = view;
                dVar.e = weight;
                arrayList.add(dVar);
            }
            i10++;
        }
        return i10;
    }
}
