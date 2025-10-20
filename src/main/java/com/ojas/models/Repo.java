package com.ojas.models;

public class Repo {
//     "repo": {
//       "id": 85077558,
//       "name": "kamranahmedse/developer-roadmap",
//       "url": "https://api.github.com/repos/kamranahmedse/developer-roadmap"
//     },

    private long id;
    private String name;
    private String url;
    public long getId() {
        return id;
    }
    public void setId(long id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getUrl() {
        return url;
    }
    public void setUrl(String url) {
        this.url = url;
    }
    @Override
    public String toString() {
        return "Repo [id=" + id + ", name=" + name + ", url=" + url + "]";
    }
    
}
