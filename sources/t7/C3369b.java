package t7;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: renamed from: t7.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3369b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f28527a;

    static {
        HashMap map = new HashMap();
        f28527a = map;
        map.put('V', Void.TYPE);
        map.put('Z', Boolean.TYPE);
        map.put('B', Byte.TYPE);
        map.put('C', Character.TYPE);
        map.put('S', Short.TYPE);
        map.put('I', Integer.TYPE);
        map.put('J', Long.TYPE);
        map.put('F', Float.TYPE);
        map.put('D', Double.TYPE);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Class<?>[] a(String str) throws ClassNotFoundException {
        if (str != null && str != "") {
            String strSubstring = str.substring(str.indexOf(40) + 1, str.indexOf(41));
            if (strSubstring != null && strSubstring != "") {
                ArrayList arrayList = new ArrayList();
                int i10 = -1;
                boolean z4 = false;
                for (int i11 = 0; i11 < strSubstring.length(); i11++) {
                    char cCharAt = strSubstring.charAt(i11);
                    if (i10 < 0) {
                        HashMap map = f28527a;
                        if (map.containsKey(Character.valueOf(cCharAt))) {
                            if (z4) {
                                arrayList.add(Array.newInstance((Class<?>) map.get(Character.valueOf(cCharAt)), 0).getClass());
                            } else {
                                arrayList.add(map.get(Character.valueOf(cCharAt)));
                            }
                        } else if (cCharAt == '[') {
                            z4 = true;
                        } else if (cCharAt == 'L') {
                            if (i10 == -1) {
                                i10 = i11;
                            }
                        } else if (cCharAt == ';') {
                            String strReplaceAll = strSubstring.substring(i10 + 1, i11).replaceAll("/", ".");
                            if (z4) {
                                arrayList.add(Array.newInstance(Class.forName(strReplaceAll), 0).getClass());
                            } else {
                                arrayList.add(Class.forName(strReplaceAll));
                            }
                            i10 = -1;
                        }
                        z4 = false;
                    }
                }
                Class<?>[] clsArr = new Class[arrayList.size()];
                for (int i12 = 0; i12 < arrayList.size(); i12++) {
                    clsArr[i12] = (Class) arrayList.get(i12);
                }
                return clsArr;
            }
        }
        return null;
    }
}
