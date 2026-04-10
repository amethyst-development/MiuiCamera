package org.apache.poi.xssf.usermodel;

import A.C0644w3;
import A.N2;
import A.P;
import A.S;
import A.X;
import Mf.f;
import com.xiaomi.onetrack.util.ab;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.regex.Pattern;
import javax.xml.namespace.QName;
import org.apache.poi.POIXMLDocument;
import org.apache.poi.POIXMLDocumentPart;
import org.apache.poi.POIXMLException;
import org.apache.poi.openxml4j.exceptions.OpenXML4JException;
import org.apache.poi.openxml4j.opc.OPCPackage;
import org.apache.poi.openxml4j.opc.PackagePart;
import org.apache.poi.openxml4j.opc.PackagePartName;
import org.apache.poi.openxml4j.opc.PackageRelationship;
import org.apache.poi.openxml4j.opc.PackageRelationshipTypes;
import org.apache.poi.openxml4j.opc.PackagingURIHelper;
import org.apache.poi.openxml4j.opc.TargetMode;
import org.apache.poi.ss.formula.SheetNameFormatter;
import org.apache.poi.ss.formula.udf.UDFFinder;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.ss.util.CellReference;
import org.apache.poi.ss.util.WorkbookUtil;
import org.apache.poi.util.IOUtils;
import org.apache.poi.util.Internal;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;
import org.apache.poi.util.PackageHelper;
import org.apache.poi.xssf.model.CalculationChain;
import org.apache.poi.xssf.model.IndexedUDFFinder;
import org.apache.poi.xssf.model.MapInfo;
import org.apache.poi.xssf.model.SharedStringsTable;
import org.apache.poi.xssf.model.StylesTable;
import org.apache.poi.xssf.model.ThemesTable;
import org.apache.poi.xssf.usermodel.helpers.XSSFFormulaUtils;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.openxmlformats.schemas.officeDocument.x2006.relationships.STRelationshipId;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTBookView;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCalcPr;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTDefinedName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTDefinedNames;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTDialogsheet;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSheet;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSheets;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTWorkbook;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTWorkbookPr;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTWorkbookProtection;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTWorksheet;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STCalcMode;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STSheetState;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.WorkbookDocument;

/* JADX INFO: loaded from: classes7.dex */
public class XSSFWorkbook extends POIXMLDocument implements Workbook, Iterable<XSSFSheet> {
    public static final float DEFAULT_CHARACTER_WIDTH = 7.0017f;
    private static final int MAX_SENSITIVE_SHEET_NAME_LEN = 31;
    public static final int PICTURE_TYPE_BMP = 11;
    public static final int PICTURE_TYPE_EPS = 10;
    public static final int PICTURE_TYPE_GIF = 8;
    public static final int PICTURE_TYPE_TIFF = 9;
    public static final int PICTURE_TYPE_WPG = 12;
    private XSSFCreationHelper _creationHelper;
    private Row.MissingCellPolicy _missingCellPolicy;
    private IndexedUDFFinder _udfFinder;
    private CalculationChain calcChain;
    private XSSFDataFormat formatter;
    private MapInfo mapInfo;
    private List<XSSFName> namedRanges;
    private List<XSSFPictureData> pictures;
    private SharedStringsTable sharedStringSource;
    private List<XSSFSheet> sheets;
    private StylesTable stylesSource;
    private ThemesTable theme;
    private CTWorkbook workbook;
    private static final Pattern COMMA_PATTERN = Pattern.compile(ab.b);
    private static POILogger logger = POILogFactory.getLogger(XSSFWorkbook.class);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public XSSFWorkbook() {
        super(newPackage());
        this._udfFinder = new IndexedUDFFinder(UDFFinder.DEFAULT);
        this._missingCellPolicy = Row.RETURN_NULL_AND_BLANK;
        onWorkbookCreate();
    }

    private CTSheet addSheet(String str) {
        CTSheet cTSheetAddNewSheet = this.workbook.getSheets().addNewSheet();
        cTSheetAddNewSheet.setName(str);
        return cTSheetAddNewSheet;
    }

    private boolean containsSheet(String str, int i10) {
        CTSheet[] sheetArray = this.workbook.getSheets().getSheetArray();
        if (str.length() > 31) {
            str = str.substring(0, 31);
        }
        for (int i11 = 0; i11 < sheetArray.length; i11++) {
            String name = sheetArray[i11].getName();
            if (name.length() > 31) {
                name = name.substring(0, 31);
            }
            if (i10 != i11 && str.equalsIgnoreCase(name)) {
                return true;
            }
        }
        return false;
    }

    private void createProtectionFieldIfNotPresent() {
        if (this.workbook.getWorkbookProtection() == null) {
            this.workbook.setWorkbookProtection(CTWorkbookProtection.Factory.newInstance());
        }
    }

    private static String getReferencePrintArea(String str, int i10, int i11, int i12, int i13) {
        CellReference cellReference = new CellReference(str, i12, i10, true, true);
        CellReference cellReference2 = new CellReference(str, i13, i11, true, true);
        return "$" + cellReference.getCellRefParts()[2] + "$" + cellReference.getCellRefParts()[1] + ":$" + cellReference2.getCellRefParts()[2] + "$" + cellReference2.getCellRefParts()[1];
    }

    private String getUniqueSheetName(String str) {
        int i10;
        String strF;
        int iLastIndexOf = str.lastIndexOf(40);
        if (iLastIndexOf <= 0 || !str.endsWith(")")) {
            i10 = 2;
        } else {
            try {
                i10 = Integer.parseInt(S.i(str, 1, iLastIndexOf + 1).trim()) + 1;
                try {
                    str = str.substring(0, iLastIndexOf).trim();
                } catch (NumberFormatException unused) {
                }
            } catch (NumberFormatException unused2) {
                i10 = 2;
            }
        }
        while (true) {
            int i11 = i10 + 1;
            String string = Integer.toString(i10);
            if (string.length() + str.length() + 2 < 31) {
                strF = str + " (" + string + ")";
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str.substring(0, 29 - string.length()));
                strF = P.f(sb2, "(", string, ")");
            }
            if (getSheetIndex(strF) == -1) {
                return strF;
            }
            i10 = i11;
        }
    }

    public static OPCPackage newPackage() {
        try {
            OPCPackage oPCPackageCreate = OPCPackage.create(new ByteArrayOutputStream());
            XSSFRelation xSSFRelation = XSSFRelation.WORKBOOK;
            PackagePartName packagePartNameCreatePartName = PackagingURIHelper.createPartName(xSSFRelation.getDefaultFileName());
            oPCPackageCreate.addRelationship(packagePartNameCreatePartName, TargetMode.INTERNAL, PackageRelationshipTypes.CORE_DOCUMENT);
            oPCPackageCreate.createPart(packagePartNameCreatePartName, xSSFRelation.getContentType());
            oPCPackageCreate.getPackageProperties().setCreatorProperty(POIXMLDocument.DOCUMENT_CREATOR);
            return oPCPackageCreate;
        } catch (Exception e) {
            throw new POIXMLException(e);
        }
    }

    private void onSheetDelete(int i10) {
        this.workbook.getSheets().removeSheet(i10);
        CalculationChain calculationChain = this.calcChain;
        if (calculationChain != null) {
            removeRelation(calculationChain);
            this.calcChain = null;
        }
        Iterator<XSSFName> it = this.namedRanges.iterator();
        while (it.hasNext()) {
            CTDefinedName cTName = it.next().getCTName();
            if (cTName.isSetLocalSheetId()) {
                long j10 = i10;
                if (cTName.getLocalSheetId() == j10) {
                    it.remove();
                } else if (cTName.getLocalSheetId() > j10) {
                    cTName.setLocalSheetId(cTName.getLocalSheetId() - 1);
                }
            }
        }
    }

    private void onWorkbookCreate() {
        CTWorkbook cTWorkbookNewInstance = CTWorkbook.Factory.newInstance();
        this.workbook = cTWorkbookNewInstance;
        cTWorkbookNewInstance.addNewWorkbookPr().setDate1904(false);
        this.workbook.addNewBookViews().addNewWorkbookView().setActiveTab(0L);
        this.workbook.addNewSheets();
        getProperties().getExtendedProperties().getUnderlyingProperties().setApplication(POIXMLDocument.DOCUMENT_CREATOR);
        this.sharedStringSource = (SharedStringsTable) createRelationship(XSSFRelation.SHARED_STRINGS, XSSFFactory.getInstance());
        this.stylesSource = (StylesTable) createRelationship(XSSFRelation.STYLES, XSSFFactory.getInstance());
        this.namedRanges = new ArrayList();
        this.sheets = new ArrayList();
    }

    private void saveCalculationChain() {
        CalculationChain calculationChain = this.calcChain;
        if (calculationChain == null || calculationChain.getCTCalcChain().sizeOfCArray() != 0) {
            return;
        }
        removeRelation(this.calcChain);
        this.calcChain = null;
    }

    private void saveNamedRanges() {
        if (this.namedRanges.size() <= 0) {
            if (this.workbook.isSetDefinedNames()) {
                this.workbook.unsetDefinedNames();
                return;
            }
            return;
        }
        CTDefinedNames cTDefinedNamesNewInstance = CTDefinedNames.Factory.newInstance();
        CTDefinedName[] cTDefinedNameArr = new CTDefinedName[this.namedRanges.size()];
        Iterator<XSSFName> it = this.namedRanges.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            cTDefinedNameArr[i10] = it.next().getCTName();
            i10++;
        }
        cTDefinedNamesNewInstance.setDefinedNameArray(cTDefinedNameArr);
        this.workbook.setDefinedNames(cTDefinedNamesNewInstance);
    }

    private void validateSheetIndex(int i10) {
        int size = this.sheets.size() - 1;
        if (i10 < 0 || i10 > size) {
            throw new IllegalArgumentException(X.g(i10, size, "Sheet index (", ") is out of range (0..", ")"));
        }
    }

    private boolean workbookProtectionPresent() {
        return this.workbook.getWorkbookProtection() != null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.ss.usermodel.Workbook
    public int addPicture(byte[] bArr, int i10) {
        int size = getAllPictures().size();
        XSSFPictureData xSSFPictureData = (XSSFPictureData) createRelationship(XSSFPictureData.RELATIONS[i10], XSSFFactory.getInstance(), size + 1, true);
        try {
            OutputStream outputStream = xSSFPictureData.getPackagePart().getOutputStream();
            outputStream.write(bArr);
            outputStream.close();
            this.pictures.add(xSSFPictureData);
            return size;
        } catch (IOException e) {
            throw new POIXMLException(e);
        }
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public void addToolPack(UDFFinder uDFFinder) {
        this._udfFinder.add(uDFFinder);
    }

    @Override // org.apache.poi.POIXMLDocumentPart
    public void commit() throws IOException {
        saveNamedRanges();
        saveCalculationChain();
        XmlOptions xmlOptions = new XmlOptions(POIXMLDocumentPart.DEFAULT_XML_OPTIONS);
        xmlOptions.setSaveSyntheticDocumentElement(new QName(CTWorkbook.type.getName().getNamespaceURI(), "workbook"));
        HashMap map = new HashMap();
        map.put(STRelationshipId.type.getName().getNamespaceURI(), "r");
        xmlOptions.setSaveSuggestedPrefixes(map);
        OutputStream outputStream = getPackagePart().getOutputStream();
        this.workbook.save(outputStream, xmlOptions);
        outputStream.close();
    }

    public XSSFName createBuiltInName(String str, int i10) {
        validateSheetIndex(i10);
        CTDefinedName cTDefinedNameAddNewDefinedName = (this.workbook.getDefinedNames() == null ? this.workbook.addNewDefinedNames() : this.workbook.getDefinedNames()).addNewDefinedName();
        cTDefinedNameAddNewDefinedName.setName(str);
        cTDefinedNameAddNewDefinedName.setLocalSheetId(i10);
        XSSFName xSSFName = new XSSFName(cTDefinedNameAddNewDefinedName, this);
        Iterator<XSSFName> it = this.namedRanges.iterator();
        while (it.hasNext()) {
            if (it.next().equals(xSSFName)) {
                throw new POIXMLException("Builtin (" + str + ") already exists for sheet (" + i10 + ")");
            }
        }
        this.namedRanges.add(xSSFName);
        return xSSFName;
    }

    public XSSFDialogsheet createDialogsheet(String str, CTDialogsheet cTDialogsheet) {
        return new XSSFDialogsheet(createSheet(str));
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public int getActiveSheetIndex() {
        return (int) this.workbook.getBookViews().getWorkbookViewArray(0).getActiveTab();
    }

    @Override // org.apache.poi.POIXMLDocument
    public List<PackagePart> getAllEmbedds() throws OpenXML4JException {
        LinkedList linkedList = new LinkedList();
        for (XSSFSheet xSSFSheet : this.sheets) {
            Iterator<PackageRelationship> it = xSSFSheet.getPackagePart().getRelationshipsByType(XSSFRelation.OLEEMBEDDINGS.getRelation()).iterator();
            while (it.hasNext()) {
                linkedList.add(xSSFSheet.getPackagePart().getRelatedPart(it.next()));
            }
            Iterator<PackageRelationship> it2 = xSSFSheet.getPackagePart().getRelationshipsByType(XSSFRelation.PACKEMBEDDINGS.getRelation()).iterator();
            while (it2.hasNext()) {
                linkedList.add(xSSFSheet.getPackagePart().getRelatedPart(it2.next()));
            }
        }
        return linkedList;
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public List<XSSFPictureData> getAllPictures() {
        if (this.pictures == null) {
            List<PackagePart> partsByName = getPackage().getPartsByName(Pattern.compile("/xl/media/.*?"));
            this.pictures = new ArrayList(partsByName.size());
            Iterator<PackagePart> it = partsByName.iterator();
            while (it.hasNext()) {
                this.pictures.add(new XSSFPictureData(it.next(), null));
            }
        }
        return this.pictures;
    }

    public XSSFName getBuiltInName(String str, int i10) {
        for (XSSFName xSSFName : this.namedRanges) {
            if (xSSFName.getNameName().equalsIgnoreCase(str) && xSSFName.getSheetIndex() == i10) {
                return xSSFName;
            }
        }
        return null;
    }

    @Internal
    public CTWorkbook getCTWorkbook() {
        return this.workbook;
    }

    @Internal
    public CalculationChain getCalculationChain() {
        return this.calcChain;
    }

    public Collection<XSSFMap> getCustomXMLMappings() {
        MapInfo mapInfo = this.mapInfo;
        return mapInfo == null ? new ArrayList() : mapInfo.getAllXSSFMaps();
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public int getFirstVisibleTab() {
        return (short) this.workbook.getBookViews().getWorkbookViewArray(0).getActiveTab();
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public boolean getForceFormulaRecalculation() {
        CTCalcPr calcPr = getCTWorkbook().getCalcPr();
        return (calcPr == null || calcPr.getCalcId() == 0) ? false : true;
    }

    @Internal
    public MapInfo getMapInfo() {
        return this.mapInfo;
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public Row.MissingCellPolicy getMissingCellPolicy() {
        return this._missingCellPolicy;
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public int getNameIndex(String str) {
        Iterator<XSSFName> it = this.namedRanges.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            if (it.next().getNameName().equals(str)) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public short getNumCellStyles() {
        return (short) this.stylesSource.getNumCellStyles();
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public short getNumberOfFonts() {
        return (short) this.stylesSource.getFonts().size();
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public int getNumberOfNames() {
        return this.namedRanges.size();
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public int getNumberOfSheets() {
        return this.sheets.size();
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public String getPrintArea(int i10) {
        XSSFName builtInName = getBuiltInName(XSSFName.BUILTIN_PRINT_AREA, i10);
        if (builtInName == null) {
            return null;
        }
        return builtInName.getRefersToFormula();
    }

    @Internal
    public SharedStringsTable getSharedStringSource() {
        return this.sharedStringSource;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.ss.usermodel.Workbook
    public int getSheetIndex(String str) {
        for (int i10 = 0; i10 < this.sheets.size(); i10++) {
            if (str.equalsIgnoreCase(this.sheets.get(i10).getSheetName())) {
                return i10;
            }
        }
        return -1;
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public String getSheetName(int i10) {
        validateSheetIndex(i10);
        return this.sheets.get(i10).getSheetName();
    }

    public StylesTable getStylesSource() {
        return this.stylesSource;
    }

    public ThemesTable getTheme() {
        return this.theme;
    }

    public UDFFinder getUDFFinder() {
        return this._udfFinder;
    }

    public boolean isDate1904() {
        CTWorkbookPr workbookPr = this.workbook.getWorkbookPr();
        return workbookPr != null && workbookPr.getDate1904();
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public boolean isHidden() {
        throw new RuntimeException("Not implemented yet");
    }

    public boolean isMacroEnabled() {
        return getPackagePart().getContentType().equals(XSSFRelation.MACROS_WORKBOOK.getContentType());
    }

    public boolean isRevisionLocked() {
        return workbookProtectionPresent() && this.workbook.getWorkbookProtection().getLockRevision();
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public boolean isSheetHidden(int i10) {
        validateSheetIndex(i10);
        return this.sheets.get(i10).sheet.getState() == STSheetState.HIDDEN;
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public boolean isSheetVeryHidden(int i10) {
        validateSheetIndex(i10);
        return this.sheets.get(i10).sheet.getState() == STSheetState.VERY_HIDDEN;
    }

    public boolean isStructureLocked() {
        return workbookProtectionPresent() && this.workbook.getWorkbookProtection().getLockStructure();
    }

    public boolean isWindowsLocked() {
        return workbookProtectionPresent() && this.workbook.getWorkbookProtection().getLockWindows();
    }

    @Override // java.lang.Iterable
    public Iterator<XSSFSheet> iterator() {
        return this.sheets.iterator();
    }

    public void lockRevision() {
        createProtectionFieldIfNotPresent();
        this.workbook.getWorkbookProtection().setLockRevision(true);
    }

    public void lockStructure() {
        createProtectionFieldIfNotPresent();
        this.workbook.getWorkbookProtection().setLockStructure(true);
    }

    public void lockWindows() {
        createProtectionFieldIfNotPresent();
        this.workbook.getWorkbookProtection().setLockWindows(true);
    }

    public void onDeleteFormula(XSSFCell xSSFCell) {
        if (this.calcChain != null) {
            this.calcChain.removeItem((int) xSSFCell.getSheet().sheet.getSheetId(), xSSFCell.getReference());
        }
    }

    @Override // org.apache.poi.POIXMLDocumentPart
    public void onDocumentRead() throws IOException {
        try {
            this.workbook = WorkbookDocument.Factory.parse(getPackagePart().getInputStream()).getWorkbook();
            HashMap map = new HashMap();
            for (POIXMLDocumentPart pOIXMLDocumentPart : getRelations()) {
                if (pOIXMLDocumentPart instanceof SharedStringsTable) {
                    this.sharedStringSource = (SharedStringsTable) pOIXMLDocumentPart;
                } else if (pOIXMLDocumentPart instanceof StylesTable) {
                    this.stylesSource = (StylesTable) pOIXMLDocumentPart;
                } else if (pOIXMLDocumentPart instanceof ThemesTable) {
                    this.theme = (ThemesTable) pOIXMLDocumentPart;
                } else if (pOIXMLDocumentPart instanceof CalculationChain) {
                    this.calcChain = (CalculationChain) pOIXMLDocumentPart;
                } else if (pOIXMLDocumentPart instanceof MapInfo) {
                    this.mapInfo = (MapInfo) pOIXMLDocumentPart;
                } else if (pOIXMLDocumentPart instanceof XSSFSheet) {
                    map.put(pOIXMLDocumentPart.getPackageRelationship().getId(), (XSSFSheet) pOIXMLDocumentPart);
                }
            }
            this.stylesSource.setTheme(this.theme);
            if (this.sharedStringSource == null) {
                this.sharedStringSource = (SharedStringsTable) createRelationship(XSSFRelation.SHARED_STRINGS, XSSFFactory.getInstance());
            }
            this.sheets = new ArrayList(map.size());
            for (CTSheet cTSheet : this.workbook.getSheets().getSheetArray()) {
                XSSFSheet xSSFSheet = (XSSFSheet) map.get(cTSheet.getId());
                if (xSSFSheet == null) {
                    logger.log(5, "Sheet with name " + cTSheet.getName() + " and r:id " + cTSheet.getId() + " was defined, but didn't exist in package, skipping");
                } else {
                    xSSFSheet.sheet = cTSheet;
                    xSSFSheet.onDocumentRead();
                    this.sheets.add(xSSFSheet);
                }
            }
            this.namedRanges = new ArrayList();
            if (this.workbook.isSetDefinedNames()) {
                for (CTDefinedName cTDefinedName : this.workbook.getDefinedNames().getDefinedNameArray()) {
                    this.namedRanges.add(new XSSFName(cTDefinedName, this));
                }
            }
        } catch (XmlException e) {
            throw new POIXMLException(e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.ss.usermodel.Workbook
    public void removeName(int i10) {
        this.namedRanges.remove(i10);
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public void removePrintArea(int i10) {
        int i11 = 0;
        for (XSSFName xSSFName : this.namedRanges) {
            if (xSSFName.getNameName().equals(XSSFName.BUILTIN_PRINT_AREA) && xSSFName.getSheetIndex() == i10) {
                this.namedRanges.remove(i11);
                return;
            }
            i11++;
        }
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public void removeSheetAt(int i10) {
        validateSheetIndex(i10);
        onSheetDelete(i10);
        removeRelation(getSheetAt(i10));
        this.sheets.remove(i10);
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public void setActiveSheet(int i10) {
        validateSheetIndex(i10);
        for (CTBookView cTBookView : this.workbook.getBookViews().getWorkbookViewArray()) {
            cTBookView.setActiveTab(i10);
        }
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public void setFirstVisibleTab(int i10) {
        this.workbook.getBookViews().getWorkbookViewArray(0).setActiveTab(i10);
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public void setForceFormulaRecalculation(boolean z4) {
        CTWorkbook cTWorkbook = getCTWorkbook();
        CTCalcPr calcPr = cTWorkbook.isSetCalcPr() ? cTWorkbook.getCalcPr() : cTWorkbook.addNewCalcPr();
        calcPr.setCalcId(0L);
        if (z4 && calcPr.getCalcMode() == STCalcMode.MANUAL) {
            calcPr.setCalcMode(STCalcMode.AUTO);
        }
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public void setHidden(boolean z4) {
        throw new RuntimeException("Not implemented yet");
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public void setMissingCellPolicy(Row.MissingCellPolicy missingCellPolicy) {
        this._missingCellPolicy = missingCellPolicy;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.ss.usermodel.Workbook
    public void setPrintArea(int i10, String str) {
        XSSFName builtInName = getBuiltInName(XSSFName.BUILTIN_PRINT_AREA, i10);
        if (builtInName == null) {
            builtInName = createBuiltInName(XSSFName.BUILTIN_PRINT_AREA, i10);
        }
        String[] strArrSplit = COMMA_PATTERN.split(str);
        StringBuffer stringBuffer = new StringBuffer(32);
        for (int i11 = 0; i11 < strArrSplit.length; i11++) {
            if (i11 > 0) {
                stringBuffer.append(ab.b);
            }
            SheetNameFormatter.appendFormat(stringBuffer, getSheetName(i10));
            stringBuffer.append("!");
            stringBuffer.append(strArrSplit[i11]);
        }
        builtInName.setRefersToFormula(stringBuffer.toString());
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public void setRepeatingRowsAndColumns(int i10, int i11, int i12, int i13, int i14) {
        XSSFSheet sheetAt = getSheetAt(i10);
        CellRangeAddress cellRangeAddress = i13 != -1 ? new CellRangeAddress(i13, i14, -1, -1) : null;
        CellRangeAddress cellRangeAddress2 = i11 != -1 ? new CellRangeAddress(-1, -1, i11, i12) : null;
        sheetAt.setRepeatingRows(cellRangeAddress);
        sheetAt.setRepeatingColumns(cellRangeAddress2);
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public void setSelectedTab(int i10) {
        int i11 = 0;
        while (i11 < this.sheets.size()) {
            this.sheets.get(i11).setSelected(i11 == i10);
            i11++;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.ss.usermodel.Workbook
    public void setSheetHidden(int i10, boolean z4) {
        setSheetHidden(i10, z4 ? 1 : 0);
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public void setSheetName(int i10, String str) {
        validateSheetIndex(i10);
        if (str != null && str.length() > 31) {
            str = str.substring(0, 31);
        }
        WorkbookUtil.validateSheetName(str);
        if (containsSheet(str, i10)) {
            throw new IllegalArgumentException("The workbook already contains a sheet of this name");
        }
        new XSSFFormulaUtils(this).updateSheetName(i10, str);
        this.workbook.getSheets().getSheetArray(i10).setName(str);
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public void setSheetOrder(String str, int i10) {
        int sheetIndex = getSheetIndex(str);
        List<XSSFSheet> list = this.sheets;
        list.add(i10, list.remove(sheetIndex));
        CTSheets sheets = this.workbook.getSheets();
        XmlObject xmlObjectCopy = sheets.getSheetArray(sheetIndex).copy();
        this.workbook.getSheets().removeSheet(sheetIndex);
        sheets.insertNewSheet(i10).set(xmlObjectCopy);
        for (int i11 = 0; i11 < this.sheets.size(); i11++) {
            this.sheets.get(i11).sheet = sheets.getSheetArray(i11);
        }
    }

    public void unLockRevision() {
        createProtectionFieldIfNotPresent();
        this.workbook.getWorkbookProtection().setLockRevision(false);
    }

    public void unLockStructure() {
        createProtectionFieldIfNotPresent();
        this.workbook.getWorkbookProtection().setLockStructure(false);
    }

    public void unLockWindows() {
        createProtectionFieldIfNotPresent();
        this.workbook.getWorkbookProtection().setLockWindows(false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: cloneSheet(I)Lorg/apache/poi/ss/usermodel/Sheet; */
    @Override // org.apache.poi.ss.usermodel.Workbook
    public XSSFSheet cloneSheet(int i10) {
        validateSheetIndex(i10);
        XSSFSheet xSSFSheet = this.sheets.get(i10);
        XSSFSheet xSSFSheetCreateSheet = createSheet(getUniqueSheetName(xSSFSheet.getSheetName()));
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            xSSFSheet.write(byteArrayOutputStream);
            xSSFSheetCreateSheet.read(new ByteArrayInputStream(byteArrayOutputStream.toByteArray()));
            CTWorksheet cTWorksheet = xSSFSheetCreateSheet.getCTWorksheet();
            if (cTWorksheet.isSetLegacyDrawing()) {
                logger.log(5, "Cloning sheets with comments is not yet supported.");
                cTWorksheet.unsetLegacyDrawing();
            }
            if (cTWorksheet.isSetPageSetup()) {
                logger.log(5, "Cloning sheets with page setup is not yet supported.");
                cTWorksheet.unsetPageSetup();
            }
            xSSFSheetCreateSheet.setSelected(false);
            XSSFDrawing xSSFDrawing = null;
            for (POIXMLDocumentPart pOIXMLDocumentPart : xSSFSheet.getRelations()) {
                if (pOIXMLDocumentPart instanceof XSSFDrawing) {
                    xSSFDrawing = (XSSFDrawing) pOIXMLDocumentPart;
                } else {
                    PackageRelationship packageRelationship = pOIXMLDocumentPart.getPackageRelationship();
                    xSSFSheetCreateSheet.getPackagePart().addRelationship(packageRelationship.getTargetURI(), packageRelationship.getTargetMode(), packageRelationship.getRelationshipType());
                    xSSFSheetCreateSheet.addRelation(packageRelationship.getId(), pOIXMLDocumentPart);
                }
            }
            if (xSSFDrawing != null) {
                if (cTWorksheet.isSetDrawing()) {
                    cTWorksheet.unsetDrawing();
                }
                xSSFSheetCreateSheet.createDrawingPatriarch().getCTDrawing().set(xSSFDrawing.getCTDrawing());
                Iterator<POIXMLDocumentPart> it = xSSFSheet.createDrawingPatriarch().getRelations().iterator();
                while (it.hasNext()) {
                    PackageRelationship packageRelationship2 = it.next().getPackageRelationship();
                    xSSFSheetCreateSheet.createDrawingPatriarch().getPackagePart().addRelationship(packageRelationship2.getTargetURI(), packageRelationship2.getTargetMode(), packageRelationship2.getRelationshipType(), packageRelationship2.getId());
                }
            }
            return xSSFSheetCreateSheet;
        } catch (IOException e) {
            throw new POIXMLException("Failed to clone sheet", e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: createCellStyle()Lorg/apache/poi/ss/usermodel/CellStyle; */
    @Override // org.apache.poi.ss.usermodel.Workbook
    public XSSFCellStyle createCellStyle() {
        return this.stylesSource.createCellStyle();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: createDataFormat()Lorg/apache/poi/ss/usermodel/DataFormat; */
    @Override // org.apache.poi.ss.usermodel.Workbook
    public XSSFDataFormat createDataFormat() {
        if (this.formatter == null) {
            this.formatter = new XSSFDataFormat(this.stylesSource);
        }
        return this.formatter;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: createFont()Lorg/apache/poi/ss/usermodel/Font; */
    @Override // org.apache.poi.ss.usermodel.Workbook
    public XSSFFont createFont() {
        XSSFFont xSSFFont = new XSSFFont();
        xSSFFont.registerTo(this.stylesSource);
        return xSSFFont;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: createName()Lorg/apache/poi/ss/usermodel/Name; */
    @Override // org.apache.poi.ss.usermodel.Workbook
    public XSSFName createName() {
        CTDefinedName cTDefinedNameNewInstance = CTDefinedName.Factory.newInstance();
        cTDefinedNameNewInstance.setName("");
        XSSFName xSSFName = new XSSFName(cTDefinedNameNewInstance, this);
        this.namedRanges.add(xSSFName);
        return xSSFName;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: findFont(SSSLjava/lang/String;ZZSB)Lorg/apache/poi/ss/usermodel/Font; */
    @Override // org.apache.poi.ss.usermodel.Workbook
    public XSSFFont findFont(short s9, short s10, short s11, String str, boolean z4, boolean z7, short s12, byte b) {
        return this.stylesSource.findFont(s9, s10, s11, str, z4, z7, s12, b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getCellStyleAt(S)Lorg/apache/poi/ss/usermodel/CellStyle; */
    @Override // org.apache.poi.ss.usermodel.Workbook
    public XSSFCellStyle getCellStyleAt(short s9) {
        return this.stylesSource.getStyleAt(s9);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getCreationHelper()Lorg/apache/poi/ss/usermodel/CreationHelper; */
    @Override // org.apache.poi.ss.usermodel.Workbook
    public XSSFCreationHelper getCreationHelper() {
        if (this._creationHelper == null) {
            this._creationHelper = new XSSFCreationHelper(this);
        }
        return this._creationHelper;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getFontAt(S)Lorg/apache/poi/ss/usermodel/Font; */
    @Override // org.apache.poi.ss.usermodel.Workbook
    public XSSFFont getFontAt(short s9) {
        return this.stylesSource.getFontAt(s9);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getName(Ljava/lang/String;)Lorg/apache/poi/ss/usermodel/Name; */
    @Override // org.apache.poi.ss.usermodel.Workbook
    public XSSFName getName(String str) {
        int nameIndex = getNameIndex(str);
        if (nameIndex < 0) {
            return null;
        }
        return this.namedRanges.get(nameIndex);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getNameAt(I)Lorg/apache/poi/ss/usermodel/Name; */
    @Override // org.apache.poi.ss.usermodel.Workbook
    public XSSFName getNameAt(int i10) {
        int size = this.namedRanges.size();
        if (size < 1) {
            throw new IllegalStateException("There are no defined names in this workbook");
        }
        if (i10 >= 0 && i10 <= size) {
            return this.namedRanges.get(i10);
        }
        StringBuilder sbG = f.g(i10, "Specified name index ", " is outside the allowable range (0..");
        sbG.append(size - 1);
        sbG.append(").");
        throw new IllegalArgumentException(sbG.toString());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getSheet(Ljava/lang/String;)Lorg/apache/poi/ss/usermodel/Sheet; */
    @Override // org.apache.poi.ss.usermodel.Workbook
    public XSSFSheet getSheet(String str) {
        for (XSSFSheet xSSFSheet : this.sheets) {
            if (str.equalsIgnoreCase(xSSFSheet.getSheetName())) {
                return xSSFSheet;
            }
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getSheetAt(I)Lorg/apache/poi/ss/usermodel/Sheet; */
    @Override // org.apache.poi.ss.usermodel.Workbook
    public XSSFSheet getSheetAt(int i10) {
        validateSheetIndex(i10);
        return this.sheets.get(i10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // org.apache.poi.ss.usermodel.Workbook
    public void removeName(String str) {
        for (int i10 = 0; i10 < this.namedRanges.size(); i10++) {
            if (this.namedRanges.get(i10).getNameName().equalsIgnoreCase(str)) {
                removeName(i10);
                return;
            }
        }
        throw new IllegalArgumentException(N2.g("Named range was not found: ", str));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // org.apache.poi.ss.usermodel.Workbook
    public void setSheetHidden(int i10, int i11) {
        validateSheetIndex(i10);
        WorkbookUtil.validateSheetState(i11);
        this.sheets.get(i10).sheet.setState(STSheetState.Enum.forInt(i11 + 1));
    }

    /* JADX DEBUG: Method merged with bridge method: createSheet()Lorg/apache/poi/ss/usermodel/Sheet; */
    @Override // org.apache.poi.ss.usermodel.Workbook
    public XSSFSheet createSheet() {
        String strI = "Sheet" + this.sheets.size();
        int i10 = 0;
        while (getSheet(strI) != null) {
            strI = C0644w3.i("Sheet", i10);
            i10++;
        }
        return createSheet(strI);
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public int getSheetIndex(Sheet sheet) {
        Iterator<XSSFSheet> it = this.sheets.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            if (it.next() == sheet) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public XSSFWorkbook(OPCPackage oPCPackage) throws IOException {
        super(oPCPackage);
        this._udfFinder = new IndexedUDFFinder(UDFFinder.DEFAULT);
        this._missingCellPolicy = Row.RETURN_NULL_AND_BLANK;
        load(XSSFFactory.getInstance());
    }

    public int addPicture(InputStream inputStream, int i10) throws IOException {
        int size = getAllPictures().size();
        XSSFPictureData xSSFPictureData = (XSSFPictureData) createRelationship(XSSFPictureData.RELATIONS[i10], XSSFFactory.getInstance(), size + 1, true);
        OutputStream outputStream = xSSFPictureData.getPackagePart().getOutputStream();
        IOUtils.copy(inputStream, outputStream);
        outputStream.close();
        this.pictures.add(xSSFPictureData);
        return size;
    }

    public XSSFWorkbook(InputStream inputStream) throws IOException {
        super(PackageHelper.open(inputStream));
        this._udfFinder = new IndexedUDFFinder(UDFFinder.DEFAULT);
        this._missingCellPolicy = Row.RETURN_NULL_AND_BLANK;
        load(XSSFFactory.getInstance());
    }

    /* JADX DEBUG: Method merged with bridge method: createSheet(Ljava/lang/String;)Lorg/apache/poi/ss/usermodel/Sheet; */
    @Override // org.apache.poi.ss.usermodel.Workbook
    public XSSFSheet createSheet(String str) {
        if (str != null) {
            if (!containsSheet(str, this.sheets.size())) {
                if (str.length() > 31) {
                    str = str.substring(0, 31);
                }
                WorkbookUtil.validateSheetName(str);
                CTSheet cTSheetAddSheet = addSheet(str);
                Iterator<XSSFSheet> it = this.sheets.iterator();
                int iMax = 1;
                while (it.hasNext()) {
                    iMax = (int) Math.max(it.next().sheet.getSheetId() + 1, iMax);
                }
                XSSFSheet xSSFSheet = (XSSFSheet) createRelationship(XSSFRelation.WORKSHEET, XSSFFactory.getInstance(), iMax);
                xSSFSheet.sheet = cTSheetAddSheet;
                cTSheetAddSheet.setId(xSSFSheet.getPackageRelationship().getId());
                cTSheetAddSheet.setSheetId(iMax);
                if (this.sheets.size() == 0) {
                    xSSFSheet.setSelected(true);
                }
                this.sheets.add(xSSFSheet);
                return xSSFSheet;
            }
            throw new IllegalArgumentException("The workbook already contains a sheet of this name");
        }
        throw new IllegalArgumentException("sheetName must not be null");
    }

    @Override // org.apache.poi.ss.usermodel.Workbook
    public void setPrintArea(int i10, int i11, int i12, int i13, int i14) {
        setPrintArea(i10, getReferencePrintArea(getSheetName(i10), i11, i12, i13, i14));
    }

    @Deprecated
    public XSSFWorkbook(String str) throws IOException {
        this(POIXMLDocument.openPackage(str));
    }

    public void removeName(XSSFName xSSFName) {
        if (this.namedRanges.remove(xSSFName)) {
            return;
        }
        throw new IllegalArgumentException("Name was not found: " + xSSFName);
    }
}
