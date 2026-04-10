package androidx.room;

import Ye.b;
import com.xiaomi.mimoji.mimojifu2.faceunity.editor.widget.CustomRadiusGroup;
import com.xiaomi.mimoji.mimojifu2.ui.adapter.BaseListAdapter;
import com.xiaomi.mimoji.mimojifu2.ui.adapter.BaseViewHolder;
import com.xiaomi.mimoji.mimojifu2.ui.fragment.FragmentFu2Edit;
import java.io.File;
import java.util.HashMap;
import zd.e;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11134a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f11135c;
    public final /* synthetic */ Object d;

    public /* synthetic */ a(Object obj, String str, Object obj2, int i10) {
        this.f11134a = i10;
        this.f11135c = obj;
        this.b = str;
        this.d = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BaseViewHolder orDefault;
        switch (this.f11134a) {
            case 0:
                QueryInterceptorDatabase.execSQL$lambda$12((QueryInterceptorDatabase) this.f11135c, this.b, (b) this.d);
                break;
            default:
                FragmentFu2Edit fragmentFu2Edit = FragmentFu2Edit.this;
                BaseListAdapter<e> baseListAdapter = fragmentFu2Edit.f19535g.get(this.b);
                if (baseListAdapter != null) {
                    HashMap<String, Integer> map = fragmentFu2Edit.f19537i;
                    e eVar = (e) this.d;
                    Integer num = map.get(eVar.f30770g);
                    if (num != null && (orDefault = baseListAdapter.d.getOrDefault(num, null)) != null) {
                        CustomRadiusGroup customRadiusGroup = (CustomRadiusGroup) orDefault.getView(com.android.camera.R.id.preview_view);
                        String str = eVar.b;
                        if (!new File(str).exists()) {
                            str = eVar.f30768c;
                        }
                        customRadiusGroup.a(fragmentFu2Edit.f19528b0, str);
                    }
                    break;
                }
                break;
        }
    }
}
