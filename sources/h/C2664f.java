package h;

import Af.m;
import j.C2782a;
import java.util.ArrayList;

/* JADX INFO: renamed from: h.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2664f {
    public static String a(int i10) throws C2661c {
        if (i10 <= 0) {
            if (i10 == -1) {
                return "Directory[last()]";
            }
            throw new C2661c("Array index must be larger than zero", 104);
        }
        return "Directory[" + i10 + ']';
    }

    public static String b(String str, String str2) throws C2661c {
        if (str == null || str.length() == 0) {
            throw new C2661c("Empty field namespace URI", 101);
        }
        if (str2 == null || str2.length() == 0) {
            throw new C2661c("Empty f name", 102);
        }
        m mVarA = C2782a.a(str, str2);
        if (((ArrayList) mVarA.b).size() != 2) {
            throw new C2661c("The field name must be simple", 102);
        }
        return "/" + mVarA.p(1).f22910a;
    }
}
