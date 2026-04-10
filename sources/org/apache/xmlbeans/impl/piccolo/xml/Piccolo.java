package org.apache.xmlbeans.impl.piccolo.xml;

import com.xiaomi.onetrack.h.d.a;
import java.io.IOException;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.net.MalformedURLException;
import java.util.Locale;
import org.apache.poi.ddf.EscherProperties;
import org.apache.poi.hssf.record.BookBoolRecord;
import org.apache.poi.hssf.record.DBCellRecord;
import org.apache.poi.hssf.record.DrawingGroupRecord;
import org.apache.poi.hssf.record.DrawingSelectionRecord;
import org.apache.poi.hssf.record.EscherAggregate;
import org.apache.poi.hssf.record.ExtendedFormatRecord;
import org.apache.poi.hssf.record.InterfaceEndRecord;
import org.apache.poi.hssf.record.InterfaceHdrRecord;
import org.apache.poi.hssf.record.MergeCellsRecord;
import org.apache.poi.hssf.record.ScenarioProtectRecord;
import org.apache.poi.hssf.record.pivottable.StreamIDRecord;
import org.apache.poi.hssf.record.pivottable.ViewSourceRecord;
import org.apache.xmlbeans.XmlErrorCodes;
import org.apache.xmlbeans.impl.piccolo.io.FileFormatException;
import org.apache.xmlbeans.impl.piccolo.io.IllegalCharException;
import org.apache.xmlbeans.impl.piccolo.util.DuplicateKeyException;
import org.xml.sax.ContentHandler;
import org.xml.sax.DTDHandler;
import org.xml.sax.DocumentHandler;
import org.xml.sax.EntityResolver;
import org.xml.sax.ErrorHandler;
import org.xml.sax.InputSource;
import org.xml.sax.Locator;
import org.xml.sax.Parser;
import org.xml.sax.SAXException;
import org.xml.sax.SAXNotRecognizedException;
import org.xml.sax.SAXNotSupportedException;
import org.xml.sax.SAXParseException;
import org.xml.sax.XMLReader;
import org.xml.sax.ext.DeclHandler;
import org.xml.sax.ext.LexicalHandler;

/* JADX INFO: loaded from: classes7.dex */
public class Piccolo implements Parser, Locator, XMLReader {
    public static final short CDATA = 257;
    public static final short CLOSE_TAG = 264;
    public static final short DTD_START = 267;
    public static final short DTD_START_SKIPEXTERNAL = 268;
    public static final short EMPTY_TAG = 265;
    public static final short ENTITY_REF = 293;
    public static final short EQ = 262;
    public static final short FIXED = 273;
    public static final short IMPLIED = 272;
    public static final short MODIFIER = 306;
    public static final short NAME = 260;
    public static final short OPEN_TAG = 263;
    public static final short PI = 259;
    public static final short PUBLIC = 270;
    public static final short REQUIRED = 271;
    public static final short SKIPPED_ENTITY_REF = 297;
    public static final short STRING = 261;
    public static final short SYSTEM = 269;
    public static final short TAG_END = 258;
    public static final short WHITESPACE = 266;
    public static final short XML_DOC_OR_TEXT_DECL = 317;
    public static final short XML_TEXT_DECL = 316;
    public static final short YYERRCODE = 256;
    static final short YYFINAL = 3;
    static final short YYMAXTOKEN = 317;
    static final int YYSTACKSIZE = 500;
    static final int YYTABLESIZE = 508;
    int attributeType;
    ContentHandler contentHandler;
    DeclHandler declHandler;
    DocumentEntity docEntity;
    DocumentHandler documentHandler;
    DTDHandler dtdHandler;
    String dtdName;
    String dtdPubID;
    String dtdSysID;
    ElementDefinition elementDefinition;
    ErrorHandler errorHandler;
    boolean fExternalGeneralEntities;
    boolean fExternalParameterEntities;
    boolean fLexicalParameterEntities;
    boolean fNamespacePrefixes;
    boolean fNamespaces;
    boolean fResolveDTDURIs;
    LexicalHandler lexHandler;
    PiccoloLexer lexer;
    StringBuffer modelBuffer;
    private char[] oneCharBuffer;
    boolean parsingInProgress;
    String pubID;
    int saxVersion;
    private StartLocator startLocator;
    int statemax;
    int stateptr;
    int stateptrmax;
    int[] statestk;
    String sysID;
    int valptr;
    String[] valstk;
    int yychar;
    boolean yydebug;
    int yyerrflag;
    String yylval;
    int yym;
    int yyn;
    int yynerrs;
    String yys;
    int yystate;
    String yytext;
    String yyval;
    static final short[] yylhs = {-1, 0, 0, 1, 1, 1, 5, 5, 3, 3, 3, 4, 4, 7, 7, 7, 8, 8, 9, 9, 2, 2, 2, 2, 2, 2, 12, 12, 14, 14, 10, 10, 10, 13, 13, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 15, 15, 20, 20, 21, 21, 22, 22, 16, 16, 16, 16, 16, 16, 18, 18, 17, 23, 24, 24, 25, 25, 25, 25, 25, 25, 25, 25, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 27, 27, 19, 28, 28, 28, 28, 29, 29, 29, 29, 30, 30, 30, 34, 34, 36, 36, 35, 35, 35, 35, 31, 31, 33, 33, 32, 32, 32, 32, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6};
    static final short[] yylen = {2, 4, 3, 1, 1, 0, 1, 1, 1, 3, 2, 2, 0, 1, 1, 1, 1, 2, 0, 1, 4, 3, 4, 3, 6, 2, 2, 4, 7, 9, 3, 3, 5, 3, 5, 0, 2, 2, 2, 2, 2, 2, 3, 3, 4, 4, 4, 3, 2, 3, 2, 0, 4, 7, 7, 11, 8, 8, 11, 7, 9, 4, 3, 0, 3, 5, 5, 5, 5, 7, 7, 5, 5, 1, 1, 1, 1, 1, 1, 1, 1, 5, 7, 1, 5, 7, 1, 1, 1, 1, 6, 5, 10, 2, 2, 2, 2, 5, 5, 1, 4, 3, 3, 3, 2, 4, 2, 4, 2, 1, 1, 1, 0, 0, 4, 4, 5, 4, 2, 2, 2, 2, 2};
    static final short[] yydefred = {0, 3, 4, 0, 0, 14, EscherAggregate.ST_FLOWCHARTINTERNALSTORAGE, 8, 13, 0, 0, 15, 0, 0, 0, 35, 0, 0, 0, 0, 0, 0, 0, 2, 0, 25, 10, 0, 6, 7, 35, 0, 26, 35, 122, 119, EscherAggregate.ST_FLOWCHARTINTERNALSTORAGE, 9, EscherAggregate.ST_FLOWCHARTMANUALINPUT, 121, EscherAggregate.ST_FLOWCHARTINTERNALSTORAGE, 0, 120, 16, 30, 0, 0, 31, 0, 1, 11, 0, 0, 0, 21, 35, 0, 0, 0, 40, 36, 37, 38, 39, 41, 63, 0, 23, 0, 0, 0, EscherAggregate.ST_FLOWCHARTINTERNALSTORAGE, 0, 17, 0, 0, 20, 0, 0, 0, 0, 0, 0, 0, 35, 0, 0, 0, 0, 35, 51, 0, 0, 22, 27, EscherAggregate.ST_FLOWCHARTPREPARATION, EscherAggregate.ST_FLOWCHARTDOCUMENT, 0, EscherAggregate.ST_FLOWCHARTMULTIDOCUMENT, 0, 0, 0, 0, 32, 0, 0, 0, 0, 62, 0, 0, 0, 0, 16, 48, 50, 0, 0, 0, 0, 0, EscherAggregate.ST_FLOWCHARTTERMINATOR, 0, 0, 33, 0, 24, 0, 0, 0, 47, 49, 45, 46, 51, 0, 0, 0, 64, 61, 28, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 86, 87, 0, 88, 89, 0, 0, 0, 0, 0, 34, 0, 0, 0, 0, 0, 0, 0, 0, 52, 0, 93, 96, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, EscherAggregate.ST_FLOWCHARTDECISION, EscherAggregate.ST_FLOWCHARTPROCESS, EscherAggregate.ST_FLOWCHARTINPUTOUTPUT, 94, 95, 73, 0, 0, 74, 75, 76, 77, 78, 79, 80, 0, 0, 29, 53, 0, 54, 0, 0, 0, 0, 59, 0, 0, 0, 0, EscherAggregate.ST_CURVEDUPARROW, 0, 0, 0, 0, 0, 0, 85, 0, 0, 0, 0, 0, 56, 57, 0, 0, 0, EscherAggregate.ST_UTURNARROW, 0, EscherAggregate.ST_CURVEDRIGHTARROW, EscherAggregate.ST_CURVEDLEFTARROW, EscherAggregate.ST_CURVEDDOWNARROW, 0, 0, EscherAggregate.ST_ELLIPSERIBBON, 83, 0, 0, 71, 65, 67, 0, 72, 66, 68, 0, 0, 0, 60, 0, 0, 0, 0, 100, 0, 0, 0, 0, 0, 0, 90, 0, 98, 0, 0, 81, 0, 0, 69, 70, 55, 58, 0, 0, 0, 0, 0, 84, 82, 0, 92};
    static final short[] yydgoto = {3, 4, 12, 26, 23, 30, 18, 59, EscherAggregate.ST_CURVEDUPARROW, 46, 15, 27, 16, 79, 17, 60, 61, 62, 63, 64, 89, 90, EscherAggregate.ST_FLOWCHARTPREPARATION, 65, 92, 138, 202, EscherProperties.GEOTEXT__TIGHTORTRACK, EscherAggregate.ST_TEXTCASCADEUP, EscherAggregate.ST_TEXTSLANTDOWN, EscherAggregate.ST_TEXTCANUP, EscherAggregate.ST_ACCENTBORDERCALLOUT90, 190, 182, EscherAggregate.ST_SUN, EscherAggregate.ST_MOON, EscherAggregate.ST_BRACKETPAIR};
    static final short[] yysindex = {-120, 0, 0, 0, EscherAggregate.ST_ACCENTBORDERCALLOUT90, 0, 0, 0, 0, -213, -166, 0, -250, -248, EscherAggregate.ST_ACCENTBORDERCALLOUT90, 0, -10, -206, -119, -239, -188, -248, -250, 0, -248, 0, 0, -41, 0, 0, 0, -16, 0, 0, 0, 0, 0, 0, 0, 0, 0, -10, 0, 0, 0, EscherAggregate.ST_TEXTDEFLATETOP, -237, 0, InterfaceHdrRecord.sid, 0, 0, -194, -194, -194, 0, 0, -10, -223, -194, 0, 0, 0, 0, 0, 0, 0, -7, 0, 18, EscherAggregate.ST_CURVEDRIGHTARROW, EscherAggregate.ST_FLOWCHARTPREPARATION, 0, 127, 0, -194, -194, 0, -194, -194, -137, -146, -88, -54, 77, 0, 77, -194, -194, -209, 0, 0, -24, -194, 0, 0, 0, 0, EscherAggregate.ST_TEXTRINGINSIDE, 0, -108, -76, -53, -15, 0, -135, -117, -194, -79, 0, -194, 77, -66, -59, 0, 0, 0, 43, -139, -194, -147, -32, 0, -194, -194, 0, -194, 0, 204, ViewSourceRecord.sid, 232, 0, 0, 0, 0, 0, -264, -194, -194, 0, 0, 0, 15, 76, -194, -194, 210, -194, -194, -194, -133, -103, -86, 0, 0, -194, 0, 0, EscherAggregate.ST_CLOUDCALLOUT, EscherAggregate.ST_CLOUDCALLOUT, EscherAggregate.ST_ACTIONBUTTONDOCUMENT, EscherAggregate.ST_ACTIONBUTTONDOCUMENT, -194, 0, 16, -235, 35, -194, -194, -192, 97, 92, 0, -103, 0, 0, EscherAggregate.ST_CLOUDCALLOUT, EscherAggregate.ST_CLOUDCALLOUT, EscherAggregate.ST_CLOUDCALLOUT, -55, -55, 55, EscherAggregate.ST_CLOUDCALLOUT, EscherAggregate.ST_CLOUDCALLOUT, -194, -194, -194, EscherAggregate.ST_FLOWCHARTINTERNALSTORAGE, 0, 0, 0, 0, 0, 0, -194, -194, 0, 0, 0, 0, 0, 0, 0, -194, -194, 0, 0, -194, 0, 123, 130, -194, -194, 0, -194, -55, EscherAggregate.ST_CLOUDCALLOUT, EscherAggregate.ST_CLOUDCALLOUT, 0, -194, -194, -194, 49, -251, EscherAggregate.ST_FLOWCHARTTERMINATOR, 0, 135, -39, 44, EscherAggregate.ST_TEXTRINGOUTSIDE, 67, 0, 0, 68, 76, EscherAggregate.ST_TEXTARCHUPCURVE, 0, -28, 0, 0, 0, -194, -55, 0, 0, -194, -194, 0, 0, 0, -194, 0, 0, 0, -194, -194, -194, 0, 89, -194, -55, -194, 0, EscherAggregate.ST_FLOWCHARTPREDEFINEDPROCESS, 135, EscherAggregate.ST_CURVEDLEFTARROW, EscherAggregate.ST_FLOWCHARTPROCESS, 148, EscherAggregate.ST_TEXTCURVEUP, 0, 135, 0, -194, 65, 0, -194, -194, 0, 0, 0, 0, -194, EscherAggregate.ST_TEXTFADERIGHT, EscherAggregate.ST_TEXTFADELEFT, 119, EscherAggregate.ST_TEXTCIRCLEPOUR, 0, 0, 131, 0};
    static final short[] yyrindex = {191, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, EscherProperties.LINESTYLE__LINETYPE, 0, 0, 52, 0, 0, 202, 0, EscherProperties.LINESTYLE__LINETYPE, 0, 0, EscherProperties.LINESTYLE__LINETYPE, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, EscherAggregate.ST_TEXTDEFLATEINFLATEDEFLATE, 0, 0, 0, 208, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -80, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 202, 0, 0, 0, -50, 0, -12, 193, 193, 0, 0, 0, 0, 202, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -153, 0, 0, 0, 0, 0, 9, 0, 0, 0, 0, 0, 0, 0, 0, 208, 0, 0, -178, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 202, 202, 0, 0, 0, 202, 0, 31, 160, 0, 0, 202, 0, 0, -25, -25, 0, 0, -178, 0, 0, 208, 0, 202, 202, 0, 0, 0, 0, 0, 0, 0, -13, 17, -263, EscherAggregate.ST_TEXTFADEUP, 0, 0, -263, -263, EscherAggregate.ST_ACTIONBUTTONMOVIE, -186, EscherAggregate.ST_ACTIONBUTTONMOVIE, 0, 0, 0, 0, 0, 0, 0, BookBoolRecord.sid, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 202, 0, -164, 0, -258, -200, 0, EscherAggregate.ST_TEXTINFLATETOP, -164, -164, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 208, 0, 0, 0, 0, 0, 0, -124, 0, 0, 0, EscherAggregate.ST_TEXTINFLATETOP, BookBoolRecord.sid, 0, 0, 0, 0, 0, 0, 0, 0, 202, 202, 0, 42, BookBoolRecord.sid, 0, -252, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 176, 0, 0, BookBoolRecord.sid, EscherAggregate.ST_TEXTINFLATETOP, 0, 0, 0, 0, EscherAggregate.ST_TEXTINFLATETOP, 0, 0, 0, 0, 0, 0, 0, 0};
    public static final short NDATA = 300;
    static final short[] yygindex = {0, 0, EscherProperties.LINESTYLE__LINEESTARTARROWLENGTH, NDATA, EscherProperties.GEOMETRY__ADJUST2VALUE, 27, 125, EscherProperties.GEOTEXT__TIGHTORTRACK, -19, -51, 0, 46, 0, 28, 0, 0, 0, 0, 0, 0, EscherProperties.FILL__SHAPEORIGINY, EscherProperties.FILL__SHADETYPE, 369, 0, 0, 0, 344, 66, 0, 370, 371, -130, -152, -128, EscherProperties.GEOTEXT__STRETCHCHARHEIGHT, -174, 267};
    public static final short RBRACKET_END = 281;
    public static final short DOUBLE_RBRACKET_END = 282;
    public static final short PERCENT = 283;
    public static final short ENUMERATION = 284;
    public static final short RPAREN = 275;
    public static final short NOTATION_START = 280;
    public static final short LBRACKET = 276;
    public static final short PIPE = 277;
    public static final short LPAREN = 274;
    public static final short ID = 286;
    public static final short ENTITY_DECL_START = 278;
    public static final short ATTLIST_START = 279;
    public static final short IDREF = 287;
    public static final short NOTATION = 285;
    public static final short IDREFS = 288;
    static final short[] yytable = {45, 48, EscherAggregate.ST_TEXTCIRCLEPOUR, EscherAggregate.ST_FLOWCHARTPREDEFINEDPROCESS, 217, 157, 191, EscherAggregate.ST_TEXTWAVE3, EscherAggregate.ST_CLOUDCALLOUT, 5, EscherAggregate.ST_TEXTBUTTONPOUR, 5, EscherAggregate.ST_FLOWCHARTPREDEFINEDPROCESS, 6, EscherAggregate.ST_FLOWCHARTPREDEFINEDPROCESS, 7, 8, EscherAggregate.ST_CLOUDCALLOUT, 8, EscherAggregate.ST_CLOUDCALLOUT, EscherAggregate.ST_TEXTCANDOWN, 76, 176, 99, 191, StreamIDRecord.sid, EscherProperties.GEOTEXT__REVERSEROWORDER, 43, EscherAggregate.ST_CURVEDDOWNARROW, 219, 220, 73, 80, 81, 82, EscherAggregate.ST_FLOWCHARTINPUTOUTPUT, EscherAggregate.ST_FLOWCHARTPREDEFINEDPROCESS, 44, 88, 91, 217, 120, EscherAggregate.ST_TEXTCANDOWN, 43, 176, EscherAggregate.ST_TEXTCURVEUP, EscherAggregate.ST_TEXTCURVEDOWN, 19, DBCellRecord.sid, EscherAggregate.ST_FLOWCHARTPREDEFINEDPROCESS, 216, 11, 32, 11, EscherAggregate.ST_CLOUDCALLOUT, 99, 100, EscherAggregate.ST_FLOWCHARTINTERNALSTORAGE, EscherAggregate.ST_UTURNARROW, EscherAggregate.ST_CURVEDRIGHTARROW, 18, EscherProperties.GEOTEXT__HASTEXTEFFECT, 31, 219, 220, 206, EscherAggregate.ST_ELLIPSERIBBON2, 260, 71, 88, 33, 140, 43, 119, 73, EscherAggregate.ST_ELLIPSERIBBON2, 66, EscherAggregate.ST_ELLIPSERIBBON2, 43, 68, 18, 86, 87, 84, DBCellRecord.sid, 271, 216, 127, 47, 99, 129, 18, EscherAggregate.ST_TEXTDEFLATEBOTTOM, EscherAggregate.ST_TEXTDEFLATETOP, 20, 86, 87, EscherAggregate.ST_TEXTFADEUP, 18, 135, EscherAggregate.ST_BORDERCALLOUT90, 83, 85, EscherAggregate.ST_BRACEPAIR, 141, 19, EscherAggregate.ST_TEXTRINGINSIDE, 19, 210, EscherAggregate.ST_TEXTARCHDOWNCURVE, 204, 18, EscherAggregate.ST_ELLIPSERIBBON2, 18, EscherAggregate.ST_CLOUDCALLOUT, 208, 209, EscherAggregate.ST_TEXTWAVE4, 160, 73, 73, 19, 19, 19, 19, EscherAggregate.ST_TEXTINFLATETOP, 18, EscherAggregate.ST_TEXTFADERIGHT, EscherAggregate.ST_TEXTFADELEFT, 43, EscherAggregate.ST_FLOWCHARTDECISION, 73, ScenarioProtectRecord.sid, 222, 223, EscherAggregate.ST_FLOWCHARTTERMINATOR, 18, EscherAggregate.ST_ELLIPSERIBBON, 34, EscherAggregate.ST_CURVEDLEFTARROW, 35, 126, InterfaceHdrRecord.sid, 133, 36, 37, 38, 39, 18, EscherAggregate.ST_TEXTFADEDOWN, 18, 136, 137, 122, 19, EscherAggregate.ST_TEXTARCHUPCURVE, 146, 148, 73, 19, 234, 69, DrawingGroupRecord.sid, EscherAggregate.ST_TEXTSLANTUP, 134, 70, 72, 236, DrawingSelectionRecord.sid, 238, 134, EscherAggregate.ST_TEXTBUTTONPOUR, EscherAggregate.ST_ELLIPSERIBBON2, EscherAggregate.ST_TEXTDEFLATEINFLATEDEFLATE, 177, InterfaceEndRecord.sid, 40, 41, 73, 35, EscherAggregate.ST_CALLOUT90, 128, 42, ViewSourceRecord.sid, 228, 123, 35, MergeCellsRecord.sid, EscherAggregate.ST_ACCENTCALLOUT90, 259, 73, 232, 233, 262, 263, 1, 97, 2, 35, 35, 35, 35, 35, 266, 267, 177, EscherAggregate.ST_FLOWCHARTPROCESS, 269, 124, 272, 130, 214, 73, 73, 35, 35, 35, 131, 5, EscherAggregate.ST_ACCENTCALLOUT90, RBRACKET_END, 35, 35, DOUBLE_RBRACKET_END, PERCENT, 8, 139, 73, 35, ENUMERATION, 264, 42, 42, EscherAggregate.ST_FLOWCHARTPREDEFINEDPROCESS, 265, EscherProperties.GEOTEXT__STRETCHTOFITSHAPE, EscherAggregate.ST_FLOWCHARTMANUALINPUT, 51, 52, 53, 54, EscherAggregate.ST_FLOWCHARTPREDEFINEDPROCESS, 73, 5, 42, EscherAggregate.ST_CLOUDCALLOUT, 125, 257, 14, 258, 8, 73, 5, EscherAggregate.ST_CLOUDCALLOUT, 55, 56, 22, 24, 14, 8, 11, 57, 51, 52, 53, 24, 22, 58, 24, 43, 43, 51, 52, 53, 205, EscherAggregate.ST_ELLIPSERIBBON2, 161, 5, 67, 55, 56, 73, 43, EscherAggregate.ST_ELLIPSERIBBON2, 8, 11, 57, 93, 55, 56, 44, 44, 58, 207, 11, 57, 51, 52, 53, 94, 91, 58, 5, 44, 13, EscherProperties.GEOTEXT__CHARBOUNDINGBOX, 28, 29, 91, 8, 73, 35, 21, 55, 56, EscherProperties.GEOTEXT__SCALETEXTONPATH, EscherProperties.GEOTEXT__STRETCHCHARHEIGHT, EscherProperties.GEOTEXT__NOMEASUREALONGPATH, 35, 11, 57, 51, 52, 53, 239, 132, 58, EscherProperties.GEOTEXT__SMALLCAPSFONT, 255, RPAREN, 35, 35, 35, 73, 73, NOTATION_START, 5, EscherAggregate.ST_TEXTINFLATEBOTTOM, 55, 56, 17, 17, 73, 8, 11, 57, 35, 35, 35, 49, 212, 58, 50, 35, 35, 51, 52, 53, 211, 34, 35, 35, BookBoolRecord.sid, 73, LBRACKET, 36, 95, 38, 39, 73, PIPE, ExtendedFormatRecord.sid, 55, 56, 34, 73, 35, EscherProperties.GEOTEXT__HASTEXTEFFECT, 11, 57, 36, 230, 38, 39, 34, 58, 35, 273, 231, LPAREN, 36, EscherProperties.GEOTEXT__ROTATECHARACTERS, 38, 39, ID, EscherProperties.GEOTEXT__KERNCHARACTERS, LPAREN, 40, 41, 34, 268, 35, 256, 42, EscherProperties.GEOTEXT__BOLDFONT, 36, ENTITY_DECL_START, 38, 39, 73, ATTLIST_START, 96, 40, 41, EscherProperties.GEOTEXT__ITALICFONT, 252, 253, 187, 42, 188, 189, 98, 40, 41, EscherAggregate.ST_FLOWCHARTINTERNALSTORAGE, IDREF, EscherAggregate.ST_FLOWCHARTINTERNALSTORAGE, LPAREN, 42, NOTATION, EscherAggregate.ST_FLOWCHARTINTERNALSTORAGE, 73, EscherAggregate.ST_FLOWCHARTINTERNALSTORAGE, EscherAggregate.ST_FLOWCHARTINTERNALSTORAGE, 74, 75, 121, 40, 41, 18, 5, 18, IDREFS, 42, 6, EscherProperties.GEOTEXT__REVERSEROWORDER, 7, 8, 9, 10, 5, 97, 12, 18, 5, 192, 5, 5, 5, 5, 18, EscherAggregate.ST_FLOWCHARTINTERNALSTORAGE, EscherAggregate.ST_FLOWCHARTINTERNALSTORAGE, EscherAggregate.ST_FLOWCHARTINTERNALSTORAGE, 73, EscherAggregate.ST_TEXTRINGOUTSIDE, 19, 18, EscherAggregate.ST_FLOWCHARTINTERNALSTORAGE, 18, 73, EscherAggregate.ST_TEXTDEFLATEINFLATE, 193, 77, 78, 18, 73, 16, 18, 77, 78, 25, 11, 194, 195, 196, 197, EscherAggregate.ST_ACTIONBUTTONDOCUMENT, EscherAggregate.ST_ACTIONBUTTONSOUND, EscherAggregate.ST_ACTIONBUTTONMOVIE, 201, 73, 5, 43, 77, 78, 77, 78, 73, EscherAggregate.ST_FLOWCHARTDOCUMENT, EscherAggregate.ST_FLOWCHARTMULTIDOCUMENT, 77, EscherAggregate.ST_TEXTBUTTONCURVE, EscherAggregate.ST_TEXTARCHDOWNPOUR, 203, EscherAggregate.ST_TEXTCASCADEDOWN, 156, 270, 261};
    public static final short EMPTY = 309;
    public static final short ANY = 310;
    public static final short COMMA = 312;
    public static final short COMMENT = 301;
    public static final short INCLUDE = 304;
    public static final short IGNORE = 305;
    public static final short PREFIXED_NAME = 298;
    public static final short UNPREFIXED_NAME = 299;
    public static final short PCDATA = 307;
    public static final short IGNORED_CONDITIONAL_START = 303;
    public static final short INTERNAL_ENTITY_REF = 295;
    public static final short EXTERNAL_ENTITY_REF = 296;
    public static final short XML_DOC_DECL = 315;
    public static final short ENTITY_END = 294;
    public static final short CONDITIONAL_START = 302;
    public static final short ELEMENT_DECL_START = 308;
    public static final short STAR = 311;
    public static final short QUESTION = 313;
    public static final short PLUS = 314;
    public static final short ENTITY = 289;
    public static final short ENTITIES = 290;
    public static final short NMTOKEN = 291;
    public static final short NMTOKENS = 292;
    static final short[] yycheck = {19, 20, 266, 266, EscherAggregate.ST_CALLOUT90, 135, EscherAggregate.ST_TEXTWAVE3, 135, 266, 259, LPAREN, 259, RPAREN, 263, PIPE, 265, 266, RPAREN, 266, PIPE, EscherAggregate.ST_TEXTCIRCLEPOUR, 258, EscherAggregate.ST_TEXTCIRCLEPOUR, RPAREN, 176, 177, PIPE, 266, 79, EscherAggregate.ST_ACCENTBORDERCALLOUT90, 182, 266, 51, 52, 53, 86, 87, LBRACKET, 57, 58, 214, 92, EscherAggregate.ST_TEXTSLANTUP, 266, EscherAggregate.ST_TEXTSLANTUP, EMPTY, ANY, 260, EscherAggregate.ST_CALLOUT90, COMMA, EscherAggregate.ST_CALLOUT90, COMMENT, 258, COMMENT, COMMA, 74, 75, 266, 77, 78, COMMA, COMMA, 16, DBCellRecord.sid, 216, NDATA, 266, EscherProperties.GEOTEXT__HASTEXTEFFECT, 41, 88, LBRACKET, 122, 266, 92, 266, RPAREN, 30, PIPE, 266, 33, 258, INCLUDE, IGNORE, 56, 214, 259, 214, EscherAggregate.ST_CLOUDCALLOUT, LBRACKET, RPAREN, EscherAggregate.ST_FLOWCHARTPROCESS, PIPE, EscherAggregate.ST_TEXTRINGOUTSIDE, EscherAggregate.ST_TEXTARCHUPCURVE, 260, INCLUDE, IGNORE, 148, LBRACKET, EscherAggregate.ST_FLOWCHARTMANUALINPUT, EscherAggregate.ST_TEXTBUTTONPOUR, 55, 56, EscherAggregate.ST_TEXTCASCADEUP, 123, 258, 125, 260, NDATA, 128, 161, RPAREN, COMMA, PIPE, 260, EscherAggregate.ST_TEXTDEFLATEINFLATE, EscherAggregate.ST_TEXTDEFLATEINFLATEDEFLATE, 136, 137, 266, 266, LPAREN, RPAREN, LBRACKET, PIPE, EscherAggregate.ST_TEXTARCHUPCURVE, COMMA, 146, EscherAggregate.ST_TEXTBUTTONCURVE, 266, 84, 266, EscherAggregate.ST_SUN, EscherAggregate.ST_MOON, EscherAggregate.ST_BRACKETPAIR, 89, 260, PERCENT, 257, LBRACKET, 259, 258, 193, DOUBLE_RBRACKET_END, 263, 264, 265, 266, COMMA, DOUBLE_RBRACKET_END, LPAREN, PREFIXED_NAME, UNPREFIXED_NAME, 261, PCDATA, 127, 128, 129, 266, COMMA, 211, 36, StreamIDRecord.sid, 266, IGNORED_CONDITIONAL_START, 40, 41, BookBoolRecord.sid, 219, 220, IGNORED_CONDITIONAL_START, LPAREN, 260, EscherAggregate.ST_TEXTARCHDOWNCURVE, 260, 194, INTERNAL_ENTITY_REF, EXTERNAL_ENTITY_REF, 266, 259, 266, 260, COMMENT, 202, 203, 261, 266, 206, LPAREN, EscherProperties.GEOTEXT__REVERSEROWORDER, 266, 210, 211, EscherProperties.GEOTEXT__TIGHTORTRACK, EscherProperties.GEOTEXT__STRETCHTOFITSHAPE, XML_DOC_DECL, 71, 317, ENTITY_DECL_START, ATTLIST_START, NOTATION_START, RBRACKET_END, DOUBLE_RBRACKET_END, EscherProperties.GEOTEXT__SMALLCAPSFONT, 255, 260, 260, 258, 261, 260, LBRACKET, 266, 266, 266, ENTITY_END, INTERNAL_ENTITY_REF, EXTERNAL_ENTITY_REF, LBRACKET, 259, LPAREN, 271, COMMENT, CONDITIONAL_START, LPAREN, RPAREN, 266, 258, 266, ELEMENT_DECL_START, NOTATION_START, EscherProperties.GEOTEXT__NOMEASUREALONGPATH, RBRACKET_END, DOUBLE_RBRACKET_END, 258, 253, LPAREN, 260, ENTITY_DECL_START, ATTLIST_START, NOTATION_START, RBRACKET_END, 266, 266, 259, ENTITY_END, 258, 261, RPAREN, 4, PIPE, 266, 266, 259, 266, INTERNAL_ENTITY_REF, EXTERNAL_ENTITY_REF, 12, 13, 14, 266, COMMENT, CONDITIONAL_START, ENTITY_DECL_START, ATTLIST_START, NOTATION_START, 21, 22, ELEMENT_DECL_START, 24, RBRACKET_END, DOUBLE_RBRACKET_END, ENTITY_DECL_START, ATTLIST_START, NOTATION_START, 258, 258, 261, 259, ENTITY_END, INTERNAL_ENTITY_REF, EXTERNAL_ENTITY_REF, 266, ENTITY_END, 266, 266, COMMENT, CONDITIONAL_START, ENTITY_END, INTERNAL_ENTITY_REF, EXTERNAL_ENTITY_REF, RBRACKET_END, DOUBLE_RBRACKET_END, ELEMENT_DECL_START, 258, COMMENT, CONDITIONAL_START, ENTITY_DECL_START, ATTLIST_START, NOTATION_START, RBRACKET_END, 258, ELEMENT_DECL_START, 259, ENTITY_END, 4, 261, 316, 317, 266, 266, 266, 259, 12, INTERNAL_ENTITY_REF, EXTERNAL_ENTITY_REF, 271, 272, 273, 266, COMMENT, CONDITIONAL_START, ENTITY_DECL_START, ATTLIST_START, NOTATION_START, RPAREN, DOUBLE_RBRACKET_END, ELEMENT_DECL_START, 260, 260, 263, ENTITY_DECL_START, ATTLIST_START, NOTATION_START, 266, 266, 269, 259, 261, INTERNAL_ENTITY_REF, EXTERNAL_ENTITY_REF, EMPTY, ANY, 266, 266, COMMENT, CONDITIONAL_START, ENTITY_END, INTERNAL_ENTITY_REF, EXTERNAL_ENTITY_REF, 21, 258, ELEMENT_DECL_START, 24, COMMENT, CONDITIONAL_START, ENTITY_DECL_START, ATTLIST_START, NOTATION_START, 261, 257, ELEMENT_DECL_START, 259, PCDATA, 266, 261, 263, 264, 265, 266, 266, 261, 258, INTERNAL_ENTITY_REF, EXTERNAL_ENTITY_REF, 257, 266, 259, COMMA, COMMENT, CONDITIONAL_START, 263, 258, 265, 266, 257, ELEMENT_DECL_START, 259, RPAREN, 258, PIPE, 263, RPAREN, 265, 266, RPAREN, 260, PIPE, INTERNAL_ENTITY_REF, EXTERNAL_ENTITY_REF, 257, STAR, 259, 258, COMMENT, 261, 263, 258, 265, 266, 266, 258, ENTITY_END, INTERNAL_ENTITY_REF, EXTERNAL_ENTITY_REF, 271, 272, 273, STAR, COMMENT, QUESTION, PLUS, ENTITY_END, INTERNAL_ENTITY_REF, EXTERNAL_ENTITY_REF, 257, RPAREN, 259, PIPE, COMMENT, 260, 263, 266, 265, 266, 269, 270, ENTITY_END, INTERNAL_ENTITY_REF, EXTERNAL_ENTITY_REF, RPAREN, 259, PIPE, STAR, COMMENT, 263, PIPE, 265, 266, 267, 268, 259, RPAREN, 0, PIPE, 263, 257, 265, 266, 267, 268, 258, ENTITY_END, INTERNAL_ENTITY_REF, EXTERNAL_ENTITY_REF, 266, 261, 258, PCDATA, COMMENT, LBRACKET, 266, 261, LPAREN, 269, 270, RPAREN, 266, PCDATA, 260, 269, 270, 14, COMMENT, NOTATION, ID, IDREF, IDREFS, ENTITY, ENTITIES, NMTOKEN, NMTOKENS, 266, COMMENT, 266, 269, 270, 269, 270, 266, 88, 88, 269, 270, 134, 160, 135, 135, 259, EscherProperties.GEOTEXT__HASTEXTEFFECT};
    static final String[] yyname = {"end-of-file", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "CDATA", "TAG_END", "PI", "NAME", "STRING", "EQ", "OPEN_TAG", "CLOSE_TAG", "EMPTY_TAG", "WHITESPACE", "DTD_START", "DTD_START_SKIPEXTERNAL", "SYSTEM", "PUBLIC", "REQUIRED", "IMPLIED", "FIXED", "LPAREN", "RPAREN", "LBRACKET", "PIPE", "ENTITY_DECL_START", "ATTLIST_START", "NOTATION_START", "RBRACKET_END", "DOUBLE_RBRACKET_END", "PERCENT", "ENUMERATION", "NOTATION", "ID", "IDREF", "IDREFS", "ENTITY", "ENTITIES", XmlErrorCodes.NMTOKEN, "NMTOKENS", "ENTITY_REF", "ENTITY_END", "INTERNAL_ENTITY_REF", "EXTERNAL_ENTITY_REF", "SKIPPED_ENTITY_REF", "PREFIXED_NAME", "UNPREFIXED_NAME", "NDATA", "COMMENT", "CONDITIONAL_START", "IGNORED_CONDITIONAL_START", "INCLUDE", "IGNORE", "MODIFIER", "PCDATA", "ELEMENT_DECL_START", "EMPTY", "ANY", "STAR", "COMMA", "QUESTION", "PLUS", "XML_DOC_DECL", "XML_TEXT_DECL", "XML_DOC_OR_TEXT_DECL"};
    static final String[] yyrule = {"$accept : document", "document : xml_decl dtd body epilog", "document : xml_decl body epilog", "xml_decl : XML_DOC_DECL", "xml_decl : XML_DOC_OR_TEXT_DECL", "xml_decl :", "xml_text_decl : XML_TEXT_DECL", "xml_text_decl : XML_DOC_OR_TEXT_DECL", "body : EMPTY_TAG", "body : OPEN_TAG content CLOSE_TAG", "body : misc body", "epilog : misc epilog", "epilog :", "misc : WHITESPACE", "misc : PI", "misc : COMMENT", "ws : WHITESPACE", "ws : ws WHITESPACE", "opt_ws :", "opt_ws : ws", "dtd : DTD_START NAME opt_ws TAG_END", "dtd : dtd_only_internal_start dtd_content RBRACKET_END", "dtd : dtd_with_external xml_text_decl dtd_content ENTITY_END", "dtd : dtd_with_external dtd_content ENTITY_END", "dtd : DTD_START_SKIPEXTERNAL NAME ws external_id opt_ws TAG_END", "dtd : misc dtd", "dtd_with_external : dtd_with_external_start TAG_END", "dtd_with_external : dtd_with_external_start LBRACKET dtd_content RBRACKET_END", "dtd_with_external_start : DTD_START NAME ws SYSTEM ws STRING opt_ws", "dtd_with_external_start : DTD_START NAME ws PUBLIC ws STRING ws STRING opt_ws", "dtd_only_internal_start : DTD_START NAME LBRACKET", "dtd_only_internal_start : DTD_START_SKIPEXTERNAL NAME LBRACKET", "dtd_only_internal_start : DTD_START_SKIPEXTERNAL NAME ws external_id LBRACKET", "external_id : SYSTEM ws STRING", "external_id : PUBLIC ws STRING ws STRING", "dtd_content :", "dtd_content : dtd_content dtd_conditional", "dtd_content : dtd_content dtd_entity", "dtd_content : dtd_content dtd_attlist", "dtd_content : dtd_content dtd_notation", "dtd_content : dtd_content misc", "dtd_content : dtd_content dtd_element", "dtd_content : dtd_content INTERNAL_ENTITY_REF dtd_content", "dtd_content : dtd_content EXTERNAL_ENTITY_REF dtd_content", "dtd_content : dtd_content EXTERNAL_ENTITY_REF xml_text_decl dtd_content", "dtd_conditional : CONDITIONAL_START dtd_include dtd_content DOUBLE_RBRACKET_END", "dtd_conditional : CONDITIONAL_START dtd_ignore ignored_dtd_content DOUBLE_RBRACKET_END", "dtd_include : INCLUDE opt_ws LBRACKET", "dtd_include : ws dtd_include", "dtd_ignore : IGNORE opt_ws LBRACKET", "dtd_ignore : ws dtd_ignore", "ignored_dtd_content :", "ignored_dtd_content : ignored_dtd_content IGNORED_CONDITIONAL_START ignored_dtd_content DOUBLE_RBRACKET_END", "dtd_entity : ENTITY_DECL_START ws NAME ws STRING opt_ws TAG_END", "dtd_entity : ENTITY_DECL_START ws NAME ws external_id opt_ws TAG_END", "dtd_entity : ENTITY_DECL_START ws NAME ws external_id ws NDATA ws NAME opt_ws TAG_END", "dtd_entity : ENTITY_DECL_START ws PERCENT NAME ws STRING opt_ws TAG_END", "dtd_entity : ENTITY_DECL_START ws PERCENT NAME ws external_id opt_ws TAG_END", "dtd_entity : ENTITY_DECL_START ws PERCENT NAME external_id ws NDATA ws NAME opt_ws TAG_END", "dtd_notation : NOTATION_START ws NAME ws external_id opt_ws TAG_END", "dtd_notation : NOTATION_START ws NAME ws PUBLIC ws STRING opt_ws TAG_END", "dtd_attlist : attlist_start att_def_list opt_ws TAG_END", "attlist_start : ATTLIST_START ws NAME", "att_def_list :", "att_def_list : att_def_list ws att_def", "att_def : PREFIXED_NAME ws att_type ws REQUIRED", "att_def : UNPREFIXED_NAME ws att_type ws REQUIRED", "att_def : PREFIXED_NAME ws att_type ws IMPLIED", "att_def : UNPREFIXED_NAME ws att_type ws IMPLIED", "att_def : PREFIXED_NAME ws att_type ws FIXED ws STRING", "att_def : UNPREFIXED_NAME ws att_type ws FIXED ws STRING", "att_def : PREFIXED_NAME ws att_type ws STRING", "att_def : UNPREFIXED_NAME ws att_type ws STRING", "att_type : CDATA", "att_type : ID", "att_type : IDREF", "att_type : IDREFS", "att_type : ENTITY", "att_type : ENTITIES", "att_type : NMTOKEN", "att_type : NMTOKENS", "att_type : LPAREN opt_ws word_list opt_ws RPAREN", "att_type : NOTATION ws LPAREN opt_ws word_list opt_ws RPAREN", "word_list : NAME", "word_list : word_list opt_ws PIPE opt_ws NAME", "dtd_element : ELEMENT_DECL_START ws NAME ws element_spec opt_ws TAG_END", "element_spec : EMPTY", "element_spec : ANY", "element_spec : element_spec_mixed", "element_spec : element_spec_children", "element_spec_mixed : LPAREN opt_ws PCDATA opt_ws RPAREN STAR", "element_spec_mixed : LPAREN opt_ws PCDATA opt_ws RPAREN", "element_spec_mixed : LPAREN opt_ws PCDATA opt_ws PIPE opt_ws word_list opt_ws RPAREN STAR", "element_spec_mixed : WHITESPACE element_spec_mixed", "element_spec_children : element_choice element_modifier", "element_spec_children : element_seq element_modifier", "element_spec_children : WHITESPACE element_spec_children", "element_cp_pipe_list : element_cp opt_ws PIPE opt_ws element_cp", "element_cp_pipe_list : element_cp opt_ws PIPE opt_ws element_cp_pipe_list", "element_cp_comma_list : element_cp", "element_cp_comma_list : element_cp opt_ws COMMA element_cp_comma_list", "element_cp : NAME element_modifier opt_ws", "element_cp : element_choice element_modifier opt_ws", "element_cp : element_seq element_modifier opt_ws", "element_cp : WHITESPACE element_cp", "element_choice : LPAREN element_cp_pipe_list opt_ws RPAREN", "element_choice : WHITESPACE element_choice", "element_seq : LPAREN element_cp_comma_list opt_ws RPAREN", "element_seq : WHITESPACE element_seq", "element_modifier : QUESTION", "element_modifier : STAR", "element_modifier : PLUS", "element_modifier :", "content :", "content : content INTERNAL_ENTITY_REF content ENTITY_END", "content : content EXTERNAL_ENTITY_REF content ENTITY_END", "content : content EXTERNAL_ENTITY_REF xml_text_decl content ENTITY_END", "content : content OPEN_TAG content CLOSE_TAG", "content : content EMPTY_TAG", "content : content PI", "content : content COMMENT", "content : content WHITESPACE", "content : content CDATA"};

    public class StartLocator implements Locator {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private StartLocator() {
        }

        @Override // org.xml.sax.Locator
        public int getColumnNumber() {
            return Piccolo.this.lexer.tokenStartColumn;
        }

        @Override // org.xml.sax.Locator
        public int getLineNumber() {
            return Piccolo.this.lexer.tokenStartLine;
        }

        @Override // org.xml.sax.Locator
        public String getPublicId() {
            return null;
        }

        @Override // org.xml.sax.Locator
        public String getSystemId() {
            return null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Piccolo() {
        this.statestk = new int[500];
        this.valstk = new String[500];
        this.documentHandler = null;
        this.dtdHandler = null;
        this.errorHandler = null;
        this.contentHandler = null;
        this.saxVersion = 0;
        this.attributeType = -1;
        this.modelBuffer = new StringBuffer(100);
        this.elementDefinition = null;
        this.pubID = null;
        this.sysID = null;
        this.dtdName = null;
        this.dtdPubID = null;
        this.dtdSysID = null;
        this.lexer = new PiccoloLexer(this);
        this.docEntity = new DocumentEntity();
        this.lexHandler = null;
        this.declHandler = null;
        this.parsingInProgress = false;
        this.fNamespaces = true;
        this.fNamespacePrefixes = false;
        this.fResolveDTDURIs = true;
        this.fExternalGeneralEntities = true;
        this.fExternalParameterEntities = true;
        this.fLexicalParameterEntities = true;
        this.oneCharBuffer = new char[1];
    }

    private void addAttributeDefinition(String str, int i10, int i11, String str2) throws SAXException, IOException {
        String str3;
        if (this.fNamespaces) {
            if (str == "xmlns" && str2 != null) {
                str2.intern();
            }
            str3 = str;
        } else {
            str3 = "";
        }
        saveAttributeDefinition("", str3, str, i10, i11, str2);
    }

    private void addPrefixedAttributeDefinition(String str, int i10, int i11, String str2) throws SAXException, IOException {
        String str3;
        String strConvert;
        if (this.fNamespaces) {
            int iIndexOf = str.indexOf(58);
            int length = str.length();
            str.getChars(0, length, this.lexer.cbuf, 0);
            PiccoloLexer piccoloLexer = this.lexer;
            String strConvert2 = piccoloLexer.stringConverter.convert(piccoloLexer.cbuf, 0, iIndexOf);
            PiccoloLexer piccoloLexer2 = this.lexer;
            int i12 = iIndexOf + 1;
            strConvert = piccoloLexer2.stringConverter.convert(piccoloLexer2.cbuf, i12, length - i12);
            str3 = strConvert2;
        } else {
            str3 = "";
            strConvert = str3;
        }
        saveAttributeDefinition(str3, strConvert, str, i10, i11, str2);
    }

    private void reset() {
        this.modelBuffer.setLength(0);
        this.dtdSysID = null;
        this.dtdPubID = null;
        this.dtdName = null;
        this.sysID = null;
        this.pubID = null;
        this.elementDefinition = null;
    }

    private String resolveSystemID(String str) {
        if (this.fResolveDTDURIs) {
            try {
                return EntityManager.resolveSystemID(this.docEntity.getSystemID(), str);
            } catch (MalformedURLException unused) {
            }
        }
        return str;
    }

    private void saveAttributeDefinition(String str, String str2, String str3, int i10, int i11, String str4) throws SAXException, IOException {
        String valueTypeString;
        if (str4 != null) {
            if (i10 == 9 || i10 == 10) {
                try {
                    str4 = this.lexer.normalizeValue(str4);
                } catch (DuplicateKeyException unused) {
                    return;
                }
            }
            str4 = this.lexer.rescanAttributeValue(str4);
        }
        String str5 = str4;
        if (this.declHandler != null) {
            if (i10 == 2) {
                this.modelBuffer.insert(0, "NOTATION (");
                this.modelBuffer.append(')');
                valueTypeString = this.modelBuffer.toString();
            } else if (i10 == 1) {
                this.modelBuffer.insert(0, '(');
                this.modelBuffer.append(')');
                valueTypeString = this.modelBuffer.toString();
            } else {
                valueTypeString = AttributeDefinition.getValueTypeString(i10);
            }
            this.declHandler.attributeDecl(this.elementDefinition.getName(), str3, valueTypeString, AttributeDefinition.getDefaultTypeString(i11), str5);
            this.modelBuffer.setLength(0);
        }
        this.elementDefinition.addAttribute(new AttributeDefinition(str, str2, str3, i10, null, i11, str5));
    }

    private void validateParseState() throws SAXException {
        if (!this.fNamespaces && !this.fNamespacePrefixes) {
            throw new FatalParsingException("The 'namespaces' and 'namespace-prefixes' features must not both be false");
        }
    }

    private int yylex() throws SAXException, IOException {
        try {
            int iYylex = this.lexer.yylex();
            PiccoloLexer piccoloLexer = this.lexer;
            this.yylval = piccoloLexer.stringValue;
            piccoloLexer.stringValue = null;
            return iYylex;
        } catch (IOException e) {
            while (true) {
                PiccoloLexer piccoloLexer2 = this.lexer;
                if (piccoloLexer2.currentEntity != null || piccoloLexer2.entityStack.size() <= 0) {
                    break;
                }
                PiccoloLexer piccoloLexer3 = this.lexer;
                piccoloLexer3.currentEntity = (Entity) piccoloLexer3.entityStack.pop();
                try {
                    if (this.lexer.yymoreStreams()) {
                        this.lexer.yypopStream();
                    }
                } catch (IOException unused) {
                }
            }
            throw e;
        } catch (SAXException e2) {
            while (true) {
                PiccoloLexer piccoloLexer4 = this.lexer;
                if (piccoloLexer4.currentEntity != null || piccoloLexer4.entityStack.size() <= 0) {
                    break;
                }
                PiccoloLexer piccoloLexer5 = this.lexer;
                piccoloLexer5.currentEntity = (Entity) piccoloLexer5.entityStack.pop();
                try {
                    if (this.lexer.yymoreStreams()) {
                        this.lexer.yypopStream();
                    }
                } catch (IOException unused2) {
                }
            }
            throw e2;
        }
    }

    public void debug(String str) {
        if (this.yydebug) {
            System.out.println(str);
        }
    }

    public void dump_stacks(int i10) {
        PrintStream printStream = System.out;
        StringBuffer stringBuffer = new StringBuffer("=index==state====value=     s:");
        stringBuffer.append(this.stateptr);
        stringBuffer.append("  v:");
        stringBuffer.append(this.valptr);
        printStream.println(stringBuffer.toString());
        for (int i11 = 0; i11 < i10; i11++) {
            PrintStream printStream2 = System.out;
            StringBuffer stringBuffer2 = new StringBuffer(" ");
            stringBuffer2.append(i11);
            stringBuffer2.append("    ");
            stringBuffer2.append(this.statestk[i11]);
            stringBuffer2.append("      ");
            stringBuffer2.append(this.valstk[i11]);
            printStream2.println(stringBuffer2.toString());
        }
        System.out.println("======================");
    }

    @Override // org.xml.sax.Locator
    public int getColumnNumber() {
        return this.lexer.getColumnNumber();
    }

    @Override // org.xml.sax.XMLReader
    public ContentHandler getContentHandler() {
        return this.contentHandler;
    }

    @Override // org.xml.sax.XMLReader
    public DTDHandler getDTDHandler() {
        return this.dtdHandler;
    }

    public String getEncoding() {
        return this.lexer.getEncoding();
    }

    @Override // org.xml.sax.XMLReader
    public EntityResolver getEntityResolver() {
        return this.lexer.entityManager.getResolver();
    }

    @Override // org.xml.sax.XMLReader
    public ErrorHandler getErrorHandler() {
        return this.errorHandler;
    }

    @Override // org.xml.sax.XMLReader
    public boolean getFeature(String str) throws SAXNotRecognizedException, SAXNotSupportedException {
        if (str.equals("http://xml.org/sax/features/namespaces")) {
            return this.fNamespaces;
        }
        if (str.equals("http://xml.org/sax/features/namespace-prefixes")) {
            return this.fNamespacePrefixes;
        }
        if (!str.equals("http://xml.org/sax/features/external-general-entities") && !str.equals("http://xml.org/sax/features/external-parameter-entities")) {
            if (str.equals("http://xml.org/sax/features/lexical-handler/parameter-entities")) {
                return this.fLexicalParameterEntities;
            }
            if (str.equals("http://xml.org/sax/features/string-interning")) {
                return true;
            }
            if (str.equals("http://xml.org/sax/features/is-standalone")) {
                return this.docEntity.isStandalone();
            }
            if (str.equals("http://xml.org/sax/features/resolve-dtd-uris")) {
                return this.fResolveDTDURIs;
            }
            if (str.equals("http://xml.org/sax/features/use-attributes2") || str.equals("http://xml.org/sax/features/validation") || str.equals("http://xml.org/sax/features/use-locator2") || str.equals("http://xml.org/sax/features/use-entity2") || str.equals("http://xml.org/sax/features/use-locator2")) {
                return false;
            }
            throw new SAXNotRecognizedException(str);
        }
        return this.fExternalGeneralEntities;
    }

    @Override // org.xml.sax.Locator
    public int getLineNumber() {
        return this.lexer.getLineNumber();
    }

    @Override // org.xml.sax.XMLReader
    public Object getProperty(String str) throws SAXNotRecognizedException, SAXNotSupportedException {
        if (str.equals("http://xml.org/sax/properties/declaration-handler")) {
            return this.declHandler;
        }
        if (str.equals("http://xml.org/sax/properties/lexical-handler")) {
            return this.lexHandler;
        }
        throw new SAXNotRecognizedException(str);
    }

    @Override // org.xml.sax.Locator
    public String getPublicId() {
        return this.lexer.getPublicID();
    }

    public Locator getStartLocator() {
        if (this.startLocator == null) {
            this.startLocator = new StartLocator();
        }
        return this.startLocator;
    }

    @Override // org.xml.sax.Locator
    public String getSystemId() {
        return this.lexer.getSystemID();
    }

    public String getVersion() {
        return this.lexer.getVersion();
    }

    public final boolean init_stacks() {
        this.stateptr = -1;
        val_init();
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.xml.sax.Parser, org.xml.sax.XMLReader
    public void parse(InputSource inputSource) throws SAXException, IOException {
        try {
            try {
                try {
                    reset();
                    validateParseState();
                    try {
                        this.docEntity.reset(inputSource);
                        this.lexer.reset(this.docEntity);
                        reportStartDocument();
                        yyparse();
                    } catch (Throwable th2) {
                        reportStartDocument();
                        throw th2;
                    }
                } catch (IllegalCharException e) {
                    reportFatalError(e.getMessage(), e);
                }
            } catch (FileFormatException e2) {
                reportFatalError(e2.getMessage(), e2);
            } catch (FatalParsingException e4) {
                reportFatalError(e4.getMessage(), e4.getException());
            }
        } finally {
            reportEndDocument();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void reportCdata() throws SAXException {
        PiccoloLexer piccoloLexer = this.lexer;
        reportCdata(piccoloLexer.cdataBuffer, piccoloLexer.cdataStart, piccoloLexer.cdataLength);
    }

    public void reportComment(char[] cArr, int i10, int i11) throws SAXException {
        LexicalHandler lexicalHandler = this.lexHandler;
        if (lexicalHandler != null) {
            lexicalHandler.comment(cArr, i10, i11);
        }
    }

    public void reportEndCdata() throws SAXException {
        LexicalHandler lexicalHandler = this.lexHandler;
        if (lexicalHandler != null) {
            lexicalHandler.endCDATA();
        }
    }

    public void reportEndDTD() throws SAXException {
        LexicalHandler lexicalHandler = this.lexHandler;
        if (lexicalHandler != null) {
            lexicalHandler.endDTD();
        }
    }

    public void reportEndDocument() throws SAXException {
        this.parsingInProgress = false;
        int i10 = this.saxVersion;
        if (i10 == 1) {
            this.documentHandler.endDocument();
        } else {
            if (i10 != 2) {
                return;
            }
            this.contentHandler.endDocument();
        }
    }

    public void reportEndEntity(String str) throws SAXException {
        if (this.lexHandler != null) {
            if (this.fLexicalParameterEntities || str.charAt(0) != '%') {
                this.lexHandler.endEntity(str);
            }
        }
    }

    public void reportEndPrefixMapping(String str) throws SAXException {
        if (this.saxVersion == 2) {
            this.contentHandler.endPrefixMapping(str);
        }
    }

    public void reportEndTag(String str, String str2, String str3) throws SAXException {
        int i10 = this.saxVersion;
        if (i10 == 1) {
            this.documentHandler.endElement(str3);
        } else {
            if (i10 != 2) {
                return;
            }
            this.contentHandler.endElement(str, str2, str3);
        }
    }

    public void reportError(String str) throws SAXException {
        ErrorHandler errorHandler = this.errorHandler;
        if (errorHandler != null) {
            errorHandler.error(new SAXParseException(str, getPublicId(), getSystemId(), getLineNumber(), getColumnNumber()));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void reportFatalError(String str) throws SAXException {
        reportFatalError(str, null);
    }

    public void reportNotationDecl(String str, String str2, String str3) throws SAXException {
        DTDHandler dTDHandler = this.dtdHandler;
        if (dTDHandler != null) {
            dTDHandler.notationDecl(str, str2, resolveSystemID(str3));
        }
    }

    public void reportPI(String str, String str2) throws SAXException {
        int i10 = this.saxVersion;
        if (i10 == 1) {
            this.documentHandler.processingInstruction(str, str2);
        } else {
            if (i10 != 2) {
                return;
            }
            this.contentHandler.processingInstruction(str, str2);
        }
    }

    public void reportSkippedEntity(String str) throws SAXException {
        if (this.saxVersion == 2) {
            this.contentHandler.skippedEntity(str);
        }
    }

    public void reportStartCdata() throws SAXException {
        LexicalHandler lexicalHandler = this.lexHandler;
        if (lexicalHandler != null) {
            lexicalHandler.startCDATA();
        }
    }

    public void reportStartDTD(String str, String str2, String str3) throws SAXException {
        LexicalHandler lexicalHandler = this.lexHandler;
        if (lexicalHandler != null) {
            lexicalHandler.startDTD(str, str2, str3);
        }
    }

    public void reportStartDocument() throws SAXException {
        this.parsingInProgress = true;
        int i10 = this.saxVersion;
        if (i10 == 1) {
            this.documentHandler.startDocument();
        } else {
            if (i10 != 2) {
                return;
            }
            this.contentHandler.startDocument();
        }
    }

    public void reportStartEntity(String str) throws SAXException {
        if (this.lexHandler != null) {
            if (this.fLexicalParameterEntities || str.charAt(0) != '%') {
                this.lexHandler.startEntity(str);
            }
        }
    }

    public void reportStartPrefixMapping(String str, String str2) throws SAXException {
        if (this.saxVersion == 2) {
            this.contentHandler.startPrefixMapping(str, str2);
        }
    }

    public void reportStartTag(String str, String str2, String str3) throws SAXException {
        int i10 = this.saxVersion;
        if (i10 == 1) {
            this.documentHandler.startElement(str3, this.lexer.attribs);
        } else {
            if (i10 != 2) {
                return;
            }
            this.contentHandler.startElement(str, str2, str3, this.lexer.attribs);
        }
    }

    public void reportUnparsedEntityDecl(String str, String str2, String str3, String str4) throws SAXException {
        DTDHandler dTDHandler = this.dtdHandler;
        if (dTDHandler != null) {
            dTDHandler.unparsedEntityDecl(str, str2, resolveSystemID(str3), str4);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void reportWhitespace() throws SAXException {
        PiccoloLexer piccoloLexer = this.lexer;
        reportWhitespace(piccoloLexer.cdataBuffer, piccoloLexer.cdataStart, piccoloLexer.cdataLength);
    }

    @Override // org.xml.sax.XMLReader
    public void setContentHandler(ContentHandler contentHandler) {
        this.contentHandler = contentHandler;
        if (contentHandler == null) {
            this.saxVersion = 0;
            return;
        }
        if (this.saxVersion == 1) {
            this.fNamespaces = true;
            this.lexer.enableNamespaces(true);
            this.fNamespacePrefixes = false;
        }
        this.saxVersion = 2;
        this.contentHandler.setDocumentLocator(this);
    }

    @Override // org.xml.sax.Parser, org.xml.sax.XMLReader
    public void setDTDHandler(DTDHandler dTDHandler) {
        this.dtdHandler = dTDHandler;
    }

    public void setDebug(boolean z4) {
        this.yydebug = z4;
    }

    @Override // org.xml.sax.Parser
    public void setDocumentHandler(DocumentHandler documentHandler) {
        this.documentHandler = documentHandler;
        if (documentHandler == null) {
            this.saxVersion = 0;
            return;
        }
        this.saxVersion = 1;
        this.fNamespaces = false;
        this.lexer.enableNamespaces(false);
        this.fNamespacePrefixes = true;
        this.documentHandler.setDocumentLocator(this);
    }

    @Override // org.xml.sax.Parser, org.xml.sax.XMLReader
    public void setEntityResolver(EntityResolver entityResolver) {
        this.lexer.entityManager.setResolver(entityResolver);
    }

    @Override // org.xml.sax.Parser, org.xml.sax.XMLReader
    public void setErrorHandler(ErrorHandler errorHandler) {
        this.errorHandler = errorHandler;
    }

    @Override // org.xml.sax.XMLReader
    public void setFeature(String str, boolean z4) throws SAXNotRecognizedException, SAXNotSupportedException {
        if (str.equals("http://xml.org/sax/features/namespaces")) {
            if (this.parsingInProgress) {
                throw new SAXNotSupportedException("Can't change namespace settings while parsing");
            }
            this.fNamespaces = z4;
            this.lexer.enableNamespaces(z4);
            return;
        }
        if (str.equals("http://xml.org/sax/features/namespace-prefixes")) {
            if (this.parsingInProgress) {
                throw new SAXNotSupportedException("Can't change namespace settings while parsing");
            }
            this.fNamespacePrefixes = z4;
            return;
        }
        if (str.equals("http://xml.org/sax/features/external-general-entities")) {
            this.fExternalGeneralEntities = z4;
            return;
        }
        if (str.equals("http://xml.org/sax/features/external-parameter-entities")) {
            this.fExternalParameterEntities = z4;
            return;
        }
        if (str.equals("http://xml.org/sax/features/lexical-handler/parameter-entities")) {
            this.fLexicalParameterEntities = z4;
            return;
        }
        if (str.equals("http://xml.org/sax/features/resolve-dtd-uris")) {
            this.fResolveDTDURIs = z4;
            return;
        }
        if (str.equals("http://xml.org/sax/features/validation")) {
            if (z4) {
                throw new SAXNotSupportedException("validation is not supported");
            }
            return;
        }
        if (str.equals("http://xml.org/sax/features/string-interning")) {
            if (!z4) {
                throw new SAXNotSupportedException("strings are always internalized");
            }
        } else {
            if (!str.equals("http://xml.org/sax/features/use-attributes2") && !str.equals("http://xml.org/sax/features/validation") && !str.equals("http://xml.org/sax/features/use-locator2") && !str.equals("http://xml.org/sax/features/use-entity2") && !str.equals("http://xml.org/sax/features/use-locator2")) {
                throw new SAXNotRecognizedException(str);
            }
            if (z4) {
                throw new SAXNotSupportedException(str);
            }
        }
    }

    @Override // org.xml.sax.Parser
    public void setLocale(Locale locale) throws SAXException {
        if (!a.f20309r.equals(locale.getLanguage())) {
            throw new SAXException("Only English (EN) locales are supported");
        }
    }

    @Override // org.xml.sax.XMLReader
    public void setProperty(String str, Object obj) throws SAXNotRecognizedException, SAXNotSupportedException {
        if (str.equals("http://xml.org/sax/properties/declaration-handler")) {
            try {
                this.declHandler = (DeclHandler) obj;
            } catch (ClassCastException unused) {
                throw new SAXNotSupportedException("property value is not a DeclHandler");
            }
        } else {
            if (!str.equals("http://xml.org/sax/properties/lexical-handler")) {
                throw new SAXNotRecognizedException(str);
            }
            try {
                this.lexHandler = (LexicalHandler) obj;
            } catch (ClassCastException unused2) {
                throw new SAXNotSupportedException("property value is not a LexicalHandler");
            }
        }
    }

    public final void state_drop(int i10) {
        this.stateptr -= i10;
    }

    public final int state_peek(int i10) {
        return this.statestk[this.stateptr - i10];
    }

    public final int state_pop() {
        int[] iArr = this.statestk;
        int i10 = this.stateptr;
        this.stateptr = i10 - 1;
        return iArr[i10];
    }

    public final void state_push(int i10) {
        try {
            int i11 = this.stateptr + 1;
            this.stateptr = i11;
            this.statestk[i11] = i10;
        } catch (ArrayIndexOutOfBoundsException unused) {
            int[] iArr = this.statestk;
            int length = iArr.length;
            int[] iArr2 = new int[length * 2];
            System.arraycopy(iArr, 0, iArr2, 0, length);
            this.statestk = iArr2;
            iArr2[this.stateptr] = i10;
        }
    }

    public final void val_drop(int i10) {
        this.valptr -= i10;
    }

    public final void val_init() {
        this.yyval = new String();
        this.yylval = new String();
        this.valptr = -1;
    }

    public final String val_peek(int i10) {
        return this.valstk[this.valptr - i10];
    }

    public final String val_pop() {
        String[] strArr = this.valstk;
        int i10 = this.valptr;
        this.valptr = i10 - 1;
        return strArr[i10];
    }

    public final void val_push(String str) {
        try {
            int i10 = this.valptr + 1;
            this.valptr = i10;
            this.valstk[i10] = str;
        } catch (ArrayIndexOutOfBoundsException unused) {
            String[] strArr = this.valstk;
            int length = strArr.length;
            String[] strArr2 = new String[length * 2];
            System.arraycopy(strArr, 0, strArr2, 0, length);
            this.valstk = strArr2;
            strArr2[this.valptr] = str;
        }
    }

    public void yyerror(String str) throws SAXException {
        if (this.yychar <= 0) {
            StringBuffer stringBuffer = new StringBuffer("Unexpected end of file after ");
            stringBuffer.append(this.yylval);
            throw new FatalParsingException(stringBuffer.toString());
        }
        StringBuffer stringBuffer2 = new StringBuffer("Unexpected element: ");
        stringBuffer2.append(yyname[this.yychar]);
        throw new FatalParsingException(stringBuffer2.toString());
    }

    public void yylexdebug(int i10, int i11) {
        if (i11 < 0) {
            i11 = 0;
        }
        String str = i11 <= 317 ? yyname[i11] : null;
        if (str == null) {
            str = "illegal-symbol";
        }
        StringBuffer stringBuffer = new StringBuffer("state ");
        stringBuffer.append(i10);
        stringBuffer.append(", reading ");
        stringBuffer.append(i11);
        stringBuffer.append(" (");
        stringBuffer.append(str);
        stringBuffer.append(")");
        debug(stringBuffer.toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01b8, code lost:
    
        r23.yyval = val_peek(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01c2, code lost:
    
        if (r23.declHandler == null) goto L232;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01c4, code lost:
    
        r3 = new java.lang.StringBuffer();
        r3.append(val_peek(2));
        r3.append(val_peek(1));
        r23.yyval = r3.toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01e1, code lost:
    
        if (r23.declHandler == null) goto L232;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x01e3, code lost:
    
        r3 = new java.lang.StringBuffer();
        r3.append(val_peek(2));
        r3.append(val_peek(1));
        r23.yyval = r3.toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0200, code lost:
    
        if (r23.declHandler == null) goto L232;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0202, code lost:
    
        r3 = new java.lang.StringBuffer();
        r3.append(val_peek(2));
        r3.append(val_peek(1));
        r23.yyval = r3.toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x021f, code lost:
    
        if (r23.declHandler == null) goto L232;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0221, code lost:
    
        r0 = new java.lang.StringBuffer();
        r0.append(val_peek(3));
        r0.append(com.xiaomi.onetrack.util.ab.b);
        r0.append(val_peek(0));
        r23.yyval = r0.toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0243, code lost:
    
        if (r23.declHandler == null) goto L232;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0245, code lost:
    
        r23.yyval = val_peek(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x024f, code lost:
    
        if (r23.declHandler == null) goto L232;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0251, code lost:
    
        r0 = new java.lang.StringBuffer();
        r0.append(val_peek(4));
        r0.append("|");
        r0.append(val_peek(0));
        r23.yyval = r0.toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0271, code lost:
    
        if (r23.declHandler == null) goto L232;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0273, code lost:
    
        r0 = new java.lang.StringBuffer();
        r0.append(val_peek(4));
        r0.append("|");
        r0.append(val_peek(0));
        r23.yyval = r0.toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0293, code lost:
    
        if (r23.declHandler == null) goto L232;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0295, code lost:
    
        r23.yyval = val_peek(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x029f, code lost:
    
        if (r23.declHandler == null) goto L232;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x02a1, code lost:
    
        r3 = new java.lang.StringBuffer();
        r3.append(val_peek(1));
        r3.append(val_peek(0));
        r23.yyval = r3.toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x02be, code lost:
    
        if (r23.declHandler == null) goto L232;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x02c0, code lost:
    
        r3 = new java.lang.StringBuffer();
        r3.append(val_peek(1));
        r3.append(val_peek(0));
        r23.yyval = r3.toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x02dd, code lost:
    
        if (r23.declHandler == null) goto L232;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x02df, code lost:
    
        r23.yyval = val_peek(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x02e9, code lost:
    
        if (r23.declHandler == null) goto L232;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x02eb, code lost:
    
        r0 = new java.lang.StringBuffer("(#PCDATA|");
        r0.append(r23.modelBuffer.toString());
        r0.append(")*");
        r23.yyval = r0.toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x030a, code lost:
    
        if (r23.declHandler == null) goto L232;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x030c, code lost:
    
        r23.yyval = "(#PCDATA)";
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0314, code lost:
    
        if (r23.declHandler == null) goto L232;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x0316, code lost:
    
        r23.yyval = "(#PCDATA)*";
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x031e, code lost:
    
        if (r23.declHandler == null) goto L232;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x0320, code lost:
    
        r23.yyval = val_peek(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x032a, code lost:
    
        if (r23.declHandler == null) goto L232;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x032c, code lost:
    
        r23.yyval = val_peek(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0336, code lost:
    
        if (r23.declHandler == null) goto L232;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0338, code lost:
    
        r23.yyval = "ANY";
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0340, code lost:
    
        if (r23.declHandler == null) goto L232;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0342, code lost:
    
        r23.yyval = "EMPTY";
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x0348, code lost:
    
        r0 = r23.declHandler;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x034a, code lost:
    
        if (r0 == null) goto L232;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x034c, code lost:
    
        r0.elementDecl(val_peek(4), val_peek(2));
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x035b, code lost:
    
        if (r23.declHandler == null) goto L232;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x035d, code lost:
    
        r23.modelBuffer.append('|');
        r23.modelBuffer.append(val_peek(0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x0371, code lost:
    
        if (r23.declHandler == null) goto L232;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x0373, code lost:
    
        r23.modelBuffer.append(val_peek(0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x037e, code lost:
    
        r23.attributeType = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x0382, code lost:
    
        r23.attributeType = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x0386, code lost:
    
        r23.attributeType = 10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x038c, code lost:
    
        r23.attributeType = 9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x0392, code lost:
    
        r23.attributeType = 8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x0396, code lost:
    
        r23.attributeType = 7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x039a, code lost:
    
        r23.attributeType = 6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x039e, code lost:
    
        r23.attributeType = 5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x03a2, code lost:
    
        r23.attributeType = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x03a6, code lost:
    
        r23.attributeType = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x03aa, code lost:
    
        r23.lexer.yybegin(23);
        addAttributeDefinition(val_peek(4), r23.attributeType, 0, val_peek(0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x03be, code lost:
    
        r23.lexer.yybegin(23);
        addPrefixedAttributeDefinition(val_peek(4), r23.attributeType, 0, val_peek(0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x03d2, code lost:
    
        r23.lexer.yybegin(23);
        addAttributeDefinition(val_peek(6), r23.attributeType, 3, val_peek(0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x03e6, code lost:
    
        r23.lexer.yybegin(23);
        addPrefixedAttributeDefinition(val_peek(6), r23.attributeType, 3, val_peek(0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x03fa, code lost:
    
        r23.lexer.yybegin(23);
        addAttributeDefinition(val_peek(4), r23.attributeType, 1, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x040a, code lost:
    
        r23.lexer.yybegin(23);
        addPrefixedAttributeDefinition(val_peek(4), r23.attributeType, 1, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x041a, code lost:
    
        r23.lexer.yybegin(23);
        addAttributeDefinition(val_peek(4), r23.attributeType, 2, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x042a, code lost:
    
        r23.lexer.yybegin(23);
        addPrefixedAttributeDefinition(val_peek(4), r23.attributeType, 2, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x043a, code lost:
    
        r0 = r23.lexer.getElement(val_peek(0));
        r23.elementDefinition = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x0446, code lost:
    
        if (r0 != null) goto L232;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x0448, code lost:
    
        r23.elementDefinition = new org.apache.xmlbeans.impl.piccolo.xml.ElementDefinition(val_peek(0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x0455, code lost:
    
        r23.lexer.defineElement(r23.elementDefinition.getName(), r23.elementDefinition);
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x0464, code lost:
    
        reportNotationDecl(val_peek(6), r23.lexer.normalizeValue(val_peek(2)), null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x0477, code lost:
    
        reportNotationDecl(val_peek(4), r23.pubID, r23.sysID);
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x0484, code lost:
    
        r0 = r23.lexer;
        r0.entityManager.putUnparsed(r0.currentEntity, val_peek(7), r23.pubID, r23.sysID, val_peek(2), 1);
        reportUnparsedEntityDecl(val_peek(7), r23.pubID, r23.sysID, val_peek(2));
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x04b4, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x04b5, code lost:
    
        r3 = new java.lang.StringBuffer("Invalid system identifier: ");
        r3.append(r23.sysID);
        r3.append("; ");
        r3.append(r0.getMessage());
        reportFatalError(r3.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x04d2, code lost:
    
        r0 = r23.lexer;
        r0.entityManager.putExternal(r0.currentEntity, val_peek(4), r23.pubID, r23.sysID, 1);
        r0 = r23.declHandler;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x04ef, code lost:
    
        if (r0 == null) goto L232;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x04f1, code lost:
    
        r3 = new java.lang.StringBuffer();
        r3.append("%");
        r3.append(val_peek(4));
        r0.externalEntityDecl(r3.toString(), r23.pubID, resolveSystemID(r23.sysID));
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x0511, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x0512, code lost:
    
        r3 = new java.lang.StringBuffer("Invalid system identifier: ");
        r3.append(r23.sysID);
        r3.append("; ");
        r3.append(r0.getMessage());
        reportFatalError(r3.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x052f, code lost:
    
        r23.lexer.entityManager.putInternal(val_peek(4), val_peek(2), 1);
        r0 = r23.declHandler;
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x0540, code lost:
    
        if (r0 == null) goto L232;
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x0542, code lost:
    
        r3 = new java.lang.StringBuffer("%");
        r3.append(val_peek(4));
        r0.internalEntityDecl(r3.toString(), val_peek(2));
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x055b, code lost:
    
        r0 = r23.lexer;
        r0.entityManager.putUnparsed(r0.currentEntity, val_peek(8), r23.pubID, r23.sysID, val_peek(2), 0);
        reportUnparsedEntityDecl(val_peek(8), r23.pubID, r23.sysID, val_peek(2));
     */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x058b, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x058c, code lost:
    
        r3 = new java.lang.StringBuffer("Invalid system identifier: ");
        r3.append(r23.sysID);
        r3.append("; ");
        r3.append(r0.getMessage());
        reportFatalError(r3.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x05a9, code lost:
    
        r0 = r23.lexer;
        r0.entityManager.putExternal(r0.currentEntity, val_peek(4), r23.pubID, r23.sysID, 0);
        r0 = r23.declHandler;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x05c6, code lost:
    
        if (r0 == null) goto L232;
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x05c8, code lost:
    
        r0.externalEntityDecl(val_peek(4), r23.pubID, resolveSystemID(r23.sysID));
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x05d9, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x05da, code lost:
    
        r3 = new java.lang.StringBuffer("Invalid system identifier: ");
        r3.append(r23.sysID);
        r3.append("; ");
        r3.append(r0.getMessage());
        reportFatalError(r3.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x05f7, code lost:
    
        r23.lexer.entityManager.putInternal(val_peek(4), val_peek(2), 0);
        r0 = r23.declHandler;
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x0608, code lost:
    
        if (r0 == null) goto L232;
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x060a, code lost:
    
        r0.internalEntityDecl(val_peek(4), val_peek(2));
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x0617, code lost:
    
        r23.pubID = r23.lexer.normalizeValue(val_peek(2));
        r23.sysID = r23.lexer.normalizeValue(val_peek(0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:215:0x0631, code lost:
    
        r23.pubID = null;
        r23.sysID = r23.lexer.normalizeValue(val_peek(0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:216:0x0641, code lost:
    
        r0 = val_peek(3);
        r23.dtdName = r0;
        reportStartDTD(r0, r23.pubID, r23.sysID);
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x0650, code lost:
    
        r0 = val_peek(1);
        r23.dtdName = r0;
        reportStartDTD(r0, null, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x065b, code lost:
    
        r0 = val_peek(1);
        r23.dtdName = r0;
        reportStartDTD(r0, null, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:219:0x0666, code lost:
    
        r23.dtdName = val_peek(7);
        r23.dtdPubID = r23.lexer.normalizeValue(val_peek(3));
        r0 = r23.lexer.normalizeValue(val_peek(1));
        r23.dtdSysID = r0;
        reportStartDTD(r23.dtdName, r23.dtdPubID, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:220:0x068d, code lost:
    
        r23.dtdName = r23.lexer.normalizeValue(val_peek(5));
        r23.dtdPubID = null;
        r0 = r23.lexer.normalizeValue(val_peek(1));
        r23.dtdSysID = r0;
        reportStartDTD(r23.dtdName, r23.dtdPubID, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x06b0, code lost:
    
        r23.lexer.pushEntity("[dtd]", r23.dtdPubID, r23.dtdSysID, false, true);
        r23.lexer.yybegin(21);
     */
    /* JADX WARN: Code restructure failed: missing block: B:222:0x06c4, code lost:
    
        r23.lexer.pushEntity("[dtd]", r23.dtdPubID, r23.dtdSysID, false, true);
        r23.lexer.yybegin(21);
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x06d7, code lost:
    
        r23.dtdName = val_peek(4);
        r23.lexer.yybegin(0);
        reportStartDTD(r23.dtdName, r23.pubID, r23.sysID);
        reportEndDTD();
     */
    /* JADX WARN: Code restructure failed: missing block: B:224:0x06ef, code lost:
    
        r23.lexer.yybegin(0);
        reportEndDTD();
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x06f8, code lost:
    
        r23.lexer.yybegin(0);
        reportEndDTD();
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x0701, code lost:
    
        r23.lexer.yybegin(0);
        reportEndDTD();
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x070a, code lost:
    
        r23.dtdName = val_peek(2);
        r23.lexer.yybegin(0);
        reportStartDTD(r23.dtdName, null, null);
        reportEndDTD();
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x071e, code lost:
    
        reportWhitespace();
     */
    /* JADX WARN: Code restructure failed: missing block: B:229:0x0722, code lost:
    
        r23.lexer.yybegin(28);
     */
    /* JADX WARN: Code restructure failed: missing block: B:230:0x072a, code lost:
    
        r23.lexer.yybegin(21);
     */
    /* JADX WARN: Code restructure failed: missing block: B:231:0x0730, code lost:
    
        r23.lexer.yybegin(21);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00d8, code lost:
    
        if (r4 != false) goto L262;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00dc, code lost:
    
        r4 = org.apache.xmlbeans.impl.piccolo.xml.Piccolo.yylen[r23.yyn];
        r23.yym = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00e4, code lost:
    
        if (r4 <= 0) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00e6, code lost:
    
        r23.yyval = val_peek(r4 - 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00ee, code lost:
    
        r4 = r23.yyn;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00f4, code lost:
    
        if (r4 == 46) goto L231;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00f8, code lost:
    
        if (r4 == 47) goto L230;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00fc, code lost:
    
        if (r4 == 49) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0100, code lost:
    
        if (r4 == 121) goto L228;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0105, code lost:
    
        switch(r4) {
            case 20: goto L227;
            case 21: goto L226;
            case 22: goto L225;
            case 23: goto L224;
            case 24: goto L223;
            default: goto L63;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x010a, code lost:
    
        switch(r4) {
            case 26: goto L222;
            case 27: goto L221;
            case 28: goto L220;
            case 29: goto L219;
            case 30: goto L218;
            case 31: goto L217;
            case 32: goto L216;
            case 33: goto L215;
            case 34: goto L214;
            default: goto L65;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0116, code lost:
    
        switch(r4) {
            case 53: goto L211;
            case 54: goto L253;
            case 55: goto L255;
            case 56: goto L198;
            case 57: goto L259;
            case 58: goto L257;
            case 59: goto L187;
            case 60: goto L186;
            case 61: goto L185;
            case 62: goto L182;
            default: goto L67;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0121, code lost:
    
        switch(r4) {
            case 65: goto L181;
            case 66: goto L180;
            case 67: goto L179;
            case 68: goto L178;
            case 69: goto L177;
            case 70: goto L176;
            case 71: goto L175;
            case 72: goto L174;
            case 73: goto L173;
            case 74: goto L172;
            case 75: goto L171;
            case 76: goto L170;
            case 77: goto L169;
            case 78: goto L168;
            case 79: goto L167;
            case 80: goto L166;
            case 81: goto L165;
            case 82: goto L164;
            case 83: goto L161;
            case 84: goto L158;
            case 85: goto L155;
            case 86: goto L152;
            case 87: goto L149;
            case 88: goto L146;
            case 89: goto L143;
            case 90: goto L140;
            case 91: goto L137;
            case 92: goto L134;
            case 93: goto L131;
            case 94: goto L128;
            case 95: goto L125;
            case 96: goto L122;
            case 97: goto L119;
            case 98: goto L116;
            case 99: goto L113;
            case 100: goto L110;
            case 101: goto L107;
            case 102: goto L104;
            case 103: goto L101;
            case 104: goto L98;
            case 105: goto L95;
            case 106: goto L92;
            case 107: goto L89;
            case 108: goto L86;
            case 109: goto L83;
            case 110: goto L80;
            case 111: goto L77;
            case 112: goto L74;
            default: goto L69;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0124, code lost:
    
        switch(r4) {
            case 114: goto L73;
            case 115: goto L72;
            case 116: goto L71;
            default: goto L232;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0129, code lost:
    
        r23.lexer.setTokenize(false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0130, code lost:
    
        r23.lexer.setTokenize(false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0137, code lost:
    
        r23.lexer.setTokenize(false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0140, code lost:
    
        if (r23.declHandler == null) goto L232;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0142, code lost:
    
        r23.yyval = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x014a, code lost:
    
        if (r23.declHandler == null) goto L232;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x014c, code lost:
    
        r23.yyval = "+";
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0154, code lost:
    
        if (r23.declHandler == null) goto L232;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0156, code lost:
    
        r23.yyval = com.xiaomi.camera.cloudfilter.entity.CloudFilterItem.FILTER_TYPE_ALL;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x015e, code lost:
    
        if (r23.declHandler == null) goto L232;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0160, code lost:
    
        r23.yyval = "?";
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0168, code lost:
    
        if (r23.declHandler == null) goto L232;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x016a, code lost:
    
        r23.yyval = val_peek(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0174, code lost:
    
        if (r23.declHandler == null) goto L232;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0176, code lost:
    
        r0 = new java.lang.StringBuffer("(");
        r0.append(val_peek(2));
        r0.append(")");
        r23.yyval = r0.toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x018f, code lost:
    
        if (r23.declHandler == null) goto L232;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0191, code lost:
    
        r23.yyval = val_peek(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x019b, code lost:
    
        if (r23.declHandler == null) goto L232;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x019d, code lost:
    
        r0 = new java.lang.StringBuffer("(");
        r0.append(val_peek(2));
        r0.append(")");
        r23.yyval = r0.toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01b6, code lost:
    
        if (r23.declHandler == null) goto L232;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x078d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int yyparse() throws SAXException, IOException {
        init_stacks();
        this.yynerrs = 0;
        this.yyerrflag = 0;
        int i10 = -1;
        this.yychar = -1;
        this.yystate = 0;
        state_push(0);
        while (true) {
            this.yyn = yydefred[this.yystate];
            boolean z4 = true;
            while (true) {
                if (this.yyn == 0) {
                    if (this.yychar < 0) {
                        this.yychar = yylex();
                    }
                    short[] sArr = yysindex;
                    int i11 = this.yystate;
                    short s9 = sArr[i11];
                    this.yyn = s9;
                    if (s9 != 0) {
                        int i12 = this.yychar;
                        int i13 = s9 + i12;
                        this.yyn = i13;
                        if (i13 < 0 || i13 > 508 || yycheck[i13] != i12) {
                            short s10 = yyrindex[i11];
                            this.yyn = s10;
                            if (s10 != 0) {
                                int i14 = this.yychar;
                                int i15 = s10 + i14;
                                this.yyn = i15;
                                if (i15 >= 0 && i15 <= 508 && yycheck[i15] == i14) {
                                    this.yyn = yytable[i15];
                                    z4 = true;
                                }
                            }
                            if (this.yyerrflag == 0) {
                                yyerror("syntax error");
                                this.yynerrs++;
                            }
                            if (this.yyerrflag < 3) {
                                this.yyerrflag = 3;
                                while (true) {
                                    short s11 = yysindex[state_peek(0)];
                                    this.yyn = s11;
                                    if (s11 != 0) {
                                        int i16 = s11 + 256;
                                        this.yyn = i16;
                                        if (i16 >= 0 && i16 <= 508 && yycheck[i16] == 256) {
                                            short s12 = yytable[i16];
                                            this.yystate = s12;
                                            state_push(s12);
                                            val_push(this.yylval);
                                            z4 = false;
                                        }
                                    }
                                    state_pop();
                                    val_pop();
                                }
                            } else {
                                if (this.yychar == 0) {
                                    return 1;
                                }
                                this.yychar = i10;
                            }
                            this.yyn = yydefred[this.yystate];
                        } else {
                            short s13 = yytable[i13];
                            this.yystate = s13;
                            state_push(s13);
                            val_push(this.yylval);
                            this.yychar = i10;
                            int i17 = this.yyerrflag;
                            if (i17 > 0) {
                                this.yyerrflag = i17 - 1;
                            }
                            z4 = false;
                        }
                    }
                }
            }
        }
        state_drop(this.yym);
        this.yystate = state_peek(0);
        val_drop(this.yym);
        short s14 = yylhs[this.yyn];
        this.yym = s14;
        int i18 = this.yystate;
        if (i18 == 0 && s14 == 0) {
            this.yystate = 3;
            state_push(3);
            val_push(this.yyval);
            if (this.yychar < 0) {
                this.yychar = yylex();
            }
            if (this.yychar == 0) {
                return 0;
            }
        } else {
            short s15 = yygindex[s14];
            this.yyn = s15;
            if (s15 != 0) {
                int i19 = s15 + i18;
                this.yyn = i19;
                if (i19 < 0 || i19 > 508 || yycheck[i19] != i18) {
                    this.yystate = yydgoto[s14];
                } else {
                    this.yystate = yytable[i19];
                }
                state_push(this.yystate);
                val_push(this.yyval);
            }
        }
        i10 = -1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void reportCdata(char c6) throws SAXException {
        char[] cArr = this.oneCharBuffer;
        cArr[0] = c6;
        reportCdata(cArr, 0, 1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void reportFatalError(String str, Exception exc) throws SAXException {
        if (exc != null) {
            StringWriter stringWriter = new StringWriter();
            exc.printStackTrace(new PrintWriter(stringWriter));
            if (str != null) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append(str);
                stringBuffer.append("\n");
                stringBuffer.append(stringWriter.toString());
                str = stringBuffer.toString();
            } else {
                str = stringWriter.toString();
            }
        }
        SAXParseException sAXParseException = new SAXParseException(str, getPublicId(), getSystemId(), getLineNumber(), getColumnNumber(), exc);
        ErrorHandler errorHandler = this.errorHandler;
        if (errorHandler == null) {
            throw sAXParseException;
        }
        errorHandler.fatalError(sAXParseException);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void reportWhitespace(char[] cArr, int i10, int i11) throws SAXException {
        int i12 = this.saxVersion;
        if (i12 == 1) {
            this.documentHandler.characters(cArr, i10, i11);
        } else {
            if (i12 != 2) {
                return;
            }
            this.contentHandler.characters(cArr, i10, i11);
        }
    }

    public void reportCdata(char[] cArr, int i10, int i11) throws SAXException {
        int i12 = this.saxVersion;
        if (i12 == 1) {
            this.documentHandler.characters(cArr, i10, i11);
        } else {
            if (i12 != 2) {
                return;
            }
            this.contentHandler.characters(cArr, i10, i11);
        }
    }

    @Override // org.xml.sax.Parser, org.xml.sax.XMLReader
    public void parse(String str) throws SAXException, IOException {
        try {
            try {
                try {
                    reset();
                    validateParseState();
                    try {
                        this.docEntity.reset(str);
                        this.lexer.reset(this.docEntity);
                        reportStartDocument();
                        yyparse();
                    } catch (Throwable th2) {
                        reportStartDocument();
                        throw th2;
                    }
                } catch (IllegalCharException e) {
                    reportFatalError(e.getMessage(), e);
                }
            } catch (FileFormatException e2) {
                reportFatalError(e2.getMessage(), e2);
            } catch (FatalParsingException e4) {
                reportFatalError(e4.getMessage(), e4.getException());
            }
        } finally {
            reportEndDocument();
        }
    }

    public Piccolo(Piccolo piccolo) {
        this.statestk = new int[500];
        this.valstk = new String[500];
        this.documentHandler = null;
        this.dtdHandler = null;
        this.errorHandler = null;
        this.contentHandler = null;
        this.saxVersion = 0;
        this.attributeType = -1;
        this.modelBuffer = new StringBuffer(100);
        this.elementDefinition = null;
        this.pubID = null;
        this.sysID = null;
        this.dtdName = null;
        this.dtdPubID = null;
        this.dtdSysID = null;
        this.lexer = new PiccoloLexer(this);
        this.docEntity = new DocumentEntity();
        this.lexHandler = null;
        this.declHandler = null;
        this.parsingInProgress = false;
        this.fNamespaces = true;
        this.fNamespacePrefixes = false;
        this.fResolveDTDURIs = true;
        this.fExternalGeneralEntities = true;
        this.fExternalParameterEntities = true;
        this.fLexicalParameterEntities = true;
        this.oneCharBuffer = new char[1];
        boolean z4 = piccolo.fNamespaces;
        this.fNamespaces = z4;
        this.fNamespacePrefixes = piccolo.fNamespacePrefixes;
        this.fExternalGeneralEntities = piccolo.fExternalGeneralEntities;
        this.fExternalParameterEntities = piccolo.fExternalParameterEntities;
        this.fLexicalParameterEntities = piccolo.fLexicalParameterEntities;
        this.lexer.enableNamespaces(z4);
        this.fResolveDTDURIs = piccolo.fResolveDTDURIs;
    }
}
