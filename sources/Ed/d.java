package Ed;

import Ad.f;
import Cg.m;
import Cg.p;
import android.text.TextUtils;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.faceunity.core.avatar.model.Avatar;
import com.faceunity.core.entity.FUAnimationBundleData;
import com.faceunity.core.entity.FUBundleData;
import com.faceunity.core.entity.FUCoordinate3DData;
import com.faceunity.core.faceunity.FURenderKit;
import com.faceunity.core.faceunity.FUSceneKit;
import com.faceunity.toolbox.utils.FUVerifyUtils;
import kotlin.jvm.internal.l;
import org.json.JSONArray;
import org.json.JSONObject;
import xd.C3635a;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f2237a;
    public final FURenderKit b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FUSceneKit f2238c;

    public d(c mEditorSourceRepo) {
        l.f(mEditorSourceRepo, "mEditorSourceRepo");
        this.f2237a = mEditorSourceRepo;
        this.b = FURenderKit.INSTANCE.getInstance();
        this.f2238c = FUSceneKit.INSTANCE.getInstance();
    }

    public static f a(JSONObject jSONObject, String str, Avatar avatar) {
        FUAnimationBundleData fUAnimationBundleData;
        FUBundleData component;
        String str2 = C3635a.f30146a;
        f fVar = null;
        if (jSONObject.has("width") && jSONObject.has("height") && jSONObject.has("animation")) {
            int iOptInt = jSONObject.optInt("width");
            int iOptInt2 = jSONObject.optInt("height");
            String strOptString = jSONObject.optString("animation");
            if (FUVerifyUtils.isNotBlank(strOptString)) {
                l.c(strOptString);
                fUAnimationBundleData = new FUAnimationBundleData(strOptString, null, null, false, null, 0, null, null, null, TypedValues.PositionType.TYPE_POSITION_TYPE, null);
            } else {
                fUAnimationBundleData = null;
            }
            if (iOptInt > 0 && iOptInt2 > 0 && fUAnimationBundleData != null) {
                fVar = new f(iOptInt, iOptInt2, fUAnimationBundleData, str);
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("position");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() == 3) {
                    fVar.e = new FUCoordinate3DData((float) jSONArrayOptJSONArray.optDouble(0), (float) jSONArrayOptJSONArray.optDouble(1), (float) jSONArrayOptJSONArray.optDouble(2));
                }
                if (jSONObject.has("rotate")) {
                    fVar.f912f = Float.valueOf((float) jSONObject.optDouble("rotate"));
                }
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("camera");
                if (jSONObjectOptJSONObject != null && (component = avatar.getComponent("age")) != null) {
                    String path = component.getPath();
                    String strN = "";
                    if (!TextUtils.isEmpty(path)) {
                        String strSubstring = path.substring(p.Z(6, path, "/") + 1);
                        l.e(strSubstring, "substring(...)");
                        strN = m.N(strSubstring, ".bundle", "");
                    }
                    if (jSONObjectOptJSONObject.has(strN.concat("_camera"))) {
                        String strOptString2 = jSONObjectOptJSONObject.optString(strN.concat("_camera"));
                        if (FUVerifyUtils.isNotBlank(strOptString2)) {
                            l.c(strOptString2);
                            fVar.f913g = new FUAnimationBundleData(strOptString2, null, null, false, null, 0, null, null, null, TypedValues.PositionType.TYPE_POSITION_TYPE, null);
                        }
                    } else {
                        String strOptString3 = jSONObjectOptJSONObject.optString("common_camera");
                        if (FUVerifyUtils.isNotBlank(strOptString3)) {
                            l.c(strOptString3);
                            fVar.f913g = new FUAnimationBundleData(strOptString3, null, null, false, null, 0, null, null, null, TypedValues.PositionType.TYPE_POSITION_TYPE, null);
                        }
                    }
                }
                String strOptString4 = jSONObject.optString("light");
                if (FUVerifyUtils.isNotBlank(strOptString4)) {
                    l.c(strOptString4);
                    fVar.f914h = new FUBundleData(strOptString4, null, null, null, 14, null);
                }
                if (jSONObject.has("timeDelta")) {
                    fVar.f915i = jSONObject.optInt("timeDelta");
                }
            }
        }
        return fVar;
    }
}
