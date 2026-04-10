package org.apache.poi.openxml4j.opc;

import A3.H2;
import androidx.concurrent.futures.a;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.xiaomi.onetrack.util.ab;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.TreeMap;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.openxml4j.exceptions.InvalidOperationException;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;
import org.dom4j.Attribute;
import org.dom4j.Element;
import org.dom4j.io.SAXReader;

/* JADX INFO: loaded from: classes7.dex */
public final class PackageRelationshipCollection implements Iterable<PackageRelationship> {
    private static POILogger logger = POILogFactory.getLogger(PackageRelationshipCollection.class);
    private OPCPackage container;
    private PackagePartName partName;
    private PackagePart relationshipPart;
    private TreeMap<String, PackageRelationship> relationshipsByID;
    private TreeMap<String, PackageRelationship> relationshipsByType;
    private PackagePart sourcePart;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public PackageRelationshipCollection() {
        this.relationshipsByID = new TreeMap<>();
        this.relationshipsByType = new TreeMap<>();
    }

    private static PackagePartName getRelationshipPartName(PackagePart packagePart) throws InvalidOperationException {
        return PackagingURIHelper.getRelationshipPartName(packagePart == null ? PackagingURIHelper.PACKAGE_ROOT_PART_NAME : packagePart.getPartName());
    }

    private void parseRelationshipsPart(PackagePart packagePart) throws InvalidFormatException {
        try {
            SAXReader sAXReader = new SAXReader();
            logger.log(1, "Parsing relationship: " + packagePart.getPartName());
            Iterator itElementIterator = sAXReader.read(packagePart.getInputStream()).getRootElement().elementIterator(PackageRelationship.RELATIONSHIP_TAG_NAME);
            boolean z4 = false;
            while (itElementIterator.hasNext()) {
                Element element = (Element) itElementIterator.next();
                String value = element.attribute(PackageRelationship.ID_ATTRIBUTE_NAME).getValue();
                String value2 = element.attribute(PackageRelationship.TYPE_ATTRIBUTE_NAME).getValue();
                if (value2.equals(PackageRelationshipTypes.CORE_PROPERTIES)) {
                    if (z4) {
                        throw new InvalidFormatException("OPC Compliance error [M4.1]: there is more than one core properties relationship in the package !");
                    }
                    z4 = true;
                }
                Attribute attribute = element.attribute(PackageRelationship.TARGET_MODE_ATTRIBUTE_NAME);
                TargetMode targetMode = TargetMode.INTERNAL;
                if (attribute != null && !attribute.getValue().toLowerCase().equals("internal")) {
                    targetMode = TargetMode.EXTERNAL;
                }
                String value3 = "";
                try {
                    value3 = element.attribute(PackageRelationship.TARGET_ATTRIBUTE_NAME).getValue();
                    addRelationship(PackagingURIHelper.toURI(value3), targetMode, value2, value);
                } catch (URISyntaxException e) {
                    logger.log(7, (Object) ("Cannot convert " + value3 + " in a valid relationship URI-> ignored"), (Throwable) e);
                }
            }
        } catch (Exception e2) {
            logger.log(7, (Throwable) e2);
            throw new InvalidFormatException(e2.getMessage());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void addRelationship(PackageRelationship packageRelationship) {
        this.relationshipsByID.put(packageRelationship.getId(), packageRelationship);
        this.relationshipsByType.put(packageRelationship.getRelationshipType(), packageRelationship);
    }

    public void clear() {
        this.relationshipsByID.clear();
        this.relationshipsByType.clear();
    }

    public PackageRelationship getRelationship(int i10) {
        if (i10 < 0 || i10 > this.relationshipsByID.values().size()) {
            throw new IllegalArgumentException("index");
        }
        int i11 = 0;
        for (PackageRelationship packageRelationship : this.relationshipsByID.values()) {
            int i12 = i11 + 1;
            if (i10 == i11) {
                return packageRelationship;
            }
            i11 = i12;
        }
        return null;
    }

    public PackageRelationship getRelationshipByID(String str) {
        return this.relationshipsByID.get(str);
    }

    public PackageRelationshipCollection getRelationships(String str) {
        return new PackageRelationshipCollection(this, str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Iterable
    public Iterator<PackageRelationship> iterator() {
        return this.relationshipsByID.values().iterator();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void removeRelationship(String str) {
        PackageRelationship packageRelationship;
        TreeMap<String, PackageRelationship> treeMap = this.relationshipsByID;
        if (treeMap == null || this.relationshipsByType == null || (packageRelationship = treeMap.get(str)) == null) {
            return;
        }
        this.relationshipsByID.remove(packageRelationship.getId());
        this.relationshipsByType.values().remove(packageRelationship);
    }

    public int size() {
        return this.relationshipsByID.values().size();
    }

    public String toString() {
        String str;
        String strG;
        String strG2;
        String strG3;
        if (this.relationshipsByID == null) {
            str = "relationshipsByID=null";
        } else {
            str = this.relationshipsByID.size() + " relationship(s) = [";
        }
        PackagePart packagePart = this.relationshipPart;
        if (packagePart == null || packagePart._partName == null) {
            strG = a.g(str, ",relationshipPart=null");
        } else {
            StringBuilder sbI = H2.i(str, ab.b);
            sbI.append(this.relationshipPart._partName);
            strG = sbI.toString();
        }
        PackagePart packagePart2 = this.sourcePart;
        if (packagePart2 == null || packagePart2._partName == null) {
            strG2 = a.g(strG, ",sourcePart=null");
        } else {
            StringBuilder sbI2 = H2.i(strG, ab.b);
            sbI2.append(this.sourcePart._partName);
            strG2 = sbI2.toString();
        }
        if (this.partName != null) {
            StringBuilder sbI3 = H2.i(strG2, ab.b);
            sbI3.append(this.partName);
            strG3 = sbI3.toString();
        } else {
            strG3 = a.g(strG2, ",uri=null)");
        }
        return a.g(strG3, "]");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public Iterator<PackageRelationship> iterator(String str) {
        ArrayList arrayList = new ArrayList();
        for (PackageRelationship packageRelationship : this.relationshipsByID.values()) {
            if (packageRelationship.getRelationshipType().equals(str)) {
                arrayList.add(packageRelationship);
            }
        }
        return arrayList.iterator();
    }

    public PackageRelationship addRelationship(URI uri, TargetMode targetMode, String str, String str2) {
        String str3;
        String string;
        if (str2 == null) {
            int i10 = 0;
            do {
                StringBuilder sb2 = new StringBuilder("rId");
                i10++;
                sb2.append(i10);
                string = sb2.toString();
            } while (this.relationshipsByID.get(string) != null);
            str3 = string;
        } else {
            str3 = str2;
        }
        PackageRelationship packageRelationship = new PackageRelationship(this.container, this.sourcePart, uri, targetMode, str, str3);
        this.relationshipsByID.put(packageRelationship.getId(), packageRelationship);
        this.relationshipsByType.put(packageRelationship.getRelationshipType(), packageRelationship);
        return packageRelationship;
    }

    public PackageRelationshipCollection(PackageRelationshipCollection packageRelationshipCollection, String str) {
        this();
        for (PackageRelationship packageRelationship : packageRelationshipCollection.relationshipsByID.values()) {
            if (str == null || packageRelationship.getRelationshipType().equals(str)) {
                addRelationship(packageRelationship);
            }
        }
    }

    public void removeRelationship(PackageRelationship packageRelationship) {
        if (packageRelationship != null) {
            this.relationshipsByID.values().remove(packageRelationship);
            this.relationshipsByType.values().remove(packageRelationship);
            return;
        }
        throw new IllegalArgumentException("rel");
    }

    public PackageRelationshipCollection(OPCPackage oPCPackage) throws InvalidFormatException {
        this(oPCPackage, (PackagePart) null);
    }

    public PackageRelationshipCollection(PackagePart packagePart) throws InvalidFormatException {
        this(packagePart._container, packagePart);
    }

    public PackageRelationshipCollection(OPCPackage oPCPackage, PackagePart packagePart) throws InvalidFormatException {
        this();
        if (oPCPackage != null) {
            if (packagePart != null && packagePart.isRelationshipPart()) {
                throw new IllegalArgumentException("part");
            }
            this.container = oPCPackage;
            this.sourcePart = packagePart;
            this.partName = getRelationshipPartName(packagePart);
            if (oPCPackage.getPackageAccess() == PackageAccess.WRITE || !oPCPackage.containPart(this.partName)) {
                return;
            }
            PackagePart part = oPCPackage.getPart(this.partName);
            this.relationshipPart = part;
            parseRelationshipsPart(part);
            return;
        }
        throw new IllegalArgumentException(TtmlNode.RUBY_CONTAINER);
    }
}
