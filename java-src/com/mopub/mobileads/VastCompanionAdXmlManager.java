package com.mopub.mobileads;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import com.mopub.common.Preconditions;
import com.mopub.mobileads.util.XmlUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes3.dex */
class VastCompanionAdXmlManager {
    private static final String AD_SLOT_ID = "adSlotID";
    private static final String COMPANION_CLICK_THROUGH = "CompanionClickThrough";
    private static final String COMPANION_CLICK_TRACKING = "CompanionClickTracking";
    private static final String CREATIVE_VIEW = "creativeView";
    private static final String EVENT = "event";
    private static final String HEIGHT = "height";
    private static final String TRACKING_EVENTS = "TrackingEvents";
    private static final String VIDEO_TRACKER = "Tracking";
    private static final String WIDTH = "width";

    @NonNull
    private final Node mCompanionNode;

    @NonNull
    private final VastResourceXmlManager mResourceXmlManager;

    VastCompanionAdXmlManager(@NonNull Node companionNode) {
        Preconditions.checkNotNull(companionNode, "companionNode cannot be null");
        this.mCompanionNode = companionNode;
        this.mResourceXmlManager = new VastResourceXmlManager(companionNode);
    }

    @Nullable
    Integer getWidth() {
        return XmlUtils.getAttributeValueAsInt(this.mCompanionNode, "width");
    }

    @Nullable
    Integer getHeight() {
        return XmlUtils.getAttributeValueAsInt(this.mCompanionNode, "height");
    }

    @Nullable
    String getAdSlotId() {
        return XmlUtils.getAttributeValue(this.mCompanionNode, "adSlotID");
    }

    @NonNull
    VastResourceXmlManager getResourceXmlManager() {
        return this.mResourceXmlManager;
    }

    @Nullable
    String getClickThroughUrl() {
        Node node = XmlUtils.getFirstMatchingChildNode(this.mCompanionNode, "CompanionClickThrough");
        return XmlUtils.getNodeValue(node);
    }

    @NonNull
    List<VastTracker> getClickTrackers() {
        List<VastTracker> companionAdClickTrackers = new ArrayList<>();
        List<Node> trackerNodes = XmlUtils.getMatchingChildNodes(this.mCompanionNode, "CompanionClickTracking");
        if (trackerNodes != null) {
            for (Node trackerNode : trackerNodes) {
                String uri = XmlUtils.getNodeValue(trackerNode);
                if (!TextUtils.isEmpty(uri)) {
                    companionAdClickTrackers.add(new VastTracker(uri));
                }
            }
        }
        return companionAdClickTrackers;
    }

    @NonNull
    List<VastTracker> getCompanionCreativeViewTrackers() {
        List<VastTracker> companionCreativeViewTrackers = new ArrayList<>();
        Node node = XmlUtils.getFirstMatchingChildNode(this.mCompanionNode, "TrackingEvents");
        if (node != null) {
            List<Node> trackerNodes = XmlUtils.getMatchingChildNodes(node, "Tracking", "event", Collections.singletonList("creativeView"));
            for (Node trackerNode : trackerNodes) {
                String trackerUrl = XmlUtils.getNodeValue(trackerNode);
                companionCreativeViewTrackers.add(new VastTracker(trackerUrl));
            }
        }
        return companionCreativeViewTrackers;
    }

    boolean hasResources() {
        return (TextUtils.isEmpty(this.mResourceXmlManager.getStaticResource()) && TextUtils.isEmpty(this.mResourceXmlManager.getHTMLResource()) && TextUtils.isEmpty(this.mResourceXmlManager.getIFrameResource())) ? false : true;
    }
}
