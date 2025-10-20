package com.ojas.models;

public class Payload {
//     "payload": {
//       "repository_id": 85077558,
//       "push_id": 27455964722,
//       "ref": "refs/heads/master",
//       "head": "bb09fbd322a3b042479b40a56a90d032f3970106",
//       "before": "8247f19850d11874e2f6e03ebe0b789ea6754806"
//     },

    private long repositoryId;
    private long pushId;
    private String ref;
    private String head;
    private String before;
    public long getRepositoryId() {
        return repositoryId;
    }
    public void setRepositoryId(long repositoryId) {
        this.repositoryId = repositoryId;
    }
    public long getPushId() {
        return pushId;
    }
    public void setPushId(long pushId) {
        this.pushId = pushId;
    }
    public String getRef() {
        return ref;
    }
    public void setRef(String ref) {
        this.ref = ref;
    }
    public String getHead() {
        return head;
    }
    public void setHead(String head) {
        this.head = head;
    }
    public String getBefore() {
        return before;
    }
    public void setBefore(String before) {
        this.before = before;
    }
    
    @Override
    public String toString() {
        return "Payload [repositoryId=" + repositoryId + ", pushId=" + pushId + ", ref=" + ref + ", head=" + head
                + ", before=" + before + "]";
    }
}
