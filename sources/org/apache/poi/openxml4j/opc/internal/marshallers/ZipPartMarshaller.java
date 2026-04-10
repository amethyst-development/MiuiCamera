package org.apache.poi.openxml4j.opc.internal.marshallers;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URI;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import org.apache.poi.openxml4j.exceptions.OpenXML4JException;
import org.apache.poi.openxml4j.opc.PackageNamespaces;
import org.apache.poi.openxml4j.opc.PackagePart;
import org.apache.poi.openxml4j.opc.PackagePartName;
import org.apache.poi.openxml4j.opc.PackageRelationship;
import org.apache.poi.openxml4j.opc.PackageRelationshipCollection;
import org.apache.poi.openxml4j.opc.PackagingURIHelper;
import org.apache.poi.openxml4j.opc.StreamHelper;
import org.apache.poi.openxml4j.opc.TargetMode;
import org.apache.poi.openxml4j.opc.internal.PartMarshaller;
import org.apache.poi.openxml4j.opc.internal.ZipHelper;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;
import org.dom4j.Document;
import org.dom4j.DocumentHelper;
import org.dom4j.Element;
import org.dom4j.Namespace;
import org.dom4j.QName;

/* JADX INFO: loaded from: classes7.dex */
public final class ZipPartMarshaller implements PartMarshaller {
    private static POILogger logger = POILogFactory.getLogger(ZipPartMarshaller.class);

    public static boolean marshallRelationshipPart(PackageRelationshipCollection packageRelationshipCollection, PackagePartName packagePartName, ZipOutputStream zipOutputStream) {
        String string;
        Document documentCreateDocument = DocumentHelper.createDocument();
        Element elementAddElement = documentCreateDocument.addElement(new QName(PackageRelationship.RELATIONSHIPS_TAG_NAME, Namespace.get("", PackageNamespaces.RELATIONSHIPS)));
        URI sourcePartUriFromRelationshipPartUri = PackagingURIHelper.getSourcePartUriFromRelationshipPartUri(packagePartName.getURI());
        for (PackageRelationship packageRelationship : packageRelationshipCollection) {
            Element elementAddElement2 = elementAddElement.addElement(PackageRelationship.RELATIONSHIP_TAG_NAME);
            elementAddElement2.addAttribute(PackageRelationship.ID_ATTRIBUTE_NAME, packageRelationship.getId());
            elementAddElement2.addAttribute(PackageRelationship.TYPE_ATTRIBUTE_NAME, packageRelationship.getRelationshipType());
            URI targetURI = packageRelationship.getTargetURI();
            if (packageRelationship.getTargetMode() == TargetMode.EXTERNAL) {
                string = targetURI.toString();
                elementAddElement2.addAttribute(PackageRelationship.TARGET_MODE_ATTRIBUTE_NAME, "External");
            } else {
                string = PackagingURIHelper.relativizeURI(sourcePartUriFromRelationshipPartUri, packageRelationship.getTargetURI(), true).toString();
            }
            elementAddElement2.addAttribute(PackageRelationship.TARGET_ATTRIBUTE_NAME, string);
        }
        documentCreateDocument.normalize();
        try {
            zipOutputStream.putNextEntry(new ZipEntry(ZipHelper.getZipURIFromOPCName(packagePartName.getURI().toASCIIString()).getPath()));
            if (!StreamHelper.saveXmlInStream(documentCreateDocument, zipOutputStream)) {
                return false;
            }
            zipOutputStream.closeEntry();
            return true;
        } catch (IOException e) {
            logger.log(7, (Object) ("Cannot create zip entry " + packagePartName), (Throwable) e);
            return false;
        }
    }

    @Override // org.apache.poi.openxml4j.opc.internal.PartMarshaller
    public boolean marshall(PackagePart packagePart, OutputStream outputStream) throws OpenXML4JException {
        int i10;
        if (!(outputStream instanceof ZipOutputStream)) {
            logger.log(7, "Unexpected class ".concat(outputStream.getClass().getName()));
            throw new OpenXML4JException("ZipOutputStream expected !");
        }
        ZipOutputStream zipOutputStream = (ZipOutputStream) outputStream;
        try {
            zipOutputStream.putNextEntry(new ZipEntry(ZipHelper.getZipItemNameFromOPCName(packagePart.getPartName().getURI().getPath())));
            InputStream inputStream = packagePart.getInputStream();
            byte[] bArr = new byte[8192];
            while (inputStream.available() > 0 && (i10 = inputStream.read(bArr)) != -1) {
                zipOutputStream.write(bArr, 0, i10);
            }
            zipOutputStream.closeEntry();
            if (!packagePart.hasRelationships()) {
                return true;
            }
            marshallRelationshipPart(packagePart.getRelationships(), PackagingURIHelper.getRelationshipPartName(packagePart.getPartName()), zipOutputStream);
            return true;
        } catch (IOException e) {
            logger.log(7, (Object) ("Cannot write: " + packagePart.getPartName() + ": in ZIP"), (Throwable) e);
            return false;
        }
    }
}
