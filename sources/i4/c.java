package i4;

import Xb.t;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.android.camera.R;
import com.android.camera.data.data.o;
import com.android.camera.shutterstyle.ShutterStyleFragment;
import com.android.camera2.compat.theme.MiThemeCompat;
import j6.C2802g;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import l5.s;
import l5.v;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f22584a = {"custom_shutter_custom1", "custom_shutter_custom2", "custom_shutter_custom3", "custom_shutter_custom4"};

    public static ArrayList<b> a() {
        ArrayList<b> arrayList = new ArrayList<>(11);
        arrayList.addAll(ShutterStyleFragment.d);
        ArrayList arrayList2 = new ArrayList();
        String[] strArr = f22584a;
        for (int i10 = 0; i10 < 4; i10++) {
            String str = strArr[i10];
            String strF = o.f(str);
            if (!TextUtils.isEmpty(strF)) {
                if (t.i(Uri.parse(strF).getPath())) {
                    arrayList2.add(strF);
                } else {
                    o.v0(str, "");
                }
            }
        }
        List list = (List) arrayList2.stream().sorted().collect(Collectors.toList());
        for (int i11 = 0; i11 < 4; i11++) {
            o.v0(strArr[i11], "");
        }
        for (int i12 = 0; i12 < list.size(); i12++) {
            String str2 = (String) list.get(i12);
            o.v0(strArr[i12], str2);
            String str3 = strArr[i12];
            b bVar = new b();
            bVar.b = str2;
            bVar.f22583c = R.string.fee;
            bVar.d = str3;
            arrayList.add(bVar);
        }
        if (!C2802g.e()) {
            arrayList.add(new b("custom_shutter_more", R.string.f4i, MiThemeCompat.getImpl().getOperationBottom().getBottomResOverlay(R.drawable.custom_shutter_more)));
        }
        return arrayList;
    }

    public static void b(String str, v vVar) {
        str.getClass();
        switch (str) {
            case "custom_shutter_equip":
                vVar.p(1).l(1.0f);
                vVar.p(2).l(1.0f);
                vVar.p(2).j(255);
                break;
            case "custom_shutter_white":
                vVar.p(1).l(1.0f);
                vVar.p(2).l(1.0f);
                vVar.p(3).l(1.0f);
                vVar.p(3).j(255);
                vVar.p(2).j(255);
                vVar.p(0).j(255);
                break;
            case "custom_shutter_red":
                vVar.p(1).l(1.0f);
                vVar.p(2).l(1.0f);
                vVar.p(3).l(1.0f);
                vVar.p(2).j(255);
                vVar.p(0).j(255);
                break;
            case "custom_shutter_dark":
                vVar.p(3).j(0);
                vVar.p(2).l(1.0f);
                vVar.p(1).j(255);
                vVar.p(0).j(0);
                break;
            case "custom_shutter_gold":
                vVar.p(1).l(1.0f);
                vVar.p(2).l(1.0f);
                vVar.p(3).l(1.0f);
                vVar.p(3).j(0);
                vVar.p(2).j(0);
                s sVarP = vVar.p(1);
                sVarP.f23758t = 0;
                sVarP.f23757s = sVarP.f23756r;
                vVar.p(0).j(255);
                break;
            case "custom_shutter_grey":
                vVar.p(1).l(1.0f);
                vVar.p(2).l(1.0f);
                vVar.p(3).l(1.0f);
                vVar.p(2).j(255);
                vVar.p(0).j(255);
                break;
        }
    }

    public static void c(Context context, String str, v vVar) {
        switch (str) {
            case "custom_shutter_equip":
                vVar.o(context, R.drawable.custom_shutter_equip_1);
                vVar.o(context, R.drawable.custom_shutter_equip_2);
                vVar.o(context, R.drawable.custom_shutter_equip_3);
                break;
            case "custom_shutter_white":
                vVar.o(context, R.drawable.custom_shutter_gold_1);
                vVar.o(context, R.drawable.custom_shutter_white_1_5);
                vVar.o(context, R.drawable.custom_shutter_white_2);
                vVar.o(context, R.drawable.custom_shutter_white_3);
                break;
            case "custom_shutter_red":
                vVar.o(context, R.drawable.custom_shutter_gold_1);
                vVar.o(context, R.drawable.custom_shutter_red_2);
                vVar.o(context, R.drawable.custom_shutter_red_3);
                vVar.o(context, R.drawable.custom_shutter_red_45);
                break;
            case "custom_shutter_dark":
                vVar.o(context, R.drawable.custom_shutter_gold_1);
                vVar.o(context, R.drawable.custom_shutter_dark_2);
                vVar.o(context, R.drawable.custom_shutter_dark_3);
                vVar.o(context, R.drawable.custom_shutter_dark_4);
                s sVarP = vVar.p(3);
                sVarP.j(0);
                sVarP.b();
                s sVarP2 = vVar.p(0);
                sVarP2.j(0);
                sVarP2.b();
                break;
            case "custom_shutter_gold":
                vVar.o(context, R.drawable.custom_shutter_gold_1);
                vVar.o(context, R.drawable.custom_shutter_gold_23);
                vVar.o(context, R.drawable.custom_shutter_gold_4);
                vVar.o(context, R.drawable.custom_shutter_gold_5);
                s sVarP3 = vVar.p(2);
                sVarP3.j(0);
                sVarP3.b();
                s sVarP4 = vVar.p(3);
                sVarP4.j(0);
                sVarP4.b();
                break;
            case "custom_shutter_grey":
                vVar.o(context, R.drawable.custom_shutter_gold_1);
                vVar.o(context, R.drawable.custom_shutter_grey_1_5);
                vVar.o(context, R.drawable.custom_shutter_grey_2);
                vVar.o(context, R.drawable.custom_shutter_grey_34);
                break;
        }
    }
}
