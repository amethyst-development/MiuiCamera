package I9;

import P8.l;
import P8.q;
import P8.v;
import Xe.G;
import Xe.k;
import com.xiaomi.camera.cloudconfig.mivi.data.entity.CameraControllerInfo;
import com.xiaomi.camera.cloudconfig.mivi.data.entity.MiviAppWhiteList;
import com.xiaomi.camera.cloudconfig.mivi.data.entity.MiviInfo4Entity;
import com.xiaomi.camera.cloudconfig.mivi.data.entity.MiviInfo4EntityJsonAdapter;
import com.xiaomi.camera.cloudconfig.mivi.data.entity.MiviPlatformInfo;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends l<MiviInfo4Entity> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MiviInfo4EntityJsonAdapter f3738a;
    public final G9.b b;

    public f(MiviInfo4EntityJsonAdapter miviInfo4EntityJsonAdapter, G9.b mapAdapter) {
        kotlin.jvm.internal.l.f(mapAdapter, "mapAdapter");
        this.f3738a = miviInfo4EntityJsonAdapter;
        this.b = mapAdapter;
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // P8.l
    public final MiviInfo4Entity fromJson(q reader) throws IOException {
        kotlin.jvm.internal.l.f(reader, "reader");
        Object objP = reader.p();
        Map map = objP instanceof Map ? (Map) objP : null;
        if (map == null) {
            return null;
        }
        MiviInfo4Entity miviInfo4EntityFromJsonValue = this.f3738a.fromJsonValue(map);
        Map<String, ? extends Object> mapM = G.M(map, k.V(new String[]{"version", "cameraControllerInfo", "miviPlatformInfo", "miviAppWhiteList"}));
        if (miviInfo4EntityFromJsonValue != null) {
            return miviInfo4EntityFromJsonValue.copy(miviInfo4EntityFromJsonValue.f18290a, miviInfo4EntityFromJsonValue.b, miviInfo4EntityFromJsonValue.f18291c, miviInfo4EntityFromJsonValue.d, mapM);
        }
        return null;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [P8.v, java.lang.Object] */
    @Override // P8.l
    public final void toJson(v writer, MiviInfo4Entity miviInfo4Entity) throws IOException {
        MiviInfo4Entity miviInfo4Entity2 = miviInfo4Entity;
        kotlin.jvm.internal.l.f(writer, "writer");
        if (miviInfo4Entity2 == null) {
            return;
        }
        LinkedHashMap linkedHashMapS = G.S(miviInfo4Entity2.e);
        String str = miviInfo4Entity2.f18290a;
        if (str != null) {
            linkedHashMapS.put("version", str);
        }
        CameraControllerInfo cameraControllerInfo = miviInfo4Entity2.b;
        if (cameraControllerInfo != null) {
            linkedHashMapS.put("cameraControllerInfo", cameraControllerInfo);
        }
        MiviPlatformInfo miviPlatformInfo = miviInfo4Entity2.f18291c;
        if (miviPlatformInfo != null) {
            linkedHashMapS.put("miviPlatformInfo", miviPlatformInfo);
        }
        MiviAppWhiteList miviAppWhiteList = miviInfo4Entity2.d;
        if (miviAppWhiteList != null) {
            linkedHashMapS.put("miviAppWhiteList", miviAppWhiteList);
        }
        this.b.toJson(writer, linkedHashMapS);
    }
}
