package org.apache.poi.hssf.dev;

import A.Q;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.view.InputDeviceCompat;
import androidx.fragment.app.FragmentTransaction;
import com.arcsoft.camera.wideselfie.ArcWideSelfieDef;
import com.xiaomi.onetrack.util.a;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.io.PrintStream;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;
import org.apache.poi.hssf.record.ArrayRecord;
import org.apache.poi.hssf.record.AutoFilterInfoRecord;
import org.apache.poi.hssf.record.BOFRecord;
import org.apache.poi.hssf.record.BackupRecord;
import org.apache.poi.hssf.record.BlankRecord;
import org.apache.poi.hssf.record.BookBoolRecord;
import org.apache.poi.hssf.record.BoolErrRecord;
import org.apache.poi.hssf.record.BottomMarginRecord;
import org.apache.poi.hssf.record.BoundSheetRecord;
import org.apache.poi.hssf.record.CFHeaderRecord;
import org.apache.poi.hssf.record.CFRuleRecord;
import org.apache.poi.hssf.record.CalcCountRecord;
import org.apache.poi.hssf.record.CalcModeRecord;
import org.apache.poi.hssf.record.CodepageRecord;
import org.apache.poi.hssf.record.ColumnInfoRecord;
import org.apache.poi.hssf.record.ContinueRecord;
import org.apache.poi.hssf.record.CountryRecord;
import org.apache.poi.hssf.record.DBCellRecord;
import org.apache.poi.hssf.record.DConRefRecord;
import org.apache.poi.hssf.record.DSFRecord;
import org.apache.poi.hssf.record.DVALRecord;
import org.apache.poi.hssf.record.DVRecord;
import org.apache.poi.hssf.record.DateWindow1904Record;
import org.apache.poi.hssf.record.DefaultColWidthRecord;
import org.apache.poi.hssf.record.DefaultRowHeightRecord;
import org.apache.poi.hssf.record.DeltaRecord;
import org.apache.poi.hssf.record.DimensionsRecord;
import org.apache.poi.hssf.record.DrawingGroupRecord;
import org.apache.poi.hssf.record.DrawingRecordForBiffViewer;
import org.apache.poi.hssf.record.DrawingSelectionRecord;
import org.apache.poi.hssf.record.EOFRecord;
import org.apache.poi.hssf.record.ExtSSTRecord;
import org.apache.poi.hssf.record.ExtendedFormatRecord;
import org.apache.poi.hssf.record.ExternSheetRecord;
import org.apache.poi.hssf.record.ExternalNameRecord;
import org.apache.poi.hssf.record.FeatHdrRecord;
import org.apache.poi.hssf.record.FeatRecord;
import org.apache.poi.hssf.record.FilePassRecord;
import org.apache.poi.hssf.record.FileSharingRecord;
import org.apache.poi.hssf.record.FnGroupCountRecord;
import org.apache.poi.hssf.record.FontRecord;
import org.apache.poi.hssf.record.FooterRecord;
import org.apache.poi.hssf.record.FormatRecord;
import org.apache.poi.hssf.record.FormulaRecord;
import org.apache.poi.hssf.record.GridsetRecord;
import org.apache.poi.hssf.record.GutsRecord;
import org.apache.poi.hssf.record.HCenterRecord;
import org.apache.poi.hssf.record.HeaderRecord;
import org.apache.poi.hssf.record.HideObjRecord;
import org.apache.poi.hssf.record.HorizontalPageBreakRecord;
import org.apache.poi.hssf.record.HyperlinkRecord;
import org.apache.poi.hssf.record.IndexRecord;
import org.apache.poi.hssf.record.InterfaceEndRecord;
import org.apache.poi.hssf.record.InterfaceHdrRecord;
import org.apache.poi.hssf.record.IterationRecord;
import org.apache.poi.hssf.record.LabelRecord;
import org.apache.poi.hssf.record.LabelSSTRecord;
import org.apache.poi.hssf.record.LeftMarginRecord;
import org.apache.poi.hssf.record.MMSRecord;
import org.apache.poi.hssf.record.MergeCellsRecord;
import org.apache.poi.hssf.record.MulBlankRecord;
import org.apache.poi.hssf.record.MulRKRecord;
import org.apache.poi.hssf.record.NameCommentRecord;
import org.apache.poi.hssf.record.NameRecord;
import org.apache.poi.hssf.record.NoteRecord;
import org.apache.poi.hssf.record.NumberRecord;
import org.apache.poi.hssf.record.ObjRecord;
import org.apache.poi.hssf.record.PaletteRecord;
import org.apache.poi.hssf.record.PaneRecord;
import org.apache.poi.hssf.record.PasswordRecord;
import org.apache.poi.hssf.record.PasswordRev4Record;
import org.apache.poi.hssf.record.PrecisionRecord;
import org.apache.poi.hssf.record.PrintGridlinesRecord;
import org.apache.poi.hssf.record.PrintHeadersRecord;
import org.apache.poi.hssf.record.PrintSetupRecord;
import org.apache.poi.hssf.record.ProtectRecord;
import org.apache.poi.hssf.record.ProtectionRev4Record;
import org.apache.poi.hssf.record.RKRecord;
import org.apache.poi.hssf.record.RecalcIdRecord;
import org.apache.poi.hssf.record.Record;
import org.apache.poi.hssf.record.RecordFormatException;
import org.apache.poi.hssf.record.RecordInputStream;
import org.apache.poi.hssf.record.RefModeRecord;
import org.apache.poi.hssf.record.RefreshAllRecord;
import org.apache.poi.hssf.record.RightMarginRecord;
import org.apache.poi.hssf.record.RowRecord;
import org.apache.poi.hssf.record.SCLRecord;
import org.apache.poi.hssf.record.SSTRecord;
import org.apache.poi.hssf.record.SaveRecalcRecord;
import org.apache.poi.hssf.record.SelectionRecord;
import org.apache.poi.hssf.record.SharedFormulaRecord;
import org.apache.poi.hssf.record.StringRecord;
import org.apache.poi.hssf.record.StyleRecord;
import org.apache.poi.hssf.record.SupBookRecord;
import org.apache.poi.hssf.record.TabIdRecord;
import org.apache.poi.hssf.record.TableRecord;
import org.apache.poi.hssf.record.TableStylesRecord;
import org.apache.poi.hssf.record.TextObjectRecord;
import org.apache.poi.hssf.record.TopMarginRecord;
import org.apache.poi.hssf.record.UncalcedRecord;
import org.apache.poi.hssf.record.UnknownRecord;
import org.apache.poi.hssf.record.UseSelFSRecord;
import org.apache.poi.hssf.record.VCenterRecord;
import org.apache.poi.hssf.record.VerticalPageBreakRecord;
import org.apache.poi.hssf.record.WSBoolRecord;
import org.apache.poi.hssf.record.WindowOneRecord;
import org.apache.poi.hssf.record.WindowProtectRecord;
import org.apache.poi.hssf.record.WindowTwoRecord;
import org.apache.poi.hssf.record.WriteAccessRecord;
import org.apache.poi.hssf.record.WriteProtectRecord;
import org.apache.poi.hssf.record.chart.AreaFormatRecord;
import org.apache.poi.hssf.record.chart.AreaRecord;
import org.apache.poi.hssf.record.chart.AxisLineFormatRecord;
import org.apache.poi.hssf.record.chart.AxisOptionsRecord;
import org.apache.poi.hssf.record.chart.AxisParentRecord;
import org.apache.poi.hssf.record.chart.AxisRecord;
import org.apache.poi.hssf.record.chart.AxisUsedRecord;
import org.apache.poi.hssf.record.chart.BarRecord;
import org.apache.poi.hssf.record.chart.BeginRecord;
import org.apache.poi.hssf.record.chart.CatLabRecord;
import org.apache.poi.hssf.record.chart.CategorySeriesAxisRecord;
import org.apache.poi.hssf.record.chart.ChartEndBlockRecord;
import org.apache.poi.hssf.record.chart.ChartEndObjectRecord;
import org.apache.poi.hssf.record.chart.ChartFRTInfoRecord;
import org.apache.poi.hssf.record.chart.ChartFormatRecord;
import org.apache.poi.hssf.record.chart.ChartRecord;
import org.apache.poi.hssf.record.chart.ChartStartBlockRecord;
import org.apache.poi.hssf.record.chart.ChartStartObjectRecord;
import org.apache.poi.hssf.record.chart.DatRecord;
import org.apache.poi.hssf.record.chart.DataFormatRecord;
import org.apache.poi.hssf.record.chart.DefaultDataLabelTextPropertiesRecord;
import org.apache.poi.hssf.record.chart.EndRecord;
import org.apache.poi.hssf.record.chart.FontBasisRecord;
import org.apache.poi.hssf.record.chart.FontIndexRecord;
import org.apache.poi.hssf.record.chart.FrameRecord;
import org.apache.poi.hssf.record.chart.LegendRecord;
import org.apache.poi.hssf.record.chart.LineFormatRecord;
import org.apache.poi.hssf.record.chart.LinkedDataRecord;
import org.apache.poi.hssf.record.chart.ObjectLinkRecord;
import org.apache.poi.hssf.record.chart.PlotAreaRecord;
import org.apache.poi.hssf.record.chart.PlotGrowthRecord;
import org.apache.poi.hssf.record.chart.SeriesIndexRecord;
import org.apache.poi.hssf.record.chart.SeriesListRecord;
import org.apache.poi.hssf.record.chart.SeriesRecord;
import org.apache.poi.hssf.record.chart.SeriesTextRecord;
import org.apache.poi.hssf.record.chart.SeriesToChartGroupRecord;
import org.apache.poi.hssf.record.chart.SheetPropertiesRecord;
import org.apache.poi.hssf.record.chart.TextRecord;
import org.apache.poi.hssf.record.chart.TickRecord;
import org.apache.poi.hssf.record.chart.UnitsRecord;
import org.apache.poi.hssf.record.chart.ValueRangeRecord;
import org.apache.poi.hssf.record.pivottable.DataItemRecord;
import org.apache.poi.hssf.record.pivottable.ExtendedPivotTableViewFieldsRecord;
import org.apache.poi.hssf.record.pivottable.PageItemRecord;
import org.apache.poi.hssf.record.pivottable.StreamIDRecord;
import org.apache.poi.hssf.record.pivottable.ViewDefinitionRecord;
import org.apache.poi.hssf.record.pivottable.ViewFieldsRecord;
import org.apache.poi.hssf.record.pivottable.ViewSourceRecord;
import org.apache.poi.poifs.filesystem.DocumentInputStream;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.util.HexDump;
import org.apache.poi.util.LittleEndian;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: loaded from: classes7.dex */
public final class BiffViewer {
    private static final int DUMP_LINE_LEN = 16;
    static final char[] NEW_LINE_CHARS = System.getProperty("line.separator").toCharArray();
    private static final char[] COLUMN_SEPARATOR = " | ".toCharArray();

    public static final class BiffRecordListener implements IBiffRecordListener {
        private final List<String> _headers = new ArrayList();
        private final Writer _hexDumpWriter;
        private final boolean _noHeader;
        private final boolean _zeroAlignEachRecord;

        public BiffRecordListener(Writer writer, boolean z4, boolean z7) {
            this._hexDumpWriter = writer;
            this._zeroAlignEachRecord = z4;
            this._noHeader = z7;
        }

        private static String formatRecordDetails(int i10, int i11, int i12, int i13) {
            StringBuffer stringBuffer = new StringBuffer(64);
            stringBuffer.append("Offset=");
            stringBuffer.append(HexDump.intToHex(i10));
            stringBuffer.append("(");
            stringBuffer.append(i10);
            stringBuffer.append(") recno=");
            stringBuffer.append(i13);
            stringBuffer.append(" sid=");
            stringBuffer.append(HexDump.shortToHex(i11));
            stringBuffer.append(" size=");
            stringBuffer.append(HexDump.shortToHex(i12));
            stringBuffer.append("(");
            stringBuffer.append(i12);
            stringBuffer.append(")");
            return stringBuffer.toString();
        }

        public String[] getRecentHeaders() {
            String[] strArr = new String[this._headers.size()];
            this._headers.toArray(strArr);
            this._headers.clear();
            return strArr;
        }

        @Override // org.apache.poi.hssf.dev.BiffViewer.IBiffRecordListener
        public void processRecord(int i10, int i11, int i12, int i13, byte[] bArr) {
            String recordDetails = formatRecordDetails(i10, i12, i13, i11);
            if (!this._noHeader) {
                this._headers.add(recordDetails);
            }
            Writer writer = this._hexDumpWriter;
            if (writer != null) {
                try {
                    writer.write(recordDetails);
                    writer.write(BiffViewer.NEW_LINE_CHARS);
                    BiffViewer.hexDumpAligned(writer, bArr, i13 + 4, i10, this._zeroAlignEachRecord);
                    writer.flush();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }

    public static final class CommandArgs {
        private final boolean _biffhex;
        private final File _file;
        private final boolean _noHeader;
        private final boolean _noint;
        private final boolean _out;
        private final boolean _rawhex;

        private CommandArgs(boolean z4, boolean z7, boolean z10, boolean z11, boolean z12, File file) {
            this._biffhex = z4;
            this._noint = z7;
            this._out = z10;
            this._rawhex = z11;
            this._file = file;
            this._noHeader = z12;
        }

        public static CommandArgs parse(String[] strArr) throws CommandParseException {
            int length = strArr.length;
            boolean z4 = false;
            boolean z7 = false;
            boolean z10 = false;
            boolean z11 = false;
            boolean z12 = false;
            File file = null;
            for (int i10 = 0; i10 < length; i10++) {
                String str = strArr[i10];
                if (!str.startsWith("--")) {
                    file = new File(str);
                    if (!file.exists()) {
                        throw new CommandParseException(Q.e("Specified file '", str, "' does not exist"));
                    }
                    if (i10 + 1 < length) {
                        throw new CommandParseException("File name must be the last arg");
                    }
                } else if ("--biffhex".equals(str)) {
                    z4 = true;
                } else if ("--noint".equals(str)) {
                    z7 = true;
                } else if ("--out".equals(str)) {
                    z10 = true;
                } else if ("--escher".equals(str)) {
                    System.setProperty("poi.deserialize.escher", a.f20365i);
                } else if ("--rawhex".equals(str)) {
                    z11 = true;
                } else {
                    if (!"--noheader".equals(str)) {
                        throw new CommandParseException(Q.e("Unexpected option '", str, "'"));
                    }
                    z12 = true;
                }
            }
            if (file != null) {
                return new CommandArgs(z4, z7, z10, z11, z12, file);
            }
            throw new CommandParseException("Biff viewer needs a filename");
        }

        public File getFile() {
            return this._file;
        }

        public boolean shouldDumpBiffHex() {
            return this._biffhex;
        }

        public boolean shouldDumpRecordInterpretations() {
            return !this._noint;
        }

        public boolean shouldOutputRawHexOnly() {
            return this._rawhex;
        }

        public boolean shouldOutputToFile() {
            return this._out;
        }

        public boolean suppressHeader() {
            return this._noHeader;
        }
    }

    public static final class CommandParseException extends Exception {
        public CommandParseException(String str) {
            super(str);
        }
    }

    public interface IBiffRecordListener {
        void processRecord(int i10, int i11, int i12, int i13, byte[] bArr);
    }

    private BiffViewer() {
    }

    private static Record createRecord(RecordInputStream recordInputStream) {
        short sid = recordInputStream.getSid();
        if (sid == 34) {
            return new DateWindow1904Record(recordInputStream);
        }
        if (sid == 35) {
            return new ExternalNameRecord(recordInputStream);
        }
        if (sid == 60) {
            return new ContinueRecord(recordInputStream);
        }
        if (sid == 61) {
            return new WindowOneRecord(recordInputStream);
        }
        if (sid == 140) {
            return new CountryRecord(recordInputStream);
        }
        if (sid == 141) {
            return new HideObjRecord(recordInputStream);
        }
        if (sid == 156) {
            return new FnGroupCountRecord(recordInputStream);
        }
        if (sid == 157) {
            return new AutoFilterInfoRecord(recordInputStream);
        }
        if (sid == 160) {
            return new SCLRecord(recordInputStream);
        }
        if (sid == 161) {
            return new PrintSetupRecord(recordInputStream);
        }
        if (sid == 176) {
            return new ViewDefinitionRecord(recordInputStream);
        }
        if (sid == 177) {
            return new ViewFieldsRecord(recordInputStream);
        }
        if (sid == 189) {
            return new MulRKRecord(recordInputStream);
        }
        if (sid == 190) {
            return new MulBlankRecord(recordInputStream);
        }
        if (sid == 252) {
            return new SSTRecord(recordInputStream);
        }
        if (sid == 253) {
            return new LabelSSTRecord(recordInputStream);
        }
        if (sid == 255) {
            return new ExtSSTRecord(recordInputStream);
        }
        if (sid == 256) {
            return new ExtendedPivotTableViewFieldsRecord(recordInputStream);
        }
        if (sid == 352) {
            return new UseSelFSRecord(recordInputStream);
        }
        if (sid == 353) {
            return new DSFRecord(recordInputStream);
        }
        switch (sid) {
            case 6:
                return new FormulaRecord(recordInputStream);
            case 10:
                return new EOFRecord(recordInputStream);
            case 12:
                return new CalcCountRecord(recordInputStream);
            case 13:
                return new CalcModeRecord(recordInputStream);
            case 14:
                return new PrecisionRecord(recordInputStream);
            case 15:
                return new RefModeRecord(recordInputStream);
            case 16:
                return new DeltaRecord(recordInputStream);
            case 17:
                return new IterationRecord(recordInputStream);
            case 18:
                return new ProtectRecord(recordInputStream);
            case 19:
                return new PasswordRecord(recordInputStream);
            case 20:
                return new HeaderRecord(recordInputStream);
            case 21:
                return new FooterRecord(recordInputStream);
            case 47:
                return new FilePassRecord(recordInputStream);
            case 49:
                return new FontRecord(recordInputStream);
            case 81:
                return new DConRefRecord(recordInputStream);
            case 85:
                return new DefaultColWidthRecord(recordInputStream);
            case 125:
                return new ColumnInfoRecord(recordInputStream);
            case 146:
                return new PaletteRecord(recordInputStream);
            case 182:
                return new PageItemRecord(recordInputStream);
            case 193:
                return new MMSRecord(recordInputStream);
            case 197:
                return new DataItemRecord(recordInputStream);
            case 213:
                return new StreamIDRecord(recordInputStream);
            case 215:
                return new DBCellRecord(recordInputStream);
            case 218:
                return new BookBoolRecord(recordInputStream);
            case 229:
                return new MergeCellsRecord(recordInputStream);
            case TypedValues.AttributesType.TYPE_EASING /* 317 */:
                return new TabIdRecord(recordInputStream);
            case 438:
                return new TextObjectRecord(recordInputStream);
            case 439:
                return new RefreshAllRecord(recordInputStream);
            case 440:
                return new HyperlinkRecord(recordInputStream);
            case 444:
                return new PasswordRev4Record(recordInputStream);
            case 446:
                return new DVRecord(recordInputStream);
            case 449:
                return new RecalcIdRecord(recordInputStream);
            case 512:
                return new DimensionsRecord(recordInputStream);
            case 513:
                return new BlankRecord(recordInputStream);
            case 515:
                return new NumberRecord(recordInputStream);
            case 516:
                return new LabelRecord(recordInputStream);
            case ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB24_R6G6B6 /* 517 */:
                return new BoolErrRecord(recordInputStream);
            case 519:
                return new StringRecord(recordInputStream);
            case 520:
                return new RowRecord(recordInputStream);
            case 523:
                return new IndexRecord(recordInputStream);
            case 545:
                return new ArrayRecord(recordInputStream);
            case 549:
                return new DefaultRowHeightRecord(recordInputStream);
            case 566:
                return new TableRecord(recordInputStream);
            case 574:
                return new WindowTwoRecord(recordInputStream);
            case 638:
                return new RKRecord(recordInputStream);
            case 659:
                return new StyleRecord(recordInputStream);
            case 1054:
                return new FormatRecord(recordInputStream);
            case 1212:
                return new SharedFormulaRecord(recordInputStream);
            case 2057:
                return new BOFRecord(recordInputStream);
            case 2128:
                return new ChartFRTInfoRecord(recordInputStream);
            case 2130:
                return new ChartStartBlockRecord(recordInputStream);
            case 2131:
                return new ChartEndBlockRecord(recordInputStream);
            case 2132:
                return new ChartStartObjectRecord(recordInputStream);
            case 2133:
                return new ChartEndObjectRecord(recordInputStream);
            case 2134:
                return new CatLabRecord(recordInputStream);
            case UnknownRecord.SHEETPROTECTION_0867 /* 2151 */:
                return new FeatHdrRecord(recordInputStream);
            case 2152:
                return new FeatRecord(recordInputStream);
            case 2190:
                return new TableStylesRecord(recordInputStream);
            case 2196:
                return new NameCommentRecord(recordInputStream);
            case FragmentTransaction.TRANSIT_FRAGMENT_OPEN /* 4097 */:
                return new UnitsRecord(recordInputStream);
            case InputDeviceCompat.SOURCE_TOUCHSCREEN /* 4098 */:
                return new ChartRecord(recordInputStream);
            case FragmentTransaction.TRANSIT_FRAGMENT_FADE /* 4099 */:
                return new SeriesRecord(recordInputStream);
            case 4102:
                return new DataFormatRecord(recordInputStream);
            case 4103:
                return new LineFormatRecord(recordInputStream);
            case 4106:
                return new AreaFormatRecord(recordInputStream);
            case 4109:
                return new SeriesTextRecord(recordInputStream);
            case 4116:
                return new ChartFormatRecord(recordInputStream);
            case 4117:
                return new LegendRecord(recordInputStream);
            case 4118:
                return new SeriesListRecord(recordInputStream);
            case 4119:
                return new BarRecord(recordInputStream);
            case 4122:
                return new AreaRecord(recordInputStream);
            case 4125:
                return new AxisRecord(recordInputStream);
            case 4126:
                return new TickRecord(recordInputStream);
            case 4127:
                return new ValueRangeRecord(recordInputStream);
            case 4128:
                return new CategorySeriesAxisRecord(recordInputStream);
            case 4129:
                return new AxisLineFormatRecord(recordInputStream);
            case 4132:
                return new DefaultDataLabelTextPropertiesRecord(recordInputStream);
            case 4133:
                return new TextRecord(recordInputStream);
            case 4134:
                return new FontIndexRecord(recordInputStream);
            case 4135:
                return new ObjectLinkRecord(recordInputStream);
            case 4146:
                return new FrameRecord(recordInputStream);
            case 4147:
                return new BeginRecord(recordInputStream);
            case 4148:
                return new EndRecord(recordInputStream);
            case 4149:
                return new PlotAreaRecord(recordInputStream);
            case 4161:
                return new AxisParentRecord(recordInputStream);
            case 4164:
                return new SheetPropertiesRecord(recordInputStream);
            case 4165:
                return new SeriesToChartGroupRecord(recordInputStream);
            case 4166:
                return new AxisUsedRecord(recordInputStream);
            case 4177:
                return new LinkedDataRecord(recordInputStream);
            case 4192:
                return new FontBasisRecord(recordInputStream);
            case 4194:
                return new AxisOptionsRecord(recordInputStream);
            case 4195:
                return new DatRecord(recordInputStream);
            case 4196:
                return new PlotGrowthRecord(recordInputStream);
            case 4197:
                return new SeriesIndexRecord(recordInputStream);
            default:
                switch (sid) {
                    case 224:
                        return new ExtendedFormatRecord(recordInputStream);
                    case 225:
                        return new InterfaceHdrRecord(recordInputStream);
                    case 226:
                        return InterfaceEndRecord.create(recordInputStream);
                    case 227:
                        return new ViewSourceRecord(recordInputStream);
                    default:
                        switch (sid) {
                            case 235:
                                return new DrawingGroupRecord(recordInputStream);
                            case 236:
                                return new DrawingRecordForBiffViewer(recordInputStream);
                            case 237:
                                return new DrawingSelectionRecord(recordInputStream);
                            default:
                                switch (sid) {
                                    case 430:
                                        return new SupBookRecord(recordInputStream);
                                    case 431:
                                        return new ProtectionRev4Record(recordInputStream);
                                    case 432:
                                        return new CFHeaderRecord(recordInputStream);
                                    case 433:
                                        return new CFRuleRecord(recordInputStream);
                                    case 434:
                                        return new DVALRecord(recordInputStream);
                                    default:
                                        switch (sid) {
                                            case 23:
                                                return new ExternSheetRecord(recordInputStream);
                                            case 24:
                                                return new NameRecord(recordInputStream);
                                            case 25:
                                                return new WindowProtectRecord(recordInputStream);
                                            case 26:
                                                return new VerticalPageBreakRecord(recordInputStream);
                                            case 27:
                                                return new HorizontalPageBreakRecord(recordInputStream);
                                            case 28:
                                                return new NoteRecord(recordInputStream);
                                            case 29:
                                                return new SelectionRecord(recordInputStream);
                                            default:
                                                switch (sid) {
                                                    case 38:
                                                        return new LeftMarginRecord(recordInputStream);
                                                    case 39:
                                                        return new RightMarginRecord(recordInputStream);
                                                    case 40:
                                                        return new TopMarginRecord(recordInputStream);
                                                    case 41:
                                                        return new BottomMarginRecord(recordInputStream);
                                                    case 42:
                                                        return new PrintHeadersRecord(recordInputStream);
                                                    case 43:
                                                        return new PrintGridlinesRecord(recordInputStream);
                                                    default:
                                                        switch (sid) {
                                                            case 64:
                                                                return new BackupRecord(recordInputStream);
                                                            case 65:
                                                                return new PaneRecord(recordInputStream);
                                                            case 66:
                                                                return new CodepageRecord(recordInputStream);
                                                            default:
                                                                switch (sid) {
                                                                    case 91:
                                                                        return new FileSharingRecord(recordInputStream);
                                                                    case 92:
                                                                        return new WriteAccessRecord(recordInputStream);
                                                                    case 93:
                                                                        return new ObjRecord(recordInputStream);
                                                                    case 94:
                                                                        return new UncalcedRecord(recordInputStream);
                                                                    case 95:
                                                                        return new SaveRecalcRecord(recordInputStream);
                                                                    default:
                                                                        switch (sid) {
                                                                            case 128:
                                                                                return new GutsRecord(recordInputStream);
                                                                            case 129:
                                                                                return new WSBoolRecord(recordInputStream);
                                                                            case 130:
                                                                                return new GridsetRecord(recordInputStream);
                                                                            case 131:
                                                                                return new HCenterRecord(recordInputStream);
                                                                            case 132:
                                                                                return new VCenterRecord(recordInputStream);
                                                                            case 133:
                                                                                return new BoundSheetRecord(recordInputStream);
                                                                            case 134:
                                                                                return new WriteProtectRecord(recordInputStream);
                                                                            default:
                                                                                return new UnknownRecord(recordInputStream);
                                                                        }
                                                                }
                                                        }
                                                }
                                        }
                                }
                        }
                }
        }
    }

    public static Record[] createRecords(InputStream inputStream, PrintStream printStream, BiffRecordListener biffRecordListener, boolean z4) throws RecordFormatException {
        boolean zHasNextRecord;
        ArrayList arrayList = new ArrayList();
        RecordInputStream recordInputStream = new RecordInputStream(inputStream);
        while (true) {
            try {
                zHasNextRecord = recordInputStream.hasNextRecord();
            } catch (RecordInputStream.LeftoverDataException e) {
                e.printStackTrace();
                System.err.println("Discarding " + recordInputStream.remaining() + " bytes and continuing");
                recordInputStream.readRemainder();
                zHasNextRecord = recordInputStream.hasNextRecord();
            }
            if (!zHasNextRecord) {
                Record[] recordArr = new Record[arrayList.size()];
                arrayList.toArray(recordArr);
                return recordArr;
            }
            recordInputStream.nextRecord();
            if (recordInputStream.getSid() != 0) {
                if (z4) {
                    Record recordCreateRecord = createRecord(recordInputStream);
                    if (recordCreateRecord.getSid() != 60) {
                        arrayList.add(recordCreateRecord);
                        if (z4) {
                            for (String str : biffRecordListener.getRecentHeaders()) {
                                printStream.println(str);
                            }
                            printStream.print(recordCreateRecord.toString());
                        }
                    }
                } else {
                    recordInputStream.readRemainder();
                }
                printStream.println();
            }
        }
    }

    private static char getPrintableChar(byte b) {
        char c6 = (char) (b & 255);
        return (c6 < ' ' || c6 > '~') ? NameUtil.PERIOD : c6;
    }

    public static void hexDumpAligned(Writer writer, byte[] bArr, int i10, int i11, boolean z4) {
        int i12;
        int i13;
        int i14;
        int i15 = i11 + i10;
        int i16 = i11 % 16;
        int i17 = i15 % 16;
        int i18 = 0;
        if (z4) {
            int i19 = i17 - i16;
            if (i19 < 0) {
                i19 += 16;
            }
            i13 = i19;
            i12 = 0;
        } else {
            i12 = i16;
            i13 = i17;
        }
        if (z4) {
            i14 = (i15 - i13) - (i11 - i12);
        } else {
            i18 = i11 - i12;
            i14 = i15 - i13;
        }
        int i20 = 0 - i12;
        if (i18 == i14) {
            hexDumpLine(writer, bArr, i18, i20, i12, i13);
            return;
        }
        hexDumpLine(writer, bArr, i18, i20, i12, 16);
        while (true) {
            i18 += 16;
            i20 += 16;
            if (i18 >= i14) {
                break;
            } else {
                hexDumpLine(writer, bArr, i18, i20, 0, 16);
            }
        }
        if (i13 != 0) {
            hexDumpLine(writer, bArr, i18, i20, 0, i13);
        }
    }

    private static void hexDumpLine(Writer writer, byte[] bArr, int i10, int i11, int i12, int i13) {
        if (i12 >= i13) {
            throw new IllegalArgumentException("Bad start/end delta");
        }
        try {
            writeHex(writer, i10, 8);
            writer.write(COLUMN_SEPARATOR);
            for (int i14 = 0; i14 < 16; i14++) {
                if (i14 > 0) {
                    writer.write(" ");
                }
                if (i14 < i12 || i14 >= i13) {
                    writer.write("  ");
                } else {
                    writeHex(writer, bArr[i11 + i14], 2);
                }
            }
            writer.write(COLUMN_SEPARATOR);
            for (int i15 = 0; i15 < 16; i15++) {
                if (i15 < i12 || i15 >= i13) {
                    writer.write(" ");
                } else {
                    writer.write(getPrintableChar(bArr[i11 + i15]));
                }
            }
            writer.write(NEW_LINE_CHARS);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] strArr) {
        PrintStream printStream;
        try {
            CommandArgs commandArgs = CommandArgs.parse(strArr);
            try {
                if (commandArgs.shouldOutputToFile()) {
                    printStream = new PrintStream(new FileOutputStream(commandArgs.getFile().getAbsolutePath() + ".out"));
                } else {
                    printStream = System.out;
                }
                DocumentInputStream documentInputStreamCreateDocumentInputStream = new POIFSFileSystem(new FileInputStream(commandArgs.getFile())).createDocumentInputStream("Workbook");
                if (commandArgs.shouldOutputRawHexOnly()) {
                    byte[] bArr = new byte[documentInputStreamCreateDocumentInputStream.available()];
                    documentInputStreamCreateDocumentInputStream.read(bArr);
                    HexDump.dump(bArr, 0L, System.out, 0);
                } else {
                    boolean zShouldDumpRecordInterpretations = commandArgs.shouldDumpRecordInterpretations();
                    BiffRecordListener biffRecordListener = new BiffRecordListener(commandArgs.shouldDumpBiffHex() ? new OutputStreamWriter(printStream) : null, zShouldDumpRecordInterpretations, commandArgs.suppressHeader());
                    createRecords(new BiffDumpingStream(documentInputStreamCreateDocumentInputStream, biffRecordListener), printStream, biffRecordListener, zShouldDumpRecordInterpretations);
                }
                printStream.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        } catch (CommandParseException e2) {
            e2.printStackTrace();
        }
    }

    private static void writeHex(Writer writer, int i10, int i11) throws IOException {
        char[] cArr = new char[i11];
        for (int i12 = i11 - 1; i12 >= 0; i12--) {
            int i13 = i10 & 15;
            cArr[i12] = (char) (i13 < 10 ? i13 + 48 : i13 + 55);
            i10 >>= 4;
        }
        writer.write(cArr);
    }

    public static final class BiffDumpingStream extends InputStream {
        private boolean _innerHasReachedEOF;
        private final DataInputStream _is;
        private final IBiffRecordListener _listener;
        private final byte[] _data = new byte[8228];
        private int _recordCounter = 0;
        private int _overallStreamPos = 0;
        private int _currentSize = 0;
        private int _currentPos = 0;

        public BiffDumpingStream(InputStream inputStream, IBiffRecordListener iBiffRecordListener) {
            this._is = new DataInputStream(inputStream);
            this._listener = iBiffRecordListener;
        }

        private void fillNextBuffer() throws IOException {
            if (this._innerHasReachedEOF) {
                return;
            }
            int i10 = this._is.read();
            if (i10 == -1) {
                this._innerHasReachedEOF = true;
                return;
            }
            byte[] bArr = this._data;
            bArr[0] = (byte) i10;
            this._is.readFully(bArr, 1, 3);
            short s9 = LittleEndian.getShort(this._data, 2);
            this._is.readFully(this._data, 4, s9);
            this._currentPos = 0;
            this._currentSize = s9 + 4;
            this._recordCounter++;
        }

        private void formatBufferIfAtEndOfRec() {
            int i10 = this._currentPos;
            int i11 = this._currentSize;
            if (i10 != i11) {
                return;
            }
            short s9 = LittleEndian.getShort(this._data, 0);
            this._listener.processRecord(this._overallStreamPos - this._currentSize, this._recordCounter, s9, i11 - 4, this._data);
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            return this._is.available() + (this._currentSize - this._currentPos);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this._is.close();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // java.io.InputStream
        public int read() throws IOException {
            if (this._currentPos >= this._currentSize) {
                fillNextBuffer();
            }
            int i10 = this._currentPos;
            if (i10 >= this._currentSize) {
                return -1;
            }
            int i11 = this._data[i10] & 255;
            this._currentPos = i10 + 1;
            this._overallStreamPos++;
            formatBufferIfAtEndOfRec();
            return i11;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i10, int i11) throws IOException {
            if (this._currentPos >= this._currentSize) {
                fillNextBuffer();
            }
            int i12 = this._currentPos;
            int i13 = this._currentSize;
            if (i12 >= i13) {
                return -1;
            }
            int i14 = i13 - i12;
            if (i11 > i14) {
                System.err.println("Unexpected request to read past end of current biff record");
                i11 = i14;
            }
            System.arraycopy(this._data, this._currentPos, bArr, i10, i11);
            this._currentPos += i11;
            this._overallStreamPos += i11;
            formatBufferIfAtEndOfRec();
            return i11;
        }
    }
}
