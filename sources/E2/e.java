package E2;

import A.X;
import C3.C0774b;
import com.android.camera.data.observeable.RxData;
import com.android.camera.fragment.top.FragmentTopConfig;
import com.android.camera.fragment.videoprompter.FragmentVideoPrompter;
import com.android.camera.log.Log;
import com.xiaomi.milive.data.EffectItem;
import com.xiaomi.milive.data.MusicItem;
import com.xiaomi.milive.music.FragmentMusicRecommend;
import com.xiaomi.milive.ui.FragmentLiveTemplate;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2110a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e(Object obj, int i10) {
        this.f2110a = i10;
        this.b = obj;
    }

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.f2110a) {
            case 0:
                FragmentVideoPrompter fragmentVideoPrompter = (FragmentVideoPrompter) this.b;
                if (fragmentVideoPrompter.f14995Z) {
                    fragmentVideoPrompter.ke(false, true);
                } else {
                    int[] iArr = fragmentVideoPrompter.d;
                    int i10 = iArr[0] + 1;
                    iArr[0] = i10;
                    fragmentVideoPrompter.b.scrollTo(0, i10);
                }
                break;
            case 1:
                FragmentMusicRecommend fragmentMusicRecommend = (FragmentMusicRecommend) this.b;
                fragmentMusicRecommend.getClass();
                HashMap map = (HashMap) ((RxData.c) obj).f12835a;
                if (fragmentMusicRecommend.isAdded()) {
                    for (Map.Entry entry : map.entrySet()) {
                        String str = (String) entry.getKey();
                        if (fragmentMusicRecommend.f19192f != null) {
                            int i11 = 0;
                            while (true) {
                                if (i11 >= fragmentMusicRecommend.f19192f.f19240a.size()) {
                                }
                                List<MusicItem> list = fragmentMusicRecommend.f19192f.f19240a;
                                MusicItem musicItem = list == null ? null : list.get(i11);
                                if (musicItem == null || !musicItem.f15870id.equals(str)) {
                                    i11++;
                                } else if (fragmentMusicRecommend.f19194h == musicItem && ((Integer) entry.getValue()).intValue() == 5) {
                                    musicItem.setState(7);
                                    fragmentMusicRecommend.We(musicItem);
                                } else {
                                    fragmentMusicRecommend.f19192f.notifyItemChanged(i11);
                                }
                            }
                        }
                        break;
                    }
                    break;
                }
                break;
            case 2:
                FragmentLiveTemplate fragmentLiveTemplate = (FragmentLiveTemplate) this.b;
                fragmentLiveTemplate.getClass();
                HashMap map2 = (HashMap) ((RxData.c) obj).f12835a;
                if (fragmentLiveTemplate.isAdded()) {
                    Iterator it = map2.entrySet().iterator();
                    while (it.hasNext()) {
                        String str2 = (String) ((Map.Entry) it.next()).getKey();
                        if (fragmentLiveTemplate.f19320g != null) {
                            int i12 = 0;
                            while (true) {
                                if (i12 >= fragmentLiveTemplate.f19320g.getItemCount()) {
                                }
                                EffectItem itemAt = fragmentLiveTemplate.f19320g.getItemAt(i12);
                                if (itemAt == null || !itemAt.f15870id.equals(str2)) {
                                    i12++;
                                } else {
                                    fragmentLiveTemplate.f19320g.notifyItemChanged(i12);
                                }
                            }
                        }
                        break;
                    }
                    break;
                }
                break;
            case 3:
                ((C0774b) this.b).invoke(obj);
                break;
            case 4:
                FragmentTopConfig.Ac((FragmentTopConfig) this.b, (RxData.c) obj);
                break;
            case 5:
                com.android.camera.module.video.x xVar = (com.android.camera.module.video.x) this.b;
                xVar.getClass();
                Log.w("RecorderController", X.j((Throwable) obj, new StringBuilder("stopRecorder error ")), new Object[0]);
                xVar.f15813f.f15802i = false;
                break;
            default:
                ((m3.n) this.b).f24041f.addLast((com.android.camera.litegallery.a) obj);
                break;
        }
    }
}
