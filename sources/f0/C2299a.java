package f0;

import A.N2;
import Xb.C1115e;
import android.graphics.Bitmap;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: f0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2299a extends com.android.camera.data.data.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f21777a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f21778c;

    public final Bitmap g(int i10) {
        if ("off".equals(getComponentValue(i10))) {
            return null;
        }
        if ("ai".equals(getComponentValue(i10))) {
            Log.d(this.TAG, "getComponentDataItemBitmap: AISmartCompositionValue=" + this.b, new Object[0]);
            for (com.android.camera.data.data.d dVar : this.f21777a) {
                if (!TextUtils.isEmpty(dVar.f12804p) && dVar.f12804p.equals(Integer.toString(this.b))) {
                    Log.d(this.TAG, "getComponentDataItemBitmap: getBitmapFromAssert=" + dVar.f12804p, new Object[0]);
                    Bitmap bitmapC = C1115e.c(Global.getContext(), dVar.f12811w);
                    int i11 = dVar.f12814z;
                    return i11 != 0 ? C1115e.h(i11, bitmapC) : bitmapC;
                }
            }
        } else {
            String componentValue = getComponentValue(i10);
            Log.d(this.TAG, N2.g("getComponentDataItemBitmap: creativeCompositionValue=", componentValue), new Object[0]);
            for (com.android.camera.data.data.d dVar2 : this.mItems) {
                if (!TextUtils.isEmpty(dVar2.f12804p) && dVar2.f12804p.equals(componentValue)) {
                    Bitmap bitmapC2 = C1115e.c(Global.getContext(), dVar2.f12811w);
                    int i12 = dVar2.f12814z;
                    return i12 != 0 ? C1115e.h(i12, bitmapC2) : bitmapC2;
                }
            }
        }
        return null;
    }

    @Override // com.android.camera.data.data.c
    public final com.android.camera.data.data.d getComponentDataItem(int i10, String str) {
        List<com.android.camera.data.data.d> list = this.mItems;
        if (list.isEmpty()) {
            return null;
        }
        for (com.android.camera.data.data.d dVar : list) {
            if (dVar.f12804p.equals(str)) {
                return dVar;
            }
        }
        ArrayList<com.android.camera.data.data.d> arrayList = this.f21777a;
        if (arrayList.isEmpty()) {
            return null;
        }
        for (com.android.camera.data.data.d dVar2 : arrayList) {
            if (dVar2.f12804p.equals(str)) {
                return dVar2;
            }
        }
        return null;
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        return "off";
    }

    @Override // com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        return 0;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        return this.mItems;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return null;
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return null;
    }

    public final String h(int i10) {
        if ("off".equals(getComponentValue(i10))) {
            return null;
        }
        if (!"ai".equals(getComponentValue(i10))) {
            if (this.mItems != null && this.mItems.size() > 0) {
                String componentValue = getComponentValue(i10);
                for (com.android.camera.data.data.d dVar : this.mItems) {
                    if (!TextUtils.isEmpty(dVar.f12804p) && dVar.f12804p.equals(componentValue)) {
                        return dVar.b;
                    }
                }
            }
            return null;
        }
        ArrayList arrayList = this.f21777a;
        if (arrayList == null || arrayList.size() <= 0) {
            return null;
        }
        for (com.android.camera.data.data.d dVar2 : this.f21777a) {
            if (!TextUtils.isEmpty(dVar2.f12804p) && dVar2.f12804p.equals(String.valueOf(this.b))) {
                return dVar2.b;
            }
        }
        return this.f21778c;
    }

    public final String i(int i10) {
        if (!"ai".equals(getComponentValue(i10))) {
            if (this.mItems != null && this.mItems.size() > 0) {
                String componentValue = getComponentValue(i10);
                for (com.android.camera.data.data.d dVar : this.mItems) {
                    if (!TextUtils.isEmpty(dVar.f12804p) && dVar.f12804p.equals(componentValue)) {
                        return dVar.f12810v;
                    }
                }
            }
            return "";
        }
        ArrayList arrayList = this.f21777a;
        if (arrayList == null || arrayList.size() <= 0) {
            return "";
        }
        for (com.android.camera.data.data.d dVar2 : this.f21777a) {
            if (!TextUtils.isEmpty(dVar2.f12804p) && dVar2.f12804p.equals(String.valueOf(this.b))) {
                return dVar2.f12810v;
            }
        }
        return this.f21778c;
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSwitchOn(int i10) {
        return !"off".equals(getComponentValue(i10));
    }

    public final int j(int i10) {
        String componentValue = getComponentValue(i10);
        if (this.mItems.isEmpty()) {
            Log.e(this.TAG, "List is empty!", new Object[0]);
            return 0;
        }
        for (int i11 = 0; i11 < this.mItems.size(); i11++) {
            if (this.mItems.get(i11).f12804p.equals(componentValue)) {
                return i11;
            }
        }
        return 0;
    }

    public final boolean k() {
        return this.mItems != null && this.mItems.size() > 0;
    }

    public final void l(ArrayList arrayList, ArrayList arrayList2) {
        this.f21777a = arrayList;
        this.mItems = arrayList2;
    }
}
