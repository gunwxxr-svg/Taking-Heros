package com.outfit7.talkingfriends.gui.view.videosharinggallery;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.outfit7.funnetworks.grid.GridManager;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.Util;
import com.outfit7.repackaged.com.google.gson.Gson;
import com.outfit7.talkingfriends.TalkingFriendsApplication;
import com.safedk.android.internal.special.SpecialsBridge;
import java.io.IOException;
import java.util.Collections;
import java.util.Hashtable;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class VideoSharingGallery {
    private static final String PREF_GALLERY_BLACKLIST = "galleryBlacklist";
    private static final String PREF_MY_GALLERY_LIST = "myGalleryList";
    private static final String PREF_NEW_GALLERY_LIST = "newGalleryList";
    private static final String PREF_TOP_GALLERY_LIST = "topGalleryList";
    private static VideoSharingGallery instance;
    private Handler handler;
    private List<VideoSharingGalleryObject> topList = Collections.synchronizedList(new LinkedList());
    private List<VideoSharingGalleryObject> newList = Collections.synchronizedList(new LinkedList());
    private List<VideoSharingGalleryObject> myList = Collections.synchronizedList(new LinkedList());
    private Hashtable<String, String> blacklist = new Hashtable<>();
    private Object lock = new Object();
    private boolean listsLoaded = false;
    private HandlerThread handlerThread = new HandlerThread("VideoSharingGalleryThread");

    private VideoSharingGallery() {
        this.handlerThread.start();
        Looper looper = this.handlerThread.getLooper();
        this.handler = new Handler(looper);
    }

    public static synchronized VideoSharingGallery getInstance() {
        if (instance == null) {
            instance = new VideoSharingGallery();
            TalkingFriendsApplication.prefToData(TalkingFriendsApplication.getMainActivity(), PREF_TOP_GALLERY_LIST);
            TalkingFriendsApplication.prefToData(TalkingFriendsApplication.getMainActivity(), PREF_NEW_GALLERY_LIST);
            TalkingFriendsApplication.prefToData(TalkingFriendsApplication.getMainActivity(), PREF_MY_GALLERY_LIST);
            TalkingFriendsApplication.prefToData(TalkingFriendsApplication.getMainActivity(), PREF_GALLERY_BLACKLIST);
        }
        return instance;
    }

    public void loadVideoList(final Context context) {
        this.handler.post(new Runnable() { // from class: com.outfit7.talkingfriends.gui.view.videosharinggallery.VideoSharingGallery.1
            @Override // java.lang.Runnable
            public void run() {
                synchronized (VideoSharingGallery.this.lock) {
                    VideoSharingGallery.this.loadVideoListInternal(context);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadVideoListInternal(Context context) throws Throwable {
        this.listsLoaded = false;
        try {
            String data = Util.retrieveData(context, GridManager.JSON_VIDEO_LIST);
            if (data != null) {
                JSONObject json = new JSONObject(data);
                if (json.has(GridManager.JSON_NEW_LIST) && json.has(GridManager.JSON_TOP_LIST)) {
                    try {
                        loadList(json.getJSONArray(GridManager.JSON_NEW_LIST), this.newList);
                        loadList(json.getJSONArray(GridManager.JSON_TOP_LIST), this.topList);
                        this.listsLoaded = true;
                        saveList(PREF_TOP_GALLERY_LIST, this.topList);
                        saveList(PREF_NEW_GALLERY_LIST, this.newList);
                    } catch (JSONException e) {
                        Logger.error(e.getMessage());
                    }
                }
            } else {
                Logger.warning("'videoLists' from retrieveData() is null");
            }
        } catch (Exception e2) {
            Logger.error(e2.getMessage());
        }
    }

    private boolean loadList(JSONArray jsonArray, List<VideoSharingGalleryObject> listToFill) {
        listToFill.clear();
        for (int i = 0; i < jsonArray.length(); i++) {
            try {
                VideoSharingGalleryObject tempObject = VideoSharingGalleryObject.parseJSONVideoListObject(jsonArray.getJSONObject(i));
                if (tempObject != null && this.blacklist != null && SpecialsBridge.hashtableGet(this.blacklist, tempObject.getVideoId()) == null) {
                    listToFill.add(tempObject);
                }
            } catch (JSONException e) {
                e.printStackTrace();
                Logger.error(e.getMessage());
                return false;
            }
        }
        return true;
    }

    public void saveListAsync(final String preferencesKey, final List<VideoSharingGalleryObject> list) {
        this.handler.post(new Runnable() { // from class: com.outfit7.talkingfriends.gui.view.videosharinggallery.VideoSharingGallery.2
            @Override // java.lang.Runnable
            public void run() throws Throwable {
                VideoSharingGallery.this.saveList(preferencesKey, list);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void saveList(String preferencesKey, List<VideoSharingGalleryObject> list) throws Throwable {
        Gson gson = new Gson();
        VideoSharingGalleryObject[] galleryObjects = new VideoSharingGalleryObject[list.size()];
        for (int i = 0; i < list.size(); i++) {
            galleryObjects[i] = list.get(i);
            galleryObjects[i].setImpressionShown(false);
        }
        String json = gson.toJson(galleryObjects, VideoSharingGalleryObject[].class);
        try {
            Util.storeData(TalkingFriendsApplication.getMainActivity(), preferencesKey, json);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void loadList(String preferencesKey, List<VideoSharingGalleryObject> list) throws Throwable {
        list.clear();
        String json = null;
        try {
            json = Util.retrieveData(TalkingFriendsApplication.getMainActivity(), preferencesKey);
        } catch (IOException e) {
        }
        if (json != null) {
            Gson gson = new Gson();
            try {
                VideoSharingGalleryObject[] galleryObjects = (VideoSharingGalleryObject[]) gson.fromJson(json, VideoSharingGalleryObject[].class);
                if (galleryObjects != null) {
                    for (VideoSharingGalleryObject galleryObject : galleryObjects) {
                        if (galleryObject != null && galleryObject.getVideoId() != null && (this.blacklist == null || SpecialsBridge.hashtableGet(this.blacklist, galleryObject.getVideoId()) == null)) {
                            list.add(galleryObject);
                        }
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    private void saveHashtable(String preferencesKey, Hashtable<String, String> hashtable) throws Throwable {
        Gson gson = new Gson();
        String[] galleryObjects = new String[hashtable.size()];
        int i = 0;
        for (String string : hashtable.values()) {
            galleryObjects[i] = string;
            i++;
        }
        String json = gson.toJson(galleryObjects, String[].class);
        try {
            Util.storeData(TalkingFriendsApplication.getMainActivity(), preferencesKey, json);
        } catch (IOException e) {
        }
    }

    private void loadHashtable(String preferencesKey, Hashtable<String, String> hashtable) throws Throwable {
        hashtable.clear();
        String json = null;
        try {
            json = Util.retrieveData(TalkingFriendsApplication.getMainActivity(), preferencesKey);
        } catch (IOException e) {
        }
        if (json != null) {
            Gson gson = new Gson();
            String[] galleryObjects = (String[]) gson.fromJson(json, String[].class);
            if (galleryObjects != null) {
                for (String galleryObject : galleryObjects) {
                    SpecialsBridge.hashtablePut(hashtable, galleryObject, galleryObject);
                }
            }
        }
    }

    public void saveLists() {
        synchronized (this.lock) {
            saveHashtable(PREF_GALLERY_BLACKLIST, this.blacklist);
            saveList(PREF_TOP_GALLERY_LIST, this.topList);
            saveList(PREF_NEW_GALLERY_LIST, this.newList);
            saveList(PREF_MY_GALLERY_LIST, this.myList);
        }
    }

    public void loadListsAsync() {
        this.handler.post(new Runnable() { // from class: com.outfit7.talkingfriends.gui.view.videosharinggallery.VideoSharingGallery.3
            @Override // java.lang.Runnable
            public void run() {
                synchronized (VideoSharingGallery.this.lock) {
                    VideoSharingGallery.this.loadLists();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadLists() throws Throwable {
        this.listsLoaded = false;
        loadHashtable(PREF_GALLERY_BLACKLIST, this.blacklist);
        loadList(PREF_TOP_GALLERY_LIST, this.topList);
        loadList(PREF_NEW_GALLERY_LIST, this.newList);
        loadList(PREF_MY_GALLERY_LIST, this.myList);
        this.listsLoaded = true;
    }

    public boolean addToMyList(VideoSharingGalleryObject galleryObject) {
        boolean z = false;
        synchronized (this.lock) {
            if (!this.myList.contains(galleryObject)) {
                this.myList.add(0, galleryObject);
                z = true;
            }
        }
        return z;
    }

    public void addToBlacklist(String videoId) {
        SpecialsBridge.hashtablePut(this.blacklist, videoId, videoId);
    }

    public List<VideoSharingGalleryObject> getTopList() {
        return this.topList;
    }

    public List<VideoSharingGalleryObject> getNewList() {
        return this.newList;
    }

    public List<VideoSharingGalleryObject> getMyList() {
        return this.myList;
    }

    public Hashtable<String, String> getBlacklist() {
        return this.blacklist;
    }

    public boolean isListsLoaded() {
        return this.listsLoaded;
    }
}
