package org.apache.poi.hdf.extractor.util;

import androidx.exifinterface.media.ExifInterface;
import androidx.room.RoomMasterTable;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.xiaomi.onetrack.b.e;
import com.xiaomi.onetrack.b.l;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public final class NumberFormatter {
    private static final int ARABIC = 0;
    private static final int LOWER_LETTER = 4;
    private static final int LOWER_ROMAN = 2;
    private static final int ORDINAL = 5;
    private static final int UPPER_LETTER = 3;
    private static final int UPPER_ROMAN = 1;
    private static String[] _arabic = {IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, ExifInterface.GPS_MEASUREMENT_2D, ExifInterface.GPS_MEASUREMENT_3D, "4", "5", "6", "7", "8", "9", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31", "32", "33", "34", "35", "36", "37", "38", "39", "40", "41", RoomMasterTable.DEFAULT_ID, "43", "44", "45", "46", "47", "48", "49", "50", "51", "52", "53"};
    private static String[] _roman = {"i", l.e, "iii", "iv", "v", "vi", "vii", "viii", "ix", "x", "xi", "xii", "xiii", "xiv", "xv", "xvi", "xvii", "xviii", "xix", "xx", "xxi", "xxii", "xxiii", "xxiv", "xxv", "xxvi", "xxvii", "xxviii", "xxix", "xxx", "xxxi", "xxxii", "xxxiii", "xxxiv", "xxxv", "xxxvi", "xxxvii", "xxxvii", "xxxviii", "xxxix", "xl", "xli", "xlii", "xliii", "xliv", "xlv", "xlvi", "xlvii", "xlviii", "xlix", e.f19985a};
    private static String[] _letter = {"a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", e.f19985a, "m", "n", "o", TtmlNode.TAG_P, "q", "r", "s", "t", "u", "v", "x", "y", "z"};

    public static String getNumber(int i10, int i11) {
        return i11 != 0 ? i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? i11 != 5 ? _arabic[i10 - 1] : _arabic[i10 - 1] : _letter[i10 - 1] : _letter[i10 - 1].toUpperCase() : _roman[i10 - 1] : _roman[i10 - 1].toUpperCase() : _arabic[i10 - 1];
    }
}
