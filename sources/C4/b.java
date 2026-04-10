package C4;

import A.C0542c0;
import A.M;
import Ca.a;
import Eg.V;
import Ib.f;
import Ib.g;
import Q4.c;
import android.app.ActivityManager;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import androidx.work.WorkRequest;
import b0.C1333y;
import b0.D;
import c5.C1426a;
import com.android.camera.BatteryDetector;
import com.android.camera.data.data.h;
import com.android.camera.data.data.j;
import com.android.camera.data.data.o;
import com.android.camera.data.data.runing.ComponentRunningTiltValue;
import com.android.camera.data.data.v;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.android.camera.fragment.beauty.C1497p;
import com.android.camera.log.Log;
import com.android.camera.module.L;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.idm.api.IDMServer;
import e0.q;
import f0.l0;
import j6.C2796a;
import j6.C2801f;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.Iterator;
import java.util.Map;
import k4.C2836a;
import kotlin.jvm.internal.l;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1659a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera.features.mode.polaroid.ui.FragmentPolaroidFrame.Cf(java.lang.String):void, u4.a.a():void, u4.a.a.create():java.util.List<Ib.f<? extends java.lang.Object>>] */
    public /* synthetic */ b(int i10) {
        this.f1659a = i10;
    }

    @Override // Ib.f
    public final String a() {
        switch (this.f1659a) {
            case 0:
                return "key_ambilight";
            case 1:
                return "key_camera_performance";
            case 2:
                return "key_common";
            case 3:
                return "key_instant_edit";
            case 4:
                return "M_capture_";
            case 5:
                return "M_idphoto";
            default:
                return "key_milive_music";
        }
    }

    @Override // Ib.f
    public final void b(Object obj, g params) throws Throwable {
        BufferedReader bufferedReader;
        Exception e;
        String strTrim;
        String componentValue;
        String componentValue2;
        int i10 = 3;
        switch (this.f1659a) {
            case 0:
                a aVar = (a) obj;
                l.f(params, "params");
                params.a(!aVar.e ? "disable" : Z.a.f().g("pref_camera_tripod_key", true) ? "on" : "off", "attr_tripod");
                boolean z4 = C3593b.f29847h;
                boolean zW1 = C3593b.C0436b.f29857a.w1();
                int i11 = aVar.f1657a;
                if (zW1) {
                    if (i11 == 0) {
                        i10 = 4;
                    } else if (i11 == 1) {
                        i10 = 5;
                    } else if (i11 == 2) {
                        i10 = 1;
                    } else if (i11 == 3) {
                        i10 = 2;
                    } else if (i11 != 4) {
                        i10 = i11;
                    }
                    i11 = i10;
                }
                params.a("value_" + i11, "attr_ambilight_scene_mode");
                params.a(String.valueOf(V.n(aVar.b)), "attr_cost_time");
                params.a(V.c(aVar.f1658c), "attr_auto_hibernation");
                params.a(String.valueOf(aVar.d), "attr_auto_hibernation_count");
                return;
            case 1:
                D4.a aVar2 = (D4.a) obj;
                l.f(params, "params");
                params.a(aVar2.f1839a, "attr_feature_name");
                Long l8 = aVar2.b;
                if (l8 != null) {
                    params.a(String.valueOf(V.n(V.n(l8.longValue()))), "attr_cost_time");
                }
                params.a(C2801f.b + "GB", "attr_system_memory");
                if (C2836a.f23251f == null) {
                    synchronized (C2836a.class) {
                        try {
                            if (C2836a.f23251f == null) {
                                C2836a.f23251f = new C2836a();
                            }
                        } finally {
                        }
                        break;
                    }
                }
                C2836a c2836a = C2836a.f23251f;
                c2836a.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                Long lValueOf = Long.valueOf(jCurrentTimeMillis);
                boolean z7 = jCurrentTimeMillis - c2836a.e.longValue() > WorkRequest.MIN_BACKOFF_MILLIS;
                if (z7) {
                    c2836a.e = lValueOf;
                }
                if (z7) {
                    C2836a.C0325a c0325a = c2836a.d;
                    Iterator<Map.Entry<String, String>> it = c0325a.entrySet().iterator();
                    while (it.hasNext()) {
                        String key = it.next().getKey();
                        BufferedReader bufferedReader2 = null;
                        try {
                            bufferedReader = new BufferedReader(new FileReader(key));
                            try {
                                try {
                                    StringBuilder sb2 = new StringBuilder();
                                    int i12 = 0;
                                    while (true) {
                                        String line = bufferedReader.readLine();
                                        if (line != null && i12 < 3) {
                                            i12++;
                                            sb2.append(line);
                                            sb2.append(" ");
                                        }
                                    }
                                    strTrim = sb2.toString().trim();
                                    try {
                                        bufferedReader.close();
                                    } catch (Exception unused) {
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    bufferedReader2 = bufferedReader;
                                    if (bufferedReader2 != null) {
                                        try {
                                            bufferedReader2.close();
                                            break;
                                        } catch (Exception unused2) {
                                        }
                                    }
                                    throw th;
                                }
                            } catch (Exception e2) {
                                e = e2;
                                Log.e("PSIUtils", "getInfoByPath ex=" + e.toString(), new Object[0]);
                                if (bufferedReader != null) {
                                    try {
                                        bufferedReader.close();
                                        break;
                                    } catch (Exception unused3) {
                                    }
                                }
                                strTrim = "";
                            }
                        } catch (Exception e4) {
                            bufferedReader = null;
                            e = e4;
                        } catch (Throwable th3) {
                            th = th3;
                        }
                        c0325a.put(key, strTrim);
                    }
                    boolean z10 = BatteryDetector.f12065j;
                    c2836a.f23252a = String.valueOf(BatteryDetector.a.f12072a.f12068f);
                }
                StringBuilder sb3 = new StringBuilder();
                hb.b bVarC = hb.b.c();
                Runtime runtime = bVarC.b;
                bVarC.d = runtime.totalMemory() >> 10;
                long jFreeMemory = runtime.freeMemory() >> 10;
                bVarC.e = jFreeMemory;
                long j10 = bVarC.d - jFreeMemory;
                bVarC.f22408f = j10;
                c2836a.f23253c = C0542c0.k(sb3, "%", (int) ((j10 / bVarC.f22407c) * 100.0f));
                StringBuilder sb4 = new StringBuilder();
                hb.b bVarC2 = hb.b.c();
                bVarC2.getClass();
                if (hb.b.f22404n == null) {
                    hb.b.f22404n = (ActivityManager) Global.getContext().getSystemService(IDMServer.PERSIST_TYPE_ACTIVITY);
                }
                ActivityManager activityManager = hb.b.f22404n;
                if (activityManager != null) {
                    ActivityManager.MemoryInfo memoryInfo = hb.b.f22405o;
                    activityManager.getMemoryInfo(memoryInfo);
                    bVarC2.f22409g = memoryInfo.availMem >> 10;
                }
                c2836a.b = M.e(bVarC2.f22409g >> 10, "", sb4);
                params.a(c2836a.d.get("/proc/pressure/memory"), "attr_memory");
                params.a(c2836a.d.get("/proc/pressure/cpu"), "attr_cpu");
                params.a(c2836a.d.get("/proc/pressure/io"), "attr_io");
                params.a(c2836a.d.get("/sys/class/thermal/thermal_message/board_sensor_temp"), "attr_temp");
                params.a(c2836a.f23252a, "attr_battery_level");
                params.a(c2836a.f23253c, "attr_jvm_used_rate");
                params.a(c2836a.b, "attr_sys_available_memory");
                return;
            case 2:
                H4.a aVar3 = (H4.a) obj;
                l.f(params, "params");
                int i13 = aVar3.b;
                z = i13 == 164 || i13 == 180;
                boolean z11 = C3593b.f29847h;
                C3593b.C0436b.f29857a.getClass();
                if (C3593b.d0() && z) {
                    return;
                }
                params.a(V.c(aVar3.f3301a), C3593b.d0() ? "attr_ai_audio_zoom_focus" : "attr_ai_audio_new");
                params.a("click", "attr_trigger_mode");
                params.a(C1426a.j(L.f15593a), "attr_value");
                return;
            case 3:
                I4.a aVar4 = (I4.a) obj;
                l.f(params, "params");
                String str = aVar4.f3696a;
                boolean zA = l.a(str, IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
                boolean z12 = aVar4.b;
                params.a((zA || l.a(str, ExifInterface.GPS_MEASUREMENT_2D)) ? z12 ? "black" : "white" : "none", "attr_value");
                if (TextUtils.equals(str, ExifInterface.GPS_MEASUREMENT_2D)) {
                    params.a(V.c(aVar4.f3697c), "attr_watermark_time");
                    params.a(z12 ? "color_black" : "color_white", "attr_watermark_color");
                    params.a(aVar4.d ? "location_on" : "location_off", "attr_watermark_location");
                }
                if (aVar4.e) {
                    int iK = h.K();
                    int iW = h.w(iK, false);
                    params.a(C1426a.c(iK), "attr_filter");
                    params.a(C1426a.d(iW), "attr_value_filter");
                    return;
                }
                return;
            case 4:
                c cVar = (c) obj;
                l.f(params, "params");
                int i14 = cVar.f7994a;
                if (i14 != -1) {
                    int i15 = i14 - 1;
                    params.a(i14 % 2 == 0 ? "none" : String.valueOf((360 - (i15 >= 0 ? i15 % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY : (i15 % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY) + CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY)) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY), "attr_lying_direct");
                }
                q qVarF = Z.a.f();
                int iB = qVarF.B(qVarF.f21573r);
                params.a(C1426a.b.get(cVar.b), "attr_trigger_mode");
                params.a(V.c(j.L()), "attr_liveshot");
                if (!Z.a.f().K() && C3593b.C0436b.f29857a.e.E4()) {
                    if (cVar.f7995c || !v.e0()) {
                        componentValue = "off";
                    } else {
                        Object objV = Z.a.i().v(ComponentRunningTiltValue.class);
                        l.c(objV);
                        componentValue = ((ComponentRunningTiltValue) objV).getComponentValue(iB);
                    }
                    params.a(componentValue, "attr_tiltshift");
                }
                params.a((h.e0(iB) || ((b0.L) C0542c0.g(b0.L.class)).isSwitchOn(iB)) ? TtmlNode.TEXT_EMPHASIS_AUTO : "off", "attr_predictive_shutter");
                if (cVar.d) {
                    params.a(Boolean.valueOf(C2796a.c(cVar.e)), "attr_heic");
                } else {
                    params.a(Boolean.FALSE, "attr_heic");
                }
                if (iB == 186) {
                    params.a(iB == 186 ? ((C1333y) C0542c0.g(C1333y.class)).getComponentValue(iB) : "off", "attr_document_mode");
                }
                if (cVar.f7996f) {
                    params.a(V.c(h.F0(iB)), "attr_near_range_mode");
                    params.a(V.c(cVar.f7997g), "attr_near_range_status");
                }
                if (cVar.f7998h) {
                    params.a(V.c(o.b0(163)), "attr_tele_fallback");
                    params.a(V.c(cVar.f7999i), "attr_tele_fallback_status");
                }
                params.a(V.c(!o.g0(iB)), "asd_super_night_tip");
                if (Z.a.f().f21564i.f21549a) {
                    boolean z13 = a.C0015a.f1707a.f1706a == 2;
                    if (h.Z0() && z13) {
                        z = true;
                    }
                    params.a(V.c(z), "attr_eye_focus");
                    return;
                }
                return;
            case 5:
                S4.a aVar5 = (S4.a) obj;
                l.f(params, "params");
                if (Z.a.f().N()) {
                    C1497p c1497p = aVar5.b;
                    if (c1497p != null) {
                        params.a(Integer.valueOf(c1497p.d), "attr_beauty_level");
                    }
                    l0 l0Var = (l0) Z.a.i().v(l0.class);
                    if (l0Var != null) {
                        params.a(l0Var.getComponentValue(163), "attr_timer");
                    }
                    D d = (D) Z.a.a().v(D.class);
                    if (d != null) {
                        componentValue2 = d.getComponentValue(163);
                        l.e(componentValue2, "getComponentValue(...)");
                    } else {
                        componentValue2 = SessionDescription.SUPPORTED_SDP_VERSION;
                    }
                    params.a(C1426a.e(componentValue2), "attr_flash_mode");
                    params.a(C1426a.g(componentValue2), "attr_torch_value");
                    int i16 = aVar5.f8387a;
                    params.a(C1426a.c(i16), "attr_filter");
                    params.a(C1426a.d(h.w(i16, false)), "attr_value_filter");
                    params.a(Wb.g.n(h.J(163)), "attr_zoom_ratio");
                    params.a("photo", "attr_mode");
                    return;
                }
                return;
            default:
                U4.a aVar6 = (U4.a) obj;
                l.f(params, "params");
                params.a(aVar6.f8771a, "attr_value");
                params.a("play_music", "attr_feature_name");
                params.a(String.valueOf(aVar6.b), "attr_music_time");
                params.a(aVar6.f8772c, "attr_menu_place");
                return;
        }
    }

    @Override // Ib.f
    public final Class c() {
        switch (this.f1659a) {
            case 0:
                return a.class;
            case 1:
                return D4.a.class;
            case 2:
                return H4.a.class;
            case 3:
                return I4.a.class;
            case 4:
                return c.class;
            case 5:
                return S4.a.class;
            default:
                return U4.a.class;
        }
    }
}
