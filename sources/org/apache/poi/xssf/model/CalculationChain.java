package org.apache.poi.xssf.model;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.apache.poi.POIXMLDocumentPart;
import org.apache.poi.openxml4j.opc.PackagePart;
import org.apache.poi.openxml4j.opc.PackageRelationship;
import org.apache.xmlbeans.XmlException;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCalcCell;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCalcChain;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CalcChainDocument;

/* JADX INFO: loaded from: classes7.dex */
public class CalculationChain extends POIXMLDocumentPart {
    private CTCalcChain chain;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public CalculationChain() {
        this.chain = CTCalcChain.Factory.newInstance();
    }

    @Override // org.apache.poi.POIXMLDocumentPart
    public void commit() throws IOException {
        OutputStream outputStream = getPackagePart().getOutputStream();
        writeTo(outputStream);
        outputStream.close();
    }

    public CTCalcChain getCTCalcChain() {
        return this.chain;
    }

    public void readFrom(InputStream inputStream) throws IOException {
        try {
            this.chain = CalcChainDocument.Factory.parse(inputStream).getCalcChain();
        } catch (XmlException e) {
            throw new IOException(e.getLocalizedMessage());
        }
    }

    public void removeItem(int i10, String str) {
        CTCalcCell[] cArray = this.chain.getCArray();
        int i11 = -1;
        for (int i12 = 0; i12 < cArray.length; i12++) {
            if (cArray[i12].isSetI()) {
                i11 = cArray[i12].getI();
            }
            if (i11 == i10 && cArray[i12].getR().equals(str)) {
                if (cArray[i12].isSetI() && i12 < cArray.length - 1) {
                    int i13 = i12 + 1;
                    if (!cArray[i13].isSetI()) {
                        cArray[i13].setI(i11);
                    }
                }
                this.chain.removeC(i12);
                return;
            }
        }
    }

    public void writeTo(OutputStream outputStream) throws IOException {
        CalcChainDocument calcChainDocumentNewInstance = CalcChainDocument.Factory.newInstance();
        calcChainDocumentNewInstance.setCalcChain(this.chain);
        calcChainDocumentNewInstance.save(outputStream, POIXMLDocumentPart.DEFAULT_XML_OPTIONS);
    }

    public CalculationChain(PackagePart packagePart, PackageRelationship packageRelationship) throws IOException {
        super(packagePart, packageRelationship);
        readFrom(packagePart.getInputStream());
    }
}
