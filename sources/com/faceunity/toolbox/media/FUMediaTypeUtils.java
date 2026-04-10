package com.faceunity.toolbox.media;

import Cg.p;
import com.google.android.exoplayer2.util.MimeTypes;
import com.xiaomi.onetrack.api.al;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.apache.poi.openxml4j.opc.ContentTypes;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001EB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u000eJ\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000f\u0010\u0016J\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\r\u0010\u0016J\u0019\u0010\u0017\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0010\u0010\u0016R$\u0010\u0019\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010!\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010 R\u0014\u0010\"\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010 R\u0014\u0010#\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b#\u0010 R\u0014\u0010$\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010 R\u0014\u0010%\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b%\u0010 R\u0014\u0010&\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b&\u0010 R\u0014\u0010'\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b'\u0010 R\u0014\u0010(\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b(\u0010 R\u0014\u0010)\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b)\u0010 R\u0014\u0010*\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b*\u0010 R\u0014\u0010+\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b+\u0010 R\u0014\u0010,\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b,\u0010 R\u0014\u0010-\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b-\u0010 R\u0014\u0010.\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b.\u0010 R\u0014\u0010/\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b/\u0010 R\u0014\u00100\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b0\u0010 R\u0014\u00101\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b1\u0010 R\u0014\u00102\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b2\u0010 R\u0014\u00103\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b3\u0010 R\u0014\u00104\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b4\u0010 R\u0014\u00105\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b5\u0010 R\u0014\u00106\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b6\u0010 R\u0014\u00107\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b7\u0010 R\u0014\u00108\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b8\u0010 R\u0014\u00109\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b9\u0010 R\u0014\u0010:\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b:\u0010 R\u0014\u0010;\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b;\u0010 R\u0014\u0010<\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b<\u0010 R\u0014\u0010=\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b=\u0010 R\u0014\u0010>\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b>\u0010 R\u0014\u0010?\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b?\u0010 R\u0014\u0010@\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b@\u0010 R \u0010B\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00130A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR \u0010D\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010C¨\u0006F"}, d2 = {"Lcom/faceunity/toolbox/media/FUMediaTypeUtils;", "", "<init>", "()V", "", "extension", "", "fileType", "mimeType", "LWe/s;", "addFileType", "(Ljava/lang/String;ILjava/lang/String;)V", "", "isAudioFileType", "(I)Z", "isVideoFileType", "isImageFileType", "isPlayListFileType", al.f19770I, "Lcom/faceunity/toolbox/media/FUMediaTypeUtils$MediaFileType;", "getFileType", "(Ljava/lang/String;)Lcom/faceunity/toolbox/media/FUMediaTypeUtils$MediaFileType;", "(Ljava/lang/String;)Z", "getFileTypeForMimeType", "(Ljava/lang/String;)I", "sFileExtensions", "Ljava/lang/String;", "getSFileExtensions", "()Ljava/lang/String;", "setSFileExtensions", "(Ljava/lang/String;)V", "FILE_TYPE_MP3", "I", "FILE_TYPE_M4A", "FILE_TYPE_WAV", "FILE_TYPE_AMR", "FILE_TYPE_AWB", "FILE_TYPE_WMA", "FILE_TYPE_OGG", "FIRST_AUDIO_FILE_TYPE", "LAST_AUDIO_FILE_TYPE", "FILE_TYPE_MID", "FILE_TYPE_SMF", "FILE_TYPE_IMY", "FIRST_MIDI_FILE_TYPE", "LAST_MIDI_FILE_TYPE", "FILE_TYPE_MP4", "FILE_TYPE_M4V", "FILE_TYPE_3GPP", "FILE_TYPE_3GPP2", "FILE_TYPE_WMV", "FIRST_VIDEO_FILE_TYPE", "LAST_VIDEO_FILE_TYPE", "FILE_TYPE_JPEG", "FILE_TYPE_GIF", "FILE_TYPE_PNG", "FILE_TYPE_BMP", "FILE_TYPE_WBMP", "FIRST_IMAGE_FILE_TYPE", "LAST_IMAGE_FILE_TYPE", "FILE_TYPE_M3U", "FILE_TYPE_PLS", "FILE_TYPE_WPL", "FIRST_PLAYLIST_FILE_TYPE", "LAST_PLAYLIST_FILE_TYPE", "Ljava/util/HashMap;", "sFileTypeMap", "Ljava/util/HashMap;", "sMimeTypeMap", "MediaFileType", "lib_toolbox_release"}, k = 1, mv = {1, 4, 0})
public final class FUMediaTypeUtils {
    private static final int FILE_TYPE_3GPP = 23;
    private static final int FILE_TYPE_3GPP2 = 24;
    private static final int FILE_TYPE_AMR = 4;
    private static final int FILE_TYPE_AWB = 5;
    private static final int FILE_TYPE_BMP = 34;
    private static final int FILE_TYPE_GIF = 32;
    private static final int FILE_TYPE_IMY = 13;
    private static final int FILE_TYPE_JPEG = 31;
    private static final int FILE_TYPE_M3U = 41;
    private static final int FILE_TYPE_M4A = 2;
    private static final int FILE_TYPE_M4V = 22;
    private static final int FILE_TYPE_MID = 11;
    private static final int FILE_TYPE_MP3 = 1;
    private static final int FILE_TYPE_MP4 = 21;
    private static final int FILE_TYPE_OGG = 7;
    private static final int FILE_TYPE_PLS = 42;
    private static final int FILE_TYPE_PNG = 33;
    private static final int FILE_TYPE_SMF = 12;
    private static final int FILE_TYPE_WAV = 3;
    private static final int FILE_TYPE_WBMP = 35;
    private static final int FILE_TYPE_WMA = 6;
    private static final int FILE_TYPE_WMV = 25;
    private static final int FILE_TYPE_WPL = 43;
    private static final int FIRST_AUDIO_FILE_TYPE = 1;
    private static final int FIRST_IMAGE_FILE_TYPE = 31;
    private static final int FIRST_MIDI_FILE_TYPE = 11;
    private static final int FIRST_PLAYLIST_FILE_TYPE = 41;
    private static final int FIRST_VIDEO_FILE_TYPE = 21;
    public static final FUMediaTypeUtils INSTANCE;
    private static final int LAST_AUDIO_FILE_TYPE = 7;
    private static final int LAST_IMAGE_FILE_TYPE = 35;
    private static final int LAST_MIDI_FILE_TYPE = 13;
    private static final int LAST_PLAYLIST_FILE_TYPE = 43;
    private static final int LAST_VIDEO_FILE_TYPE = 25;
    private static String sFileExtensions;
    private static final HashMap<String, MediaFileType> sFileTypeMap;
    private static final HashMap<String, Integer> sMimeTypeMap;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/faceunity/toolbox/media/FUMediaTypeUtils$MediaFileType;", "", "fileType", "", "mimeType", "", "(ILjava/lang/String;)V", "getFileType", "()I", "setFileType", "(I)V", "getMimeType", "()Ljava/lang/String;", "setMimeType", "(Ljava/lang/String;)V", "lib_toolbox_release"}, k = 1, mv = {1, 1, 15})
    public static final class MediaFileType {
        private int fileType;
        private String mimeType;

        public MediaFileType(int i10, String mimeType) {
            l.g(mimeType, "mimeType");
            this.fileType = i10;
            this.mimeType = mimeType;
        }

        public final int getFileType() {
            return this.fileType;
        }

        public final String getMimeType() {
            return this.mimeType;
        }

        public final void setFileType(int i10) {
            this.fileType = i10;
        }

        public final void setMimeType(String str) {
            l.g(str, "<set-?>");
            this.mimeType = str;
        }
    }

    static {
        FUMediaTypeUtils fUMediaTypeUtils = new FUMediaTypeUtils();
        INSTANCE = fUMediaTypeUtils;
        HashMap<String, MediaFileType> map = new HashMap<>();
        sFileTypeMap = map;
        sMimeTypeMap = new HashMap<>();
        fUMediaTypeUtils.addFileType("MP3", 1, MimeTypes.AUDIO_MPEG);
        fUMediaTypeUtils.addFileType("M4A", 2, MimeTypes.AUDIO_MP4);
        fUMediaTypeUtils.addFileType("WAV", 3, "audio/x-wav");
        fUMediaTypeUtils.addFileType("AMR", 4, MimeTypes.AUDIO_AMR);
        fUMediaTypeUtils.addFileType("AWB", 5, MimeTypes.AUDIO_AMR_WB);
        fUMediaTypeUtils.addFileType("WMA", 6, "audio/x-ms-wma");
        fUMediaTypeUtils.addFileType("OGG", 7, "application/ogg");
        fUMediaTypeUtils.addFileType("MID", 11, MimeTypes.AUDIO_MIDI);
        fUMediaTypeUtils.addFileType("XMF", 11, MimeTypes.AUDIO_MIDI);
        fUMediaTypeUtils.addFileType("RTTTL", 11, MimeTypes.AUDIO_MIDI);
        fUMediaTypeUtils.addFileType("SMF", 12, "audio/sp-midi");
        fUMediaTypeUtils.addFileType("IMY", 13, "audio/imelody");
        fUMediaTypeUtils.addFileType("MP4", 21, MimeTypes.VIDEO_MP4);
        fUMediaTypeUtils.addFileType("M4V", 22, MimeTypes.VIDEO_MP4);
        fUMediaTypeUtils.addFileType("3GP", 23, MimeTypes.VIDEO_H263);
        fUMediaTypeUtils.addFileType("3GPP", 23, MimeTypes.VIDEO_H263);
        fUMediaTypeUtils.addFileType("3G2", 24, "video/3gpp2");
        fUMediaTypeUtils.addFileType("3GPP2", 24, "video/3gpp2");
        fUMediaTypeUtils.addFileType("WMV", 25, "video/x-ms-wmv");
        fUMediaTypeUtils.addFileType("JPG", 31, "image/jpeg");
        fUMediaTypeUtils.addFileType("JPEG", 31, "image/jpeg");
        fUMediaTypeUtils.addFileType("GIF", 32, ContentTypes.IMAGE_GIF);
        fUMediaTypeUtils.addFileType("PNG", 33, ContentTypes.IMAGE_PNG);
        fUMediaTypeUtils.addFileType("BMP", 34, "image/x-ms-bmp");
        fUMediaTypeUtils.addFileType("WBMP", 35, "image/vnd.wap.wbmp");
        fUMediaTypeUtils.addFileType("M3U", 41, "audio/x-mpegurl");
        fUMediaTypeUtils.addFileType("PLS", 42, "audio/x-scpls");
        fUMediaTypeUtils.addFileType("WPL", 43, "application/vnd.ms-wpl");
        StringBuilder sb2 = new StringBuilder();
        Iterator<String> it = map.keySet().iterator();
        while (it.hasNext()) {
            if (sb2.length() > 0) {
                sb2.append(',');
            }
            sb2.append(it.next());
        }
        sFileExtensions = sb2.toString();
    }

    private FUMediaTypeUtils() {
    }

    private final void addFileType(String extension, int fileType, String mimeType) {
        sFileTypeMap.put(extension, new MediaFileType(fileType, mimeType));
        sMimeTypeMap.put(mimeType, Integer.valueOf(fileType));
    }

    private final MediaFileType getFileType(String path) {
        int iZ = p.Z(6, path, ".");
        if (iZ < 0) {
            return null;
        }
        HashMap<String, MediaFileType> map = sFileTypeMap;
        int i10 = iZ + 1;
        if (path == null) {
            throw new We.p("null cannot be cast to non-null type java.lang.String");
        }
        String strSubstring = path.substring(i10);
        l.b(strSubstring, "(this as java.lang.String).substring(startIndex)");
        String upperCase = strSubstring.toUpperCase();
        l.b(upperCase, "(this as java.lang.String).toUpperCase()");
        return map.get(upperCase);
    }

    public static final int getFileTypeForMimeType(String mimeType) {
        Integer num = sMimeTypeMap.get(mimeType);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean isAudioFileType(int fileType) {
        if (1 > fileType || 7 < fileType) {
            return 11 <= fileType && 13 >= fileType;
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean isImageFileType(int fileType) {
        return 31 <= fileType && 35 >= fileType;
    }

    private final boolean isPlayListFileType(int fileType) {
        return 41 <= fileType && 43 >= fileType;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean isVideoFileType(int fileType) {
        return 21 <= fileType && 25 >= fileType;
    }

    public final String getSFileExtensions() {
        return sFileExtensions;
    }

    public final void setSFileExtensions(String str) {
        sFileExtensions = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static final boolean isAudioFileType(String path) {
        l.g(path, "path");
        FUMediaTypeUtils fUMediaTypeUtils = INSTANCE;
        MediaFileType fileType = fUMediaTypeUtils.getFileType(path);
        if (fileType != null) {
            return fUMediaTypeUtils.isAudioFileType(fileType.getFileType());
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static final boolean isImageFileType(String path) {
        l.g(path, "path");
        FUMediaTypeUtils fUMediaTypeUtils = INSTANCE;
        MediaFileType fileType = fUMediaTypeUtils.getFileType(path);
        if (fileType != null) {
            return fUMediaTypeUtils.isImageFileType(fileType.getFileType());
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static final boolean isVideoFileType(String path) {
        l.g(path, "path");
        FUMediaTypeUtils fUMediaTypeUtils = INSTANCE;
        MediaFileType fileType = fUMediaTypeUtils.getFileType(path);
        if (fileType != null) {
            return fUMediaTypeUtils.isVideoFileType(fileType.getFileType());
        }
        return false;
    }
}
