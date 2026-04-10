package N9;

import A.C0542c0;
import com.android.camera.fragment.FragmentMainContent;
import com.android.camera.log.Log;
import com.android.camera.ui.FocusView;
import vb.AbstractC3502a;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5700a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5701c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ b(int i10, Object[] objArr) {
        this.f5700a = 0;
        this.b = i10;
        this.f5701c = objArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f5700a) {
            case 0:
                f.j(this.b, (Object[]) this.f5701c);
                break;
            case 1:
                FocusView focusView = ((FragmentMainContent) this.f5701c).f13369g;
                if (focusView != null) {
                    focusView.j(this.b);
                }
                break;
            default:
                AbstractC3502a abstractC3502a = (AbstractC3502a) this.f5701c;
                abstractC3502a.getClass();
                StringBuilder sb2 = new StringBuilder("notifyInfo what = ");
                int i10 = this.b;
                Log.d("CED_AbstractMediaCodecRecorder", C0542c0.k(sb2, ", extra = 0", i10), new Object[0]);
                AbstractC3502a.b bVar = abstractC3502a.b;
                if (bVar != null) {
                    bVar.a(i10);
                }
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ b(Object obj, int i10, int i11) {
        this.f5700a = i11;
        this.f5701c = obj;
        this.b = i10;
    }
}
