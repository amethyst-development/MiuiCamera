package A;

import A.C0546d;
import A.D0;
import A3.P0;
import Eg.C0833f;
import L0.L;
import L0.P;
import android.content.Context;
import android.content.IntentFilter;
import com.android.camera.Camera;
import com.android.camera.log.Log;
import com.google.mlkit.common.MlKitException;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.cloudfilter.constant.CameraType;
import com.xiaomi.camera.cloudfilter.entity.CloudFilter;
import com.xiaomi.camera.cloudfilter.entity.CloudFilterData;
import com.xiaomi.camera.cloudfilter.entity.CloudFilterItem;
import com.xiaomi.camera.cloudfilter.entity.DataFilter;
import com.xiaomi.camera.cloudfilter.entity.ModeCategory;
import j6.C2796a;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Collectors;
import w7.C3593b;

/* JADX INFO: renamed from: A.y1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0652y1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f429a;
    public final /* synthetic */ Camera b;

    public /* synthetic */ RunnableC0652y1(Camera camera, int i10) {
        this.f429a = i10;
        this.b = camera;
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE, MOVE_EXCEPTION, INVOKE, MOVE_EXCEPTION] complete} */
    @Override // java.lang.Runnable
    public final void run() {
        int i10;
        BufferedReader bufferedReader;
        switch (this.f429a) {
            case 0:
                AtomicBoolean atomicBoolean = Camera.f12073b2;
                Camera camera = this.b;
                camera.getClass();
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.REBOOT");
                intentFilter.addAction("android.intent.action.ACTION_SHUTDOWN");
                intentFilter.addAction("com.android.camera.action.SPEECH_SHUTTER");
                int iD = C2796a.d();
                Camera.e eVar = camera.f12102Y1;
                camera.registerReceiver(eVar, intentFilter, iD);
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction("android.media.action.VOICE_COMMAND");
                camera.registerReceiver(eVar, intentFilter2, "com.xiaomi.camera.AUX_CONTROL", null, C2796a.d());
                camera.f12123s1 = true;
                IntentFilter intentFilter3 = new IntentFilter();
                intentFilter3.addAction("android.intent.action.MEDIA_EJECT");
                intentFilter3.addAction("android.intent.action.MEDIA_MOUNTED");
                intentFilter3.addAction("android.intent.action.MEDIA_UNMOUNTED");
                intentFilter3.addAction("android.intent.action.MEDIA_SCANNER_STARTED");
                intentFilter3.addAction("android.intent.action.MEDIA_SCANNER_FINISHED");
                intentFilter3.addDataScheme("file");
                camera.registerReceiver(camera.f12104Z1, intentFilter3, C2796a.d());
                boolean z4 = C3593b.f29847h;
                C3593b.C0436b.f29857a.A0();
                return;
            default:
                AtomicBoolean atomicBoolean2 = Camera.f12073b2;
                this.b.getClass();
                boolean z7 = C3593b.f29847h;
                C3593b c3593b = C3593b.C0436b.f29857a;
                if (!c3593b.e.d7()) {
                    c3593b.C1();
                }
                if (l4.C.q()) {
                    return;
                }
                boolean zC3 = c3593b.e.c3();
                We.n nVar = S0.r.f8364a;
                C0833f.b(Eg.G.a(Eg.X.f2441a), null, new S0.q(zC3, null), 3);
                Context context = Global.getContext();
                HashMap map = S0.i.b;
                String str = zC3 ? "cloudfilter/cloud_filter_custom.json" : "cloudfilter/cloud_filter_not_custom.json";
                StringBuilder sb2 = new StringBuilder();
                try {
                    bufferedReader = new BufferedReader(new InputStreamReader(context.getResources().getAssets().open(str)));
                } catch (IOException e) {
                    Log.w("CloudFilterUtils", e);
                }
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            bufferedReader.close();
                            final CloudFilterData cloudFilterData = (CloudFilterData) C0555e3.b(CloudFilterData.class, sb2.toString());
                            HashMap map2 = new HashMap();
                            final ArrayList<ModeCategory> arrayList = new ArrayList();
                            final ArrayList arrayList2 = new ArrayList();
                            final ArrayList arrayList3 = new ArrayList();
                            if (cloudFilterData != null && cloudFilterData.getData() != null) {
                                cloudFilterData.getData().forEach(new Consumer() { // from class: S0.f
                                    @Override // java.util.function.Consumer
                                    public final void accept(Object obj) {
                                        final DataFilter dataFilter = (DataFilter) obj;
                                        List<Integer> backFilterList = dataFilter.getBackFilterList();
                                        final CloudFilterData cloudFilterData2 = cloudFilterData;
                                        ArrayList arrayList4 = arrayList2;
                                        backFilterList.forEach(new g(0, cloudFilterData2, arrayList4));
                                        List list = (List) arrayList4.stream().map(new h(0, dataFilter, cloudFilterData2)).filter(new P(1)).filter(new C0546d(2)).collect(Collectors.toList());
                                        List<Integer> frontFilterList = dataFilter.getFrontFilterList();
                                        ArrayList arrayList5 = arrayList3;
                                        frontFilterList.forEach(new P0(1, cloudFilterData2, arrayList5));
                                        List list2 = (List) arrayList5.stream().map(new Function() { // from class: S0.b
                                            @Override // java.util.function.Function
                                            public final Object apply(Object obj2) {
                                                CloudFilter cloudFilter = (CloudFilter) obj2;
                                                int value = CameraType.CAMERA_FRONT_ID.getValue();
                                                DataFilter dataFilter2 = dataFilter;
                                                return new CloudFilterItem(value, dataFilter2.getModuleName(), dataFilter2.getModuleType(), dataFilter2.getCategoryType(), cloudFilter.getExtra(), cloudFilter.getFilterId(), cloudFilter.getImgUrl(), cloudFilter.getNewImgUrl(), cloudFilter.getInitValue(), cloudFilter.getName(), cloudFilter.getNameId(), cloudFilter.getRenderType(), cloudFilter.getResUrl(), cloudFilterData2.getFilterConfig().getTranslation(), Boolean.parseBoolean(cloudFilter.isLeicaFilter()), cloudFilter.getFilterType(), cloudFilter.getFilterTypeIconUrl(), cloudFilter.getSupportDeviceList(), cloudFilter.getUnSupportDeviceList());
                                            }
                                        }).filter(new D0(3)).filter(new L(1)).collect(Collectors.toList());
                                        arrayList4.clear();
                                        arrayList5.clear();
                                        list.addAll(list2);
                                        if (list.isEmpty()) {
                                            return;
                                        }
                                        arrayList.add(new ModeCategory(dataFilter.getModuleType(), list, dataFilter.getModuleName()));
                                    }
                                });
                                arrayList.forEach(new G(28));
                                map2 = new HashMap();
                                for (ModeCategory modeCategory : arrayList) {
                                    List list = (List) modeCategory.getFilterList().stream().map(new C0630u(12)).collect(Collectors.toList());
                                    switch (modeCategory.getModeType()) {
                                        case 1:
                                            i10 = 163;
                                            break;
                                        case 2:
                                            i10 = 167;
                                            break;
                                        case 3:
                                            i10 = 175;
                                            break;
                                        case 4:
                                            i10 = MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR;
                                            break;
                                        case 5:
                                            i10 = 225;
                                            break;
                                        case 6:
                                            i10 = 171;
                                            break;
                                        case 7:
                                            i10 = 228;
                                            break;
                                        case 8:
                                            i10 = 162;
                                            break;
                                        case 9:
                                            i10 = 180;
                                            break;
                                        case 10:
                                            i10 = 169;
                                            break;
                                        case 11:
                                            i10 = 164;
                                            break;
                                        case 12:
                                            i10 = 227;
                                            break;
                                        case 13:
                                            i10 = 190;
                                            break;
                                        default:
                                            i10 = 0;
                                            break;
                                    }
                                    if (map2.containsKey(Integer.valueOf(i10))) {
                                        ((List) map2.get(Integer.valueOf(i10))).addAll(list);
                                    } else {
                                        map2.put(Integer.valueOf(i10), list);
                                    }
                                }
                                We.n nVar2 = S0.r.f8364a;
                                C0833f.b(Eg.G.a(Eg.X.f2441a), Lg.b.f5006a, new S0.o(map2, null), 2);
                            }
                            S0.i.b = map2;
                            return;
                        }
                        sb2.append(line);
                    } finally {
                        try {
                            break;
                        } catch (Throwable th2) {
                        }
                    }
                }
                break;
        }
    }
}
