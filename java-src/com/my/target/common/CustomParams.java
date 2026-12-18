package com.my.target.common;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.my.target.bm;
import com.my.target.cd;
import com.my.target.g;
import com.my.target.i;

/* JADX INFO: loaded from: classes.dex */
public final class CustomParams extends bm {

    @Nullable
    private String[] emails;

    @Nullable
    private String[] icqIds;

    @Nullable
    private String[] okIds;

    @Nullable
    private String[] vkIds;

    /* JADX INFO: loaded from: classes2.dex */
    public interface Gender {
        public static final int FEMALE = 2;
        public static final int MALE = 1;
        public static final int UNKNOWN = 0;
        public static final int UNSPECIFIED = -1;
    }

    @Nullable
    public String getMrgsAppId() {
        return getParam(i.ak);
    }

    public void setMrgsAppId(@Nullable String appId) {
        addParam(i.ak, appId);
    }

    @Nullable
    public String getMrgsUserId() {
        return getParam(i.aj);
    }

    public void setMrgsUserId(@Nullable String userId) {
        addParam(i.aj, userId);
    }

    @Nullable
    public String getMrgsId() {
        return getParam(i.ai);
    }

    public void setMrgsId(@Nullable String mrgsId) {
        addParam(i.ai, mrgsId);
    }

    @Nullable
    public String getEmail() {
        if (this.emails == null || this.emails.length <= 0) {
            return null;
        }
        return this.emails[0];
    }

    public void setEmail(@Nullable String email) {
        if (email == null) {
            this.emails = null;
        } else {
            this.emails = new String[]{email};
        }
        addParam("email", email);
    }

    @Nullable
    public String[] getEmails() {
        if (this.emails == null) {
            return null;
        }
        return (String[]) this.emails.clone();
    }

    public void setEmails(@Nullable String[] emails) {
        if (emails == null) {
            this.emails = null;
            removeParam("email");
        } else {
            this.emails = new String[emails.length];
            System.arraycopy(emails, 0, this.emails, 0, emails.length);
            addParam("email", cd.a(emails));
        }
    }

    @Nullable
    public String getIcqId() {
        if (this.icqIds == null || this.icqIds.length <= 0) {
            return null;
        }
        return this.icqIds[0];
    }

    public void setIcqId(@Nullable String id) {
        if (id == null) {
            this.icqIds = null;
        } else {
            this.icqIds = new String[]{id};
        }
        addParam(i.al, id);
    }

    @Nullable
    public String[] getIcqIds() {
        if (this.icqIds == null) {
            return null;
        }
        return (String[]) this.icqIds.clone();
    }

    public void setIcqIds(@Nullable String[] ids) {
        if (ids == null) {
            this.icqIds = null;
            removeParam(i.al);
        } else {
            this.icqIds = new String[ids.length];
            System.arraycopy(ids, 0, this.icqIds, 0, ids.length);
            addParam(i.al, cd.a(ids));
        }
    }

    @Nullable
    public String getOkId() {
        if (this.okIds == null || this.okIds.length <= 0) {
            return null;
        }
        return this.okIds[0];
    }

    public void setOkId(@Nullable String id) {
        if (id == null) {
            this.okIds = null;
        } else {
            this.okIds = new String[]{id};
        }
        addParam(i.am, id);
    }

    @Nullable
    public String[] getOkIds() {
        if (this.okIds == null) {
            return null;
        }
        return (String[]) this.okIds.clone();
    }

    public void setOkIds(@Nullable String[] ids) {
        if (ids == null) {
            this.okIds = null;
            removeParam(i.am);
        } else {
            this.okIds = new String[ids.length];
            System.arraycopy(ids, 0, this.okIds, 0, ids.length);
            addParam(i.am, cd.a(ids));
        }
    }

    @Nullable
    public String getVKId() {
        if (this.vkIds == null || this.vkIds.length <= 0) {
            return null;
        }
        return this.vkIds[0];
    }

    public void setVKId(@Nullable String id) {
        if (id == null) {
            this.vkIds = null;
        } else {
            this.vkIds = new String[]{id};
        }
        addParam(i.an, id);
    }

    @Nullable
    public String[] getVKIds() {
        if (this.vkIds == null) {
            return null;
        }
        return (String[]) this.vkIds.clone();
    }

    public void setVKIds(@Nullable String[] ids) {
        if (ids == null) {
            this.vkIds = null;
            removeParam(i.an);
        } else {
            this.vkIds = new String[ids.length];
            System.arraycopy(ids, 0, this.vkIds, 0, ids.length);
            addParam(i.an, cd.a(ids));
        }
    }

    @Override // com.my.target.bm
    public void collectData(@NonNull Context context) {
    }

    public void setLang(@Nullable String lang) {
        addParam(i.L, lang);
    }

    @Nullable
    public String getLang() {
        return getParam(i.L);
    }

    public int getGender() {
        String param = getParam("g");
        if (param == null) {
            return -1;
        }
        try {
            return Integer.parseInt(param);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public void setGender(int gender) {
        switch (gender) {
            case 0:
            case 1:
            case 2:
                g.a("gender param is set to " + gender);
                addParam("g", String.valueOf(gender));
                break;
            default:
                removeParam("g");
                g.a("gender param removed");
                break;
        }
    }

    public int getAge() {
        String param = getParam(i.N);
        if (param == null) {
            return 0;
        }
        try {
            return Integer.parseInt(param);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    public void setAge(int age) {
        if (age >= 0) {
            g.a("age param set to " + age);
            addParam(i.N, String.valueOf(age));
        } else {
            g.a("age param removed");
            removeParam(i.N);
        }
    }

    public void setCustomParam(@NonNull String key, @Nullable String value) {
        addParam(key, value);
    }

    @Nullable
    public String getCustomParam(@NonNull String key) {
        return getParam(key);
    }
}
