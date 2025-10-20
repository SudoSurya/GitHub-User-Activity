package com.ojas.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Event {
//    {
//     "id": "5167305072",
//     "type": "PushEvent",
//     "public": true,
//     "created_at": "2025-10-13T11:33:07Z"
//   }, 

    private String id;
    private String type;
    private Actor actor;
    private Repo repo;
    private Payload payload;
    @JsonProperty("public")
    private boolean isPublic;
    private String createdAt;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Actor getActor() {
        return actor;
    }

    public void setActor(Actor actor) {
        this.actor = actor;
    }

    public Repo getRepo() {
        return repo;
    }

    public void setRepo(Repo repo) {
        this.repo = repo;
    }

    public Payload getPayload() {
        return payload;
    }

    public void setPayload(Payload payload) {
        this.payload = payload;
    }

    public boolean isPublic() {
        return isPublic;
    }

    public void setPublic(boolean isPublic) {
        this.isPublic = isPublic;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "Event [id=" + id + ", type=" + type + ", actor=" + actor + ", repo=" + repo + ", payload=" + payload
                + ", isPublic=" + isPublic + ", createdAt=" + createdAt + "]";
    }

}
