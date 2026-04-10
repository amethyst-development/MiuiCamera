package Tc;

import android.app.Activity;
import com.android.camera.log.Log;
import com.xiaomi.camera.base.ui.fragments.BaseFragmentV2;
import com.xiaomi.mimoji.common.bean.AvatarItem;
import com.xiaomi.mimoji.common.fragment.bottomlist.FragmentMimojiBottomList;
import io.reactivex.functions.Consumer;
import j6.C2802g;
import miuix.appcompat.app.AlertDialog;
import miuix.appcompat.app.ProgressDialog;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8536a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Comparable f8537c;

    public /* synthetic */ a(Object obj, Comparable comparable, int i10) {
        this.f8536a = i10;
        this.b = obj;
        this.f8537c = comparable;
    }

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        FragmentMimojiBottomList.c cVar;
        l lVar;
        switch (this.f8536a) {
            case 0:
                l lVar2 = (l) this.b;
                lVar2.getClass();
                Log.d("MIMOJI_AvatarRepository", "download ok: ", new Object[0]);
                Yc.b bVarA = Yc.b.a();
                if (bVarA != null) {
                    bVarA.Mf();
                }
                if (!lVar2.f8558l && (cVar = lVar2.f8553g) != null) {
                    FragmentMimojiBottomList fragmentMimojiBottomList = FragmentMimojiBottomList.this;
                    ProgressDialog progressDialog = fragmentMimojiBottomList.f19370V;
                    if (progressDialog != null) {
                        progressDialog.s(100);
                        if (fragmentMimojiBottomList.f19370V.isShowing()) {
                            fragmentMimojiBottomList.f19370V.dismiss();
                        }
                    }
                    if (!fragmentMimojiBottomList.isAdded() && (lVar = fragmentMimojiBottomList.f19399x) != null) {
                        lVar.f8553g = null;
                        lVar.f8552f = null;
                    }
                    fragmentMimojiBottomList.f19379d0.f8611l = false;
                    AlertDialog alertDialog = fragmentMimojiBottomList.f19372Y;
                    if (alertDialog != null && alertDialog.isShowing()) {
                        fragmentMimojiBottomList.f19372Y.dismiss();
                    }
                    Z.a.g().B(true);
                    if (fragmentMimojiBottomList.f19382f0 != -1) {
                        Yc.b bVarA2 = Yc.b.a();
                        if ("create_item_download".equals(fragmentMimojiBottomList.f19375a0)) {
                            fragmentMimojiBottomList.wi((AvatarItem) this.f8537c);
                        } else if ("edit_item_download".equals(fragmentMimojiBottomList.f19375a0)) {
                            if (bVarA2 != null && fragmentMimojiBottomList.f19373Z) {
                                fragmentMimojiBottomList.ui(bVarA2);
                            } else {
                                Log.e(((BaseFragmentV2) fragmentMimojiBottomList).TAG, "MIMOJI CLICK disable, waiting init finish", new Object[0]);
                            }
                        }
                        break;
                    }
                }
                break;
            default:
                if (((Boolean) obj).booleanValue() || !C2802g.d()) {
                    c1.i.a((Activity) this.b, (String) this.f8537c);
                }
                break;
        }
    }
}
