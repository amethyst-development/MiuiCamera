package U1;

import android.annotation.SuppressLint;
import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import com.android.camera.R;
import com.android.camera.log.Log;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"RtlHardcoded"})
public final class s extends o {
    @Override // U1.o
    public final int a(SparseArray sparseArray) {
        int dimensionPixelSize = this.f8763a.getResources().getDimensionPixelSize(R.dimen.bei);
        ArrayList<View> arrayList = new ArrayList();
        arrayList.add(this.f8765f);
        arrayList.add(this.f8767h);
        arrayList.add(this.f8764c);
        arrayList.add(this.d);
        arrayList.add(this.f8766g);
        for (int i10 = 0; i10 < sparseArray.size(); i10++) {
            View view = (View) sparseArray.valueAt(i10);
            if (view.getTag() != null && (view.getTag() instanceof p2.f)) {
                arrayList.add(view);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (View view2 : arrayList) {
            if (view2.getVisibility() == 0) {
                arrayList2.add(view2);
            }
        }
        for (int i11 = 0; i11 < arrayList2.size(); i11++) {
            View view3 = (View) arrayList2.get(i11);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view3.getLayoutParams();
            layoutParams.gravity = 83;
            layoutParams.leftMargin = 0;
            layoutParams.bottomMargin = i11 * dimensionPixelSize;
            view3.setLayoutParams(layoutParams);
        }
        return arrayList2.size();
    }

    @Override // U1.o, U1.g
    public final void updateLayout() {
        Log.d("NormalModeBottomTipsLayout", "PadModeProModeBottomTipsLayout update layout", new Object[0]);
        super.updateLayout();
    }
}
