package com.outfit7.talkingfriends.context;

import com.outfit7.funnetworks.repackaged.com.google.common.base.Preconditions;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.beans.factory.DisposableBean;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractAppContext implements AppContext {
    private final Map<Class<?>, Map<String, Object>> beanMap = new LinkedHashMap();

    public static void safedk_DisposableBean_destroy_366926b3ccb5ad966d7f008a52915229(DisposableBean p0) throws Exception {
        Logger.d("SpringFramework|SafeDK: Call> Lorg/springframework/beans/factory/DisposableBean;->destroy()V");
        if (DexBridge.isSDKEnabled("org.springframework")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("org.springframework", "Lorg/springframework/beans/factory/DisposableBean;->destroy()V");
            p0.destroy();
            startTimeStats.stopMeasure("Lorg/springframework/beans/factory/DisposableBean;->destroy()V");
        }
    }

    protected abstract void createBeans() throws Exception;

    public void start() throws Exception {
        createBeans();
        init();
    }

    protected void addBean(Object bean) {
        addBean(bean, null);
    }

    protected void addBean(Object bean, String name) {
        Preconditions.checkNotNull(bean, "bean must not be null");
        Map<String, Object> map = this.beanMap.get(bean.getClass());
        if (map == null) {
            map = new LinkedHashMap<>();
            this.beanMap.put(bean.getClass(), map);
        } else if (map.size() >= 1 && name == null) {
            throw new IllegalArgumentException("There is more than one bean of type '" + bean.getClass() + "'. All must have name specified");
        }
        Object previousBean = map.put(name, bean);
        if (previousBean != null) {
            throw new BeanException("Bean '" + bean + "' with name '" + name + "' has already been added");
        }
    }

    @Override // com.outfit7.talkingfriends.context.AppContext
    public void init() throws Exception {
        for (Map<String, Object> map : this.beanMap.values()) {
            for (Object bean : map.values()) {
                if (bean instanceof InitializingBean) {
                    ((InitializingBean) bean).afterPropertiesSet();
                }
            }
        }
    }

    @Override // com.outfit7.talkingfriends.context.AppContext
    public void destroy() throws Exception {
        for (Map<String, Object> map : this.beanMap.values()) {
            for (Object bean : map.values()) {
                if (bean instanceof DisposableBean) {
                    safedk_DisposableBean_destroy_366926b3ccb5ad966d7f008a52915229((DisposableBean) bean);
                }
            }
        }
    }

    @Override // com.outfit7.talkingfriends.context.AppContext
    public <T> T getBean(Class<T> cls) throws BeanException {
        return (T) getBean(cls, null);
    }

    @Override // com.outfit7.talkingfriends.context.AppContext
    public <T> T getBean(Class<T> cls, String str) throws BeanException {
        Preconditions.checkNotNull(cls, "requiredType must not be null");
        Map<String, Object> map = this.beanMap.get(cls);
        if (map.size() > 1 && str == null) {
            throw new IllegalArgumentException("There is more than one bean of type '" + cls + "'. You must specify name");
        }
        T t = (T) map.get(str);
        if (t == null) {
            throw new BeanException("Bean '" + cls + "' with name '" + str + "' does not exist");
        }
        if (!cls.isAssignableFrom(t.getClass())) {
            throw new BeanException("Bean '" + t + "' is not required type '" + cls + "'");
        }
        return t;
    }
}
