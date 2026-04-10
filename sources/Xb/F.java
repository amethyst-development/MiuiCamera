package Xb;

import A.b4;
import Xb.G;
import com.android.camera.R;
import com.android.camera.log.Log;
import com.xiaomi.mimoji.mimojifu2.ui.adapter.BaseListAdapter;
import com.xiaomi.mimoji.mimojifu2.ui.adapter.BaseViewHolder;
import com.xiaomi.mimoji.mimojifu2.ui.fragment.FragmentFu2Edit;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class F implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10113a = 0;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f10114c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ F(G.a aVar, ca.c cVar, G.a aVar2, CountDownLatch countDownLatch) {
        this.b = aVar;
        this.d = cVar;
        this.f10114c = aVar2;
        this.e = countDownLatch;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r1v6, types: [T, da.b] */
    @Override // java.lang.Runnable
    public final void run() {
        Integer num;
        switch (this.f10113a) {
            case 0:
                G.a aVar = (G.a) this.b;
                ca.c cVar = (ca.c) this.d;
                Log.d("ThreadUtils", "E: invokeAtFrontUninterruptibly#call", new Object[0]);
                try {
                    aVar.f10115a = ((da.f) cVar.b).a();
                } catch (Exception e) {
                    ((G.a) this.f10114c).f10115a = e;
                }
                ((CountDownLatch) this.e).countDown();
                Log.d("ThreadUtils", "X: invokeAtFrontUninterruptibly#call", new Object[0]);
                break;
            default:
                FragmentFu2Edit fragmentFu2Edit = (FragmentFu2Edit) this.b;
                BaseListAdapter<zd.e> baseListAdapter = fragmentFu2Edit.f19535g.get((String) this.f10114c);
                if (baseListAdapter != null && (num = fragmentFu2Edit.f19537i.get(((zd.e) this.d).f30770g)) != null) {
                    BaseViewHolder orDefault = baseListAdapter.d.getOrDefault(num, null);
                    zd.b bVar = (zd.b) this.e;
                    if (orDefault != null) {
                        fragmentFu2Edit.Gd(orDefault, bVar);
                    }
                    if (bVar == zd.b.f30761a && !Eh.a.d()) {
                        b4.e(fragmentFu2Edit.getContext(), fragmentFu2Edit.getResources().getString(R.string.fr1), false);
                        break;
                    }
                }
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ F(FragmentFu2Edit fragmentFu2Edit, String str, zd.e eVar, zd.b bVar) {
        this.b = fragmentFu2Edit;
        this.f10114c = str;
        this.d = eVar;
        this.e = bVar;
    }
}
