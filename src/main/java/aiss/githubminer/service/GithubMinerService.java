package aiss.githubminer.service;

import aiss.githubminer.model.*; // import all classes
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

@Service
public class GithubMinerService {

    @Autowired
    RestTemplate restTemplate;

    //@Value("${github.token}")
    //private String githubToken;

    @Value("https://api.github.com/")
    private String githubApiUri;

    public Repos getGitHubRepo(String owner, String repoName) {
        String ownerUri = githubApiUri + "repos/" + owner + "/" + repoName;
        Repos repos = restTemplate.getForObject(ownerUri, Repos.class);
        return repos;
    }

    public List<CommitOuter> getGitHubCommits(String owner, String repoName) {
        String uri = githubApiUri + "repos/" + owner + "/" + repoName + "/commits";
        CommitOuter[] githubcommits = restTemplate.getForObject(uri, CommitOuter[].class);
        return Arrays.stream(githubcommits).toList();
    }

    public User getGitHubUserData(String owner) {
        String uri = githubApiUri + "users/" + owner;
        User githubuser = restTemplate.getForObject(uri, User.class);
        return githubuser;
    }

    public List<IssueOuter> getGitHubIssues(String owner, String repoName) {
        String uri = githubApiUri + "/repos/" + owner + "/" + repoName + "/issues";
        IssueOuter[] githubissues = restTemplate.getForObject(uri, IssueOuter[].class);
        return Arrays.stream(githubissues).toList();
    }
}
