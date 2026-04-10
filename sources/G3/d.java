package G3;

import D7.c;
import D7.i;
import I2.C0885b;
import P5.AbstractC0984a;
import android.content.SharedPreferences;
import com.android.camera.fragment.watermark.wmSettingV2.WmGalleryFragment;
import com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment;
import com.miui.camerainfra.cloudconfig.data.http.bean.Data;
import io.reactivex.functions.Consumer;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3001a;
    public final /* synthetic */ Object b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ d(N7.a aVar, O7.a aVar2) {
        this.f3001a = 2;
        this.b = aVar2;
    }

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) throws Exception {
        AbstractC0984a.InterfaceC0086a interfaceC0086a;
        Object obj2 = this.b;
        switch (this.f3001a) {
            case 0:
                Long l8 = (Long) obj;
                e eVar = (e) obj2;
                eVar.getClass();
                if (l8.longValue() > 0 && (interfaceC0086a = eVar.f3006h.get()) != null) {
                    interfaceC0086a.a(l8.longValue());
                    break;
                }
                break;
            case 1:
                int i10 = WmGalleryFragment.f15097i0;
                ((C0885b) obj2).invoke(obj);
                break;
            case 2:
                i iVar = (i) obj;
                O7.a aVar = (O7.a) obj2;
                if (iVar.a()) {
                    Object obj3 = iVar.a() ? iVar.f1905a : null;
                    l.c(obj3);
                    Data data = (Data) obj3;
                    SharedPreferences.Editor editorEdit = c.a.f1888a.f1887a.edit();
                    String str = aVar.b;
                    String str2 = aVar.f6159a;
                    editorEdit.putLong(N7.a.a("pref_last_request_time", str2, str), System.currentTimeMillis());
                    if (!data.b.isEmpty()) {
                        editorEdit.putLong(N7.a.a("pref_last_max_version", str2, str), data.f18074a);
                    }
                    editorEdit.putString("pref_device_hash", X7.a.a() + ((String) X7.a.f10076c.getValue()) + X7.a.c() + X7.a.b() + ((String) X7.a.f10079h.getValue()) + ((String) X7.a.f10078g.getValue()));
                    editorEdit.apply();
                }
                break;
            default:
                ((BaseWorkspaceFragment) obj2).lambda$loadItemListAndJudgeActive$0(obj);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ d(Object obj, int i10) {
        this.f3001a = i10;
        this.b = obj;
    }
}
