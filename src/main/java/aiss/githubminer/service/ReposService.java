package aiss.githubminer.service;

import aiss.githubminer.model.Repos;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

@Service
public class ReposService {

    @Autowired
    RestTemplate restTemplate;

    public Repos getRepos(String owner, String repoName) {
        String uri = "https://api.github.com/repos/";
        String ownerUri = uri + owner + "/" + repoName;
        Repos repos = restTemplate.getForObject(ownerUri, Repos.class);
        return repos;

    }
}