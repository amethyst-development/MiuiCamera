package Yc;

import S3.g;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.media.Image;
import android.view.MotionEvent;
import com.xiaomi.mimoji.common.bean.AvatarItem;
import com.xiaomi.mimoji.common.bean.MimojiBgItem;
import com.xiaomi.mimoji.common.bean.MimojiFilterItem;
import java.util.Optional;

/* JADX INFO: loaded from: classes6.dex */
public interface b extends S3.a {
    @Deprecated
    static b a() {
        return (b) g.a.f8386a.c(b.class);
    }

    static Optional<b> impl() {
        return g.a.f8386a.d(b.class);
    }

    void A5(AvatarItem avatarItem, int i10);

    void B5(MimojiBgItem mimojiBgItem);

    void D3(int i10);

    void Eh(MimojiFilterItem mimojiFilterItem);

    void Fc();

    void Ha(int i10, int i11, boolean z4);

    void Ic();

    boolean L1(MotionEvent motionEvent);

    void Mf();

    boolean Mh(Rect rect, int i10, int i11, boolean z4, int[] iArr, boolean z7, boolean z10);

    int O(Image image);

    void R4(Bitmap bitmap);

    void Xb(String str);

    void d8();

    boolean h4(AvatarItem avatarItem);

    void qf();

    void releaseRender();
}
