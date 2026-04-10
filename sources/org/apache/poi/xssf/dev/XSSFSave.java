package org.apache.poi.xssf.dev;

import java.io.FileOutputStream;
import org.apache.poi.openxml4j.opc.OPCPackage;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

/* JADX INFO: loaded from: classes7.dex */
public final class XSSFSave {
    public static void main(String[] strArr) throws Exception {
        for (int i10 = 0; i10 < strArr.length; i10++) {
            OPCPackage oPCPackageOpen = OPCPackage.open(strArr[i10]);
            XSSFWorkbook xSSFWorkbook = new XSSFWorkbook(oPCPackageOpen);
            int iLastIndexOf = strArr[i10].lastIndexOf(46);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(strArr[i10].substring(0, iLastIndexOf));
            sb2.append("-save.xls");
            sb2.append(xSSFWorkbook.isMacroEnabled() ? "m" : "x");
            FileOutputStream fileOutputStream = new FileOutputStream(sb2.toString());
            xSSFWorkbook.write(fileOutputStream);
            fileOutputStream.close();
            oPCPackageOpen.close();
        }
    }
}
