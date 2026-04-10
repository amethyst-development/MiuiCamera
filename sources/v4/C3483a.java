package v4;

import Ib.g;
import Ib.i;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import c5.C1426a;
import com.android.camera.fragment.beauty.C1497p;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import f0.d0;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.l;
import w4.C3582a;
import w4.C3583b;
import w4.e;
import w7.C3593b;
import x4.C3620a;
import x4.c;

/* JADX INFO: renamed from: v4.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3483a {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final void a(String str, String str2) {
        if (TextUtils.isEmpty(str2) || str == null) {
            return;
        }
        int iHashCode = str.hashCode();
        if (iHashCode != 1568) {
            if (iHashCode != 1569) {
                if (iHashCode != 1571) {
                    if (iHashCode == 1572) {
                        if (str.equals("15")) {
                            i iVar = new i();
                            iVar.f3746a = "key_beauty_click";
                            g gVar = new g();
                            gVar.f3742a = new LinkedHashMap();
                            gVar.b = new LinkedHashMap();
                            gVar.e = new LinkedHashMap();
                            iVar.b = gVar;
                            l.c(str2);
                            iVar.c(C3484b.a(str2), "attr_operate_state");
                            iVar.b(new C3620a());
                            iVar.d();
                            return;
                        }
                        return;
                    }
                    switch (iHashCode) {
                        case -1979976508:
                            if (!str.equals("FrontPortrait")) {
                            }
                            l.c(str2);
                            x4.b bVar = new x4.b("attr_click_makeup_tab_item", C3484b.a(str2), "click");
                            i iVar2 = new i();
                            iVar2.f3746a = "key_beauty_click";
                            g gVar2 = new g();
                            gVar2.f3742a = new LinkedHashMap();
                            gVar2.b = new LinkedHashMap();
                            gVar2.e = new LinkedHashMap();
                            iVar2.b = gVar2;
                            iVar2.b(new C3620a());
                            iVar2.b(new c());
                            iVar2.a(bVar);
                            iVar2.c("icon", "attr_menu_place");
                            iVar2.d();
                            break;
                        case -1613019907:
                            if (!str.equals("FrontCapture")) {
                            }
                            l.c(str2);
                            x4.b bVar2 = new x4.b("attr_click_makeup_tab_item", C3484b.a(str2), "click");
                            i iVar22 = new i();
                            iVar22.f3746a = "key_beauty_click";
                            g gVar22 = new g();
                            gVar22.f3742a = new LinkedHashMap();
                            gVar22.b = new LinkedHashMap();
                            gVar22.e = new LinkedHashMap();
                            iVar22.b = gVar22;
                            iVar22.b(new C3620a());
                            iVar22.b(new c());
                            iVar22.a(bVar2);
                            iVar22.c("icon", "attr_menu_place");
                            iVar22.d();
                            break;
                        case -659186668:
                            if (!str.equals("FrontTextureCapture")) {
                            }
                            l.c(str2);
                            x4.b bVar22 = new x4.b("attr_click_makeup_tab_item", C3484b.a(str2), "click");
                            i iVar222 = new i();
                            iVar222.f3746a = "key_beauty_click";
                            g gVar222 = new g();
                            gVar222.f3742a = new LinkedHashMap();
                            gVar222.b = new LinkedHashMap();
                            gVar222.e = new LinkedHashMap();
                            iVar222.b = gVar222;
                            iVar222.b(new C3620a());
                            iVar222.b(new c());
                            iVar222.a(bVar22);
                            iVar222.c("icon", "attr_menu_place");
                            iVar222.d();
                            break;
                        case -277328976:
                            if (!str.equals("RearPolaroid")) {
                            }
                            break;
                        case -131684238:
                            if (!str.equals("FrontClassicalCapture")) {
                            }
                            l.c(str2);
                            x4.b bVar222 = new x4.b("attr_click_makeup_tab_item", C3484b.a(str2), "click");
                            i iVar2222 = new i();
                            iVar2222.f3746a = "key_beauty_click";
                            g gVar2222 = new g();
                            gVar2222.f3742a = new LinkedHashMap();
                            gVar2222.b = new LinkedHashMap();
                            gVar2222.e = new LinkedHashMap();
                            iVar2222.b = gVar2222;
                            iVar2222.b(new C3620a());
                            iVar2222.b(new c());
                            iVar2222.a(bVar222);
                            iVar2222.c("icon", "attr_menu_place");
                            iVar2222.d();
                            break;
                        case -88020609:
                            if (!str.equals("RearPortrait")) {
                            }
                            l.c(str2);
                            x4.b bVar2222 = new x4.b("attr_click_makeup_tab_item", C3484b.a(str2), "click");
                            i iVar22222 = new i();
                            iVar22222.f3746a = "key_beauty_click";
                            g gVar22222 = new g();
                            gVar22222.f3742a = new LinkedHashMap();
                            gVar22222.b = new LinkedHashMap();
                            gVar22222.e = new LinkedHashMap();
                            iVar22222.b = gVar22222;
                            iVar22222.b(new C3620a());
                            iVar22222.b(new c());
                            iVar22222.a(bVar2222);
                            iVar22222.c("icon", "attr_menu_place");
                            iVar22222.d();
                            break;
                        case 57:
                            if (!str.equals("9")) {
                            }
                            break;
                        case 110578914:
                            if (!str.equals("RearCapture")) {
                            }
                            l.c(str2);
                            x4.b bVar22222 = new x4.b("attr_click_makeup_tab_item", C3484b.a(str2), "click");
                            i iVar222222 = new i();
                            iVar222222.f3746a = "key_beauty_click";
                            g gVar222222 = new g();
                            gVar222222.f3742a = new LinkedHashMap();
                            gVar222222.b = new LinkedHashMap();
                            gVar222222.e = new LinkedHashMap();
                            iVar222222.b = gVar222222;
                            iVar222222.b(new C3620a());
                            iVar222222.b(new c());
                            iVar222222.a(bVar22222);
                            iVar222222.c("icon", "attr_menu_place");
                            iVar222222.d();
                            break;
                        case 294836001:
                            if (!str.equals("FrontFoldedRecordVideo")) {
                            }
                            break;
                        case 724410440:
                            if (!str.equals("FrontShortVideo")) {
                            }
                            break;
                        case 1257934049:
                            if (!str.equals("FrontRecordVideo")) {
                            }
                            l.c(str2);
                            x4.b bVar222222 = new x4.b("attr_click_makeup_tab_item", C3484b.a(str2), "click");
                            i iVar2222222 = new i();
                            iVar2222222.f3746a = "key_beauty_click";
                            g gVar2222222 = new g();
                            gVar2222222.f3742a = new LinkedHashMap();
                            gVar2222222.b = new LinkedHashMap();
                            gVar2222222.e = new LinkedHashMap();
                            iVar2222222.b = gVar2222222;
                            iVar2222222.b(new C3620a());
                            iVar2222222.b(new c());
                            iVar2222222.a(bVar222222);
                            iVar2222222.c("icon", "attr_menu_place");
                            iVar2222222.d();
                            break;
                        case 1509209541:
                            if (!str.equals("FrontMakeupsCapture")) {
                            }
                            l.c(str2);
                            x4.b bVar2222222 = new x4.b("attr_click_makeup_tab_item", C3484b.a(str2), "click");
                            i iVar22222222 = new i();
                            iVar22222222.f3746a = "key_beauty_click";
                            g gVar22222222 = new g();
                            gVar22222222.f3742a = new LinkedHashMap();
                            gVar22222222.b = new LinkedHashMap();
                            gVar22222222.e = new LinkedHashMap();
                            iVar22222222.b = gVar22222222;
                            iVar22222222.b(new C3620a());
                            iVar22222222.b(new c());
                            iVar22222222.a(bVar2222222);
                            iVar22222222.c("icon", "attr_menu_place");
                            iVar22222222.d();
                            break;
                        case 1660295750:
                            if (!str.equals("RearRecordVideo")) {
                            }
                            l.c(str2);
                            x4.b bVar22222222 = new x4.b("attr_click_makeup_tab_item", C3484b.a(str2), "click");
                            i iVar222222222 = new i();
                            iVar222222222.f3746a = "key_beauty_click";
                            g gVar222222222 = new g();
                            gVar222222222.f3742a = new LinkedHashMap();
                            gVar222222222.b = new LinkedHashMap();
                            gVar222222222.e = new LinkedHashMap();
                            iVar222222222.b = gVar222222222;
                            iVar222222222.b(new C3620a());
                            iVar222222222.b(new c());
                            iVar222222222.a(bVar22222222);
                            iVar222222222.c("icon", "attr_menu_place");
                            iVar222222222.d();
                            break;
                        case 1727859782:
                            if (!str.equals("FrontSuperNight")) {
                            }
                            break;
                        case 2068467571:
                            if (!str.equals("FrontAIWatermark")) {
                            }
                            break;
                        case 2125682421:
                            if (!str.equals("FrontPolaroid")) {
                            }
                            break;
                        default:
                            switch (iHashCode) {
                                case 49:
                                    if (!str.equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE)) {
                                    }
                                    break;
                                case 50:
                                    if (!str.equals(ExifInterface.GPS_MEASUREMENT_2D)) {
                                    }
                                    break;
                                case 51:
                                    if (!str.equals(ExifInterface.GPS_MEASUREMENT_3D)) {
                                    }
                                    break;
                                case 52:
                                    if (!str.equals("4")) {
                                    }
                                    break;
                                case 53:
                                    if (!str.equals("5")) {
                                    }
                                    break;
                                case 54:
                                    if (str.equals("6")) {
                                        i iVar3 = new i();
                                        iVar3.f3746a = "key_body_slim";
                                        g gVar3 = new g();
                                        gVar3.f3742a = new LinkedHashMap();
                                        gVar3.b = new LinkedHashMap();
                                        gVar3.e = new LinkedHashMap();
                                        iVar3.b = gVar3;
                                        l.c(str2);
                                        iVar3.c(C3484b.a(str2), "attr_port");
                                        iVar3.b(new C3620a());
                                        iVar3.d();
                                        break;
                                    }
                                    break;
                            }
                            break;
                    }
                    return;
                }
                if (!str.equals("14")) {
                    return;
                }
            } else if (!str.equals("12")) {
                return;
            }
        } else if (!str.equals("11")) {
            return;
        }
        i iVar4 = new i();
        iVar4.f3746a = "key_beauty_face";
        g gVar4 = new g();
        gVar4.f3742a = new LinkedHashMap();
        gVar4.b = new LinkedHashMap();
        gVar4.e = new LinkedHashMap();
        iVar4.b = gVar4;
        l.c(str2);
        iVar4.c(C3484b.a(str2), "attr_port");
        iVar4.b(new C3620a());
        iVar4.d();
    }

    public static final void b(int i10, boolean z4, C1497p c1497p, long j10, int i11) {
        d0 d0Var = (d0) Z.a.i().v(d0.class);
        if (d0Var == null) {
            return;
        }
        boolean z7 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        C3582a c3582a = new C3582a(c1497p, i10, j10);
        if (z4) {
            e eVar = new e(i11, c1497p);
            i iVar = new i();
            iVar.f3746a = "key_beauty";
            g gVar = new g();
            gVar.f3742a = new LinkedHashMap();
            gVar.b = new LinkedHashMap();
            gVar.e = new LinkedHashMap();
            iVar.b = gVar;
            iVar.a(c3582a);
            iVar.a(eVar);
            iVar.d();
            return;
        }
        if (c1497p != null && c1497p.b()) {
            i iVar2 = new i();
            iVar2.f3746a = "key_body_slim";
            g gVar2 = new g();
            gVar2.f3742a = new LinkedHashMap();
            gVar2.b = new LinkedHashMap();
            gVar2.e = new LinkedHashMap();
            iVar2.b = gVar2;
            iVar2.b(new C3583b(0));
            iVar2.a(c3582a);
            iVar2.a(c1497p);
            iVar2.d();
            return;
        }
        if (162 != i11 || c1497p == null || !c1497p.d() || !d0Var.f21817p) {
            i iVar3 = new i();
            iVar3.f3746a = "key_beauty";
            g gVar3 = new g();
            gVar3.f3742a = new LinkedHashMap();
            gVar3.b = new LinkedHashMap();
            gVar3.e = new LinkedHashMap();
            iVar3.b = gVar3;
            iVar3.a(c3582a);
            iVar3.d();
            return;
        }
        i iVar4 = new i();
        iVar4.f3746a = "key_beauty";
        g gVar4 = new g();
        gVar4.f3742a = new LinkedHashMap();
        gVar4.b = new LinkedHashMap();
        gVar4.e = new LinkedHashMap();
        iVar4.b = gVar4;
        iVar4.a(c3582a);
        iVar4.a(c1497p);
        iVar4.d();
    }

    public static final void c(int i10, String str, String str2) {
        String str3 = C1426a.f11683a;
        if (TextUtils.isEmpty(str3)) {
            str3 = "click";
        }
        if ("none".equals(str2)) {
            str2 = null;
        }
        x4.b bVar = new x4.b(str, str2, str3);
        i iVar = new i();
        iVar.f3746a = "key_beauty_click";
        g gVar = new g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.a(bVar);
        iVar.c("icon", "attr_menu_place");
        iVar.c(C1426a.j(i10), "attr_module_name");
        iVar.d();
    }
}
