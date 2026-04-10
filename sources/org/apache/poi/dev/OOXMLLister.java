package org.apache.poi.dev;

import A3.H2;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.util.Iterator;
import org.apache.poi.openxml4j.opc.OPCPackage;
import org.apache.poi.openxml4j.opc.PackageAccess;
import org.apache.poi.openxml4j.opc.PackagePart;
import org.apache.poi.openxml4j.opc.PackageRelationship;

/* JADX INFO: loaded from: classes7.dex */
public class OOXMLLister {
    private OPCPackage container;
    private PrintStream disp;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public OOXMLLister(OPCPackage oPCPackage) {
        this(oPCPackage, System.out);
    }

    private void displayRelation(PackageRelationship packageRelationship, String str) {
        this.disp.println(str + "Relationship:");
        PrintStream printStream = this.disp;
        StringBuilder sbI = H2.i(str, "\tFrom: ");
        sbI.append(packageRelationship.getSourceURI());
        printStream.println(sbI.toString());
        PrintStream printStream2 = this.disp;
        StringBuilder sbI2 = H2.i(str, "\tTo:   ");
        sbI2.append(packageRelationship.getTargetURI());
        printStream2.println(sbI2.toString());
        PrintStream printStream3 = this.disp;
        StringBuilder sbI3 = H2.i(str, "\tID:   ");
        sbI3.append(packageRelationship.getId());
        printStream3.println(sbI3.toString());
        PrintStream printStream4 = this.disp;
        StringBuilder sbI4 = H2.i(str, "\tMode: ");
        sbI4.append(packageRelationship.getTargetMode());
        printStream4.println(sbI4.toString());
        PrintStream printStream5 = this.disp;
        StringBuilder sbI5 = H2.i(str, "\tType: ");
        sbI5.append(packageRelationship.getRelationshipType());
        printStream5.println(sbI5.toString());
    }

    public static long getSize(PackagePart packagePart) throws IOException {
        InputStream inputStream = packagePart.getInputStream();
        byte[] bArr = new byte[8192];
        long j10 = 0;
        int i10 = 0;
        while (i10 > -1) {
            i10 = inputStream.read(bArr);
            if (i10 > 0) {
                j10 += (long) i10;
            }
        }
        return j10;
    }

    public static void main(String[] strArr) throws Exception {
        if (strArr.length == 0) {
            PrintStream printStream = System.err;
            printStream.println("Use:");
            printStream.println("\tjava HXFLister <filename>");
            System.exit(1);
        }
        File file = new File(strArr[0]);
        if (!file.exists()) {
            PrintStream printStream2 = System.err;
            printStream2.println("Error, file not found!");
            printStream2.println("\t" + file.toString());
            System.exit(2);
        }
        OOXMLLister oOXMLLister = new OOXMLLister(OPCPackage.open(file.toString(), PackageAccess.READ));
        oOXMLLister.disp.println(file.toString() + "\n");
        oOXMLLister.displayParts();
        oOXMLLister.disp.println();
        oOXMLLister.displayRelations();
    }

    public void displayParts() throws Exception {
        for (PackagePart packagePart : this.container.getParts()) {
            this.disp.println(packagePart.getPartName());
            this.disp.println("\t" + packagePart.getContentType());
            if (!packagePart.getPartName().toString().equals("/docProps/core.xml")) {
                this.disp.println("\t" + getSize(packagePart) + " bytes");
            }
            if (!packagePart.isRelationshipPart()) {
                this.disp.println("\t" + packagePart.getRelationships().size() + " relations");
                Iterator<PackageRelationship> it = packagePart.getRelationships().iterator();
                while (it.hasNext()) {
                    displayRelation(it.next(), "\t  ");
                }
            }
        }
    }

    public void displayRelations() throws Exception {
        Iterator<PackageRelationship> it = this.container.getRelationships().iterator();
        while (it.hasNext()) {
            displayRelation(it.next(), "");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public OOXMLLister(OPCPackage oPCPackage, PrintStream printStream) {
        this.container = oPCPackage;
        this.disp = printStream;
    }
}
