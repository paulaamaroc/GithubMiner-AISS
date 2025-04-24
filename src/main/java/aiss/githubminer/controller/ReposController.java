package aiss.githubminer.controller;

import aiss.githubminer.model.Repos;
import aiss.githubminer.service.ReposService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/github")
public class ReposController {

    @Autowired
    ReposService reposService;

    // GET http://localhost:8080/github/{owner}/{repo}
    @GetMapping("/{owner}/{repoName}")
    public Repos findOne(@PathVariable String owner, @PathVariable String repoName) {
        Repos repos = reposService.getRepos(owner, repoName);
        return repos;
    }

}
