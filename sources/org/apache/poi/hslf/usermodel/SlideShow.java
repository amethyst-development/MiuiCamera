package org.apache.poi.hslf.usermodel;

import A.C0542c0;
import A.C0644w3;
import A.W;
import A.X;
import Mf.f;
import java.awt.Dimension;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Iterator;
import org.apache.poi.ddf.EscherBSERecord;
import org.apache.poi.ddf.EscherContainerRecord;
import org.apache.poi.ddf.EscherRecord;
import org.apache.poi.hslf.HSLFSlideShow;
import org.apache.poi.hslf.exceptions.CorruptPowerPointFileException;
import org.apache.poi.hslf.exceptions.HSLFException;
import org.apache.poi.hslf.model.HeadersFooters;
import org.apache.poi.hslf.model.Hyperlink;
import org.apache.poi.hslf.model.Notes;
import org.apache.poi.hslf.model.PPFont;
import org.apache.poi.hslf.model.Shape;
import org.apache.poi.hslf.model.Slide;
import org.apache.poi.hslf.model.SlideMaster;
import org.apache.poi.hslf.model.TitleMaster;
import org.apache.poi.hslf.record.Document;
import org.apache.poi.hslf.record.DocumentAtom;
import org.apache.poi.hslf.record.ExAviMovie;
import org.apache.poi.hslf.record.ExControl;
import org.apache.poi.hslf.record.ExHyperlink;
import org.apache.poi.hslf.record.ExMCIMovie;
import org.apache.poi.hslf.record.ExObjList;
import org.apache.poi.hslf.record.ExObjListAtom;
import org.apache.poi.hslf.record.ExOleObjAtom;
import org.apache.poi.hslf.record.ExVideoContainer;
import org.apache.poi.hslf.record.FontCollection;
import org.apache.poi.hslf.record.FontEntityAtom;
import org.apache.poi.hslf.record.HeadersFootersContainer;
import org.apache.poi.hslf.record.MainMaster;
import org.apache.poi.hslf.record.PersistPtrHolder;
import org.apache.poi.hslf.record.PositionDependentRecord;
import org.apache.poi.hslf.record.PositionDependentRecordContainer;
import org.apache.poi.hslf.record.Record;
import org.apache.poi.hslf.record.RecordContainer;
import org.apache.poi.hslf.record.RecordTypes;
import org.apache.poi.hslf.record.SlideListWithText;
import org.apache.poi.hslf.record.SlidePersistAtom;
import org.apache.poi.hslf.record.UserEditAtom;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;

/* JADX INFO: loaded from: classes7.dex */
public final class SlideShow {
    private Document _documentRecord;
    private FontCollection _fonts;
    private HSLFSlideShow _hslfSlideShow;
    private SlideMaster[] _masters;
    private Record[] _mostRecentCoreRecords;
    private Notes[] _notes;
    private Record[] _records;
    private Hashtable<Integer, Integer> _sheetIdToCoreRecordsLookup;
    private Slide[] _slides;
    private TitleMaster[] _titleMasters;
    private POILogger logger;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public SlideShow(HSLFSlideShow hSLFSlideShow) {
        this.logger = POILogFactory.getLogger(SlideShow.class);
        this._hslfSlideShow = hSLFSlideShow;
        Record[] records = hSLFSlideShow.getRecords();
        this._records = records;
        for (Record record : records) {
            if (record instanceof RecordContainer) {
                RecordContainer.handleParentAwareRecords((RecordContainer) record);
            }
        }
        findMostRecentCoreRecords();
        buildSlidesAndNotes();
    }

    private void buildSlidesAndNotes() {
        org.apache.poi.hslf.record.Notes[] notesArr;
        org.apache.poi.hslf.record.Slide[] slideArr;
        Notes notes;
        Document document = this._documentRecord;
        if (document == null) {
            throw new CorruptPowerPointFileException("The PowerPoint file didn't contain a Document Record in its PersistPtr blocks. It is probably corrupt.");
        }
        SlideListWithText masterSlideListWithText = document.getMasterSlideListWithText();
        SlideListWithText slideSlideListWithText = this._documentRecord.getSlideSlideListWithText();
        SlideListWithText notesSlideListWithText = this._documentRecord.getNotesSlideListWithText();
        int i10 = 0;
        if (masterSlideListWithText != null) {
            SlideListWithText.SlideAtomsSet[] slideAtomsSets = masterSlideListWithText.getSlideAtomsSets();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (int i11 = 0; i11 < slideAtomsSets.length; i11++) {
                Record coreRecordForSAS = getCoreRecordForSAS(slideAtomsSets[i11]);
                int slideIdentifier = slideAtomsSets[i11].getSlidePersistAtom().getSlideIdentifier();
                if (coreRecordForSAS instanceof org.apache.poi.hslf.record.Slide) {
                    TitleMaster titleMaster = new TitleMaster((org.apache.poi.hslf.record.Slide) coreRecordForSAS, slideIdentifier);
                    titleMaster.setSlideShow(this);
                    arrayList2.add(titleMaster);
                } else if (coreRecordForSAS instanceof MainMaster) {
                    SlideMaster slideMaster = new SlideMaster((MainMaster) coreRecordForSAS, slideIdentifier);
                    slideMaster.setSlideShow(this);
                    arrayList.add(slideMaster);
                }
            }
            SlideMaster[] slideMasterArr = new SlideMaster[arrayList.size()];
            this._masters = slideMasterArr;
            arrayList.toArray(slideMasterArr);
            TitleMaster[] titleMasterArr = new TitleMaster[arrayList2.size()];
            this._titleMasters = titleMasterArr;
            arrayList2.toArray(titleMasterArr);
        }
        Hashtable hashtable = new Hashtable();
        if (notesSlideListWithText == null) {
            notesArr = new org.apache.poi.hslf.record.Notes[0];
        } else {
            SlideListWithText.SlideAtomsSet[] slideAtomsSets2 = notesSlideListWithText.getSlideAtomsSets();
            ArrayList arrayList3 = new ArrayList();
            for (int i12 = 0; i12 < slideAtomsSets2.length; i12++) {
                Record coreRecordForSAS2 = getCoreRecordForSAS(slideAtomsSets2[i12]);
                if (coreRecordForSAS2 instanceof org.apache.poi.hslf.record.Notes) {
                    arrayList3.add((org.apache.poi.hslf.record.Notes) coreRecordForSAS2);
                    hashtable.put(Integer.valueOf(slideAtomsSets2[i12].getSlidePersistAtom().getSlideIdentifier()), Integer.valueOf(i12));
                } else {
                    POILogger pOILogger = this.logger;
                    StringBuilder sbG = f.g(i12, "A Notes SlideAtomSet at ", " said its record was at refID ");
                    sbG.append(slideAtomsSets2[i12].getSlidePersistAtom().getRefID());
                    sbG.append(", but that was actually a ");
                    sbG.append(coreRecordForSAS2);
                    pOILogger.log(7, sbG.toString());
                }
            }
            notesArr = (org.apache.poi.hslf.record.Notes[]) arrayList3.toArray(new org.apache.poi.hslf.record.Notes[arrayList3.size()]);
        }
        SlideListWithText.SlideAtomsSet[] slideAtomsSets3 = new SlideListWithText.SlideAtomsSet[0];
        if (slideSlideListWithText == null) {
            slideArr = new org.apache.poi.hslf.record.Slide[0];
        } else {
            slideAtomsSets3 = slideSlideListWithText.getSlideAtomsSets();
            slideArr = new org.apache.poi.hslf.record.Slide[slideAtomsSets3.length];
            for (int i13 = 0; i13 < slideAtomsSets3.length; i13++) {
                Record coreRecordForSAS3 = getCoreRecordForSAS(slideAtomsSets3[i13]);
                if (coreRecordForSAS3 instanceof org.apache.poi.hslf.record.Slide) {
                    slideArr[i13] = (org.apache.poi.hslf.record.Slide) coreRecordForSAS3;
                } else {
                    POILogger pOILogger2 = this.logger;
                    StringBuilder sbG2 = f.g(i13, "A Slide SlideAtomSet at ", " said its record was at refID ");
                    sbG2.append(slideAtomsSets3[i13].getSlidePersistAtom().getRefID());
                    sbG2.append(", but that was actually a ");
                    sbG2.append(coreRecordForSAS3);
                    pOILogger2.log(7, sbG2.toString());
                }
            }
        }
        this._notes = new Notes[notesArr.length];
        int i14 = 0;
        while (true) {
            Notes[] notesArr2 = this._notes;
            if (i14 >= notesArr2.length) {
                break;
            }
            notesArr2[i14] = new Notes(notesArr[i14]);
            this._notes[i14].setSlideShow(this);
            i14++;
        }
        this._slides = new Slide[slideArr.length];
        while (i10 < this._slides.length) {
            SlideListWithText.SlideAtomsSet slideAtomsSet = slideAtomsSets3[i10];
            int slideIdentifier2 = slideAtomsSet.getSlidePersistAtom().getSlideIdentifier();
            int notesID = slideArr[i10].getSlideAtom().getNotesID();
            if (notesID == 0) {
                notes = null;
            } else {
                Integer num = (Integer) hashtable.get(Integer.valueOf(notesID));
                if (num != null) {
                    notes = this._notes[num.intValue()];
                } else {
                    W.k("Notes not found for noteId=", notesID, this.logger, 7);
                    notes = null;
                }
            }
            int i15 = i10 + 1;
            this._slides[i10] = new Slide(slideArr[i10], notes, slideAtomsSet, slideIdentifier2, i15);
            this._slides[i10].setSlideShow(this);
            i10 = i15;
        }
    }

    private void findMostRecentCoreRecords() {
        Hashtable hashtable = new Hashtable();
        int i10 = 0;
        int i11 = 0;
        while (true) {
            Record[] recordArr = this._records;
            if (i11 >= recordArr.length) {
                break;
            }
            Record record = recordArr[i11];
            if (record instanceof PersistPtrHolder) {
                PersistPtrHolder persistPtrHolder = (PersistPtrHolder) record;
                int[] knownSlideIDs = persistPtrHolder.getKnownSlideIDs();
                for (int i12 : knownSlideIDs) {
                    Integer numValueOf = Integer.valueOf(i12);
                    if (hashtable.containsKey(numValueOf)) {
                        hashtable.remove(numValueOf);
                    }
                }
                Hashtable<Integer, Integer> slideLocationsLookup = persistPtrHolder.getSlideLocationsLookup();
                for (int i13 : knownSlideIDs) {
                    Integer numValueOf2 = Integer.valueOf(i13);
                    hashtable.put(numValueOf2, slideLocationsLookup.get(numValueOf2));
                }
            }
            i11++;
        }
        this._mostRecentCoreRecords = new Record[hashtable.size()];
        this._sheetIdToCoreRecordsLookup = new Hashtable<>();
        int length = this._mostRecentCoreRecords.length;
        int[] iArr = new int[length];
        Enumeration enumerationKeys = hashtable.keys();
        for (int i14 = 0; i14 < length; i14++) {
            iArr[i14] = ((Integer) enumerationKeys.nextElement()).intValue();
        }
        Arrays.sort(iArr);
        for (int i15 = 0; i15 < length; i15++) {
            this._sheetIdToCoreRecordsLookup.put(Integer.valueOf(iArr[i15]), Integer.valueOf(i15));
        }
        int i16 = 0;
        while (true) {
            Object[] objArr = this._records;
            if (i16 >= objArr.length) {
                break;
            }
            Object obj = objArr[i16];
            if (obj instanceof PositionDependentRecord) {
                PositionDependentRecord positionDependentRecord = (PositionDependentRecord) obj;
                Integer numValueOf3 = Integer.valueOf(positionDependentRecord.getLastOnDiskOffset());
                for (int i17 = 0; i17 < length; i17++) {
                    int i18 = iArr[i17];
                    Integer numValueOf4 = Integer.valueOf(i18);
                    if (((Integer) hashtable.get(numValueOf4)).equals(numValueOf3)) {
                        int iIntValue = this._sheetIdToCoreRecordsLookup.get(numValueOf4).intValue();
                        if (positionDependentRecord instanceof PositionDependentRecordContainer) {
                            ((PositionDependentRecordContainer) this._records[i16]).setSheetId(i18);
                        }
                        this._mostRecentCoreRecords[iIntValue] = this._records[i16];
                    }
                }
            }
            i16++;
        }
        while (true) {
            Record[] recordArr2 = this._mostRecentCoreRecords;
            if (i10 >= recordArr2.length) {
                return;
            }
            Record record2 = recordArr2[i10];
            if (record2 != null && record2.getRecordType() == RecordTypes.Document.typeID) {
                Document document = (Document) this._mostRecentCoreRecords[i10];
                this._documentRecord = document;
                this._fonts = document.getEnvironment().getFontCollection();
            }
            i10++;
        }
    }

    private Record getCoreRecordForRefID(int i10) {
        Integer num = this._sheetIdToCoreRecordsLookup.get(Integer.valueOf(i10));
        if (num != null) {
            return this._mostRecentCoreRecords[num.intValue()];
        }
        W.k("We tried to look up a reference to a core record, but there was no core ID for reference ID ", i10, this.logger, 7);
        return null;
    }

    private Record getCoreRecordForSAS(SlideListWithText.SlideAtomsSet slideAtomsSet) {
        return getCoreRecordForRefID(slideAtomsSet.getSlidePersistAtom().getRefID());
    }

    public int addControl(String str, String str2) {
        ExObjList exObjList = (ExObjList) this._documentRecord.findFirstOfType(RecordTypes.ExObjList.typeID);
        if (exObjList == null) {
            exObjList = new ExObjList();
            Document document = this._documentRecord;
            document.addChildAfter(exObjList, document.getDocumentAtom());
        }
        ExObjListAtom exObjListAtom = exObjList.getExObjListAtom();
        int objectIDSeed = ((int) exObjListAtom.getObjectIDSeed()) + 1;
        exObjListAtom.setObjectIDSeed(objectIDSeed);
        ExControl exControl = new ExControl();
        ExOleObjAtom exOleObjAtom = exControl.getExOleObjAtom();
        exOleObjAtom.setObjID(objectIDSeed);
        exOleObjAtom.setDrawAspect(1);
        exOleObjAtom.setType(2);
        exOleObjAtom.setSubType(0);
        exControl.setProgId(str2);
        exControl.setMenuName(str);
        exControl.setClipboardName(str);
        exObjList.addChildAfter(exControl, exObjListAtom);
        return objectIDSeed;
    }

    public int addFont(PPFont pPFont) {
        FontCollection fontCollection = getDocumentRecord().getEnvironment().getFontCollection();
        int fontIndex = fontCollection.getFontIndex(pPFont.getFontName());
        return fontIndex == -1 ? fontCollection.addFont(pPFont.getFontName(), pPFont.getCharSet(), pPFont.getFontFlags(), pPFont.getFontType(), pPFont.getPitchAndFamily()) : fontIndex;
    }

    public int addHyperlink(Hyperlink hyperlink) {
        ExObjList exObjList = (ExObjList) this._documentRecord.findFirstOfType(RecordTypes.ExObjList.typeID);
        if (exObjList == null) {
            exObjList = new ExObjList();
            Document document = this._documentRecord;
            document.addChildAfter(exObjList, document.getDocumentAtom());
        }
        ExObjListAtom exObjListAtom = exObjList.getExObjListAtom();
        int objectIDSeed = ((int) exObjListAtom.getObjectIDSeed()) + 1;
        exObjListAtom.setObjectIDSeed(objectIDSeed);
        ExHyperlink exHyperlink = new ExHyperlink();
        exHyperlink.getExHyperlinkAtom().setNumber(objectIDSeed);
        if (hyperlink.getType() == 7) {
            exHyperlink.setLinkURL(hyperlink.getAddress(), 48);
        } else {
            exHyperlink.setLinkURL(hyperlink.getAddress());
        }
        exHyperlink.setLinkTitle(hyperlink.getTitle());
        exObjList.addChildAfter(exHyperlink, exObjListAtom);
        hyperlink.setId(objectIDSeed);
        return objectIDSeed;
    }

    public int addMovie(String str, int i10) {
        ExMCIMovie exMCIMovie;
        ExObjList exObjList = (ExObjList) this._documentRecord.findFirstOfType(RecordTypes.ExObjList.typeID);
        if (exObjList == null) {
            exObjList = new ExObjList();
            Document document = this._documentRecord;
            document.addChildAfter(exObjList, document.getDocumentAtom());
        }
        ExObjListAtom exObjListAtom = exObjList.getExObjListAtom();
        int objectIDSeed = ((int) exObjListAtom.getObjectIDSeed()) + 1;
        exObjListAtom.setObjectIDSeed(objectIDSeed);
        if (i10 == 1) {
            exMCIMovie = new ExMCIMovie();
        } else {
            if (i10 != 2) {
                throw new IllegalArgumentException(C0644w3.i("Unsupported Movie: ", i10));
            }
            exMCIMovie = new ExAviMovie();
        }
        exObjList.appendChildRecord(exMCIMovie);
        ExVideoContainer exVideo = exMCIMovie.getExVideo();
        exVideo.getExMediaAtom().setObjectId(objectIDSeed);
        exVideo.getExMediaAtom().setMask(15204352);
        exVideo.getPathAtom().setText(str);
        return objectIDSeed;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int addPicture(byte[] bArr, int i10) throws IOException {
        byte[] checksum = PictureData.getChecksum(bArr);
        EscherContainerRecord dggContainer = this._documentRecord.getPPDrawingGroup().getDggContainer();
        EscherContainerRecord escherContainerRecord = (EscherContainerRecord) Shape.getEscherChild(dggContainer, -4095);
        if (escherContainerRecord == null) {
            escherContainerRecord = new EscherContainerRecord();
            escherContainerRecord.setRecordId(EscherContainerRecord.BSTORE_CONTAINER);
            dggContainer.addChildBefore(escherContainerRecord, -4085);
        } else {
            Iterator<EscherRecord> childIterator = escherContainerRecord.getChildIterator();
            int i11 = 0;
            while (childIterator.hasNext()) {
                if (Arrays.equals(((EscherBSERecord) childIterator.next()).getUid(), checksum)) {
                    return i11 + 1;
                }
                i11++;
            }
        }
        PictureData pictureDataCreate = PictureData.create(i10);
        pictureDataCreate.setData(bArr);
        int iAddPicture = this._hslfSlideShow.addPicture(pictureDataCreate);
        EscherBSERecord escherBSERecord = new EscherBSERecord();
        escherBSERecord.setRecordId(EscherBSERecord.RECORD_ID);
        escherBSERecord.setOptions((short) ((i10 << 4) | 2));
        escherBSERecord.setSize(pictureDataCreate.getRawData().length + 8);
        escherBSERecord.setUid(checksum);
        byte b = (byte) i10;
        escherBSERecord.setBlipTypeMacOS(b);
        escherBSERecord.setBlipTypeWin32(b);
        if (i10 == 2 || i10 == 3) {
            escherBSERecord.setBlipTypeMacOS((byte) 4);
        } else if (i10 == 4) {
            escherBSERecord.setBlipTypeWin32((byte) 3);
        }
        escherBSERecord.setRef(0);
        escherBSERecord.setOffset(iAddPicture);
        escherBSERecord.setRemainingData(new byte[0]);
        escherContainerRecord.addChildRecord(escherBSERecord);
        int size = escherContainerRecord.getChildRecords().size();
        escherContainerRecord.setOptions((short) ((size << 4) | 15));
        return size;
    }

    public Slide createSlide() {
        SlideListWithText slideSlideListWithText = this._documentRecord.getSlideSlideListWithText();
        if (slideSlideListWithText == null) {
            slideSlideListWithText = new SlideListWithText();
            slideSlideListWithText.setInstance(0);
            this._documentRecord.addSlideListWithText(slideSlideListWithText);
        }
        UserEditAtom userEditAtom = null;
        SlidePersistAtom slidePersistAtom = null;
        for (SlideListWithText.SlideAtomsSet slideAtomsSet : slideSlideListWithText.getSlideAtomsSets()) {
            SlidePersistAtom slidePersistAtom2 = slideAtomsSet.getSlidePersistAtom();
            if (slidePersistAtom2.getSlideIdentifier() >= 0) {
                if (slidePersistAtom == null) {
                    slidePersistAtom = slidePersistAtom2;
                }
                if (slidePersistAtom.getSlideIdentifier() < slidePersistAtom2.getSlideIdentifier()) {
                    slidePersistAtom = slidePersistAtom2;
                }
            }
        }
        SlidePersistAtom slidePersistAtom3 = new SlidePersistAtom();
        slidePersistAtom3.setSlideIdentifier(slidePersistAtom == null ? 256 : slidePersistAtom.getSlideIdentifier() + 1);
        slideSlideListWithText.addSlidePersistAtom(slidePersistAtom3);
        Slide slide = new Slide(slidePersistAtom3.getSlideIdentifier(), slidePersistAtom3.getRefID(), this._slides.length + 1);
        slide.setSlideShow(this);
        slide.onCreate();
        Slide[] slideArr = this._slides;
        Slide[] slideArr2 = new Slide[slideArr.length + 1];
        System.arraycopy(slideArr, 0, slideArr2, 0, slideArr.length);
        slideArr2[this._slides.length] = slide;
        this._slides = slideArr2;
        this.logger.log(3, "Added slide " + this._slides.length + " with ref " + slidePersistAtom3.getRefID() + " and identifier " + slidePersistAtom3.getSlideIdentifier());
        org.apache.poi.hslf.record.Slide slideRecord = slide.getSlideRecord();
        int iAppendRootLevelRecord = this._hslfSlideShow.appendRootLevelRecord(slideRecord);
        this._records = this._hslfSlideShow.getRecords();
        int i10 = 0;
        int i11 = 0;
        int size = 0;
        PersistPtrHolder persistPtrHolder = null;
        while (true) {
            Record[] recordArr = this._records;
            if (i10 >= recordArr.length) {
                int maxPersistWritten = userEditAtom.getMaxPersistWritten() + 1;
                slidePersistAtom3.setRefID(maxPersistWritten);
                slideRecord.setSheetId(maxPersistWritten);
                userEditAtom.setLastViewType((short) 1);
                userEditAtom.setMaxPersistWritten(maxPersistWritten);
                slideRecord.setLastOnDiskOffset(i11);
                persistPtrHolder.addSlideLookup(slidePersistAtom3.getRefID(), i11);
                W.k("New slide ended up at ", i11, this.logger, 3);
                slide.setMasterSheet(this._masters[0]);
                return slide;
            }
            Record record = recordArr[i10];
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                record.writeOut(byteArrayOutputStream);
                persistPtrHolder = this._records[i10].getRecordType() == ((long) RecordTypes.PersistPtrIncrementalBlock.typeID) ? (PersistPtrHolder) this._records[i10] : persistPtrHolder;
                SlidePersistAtom slidePersistAtom4 = slidePersistAtom3;
                if (this._records[i10].getRecordType() == RecordTypes.UserEditAtom.typeID) {
                    userEditAtom = (UserEditAtom) this._records[i10];
                }
                if (i10 == iAppendRootLevelRecord) {
                    i11 = size;
                }
                size += byteArrayOutputStream.size();
                i10++;
                slidePersistAtom3 = slidePersistAtom4;
            } catch (IOException e) {
                throw new HSLFException(e);
            }
        }
    }

    public Document getDocumentRecord() {
        return this._documentRecord;
    }

    public ObjectData[] getEmbeddedObjects() {
        return this._hslfSlideShow.getEmbeddedObjects();
    }

    public PPFont getFont(int i10) {
        for (Record record : getDocumentRecord().getEnvironment().getFontCollection().getChildRecords()) {
            if (record instanceof FontEntityAtom) {
                FontEntityAtom fontEntityAtom = (FontEntityAtom) record;
                if (fontEntityAtom.getFontIndex() == i10) {
                    return new PPFont(fontEntityAtom);
                }
            }
        }
        return null;
    }

    public FontCollection getFontCollection() {
        return this._fonts;
    }

    public Record[] getMostRecentCoreRecords() {
        return this._mostRecentCoreRecords;
    }

    public Notes[] getNotes() {
        return this._notes;
    }

    public HeadersFooters getNotesHeadersFooters() {
        HeadersFootersContainer headersFootersContainer;
        boolean z4;
        boolean zEquals = "___PPT12".equals(getSlidesMasters()[0].getProgrammableTag());
        Record[] childRecords = this._documentRecord.getChildRecords();
        int i10 = 0;
        while (true) {
            if (i10 >= childRecords.length) {
                headersFootersContainer = null;
                break;
            }
            Record record = childRecords[i10];
            if ((record instanceof HeadersFootersContainer) && ((HeadersFootersContainer) record).getOptions() == 79) {
                headersFootersContainer = (HeadersFootersContainer) childRecords[i10];
                break;
            }
            i10++;
        }
        if (headersFootersContainer == null) {
            headersFootersContainer = new HeadersFootersContainer((short) 79);
            z4 = true;
        } else {
            z4 = false;
        }
        if (zEquals) {
            Notes[] notesArr = this._notes;
            if (notesArr.length > 0) {
                return new HeadersFooters(headersFootersContainer, notesArr[0], z4, zEquals);
            }
        }
        return new HeadersFooters(headersFootersContainer, this, z4, zEquals);
    }

    public int getNumberOfFonts() {
        return getDocumentRecord().getEnvironment().getFontCollection().getNumberOfFonts();
    }

    public Dimension getPageSize() {
        DocumentAtom documentAtom = this._documentRecord.getDocumentAtom();
        return new Dimension((((int) documentAtom.getSlideSizeX()) * 72) / Shape.MASTER_DPI, (((int) documentAtom.getSlideSizeY()) * 72) / Shape.MASTER_DPI);
    }

    public PictureData[] getPictureData() {
        return this._hslfSlideShow.getPictures();
    }

    public HeadersFooters getSlideHeadersFooters() {
        HeadersFootersContainer headersFootersContainer;
        boolean z4 = false;
        boolean zEquals = "___PPT12".equals(getSlidesMasters()[0].getProgrammableTag());
        Record[] childRecords = this._documentRecord.getChildRecords();
        int i10 = 0;
        while (true) {
            if (i10 >= childRecords.length) {
                headersFootersContainer = null;
                break;
            }
            Record record = childRecords[i10];
            if ((record instanceof HeadersFootersContainer) && ((HeadersFootersContainer) record).getOptions() == 63) {
                headersFootersContainer = (HeadersFootersContainer) childRecords[i10];
                break;
            }
            i10++;
        }
        if (headersFootersContainer == null) {
            headersFootersContainer = new HeadersFootersContainer((short) 63);
            z4 = true;
        }
        return new HeadersFooters(headersFootersContainer, this, z4, zEquals);
    }

    public Slide[] getSlides() {
        return this._slides;
    }

    public SlideMaster[] getSlidesMasters() {
        return this._masters;
    }

    public SoundData[] getSoundData() {
        return SoundData.find(this._documentRecord);
    }

    public TitleMaster[] getTitleMasters() {
        return this._titleMasters;
    }

    public Slide removeSlide(int i10) {
        int notesID;
        int length = this._slides.length - 1;
        if (i10 < 0 || i10 > length) {
            throw new IllegalArgumentException(X.g(i10, length, "Slide index (", ") is out of range (0..", ")"));
        }
        SlideListWithText slideSlideListWithText = this._documentRecord.getSlideSlideListWithText();
        SlideListWithText.SlideAtomsSet[] slideAtomsSets = slideSlideListWithText.getSlideAtomsSets();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (Notes notes : getNotes()) {
            arrayList4.add(notes);
        }
        Slide slide = null;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            Slide[] slideArr = this._slides;
            if (i11 >= slideArr.length) {
                break;
            }
            if (i11 != i10) {
                arrayList3.add(slideArr[i11]);
                arrayList2.add(slideAtomsSets[i11]);
                this._slides[i11].setSlideNumber(i12);
                arrayList.add(slideAtomsSets[i11].getSlidePersistAtom());
                arrayList.addAll(Arrays.asList(slideAtomsSets[i11].getSlideRecords()));
                i12++;
            } else {
                slide = slideArr[i11];
                arrayList4.remove(slide.getNotesSheet());
            }
            i11++;
        }
        if (arrayList2.size() == 0) {
            this._documentRecord.removeSlideListWithText(slideSlideListWithText);
        } else {
            slideSlideListWithText.setSlideAtomsSets((SlideListWithText.SlideAtomsSet[]) arrayList2.toArray(new SlideListWithText.SlideAtomsSet[arrayList2.size()]));
            slideSlideListWithText.setChildRecord((Record[]) arrayList.toArray(new Record[arrayList.size()]));
        }
        this._slides = (Slide[]) arrayList3.toArray(new Slide[arrayList3.size()]);
        if (slide != null && (notesID = slide.getSlideRecord().getSlideAtom().getNotesID()) != 0) {
            SlideListWithText notesSlideListWithText = this._documentRecord.getNotesSlideListWithText();
            ArrayList arrayList5 = new ArrayList();
            ArrayList arrayList6 = new ArrayList();
            for (SlideListWithText.SlideAtomsSet slideAtomsSet : notesSlideListWithText.getSlideAtomsSets()) {
                if (slideAtomsSet.getSlidePersistAtom().getSlideIdentifier() != notesID) {
                    arrayList6.add(slideAtomsSet);
                    arrayList5.add(slideAtomsSet.getSlidePersistAtom());
                    if (slideAtomsSet.getSlideRecords() != null) {
                        arrayList5.addAll(Arrays.asList(slideAtomsSet.getSlideRecords()));
                    }
                }
            }
            if (arrayList6.size() == 0) {
                this._documentRecord.removeSlideListWithText(notesSlideListWithText);
            } else {
                notesSlideListWithText.setSlideAtomsSets((SlideListWithText.SlideAtomsSet[]) arrayList6.toArray(new SlideListWithText.SlideAtomsSet[arrayList6.size()]));
                notesSlideListWithText.setChildRecord((Record[]) arrayList5.toArray(new Record[arrayList5.size()]));
            }
        }
        this._notes = (Notes[]) arrayList4.toArray(new Notes[arrayList4.size()]);
        return slide;
    }

    public void reorderSlide(int i10, int i11) {
        if (i10 < 1 || i11 < 1) {
            throw new IllegalArgumentException("Old and new slide numbers must be greater than 0");
        }
        Slide[] slideArr = this._slides;
        if (i10 > slideArr.length || i11 > slideArr.length) {
            throw new IllegalArgumentException(C0542c0.k(new StringBuilder("Old and new slide numbers must not exceed the number of slides ("), ")", this._slides.length));
        }
        SlideListWithText slideSlideListWithText = this._documentRecord.getSlideSlideListWithText();
        SlideListWithText.SlideAtomsSet[] slideAtomsSets = slideSlideListWithText.getSlideAtomsSets();
        int i12 = i10 - 1;
        SlideListWithText.SlideAtomsSet slideAtomsSet = slideAtomsSets[i12];
        int i13 = i11 - 1;
        slideAtomsSets[i12] = slideAtomsSets[i13];
        slideAtomsSets[i13] = slideAtomsSet;
        ArrayList arrayList = new ArrayList();
        int i14 = 0;
        while (i14 < slideAtomsSets.length) {
            arrayList.add(slideAtomsSets[i14].getSlidePersistAtom());
            for (Record record : slideAtomsSets[i14].getSlideRecords()) {
                arrayList.add(record);
            }
            Slide slide = this._slides[i14];
            i14++;
            slide.setSlideNumber(i14);
        }
        slideSlideListWithText.setChildRecord((Record[]) arrayList.toArray(new Record[arrayList.size()]));
    }

    public void setPageSize(Dimension dimension) {
        DocumentAtom documentAtom = this._documentRecord.getDocumentAtom();
        documentAtom.setSlideSizeX((dimension.width * Shape.MASTER_DPI) / 72);
        documentAtom.setSlideSizeY((dimension.height * Shape.MASTER_DPI) / 72);
    }

    public void write(OutputStream outputStream) throws IOException {
        this._hslfSlideShow.write(outputStream);
    }

    public SlideShow() {
        this(HSLFSlideShow.create());
    }

    public SlideShow(InputStream inputStream) throws IOException {
        this(new HSLFSlideShow(inputStream));
    }

    public int addPicture(File file, int i10) throws Throwable {
        byte[] bArr = new byte[(int) file.length()];
        FileInputStream fileInputStream = null;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(file);
            try {
                fileInputStream2.read(bArr);
                fileInputStream2.close();
                return addPicture(bArr, i10);
            } catch (Throwable th2) {
                th = th2;
                fileInputStream = fileInputStream2;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
