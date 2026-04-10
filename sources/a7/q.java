package a7;

import A.P;
import com.xiaomi.onetrack.util.ab;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.StringTokenizer;

/* JADX INFO: loaded from: classes2.dex */
public final class q implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f10769a;

    public static final class a extends StringTokenizer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f10770a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f10771c;

        public a(String str) {
            super(str, "<,>", true);
            this.f10770a = str;
        }

        @Override // java.util.StringTokenizer
        public final boolean hasMoreTokens() {
            return this.f10771c != null || super.hasMoreTokens();
        }

        @Override // java.util.StringTokenizer
        public final String nextToken() {
            String str = this.f10771c;
            if (str != null) {
                this.f10771c = null;
                return str;
            }
            String strNextToken = super.nextToken();
            this.b = strNextToken.length() + this.b;
            return strNextToken.trim();
        }
    }

    public q(o oVar) {
        this.f10769a = oVar;
    }

    public static IllegalArgumentException a(a aVar, String str) {
        int i10 = aVar.b;
        String str2 = aVar.f10770a;
        StringBuilder sbG = P.g("Failed to parse type '", str2, "' (remaining: '", str2.substring(i10), "'): ");
        sbG.append(str);
        return new IllegalArgumentException(sbG.toString());
    }

    public final J6.i b(a aVar) throws IllegalArgumentException {
        o oVar = this.f10769a;
        if (!aVar.hasMoreTokens()) {
            throw a(aVar, "Unexpected end-of-string");
        }
        String strNextToken = aVar.nextToken();
        try {
            Class<?> clsL = oVar.l(strNextToken);
            if (aVar.hasMoreTokens()) {
                String strNextToken2 = aVar.nextToken();
                if ("<".equals(strNextToken2)) {
                    ArrayList arrayList = new ArrayList();
                    while (aVar.hasMoreTokens()) {
                        arrayList.add(b(aVar));
                        if (!aVar.hasMoreTokens()) {
                            break;
                        }
                        String strNextToken3 = aVar.nextToken();
                        if (">".equals(strNextToken3)) {
                            J6.i[] iVarArr = n.f10739f;
                            if (!arrayList.isEmpty()) {
                                iVarArr = (J6.i[]) arrayList.toArray(iVarArr);
                            }
                            return oVar.d(null, clsL, n.c(clsL, iVarArr));
                        }
                        if (!ab.b.equals(strNextToken3)) {
                            throw a(aVar, "Unexpected token '" + strNextToken3 + "', expected ',' or '>')");
                        }
                    }
                    throw a(aVar, "Unexpected end-of-string");
                }
                aVar.f10771c = strNextToken2;
            }
            return oVar.d(null, clsL, n.f10740g);
        } catch (Exception e) {
            b7.i.E(e);
            throw a(aVar, "Cannot locate class '" + strNextToken + "', problem: " + e.getMessage());
        }
    }
}
