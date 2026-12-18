package okhttp3.hyprmx.internal.connection;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;
import okhttp3.hyprmx.Address;
import okhttp3.hyprmx.Call;
import okhttp3.hyprmx.EventListener;
import okhttp3.hyprmx.HttpUrl;
import okhttp3.hyprmx.Route;
import okhttp3.hyprmx.internal.Util;

/* JADX INFO: loaded from: classes4.dex */
public final class RouteSelector {
    private final Address a;
    private final RouteDatabase b;
    private final Call c;
    private final EventListener d;
    private List<Proxy> e;
    private int f;
    private List<InetSocketAddress> g = Collections.emptyList();
    private final List<Route> h = new ArrayList();

    public RouteSelector(Address address, RouteDatabase routeDatabase, Call call, EventListener eventListener) {
        List<Proxy> listImmutableList;
        this.e = Collections.emptyList();
        this.a = address;
        this.b = routeDatabase;
        this.c = call;
        this.d = eventListener;
        HttpUrl httpUrlUrl = address.url();
        Proxy proxy = address.proxy();
        if (proxy != null) {
            listImmutableList = Collections.singletonList(proxy);
        } else {
            List<Proxy> listSelect = this.a.proxySelector().select(httpUrlUrl.uri());
            if (listSelect != null && !listSelect.isEmpty()) {
                listImmutableList = Util.immutableList(listSelect);
            } else {
                listImmutableList = Util.immutableList(Proxy.NO_PROXY);
            }
        }
        this.e = listImmutableList;
        this.f = 0;
    }

    public final boolean hasNext() {
        return a() || !this.h.isEmpty();
    }

    public final Selection next() throws IOException {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        ArrayList arrayList = new ArrayList();
        while (a()) {
            if (!a()) {
                throw new SocketException("No route to " + this.a.url().host() + "; exhausted proxy configurations: " + this.e);
            }
            List<Proxy> list = this.e;
            int i = this.f;
            this.f = i + 1;
            Proxy proxy = list.get(i);
            a(proxy);
            int size = this.g.size();
            for (int i2 = 0; i2 < size; i2++) {
                Route route = new Route(this.a, proxy, this.g.get(i2));
                if (this.b.shouldPostpone(route)) {
                    this.h.add(route);
                } else {
                    arrayList.add(route);
                }
            }
            if (!arrayList.isEmpty()) {
                break;
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.addAll(this.h);
            this.h.clear();
        }
        return new Selection(arrayList);
    }

    public final void connectFailed(Route failedRoute, IOException failure) {
        if (failedRoute.proxy().type() != Proxy.Type.DIRECT && this.a.proxySelector() != null) {
            this.a.proxySelector().connectFailed(this.a.url().uri(), failedRoute.proxy().address(), failure);
        }
        this.b.failed(failedRoute);
    }

    private boolean a() {
        return this.f < this.e.size();
    }

    private void a(Proxy proxy) throws IOException {
        String strHost;
        int iPort;
        this.g = new ArrayList();
        if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
            strHost = this.a.url().host();
            iPort = this.a.url().port();
        } else {
            SocketAddress socketAddressAddress = proxy.address();
            if (!(socketAddressAddress instanceof InetSocketAddress)) {
                throw new IllegalArgumentException("Proxy.address() is not an InetSocketAddress: " + socketAddressAddress.getClass());
            }
            InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
            InetAddress address = inetSocketAddress.getAddress();
            if (address == null) {
                strHost = inetSocketAddress.getHostName();
            } else {
                strHost = address.getHostAddress();
            }
            iPort = inetSocketAddress.getPort();
        }
        if (iPort <= 0 || iPort > 65535) {
            throw new SocketException("No route to " + strHost + ":" + iPort + "; port is out of range");
        }
        if (proxy.type() == Proxy.Type.SOCKS) {
            this.g.add(InetSocketAddress.createUnresolved(strHost, iPort));
            return;
        }
        this.d.dnsStart(this.c, strHost);
        List<InetAddress> listLookup = this.a.dns().lookup(strHost);
        if (listLookup.isEmpty()) {
            throw new UnknownHostException(this.a.dns() + " returned no addresses for " + strHost);
        }
        this.d.dnsEnd(this.c, strHost, listLookup);
        int size = listLookup.size();
        for (int i = 0; i < size; i++) {
            this.g.add(new InetSocketAddress(listLookup.get(i), iPort));
        }
    }

    public static final class Selection {
        private final List<Route> a;
        private int b = 0;

        Selection(List<Route> routes) {
            this.a = routes;
        }

        public final boolean hasNext() {
            return this.b < this.a.size();
        }

        public final Route next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            List<Route> list = this.a;
            int i = this.b;
            this.b = i + 1;
            return list.get(i);
        }

        public final List<Route> getAll() {
            return new ArrayList(this.a);
        }
    }
}
