package c2;

import com.android.camera.fragment.film.FilmItem;
import com.android.camera.resource.BaseResourceItem;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: c2.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1416a extends c4.f<FilmItem> {
    @Override // c4.f
    public final JSONArray d(JSONObject jSONObject) {
        return jSONObject.optJSONArray("data");
    }

    @Override // c4.f
    public final String e(String str) {
        return "";
    }

    @Override // c4.f
    public final void f(JSONObject jSONObject) {
    }

    @Override // c4.f
    public final BaseResourceItem g(JSONObject jSONObject, int i10) {
        FilmItem filmItem = new FilmItem();
        filmItem.parseSummaryData(jSONObject, i10);
        return filmItem;
    }

    @Override // c4.f
    public final void h(String str, String str2) {
    }
}
