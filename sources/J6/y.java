package J6;

import java.io.Serializable;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: loaded from: classes2.dex */
public class y implements Serializable {

    @Deprecated
    public static class a extends d {
        @Override // J6.y.d
        public final String e(String str) {
            return d.f(str, NameUtil.HYPHEN);
        }
    }

    @Deprecated
    public static class b extends d {
        @Override // J6.y.d
        public final String e(String str) {
            return str.toLowerCase();
        }
    }

    @Deprecated
    public static class c extends d {
        @Override // J6.y.d
        public final String e(String str) {
            return d.f(str, NameUtil.PERIOD);
        }
    }

    @Deprecated
    public static abstract class d extends y {
        public static String f(String str, char c6) {
            int length;
            if (str == null || (length = str.length()) == 0) {
                return str;
            }
            StringBuilder sb2 = new StringBuilder((length >> 1) + length);
            int i10 = 0;
            for (int i11 = 0; i11 < length; i11++) {
                char cCharAt = str.charAt(i11);
                char lowerCase = Character.toLowerCase(cCharAt);
                if (lowerCase == cCharAt) {
                    if (i10 > 1) {
                        sb2.insert(sb2.length() - 1, c6);
                    }
                    i10 = 0;
                } else {
                    if (i10 == 0 && i11 > 0) {
                        sb2.append(c6);
                    }
                    i10++;
                }
                sb2.append(lowerCase);
            }
            return sb2.toString();
        }

        @Override // J6.y
        public final String a(String str) {
            return e(str);
        }

        @Override // J6.y
        public final String b(String str) {
            return e(str);
        }

        @Override // J6.y
        public final String c(String str) {
            return e(str);
        }

        @Override // J6.y
        public final String d(String str) {
            return e(str);
        }

        public abstract String e(String str);
    }

    @Deprecated
    public static class e extends d {
        @Override // J6.y.d
        public final String e(String str) {
            if (str == null) {
                return str;
            }
            int length = str.length();
            StringBuilder sb2 = new StringBuilder(length * 2);
            int i10 = 0;
            boolean z4 = false;
            for (int i11 = 0; i11 < length; i11++) {
                char cCharAt = str.charAt(i11);
                if (i11 > 0 || cCharAt != '_') {
                    if (Character.isUpperCase(cCharAt)) {
                        if (!z4 && i10 > 0 && sb2.charAt(i10 - 1) != '_') {
                            sb2.append(NameUtil.USCORE);
                            i10++;
                        }
                        cCharAt = Character.toLowerCase(cCharAt);
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    sb2.append(cCharAt);
                    i10++;
                }
            }
            return i10 > 0 ? sb2.toString() : str;
        }
    }

    @Deprecated
    public static class f extends d {
        @Override // J6.y.d
        public final String e(String str) {
            char cCharAt;
            char upperCase;
            if (str == null || str.isEmpty() || cCharAt == (upperCase = Character.toUpperCase((cCharAt = str.charAt(0))))) {
                return str;
            }
            StringBuilder sb2 = new StringBuilder(str);
            sb2.setCharAt(0, upperCase);
            return sb2.toString();
        }
    }

    static {
        new y();
        new f();
        new e();
        new b();
        new a();
        new c();
    }

    public String a(String str) {
        return str;
    }

    public String b(String str) {
        return str;
    }

    public String c(String str) {
        return str;
    }

    public String d(String str) {
        return str;
    }
}
