package com.outfit7.talkingfriends.addon;

import android.content.Context;
import android.content.SharedPreferences;
import android.widget.Toast;
import com.outfit7.funnetworks.repackaged.com.google.common.base.Preconditions;
import com.outfit7.funnetworks.util.QueueDispatcher;
import com.outfit7.talkingfriends.Analytics;
import com.outfit7.talkingfriends.R;
import com.outfit7.talkingfriends.TalkingFriendsApplication;
import com.outfit7.talkingfriends.billing.PurchaseManager;
import com.outfit7.talkingfriends.billing.PurchaseStateChangeData;
import com.outfit7.talkingfriends.context.InitializingBean;
import com.outfit7.talkingfriends.event.CommonEvents;
import com.outfit7.talkingfriends.event.EventBus;
import com.outfit7.talkingfriends.event.EventListener;
import com.outfit7.talkingfriends.net.AddOnDownloader;
import com.outfit7.talkingfriends.net.AddOnDownloaderInterface;
import com.outfit7.talkingfriends.net.AddOnDownloaderQueueItem;
import com.outfit7.talkingfriends.vca.AddOnStock;
import com.outfit7.talkingfriends.vca.VcaManager;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.springframework.util.ObjectUtils;
import org.springframework.util.StringUtils;

/* JADX INFO: loaded from: classes5.dex */
public class AddOnManager implements InitializingBean, EventListener {
    private static final String PREF_ENABLED_ADD_ONS = "addOns.enabled";
    private static final String TAG = AddOnManager.class.getName();
    private LinkedHashMap<String, AddOnCategory> addOnCategories;
    private AddOnDownloader addOnDownloader;
    private AddOnImageDownloader addOnImageDownloader;
    private LinkedHashMap<String, AddOn> addOns;
    private LinkedHashSet<AddOn> boughtAddOns;
    private String buyingItemId;
    private final Context context;
    protected LinkedList<AddOn> enabledAddOns;
    private Runnable enabledAddOnsSaver;
    private EventBus eventBus;
    private AddOnCategory myItemsCategory;
    private PurchaseManager purchaseManager;
    private StoreInventory storeInventory;
    private VcaManager vcaManager;
    private long minMillisBeforeNextInstallProgressUpdate = 1000;
    private Set<String> deleteInProgress = new HashSet();

    public static boolean safedk_ObjectUtils_nullSafeEquals_3e162ad08d229301c8ce787838817549(Object p0, Object p1) {
        Logger.d("SpringFramework|SafeDK: Call> Lorg/springframework/util/ObjectUtils;->nullSafeEquals(Ljava/lang/Object;Ljava/lang/Object;)Z");
        if (!DexBridge.isSDKEnabled("org.springframework")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("org.springframework", "Lorg/springframework/util/ObjectUtils;->nullSafeEquals(Ljava/lang/Object;Ljava/lang/Object;)Z");
        boolean zNullSafeEquals = ObjectUtils.nullSafeEquals(p0, p1);
        startTimeStats.stopMeasure("Lorg/springframework/util/ObjectUtils;->nullSafeEquals(Ljava/lang/Object;Ljava/lang/Object;)Z");
        return zNullSafeEquals;
    }

    public static String[] safedk_StringUtils_commaDelimitedListToStringArray_4b32bf8ba2aec03a1e4b7572cae67036(String p0) {
        Logger.d("SpringFramework|SafeDK: Call> Lorg/springframework/util/StringUtils;->commaDelimitedListToStringArray(Ljava/lang/String;)[Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("org.springframework")) {
            return (String[]) DexBridge.generateEmptyObject("[Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("org.springframework", "Lorg/springframework/util/StringUtils;->commaDelimitedListToStringArray(Ljava/lang/String;)[Ljava/lang/String;");
        String[] strArrCommaDelimitedListToStringArray = StringUtils.commaDelimitedListToStringArray(p0);
        startTimeStats.stopMeasure("Lorg/springframework/util/StringUtils;->commaDelimitedListToStringArray(Ljava/lang/String;)[Ljava/lang/String;");
        return strArrCommaDelimitedListToStringArray;
    }

    public AddOnManager(Context context) {
        this.context = context;
    }

    @Override // com.outfit7.talkingfriends.context.InitializingBean
    public void afterPropertiesSet() {
        Preconditions.checkNotNull(this.context, "context must not be null");
        Preconditions.checkNotNull(this.eventBus, "eventBus must not be null");
        Preconditions.checkNotNull(this.purchaseManager, "purchaseManager must not be null");
        Preconditions.checkNotNull(this.vcaManager, "vcaManager must not be null");
        Preconditions.checkNotNull(this.addOnDownloader, "addOnDownloader must not be null");
        Preconditions.checkNotNull(this.storeInventory, "storeInventory must not be null");
        this.addOnImageDownloader = new AddOnImageDownloader(this.context, this.storeInventory);
        this.boughtAddOns = new LinkedHashSet<>();
        this.enabledAddOns = new LinkedList<>();
        this.eventBus.addListener(-202, this);
    }

    public void setupAddOns() {
        if (this.storeInventory.isReady()) {
            LinkedHashMap<String, AddOnCategory> addOnCatMap = AddOnUnmarshaller.unmarshallCategories(this.context);
            LinkedHashMap<String, AddOn> addOnMap = AddOnUnmarshaller.unmarshallAddOns(this.context, addOnCatMap);
            if (this.addOnCategories == null || this.addOns == null) {
                init(addOnCatMap, addOnMap);
            } else {
                merge(addOnCatMap, addOnMap);
            }
        }
    }

    private void init(LinkedHashMap<String, AddOnCategory> addOnCatMap, LinkedHashMap<String, AddOn> addOnMap) {
        if (addOnCatMap != null && addOnMap != null && !addOnCatMap.isEmpty() && !addOnMap.isEmpty()) {
            com.outfit7.funnetworks.util.Logger.debug(TAG, "Initializing add-ons...");
            LinkedHashSet<String> withdrawns = AddOnUnmarshaller.unmarshallWithdrawns(this.context);
            this.addOnCategories = addOnCatMap;
            this.addOns = addOnMap;
            this.myItemsCategory = this.addOnCategories.get(AddOnCategory.MY_ITEMS_CATEGORY_ID);
            Preconditions.checkNotNull(this.myItemsCategory, "No My items category");
            for (AddOnCategory cat : this.addOnCategories.values()) {
                this.addOnImageDownloader.checkAndDownload(cat);
            }
            SharedPreferences prefs = this.context.getSharedPreferences("prefs", 0);
            AddOnStock<String> stock = this.vcaManager.getAddOnStock();
            Preconditions.checkNotNull(stock, "stock must not be null. VcaManager must be inited before this");
            for (String id : stock) {
                AddOn addOn = this.addOns.get(id);
                if (addOn != null) {
                    this.boughtAddOns.add(addOn);
                    addOn.getCategoryMap().put(AddOnCategory.MY_ITEMS_CATEGORY_ID, this.myItemsCategory);
                }
            }
            String enabledList = prefs.getString(PREF_ENABLED_ADD_ONS, null);
            String[] enabledIds = safedk_StringUtils_commaDelimitedListToStringArray_4b32bf8ba2aec03a1e4b7572cae67036(enabledList);
            for (String id2 : enabledIds) {
                AddOn addOn2 = this.addOns.get(id2);
                if (addOn2 != null) {
                    this.enabledAddOns.add(addOn2);
                }
            }
            Set<String> boughtItems = this.purchaseManager.getBoughtIapIds();
            for (AddOn addOn3 : this.addOns.values()) {
                boolean purchased = (boughtItems == null || addOn3.getIapId() == null || !boughtItems.contains(addOn3.getIapId())) ? false : true;
                boolean bought = purchased || this.boughtAddOns.contains(addOn3);
                boolean withdrawn = withdrawns != null && withdrawns.contains(addOn3.getId());
                if (withdrawn) {
                    if (bought) {
                        addOn3.setState(AddOn.State.NOT_BOUGHT);
                        this.boughtAddOns.remove(addOn3);
                        this.enabledAddOns.remove(addOn3);
                        addOn3.getCategoryMap().remove(AddOnCategory.MY_ITEMS_CATEGORY_ID);
                        this.vcaManager.withdrawAddOnAtFullPrice(addOn3);
                        com.outfit7.funnetworks.util.Logger.info(TAG, "Add-on %s withdrawn", (Object) addOn3.getId());
                    }
                } else {
                    if (bought) {
                        AddOnDownloader.State installState = this.addOnDownloader.isAddOnInstalled(addOn3);
                        switch (installState) {
                            case INSTALLED:
                                boolean enabled = this.enabledAddOns.contains(addOn3);
                                addOn3.setState(enabled ? AddOn.State.ENABLED : AddOn.State.READY);
                                break;
                            case INSTALLED_BUT_UPDATABLE:
                                addOn3.setState(AddOn.State.TO_UPDATE);
                                if (this.enabledAddOns.remove(addOn3)) {
                                    com.outfit7.funnetworks.util.Logger.debug(TAG, "Add-on %s must be updated; disabled", (Object) addOn3.getId());
                                }
                                break;
                            case NOT_INSTALLED:
                                addOn3.setState(AddOn.State.BOUGHT_NOT_INSTALLED);
                                if (this.enabledAddOns.remove(addOn3)) {
                                    com.outfit7.funnetworks.util.Logger.debug(TAG, "Add-on %s not installed anymore; disabled", (Object) addOn3.getId());
                                }
                                break;
                            default:
                                throw new IllegalStateException("Unkown install state " + installState + " of add-on " + addOn3);
                        }
                    } else {
                        addOn3.setState(AddOn.State.NOT_BOUGHT);
                        boolean removed = this.enabledAddOns.remove(addOn3);
                        if (removed) {
                            com.outfit7.funnetworks.util.Logger.debug(TAG, "Add-on %s not bought anymore; disabled", (Object) addOn3.getId());
                        }
                    }
                    this.addOnImageDownloader.checkAndDownload(addOn3);
                }
            }
            com.outfit7.funnetworks.util.Logger.debug(TAG, "Got %s bought add-ons", (Object) Integer.valueOf(this.boughtAddOns.size()));
            com.outfit7.funnetworks.util.Logger.debug(TAG, "Got %s enabled add-ons", (Object) Integer.valueOf(this.enabledAddOns.size()));
            disableTooManyAddOns();
            saveEnabledAddOns();
            com.outfit7.funnetworks.util.Logger.debug(TAG, "Add-ons initialized");
        }
    }

    private void merge(LinkedHashMap<String, AddOnCategory> addOnCatMap, LinkedHashMap<String, AddOn> addOnMap) {
        if (addOnCatMap != null && addOnMap != null && !addOnCatMap.isEmpty() && !addOnMap.isEmpty()) {
            com.outfit7.funnetworks.util.Logger.debug(TAG, "Merging add-ons");
            List<AddOnChangeEvent> events = new LinkedList<>();
            for (AddOn r : addOnMap.values()) {
                AddOn c = this.addOns.get(r.getId());
                if (c == null) {
                    r.setState(AddOn.State.NOT_BOUGHT);
                    this.addOns.put(r.getId(), r);
                    this.addOnImageDownloader.checkAndDownload(r);
                    com.outfit7.funnetworks.util.Logger.debug(TAG, "New add-on %s added", (Object) r.getId());
                    this.eventBus.fireEvent(-300, r);
                } else {
                    boolean changed = false;
                    if (!c.getAnimationFolder().equals(r.getAnimationFolder())) {
                        c.setAnimationFolder(r.getAnimationFolder());
                        changed = true;
                    }
                    if (!c.getAnimationUrls().equals(r.getAnimationUrls())) {
                        c.setAnimationUrls(r.getAnimationUrls());
                        changed = true;
                    }
                    if (!c.getDescription().equals(r.getDescription())) {
                        c.setDescription(r.getDescription());
                        changed = true;
                    }
                    if (c.getPrice() != r.getPrice()) {
                        c.setPrice(r.getPrice());
                        changed = true;
                    }
                    if (!safedk_ObjectUtils_nullSafeEquals_3e162ad08d229301c8ce787838817549(c.getIapPrice(), r.getIapPrice())) {
                        c.setIapPrice(r.getIapPrice());
                        changed = true;
                    }
                    if (changed) {
                        AddOn.State state = c.getState();
                        switch (c.getState()) {
                            case NOT_BOUGHT:
                            case PENDING_PURCHASE:
                            case PURCHASE_ERROR:
                            case BOUGHT_NOT_INSTALLED:
                            case INSTALL_ERROR:
                            case TO_UPDATE:
                            case PENDING_INSTALL:
                            case DOWNLOADING:
                            case EXTRACTING:
                                break;
                            case READY:
                            case ENABLED:
                                AddOnDownloader.State installState = this.addOnDownloader.isAddOnInstalled(c);
                                if (installState == AddOnDownloader.State.INSTALLED_BUT_UPDATABLE) {
                                    c.setState(AddOn.State.TO_UPDATE);
                                    if (this.enabledAddOns.remove(c)) {
                                        com.outfit7.funnetworks.util.Logger.debug(TAG, "Add-on %s must be updated; disabled", (Object) c.getId());
                                    }
                                    com.outfit7.funnetworks.util.Logger.debug(TAG, "Add-on %s is for update", (Object) c.getId());
                                    AddOnChangeEvent event = new AddOnChangeEvent(c, state);
                                    events.add(event);
                                    if (!c.getCategoryMap().containsKey(AddOnCategory.DRINKS_CATEGORY_ID)) {
                                        this.addOnImageDownloader.checkAndDownload(c);
                                    }
                                }
                                break;
                            default:
                                throw new IllegalStateException("Unkown state " + state + " of add-on " + c);
                        }
                    } else {
                        continue;
                    }
                }
            }
            events.addAll(disableTooManyAddOns());
            if (!events.isEmpty()) {
                saveEnabledAddOns();
                this.eventBus.fireEvent(CommonEvents.ADDONS_CHANGED, events);
            }
        }
    }

    private void saveEnabledAddOns() {
        final List<String> ids = new ArrayList<>(this.enabledAddOns.size());
        for (AddOn addOn : this.enabledAddOns) {
            ids.add(addOn.getId());
        }
        if (this.enabledAddOnsSaver != null) {
            QueueDispatcher.getInstance().removeCallbacks(this.enabledAddOnsSaver);
        }
        this.enabledAddOnsSaver = new Runnable() { // from class: com.outfit7.talkingfriends.addon.AddOnManager.1
            public static String safedk_StringUtils_collectionToCommaDelimitedString_57cfa353b0532ff387c3b7e2d3e63aad(Collection p0) {
                Logger.d("SpringFramework|SafeDK: Call> Lorg/springframework/util/StringUtils;->collectionToCommaDelimitedString(Ljava/util/Collection;)Ljava/lang/String;");
                if (!DexBridge.isSDKEnabled("org.springframework")) {
                    return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("org.springframework", "Lorg/springframework/util/StringUtils;->collectionToCommaDelimitedString(Ljava/util/Collection;)Ljava/lang/String;");
                String strCollectionToCommaDelimitedString = StringUtils.collectionToCommaDelimitedString(p0);
                startTimeStats.stopMeasure("Lorg/springframework/util/StringUtils;->collectionToCommaDelimitedString(Ljava/util/Collection;)Ljava/lang/String;");
                return strCollectionToCommaDelimitedString;
            }

            @Override // java.lang.Runnable
            public void run() {
                SharedPreferences.Editor editor = AddOnManager.this.context.getSharedPreferences("prefs", 0).edit();
                String list = safedk_StringUtils_collectionToCommaDelimitedString_57cfa353b0532ff387c3b7e2d3e63aad(ids);
                editor.putString(AddOnManager.PREF_ENABLED_ADD_ONS, list);
                editor.apply();
            }
        };
        QueueDispatcher.getInstance().post(this.enabledAddOnsSaver);
    }

    public void buyAddOn(AddOn addOn) {
        Preconditions.checkState(!addOn.getState().isBought() || addOn.getCategoryMap().containsKey(AddOnCategory.DRINKS_CATEGORY_ID), "Add-on is already bought: %s", addOn);
        if (canInstall(addOn)) {
            AddOn.State prevState = addOn.getState();
            AddOnDownloader.State installState = this.addOnDownloader.isAddOnInstalled(addOn);
            switch (installState) {
                case INSTALLED:
                    addOn.setState(AddOn.State.READY);
                    break;
                case INSTALLED_BUT_UPDATABLE:
                    addOn.setState(AddOn.State.TO_UPDATE);
                    break;
                case NOT_INSTALLED:
                    addOn.setState(AddOn.State.BOUGHT_NOT_INSTALLED);
                    break;
                default:
                    throw new IllegalStateException("Unkown install state " + installState + " of add-on " + addOn);
            }
            this.boughtAddOns.add(addOn);
            AddOnCategory existCat = addOn.getCategoryMap().put(AddOnCategory.MY_ITEMS_CATEGORY_ID, this.myItemsCategory);
            Preconditions.checkState(existCat == null || addOn.getCategoryMap().containsKey(AddOnCategory.DRINKS_CATEGORY_ID), "Add-on is already in My items category: %s", addOn);
            this.vcaManager.buyAddOnAtFullPrice(addOn);
            com.outfit7.funnetworks.util.Logger.debug(TAG, "Add-on %s bought; installed=%s", addOn.getId(), installState);
            Analytics.logEvent("AddonBuy", "addon", addOn.getId());
            AddOnChangeEvent event = new AddOnChangeEvent(addOn, prevState);
            this.eventBus.fireEvent(CommonEvents.ADDONS_CHANGED, Collections.singletonList(event));
        }
    }

    public void buyConsumableAddOn(AddOn addOn) {
        Preconditions.checkState(!addOn.getState().isBought() || addOn.getCategoryMap().containsKey(AddOnCategory.DRINKS_CATEGORY_ID), "Add-on is already bought: %s", addOn);
        AddOn.State prevState = addOn.getState();
        AddOnDownloader.State installState = this.addOnDownloader.isAddOnInstalled(addOn);
        switch (installState) {
            case INSTALLED:
                addOn.setState(AddOn.State.READY);
                break;
            case INSTALLED_BUT_UPDATABLE:
                addOn.setState(AddOn.State.TO_UPDATE);
                break;
            case NOT_INSTALLED:
                addOn.setState(AddOn.State.BOUGHT_NOT_INSTALLED);
                break;
            default:
                throw new IllegalStateException("Unkown install state " + installState + " of add-on " + addOn);
        }
        this.vcaManager.buyConsumableAddOnAtFullPrice(addOn);
        com.outfit7.funnetworks.util.Logger.debug(TAG, "Add-on " + addOn.getId() + " bought; installed=" + installState);
        Analytics.logEvent("AddonBuy", "addon", addOn.getId());
        AddOnChangeEvent event = new AddOnChangeEvent(addOn, prevState);
        this.eventBus.fireEvent(CommonEvents.ADDONS_CHANGED, Collections.singletonList(event));
    }

    public void sellAddOn(AddOn addOn) {
        Preconditions.checkState(addOn.getState().isBought() && !addOn.getState().isInstalling(), "Add-on is NOT bought yet or is installing: %s", addOn);
        AddOn.State prevState = addOn.getState();
        if (prevState == AddOn.State.ENABLED) {
            disableAddOnInternal(addOn);
        }
        addOn.setState(AddOn.State.NOT_BOUGHT);
        this.boughtAddOns.remove(addOn);
        AddOnCategory existCat = addOn.getCategoryMap().remove(AddOnCategory.MY_ITEMS_CATEGORY_ID);
        Preconditions.checkState(existCat != null, "Add-on was NOT in My items category: %s", addOn);
        this.vcaManager.sellAddOnAtDiscountPrice(addOn);
        com.outfit7.funnetworks.util.Logger.debug(TAG, "Add-on " + addOn.getId() + " sold");
        Analytics.logEvent("AddonRecycle", "addon", addOn.getId());
        AddOnChangeEvent event = new AddOnChangeEvent(addOn, prevState);
        this.eventBus.fireEvent(CommonEvents.ADDONS_CHANGED, Collections.singletonList(event));
    }

    public void purchaseAddOn(AddOn addOn) {
        Preconditions.checkState(addOn.getState() == AddOn.State.NOT_BOUGHT, "Add-on is already bought: %s", addOn);
        this.eventBus.addListener(-201, this);
        this.buyingItemId = addOn.getIapId();
        getPurchaseManager().buy(this.buyingItemId);
    }

    @Override // com.outfit7.talkingfriends.event.EventListener
    public void onEvent(int eventId, Object eventData) {
        AddOn addOn;
        if (isReady()) {
            switch (eventId) {
                case -202:
                    PurchaseStateChangeData data = (PurchaseStateChangeData) eventData;
                    AddOn addOn2 = findAddOnByIapId(data.getItemId());
                    if (addOn2 != null) {
                        switch (data.getPurchaseState()) {
                            case PURCHASED:
                                onAddOnPurchaseConfirmed(addOn2);
                                break;
                            case CANCELED:
                                onAddOnPurchaseCanceled(addOn2);
                                break;
                        }
                    }
                    break;
                case -201:
                    getEventBus().removeListener(-201, this);
                    boolean bought = ((Boolean) eventData).booleanValue();
                    if (bought && (addOn = findAddOnByIapId(this.buyingItemId)) != null) {
                        onAddOnPurchaseStart(addOn);
                        break;
                    }
                    break;
            }
        }
    }

    private AddOn findAddOnByIapId(String iapId) {
        for (AddOn addOn : this.addOns.values()) {
            if (addOn.getIapId() != null && iapId.equals(addOn.getIapId())) {
                return addOn;
            }
        }
        return null;
    }

    private void onAddOnPurchaseStart(AddOn addOn) {
        if (!addOn.getState().isBought()) {
            AddOn.State prevState = addOn.getState();
            addOn.setState(AddOn.State.PENDING_PURCHASE);
            com.outfit7.funnetworks.util.Logger.debug(TAG, "Add-on " + addOn.getId() + " pending purchasing");
            AddOnChangeEvent event = new AddOnChangeEvent(addOn, prevState);
            getEventBus().postEvent(CommonEvents.ADDONS_CHANGED, Collections.singletonList(event));
        }
    }

    private void onAddOnPurchaseConfirmed(AddOn addOn) {
        Preconditions.checkState(!addOn.getState().isBought(), "Add-on is already bought: %s", addOn);
        AddOn.State prevState = addOn.getState();
        AddOnDownloader.State installState = getAddOnDownloader().isAddOnInstalled(addOn);
        switch (installState) {
            case INSTALLED:
                addOn.setState(AddOn.State.READY);
                break;
            case INSTALLED_BUT_UPDATABLE:
                addOn.setState(AddOn.State.TO_UPDATE);
                break;
            case NOT_INSTALLED:
                addOn.setState(AddOn.State.BOUGHT_NOT_INSTALLED);
                break;
            default:
                throw new IllegalStateException("Unkown install state " + installState + " of add-on " + addOn);
        }
        com.outfit7.funnetworks.util.Logger.debug(TAG, "Add-on " + addOn.getId() + " purchased; installed=" + installState);
        AddOnChangeEvent event = new AddOnChangeEvent(addOn, prevState);
        getEventBus().postEvent(CommonEvents.ADDONS_CHANGED, Collections.singletonList(event));
    }

    private void onAddOnPurchaseCanceled(AddOn addOn) {
        if (!addOn.getState().isInstalling() && addOn.getState().isBought()) {
            AddOn.State prevState = addOn.getState();
            addOn.setState(AddOn.State.NOT_BOUGHT);
            com.outfit7.funnetworks.util.Logger.debug(TAG, "Add-on " + addOn.getId() + " purchase canceled");
            AddOnChangeEvent event = new AddOnChangeEvent(addOn, prevState);
            getEventBus().postEvent(CommonEvents.ADDONS_CHANGED, Collections.singletonList(event));
        }
    }

    private void addOnPurchaseRefunded(AddOn addOn) {
        if (!addOn.getState().isBought()) {
            AddOn.State prevState = addOn.getState();
            AddOnDownloader.State installState = getAddOnDownloader().isAddOnInstalled(addOn);
            switch (installState) {
                case INSTALLED:
                    addOn.setState(AddOn.State.READY);
                    break;
                case INSTALLED_BUT_UPDATABLE:
                    addOn.setState(AddOn.State.TO_UPDATE);
                    break;
                case NOT_INSTALLED:
                    addOn.setState(AddOn.State.BOUGHT_NOT_INSTALLED);
                    break;
                default:
                    throw new IllegalStateException("Unkown install state " + installState + " of add-on " + addOn);
            }
            com.outfit7.funnetworks.util.Logger.debug(TAG, "Add-on " + addOn.getId() + " refunded; installed=" + installState);
            AddOnChangeEvent event = new AddOnChangeEvent(addOn, prevState);
            getEventBus().postEvent(CommonEvents.ADDONS_CHANGED, Collections.singletonList(event));
        }
    }

    public void seizeAddOns(int minAmountNeeded) {
        if (!this.boughtAddOns.isEmpty()) {
            int seizedAmount = 0;
            List<AddOn> seizedAddOns = new LinkedList<>();
            List<AddOnChangeEvent> events = new LinkedList<>();
            List<AddOn> boughtAddOnsCopy = new ArrayList<>(this.boughtAddOns);
            for (AddOn addOn : boughtAddOnsCopy) {
                if (addOn.getPrice() > 0 && !addOn.getState().isInstalling()) {
                    AddOnChangeEvent event = seizeAddOn(addOn);
                    seizedAddOns.add(addOn);
                    events.add(event);
                    seizedAmount += addOn.getPrice();
                    if (seizedAmount >= minAmountNeeded) {
                        break;
                    }
                }
            }
            if (!seizedAddOns.isEmpty()) {
                saveEnabledAddOns();
                this.vcaManager.seizeAddOnsAtFullPrice(seizedAddOns);
                this.eventBus.fireEvent(CommonEvents.ADDONS_CHANGED, events);
            }
        }
    }

    private AddOnChangeEvent seizeAddOn(AddOn addOn) {
        Preconditions.checkState(addOn.getState().isBought() && !addOn.getState().isInstalling(), "Add-on is NOT bought yet or is installing: %s", addOn);
        AddOn.State prevState = addOn.getState();
        if (prevState == AddOn.State.ENABLED) {
            addOn.setState(AddOn.State.READY);
            this.enabledAddOns.remove(addOn);
            com.outfit7.funnetworks.util.Logger.debug(TAG, "Add-on " + addOn.getId() + " disabled; seized");
        }
        addOn.setState(AddOn.State.NOT_BOUGHT);
        this.boughtAddOns.remove(addOn);
        deleteAddOn(addOn);
        AddOnCategory existCat = addOn.getCategoryMap().remove(AddOnCategory.MY_ITEMS_CATEGORY_ID);
        Preconditions.checkState(existCat != null, "Add-on was NOT in My items category: %s", addOn);
        com.outfit7.funnetworks.util.Logger.debug(TAG, "Add-on " + addOn.getId() + " seized");
        AddOnChangeEvent event = new AddOnChangeEvent(addOn, prevState);
        return event;
    }

    public List<AddOnChangeEvent> enableAddOn(AddOn addOn) {
        return enableAddOn(addOn, true);
    }

    public List<AddOnChangeEvent> enableAddOn(AddOn addOn, boolean disableConflictingAddons) {
        List<AddOnChangeEvent> disabledAddOnEvents;
        Preconditions.checkState(addOn.getState() == AddOn.State.READY, "Add-on is NOT ready: %s %s ", addOn, addOn.getState());
        if (disableConflictingAddons) {
            disabledAddOnEvents = disableConflictAddOns(addOn);
        } else {
            disabledAddOnEvents = new LinkedList<>();
        }
        addOn.setState(AddOn.State.ENABLED);
        this.enabledAddOns.add(addOn);
        disabledAddOnEvents.addAll(disableTooManyAddOns());
        saveEnabledAddOns();
        com.outfit7.funnetworks.util.Logger.debug(TAG, "Add-on " + addOn.getId() + " enabled");
        List<AddOnChangeEvent> changedAddOnEvents = new ArrayList<>(disabledAddOnEvents.size() + 1);
        changedAddOnEvents.addAll(disabledAddOnEvents);
        AddOnChangeEvent event = new AddOnChangeEvent(addOn, AddOn.State.READY);
        changedAddOnEvents.add(event);
        this.eventBus.fireEvent(CommonEvents.ADDONS_CHANGED, changedAddOnEvents);
        return disabledAddOnEvents;
    }

    protected List<AddOnChangeEvent> disableConflictAddOns(AddOn addOn) {
        List<AddOnChangeEvent> disabledAddOnEvents = new LinkedList<>();
        Iterator<AddOn> i = this.enabledAddOns.iterator();
        while (i.hasNext()) {
            AddOn enabledAddOn = i.next();
            Preconditions.checkState(enabledAddOn.getState() == AddOn.State.ENABLED, "Add-on not enabled: %s", enabledAddOn);
            for (String conflictClass : enabledAddOn.getConflictClasses()) {
                if (addOn.getConflictClasses().contains(conflictClass)) {
                    enabledAddOn.setState(AddOn.State.READY);
                    i.remove();
                    com.outfit7.funnetworks.util.Logger.debug(TAG, "Add-on " + enabledAddOn.getId() + " disabled due to conflict with " + addOn.getId());
                    AddOnChangeEvent event = new AddOnChangeEvent(enabledAddOn, AddOn.State.ENABLED);
                    disabledAddOnEvents.add(event);
                    break;
                }
            }
        }
        return disabledAddOnEvents;
    }

    public void disableAddOn(AddOn addOn) {
        disableAddOnInternal(addOn);
        AddOnChangeEvent event = new AddOnChangeEvent(addOn, AddOn.State.ENABLED);
        this.eventBus.fireEvent(CommonEvents.ADDONS_CHANGED, Collections.singletonList(event));
    }

    private void disableAddOnInternal(AddOn addOn) {
        Preconditions.checkState(addOn.getState() == AddOn.State.ENABLED, "Add-on is NOT enabled yet: %s", addOn);
        addOn.setState(AddOn.State.READY);
        this.enabledAddOns.remove(addOn);
        saveEnabledAddOns();
        com.outfit7.funnetworks.util.Logger.debug(TAG, "Add-on " + addOn.getId() + " disabled");
    }

    protected List<AddOnChangeEvent> disableTooManyAddOns() {
        int maxAddOnsN = this.storeInventory.getAddOnNumberLimit();
        int tooMany = this.enabledAddOns.size() - maxAddOnsN;
        if (maxAddOnsN <= 0) {
            tooMany = this.enabledAddOns.size();
        }
        if (tooMany <= 0) {
            return Collections.emptyList();
        }
        com.outfit7.funnetworks.util.Logger.debug(TAG, "Disabling " + tooMany + " too many add-ons (max=" + maxAddOnsN + ")");
        List<AddOnChangeEvent> disabledAddOns = new ArrayList<>(tooMany);
        for (int i = 0; i < tooMany; i++) {
            AddOn addOn = this.enabledAddOns.removeFirst();
            Preconditions.checkState(addOn.getState() == AddOn.State.ENABLED, "Add-on is NOT enabled: %s", addOn);
            addOn.setState(AddOn.State.READY);
            com.outfit7.funnetworks.util.Logger.debug(TAG, "Add-on " + addOn.getId() + " disabled due to max number limit: " + maxAddOnsN);
            AddOnChangeEvent event = new AddOnChangeEvent(addOn, AddOn.State.ENABLED);
            disabledAddOns.add(event);
        }
        return disabledAddOns;
    }

    public void updateAddOn(AddOn addOn) {
        Preconditions.checkState(addOn.getState() == AddOn.State.TO_UPDATE, "Add-on is NOT ready to update: %s", addOn);
        installAddOn(addOn);
    }

    private boolean canInstall(AddOn addOn) {
        synchronized (this.deleteInProgress) {
            if (this.deleteInProgress.contains(addOn.getId())) {
                Toast.makeText(TalkingFriendsApplication.getMainActivity(), R.string.recycle_in_progress, 0).show();
                AddOn.State prevState = addOn.getState();
                addOn.setState(AddOn.State.NOT_BOUGHT);
                AddOnChangeEvent event = new AddOnChangeEvent(addOn, prevState);
                getEventBus().postEvent(CommonEvents.ADDONS_CHANGED, Collections.singletonList(event));
                return false;
            }
            return true;
        }
    }

    public void installAddOn(final AddOn addOn) {
        Preconditions.checkState(addOn.getState().isReadyToInstall(), "Add-on is NOT ready to install: %s", addOn);
        AddOnDownloaderInterface installFeedback = new AddOnDownloaderInterface() { // from class: com.outfit7.talkingfriends.addon.AddOnManager.2
            private long lastEventFiredMs;

            @Override // com.outfit7.talkingfriends.net.AddOnDownloaderInterface
            public void onStarted() {
                com.outfit7.funnetworks.util.Logger.debug(AddOnManager.TAG, "Add-on " + addOn.getId() + " started installing");
                AddOn.State prevState = addOn.getState();
                addOn.setState(AddOn.State.DOWNLOADING);
                addOn.setInstallProgress(0);
                AddOnChangeEvent event = new AddOnChangeEvent(addOn, prevState);
                AddOnManager.this.eventBus.fireEvent(CommonEvents.ADDONS_CHANGED, Collections.singletonList(event));
                this.lastEventFiredMs = System.currentTimeMillis();
            }

            @Override // com.outfit7.talkingfriends.net.AddOnDownloaderInterface
            public void onProgressChange(int progress, boolean extracting) {
                AddOn.State prevState = addOn.getState();
                addOn.setState(extracting ? AddOn.State.EXTRACTING : AddOn.State.DOWNLOADING);
                addOn.setInstallProgress(progress);
                long timeMs = System.currentTimeMillis();
                if (timeMs - this.lastEventFiredMs > AddOnManager.this.getMinMillisBeforeNextInstallProgressUpdate()) {
                    AddOnChangeEvent event = new AddOnChangeEvent(addOn, prevState);
                    AddOnManager.this.eventBus.fireEvent(CommonEvents.ADDONS_CHANGED, Collections.singletonList(event));
                    this.lastEventFiredMs = timeMs;
                }
            }

            @Override // com.outfit7.talkingfriends.net.AddOnDownloaderInterface
            public void onFinished() {
                com.outfit7.funnetworks.util.Logger.debug(AddOnManager.TAG, "Add-on " + addOn.getId() + " finished installing");
                AddOn.State prevState = addOn.getState();
                addOn.setState(AddOn.State.READY);
                addOn.setInstallProgress(100);
                AddOnChangeEvent event = new AddOnChangeEvent(addOn, prevState);
                AddOnManager.this.eventBus.fireEvent(CommonEvents.ADDONS_CHANGED, Collections.singletonList(event));
            }

            @Override // com.outfit7.talkingfriends.net.AddOnDownloaderInterface
            public void onError(Exception e) {
                com.outfit7.funnetworks.util.Logger.error(AddOnManager.TAG, "Error installing add-on " + addOn.getId(), (Throwable) e);
                AddOn.State prevState = addOn.getState();
                addOn.setState(AddOn.State.INSTALL_ERROR);
                addOn.setInstallError(e);
                AddOnChangeEvent event = new AddOnChangeEvent(addOn, prevState);
                AddOnManager.this.eventBus.fireEvent(CommonEvents.ADDONS_CHANGED, Collections.singletonList(event));
            }

            @Override // com.outfit7.talkingfriends.net.AddOnDownloaderInterface
            public void onCanceled() {
                com.outfit7.funnetworks.util.Logger.info(AddOnManager.TAG, "Canceled installing add-on " + addOn.getId());
                AddOn.State prevState = addOn.getState();
                AddOnDownloader.State installState = AddOnManager.this.addOnDownloader.isAddOnInstalled(addOn);
                switch (AnonymousClass4.$SwitchMap$com$outfit7$talkingfriends$net$AddOnDownloader$State[installState.ordinal()]) {
                    case 1:
                        addOn.setState(AddOn.State.READY);
                        break;
                    case 2:
                        addOn.setState(AddOn.State.TO_UPDATE);
                        break;
                    case 3:
                        addOn.setState(AddOn.State.BOUGHT_NOT_INSTALLED);
                        break;
                    default:
                        throw new IllegalStateException("Unkown install state " + installState + " of add-on " + addOn);
                }
                AddOnChangeEvent event = new AddOnChangeEvent(addOn, prevState);
                AddOnManager.this.eventBus.fireEvent(CommonEvents.ADDONS_CHANGED, Collections.singletonList(event));
            }
        };
        com.outfit7.funnetworks.util.Logger.debug(TAG, "Add-on " + addOn.getId() + " pending installing");
        AddOn.State prevState = addOn.getState();
        addOn.setState(AddOn.State.PENDING_INSTALL);
        AddOnChangeEvent event = new AddOnChangeEvent(addOn, prevState);
        this.eventBus.fireEvent(CommonEvents.ADDONS_CHANGED, Collections.singletonList(event));
        AddOnDownloaderQueueItem queueItem = new AddOnDownloaderQueueItem(this.addOnDownloader, addOn, installFeedback);
        this.addOnDownloader.enqueue(queueItem);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.outfit7.talkingfriends.addon.AddOnManager$3] */
    public void deleteAddOn(final AddOn addOn) {
        synchronized (this.deleteInProgress) {
            if (this.deleteInProgress.add(addOn.getId())) {
                new Thread() { // from class: com.outfit7.talkingfriends.addon.AddOnManager.3
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        try {
                            AddOnManager.this.addOnDownloader.delete(addOn);
                            synchronized (AddOnManager.this.deleteInProgress) {
                                AddOnManager.this.deleteInProgress.remove(addOn.getId());
                            }
                        } catch (Throwable th) {
                            synchronized (AddOnManager.this.deleteInProgress) {
                                AddOnManager.this.deleteInProgress.remove(addOn.getId());
                                throw th;
                            }
                        }
                    }
                }.start();
            }
        }
    }

    public boolean isReady() {
        return (this.addOnCategories == null || this.addOns == null) ? false : true;
    }

    public Map<String, AddOnCategory> getAddOnCategories() {
        if (this.addOnCategories == null) {
            return null;
        }
        return Collections.unmodifiableMap(this.addOnCategories);
    }

    public Map<String, AddOn> getAllAddOns() {
        if (this.addOns == null) {
            return null;
        }
        return Collections.unmodifiableMap(this.addOns);
    }

    public Set<AddOn> getBoughtAddOns() {
        return Collections.unmodifiableSet(this.boughtAddOns);
    }

    public List<AddOn> getEnabledAddOns() {
        if (this.enabledAddOns.isEmpty()) {
            return null;
        }
        return Collections.unmodifiableList(this.enabledAddOns);
    }

    public long getMinMillisBeforeNextInstallProgressUpdate() {
        return this.minMillisBeforeNextInstallProgressUpdate;
    }

    public void setMinMillisBeforeNextInstallProgressUpdate(long minMillisBeforeNextInstallProgressUpdate) {
        Preconditions.checkArgument(minMillisBeforeNextInstallProgressUpdate >= 0, "minMillisBeforeNextInstallProgressUpdate must be >= 0");
        this.minMillisBeforeNextInstallProgressUpdate = minMillisBeforeNextInstallProgressUpdate;
    }

    public EventBus getEventBus() {
        return this.eventBus;
    }

    public void setEventBus(EventBus eventBus) {
        this.eventBus = eventBus;
    }

    public PurchaseManager getPurchaseManager() {
        return this.purchaseManager;
    }

    public void setPurchaseManager(PurchaseManager purchaseManager) {
        this.purchaseManager = purchaseManager;
    }

    public VcaManager getVcaManager() {
        return this.vcaManager;
    }

    public void setVcaManager(VcaManager vcaManager) {
        this.vcaManager = vcaManager;
    }

    public AddOnDownloader getAddOnDownloader() {
        return this.addOnDownloader;
    }

    public void setAddOnDownloader(AddOnDownloader addOnDownloader) {
        this.addOnDownloader = addOnDownloader;
    }

    public void setStoreInventory(StoreInventory storeInventory) {
        this.storeInventory = storeInventory;
    }

    public StoreInventory getStoreInventory() {
        return this.storeInventory;
    }
}
