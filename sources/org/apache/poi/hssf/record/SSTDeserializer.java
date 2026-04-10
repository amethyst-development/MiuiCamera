package org.apache.poi.hssf.record;

import org.apache.poi.util.IntMapper;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;

/* JADX INFO: loaded from: classes7.dex */
class SSTDeserializer {
    private static POILogger logger = POILogFactory.getLogger(SSTDeserializer.class);
    private IntMapper<org.apache.poi.hssf.record.common.UnicodeString> strings;

    public SSTDeserializer(IntMapper<org.apache.poi.hssf.record.common.UnicodeString> intMapper) {
        this.strings = intMapper;
    }

    public static void addToStringTable(IntMapper<org.apache.poi.hssf.record.common.UnicodeString> intMapper, org.apache.poi.hssf.record.common.UnicodeString unicodeString) {
        intMapper.add(unicodeString);
    }

    public void manufactureStrings(int i10, RecordInputStream recordInputStream) {
        org.apache.poi.hssf.record.common.UnicodeString unicodeString;
        for (int i11 = 0; i11 < i10; i11++) {
            if (recordInputStream.available() != 0 || recordInputStream.hasNextRecord()) {
                unicodeString = new org.apache.poi.hssf.record.common.UnicodeString(recordInputStream);
            } else {
                logger.log(7, "Ran out of data before creating all the strings! String at index " + i11 + "");
                unicodeString = new org.apache.poi.hssf.record.common.UnicodeString("");
            }
            addToStringTable(this.strings, unicodeString);
        }
    }
}
