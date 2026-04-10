package Gi;

import Gi.b;
import Gi.b.C0044b;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.ArrayMap;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.xiaomi.onetrack.util.ab;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends Hi.a {
    public final WeakReference<b> b;

    public d(b bVar) {
        this.b = new WeakReference<>(bVar);
    }

    @Override // Hi.a
    public final void a(LayoutInflater.Factory2 factory2) {
        this.f3622a = factory2;
    }

    @Override // Hi.a, android.view.LayoutInflater.Factory2
    @Nullable
    public final View onCreateView(@Nullable View view, @NonNull String str, @NonNull Context context, @NonNull AttributeSet attributeSet) {
        int resourceId;
        b bVar = this.b.get();
        if (bVar != null && view != null) {
            if (bVar.f3210g == null) {
                bVar.f3210g = view;
            }
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Hh.c.ResponsiveSpec);
            if (str.split(ab.f20373a).length > 1) {
                try {
                    if (Ei.b.class.isAssignableFrom(Class.forName(str)) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(Hh.c.ResponsiveSpec_android_id, -1)) != -1) {
                        bVar.f3211h.put(Integer.valueOf(resourceId), null);
                    }
                } catch (ClassNotFoundException e) {
                    throw new RuntimeException(e);
                }
            }
            int integer = typedArrayObtainStyledAttributes.getInteger(Hh.c.ResponsiveSpec_effectiveScreenOrientation, 0);
            ArrayMap<Integer, Fi.c> arrayMap = bVar.f3209f;
            if (integer != 0) {
                int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(Hh.c.ResponsiveSpec_android_id, -1);
                if (resourceId2 != -1) {
                    Fi.c cVar = new Fi.c(resourceId2);
                    cVar.d = integer;
                    arrayMap.put(Integer.valueOf(resourceId2), cVar);
                }
            } else {
                int integer2 = typedArrayObtainStyledAttributes.getInteger(Hh.c.ResponsiveSpec_hideInScreenMode, 0);
                if (integer2 != 0) {
                    ArrayMap<View, List<Fi.c>> arrayMap2 = bVar.e;
                    List<Fi.c> arrayList = arrayMap2.get(view);
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                        arrayMap2.put(view, arrayList);
                        ArrayMap<View, b.C0044b> arrayMap3 = bVar.d;
                        arrayMap3.remove(view);
                        arrayMap3.put(view, bVar.new C0044b(view));
                        if (!arrayMap.containsKey(Integer.valueOf(view.getId()))) {
                            Fi.c cVar2 = new Fi.c(view.getId());
                            cVar2.d = 3;
                            arrayMap.put(Integer.valueOf(view.getId()), cVar2);
                        }
                        ((ViewGroup) view).setOnHierarchyChangeListener(new a(bVar));
                    }
                    int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(Hh.c.ResponsiveSpec_android_id, -1);
                    if (resourceId3 != -1) {
                        Fi.c cVar3 = new Fi.c();
                        cVar3.f2968a = resourceId3;
                        cVar3.b = integer2;
                        arrayList.add(cVar3);
                    }
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        return super.onCreateView(view, str, context, attributeSet);
    }
}
