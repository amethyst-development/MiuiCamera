package V6;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class m extends k {
    public final String d;
    public final String e;

    public m(J6.i iVar, a7.o oVar, U6.c cVar) {
        super(iVar, oVar, cVar);
        String name = iVar.f3983a.getName();
        int iLastIndexOf = name.lastIndexOf(46);
        if (iLastIndexOf < 0) {
            this.d = "";
            this.e = ".";
        } else {
            this.e = name.substring(0, iLastIndexOf + 1);
            this.d = name.substring(0, iLastIndexOf);
        }
    }

    @Override // V6.k, U6.f
    public final String a(Object obj) {
        String name = obj.getClass().getName();
        return name.startsWith(this.e) ? name.substring(r1.length() - 1) : name;
    }

    @Override // V6.k
    public final J6.i g(J6.g gVar, String str) throws IOException {
        if (str.startsWith(".")) {
            int length = str.length();
            String str2 = this.d;
            StringBuilder sb2 = new StringBuilder(str2.length() + length);
            if (str2.isEmpty()) {
                sb2.append(str.substring(1));
            } else {
                sb2.append(str2);
                sb2.append(str);
            }
            str = sb2.toString();
        }
        return super.g(gVar, str);
    }
}
