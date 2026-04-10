package org.apache.poi.hslf.model;

import com.xiaomi.onetrack.util.ab;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.apache.poi.ddf.EscherRecord;
import org.apache.poi.hslf.record.ExHyperlink;
import org.apache.poi.hslf.record.ExObjList;
import org.apache.poi.hslf.record.InteractiveInfo;
import org.apache.poi.hslf.record.InteractiveInfoAtom;
import org.apache.poi.hslf.record.Record;
import org.apache.poi.hslf.record.TxInteractiveInfoAtom;

/* JADX INFO: loaded from: classes7.dex */
public final class Hyperlink {
    public static final byte LINK_FIRSTSLIDE = 2;
    public static final byte LINK_LASTSLIDE = 3;
    public static final byte LINK_NEXTSLIDE = 0;
    public static final byte LINK_NULL = -1;
    public static final byte LINK_PREVIOUSSLIDE = 1;
    public static final byte LINK_SLIDENUMBER = 7;
    public static final byte LINK_URL = 8;
    private String address;
    private int endIndex;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private int f27276id = -1;
    private int startIndex;
    private String title;
    private int type;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Hyperlink[] find(TextRun textRun) {
        ArrayList arrayList = new ArrayList();
        ExObjList exObjList = textRun.getSheet().getSlideShow().getDocumentRecord().getExObjList();
        if (exObjList == null) {
            return null;
        }
        Record[] recordArr = textRun._records;
        if (recordArr != null) {
            find(recordArr, exObjList, arrayList);
        }
        if (arrayList.size() <= 0) {
            return null;
        }
        Hyperlink[] hyperlinkArr = new Hyperlink[arrayList.size()];
        arrayList.toArray(hyperlinkArr);
        return hyperlinkArr;
    }

    public String getAddress() {
        return this.address;
    }

    public int getEndIndex() {
        return this.endIndex;
    }

    public int getId() {
        return this.f27276id;
    }

    public int getStartIndex() {
        return this.startIndex;
    }

    public String getTitle() {
        return this.title;
    }

    public int getType() {
        return this.type;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setAddress(Slide slide) {
        setAddress(slide._getSheetNumber() + ab.b + slide.getSlideNumber() + ",Slide " + slide.getSlideNumber());
        StringBuilder sb2 = new StringBuilder("Slide ");
        sb2.append(slide.getSlideNumber());
        setTitle(sb2.toString());
        setType(7);
    }

    public void setId(int i10) {
        this.f27276id = i10;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setType(int i10) {
        this.type = i10;
        if (i10 == 0) {
            this.title = "NEXT";
            this.address = "1,-1,NEXT";
            return;
        }
        if (i10 == 1) {
            this.title = "PREV";
            this.address = "1,-1,PREV";
            return;
        }
        if (i10 == 2) {
            this.title = "FIRST";
            this.address = "1,-1,FIRST";
        } else if (i10 == 3) {
            this.title = "LAST";
            this.address = "1,-1,LAST";
        } else if (i10 != 7) {
            this.title = "";
            this.address = "";
        }
    }

    public void setAddress(String str) {
        this.address = str;
    }

    public static Hyperlink find(Shape shape) {
        ArrayList arrayList = new ArrayList();
        ExObjList exObjList = shape.getSheet().getSlideShow().getDocumentRecord().getExObjList();
        if (exObjList == null) {
            return null;
        }
        Iterator<EscherRecord> childIterator = shape.getSpContainer().getChildIterator();
        while (childIterator.hasNext()) {
            EscherRecord next = childIterator.next();
            if (next.getRecordId() == -4079) {
                byte[] bArrSerialize = next.serialize();
                Record[] recordArrFindChildRecords = Record.findChildRecords(bArrSerialize, 8, bArrSerialize.length - 8);
                if (recordArrFindChildRecords != null) {
                    find(recordArrFindChildRecords, exObjList, arrayList);
                }
            }
        }
        if (arrayList.size() == 1) {
            return (Hyperlink) arrayList.get(0);
        }
        return null;
    }

    private static void find(Record[] recordArr, ExObjList exObjList, List list) {
        int i10 = 0;
        while (i10 < recordArr.length) {
            Record record = recordArr[i10];
            if (record instanceof InteractiveInfo) {
                InteractiveInfoAtom interactiveInfoAtom = ((InteractiveInfo) record).getInteractiveInfoAtom();
                ExHyperlink exHyperlink = exObjList.get(interactiveInfoAtom.getHyperlinkID());
                if (exHyperlink != null) {
                    Hyperlink hyperlink = new Hyperlink();
                    hyperlink.title = exHyperlink.getLinkTitle();
                    hyperlink.address = exHyperlink.getLinkURL();
                    hyperlink.type = interactiveInfoAtom.getAction();
                    i10++;
                    if (i10 < recordArr.length) {
                        Record record2 = recordArr[i10];
                        if (record2 instanceof TxInteractiveInfoAtom) {
                            TxInteractiveInfoAtom txInteractiveInfoAtom = (TxInteractiveInfoAtom) record2;
                            hyperlink.startIndex = txInteractiveInfoAtom.getStartIndex();
                            hyperlink.endIndex = txInteractiveInfoAtom.getEndIndex();
                        }
                    }
                    list.add(hyperlink);
                }
            }
            i10++;
        }
    }
}
