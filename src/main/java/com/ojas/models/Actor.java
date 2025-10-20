package com.ojas.models;

public class Actor {
//     "actor": {
//       "id": 4921183,
//       "login": "kamranahmedse",
//       "display_login": "kamranahmedse",
//       "gravatar_id": "",
//       "url": "https://api.github.com/users/kamranahmedse",
//       "avatar_url": "https://avatars.githubusercontent.com/u/4921183?"
//     },

    private long id;
    private String login;
    private String displayLogin;
    private String gravatarId;
    private String url;
    private String avatarUrl;
    public long getId() {
        return id;
    }
    public void setId(long id) {
        this.id = id;
    }
    public String getLogin() {
        return login;
    }
    public void setLogin(String login) {
        this.login = login;
    }
    public String getDisplayLogin() {
        return displayLogin;
    }
    public void setDisplayLogin(String displayLogin) {
        this.displayLogin = displayLogin;
    }
    public String getGravatarId() {
        return gravatarId;
    }
    public void setGravatarId(String gravatarId) {
        this.gravatarId = gravatarId;
    }
    public String getUrl() {
        return url;
    }
    public void setUrl(String url) {
        this.url = url;
    }
    public String getAvatarUrl() {
        return avatarUrl;
    }
    public void setAvatarUrl(String avatarUrl) {
        this.avatarUrl = avatarUrl;
    }
    @Override
    public String toString() {
        return "Actor [id=" + id + ", login=" + login + ", displayLogin=" + displayLogin + ", gravatarId=" + gravatarId
                + ", url=" + url + ", avatarUrl=" + avatarUrl + "]";
    }
    
}
