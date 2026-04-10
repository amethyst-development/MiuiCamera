package Rc;

import S3.g;
import com.xiaomi.milive.data.MusicItem;
import com.xiaomi.milive.music.FragmentLiveMasterMusicCut;
import java.util.Optional;

/* JADX INFO: loaded from: classes6.dex */
public interface h extends X3.a {
    static Optional<h> impl() {
        return g.a.f8386a.d(h.class);
    }

    void cf(FragmentLiveMasterMusicCut.c cVar);

    void ih(String str);

    void w5(MusicItem musicItem);
}
