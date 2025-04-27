package aiss.githubminer.controller;

import aiss.githubminer.model.*;
import aiss.githubminer.service.GithubMinerService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/github")
public class GitHubMinerController {

    @Autowired
    GithubMinerService githubminerservice;

    // GET http://localhost:8082/github/{owner}/{repo}
    @GetMapping("/{owner}/{repoName}")
    public Repos getGitHubRepo(
            @PathVariable String owner,
            @PathVariable String repoName,
            @RequestParam(defaultValue = "2") int sinceCommits,
            @RequestParam(defaultValue = "20") int sinceIssues,
            @RequestParam(defaultValue = "2") int maxPages) {
        Repos repos = githubminerservice.getGitHubRepo(owner, repoName, maxPages);
        return repos;
    }

    // POST http://localhost:8082/github/{owner}/{repo}[?sinceCommits=5&sinceIssues=30&maxPages=2]
    // @PostMapping("/{owner}/{repo}")

    // GET http://localhost:8082/github/{owner}/{repo}/commits
    @GetMapping("/{owner}/{repoName}/commits")
    public List<CommitOuter> getGitHubCommits(
            @PathVariable String owner,
            @PathVariable String repoName,
            @RequestParam(defaultValue = "2") int sinceCommits,
            @RequestParam(defaultValue = "20") int sinceIssues,
            @RequestParam(defaultValue = "2") int maxPages) {
        List<CommitOuter> commits = githubminerservice.getGitHubCommits(owner, repoName, sinceCommits, maxPages);
        return commits;
    }

    // GET http://localhost:8082/github/{owner}/{repo}/issues
    @GetMapping("/{owner}/{repoName}/issues")
    public List<IssueOuter> getGitHubIssues(
            @PathVariable String owner,
            @PathVariable String repoName,
            @RequestParam(defaultValue = "2") int sinceCommits,
            @RequestParam(defaultValue = "20") int sinceIssues,
            @RequestParam(defaultValue = "2") int maxPages) {
        List<IssueOuter> issues = githubminerservice.getGitHubIssues(owner, repoName, sinceIssues, maxPages);
        return issues;
    }

}
