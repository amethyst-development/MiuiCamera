package org.apache.poi.hslf.record;

import A.C0644w3;
import androidx.fragment.app.FragmentTransaction;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import java.lang.reflect.Field;
import java.util.HashMap;
import miuix.animation.internal.AnimTask;

/* JADX INFO: loaded from: classes7.dex */
public final class RecordTypes {
    public static final int EscherAlignRule = 61459;
    public static final int EscherAnchor = 61454;
    public static final int EscherArcRule = 61460;
    public static final int EscherBSE = 61447;
    public static final int EscherBStoreContainer = 61441;
    public static final int EscherBlip_END = 61719;
    public static final int EscherBlip_START = 61464;
    public static final int EscherCLSID = 61462;
    public static final int EscherCalloutRule = 61463;
    public static final int EscherChildAnchor = 61455;
    public static final int EscherClientAnchor = 61456;
    public static final int EscherClientData = 61457;
    public static final int EscherClientRule = 61461;
    public static final int EscherClientTextbox = 61453;
    public static final int EscherColorMRU = 61722;
    public static final int EscherColorScheme = 61728;
    public static final int EscherConnectorRule = 61458;
    public static final int EscherDeletedPspl = 61725;
    public static final int EscherDg = 61448;
    public static final int EscherDgContainer = 61442;
    public static final int EscherDgg = 61446;
    public static final int EscherDggContainer = 61440;
    public static final int EscherOPT = 61451;
    public static final int EscherOleObject = 61727;
    public static final int EscherRegroupItems = 61720;
    public static final int EscherSelection = 61721;
    public static final int EscherSolverContainer = 61445;
    public static final int EscherSp = 61450;
    public static final int EscherSpContainer = 61444;
    public static final int EscherSpgr = 61449;
    public static final int EscherSpgrContainer = 61443;
    public static final int EscherSplitMenuColors = 61726;
    public static final int EscherTextbox = 61452;
    public static final int EscherUserDefined = 61730;
    public static final Type Unknown = new Type(0, null);
    public static final Type Document = new Type(1000, Document.class);
    public static final Type DocumentAtom = new Type(1001, DocumentAtom.class);
    public static final Type EndDocument = new Type(1002, null);
    public static final Type Slide = new Type(1006, Slide.class);
    public static final Type SlideAtom = new Type(1007, SlideAtom.class);
    public static final Type Notes = new Type(1008, Notes.class);
    public static final Type NotesAtom = new Type(1009, NotesAtom.class);
    public static final Type Environment = new Type(1010, Environment.class);
    public static final Type SlidePersistAtom = new Type(1011, SlidePersistAtom.class);
    public static final Type SSlideLayoutAtom = new Type(1015, null);
    public static final Type MainMaster = new Type(1016, MainMaster.class);
    public static final Type SSSlideInfoAtom = new Type(1017, null);
    public static final Type SlideViewInfo = new Type(1018, null);
    public static final Type GuideAtom = new Type(1019, null);
    public static final Type ViewInfo = new Type(1020, null);
    public static final Type ViewInfoAtom = new Type(1021, null);
    public static final Type SlideViewInfoAtom = new Type(AnalyticsListener.EVENT_DRM_SESSION_ACQUIRED, null);
    public static final Type VBAInfo = new Type(1023, null);
    public static final Type VBAInfoAtom = new Type(1024, null);
    public static final Type SSDocInfoAtom = new Type(1025, null);
    public static final Type Summary = new Type(1026, null);
    public static final Type DocRoutingSlip = new Type(AnalyticsListener.EVENT_VIDEO_CODEC_ERROR, null);
    public static final Type OutlineViewInfo = new Type(1031, null);
    public static final Type SorterViewInfo = new Type(1032, null);
    public static final Type ExObjList = new Type(1033, ExObjList.class);
    public static final Type ExObjListAtom = new Type(1034, ExObjListAtom.class);
    public static final Type PPDrawingGroup = new Type(1035, PPDrawingGroup.class);
    public static final Type PPDrawing = new Type(1036, PPDrawing.class);
    public static final Type NamedShows = new Type(1040, null);
    public static final Type NamedShow = new Type(1041, null);
    public static final Type NamedShowSlides = new Type(1042, null);
    public static final Type SheetProperties = new Type(1044, null);
    public static final Type List = new Type(2000, null);
    public static final Type FontCollection = new Type(PlaybackException.ERROR_CODE_IO_FILE_NOT_FOUND, FontCollection.class);
    public static final Type BookmarkCollection = new Type(2019, null);
    public static final Type SoundCollection = new Type(2020, SoundCollection.class);
    public static final Type SoundCollAtom = new Type(2021, null);
    public static final Type Sound = new Type(2022, Sound.class);
    public static final Type SoundData = new Type(2023, SoundData.class);
    public static final Type BookmarkSeedAtom = new Type(2025, null);
    public static final Type ColorSchemeAtom = new Type(2032, ColorSchemeAtom.class);
    public static final Type ExObjRefAtom = new Type(3009, null);
    public static final Type OEShapeAtom = new Type(3009, OEShapeAtom.class);
    public static final Type OEPlaceholderAtom = new Type(3011, OEPlaceholderAtom.class);
    public static final Type GPopublicintAtom = new Type(3024, null);
    public static final Type GRatioAtom = new Type(3031, null);
    public static final Type OutlineTextRefAtom = new Type(3998, OutlineTextRefAtom.class);
    public static final Type TextHeaderAtom = new Type(3999, TextHeaderAtom.class);
    public static final Type TextCharsAtom = new Type(AnimTask.MAX_MAIN_THREAD_TASK_SIZE, TextCharsAtom.class);
    public static final Type StyleTextPropAtom = new Type(PlaybackException.ERROR_CODE_DECODER_INIT_FAILED, StyleTextPropAtom.class);
    public static final Type BaseTextPropAtom = new Type(PlaybackException.ERROR_CODE_DECODER_QUERY_FAILED, null);
    public static final Type TxMasterStyleAtom = new Type(PlaybackException.ERROR_CODE_DECODING_FAILED, TxMasterStyleAtom.class);
    public static final Type TxCFStyleAtom = new Type(PlaybackException.ERROR_CODE_DECODING_FORMAT_EXCEEDS_CAPABILITIES, null);
    public static final Type TxPFStyleAtom = new Type(PlaybackException.ERROR_CODE_DECODING_FORMAT_UNSUPPORTED, null);
    public static final Type TextRulerAtom = new Type(4006, TextRulerAtom.class);
    public static final Type TextBookmarkAtom = new Type(4007, null);
    public static final Type TextBytesAtom = new Type(4008, TextBytesAtom.class);
    public static final Type TxSIStyleAtom = new Type(4009, null);
    public static final Type TextSpecInfoAtom = new Type(4010, TextSpecInfoAtom.class);
    public static final Type DefaultRulerAtom = new Type(4011, null);
    public static final Type StyleTextProp9Atom = new Type(4012, StyleTextProp9Atom.class);
    public static final Type FontEntityAtom = new Type(4023, FontEntityAtom.class);
    public static final Type FontEmbeddedData = new Type(4024, null);
    public static final Type CString = new Type(4026, CString.class);
    public static final Type MetaFile = new Type(4033, null);
    public static final Type ExOleObjAtom = new Type(4035, ExOleObjAtom.class);
    public static final Type SrKinsoku = new Type(4040, null);
    public static final Type HandOut = new Type(4041, DummyPositionSensitiveRecordWithChildren.class);
    public static final Type ExEmbed = new Type(4044, ExEmbed.class);
    public static final Type ExEmbedAtom = new Type(4045, ExEmbedAtom.class);
    public static final Type ExLink = new Type(4046, null);
    public static final Type BookmarkEntityAtom = new Type(4048, null);
    public static final Type ExLinkAtom = new Type(4049, null);
    public static final Type SrKinsokuAtom = new Type(4050, null);
    public static final Type ExHyperlinkAtom = new Type(4051, ExHyperlinkAtom.class);
    public static final Type ExHyperlink = new Type(4055, ExHyperlink.class);
    public static final Type SlideNumberMCAtom = new Type(4056, null);
    public static final Type HeadersFooters = new Type(4057, HeadersFootersContainer.class);
    public static final Type HeadersFootersAtom = new Type(4058, HeadersFootersAtom.class);
    public static final Type TxInteractiveInfoAtom = new Type(4063, TxInteractiveInfoAtom.class);
    public static final Type CharFormatAtom = new Type(4066, null);
    public static final Type ParaFormatAtom = new Type(4067, null);
    public static final Type RecolorInfoAtom = new Type(4071, null);
    public static final Type ExQuickTimeMovie = new Type(4074, null);
    public static final Type ExQuickTimeMovieData = new Type(4075, null);
    public static final Type ExControl = new Type(4078, ExControl.class);
    public static final Type SlideListWithText = new Type(4080, SlideListWithText.class);
    public static final Type InteractiveInfo = new Type(4082, InteractiveInfo.class);
    public static final Type InteractiveInfoAtom = new Type(4083, InteractiveInfoAtom.class);
    public static final Type UserEditAtom = new Type(4085, UserEditAtom.class);
    public static final Type CurrentUserAtom = new Type(4086, null);
    public static final Type DateTimeMCAtom = new Type(4087, null);
    public static final Type GenericDateMCAtom = new Type(4088, null);
    public static final Type FooterMCAtom = new Type(4090, null);
    public static final Type ExControlAtom = new Type(4091, ExControlAtom.class);
    public static final Type ExMediaAtom = new Type(FragmentTransaction.TRANSIT_FRAGMENT_MATCH_ACTIVITY_OPEN, ExMediaAtom.class);
    public static final Type ExVideoContainer = new Type(4101, ExVideoContainer.class);
    public static final Type ExAviMovie = new Type(4102, ExAviMovie.class);
    public static final Type ExMCIMovie = new Type(4103, ExMCIMovie.class);
    public static final Type ExMIDIAudio = new Type(4109, null);
    public static final Type ExCDAudio = new Type(4110, null);
    public static final Type ExWAVAudioEmbedded = new Type(4111, null);
    public static final Type ExWAVAudioLink = new Type(4112, null);
    public static final Type ExOleObjStg = new Type(4113, ExOleObjStg.class);
    public static final Type ExCDAudioAtom = new Type(4114, null);
    public static final Type ExWAVAudioEmbeddedAtom = new Type(4115, null);
    public static final Type AnimationInfo = new Type(4116, AnimationInfo.class);
    public static final Type AnimationInfoAtom = new Type(4081, AnimationInfoAtom.class);
    public static final Type RTFDateTimeMCAtom = new Type(4117, null);
    public static final Type ProgTags = new Type(5000, DummyPositionSensitiveRecordWithChildren.class);
    public static final Type ProgStringTag = new Type(PlaybackException.ERROR_CODE_AUDIO_TRACK_INIT_FAILED, null);
    public static final Type ProgBinaryTag = new Type(PlaybackException.ERROR_CODE_AUDIO_TRACK_WRITE_FAILED, DummyPositionSensitiveRecordWithChildren.class);
    public static final Type BinaryTagData = new Type(5003, BinaryTagDataBlob.class);
    public static final Type PrpublicintOptions = new Type(PlaybackException.ERROR_CODE_DRM_UNSPECIFIED, null);
    public static final Type PersistPtrFullBlock = new Type(PlaybackException.ERROR_CODE_DRM_SCHEME_UNSUPPORTED, PersistPtrHolder.class);
    public static final Type PersistPtrIncrementalBlock = new Type(PlaybackException.ERROR_CODE_DRM_PROVISIONING_FAILED, PersistPtrHolder.class);
    public static final Type GScalingAtom = new Type(10001, null);
    public static final Type GRColorAtom = new Type(10002, null);
    public static final Type Comment2000 = new Type(12000, Comment2000.class);
    public static final Type Comment2000Atom = new Type(12001, Comment2000Atom.class);
    public static final Type Comment2000Summary = new Type(12004, null);
    public static final Type Comment2000SummaryAtom = new Type(12005, null);
    public static final Type DocumentEncryptionAtom = new Type(12052, DocumentEncryptionAtom.class);
    public static final Type OriginalMainMasterId = new Type(1052, null);
    public static final Type CompositeMasterId = new Type(1052, null);
    public static final Type RoundTripContentMasterInfo12 = new Type(1054, null);
    public static final Type RoundTripShapeId12 = new Type(1055, null);
    public static final Type RoundTripHFPlaceholder12 = new Type(1056, RoundTripHFPlaceholder12.class);
    public static final Type RoundTripContentMasterId = new Type(1058, null);
    public static final Type RoundTripOArtTextStyles12 = new Type(1059, null);
    public static final Type RoundTripShapeCheckSumForCustomLayouts12 = new Type(1062, null);
    public static final Type RoundTripNotesMasterTextStyles12 = new Type(1063, null);
    public static final Type RoundTripCustomTableStyles12 = new Type(1064, null);
    public static HashMap<Integer, String> typeToName = new HashMap<>();
    public static HashMap<Integer, Class<? extends Record>> typeToClass = new HashMap<>();

    public static class Type {
        public Class<? extends Record> handlingClass;
        public int typeID;

        public Type(int i10, Class<? extends Record> cls) {
            this.typeID = i10;
            this.handlingClass = cls;
        }
    }

    static {
        try {
            Field[] fields = RecordTypes.class.getFields();
            for (int i10 = 0; i10 < fields.length; i10++) {
                Object obj = fields[i10].get(null);
                if (obj instanceof Integer) {
                    typeToName.put((Integer) obj, fields[i10].getName());
                }
                if (obj instanceof Type) {
                    Type type = (Type) obj;
                    Class<? extends Record> cls = type.handlingClass;
                    Integer numValueOf = Integer.valueOf(type.typeID);
                    if (cls == null) {
                        cls = UnknownRecordPlaceholder.class;
                    }
                    typeToName.put(numValueOf, fields[i10].getName());
                    typeToClass.put(numValueOf, cls);
                }
            }
        } catch (IllegalAccessException unused) {
            throw new RuntimeException("Failed to initialize records types");
        }
    }

    public static Class<? extends Record> recordHandlingClass(int i10) {
        return typeToClass.get(Integer.valueOf(i10));
    }

    public static String recordName(int i10) {
        String str = typeToName.get(Integer.valueOf(i10));
        return str == null ? C0644w3.i("Unknown", i10) : str;
    }
}
