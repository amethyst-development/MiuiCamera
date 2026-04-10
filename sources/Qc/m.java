package Qc;

import A.C0555e3;
import Xb.C1113c;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.android.camera.fragment.BaseFragment;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.milive.data.EffectBean;
import com.xiaomi.milive.data.EffectItem;
import com.xiaomi.milive.data.MusicItem;
import com.xiaomi.milive.download.RecommendMusicBean;
import com.xiaomi.milive.music.FragmentMusicRecommend;
import com.xiaomi.milive.ui.FragmentLiveTemplate;
import hf.C2712j;
import io.reactivex.functions.Consumer;
import java.io.File;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class m implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8068a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ File f8069c;
    public final /* synthetic */ BaseFragment d;

    public /* synthetic */ m(BaseFragment baseFragment, String str, File file, int i10) {
        this.f8068a = i10;
        this.d = baseFragment;
        this.b = str;
        this.f8069c = file;
    }

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) throws IOException {
        int i10 = this.f8068a;
        BaseFragment baseFragment = this.d;
        switch (i10) {
            case 0:
                FragmentMusicRecommend fragmentMusicRecommend = (FragmentMusicRecommend) baseFragment;
                fragmentMusicRecommend.getClass();
                String str = this.b;
                File file = new File(str);
                FragmentActivity activity = fragmentMusicRecommend.getActivity();
                if (activity != null) {
                    String strL = Xb.t.l(file);
                    if (C0555e3.a(strL)) {
                        File file2 = this.f8069c;
                        String strL2 = file2.exists() ? Xb.t.l(file2) : null;
                        if (!C0555e3.a(strL2)) {
                            C2712j.I(file2);
                            strL2 = C1113c.k(activity, "music.json");
                        }
                        RecommendMusicBean recommendMusicBean = (RecommendMusicBean) C0555e3.b(RecommendMusicBean.class, strL);
                        if (recommendMusicBean != null) {
                            if (C0555e3.a(strL2)) {
                                RecommendMusicBean recommendMusicBean2 = (RecommendMusicBean) C0555e3.b(RecommendMusicBean.class, strL2);
                                if (recommendMusicBean2 != null && !TextUtils.equals(recommendMusicBean.getVersion(), recommendMusicBean2.getVersion())) {
                                    List<MusicItem> recommendMusicList = recommendMusicBean2.getRecommendMusicList();
                                    List<MusicItem> recommendMusicList2 = recommendMusicBean.getRecommendMusicList();
                                    recommendMusicBean2.setVersion(recommendMusicBean.getVersion());
                                    recommendMusicList.addAll(0, recommendMusicList2);
                                    C0555e3.d(recommendMusicBean2, file2);
                                }
                            } else {
                                C0555e3.d(recommendMusicBean, file2);
                            }
                        }
                    }
                }
                Xb.t.b(str);
                fragmentMusicRecommend.ah();
                break;
            default:
                FragmentLiveTemplate fragmentLiveTemplate = (FragmentLiveTemplate) baseFragment;
                fragmentLiveTemplate.getClass();
                String str2 = this.b;
                String strL3 = Xb.t.l(new File(str2));
                if (C0555e3.a(strL3)) {
                    File file3 = this.f8069c;
                    String strL4 = file3.exists() ? Xb.t.l(file3) : null;
                    if (!C0555e3.a(strL4)) {
                        C2712j.I(file3);
                        strL4 = C1113c.k(Global.getApplication(), "effect.json");
                    }
                    EffectBean effectBean = (EffectBean) C0555e3.b(EffectBean.class, strL3);
                    if (C0555e3.a(strL4)) {
                        EffectBean effectBean2 = (EffectBean) C0555e3.b(EffectBean.class, strL4);
                        if (!effectBean.getVersion().equals(effectBean2.getVersion())) {
                            List<EffectItem> effectItems = effectBean2.getEffectItems();
                            List<EffectItem> effectItems2 = effectBean.getEffectItems();
                            effectBean2.setVersion(effectBean.getVersion());
                            effectItems.addAll(0, effectItems2);
                            C0555e3.d(effectBean2, file3);
                        }
                    } else {
                        C0555e3.d(effectBean, file3);
                    }
                }
                Xb.t.b(str2);
                fragmentLiveTemplate.Fh();
                break;
        }
    }
}
