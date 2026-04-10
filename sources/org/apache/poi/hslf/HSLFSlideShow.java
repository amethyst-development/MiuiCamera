package org.apache.poi.hslf;

import A.C0644w3;
import A.W;
import A3.H2;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import org.apache.poi.POIDocument;
import org.apache.poi.hslf.dev.PPTXMLDump;
import org.apache.poi.hslf.exceptions.CorruptPowerPointFileException;
import org.apache.poi.hslf.exceptions.EncryptedPowerPointFileException;
import org.apache.poi.hslf.exceptions.HSLFException;
import org.apache.poi.hslf.record.CurrentUserAtom;
import org.apache.poi.hslf.record.ExOleObjStg;
import org.apache.poi.hslf.record.PersistPtrHolder;
import org.apache.poi.hslf.record.PersistRecord;
import org.apache.poi.hslf.record.PositionDependentRecord;
import org.apache.poi.hslf.record.Record;
import org.apache.poi.hslf.record.RecordTypes;
import org.apache.poi.hslf.record.UserEditAtom;
import org.apache.poi.hslf.usermodel.ObjectData;
import org.apache.poi.hslf.usermodel.PictureData;
import org.apache.poi.poifs.filesystem.DirectoryNode;
import org.apache.poi.poifs.filesystem.DocumentEntry;
import org.apache.poi.poifs.filesystem.NPOIFSFileSystem;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.util.LittleEndian;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;

/* JADX INFO: loaded from: classes7.dex */
public final class HSLFSlideShow extends POIDocument {
    private byte[] _docstream;
    private ObjectData[] _objects;
    private List<PictureData> _pictures;
    private Record[] _records;
    private CurrentUserAtom currentUser;
    private POILogger logger;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public HSLFSlideShow(String str) throws IOException {
        this(new FileInputStream(str));
    }

    private void buildRecords() {
        this._records = read(this._docstream, (int) this.currentUser.getCurrentEditOffset());
    }

    public static final HSLFSlideShow create() {
        InputStream resourceAsStream = HSLFSlideShow.class.getResourceAsStream("data/empty.ppt");
        if (resourceAsStream == null) {
            throw new RuntimeException("Missing resource 'empty.ppt'");
        }
        try {
            return new HSLFSlideShow(resourceAsStream);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v3, resolved type: org.apache.poi.hslf.record.Record[] */
    /* JADX WARN: Multi-variable type inference failed */
    private Record[] read(byte[] bArr, int i10) {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        while (i10 != 0) {
            UserEditAtom userEditAtom = (UserEditAtom) Record.buildRecordAtOffset(bArr, i10);
            arrayList.add(Integer.valueOf(i10));
            int persistPointersOffset = userEditAtom.getPersistPointersOffset();
            PersistPtrHolder persistPtrHolder = (PersistPtrHolder) Record.buildRecordAtOffset(bArr, persistPointersOffset);
            arrayList.add(Integer.valueOf(persistPointersOffset));
            Hashtable<Integer, Integer> slideLocationsLookup = persistPtrHolder.getSlideLocationsLookup();
            for (Integer num : slideLocationsLookup.keySet()) {
                Integer num2 = slideLocationsLookup.get(num);
                arrayList.add(num2);
                map.put(num2, num);
            }
            i10 = userEditAtom.getLastUserEditAtomOffset();
        }
        Integer[] numArr = (Integer[]) arrayList.toArray(new Integer[arrayList.size()]);
        Arrays.sort(numArr);
        Record[] recordArr = new Record[arrayList.size()];
        for (int i11 = 0; i11 < numArr.length; i11++) {
            Integer num3 = numArr[i11];
            Object objBuildRecordAtOffset = Record.buildRecordAtOffset(bArr, num3.intValue());
            recordArr[i11] = objBuildRecordAtOffset;
            if (objBuildRecordAtOffset instanceof PersistRecord) {
                ((PersistRecord) objBuildRecordAtOffset).setPersistId(((Integer) map.get(num3)).intValue());
            }
        }
        return recordArr;
    }

    private void readCurrentUserStream() {
        try {
            this.currentUser = new CurrentUserAtom(this.directory);
        } catch (IOException e) {
            this.logger.log(7, "Error finding Current User Atom:\n" + e);
            this.currentUser = new CurrentUserAtom();
        }
    }

    private void readOtherStreams() {
    }

    private void readPictures() throws IOException {
        this._pictures = new ArrayList();
        try {
            int size = ((DocumentEntry) this.directory.getEntry(PPTXMLDump.PICTURES_ENTRY)).getSize();
            byte[] bArr = new byte[size];
            this.directory.createDocumentInputStream(PPTXMLDump.PICTURES_ENTRY).read(bArr);
            int i10 = 0;
            while (i10 <= size - 8) {
                LittleEndian.getUShort(bArr, i10);
                int uShort = LittleEndian.getUShort(bArr, i10 + 2);
                int i11 = LittleEndian.getInt(bArr, i10 + 4);
                int i12 = i10 + 8;
                if (uShort != 61447 && (uShort < 61464 || uShort > 61719)) {
                    return;
                }
                if (i11 < 0) {
                    throw new CorruptPowerPointFileException("The file contains a picture, at position " + this._pictures.size() + ", which has a negatively sized data length, so we can't trust any of the picture data");
                }
                if (uShort == 0) {
                    this.logger.log(7, "Problem reading picture: Invalid image type 0, on picture with length " + i11 + ".\nYou document will probably become corrupted if you save it!");
                    W.k("", i12, this.logger, 7);
                } else {
                    try {
                        PictureData pictureDataCreate = PictureData.create(uShort - RecordTypes.EscherBlip_START);
                        byte[] bArr2 = new byte[i11];
                        System.arraycopy(bArr, i12, bArr2, 0, i11);
                        pictureDataCreate.setRawData(bArr2);
                        pictureDataCreate.setOffset(i10);
                        this._pictures.add(pictureDataCreate);
                    } catch (IllegalArgumentException e) {
                        this.logger.log(7, "Problem reading picture: " + e + "\nYou document will probably become corrupted if you save it!");
                    }
                }
                i10 = i12 + i11;
            }
        } catch (FileNotFoundException unused) {
        }
    }

    private void readPowerPointStream() throws IOException {
        this._docstream = new byte[((DocumentEntry) this.directory.getEntry(PPTXMLDump.PPDOC_ENTRY)).getSize()];
        this.directory.createDocumentInputStream(PPTXMLDump.PPDOC_ENTRY).read(this._docstream);
    }

    public int addPicture(PictureData pictureData) {
        int offset;
        if (this._pictures == null) {
            try {
                readPictures();
            } catch (IOException e) {
                throw new CorruptPowerPointFileException(e.getMessage());
            }
        }
        if (this._pictures.size() > 0) {
            PictureData pictureData2 = (PictureData) H2.g(1, this._pictures);
            offset = pictureData2.getOffset() + pictureData2.getRawData().length + 8;
        } else {
            offset = 0;
        }
        pictureData.setOffset(offset);
        this._pictures.add(pictureData);
        return offset;
    }

    public synchronized int appendRootLevelRecord(Record record) {
        int i10;
        try {
            Record[] recordArr = this._records;
            Record[] recordArr2 = new Record[recordArr.length + 1];
            i10 = -1;
            boolean z4 = false;
            for (int length = recordArr.length - 1; length >= 0; length--) {
                if (z4) {
                    recordArr2[length] = this._records[length];
                } else {
                    Record[] recordArr3 = this._records;
                    recordArr2[length + 1] = recordArr3[length];
                    if (recordArr3[length] instanceof PersistPtrHolder) {
                        recordArr2[length] = record;
                        i10 = length;
                        z4 = true;
                    }
                }
            }
            this._records = recordArr2;
        } catch (Throwable th2) {
            throw th2;
        }
        return i10;
    }

    public CurrentUserAtom getCurrentUserAtom() {
        return this.currentUser;
    }

    public ObjectData[] getEmbeddedObjects() {
        if (this._objects == null) {
            ArrayList arrayList = new ArrayList();
            int i10 = 0;
            while (true) {
                Record[] recordArr = this._records;
                if (i10 >= recordArr.length) {
                    break;
                }
                Record record = recordArr[i10];
                if (record instanceof ExOleObjStg) {
                    arrayList.add(new ObjectData((ExOleObjStg) record));
                }
                i10++;
            }
            this._objects = (ObjectData[]) arrayList.toArray(new ObjectData[arrayList.size()]);
        }
        return this._objects;
    }

    public DirectoryNode getPOIFSDirectory() {
        return this.directory;
    }

    public POIFSFileSystem getPOIFSFileSystem() {
        return this.directory.getFileSystem();
    }

    public PictureData[] getPictures() {
        if (this._pictures == null) {
            try {
                readPictures();
            } catch (IOException e) {
                throw new CorruptPowerPointFileException(e.getMessage());
            }
        }
        List<PictureData> list = this._pictures;
        return (PictureData[]) list.toArray(new PictureData[list.size()]);
    }

    public Record[] getRecords() {
        return this._records;
    }

    public byte[] getUnderlyingBytes() {
        return this._docstream;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.POIDocument
    public void write(OutputStream outputStream) throws IOException {
        write(outputStream, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public HSLFSlideShow(InputStream inputStream) throws IOException {
        this(new POIFSFileSystem(inputStream));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void write(OutputStream outputStream, boolean z4) throws IOException {
        POIFSFileSystem pOIFSFileSystem = new POIFSFileSystem();
        ArrayList arrayList = new ArrayList(1);
        writeProperties(pOIFSFileSystem, arrayList);
        Hashtable<Integer, Integer> hashtable = new Hashtable<>();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i10 = 0;
        int i11 = 0;
        while (true) {
            Object[] objArr = this._records;
            if (i11 >= objArr.length) {
                break;
            }
            Object obj = objArr[i11];
            if (obj instanceof PositionDependentRecord) {
                PositionDependentRecord positionDependentRecord = (PositionDependentRecord) obj;
                int lastOnDiskOffset = positionDependentRecord.getLastOnDiskOffset();
                int size = byteArrayOutputStream.size();
                positionDependentRecord.setLastOnDiskOffset(size);
                hashtable.put(Integer.valueOf(lastOnDiskOffset), Integer.valueOf(size));
            }
            this._records[i11].writeOut(byteArrayOutputStream);
            i11++;
        }
        byteArrayOutputStream.reset();
        while (true) {
            Object[] objArr2 = this._records;
            if (i10 >= objArr2.length) {
                break;
            }
            Object obj2 = objArr2[i10];
            if (obj2 instanceof PositionDependentRecord) {
                ((PositionDependentRecord) obj2).updateOtherRecordReferences(hashtable);
            }
            this._records[i10].writeOut(byteArrayOutputStream);
            i10++;
        }
        this._docstream = byteArrayOutputStream.toByteArray();
        pOIFSFileSystem.createDocument(new ByteArrayInputStream(byteArrayOutputStream.toByteArray()), PPTXMLDump.PPDOC_ENTRY);
        arrayList.add(PPTXMLDump.PPDOC_ENTRY);
        int currentEditOffset = (int) this.currentUser.getCurrentEditOffset();
        if (hashtable.get(Integer.valueOf(currentEditOffset)) == null) {
            throw new HSLFException(C0644w3.i("Couldn't find the new location of the UserEditAtom that used to be at ", currentEditOffset));
        }
        this.currentUser.setCurrentEditOffset(r2.intValue());
        this.currentUser.writeToFS(pOIFSFileSystem);
        arrayList.add("Current User");
        if (this._pictures == null) {
            readPictures();
        }
        if (this._pictures.size() > 0) {
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            Iterator<PictureData> it = this._pictures.iterator();
            while (it.hasNext()) {
                it.next().write(byteArrayOutputStream2);
            }
            pOIFSFileSystem.createDocument(new ByteArrayInputStream(byteArrayOutputStream2.toByteArray()), PPTXMLDump.PICTURES_ENTRY);
            arrayList.add(PPTXMLDump.PICTURES_ENTRY);
        }
        if (z4) {
            copyNodes(this.directory.getFileSystem(), pOIFSFileSystem, arrayList);
        }
        pOIFSFileSystem.writeFilesystem(outputStream);
    }

    public HSLFSlideShow(POIFSFileSystem pOIFSFileSystem) throws IOException {
        this(pOIFSFileSystem.getRoot());
    }

    public HSLFSlideShow(NPOIFSFileSystem nPOIFSFileSystem) throws IOException {
        this(nPOIFSFileSystem.getRoot());
    }

    @Deprecated
    public HSLFSlideShow(DirectoryNode directoryNode, POIFSFileSystem pOIFSFileSystem) throws IOException {
        this(directoryNode);
    }

    public HSLFSlideShow(DirectoryNode directoryNode) throws IOException {
        super(directoryNode);
        this.logger = POILogFactory.getLogger(HSLFSlideShow.class);
        readCurrentUserStream();
        readPowerPointStream();
        if (!EncryptedSlideShow.checkIfEncrypted(this)) {
            buildRecords();
            readOtherStreams();
            return;
        }
        throw new EncryptedPowerPointFileException("Encrypted PowerPoint files are not supported");
    }
}
