package R1;

import E2.s;
import H.d;
import H.m;
import V3.B;
import android.content.DialogInterface;
import android.view.View;
import android.widget.TextView;
import com.android.camera.R;
import com.android.camera.fragment.BaseFragmentUseGuide;
import com.android.camera.fragment.aiwatermark.FragmentAIWatermark;
import com.android.camera.fragment.top.FragmentTopAlert;
import com.android.camera.log.Log;
import com.xiaomi.microfilm.dualcam.mode.DualVideoGridModule;
import com.xiaomi.microfilm.vlog.vv.VVWorkspaceActivity;
import e0.q;
import f0.C2300b;
import java.util.ArrayList;
import miuix.appcompat.app.AlertDialog;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8129a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i10) {
        this.f8129a = i10;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        final m mVarJ;
        int i10;
        final TextView textView;
        int i11 = 1;
        Object obj = this.b;
        switch (this.f8129a) {
            case 0:
                final FragmentAIWatermark fragmentAIWatermark = (FragmentAIWatermark) obj;
                if (!fragmentAIWatermark.f13500n && (mVarJ = ((C2300b) Z.a.i().v(C2300b.class)).j()) != null) {
                    ArrayList<String> arrayList = H.d.d;
                    d.c.f3221a.getClass();
                    final ArrayList<String> arrayList2 = H.d.d;
                    if (!arrayList2.isEmpty() && (i10 = fragmentAIWatermark.f15081c) >= 0 && (textView = (TextView) fragmentAIWatermark.b[i10].g()) != null) {
                        int iIndexOf = arrayList2.indexOf(textView.getText().toString());
                        if (iIndexOf < 0) {
                            iIndexOf = 0;
                        }
                        String[] strArr = new String[arrayList2.size()];
                        arrayList2.toArray(strArr);
                        textView.setTag(Integer.valueOf(iIndexOf));
                        AlertDialog.a aVar = new AlertDialog.a(fragmentAIWatermark.getActivity());
                        aVar.H(R.string.f01);
                        aVar.G(strArr, iIndexOf, new s(textView, 1));
                        aVar.s(R.string.gm_, new DialogInterface.OnClickListener() { // from class: R1.e
                            /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.fragment.aiwatermark.FragmentAIWatermark.rf(com.android.camera.fragment.aiwatermark.FragmentAIWatermark):void */
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i12) {
                                Log.d(fragmentAIWatermark.TAG, "on cancel click.", new Object[0]);
                            }
                        });
                        aVar.B(R.string.fg5, new DialogInterface.OnClickListener() { // from class: R1.f
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i12) {
                                String str;
                                FragmentAIWatermark fragmentAIWatermark2 = fragmentAIWatermark;
                                fragmentAIWatermark2.getClass();
                                int iIntValue = ((Integer) textView.getTag()).intValue();
                                ArrayList arrayList3 = arrayList2;
                                if (iIntValue >= arrayList3.size() || (str = (String) arrayList3.get(iIntValue)) == null || str.isEmpty()) {
                                    return;
                                }
                                q qVarF = Z.a.f();
                                qVarF.f();
                                qVarF.q(mVarJ.f3225a, str);
                                qVarF.d();
                                fragmentAIWatermark2.We();
                            }
                        });
                        aVar.x(new G1.c(fragmentAIWatermark, i11));
                        aVar.A(new DialogInterface.OnShowListener() { // from class: R1.g
                            @Override // android.content.DialogInterface.OnShowListener
                            public final void onShow(DialogInterface dialogInterface) {
                                fragmentAIWatermark.f13500n = true;
                            }
                        });
                        aVar.L();
                        break;
                    }
                }
                break;
            case 1:
                ((BaseFragmentUseGuide) obj).lambda$initView$1(view);
                break;
            case 2:
                ((FragmentTopAlert) obj).lambda$addViewToTipLayout$10(view);
                break;
            case 3:
                ((DualVideoGridModule) obj).onConfirmClicked(view);
                break;
            case 4:
                int i12 = VVWorkspaceActivity.f18966p;
                ((VVWorkspaceActivity) obj).Ji(true);
                break;
            default:
                ((com.xiaomi.mimoji.common.module.a) obj).getClass();
                B bA = B.a();
                if (bA != null) {
                    bA.x5(1);
                }
                break;
        }
    }
}
