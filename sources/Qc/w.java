package Qc;

import A.C0555e3;
import A.W;
import A.X;
import android.net.Uri;
import android.text.TextUtils;
import com.android.camera.R;
import com.android.camera.log.Log;
import com.xiaomi.milive.data.FavoriteMusicBean;
import com.xiaomi.milive.data.MusicItem;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static MusicItem f8082a = null;
    public static int b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static MusicItem f8083c = null;
    public static boolean d = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ArrayList f8084f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static FavoriteMusicBean f8085g;
    public static final Uri e = Uri.parse("content://media/external/audio/albumart");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int[] f8086h = {R.drawable.ic_local_music_default_cover_1, R.drawable.ic_local_music_default_cover_2, R.drawable.ic_local_music_default_cover_3};

    static {
        ArrayList arrayList = new ArrayList(6);
        f8084f = arrayList;
        arrayList.add("mp3");
        arrayList.add("aac");
        arrayList.add("flac");
    }

    public static MusicItem a() {
        if (TextUtils.isEmpty(com.android.camera.data.data.s.a()[0])) {
            f8082a = null;
            b = 0;
        }
        return f8082a;
    }

    public static void b() {
        String strL;
        if (f8085g != null) {
            return;
        }
        File file = new File(W.h(new StringBuilder(), Oc.a.e, "fvMusic.json"));
        if (file.exists() && file.isFile()) {
            try {
                strL = Xb.t.l(file);
            } catch (IOException e2) {
                Log.e("MusicUtils", X.h(e2, new StringBuilder("initFavoriteMusicList: ")), new Object[0]);
                strL = null;
            }
            if (C0555e3.a(strL)) {
                f8085g = (FavoriteMusicBean) C0555e3.b(FavoriteMusicBean.class, strL);
            }
        }
    }
}
