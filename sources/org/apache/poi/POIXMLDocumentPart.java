package org.apache.poi;

import java.io.IOException;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.openxml4j.exceptions.OpenXML4JException;
import org.apache.poi.openxml4j.exceptions.PartAlreadyExistsException;
import org.apache.poi.openxml4j.opc.OPCPackage;
import org.apache.poi.openxml4j.opc.PackagePart;
import org.apache.poi.openxml4j.opc.PackagePartName;
import org.apache.poi.openxml4j.opc.PackageRelationship;
import org.apache.poi.openxml4j.opc.PackageRelationshipCollection;
import org.apache.poi.openxml4j.opc.PackageRelationshipTypes;
import org.apache.poi.openxml4j.opc.PackagingURIHelper;
import org.apache.poi.openxml4j.opc.TargetMode;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;
import org.apache.xmlbeans.XmlOptions;

/* JADX INFO: loaded from: classes7.dex */
public class POIXMLDocumentPart {
    public static final XmlOptions DEFAULT_XML_OPTIONS;
    private static final POILogger logger = POILogFactory.getLogger(POIXMLDocumentPart.class);
    private PackagePart packagePart;
    private PackageRelationship packageRel;
    private POIXMLDocumentPart parent;
    private Map<String, POIXMLDocumentPart> relations = new LinkedHashMap();
    private int relationCounter = 0;

    static {
        XmlOptions xmlOptions = new XmlOptions();
        DEFAULT_XML_OPTIONS = xmlOptions;
        xmlOptions.setSaveOuter();
        xmlOptions.setUseDefaultNamespace();
        xmlOptions.setSaveAggressiveNamespaces();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public POIXMLDocumentPart(OPCPackage oPCPackage) {
        PackageRelationship relationship = oPCPackage.getRelationshipsByType(PackageRelationshipTypes.CORE_DOCUMENT).getRelationship(0);
        this.packagePart = oPCPackage.getPart(relationship);
        this.packageRel = relationship;
    }

    public final void addRelation(String str, POIXMLDocumentPart pOIXMLDocumentPart) {
        this.relations.put(str, pOIXMLDocumentPart);
        pOIXMLDocumentPart.incrementRelationCounter();
    }

    public void commit() throws IOException {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final POIXMLDocumentPart createRelationship(POIXMLRelation pOIXMLRelation, POIXMLFactory pOIXMLFactory) {
        return createRelationship(pOIXMLRelation, pOIXMLFactory, -1, false);
    }

    public int decrementRelationCounter() {
        int i10 = this.relationCounter - 1;
        this.relationCounter = i10;
        return i10;
    }

    public final PackagePart getPackagePart() {
        return this.packagePart;
    }

    public final PackageRelationship getPackageRelationship() {
        return this.packageRel;
    }

    public final POIXMLDocumentPart getParent() {
        return this.parent;
    }

    public final POIXMLDocumentPart getRelationById(String str) {
        return this.relations.get(str);
    }

    public int getRelationCounter() {
        return this.relationCounter;
    }

    public final String getRelationId(POIXMLDocumentPart pOIXMLDocumentPart) {
        for (Map.Entry<String, POIXMLDocumentPart> entry : this.relations.entrySet()) {
            if (entry.getValue() == pOIXMLDocumentPart) {
                return entry.getKey();
            }
        }
        return null;
    }

    public final List<POIXMLDocumentPart> getRelations() {
        return Collections.unmodifiableList(new ArrayList(this.relations.values()));
    }

    public PackagePart getTargetPart(PackageRelationship packageRelationship) throws InvalidFormatException {
        return getPackagePart().getRelatedPart(packageRelationship);
    }

    public int incrementRelationCounter() {
        int i10 = this.relationCounter + 1;
        this.relationCounter = i10;
        return i10;
    }

    public void onDocumentCreate() throws IOException {
    }

    public void onDocumentRead() throws IOException {
    }

    public void onDocumentRemove() throws IOException {
    }

    public final void onSave(Set<PackagePart> set) throws IOException {
        commit();
        set.add(getPackagePart());
        for (POIXMLDocumentPart pOIXMLDocumentPart : this.relations.values()) {
            if (!set.contains(pOIXMLDocumentPart.getPackagePart())) {
                pOIXMLDocumentPart.onSave(set);
            }
        }
    }

    public void read(POIXMLFactory pOIXMLFactory, Map<PackagePart, POIXMLDocumentPart> map) throws OpenXML4JException {
        PackagePart part;
        for (PackageRelationship packageRelationship : this.packagePart.getRelationships()) {
            if (packageRelationship.getTargetMode() == TargetMode.INTERNAL) {
                URI targetURI = packageRelationship.getTargetURI();
                if (targetURI.getRawFragment() != null) {
                    part = null;
                } else {
                    part = this.packagePart.getPackage().getPart(PackagingURIHelper.createPartName(targetURI));
                    if (part == null) {
                        logger.log(7, "Skipped invalid entry " + packageRelationship.getTargetURI());
                    }
                }
                if (map.containsKey(part)) {
                    addRelation(packageRelationship.getId(), map.get(part));
                } else {
                    POIXMLDocumentPart pOIXMLDocumentPartCreateDocumentPart = pOIXMLFactory.createDocumentPart(this, packageRelationship, part);
                    pOIXMLDocumentPartCreateDocumentPart.parent = this;
                    addRelation(packageRelationship.getId(), pOIXMLDocumentPartCreateDocumentPart);
                    if (part != null) {
                        map.put(part, pOIXMLDocumentPartCreateDocumentPart);
                        if (part.hasRelationships()) {
                            pOIXMLDocumentPartCreateDocumentPart.read(pOIXMLFactory, map);
                        }
                    }
                }
            }
        }
    }

    public final void rebase(OPCPackage oPCPackage) throws InvalidFormatException {
        PackageRelationshipCollection relationshipsByType = this.packagePart.getRelationshipsByType(PackageRelationshipTypes.CORE_DOCUMENT);
        if (relationshipsByType.size() == 1) {
            PackageRelationship relationship = relationshipsByType.getRelationship(0);
            this.packageRel = relationship;
            this.packagePart = this.packagePart.getRelatedPart(relationship);
        } else {
            throw new IllegalStateException("Tried to rebase using http://schemas.openxmlformats.org/officeDocument/2006/relationships/officeDocument but found " + relationshipsByType.size() + " parts of the right type");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void removeRelation(POIXMLDocumentPart pOIXMLDocumentPart) {
        removeRelation(pOIXMLDocumentPart, true);
    }

    public String toString() {
        PackagePart packagePart = this.packagePart;
        if (packagePart == null) {
            return null;
        }
        return packagePart.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final POIXMLDocumentPart createRelationship(POIXMLRelation pOIXMLRelation, POIXMLFactory pOIXMLFactory, int i10) {
        return createRelationship(pOIXMLRelation, pOIXMLFactory, i10, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final boolean removeRelation(POIXMLDocumentPart pOIXMLDocumentPart, boolean z4) {
        String relationId = getRelationId(pOIXMLDocumentPart);
        if (relationId == null) {
            return false;
        }
        pOIXMLDocumentPart.decrementRelationCounter();
        getPackagePart().removeRelationship(relationId);
        this.relations.remove(relationId);
        if (!z4 || pOIXMLDocumentPart.getRelationCounter() != 0) {
            return true;
        }
        try {
            pOIXMLDocumentPart.onDocumentRemove();
            getPackagePart().getPackage().removePart(pOIXMLDocumentPart.getPackagePart());
            return true;
        } catch (IOException e) {
            throw new POIXMLException(e);
        }
    }

    public final POIXMLDocumentPart createRelationship(POIXMLRelation pOIXMLRelation, POIXMLFactory pOIXMLFactory, int i10, boolean z4) {
        try {
            PackagePartName packagePartNameCreatePartName = PackagingURIHelper.createPartName(pOIXMLRelation.getFileName(i10));
            PackagePart packagePartCreatePart = this.packagePart.getPackage().createPart(packagePartNameCreatePartName, pOIXMLRelation.getContentType());
            PackageRelationship packageRelationshipAddRelationship = !z4 ? this.packagePart.addRelationship(packagePartNameCreatePartName, TargetMode.INTERNAL, pOIXMLRelation.getRelation()) : null;
            POIXMLDocumentPart pOIXMLDocumentPartNewDocumentPart = pOIXMLFactory.newDocumentPart(pOIXMLRelation);
            pOIXMLDocumentPartNewDocumentPart.packageRel = packageRelationshipAddRelationship;
            pOIXMLDocumentPartNewDocumentPart.packagePart = packagePartCreatePart;
            pOIXMLDocumentPartNewDocumentPart.parent = this;
            if (!z4) {
                addRelation(packageRelationshipAddRelationship.getId(), pOIXMLDocumentPartNewDocumentPart);
            }
            return pOIXMLDocumentPartNewDocumentPart;
        } catch (PartAlreadyExistsException e) {
            throw e;
        } catch (Exception e2) {
            throw new POIXMLException(e2);
        }
    }

    public POIXMLDocumentPart() {
    }

    public POIXMLDocumentPart(PackagePart packagePart, PackageRelationship packageRelationship) {
        this.packagePart = packagePart;
        this.packageRel = packageRelationship;
    }

    public POIXMLDocumentPart(POIXMLDocumentPart pOIXMLDocumentPart, PackagePart packagePart, PackageRelationship packageRelationship) {
        this.packagePart = packagePart;
        this.packageRel = packageRelationship;
        this.parent = pOIXMLDocumentPart;
    }
}
