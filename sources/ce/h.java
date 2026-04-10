package ce;

import android.graphics.Bitmap;
import com.faceunity.core.media.photo.FUPhotoRecordHelper;
import com.xiaomi.mimoji.mimojifu2.ui.fragment.FragmentFu2Edit;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class h implements FUPhotoRecordHelper.OnPhotoRecordingListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f11790a;

    public h(l lVar) {
        this.f11790a = lVar;
    }

    @Override // com.faceunity.core.media.photo.FUPhotoRecordHelper.OnPhotoRecordingListener
    public final void onRecordSuccess(Bitmap bitmap, String tag) {
        FragmentFu2Edit.b bVar;
        kotlin.jvm.internal.l.f(tag, "tag");
        if (bitmap == null) {
            return;
        }
        List listH0 = Cg.p.h0(tag, new String[]{"&"}, 0, 6);
        if (listH0.size() == 2) {
            l lVar = this.f11790a;
            Ed.c cVar = lVar.b;
            if (cVar == null) {
                kotlin.jvm.internal.l.n("mEditorSourceRepo");
                throw null;
            }
            String itemKey = (String) listH0.get(1);
            kotlin.jvm.internal.l.f(itemKey, "itemKey");
            zd.e eVar = cVar.f2235j.get(itemKey);
            if (eVar == null || (bVar = lVar.f11808m) == null) {
                return;
            }
            String str = (String) listH0.get(0);
            FragmentFu2Edit fragmentFu2Edit = FragmentFu2Edit.this;
            if (fragmentFu2Edit.f19544p) {
                return;
            }
            fragmentFu2Edit.getActivity().runOnUiThread(new androidx.room.a(bVar, str, eVar, 1));
        }
    }
}
