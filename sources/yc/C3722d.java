package yc;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.l;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: yc.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3722d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f30396a = new LinkedHashMap();

    /* JADX INFO: renamed from: yc.d$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList<String> f30397a;
        public final ArrayList<String> b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ArrayList<String> f30398c;
        public final ArrayList<String> d;

        /* JADX INFO: renamed from: yc.d$a$a, reason: collision with other inner class name */
        public static final class C0454a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public ArrayList<String> f30399a;
            public ArrayList<String> b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public ArrayList<String> f30400c;
            public ArrayList<String> d;
        }

        public a(ArrayList<String> arrayList, ArrayList<String> arrayList2, ArrayList<String> arrayList3, ArrayList<String> arrayList4) {
            this.f30397a = arrayList;
            this.b = arrayList2;
            this.f30398c = arrayList3;
            this.d = arrayList4;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return l.a(this.f30397a, aVar.f30397a) && l.a(this.b, aVar.b) && l.a(this.f30398c, aVar.f30398c) && l.a(this.d, aVar.d);
        }

        public final int hashCode() {
            ArrayList<String> arrayList = this.f30397a;
            int iHashCode = (arrayList == null ? 0 : arrayList.hashCode()) * 31;
            ArrayList<String> arrayList2 = this.b;
            int iHashCode2 = (iHashCode + (arrayList2 == null ? 0 : arrayList2.hashCode())) * 31;
            ArrayList<String> arrayList3 = this.f30398c;
            int iHashCode3 = (iHashCode2 + (arrayList3 == null ? 0 : arrayList3.hashCode())) * 31;
            ArrayList<String> arrayList4 = this.d;
            return iHashCode3 + (arrayList4 != null ? arrayList4.hashCode() : 0);
        }

        public final String toString() {
            return "Orientation(tab=" + this.f30397a + ", iconDark=" + this.b + ", iconLight=" + this.f30398c + ", description=" + this.d + ")";
        }
    }

    public static ArrayList a(String str, JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
        if (jSONArrayOptJSONArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int length = jSONArrayOptJSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            String strOptString = jSONArrayOptJSONArray.optString(i10);
            if (strOptString != null) {
                if (strOptString.length() <= 0) {
                    strOptString = null;
                }
                if (strOptString != null) {
                    arrayList.add(strOptString);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }
}
