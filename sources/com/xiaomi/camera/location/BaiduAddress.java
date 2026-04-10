package com.xiaomi.camera.location;

import A.C0542c0;
import A.C0594m2;
import A.C0644w3;
import A.M;
import A.N2;
import A.P;
import A.W;
import A.X;
import A3.H2;
import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.onetrack.api.be;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001:\u0003-./BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0010\u000f\u001a\u00020\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\tHÆ\u0003J\t\u0010$\u001a\u00020\u000bHÆ\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J_\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\b\u0002\u0010\u000f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020\u0005HÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0013¨\u00060"}, d2 = {"Lcom/xiaomi/camera/location/BaiduAddress;", "", "business", "", "cityCode", "", "formattedAddress", "formattedAddressPoi", "location", "Lcom/xiaomi/camera/location/BaiduAddress$Location;", "addressComponent", "Lcom/xiaomi/camera/location/BaiduAddress$AddressComponent;", "pois", "", "Lcom/xiaomi/camera/location/BaiduAddress$Poi;", "sematicDescription", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lcom/xiaomi/camera/location/BaiduAddress$Location;Lcom/xiaomi/camera/location/BaiduAddress$AddressComponent;Ljava/util/List;Ljava/lang/String;)V", "getBusiness", "()Ljava/lang/String;", "getCityCode", "()I", "getFormattedAddress", "getFormattedAddressPoi", "getLocation", "()Lcom/xiaomi/camera/location/BaiduAddress$Location;", "getAddressComponent", "()Lcom/xiaomi/camera/location/BaiduAddress$AddressComponent;", "getPois", "()Ljava/util/List;", "getSematicDescription", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "Location", "AddressComponent", "Poi", "reverse-geocoding_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class BaiduAddress {

    @SerializedName("addressComponent")
    private final AddressComponent addressComponent;

    @SerializedName("business")
    private final String business;

    @SerializedName("cityCode")
    private final int cityCode;

    @SerializedName("formatted_address")
    private final String formattedAddress;

    @SerializedName("formatted_address_poi")
    private final String formattedAddressPoi;

    @SerializedName("location")
    private final Location location;

    @SerializedName("pois")
    private final List<Poi> pois;

    @SerializedName("sematic_description")
    private final String sematicDescription;

    @Keep
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b1\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u007f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\u009f\u0001\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u0003HÆ\u0001J\u0013\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00109\u001a\u00020\u0005HÖ\u0001J\t\u0010:\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0016\u0010\n\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0016\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0016R\u0016\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016R\u0016\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0016R\u0016\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0016R\u0016\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0016R\u0016\u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0016R\u0016\u0010\u0011\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0016R\u0016\u0010\u0012\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0016¨\u0006;"}, d2 = {"Lcom/xiaomi/camera/location/BaiduAddress$AddressComponent;", "", "country", "", "countryCode", "", "countryCodeIso", "countryCodeIso2", be.f19890h, be.f19891i, "cityLevel", "district", "town", "townCode", "distance", "direction", "adcode", "street", "streetNumber", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCountry", "()Ljava/lang/String;", "getCountryCode", "()I", "getCountryCodeIso", "getCountryCodeIso2", "getProvince", "getCity", "getCityLevel", "getDistrict", "getTown", "getTownCode", "getDistance", "getDirection", "getAdcode", "getStreet", "getStreetNumber", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "equals", "", "other", "hashCode", "toString", "reverse-geocoding_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class AddressComponent {

        @SerializedName("adcode")
        private final String adcode;

        @SerializedName(be.f19891i)
        private final String city;

        @SerializedName("city_level")
        private final int cityLevel;

        @SerializedName("country")
        private final String country;

        @SerializedName("country_code")
        private final int countryCode;

        @SerializedName("country_code_iso")
        private final String countryCodeIso;

        @SerializedName("country_code_iso2")
        private final String countryCodeIso2;

        @SerializedName("direction")
        private final String direction;

        @SerializedName("distance")
        private final String distance;

        @SerializedName("district")
        private final String district;

        @SerializedName(be.f19890h)
        private final String province;

        @SerializedName("street")
        private final String street;

        @SerializedName("street_number")
        private final String streetNumber;

        @SerializedName("town")
        private final String town;

        @SerializedName("town_code")
        private final String townCode;

        public AddressComponent(String country, int i10, String countryCodeIso, String countryCodeIso2, String province, String city, int i11, String district, String town, String townCode, String distance, String direction, String adcode, String street, String streetNumber) {
            l.f(country, "country");
            l.f(countryCodeIso, "countryCodeIso");
            l.f(countryCodeIso2, "countryCodeIso2");
            l.f(province, "province");
            l.f(city, "city");
            l.f(district, "district");
            l.f(town, "town");
            l.f(townCode, "townCode");
            l.f(distance, "distance");
            l.f(direction, "direction");
            l.f(adcode, "adcode");
            l.f(street, "street");
            l.f(streetNumber, "streetNumber");
            this.country = country;
            this.countryCode = i10;
            this.countryCodeIso = countryCodeIso;
            this.countryCodeIso2 = countryCodeIso2;
            this.province = province;
            this.city = city;
            this.cityLevel = i11;
            this.district = district;
            this.town = town;
            this.townCode = townCode;
            this.distance = distance;
            this.direction = direction;
            this.adcode = adcode;
            this.street = street;
            this.streetNumber = streetNumber;
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCountry() {
            return this.country;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getTownCode() {
            return this.townCode;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getDistance() {
            return this.distance;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final String getDirection() {
            return this.direction;
        }

        /* JADX INFO: renamed from: component13, reason: from getter */
        public final String getAdcode() {
            return this.adcode;
        }

        /* JADX INFO: renamed from: component14, reason: from getter */
        public final String getStreet() {
            return this.street;
        }

        /* JADX INFO: renamed from: component15, reason: from getter */
        public final String getStreetNumber() {
            return this.streetNumber;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getCountryCode() {
            return this.countryCode;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getCountryCodeIso() {
            return this.countryCodeIso;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getCountryCodeIso2() {
            return this.countryCodeIso2;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getProvince() {
            return this.province;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getCity() {
            return this.city;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final int getCityLevel() {
            return this.cityLevel;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getDistrict() {
            return this.district;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getTown() {
            return this.town;
        }

        public final AddressComponent copy(String country, int countryCode, String countryCodeIso, String countryCodeIso2, String province, String city, int cityLevel, String district, String town, String townCode, String distance, String direction, String adcode, String street, String streetNumber) {
            l.f(country, "country");
            l.f(countryCodeIso, "countryCodeIso");
            l.f(countryCodeIso2, "countryCodeIso2");
            l.f(province, "province");
            l.f(city, "city");
            l.f(district, "district");
            l.f(town, "town");
            l.f(townCode, "townCode");
            l.f(distance, "distance");
            l.f(direction, "direction");
            l.f(adcode, "adcode");
            l.f(street, "street");
            l.f(streetNumber, "streetNumber");
            return new AddressComponent(country, countryCode, countryCodeIso, countryCodeIso2, province, city, cityLevel, district, town, townCode, distance, direction, adcode, street, streetNumber);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AddressComponent)) {
                return false;
            }
            AddressComponent addressComponent = (AddressComponent) other;
            return l.a(this.country, addressComponent.country) && this.countryCode == addressComponent.countryCode && l.a(this.countryCodeIso, addressComponent.countryCodeIso) && l.a(this.countryCodeIso2, addressComponent.countryCodeIso2) && l.a(this.province, addressComponent.province) && l.a(this.city, addressComponent.city) && this.cityLevel == addressComponent.cityLevel && l.a(this.district, addressComponent.district) && l.a(this.town, addressComponent.town) && l.a(this.townCode, addressComponent.townCode) && l.a(this.distance, addressComponent.distance) && l.a(this.direction, addressComponent.direction) && l.a(this.adcode, addressComponent.adcode) && l.a(this.street, addressComponent.street) && l.a(this.streetNumber, addressComponent.streetNumber);
        }

        public final String getAdcode() {
            return this.adcode;
        }

        public final String getCity() {
            return this.city;
        }

        public final int getCityLevel() {
            return this.cityLevel;
        }

        public final String getCountry() {
            return this.country;
        }

        public final int getCountryCode() {
            return this.countryCode;
        }

        public final String getCountryCodeIso() {
            return this.countryCodeIso;
        }

        public final String getCountryCodeIso2() {
            return this.countryCodeIso2;
        }

        public final String getDirection() {
            return this.direction;
        }

        public final String getDistance() {
            return this.distance;
        }

        public final String getDistrict() {
            return this.district;
        }

        public final String getProvince() {
            return this.province;
        }

        public final String getStreet() {
            return this.street;
        }

        public final String getStreetNumber() {
            return this.streetNumber;
        }

        public final String getTown() {
            return this.town;
        }

        public final String getTownCode() {
            return this.townCode;
        }

        public int hashCode() {
            return this.streetNumber.hashCode() + H2.b(H2.b(H2.b(H2.b(H2.b(H2.b(H2.b(C0594m2.a(this.cityLevel, H2.b(H2.b(H2.b(H2.b(C0594m2.a(this.countryCode, this.country.hashCode() * 31, 31), 31, this.countryCodeIso), 31, this.countryCodeIso2), 31, this.province), 31, this.city), 31), 31, this.district), 31, this.town), 31, this.townCode), 31, this.distance), 31, this.direction), 31, this.adcode), 31, this.street);
        }

        public String toString() {
            String str = this.country;
            int i10 = this.countryCode;
            String str2 = this.countryCodeIso;
            String str3 = this.countryCodeIso2;
            String str4 = this.province;
            String str5 = this.city;
            int i11 = this.cityLevel;
            String str6 = this.district;
            String str7 = this.town;
            String str8 = this.townCode;
            String str9 = this.distance;
            String str10 = this.direction;
            String str11 = this.adcode;
            String str12 = this.street;
            String str13 = this.streetNumber;
            StringBuilder sbH = M.h("AddressComponent(country=", str, ", countryCode=", i10, ", countryCodeIso=");
            X.o(sbH, str2, ", countryCodeIso2=", str3, ", province=");
            X.o(sbH, str4, ", city=", str5, ", cityLevel=");
            N2.j(sbH, i11, ", district=", str6, ", town=");
            X.o(sbH, str7, ", townCode=", str8, ", distance=");
            X.o(sbH, str9, ", direction=", str10, ", adcode=");
            X.o(sbH, str11, ", street=", str12, ", streetNumber=");
            return W.h(sbH, str13, ")");
        }
    }

    @Keep
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/xiaomi/camera/location/BaiduAddress$Location;", "", "lat", "", "lng", "<init>", "(DD)V", "getLat", "()D", "getLng", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "reverse-geocoding_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Location {

        @SerializedName("lat")
        private final double lat;

        @SerializedName("lng")
        private final double lng;

        public Location(double d, double d10) {
            this.lat = d;
            this.lng = d10;
        }

        public static /* synthetic */ Location copy$default(Location location, double d, double d10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                d = location.lat;
            }
            if ((i10 & 2) != 0) {
                d10 = location.lng;
            }
            return location.copy(d, d10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final double getLat() {
            return this.lat;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final double getLng() {
            return this.lng;
        }

        public final Location copy(double lat, double lng) {
            return new Location(lat, lng);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Location)) {
                return false;
            }
            Location location = (Location) other;
            return Double.compare(this.lat, location.lat) == 0 && Double.compare(this.lng, location.lng) == 0;
        }

        public final double getLat() {
            return this.lat;
        }

        public final double getLng() {
            return this.lng;
        }

        public int hashCode() {
            return Double.hashCode(this.lng) + (Double.hashCode(this.lat) * 31);
        }

        public String toString() {
            double d = this.lat;
            double d10 = this.lng;
            StringBuilder sb2 = new StringBuilder("Location(lat=");
            sb2.append(d);
            sb2.append(", lng=");
            return C0542c0.j(sb2, d10, ")");
        }
    }

    @Keep
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b(\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\u0081\u0001\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u0003HÆ\u0001J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020/HÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0016\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0016\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0016\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0016\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012R\u0016\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0012¨\u00061"}, d2 = {"Lcom/xiaomi/camera/location/BaiduAddress$Poi;", "", "addr", "", "aoiName", "cp", "direction", "distance", "name", "poiType", "popularityLevel", "tag", "tel", "uid", "zip", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAddr", "()Ljava/lang/String;", "getAoiName", "getCp", "getDirection", "getDistance", "getName", "getPoiType", "getPopularityLevel", "getTag", "getTel", "getUid", "getZip", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "", "other", "hashCode", "", "toString", "reverse-geocoding_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Poi {

        @SerializedName("addr")
        private final String addr;

        @SerializedName("aoi_name")
        private final String aoiName;

        @SerializedName("cp")
        private final String cp;

        @SerializedName("direction")
        private final String direction;

        @SerializedName("distance")
        private final String distance;

        @SerializedName("name")
        private final String name;

        @SerializedName("poiType")
        private final String poiType;

        @SerializedName("popularity_level")
        private final String popularityLevel;

        @SerializedName("tag")
        private final String tag;

        @SerializedName("tel")
        private final String tel;

        @SerializedName("uid")
        private final String uid;

        @SerializedName("zip")
        private final String zip;

        public Poi(String addr, String aoiName, String cp, String direction, String distance, String name, String poiType, String popularityLevel, String tag, String tel, String uid, String zip) {
            l.f(addr, "addr");
            l.f(aoiName, "aoiName");
            l.f(cp, "cp");
            l.f(direction, "direction");
            l.f(distance, "distance");
            l.f(name, "name");
            l.f(poiType, "poiType");
            l.f(popularityLevel, "popularityLevel");
            l.f(tag, "tag");
            l.f(tel, "tel");
            l.f(uid, "uid");
            l.f(zip, "zip");
            this.addr = addr;
            this.aoiName = aoiName;
            this.cp = cp;
            this.direction = direction;
            this.distance = distance;
            this.name = name;
            this.poiType = poiType;
            this.popularityLevel = popularityLevel;
            this.tag = tag;
            this.tel = tel;
            this.uid = uid;
            this.zip = zip;
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAddr() {
            return this.addr;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getTel() {
            return this.tel;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getUid() {
            return this.uid;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final String getZip() {
            return this.zip;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAoiName() {
            return this.aoiName;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getCp() {
            return this.cp;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getDirection() {
            return this.direction;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getDistance() {
            return this.distance;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getPoiType() {
            return this.poiType;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getPopularityLevel() {
            return this.popularityLevel;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getTag() {
            return this.tag;
        }

        public final Poi copy(String addr, String aoiName, String cp, String direction, String distance, String name, String poiType, String popularityLevel, String tag, String tel, String uid, String zip) {
            l.f(addr, "addr");
            l.f(aoiName, "aoiName");
            l.f(cp, "cp");
            l.f(direction, "direction");
            l.f(distance, "distance");
            l.f(name, "name");
            l.f(poiType, "poiType");
            l.f(popularityLevel, "popularityLevel");
            l.f(tag, "tag");
            l.f(tel, "tel");
            l.f(uid, "uid");
            l.f(zip, "zip");
            return new Poi(addr, aoiName, cp, direction, distance, name, poiType, popularityLevel, tag, tel, uid, zip);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Poi)) {
                return false;
            }
            Poi poi = (Poi) other;
            return l.a(this.addr, poi.addr) && l.a(this.aoiName, poi.aoiName) && l.a(this.cp, poi.cp) && l.a(this.direction, poi.direction) && l.a(this.distance, poi.distance) && l.a(this.name, poi.name) && l.a(this.poiType, poi.poiType) && l.a(this.popularityLevel, poi.popularityLevel) && l.a(this.tag, poi.tag) && l.a(this.tel, poi.tel) && l.a(this.uid, poi.uid) && l.a(this.zip, poi.zip);
        }

        public final String getAddr() {
            return this.addr;
        }

        public final String getAoiName() {
            return this.aoiName;
        }

        public final String getCp() {
            return this.cp;
        }

        public final String getDirection() {
            return this.direction;
        }

        public final String getDistance() {
            return this.distance;
        }

        public final String getName() {
            return this.name;
        }

        public final String getPoiType() {
            return this.poiType;
        }

        public final String getPopularityLevel() {
            return this.popularityLevel;
        }

        public final String getTag() {
            return this.tag;
        }

        public final String getTel() {
            return this.tel;
        }

        public final String getUid() {
            return this.uid;
        }

        public final String getZip() {
            return this.zip;
        }

        public int hashCode() {
            return this.zip.hashCode() + H2.b(H2.b(H2.b(H2.b(H2.b(H2.b(H2.b(H2.b(H2.b(H2.b(this.addr.hashCode() * 31, 31, this.aoiName), 31, this.cp), 31, this.direction), 31, this.distance), 31, this.name), 31, this.poiType), 31, this.popularityLevel), 31, this.tag), 31, this.tel), 31, this.uid);
        }

        public String toString() {
            String str = this.addr;
            String str2 = this.aoiName;
            String str3 = this.cp;
            String str4 = this.direction;
            String str5 = this.distance;
            String str6 = this.name;
            String str7 = this.poiType;
            String str8 = this.popularityLevel;
            String str9 = this.tag;
            String str10 = this.tel;
            String str11 = this.uid;
            String str12 = this.zip;
            StringBuilder sbG = P.g("Poi(addr=", str, ", aoiName=", str2, ", cp=");
            X.o(sbG, str3, ", direction=", str4, ", distance=");
            X.o(sbG, str5, ", name=", str6, ", poiType=");
            X.o(sbG, str7, ", popularityLevel=", str8, ", tag=");
            X.o(sbG, str9, ", tel=", str10, ", uid=");
            return C0644w3.l(sbG, str11, ", zip=", str12, ")");
        }
    }

    public BaiduAddress(String business, int i10, String formattedAddress, String formattedAddressPoi, Location location, AddressComponent addressComponent, List<Poi> pois, String sematicDescription) {
        l.f(business, "business");
        l.f(formattedAddress, "formattedAddress");
        l.f(formattedAddressPoi, "formattedAddressPoi");
        l.f(location, "location");
        l.f(addressComponent, "addressComponent");
        l.f(pois, "pois");
        l.f(sematicDescription, "sematicDescription");
        this.business = business;
        this.cityCode = i10;
        this.formattedAddress = formattedAddress;
        this.formattedAddressPoi = formattedAddressPoi;
        this.location = location;
        this.addressComponent = addressComponent;
        this.pois = pois;
        this.sematicDescription = sematicDescription;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBusiness() {
        return this.business;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getCityCode() {
        return this.cityCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFormattedAddress() {
        return this.formattedAddress;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFormattedAddressPoi() {
        return this.formattedAddressPoi;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Location getLocation() {
        return this.location;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final AddressComponent getAddressComponent() {
        return this.addressComponent;
    }

    public final List<Poi> component7() {
        return this.pois;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSematicDescription() {
        return this.sematicDescription;
    }

    public final BaiduAddress copy(String business, int cityCode, String formattedAddress, String formattedAddressPoi, Location location, AddressComponent addressComponent, List<Poi> pois, String sematicDescription) {
        l.f(business, "business");
        l.f(formattedAddress, "formattedAddress");
        l.f(formattedAddressPoi, "formattedAddressPoi");
        l.f(location, "location");
        l.f(addressComponent, "addressComponent");
        l.f(pois, "pois");
        l.f(sematicDescription, "sematicDescription");
        return new BaiduAddress(business, cityCode, formattedAddress, formattedAddressPoi, location, addressComponent, pois, sematicDescription);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BaiduAddress)) {
            return false;
        }
        BaiduAddress baiduAddress = (BaiduAddress) other;
        return l.a(this.business, baiduAddress.business) && this.cityCode == baiduAddress.cityCode && l.a(this.formattedAddress, baiduAddress.formattedAddress) && l.a(this.formattedAddressPoi, baiduAddress.formattedAddressPoi) && l.a(this.location, baiduAddress.location) && l.a(this.addressComponent, baiduAddress.addressComponent) && l.a(this.pois, baiduAddress.pois) && l.a(this.sematicDescription, baiduAddress.sematicDescription);
    }

    public final AddressComponent getAddressComponent() {
        return this.addressComponent;
    }

    public final String getBusiness() {
        return this.business;
    }

    public final int getCityCode() {
        return this.cityCode;
    }

    public final String getFormattedAddress() {
        return this.formattedAddress;
    }

    public final String getFormattedAddressPoi() {
        return this.formattedAddressPoi;
    }

    public final Location getLocation() {
        return this.location;
    }

    public final List<Poi> getPois() {
        return this.pois;
    }

    public final String getSematicDescription() {
        return this.sematicDescription;
    }

    public int hashCode() {
        return this.sematicDescription.hashCode() + ((this.pois.hashCode() + ((this.addressComponent.hashCode() + ((this.location.hashCode() + H2.b(H2.b(C0594m2.a(this.cityCode, this.business.hashCode() * 31, 31), 31, this.formattedAddress), 31, this.formattedAddressPoi)) * 31)) * 31)) * 31);
    }

    public String toString() {
        String str = this.business;
        int i10 = this.cityCode;
        String str2 = this.formattedAddress;
        String str3 = this.formattedAddressPoi;
        Location location = this.location;
        AddressComponent addressComponent = this.addressComponent;
        List<Poi> list = this.pois;
        String str4 = this.sematicDescription;
        StringBuilder sbH = M.h("BaiduAddress(business=", str, ", cityCode=", i10, ", formattedAddress=");
        X.o(sbH, str2, ", formattedAddressPoi=", str3, ", location=");
        sbH.append(location);
        sbH.append(", addressComponent=");
        sbH.append(addressComponent);
        sbH.append(", pois=");
        sbH.append(list);
        sbH.append(", sematicDescription=");
        sbH.append(str4);
        sbH.append(")");
        return sbH.toString();
    }
}
