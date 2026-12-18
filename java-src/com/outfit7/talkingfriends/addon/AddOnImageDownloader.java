package com.outfit7.talkingfriends.addon;

import android.content.Context;
import com.outfit7.funnetworks.util.Util;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class AddOnImageDownloader {
    private final Context context;
    private final ThreadPoolExecutor executor = new ThreadPoolExecutor(0, 1, 10, TimeUnit.SECONDS, new LinkedBlockingQueue());
    private final StoreInventory storeInventory;

    public AddOnImageDownloader(Context context, StoreInventory storeInventory) {
        this.context = context;
        this.storeInventory = storeInventory;
    }

    public void checkAndDownload(AddOnCategory category) {
        if (!category.getId().equals(AddOnCategory.DRINKS_CATEGORY_ID)) {
            String iconUrlS = this.storeInventory.getCategoryIconUrl(category);
            URL iconUrl = createUrl(iconUrlS);
            this.executor.submit(createDownloader(iconUrl));
        }
    }

    public void checkAndDownload(AddOn addOn) {
        if (!addOn.getCategoryMap().containsKey(AddOnCategory.DRINKS_CATEGORY_ID)) {
            String iconUrlS = this.storeInventory.getIconUrl(addOn);
            URL iconUrl = createUrl(iconUrlS);
            this.executor.submit(createDownloader(iconUrl));
            String imageUrlS = this.storeInventory.getPreviewOnUrl(addOn);
            URL imageUrl = createUrl(imageUrlS);
            this.executor.submit(createDownloader(imageUrl));
        }
    }

    public void delete(AddOn addOn) {
        String iconUrlS = this.storeInventory.getIconUrl(addOn);
        URL iconUrl = createUrl(iconUrlS);
        Util.deleteFile(this.context, iconUrl);
        String imageUrlS = this.storeInventory.getPreviewOnUrl(addOn);
        URL imageUrl = createUrl(imageUrlS);
        Util.deleteFile(this.context, imageUrl);
    }

    private URL createUrl(String url) {
        try {
            return new URL(url);
        } catch (MalformedURLException e) {
            return null;
        }
    }

    private Callable<Void> createDownloader(final URL url) {
        Callable<Void> downloader = new Callable<Void>() { // from class: com.outfit7.talkingfriends.addon.AddOnImageDownloader.1
            @Override // java.util.concurrent.Callable
            public Void call() throws Exception {
                boolean exists = Util.checkFileExists(AddOnImageDownloader.this.context, url);
                if (!exists && AddOnImageDownloader.this.storeInventory.getHeight() == 1024) {
                    exists = Util.checkFileExists(AddOnImageDownloader.this.context, new URL(url.toString().replace(".1024.a.", ".1023.a.")));
                }
                if (!exists && Util.downloadToFile(AddOnImageDownloader.this.context, url) == null && AddOnImageDownloader.this.storeInventory.getHeight() == 1024) {
                    Util.downloadToFile(AddOnImageDownloader.this.context, new URL(url.toString().replace(".1024.a.", ".1023.a.")));
                    return null;
                }
                return null;
            }
        };
        return downloader;
    }
}
