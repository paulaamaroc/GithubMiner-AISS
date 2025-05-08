package aiss.githubminer.modelTransformed;

import aiss.githubminer.model.CommitOuter;
import com.fasterxml.jackson.annotation.JsonProperty;

public class CommitTransformed {

    @JsonProperty("id")
    private String id;

    @JsonProperty("title")
    private String title;

    @JsonProperty("message")
    private String message;

    @JsonProperty("author_name")
    private String authorName;

    @JsonProperty("author_email")
    private String authorEmail;

    @JsonProperty("authored_date")
    private String authoredDate;

    @JsonProperty("committer_name")
    private String committerName;

    @JsonProperty("committer_email")
    private String committerEmail;

    @JsonProperty("committed_date")
    private String committedDate;

    @JsonProperty("web_url")
    private String webUrl;

    public CommitTransformed() {}
    public CommitTransformed( CommitOuter commit ){
        this.id = commit.getSha();
        String[] text = parseMessage(commit.getCommit().getMessage());
        this.title = text[0];
        this.message = text[1];
        this.authorName = commit.getCommit().getAuthor().getName();
        this.authorEmail = commit.getCommit().getAuthor().getEmail();
        this.authoredDate = commit.getCommit().getAuthor().getDate();
        this.committerName = commit.getCommit().getCommitter().getName();
        this.committerEmail = commit.getCommit().getCommitter().getEmail();
        this.committedDate = commit.getCommit().getCommitter().getDate();
        this.webUrl = commit.getCommit().getUrl();
    }


    private String[] parseMessage(String message) {
        String[] parts = message.split("\n\n", 2);
        String title = parts[0];
        String body = parts.length > 1 ? parts[1] : "";

        return new String[] { title.trim(), body.trim() };
    }



    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getAuthorName() {
        return authorName;
    }

    public void setAuthorName(String authorName) {
        this.authorName = authorName;
    }

    public String getAuthorEmail() {
        return authorEmail;
    }

    public void setAuthorEmail(String authorEmail) {
        this.authorEmail = authorEmail;
    }

    public String getAuthoredDate() {
        return authoredDate;
    }

    public void setAuthoredDate(String authoredDate) {
        this.authoredDate = authoredDate;
    }

    public String getCommitterName() {
        return committerName;
    }

    public void setCommitterName(String committerName) {
        this.committerName = committerName;
    }

    public String getCommitterEmail() {
        return committerEmail;
    }

    public void setCommitterEmail(String committerEmail) {
        this.committerEmail = committerEmail;
    }

    public String getCommittedDate() {
        return committedDate;
    }

    public void setCommittedDate(String committedDate) {
        this.committedDate = committedDate;
    }

    public String getWebUrl() {
        return webUrl;
    }

    public void setWebUrl(String webUrl) {
        this.webUrl = webUrl;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(CommitTransformed.class.getName()).append('@').append(Integer.toHexString(System.identityHashCode(this))).append('[');
        sb.append("id");
        sb.append('=');
        sb.append(((this.id == null) ? "<null>" : this.id));
        sb.append(',');
        sb.append("title");
        sb.append('=');
        sb.append(((this.title == null) ? "<null>" : this.title));
        sb.append(',');
        sb.append("message");
        sb.append('=');
        sb.append(((this.message == null) ? "<null>" : this.message));
        sb.append(',');
        sb.append("authorName");
        sb.append('=');
        sb.append(((this.authorName == null) ? "<null>" : this.authorName));
        sb.append(',');
        sb.append("authorEmail");
        sb.append('=');
        sb.append(((this.authorEmail == null) ? "<null>" : this.authorEmail));
        sb.append(',');
        sb.append("authoredDate");
        sb.append('=');
        sb.append(((this.authoredDate == null) ? "<null>" : this.authoredDate));
        sb.append(',');
        sb.append("committerName");
        sb.append('=');
        sb.append(((this.committerName == null) ? "<null>" : this.committerName));
        sb.append(',');
        sb.append("committerEmail");
        sb.append('=');
        sb.append(((this.committerEmail == null) ? "<null>" : this.committerEmail));
        sb.append(',');
        sb.append("committedDate");
        sb.append('=');
        sb.append(((this.committedDate == null) ? "<null>" : this.committedDate));
        sb.append(',');
        sb.append("webUrl");
        sb.append('=');
        sb.append(((this.webUrl == null) ? "<null>" : this.webUrl));
        sb.append(',');
        if (sb.charAt((sb.length() - 1)) == ',') {
            sb.setCharAt((sb.length() - 1), ']');
        } else {
            sb.append(']');
        }
        return sb.toString();
    }
}
