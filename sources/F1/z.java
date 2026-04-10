package F1;

import S3.g;
import com.android.camera.R;
import com.android.camera.fragment.top.C1527n;
import com.android.camera.log.Log;
import com.xiaomi.milive.data.MusicItem;
import com.xiaomi.milive.music.FragmentMusicFavorite;
import com.xiaomi.milive.music.LiveMasterMusicAdapter;
import de.InterfaceC2240a;
import io.reactivex.functions.Consumer;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class z implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2647a;
    public final /* synthetic */ Object b;

    public /* synthetic */ z(Object obj, int i10) {
        this.f2647a = i10;
        this.b = obj;
    }

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.f2647a) {
            case 0:
                ((y) this.b).invoke(obj);
                return;
            case 1:
                Gd.d dVar = Gd.d.f3091h;
                dVar.e.lock();
                AtomicBoolean atomicBoolean = dVar.f3095f;
                try {
                    boolean z4 = atomicBoolean.get();
                    Nd.a aVar = dVar.f3094c;
                    if (z4) {
                        aVar.c();
                    } else {
                        Cc.b.b(4, "FUDataCenter", "copyBuiltInSource Uninitialized");
                    }
                    dVar.e.lock();
                    try {
                        if (atomicBoolean.get()) {
                            aVar.getClass();
                            Cc.b.b(0, "FUDataBusiness", "rebuildConfigJson starts");
                            aVar.k();
                            aVar.f5794a.f5809n.clear();
                            Cc.b.b(1, "FUDataBusiness", "rebuildConfigJson finishes");
                        } else {
                            Cc.b.b(4, "FUDataCenter", "rebuildConfigJson Uninitialized");
                        }
                        if (((id.d) this.b) != null) {
                            Log.d("MIMOJI_MimojiFu2ControlImpl", "onComplete: ", new Object[0]);
                            g.a.f8386a.d(InterfaceC2240a.class).ifPresent(new C1527n(22));
                            return;
                        }
                        return;
                    } finally {
                    }
                } finally {
                }
            case 2:
                List<MusicItem> list = (List) obj;
                FragmentMusicFavorite fragmentMusicFavorite = (FragmentMusicFavorite) this.b;
                fragmentMusicFavorite.getClass();
                if (list.isEmpty()) {
                    fragmentMusicFavorite.d.setVisibility(8);
                    fragmentMusicFavorite.b.setVisibility(0);
                    fragmentMusicFavorite.f19191c.setText(fragmentMusicFavorite.getString(R.string.fq2));
                    return;
                }
                fragmentMusicFavorite.d.setVisibility(0);
                fragmentMusicFavorite.b.setVisibility(8);
                MusicItem musicItemA = Qc.w.a();
                if (list.contains(musicItemA)) {
                    fragmentMusicFavorite.d.scrollToPosition(list.indexOf(musicItemA));
                }
                LiveMasterMusicAdapter liveMasterMusicAdapter = fragmentMusicFavorite.f19192f;
                if (liveMasterMusicAdapter != null) {
                    liveMasterMusicAdapter.notifyDataSetChanged();
                    return;
                } else {
                    fragmentMusicFavorite.ud(list);
                    fragmentMusicFavorite.d.setAdapter(fragmentMusicFavorite.f19192f);
                    return;
                }
            default:
                ((Tb.h) this.b).invoke(obj);
                return;
        }
    }
}
