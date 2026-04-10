package uj;

import A.C0594m2;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f28921a = new ArrayList();
    public final ArrayList b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Matcher[] f28922c;
    public final String[] d;

    public a(String str) {
        boolean z4;
        ArrayList arrayListC = c(str, ';');
        do {
            z4 = false;
            for (int i10 = 1; i10 < arrayListC.size(); i10++) {
                int i11 = i10 - 1;
                String str2 = (String) arrayListC.get(i11);
                String str3 = (String) arrayListC.get(i10);
                if (str2.indexOf(58) < str3.indexOf(58)) {
                    arrayListC.set(i11, str3);
                    arrayListC.set(i10, str2);
                    z4 = true;
                }
            }
        } while (z4);
        for (int i12 = 0; i12 < arrayListC.size(); i12++) {
            String str4 = (String) arrayListC.get(i12);
            int iIndexOf = str4.indexOf(58);
            if (iIndexOf >= 0) {
                int i13 = iIndexOf + 1;
                if (str4.indexOf(58, i13) < 0) {
                    String strSubstring = str4.substring(0, iIndexOf);
                    String strSubstring2 = str4.substring(i13);
                    this.f28921a.add(c(strSubstring, NameUtil.PERIOD));
                    this.b.add(c(strSubstring2, NameUtil.PERIOD));
                }
            }
            throw new RuntimeException("Illegal repackage specification: ".concat(str4));
        }
        this.f28922c = new Matcher[this.f28921a.size() * 2];
        this.d = new String[this.f28921a.size() * 2];
        a(NameUtil.PERIOD, 0);
        a('/', this.f28921a.size());
    }

    public static ArrayList c(String str, char c6) {
        ArrayList arrayList = new ArrayList();
        while (true) {
            int iIndexOf = str.indexOf(c6);
            if (iIndexOf < 0) {
                break;
            }
            arrayList.add(str.substring(0, iIndexOf));
            str = str.substring(iIndexOf + 1);
        }
        if (str.length() > 0) {
            arrayList.add(str);
        }
        return arrayList;
    }

    public final void a(char c6, int i10) {
        int i11 = 0;
        while (true) {
            ArrayList arrayList = this.f28921a;
            if (i11 >= arrayList.size()) {
                return;
            }
            List list = (List) arrayList.get(i11);
            List list2 = (List) this.b.get(i11);
            String string = "";
            for (int i12 = 0; i12 < list.size(); i12++) {
                if (i12 > 0) {
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append(string);
                    stringBuffer.append("\\");
                    stringBuffer.append(c6);
                    string = stringBuffer.toString();
                }
                StringBuffer stringBufferJ = C0594m2.j(string);
                stringBufferJ.append(list.get(i12));
                string = stringBufferJ.toString();
            }
            String string2 = "";
            for (int i13 = 0; i13 < list2.size(); i13++) {
                if (i13 > 0) {
                    StringBuffer stringBuffer2 = new StringBuffer();
                    stringBuffer2.append(string2);
                    stringBuffer2.append(c6);
                    string2 = stringBuffer2.toString();
                }
                StringBuffer stringBufferJ2 = C0594m2.j(string2);
                stringBufferJ2.append(list2.get(i13));
                string2 = stringBufferJ2.toString();
            }
            int i14 = i10 + i11;
            this.f28922c[i14] = Pattern.compile(string).matcher("");
            this.d[i14] = string2;
            i11++;
        }
    }

    public final StringBuffer b(StringBuffer stringBuffer) {
        int i10 = 0;
        StringBuffer stringBuffer2 = null;
        while (true) {
            Matcher[] matcherArr = this.f28922c;
            if (i10 >= matcherArr.length) {
                return stringBuffer;
            }
            Matcher matcher = matcherArr[i10];
            matcher.reset(stringBuffer);
            while (matcher.find()) {
                if (stringBuffer2 == null) {
                    stringBuffer2 = new StringBuffer();
                }
                matcher.appendReplacement(stringBuffer2, this.d[i10]);
            }
            if (stringBuffer2 != null) {
                matcher.appendTail(stringBuffer2);
                stringBuffer = stringBuffer2;
                stringBuffer2 = null;
            }
            i10++;
        }
    }
}
