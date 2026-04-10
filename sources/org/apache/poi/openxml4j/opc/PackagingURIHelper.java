package org.apache.poi.openxml4j.opc;

import A.Q;
import A3.H2;
import androidx.constraintlayout.core.a;
import com.xiaomi.onetrack.api.al;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.ByteBuffer;
import java.util.regex.Pattern;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.openxml4j.exceptions.InvalidOperationException;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;

/* JADX INFO: loaded from: classes7.dex */
public final class PackagingURIHelper {
    public static final PackagePartName CORE_PROPERTIES_PART_NAME;
    public static final URI CORE_PROPERTIES_URI;
    public static final PackagePartName PACKAGE_RELATIONSHIPS_ROOT_PART_NAME;
    public static final URI PACKAGE_RELATIONSHIPS_ROOT_URI;
    public static final PackagePartName PACKAGE_ROOT_PART_NAME;
    public static final URI PACKAGE_ROOT_URI;
    private static final char[] hexDigits;
    private static final Pattern missingAuthPattern;
    private static URI packageRootUri;
    private static final POILogger _logger = POILogFactory.getLogger(PackagingURIHelper.class);
    public static final String RELATIONSHIP_PART_SEGMENT_NAME = "_rels";
    public static final String RELATIONSHIP_PART_EXTENSION_NAME = ".rels";
    public static final char FORWARD_SLASH_CHAR = '/';
    public static final String FORWARD_SLASH_STRING = "/";
    public static final String PACKAGE_PROPERTIES_SEGMENT_NAME = "docProps";
    public static final String PACKAGE_CORE_PROPERTIES_NAME = "core.xml";

    static {
        URI uri;
        URI uri2;
        URI uri3;
        PackagePartName packagePartNameCreatePartName;
        PackagePartName packagePartNameCreatePartName2;
        PackagePartName packagePartName = null;
        try {
            uri = new URI("/");
            try {
                uri2 = new URI("/_rels/.rels");
            } catch (URISyntaxException unused) {
                uri2 = null;
            }
        } catch (URISyntaxException unused2) {
            uri = null;
            uri2 = null;
        }
        try {
            packageRootUri = new URI("/");
            uri3 = new URI("/docProps/core.xml");
        } catch (URISyntaxException unused3) {
            uri3 = null;
        }
        PACKAGE_ROOT_URI = uri;
        PACKAGE_RELATIONSHIPS_ROOT_URI = uri2;
        CORE_PROPERTIES_URI = uri3;
        try {
            packagePartNameCreatePartName2 = createPartName(uri2);
            try {
                packagePartNameCreatePartName = createPartName(uri3);
                try {
                    packagePartName = new PackagePartName(uri, false);
                } catch (InvalidFormatException unused4) {
                }
            } catch (InvalidFormatException unused5) {
                packagePartNameCreatePartName = null;
            }
        } catch (InvalidFormatException unused6) {
            packagePartNameCreatePartName = null;
            packagePartNameCreatePartName2 = null;
        }
        PACKAGE_RELATIONSHIPS_ROOT_PART_NAME = packagePartNameCreatePartName2;
        CORE_PROPERTIES_PART_NAME = packagePartNameCreatePartName;
        PACKAGE_ROOT_PART_NAME = packagePartName;
        missingAuthPattern = Pattern.compile("\\w+://");
        hexDigits = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static URI combine(URI uri, URI uri2) {
        try {
            return new URI(combine(uri.getPath(), uri2.getPath()));
        } catch (URISyntaxException unused) {
            throw new IllegalArgumentException("Prefix and suffix can't be combine !");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static PackagePartName createPartName(URI uri) throws InvalidFormatException {
        if (uri != null) {
            return new PackagePartName(uri, true);
        }
        throw new IllegalArgumentException("partName");
    }

    public static String decodeURI(URI uri) {
        StringBuffer stringBuffer = new StringBuffer();
        String aSCIIString = uri.toASCIIString();
        int i10 = 0;
        while (i10 < aSCIIString.length()) {
            char cCharAt = aSCIIString.charAt(i10);
            if (cCharAt != '%') {
                stringBuffer.append(cCharAt);
            } else {
                if (aSCIIString.length() - i10 < 2) {
                    throw new IllegalArgumentException(Q.e("The uri ", aSCIIString, " contain invalid encoded character !"));
                }
                stringBuffer.append((char) Integer.parseInt(aSCIIString.substring(i10 + 1, i10 + 3), 16));
                i10 += 2;
            }
            i10++;
        }
        return stringBuffer.toString();
    }

    public static String encode(String str) {
        if (str.length() == 0) {
            return str;
        }
        try {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(str.getBytes("UTF-8"));
            StringBuilder sb2 = new StringBuilder();
            while (byteBufferWrap.hasRemaining()) {
                byte b = byteBufferWrap.get();
                int i10 = b & 255;
                if (isUnsafe(i10)) {
                    sb2.append('%');
                    char[] cArr = hexDigits;
                    sb2.append(cArr[(i10 >> 4) & 15]);
                    sb2.append(cArr[b & 15]);
                } else {
                    sb2.append((char) i10);
                }
            }
            return sb2.toString();
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
    }

    public static String getFilename(URI uri) {
        if (uri == null) {
            return "";
        }
        String path = uri.getPath();
        int length = path.length();
        int i10 = length;
        while (true) {
            int i11 = i10 - 1;
            if (i11 < 0) {
                return "";
            }
            if (path.charAt(i11) == FORWARD_SLASH_CHAR) {
                return path.substring(i10, length);
            }
            i10 = i11;
        }
    }

    public static String getFilenameWithoutExtension(URI uri) {
        String filename = getFilename(uri);
        int iLastIndexOf = filename.lastIndexOf(".");
        return iLastIndexOf == -1 ? filename : filename.substring(0, iLastIndexOf);
    }

    public static URI getPackageRootUri() {
        return packageRootUri;
    }

    public static URI getPath(URI uri) {
        if (uri != null) {
            String path = uri.getPath();
            int length = path.length();
            while (true) {
                length--;
                if (length < 0) {
                    break;
                }
                if (path.charAt(length) == FORWARD_SLASH_CHAR) {
                    try {
                        return new URI(path.substring(0, length));
                    } catch (URISyntaxException unused) {
                    }
                }
            }
        }
        return null;
    }

    public static PackagePartName getRelationshipPartName(PackagePartName packagePartName) {
        if (packagePartName == null) {
            throw new IllegalArgumentException("partName");
        }
        if (PACKAGE_ROOT_URI.getPath().equals(packagePartName.getURI().getPath())) {
            return PACKAGE_RELATIONSHIPS_ROOT_PART_NAME;
        }
        if (packagePartName.isRelationshipPartURI()) {
            throw new InvalidOperationException("Can't be a relationship part");
        }
        String path = packagePartName.getURI().getPath();
        String filename = getFilename(packagePartName.getURI());
        StringBuilder sbG = a.g(combine(combine(path.substring(0, path.length() - filename.length()), RELATIONSHIP_PART_SEGMENT_NAME), filename));
        sbG.append(RELATIONSHIP_PART_EXTENSION_NAME);
        try {
            return createPartName(sbG.toString());
        } catch (InvalidFormatException unused) {
            return null;
        }
    }

    public static URI getSourcePartUriFromRelationshipPartUri(URI uri) {
        if (uri == null) {
            throw new IllegalArgumentException("Must not be null");
        }
        if (!isRelationshipPartURI(uri)) {
            throw new IllegalArgumentException("Must be a relationship part");
        }
        if (uri.compareTo(PACKAGE_RELATIONSHIPS_ROOT_URI) == 0) {
            return PACKAGE_ROOT_URI;
        }
        String path = uri.getPath();
        String filenameWithoutExtension = getFilenameWithoutExtension(uri);
        return getURIFromPath(combine(path.substring(0, (path.length() - filenameWithoutExtension.length()) - RELATIONSHIP_PART_EXTENSION_NAME.length()).substring(0, (r0.length() - RELATIONSHIP_PART_SEGMENT_NAME.length()) - 1), filenameWithoutExtension));
    }

    public static URI getURIFromPath(String str) {
        try {
            return toURI(str);
        } catch (URISyntaxException unused) {
            throw new IllegalArgumentException(al.f19770I);
        }
    }

    public static boolean isRelationshipPartURI(URI uri) {
        if (uri == null) {
            throw new IllegalArgumentException("partUri");
        }
        return uri.getPath().matches(".*" + RELATIONSHIP_PART_SEGMENT_NAME + ".*" + RELATIONSHIP_PART_EXTENSION_NAME + "$");
    }

    private static boolean isUnsafe(int i10) {
        return i10 > 128 || Character.isWhitespace(i10) || i10 == 160;
    }

    public static boolean isValidPartName(URI uri) {
        if (uri == null) {
            throw new IllegalArgumentException("partUri");
        }
        try {
            createPartName(uri);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static URI relativizeURI(URI uri, URI uri2, boolean z4) {
        StringBuilder sb2 = new StringBuilder();
        String[] strArrSplit = uri.getPath().split("/", -1);
        String[] strArrSplit2 = uri2.getPath().split("/", -1);
        if (strArrSplit.length == 0) {
            throw new IllegalArgumentException("Can't relativize an empty source URI !");
        }
        if (strArrSplit2.length == 0) {
            throw new IllegalArgumentException("Can't relativize an empty target URI !");
        }
        if (uri.toString().equals("/")) {
            String path = uri2.getPath();
            if (!z4 || path.length() <= 0 || path.charAt(0) != '/') {
                return uri2;
            }
            try {
                return new URI(path.substring(1));
            } catch (Exception e) {
                _logger.log(5, (Throwable) e);
                return null;
            }
        }
        int i10 = 0;
        for (int i11 = 0; i11 < strArrSplit.length && i11 < strArrSplit2.length && strArrSplit[i11].equals(strArrSplit2[i11]); i11++) {
            i10++;
        }
        if ((i10 == 0 || i10 == 1) && strArrSplit[0].equals("") && strArrSplit2[0].equals("")) {
            for (int i12 = 0; i12 < strArrSplit.length - 2; i12++) {
                sb2.append("../");
            }
            for (int i13 = 0; i13 < strArrSplit2.length; i13++) {
                if (!strArrSplit2[i13].equals("")) {
                    sb2.append(strArrSplit2[i13]);
                    if (i13 != strArrSplit2.length - 1) {
                        sb2.append("/");
                    }
                }
            }
            try {
                return new URI(sb2.toString());
            } catch (Exception e2) {
                _logger.log(5, (Throwable) e2);
                return null;
            }
        }
        if (i10 != strArrSplit.length || i10 != strArrSplit2.length) {
            if (i10 == 1) {
                sb2.append("/");
            } else {
                for (int i14 = i10; i14 < strArrSplit.length - 1; i14++) {
                    sb2.append("../");
                }
            }
            while (i10 < strArrSplit2.length) {
                if (sb2.length() > 0 && sb2.charAt(sb2.length() - 1) != '/') {
                    sb2.append("/");
                }
                sb2.append(strArrSplit2[i10]);
                i10++;
            }
        } else if (uri.equals(uri2)) {
            sb2.append(strArrSplit[strArrSplit.length - 1]);
        } else {
            sb2.append("");
        }
        String rawFragment = uri2.getRawFragment();
        if (rawFragment != null) {
            sb2.append("#");
            sb2.append(rawFragment);
        }
        try {
            return new URI(sb2.toString());
        } catch (Exception e4) {
            _logger.log(5, (Throwable) e4);
            return null;
        }
    }

    public static URI resolvePartUri(URI uri, URI uri2) {
        if (uri == null || uri.isAbsolute()) {
            throw new IllegalArgumentException("sourcePartUri invalid - " + uri);
        }
        if (uri2 != null && !uri2.isAbsolute()) {
            return uri.resolve(uri2);
        }
        throw new IllegalArgumentException("targetUri invalid - " + uri2);
    }

    public static URI toURI(String str) throws URISyntaxException {
        if (str.indexOf("\\") != -1) {
            str = str.replace('\\', '/');
        }
        int iIndexOf = str.indexOf(35);
        if (iIndexOf != -1) {
            String strSubstring = str.substring(0, iIndexOf);
            String strSubstring2 = str.substring(iIndexOf + 1);
            StringBuilder sbI = H2.i(strSubstring, "#");
            sbI.append(encode(strSubstring2));
            str = sbI.toString();
        }
        if (str.length() > 0) {
            StringBuilder sb2 = new StringBuilder();
            int length = str.length() - 1;
            while (length >= 0) {
                char cCharAt = str.charAt(length);
                if (!Character.isWhitespace(cCharAt) && cCharAt != 160) {
                    break;
                }
                sb2.append(cCharAt);
                length--;
            }
            if (sb2.length() > 0) {
                str = str.substring(0, length + 1) + encode(sb2.reverse().toString());
            }
        }
        if (missingAuthPattern.matcher(str).matches()) {
            str = androidx.concurrent.futures.a.g(str, "/");
        }
        return new URI(str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0081, code lost:
    
        if (r4.startsWith("" + r2) == false) goto L16;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String combine(String str, String str2) {
        StringBuilder sb2 = new StringBuilder("");
        char c6 = FORWARD_SLASH_CHAR;
        sb2.append(c6);
        if (!str.endsWith(sb2.toString())) {
            if (!str2.startsWith("" + c6)) {
                return str + c6 + str2;
            }
        }
        if (!str.endsWith("" + c6)) {
            if (!str2.startsWith("" + c6)) {
                if (str.endsWith("" + c6)) {
                }
                return "";
            }
        }
        return androidx.concurrent.futures.a.g(str, str2);
    }

    public static PackagePartName createPartName(String str) throws InvalidFormatException {
        try {
            return createPartName(toURI(str));
        } catch (URISyntaxException e) {
            throw new InvalidFormatException(e.getMessage());
        }
    }

    public static PackagePartName createPartName(String str, PackagePart packagePart) throws InvalidFormatException {
        try {
            return createPartName(resolvePartUri(packagePart.getPartName().getURI(), new URI(str)));
        } catch (URISyntaxException e) {
            throw new InvalidFormatException(e.getMessage());
        }
    }

    public static PackagePartName createPartName(URI uri, PackagePart packagePart) throws InvalidFormatException {
        return createPartName(resolvePartUri(packagePart.getPartName().getURI(), uri));
    }

    public static URI relativizeURI(URI uri, URI uri2) {
        return relativizeURI(uri, uri2, false);
    }
}
