package org.apache.poi.xssf.eventusermodel;

import A.N2;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.apache.poi.POIXMLException;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.openxml4j.exceptions.OpenXML4JException;
import org.apache.poi.openxml4j.opc.OPCPackage;
import org.apache.poi.openxml4j.opc.PackagePart;
import org.apache.poi.openxml4j.opc.PackageRelationship;
import org.apache.poi.openxml4j.opc.PackageRelationshipCollection;
import org.apache.poi.openxml4j.opc.PackageRelationshipTypes;
import org.apache.poi.openxml4j.opc.PackagingURIHelper;
import org.apache.poi.xssf.model.CommentsTable;
import org.apache.poi.xssf.model.SharedStringsTable;
import org.apache.poi.xssf.model.StylesTable;
import org.apache.poi.xssf.model.ThemesTable;
import org.apache.poi.xssf.usermodel.XSSFRelation;
import org.apache.xmlbeans.XmlException;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSheet;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.WorkbookDocument;

/* JADX INFO: loaded from: classes7.dex */
public class XSSFReader {
    private OPCPackage pkg;
    private PackagePart workbookPart;

    public static class SheetIterator implements Iterator<InputStream> {
        private CTSheet ctSheet;
        private Iterator<CTSheet> sheetIterator;
        private Map<String, PackagePart> sheetMap;

        public CommentsTable getSheetComments() {
            PackagePart sheetPart = getSheetPart();
            try {
                PackageRelationshipCollection relationshipsByType = sheetPart.getRelationshipsByType(XSSFRelation.SHEET_COMMENTS.getRelation());
                if (relationshipsByType.size() > 0) {
                    PackageRelationship relationship = relationshipsByType.getRelationship(0);
                    return new CommentsTable(sheetPart.getPackage().getPart(PackagingURIHelper.createPartName(relationship.getTargetURI())), relationship);
                }
            } catch (IOException | InvalidFormatException unused) {
            }
            return null;
        }

        public String getSheetName() {
            return this.ctSheet.getName();
        }

        public PackagePart getSheetPart() {
            return this.sheetMap.get(this.ctSheet.getId());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.sheetIterator.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new IllegalStateException("Not supported");
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        private SheetIterator(PackagePart packagePart) throws IOException {
            try {
                this.sheetMap = new HashMap();
                for (PackageRelationship packageRelationship : packagePart.getRelationships()) {
                    if (packageRelationship.getRelationshipType().equals(XSSFRelation.WORKSHEET.getRelation()) || packageRelationship.getRelationshipType().equals(XSSFRelation.CHARTSHEET.getRelation())) {
                        this.sheetMap.put(packageRelationship.getId(), packagePart.getPackage().getPart(PackagingURIHelper.createPartName(packageRelationship.getTargetURI())));
                    }
                }
                this.sheetIterator = WorkbookDocument.Factory.parse(packagePart.getInputStream()).getWorkbook().getSheets().getSheetList().iterator();
            } catch (InvalidFormatException e) {
                throw new POIXMLException(e);
            } catch (XmlException e2) {
                throw new POIXMLException(e2);
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: next()Ljava/lang/Object; */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Iterator
        public InputStream next() {
            CTSheet next = this.sheetIterator.next();
            this.ctSheet = next;
            try {
                return this.sheetMap.get(next.getId()).getInputStream();
            } catch (IOException e) {
                throw new POIXMLException(e);
            }
        }
    }

    public XSSFReader(OPCPackage oPCPackage) throws OpenXML4JException, IOException {
        this.pkg = oPCPackage;
        this.workbookPart = this.pkg.getPart(oPCPackage.getRelationshipsByType(PackageRelationshipTypes.CORE_DOCUMENT).getRelationship(0));
    }

    public InputStream getSharedStringsData() throws InvalidFormatException, IOException {
        return XSSFRelation.SHARED_STRINGS.getContents(this.workbookPart);
    }

    public SharedStringsTable getSharedStringsTable() throws InvalidFormatException, IOException {
        ArrayList<PackagePart> partsByContentType = this.pkg.getPartsByContentType(XSSFRelation.SHARED_STRINGS.getContentType());
        if (partsByContentType.size() == 0) {
            return null;
        }
        return new SharedStringsTable(partsByContentType.get(0), null);
    }

    public InputStream getSheet(String str) throws InvalidFormatException, IOException {
        PackageRelationship relationship = this.workbookPart.getRelationship(str);
        if (relationship == null) {
            throw new IllegalArgumentException(N2.g("No Sheet found with r:id ", str));
        }
        PackagePart part = this.pkg.getPart(PackagingURIHelper.createPartName(relationship.getTargetURI()));
        if (part != null) {
            return part.getInputStream();
        }
        throw new IllegalArgumentException(N2.g("No data found for Sheet with r:id ", str));
    }

    public Iterator<InputStream> getSheetsData() throws InvalidFormatException, IOException {
        return new SheetIterator(this.workbookPart);
    }

    public InputStream getStylesData() throws InvalidFormatException, IOException {
        return XSSFRelation.STYLES.getContents(this.workbookPart);
    }

    public StylesTable getStylesTable() throws InvalidFormatException, IOException {
        ArrayList<PackagePart> partsByContentType = this.pkg.getPartsByContentType(XSSFRelation.STYLES.getContentType());
        if (partsByContentType.size() == 0) {
            return null;
        }
        StylesTable stylesTable = new StylesTable(partsByContentType.get(0), null);
        ArrayList<PackagePart> partsByContentType2 = this.pkg.getPartsByContentType(XSSFRelation.THEME.getContentType());
        if (partsByContentType2.size() != 0) {
            stylesTable.setTheme(new ThemesTable(partsByContentType2.get(0), null));
        }
        return stylesTable;
    }

    public InputStream getThemesData() throws InvalidFormatException, IOException {
        return XSSFRelation.THEME.getContents(this.workbookPart);
    }

    public InputStream getWorkbookData() throws InvalidFormatException, IOException {
        return this.workbookPart.getInputStream();
    }
}
