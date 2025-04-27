package aiss.githubminer.controller;

import aiss.githubminer.model.Repos;
import aiss.githubminer.service.GithubMinerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/github")
public class GitHubMinerController {

    @Autowired
    GithubMinerService Service;

    // GET http://localhost:8080/github/{owner}/{repo}
    @GetMapping("/{owner}/{repoName}")
    public Repos findOne(
            @PathVariable String owner,
            @PathVariable String repoName,
            @RequestParam(defaultValue = "2") int sinceCommits,
            @RequestParam(defaultValue = "20") int sinceIssues,
            @RequestParam(defaultValue = "2") int maxPages) {
        Repos repos = Service.getRepo(owner, repoName);
        return repos;
    }

    // POST http://localhost:8080/github/{owner}/{repo}[?sinceCommits=5&sinceIssues=30&maxPages=2]
    // @PostMapping("/{owner}/{repo}")
    // public ResponseEntity<String> fetchAndSendData(
    //        @PathVariable String owner,
    //        @PathVariable String repo,
    //        @RequestParam(defaultValue = "5") int sinceCommits,
    //        @RequestParam(defaultValue = "30") int sinceIssues,
    //        @RequestParam(defaultValue = "2") int maxPages
    // ) {
    //    return;
    // }

}
