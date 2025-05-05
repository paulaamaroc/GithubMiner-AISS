package aiss.githubminer.controller;

import aiss.githubminer.exception.ProjectNotFoundException;
import aiss.githubminer.model.*;
import aiss.githubminer.modelTransformed.ProjectTransformed;
import aiss.githubminer.service.GithubMinerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Tag(name = "GithubMiner", description = "Github API Miner")
@RestController
@RequestMapping("/github")
public class GitHubMinerController {

    @Autowired
    GithubMinerService githubMinerService;

    @Value("${gitminer.base}")
    private String base;

    @Operation(
            summary = "Retrieve a project",
            description = "Retrieve a project from Github, given its owner and its repository's name"
    //        tags = { get }
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Success",
                    content = {
                            @Content(
                                    schema = @Schema(implementation = ProjectTransformed.class),
                                    mediaType = "application/json"
                            )
                    }
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Not Found",
                    content = {
                            @Content(
                                    schema = @Schema()
                            )
                    }
            )
    })

    // GET http://localhost:8082/github/{owner}/{repo}
    @GetMapping("/{owner}/{repoName}")
    public ProjectTransformed findOne(
            @Parameter(description = "Owner of the project") @PathVariable String owner,
            @Parameter(description = "Name of the project's repository") @PathVariable String repoName,
            @Parameter(description = "Recent commits to return from the last X days, where X is sinceCommits") @RequestParam(name = "sinceCommits", required = false, defaultValue = "2") int sinceCommits,
            @Parameter(description = "Recent issues to return from the last X days, where X is sinceIssues") @RequestParam(name = "sinceIssues", required = false, defaultValue = "20") int sinceIssues,
            @Parameter(description = "Number of pages to retrieve") @RequestParam(defaultValue = "2") int maxPages
    ) throws ProjectNotFoundException {
        Repos project = this.githubMinerService.getGitHubRepo(owner, repoName, maxPages);

        if(project == null){
            throw new ProjectNotFoundException();
        }

        List<CommitOuter> rawCommits = this.githubMinerService.getGitHubCommits(owner, repoName, sinceCommits, maxPages);
        List<Issue> rawIssues = this.githubMinerService.getGitHubIssues(owner, repoName, sinceIssues, maxPages);
        Map<String, List<Comment>> rawComments = rawIssues.stream()
                .collect(Collectors.toMap(
                        IssueOuter -> IssueOuter.getId().toString(),
                        IssueOuter -> this.githubMinerService.get
                ))

    }

}
