package okhttp3.hyprmx.internal.connection;

import java.util.LinkedHashSet;
import java.util.Set;
import okhttp3.hyprmx.Route;

/* JADX INFO: loaded from: classes3.dex */
public final class RouteDatabase {
    private final Set<Route> a = new LinkedHashSet();

    public final synchronized void failed(Route failedRoute) {
        this.a.add(failedRoute);
    }

    public final synchronized void connected(Route route) {
        this.a.remove(route);
    }

    public final synchronized boolean shouldPostpone(Route route) {
        return this.a.contains(route);
    }
}
