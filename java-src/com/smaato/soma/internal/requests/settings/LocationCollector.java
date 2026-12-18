package com.smaato.soma.internal.requests.settings;

import android.content.Context;
import android.location.Address;
import android.location.Criteria;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.ironsource.sdk.constants.LocationConst;
import com.smaato.soma.debug.DebugCategory;
import com.smaato.soma.debug.Debugger;
import com.smaato.soma.debug.LogMessage;
import com.smaato.soma.internal.requests.SomaGdprFetcher;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.springframework.util.ResourceUtils;

/* JADX INFO: loaded from: classes4.dex */
public class LocationCollector implements LocationListener {
    private static final String TAG = "Location_Collector";
    private final Context applicationContext;
    private GeocoderWrapper geocoder;
    private LocationManager locationManager;
    private double mLatitude = 0.0d;
    private double mLongitude = 0.0d;
    private double mAltitude = 0.0d;

    /* JADX INFO: loaded from: classes3.dex */
    public interface GeocoderWrapper {
        List<Address> getFromLocation(double d, double d2, int i) throws IOException;
    }

    public LocationCollector(Context applicationContext, LocationManager locationManager, GeocoderWrapper geocoder) {
        this.applicationContext = applicationContext;
        this.locationManager = locationManager;
        this.geocoder = geocoder;
    }

    public void destroy() {
        try {
            setLocationUpdateEnabled(false);
            this.locationManager = null;
            this.geocoder = null;
        } catch (Exception e) {
        }
    }

    @Override // android.location.LocationListener
    public void onLocationChanged(Location location) {
        if (location != null) {
            this.mLatitude = location.getLatitude();
            this.mLongitude = location.getLongitude();
            this.mAltitude = location.getAltitude();
            return;
        }
        resetLocation();
    }

    private void resetLocation() {
        this.mLatitude = 0.0d;
        this.mLongitude = 0.0d;
        this.mAltitude = 0.0d;
    }

    @Override // android.location.LocationListener
    public void onProviderDisabled(String provider) {
        resetLocation();
    }

    @Override // android.location.LocationListener
    public void onProviderEnabled(String provider) {
    }

    @Override // android.location.LocationListener
    public void onStatusChanged(String provider, int status, Bundle extras) {
    }

    public final void setLocationUpdateEnabled(boolean locationUpdateEnabled) {
        String best;
        Debugger.methodStart(new Object() { // from class: com.smaato.soma.internal.requests.settings.LocationCollector.1
        });
        if (locationUpdateEnabled && (best = getBestProvider()) != null) {
            Debugger.showLog(new LogMessage(TAG, "Best location provider: " + best, 1, DebugCategory.INFO));
            this.locationManager.requestLocationUpdates(best, 300000L, 0.0f, this);
        } else {
            this.locationManager.removeUpdates(this);
        }
    }

    private String getBestProvider() {
        Criteria criteria = new Criteria();
        criteria.setAccuracy(2);
        criteria.setPowerRequirement(1);
        return this.locationManager.getBestProvider(criteria, true);
    }

    public Map<String, String> getRequestParameters(double latitude, double longitude) {
        if (longitude == 0.0d || latitude == 0.0d) {
            latitude = this.mLatitude;
            longitude = this.mLongitude;
        }
        Map<String, String> params = new HashMap<>();
        if ((latitude != 0.0d || longitude != 0.0d) && isValidPosition(latitude, longitude)) {
            if (SomaGdprFetcher.isLocationAccessEnabled(this.applicationContext)) {
                params.put("gps", String.format(Locale.US, "%.6f,%.6f", Double.valueOf(latitude), Double.valueOf(longitude)));
            }
            if (this.mAltitude != 0.0d) {
                params.put(LocationConst.ALTITUDE, String.format(Locale.US, "%.6f", Double.valueOf(this.mAltitude)));
            }
            Address mAddress = getAddressFromLocation(latitude, longitude);
            if (mAddress != null) {
                String country = mAddress.getCountryName();
                if (!TextUtils.isEmpty(country)) {
                    params.put("country", country);
                }
                String zip = mAddress.getPostalCode();
                if (!TextUtils.isEmpty(zip)) {
                    params.put(ResourceUtils.URL_PROTOCOL_ZIP, zip);
                }
                String countryCode = mAddress.getCountryCode();
                if (!TextUtils.isEmpty(countryCode)) {
                    params.put("countrycode", countryCode);
                }
            }
        }
        return params;
    }

    private boolean isValidPosition(double latitude, double longitude) {
        return latitude >= -90.0d && latitude <= 90.0d && longitude >= -180.0d && longitude <= 180.0d;
    }

    private Address getAddressFromLocation(double latitude, double longitude) {
        if (this.geocoder == null) {
            return null;
        }
        List<Address> mAddresses = null;
        try {
            mAddresses = this.geocoder.getFromLocation(latitude, longitude, 1);
        } catch (IOException e) {
            Debugger.showLog(new LogMessage(TAG, "Reverse Geocoding failed", 2, DebugCategory.ERROR));
        }
        if (mAddresses == null || mAddresses.size() <= 0) {
            return null;
        }
        return mAddresses.get(0);
    }

    public final double getLongitude() {
        return this.mLongitude;
    }

    public final void setLongitude(double longitude) {
        this.mLongitude = longitude;
    }

    public final double getLatitude() {
        return this.mLatitude;
    }

    public final void setLatitude(double latitude) {
        this.mLatitude = latitude;
    }
}
