package org.apache.poi.hwpf.model;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.apache.poi.hwpf.model.io.HWPFOutputStream;
import org.apache.poi.hwpf.model.types.BKFAbstractType;
import org.apache.poi.util.Internal;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;

/* JADX INFO: loaded from: classes7.dex */
@Internal
public class BookmarksTables {
    private static final POILogger logger = POILogFactory.getLogger(BookmarksTables.class);
    private PlexOfCps descriptorsFirst = new PlexOfCps(4);
    private PlexOfCps descriptorsLim = new PlexOfCps(0);
    private List<String> names = new ArrayList(0);

    public BookmarksTables(byte[] bArr, FileInformationBlock fileInformationBlock) {
        read(bArr, fileInformationBlock);
    }

    private void read(byte[] bArr, FileInformationBlock fileInformationBlock) {
        int fcSttbfbkmk = fileInformationBlock.getFcSttbfbkmk();
        int lcbSttbfbkmk = fileInformationBlock.getLcbSttbfbkmk();
        if (fcSttbfbkmk != 0 && lcbSttbfbkmk != 0) {
            this.names = new ArrayList(Arrays.asList(SttbUtils.readSttbfBkmk(bArr, fcSttbfbkmk)));
        }
        int fcPlcfbkf = fileInformationBlock.getFcPlcfbkf();
        int lcbPlcfbkf = fileInformationBlock.getLcbPlcfbkf();
        if (fcPlcfbkf != 0 && lcbPlcfbkf != 0) {
            this.descriptorsFirst = new PlexOfCps(bArr, fcPlcfbkf, lcbPlcfbkf, BKFAbstractType.getSize());
        }
        int fcPlcfbkl = fileInformationBlock.getFcPlcfbkl();
        int lcbPlcfbkl = fileInformationBlock.getLcbPlcfbkl();
        if (fcPlcfbkl == 0 || lcbPlcfbkl == 0) {
            return;
        }
        this.descriptorsLim = new PlexOfCps(bArr, fcPlcfbkl, lcbPlcfbkl, 0);
    }

    public void afterDelete(int i10, int i11) {
        int i12 = -i11;
        this.descriptorsFirst.adjust(i10, i12);
        this.descriptorsLim.adjust(i10, i12);
        int i13 = 0;
        while (i13 < this.descriptorsFirst.length()) {
            if (this.descriptorsFirst.getProperty(i13).getStart() == this.descriptorsLim.getProperty(i13).getStart()) {
                logger.log(1, "Removing bookmark #", Integer.valueOf(i13), "...");
                remove(i13);
                i13--;
            }
            i13++;
        }
    }

    public void afterInsert(int i10, int i11) {
        this.descriptorsFirst.adjust(i10, i11);
        this.descriptorsLim.adjust(i10 - 1, i11);
    }

    public int getBookmarksCount() {
        return this.descriptorsFirst.length();
    }

    public GenericPropertyNode getDescriptorFirst(int i10) throws IndexOutOfBoundsException {
        return this.descriptorsFirst.getProperty(i10);
    }

    public int getDescriptorFirstIndex(GenericPropertyNode genericPropertyNode) {
        return Arrays.asList(this.descriptorsFirst.toPropertiesArray()).indexOf(genericPropertyNode);
    }

    public GenericPropertyNode getDescriptorLim(int i10) throws IndexOutOfBoundsException {
        return this.descriptorsLim.getProperty(i10);
    }

    public int getDescriptorsFirstCount() {
        return this.descriptorsFirst.length();
    }

    public int getDescriptorsLimCount() {
        return this.descriptorsLim.length();
    }

    public String getName(int i10) {
        return this.names.get(i10);
    }

    public int getNamesCount() {
        return this.names.size();
    }

    public void remove(int i10) {
        this.descriptorsFirst.remove(i10);
        this.descriptorsLim.remove(i10);
        this.names.remove(i10);
    }

    public void setName(int i10, String str) {
        this.names.set(i10, str);
    }

    public void writePlcfBkmkf(FileInformationBlock fileInformationBlock, HWPFOutputStream hWPFOutputStream) throws IOException {
        PlexOfCps plexOfCps = this.descriptorsFirst;
        if (plexOfCps == null || plexOfCps.length() == 0) {
            fileInformationBlock.setFcPlcfbkf(0);
            fileInformationBlock.setLcbPlcfbkf(0);
            return;
        }
        int offset = hWPFOutputStream.getOffset();
        hWPFOutputStream.write(this.descriptorsFirst.toByteArray());
        int offset2 = hWPFOutputStream.getOffset();
        fileInformationBlock.setFcPlcfbkf(offset);
        fileInformationBlock.setLcbPlcfbkf(offset2 - offset);
    }

    public void writePlcfBkmkl(FileInformationBlock fileInformationBlock, HWPFOutputStream hWPFOutputStream) throws IOException {
        PlexOfCps plexOfCps = this.descriptorsLim;
        if (plexOfCps == null || plexOfCps.length() == 0) {
            fileInformationBlock.setFcPlcfbkl(0);
            fileInformationBlock.setLcbPlcfbkl(0);
            return;
        }
        int offset = hWPFOutputStream.getOffset();
        hWPFOutputStream.write(this.descriptorsLim.toByteArray());
        int offset2 = hWPFOutputStream.getOffset();
        fileInformationBlock.setFcPlcfbkl(offset);
        fileInformationBlock.setLcbPlcfbkl(offset2 - offset);
    }

    public void writeSttbfBkmk(FileInformationBlock fileInformationBlock, HWPFOutputStream hWPFOutputStream) throws IOException {
        List<String> list = this.names;
        if (list == null || list.isEmpty()) {
            fileInformationBlock.setFcSttbfbkmk(0);
            fileInformationBlock.setLcbSttbfbkmk(0);
            return;
        }
        int offset = hWPFOutputStream.getOffset();
        List<String> list2 = this.names;
        SttbUtils.writeSttbfBkmk((String[]) list2.toArray(new String[list2.size()]), hWPFOutputStream);
        int offset2 = hWPFOutputStream.getOffset();
        fileInformationBlock.setFcSttbfbkmk(offset);
        fileInformationBlock.setLcbSttbfbkmk(offset2 - offset);
    }
}
