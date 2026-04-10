package N9;

import A.S;
import android.content.Context;
import android.net.Uri;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.data.data.o;
import com.android.camera.log.Log;
import com.android.camera.shutterstyle.CustomShutterAdapter;
import java.util.ArrayList;
import miuix.appcompat.app.AlertDialog;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5702a = 0;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5703c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ c(int i10, Object[] objArr) {
        this.b = i10;
        this.f5703c = objArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f5702a) {
            case 0:
                f.j(this.b, (Object[]) this.f5703c);
                break;
            default:
                CustomShutterAdapter customShutterAdapter = (CustomShutterAdapter) this.f5703c;
                customShutterAdapter.getClass();
                Log.d("CustomShutterAdapter", "showDeleteDialog onClick positive", new Object[0]);
                AlertDialog alertDialog = customShutterAdapter.f15876g;
                if (alertDialog != null) {
                    alertDialog.dismiss();
                    customShutterAdapter.f15876g = null;
                }
                String str = ((i4.b) customShutterAdapter.f15873a.get(this.b)).d;
                String strF = o.f(str);
                Context context = customShutterAdapter.b.getContext();
                Uri uri = Uri.parse(strF);
                if (uri != null) {
                    try {
                        context.getContentResolver().delete(uri, null, null);
                    } catch (Exception e) {
                        StringBuilder sb2 = new StringBuilder("delete file fail uri : ");
                        sb2.append(uri);
                        sb2.append(",  reason: ");
                        Log.e("ImageCrop", S.h(e, sb2), new Object[0]);
                    }
                }
                o.v0(str, "");
                ArrayList<i4.b> arrayListA = i4.c.a();
                customShutterAdapter.f15873a = arrayListA;
                CustomShutterAdapter.a aVar = customShutterAdapter.e;
                if (aVar != null) {
                    aVar.C9(0, arrayListA.get(0), false);
                } else {
                    customShutterAdapter.f(0, false, false);
                }
                RecyclerView recyclerView = customShutterAdapter.f15875f;
                if (recyclerView != null && recyclerView.getLayoutManager() != null) {
                    customShutterAdapter.f15875f.getLayoutManager().scrollToPosition(0);
                    break;
                }
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ c(CustomShutterAdapter customShutterAdapter, int i10) {
        this.f5703c = customShutterAdapter;
        this.b = i10;
    }
}
