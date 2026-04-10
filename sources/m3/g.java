package m3;

import A.C0644w3;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.litegallery.RecyclerBaseItemHolder;
import com.android.camera.log.Log;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f24032a;

    static {
        String str = com.android.camera.litegallery.b.f15543a;
        f24032a = "LGal_".concat("Gallery2Utils");
    }

    public static final String a(int i10) {
        int i11 = i10 / 3600;
        int i12 = (i10 % 3600) / 60;
        int i13 = i10 % 60;
        return i11 > 0 ? String.format("%02d:%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)}, 3)) : String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i12), Integer.valueOf(i13)}, 2));
    }

    public static final s b(View view) {
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        view.draw(new Canvas(bitmapCreateBitmap));
        ImageView imageView = new ImageView(view.getContext());
        imageView.setImageBitmap(bitmapCreateBitmap);
        imageView.measure(View.MeasureSpec.makeMeasureSpec(view.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(view.getHeight(), 1073741824));
        int i10 = iArr[0];
        imageView.layout(i10, iArr[1], view.getWidth() + i10, view.getHeight() + iArr[1]);
        return new s(imageView, new int[]{view.getWidth() + iArr[0], iArr[1]});
    }

    public static final boolean c(RecyclerView recyclerView, int i10) {
        String str = f24032a;
        if (i10 == -1) {
            Log.w(str, C0644w3.i("isRealJpegCallback selectedPosition = ", i10), new Object[0]);
            return false;
        }
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView != null ? recyclerView.findViewHolderForAdapterPosition(i10) : null;
        RecyclerBaseItemHolder recyclerBaseItemHolder = viewHolderFindViewHolderForAdapterPosition instanceof RecyclerBaseItemHolder ? (RecyclerBaseItemHolder) viewHolderFindViewHolderForAdapterPosition : null;
        if (recyclerBaseItemHolder == null) {
            Log.w(str, C0644w3.i("isRealJpegCallback selectedPosition = ", i10), new Object[0]);
            return false;
        }
        if (recyclerBaseItemHolder.f15513a == null) {
            Log.w(str, "isRealJpegCallback bindData == null", new Object[0]);
            return false;
        }
        Log.i(str, "isRealJpegCallback = true", new Object[0]);
        return true;
    }
}
