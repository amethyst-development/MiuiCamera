package Gd;

import A.W;
import F1.z;
import Hg.g;
import Jg.i;
import Tc.l;
import c4.t;
import com.android.camera.log.Log;
import com.iqiyi.android.qigsaw.core.common.FileUtil;
import com.xiaomi.mimoji.common.fragment.bottomlist.FragmentMimojiBottomList;
import io.reactivex.functions.Consumer;
import java.io.File;
import miuix.appcompat.app.ProgressDialog;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3087a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f3088c;

    public /* synthetic */ a(int i10, Object obj, Object obj2) {
        this.f3087a = i10;
        this.b = obj;
        this.f3088c = obj2;
    }

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.f3087a) {
            case 0:
                d dVar = (d) this.b;
                dVar.getClass();
                String str = ((id.c) obj).d;
                Rd.a aVar = dVar.f3096g;
                Ag.c.p(str, aVar);
                if (!g.v(aVar.f8279a)) {
                    dVar.m();
                    String strA = i.A(i.n());
                    d.f3092i.add(new t(dVar.b.f5807l.get(i.w(strA)).f3499a, strA).h(strA).subscribe(new z((id.d) this.f3088c, 1), new c(0)));
                } else {
                    Cc.b.b(4, "FUDataCenter", "data is empty");
                }
                break;
            default:
                Integer num = (Integer) obj;
                l lVar = (l) this.b;
                FragmentMimojiBottomList.c cVar = lVar.f8553g;
                if (cVar != null) {
                    int iIntValue = ((num.intValue() * 10) / 100) + 90;
                    ProgressDialog progressDialog = FragmentMimojiBottomList.this.f19370V;
                    if (progressDialog != null) {
                        if (cVar.f19402a != iIntValue) {
                            progressDialog.s(iIntValue);
                        }
                        cVar.f19402a = iIntValue;
                    }
                }
                Log.d("MIMOJI_AvatarRepository", W.e("downloadMaterial: ", num), new Object[0]);
                if (!lVar.f8558l && num.intValue() == 100) {
                    FileUtil.deleteDir(new File((String) this.f3088c));
                    Yc.b bVarA = Yc.b.a();
                    if (bVarA != null) {
                        bVarA.Fc();
                    }
                    lVar.f8557k.onNext(num);
                    break;
                }
                break;
        }
    }
}
