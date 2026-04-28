package spring_boot.dgnlde02.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import spring_boot.dgnlde02.model.Artifact;
import spring_boot.dgnlde02.service.ArtifactService;
import spring_boot.dgnlde02.service.impl.ArtifactServiceImpl;

import java.util.List;

@Controller
@RequestMapping("/artifacts")
public class ArtifactController {
    @Autowired
    private final ArtifactService artifactService;

    public ArtifactController(ArtifactService artifactService) {
        this.artifactService = artifactService;
    }

    @GetMapping("/artifacts")
    public String findAllArtifacts(Model model) {
        List<Artifact> artifacts = artifactService.findAll();
        model.addAttribute("artifacts", artifacts);
        return "list-artifacts";
    }

    //Form thêm
    @GetMapping("/insertArtifact")
    public String insertArtifact(Model model) {
        model.addAttribute("a", new Artifact());
        return "insertArtifact";
    }

    @PostMapping("/insertArtifact")
    public String insertArtifactPro(@ModelAttribute("a") Artifact a, Model model) {
        Artifact artifact = artifactService.insertArtifact(a);
        if (artifact != null) {
            return "redirect:/artifacts/";
        }
        model.addAttribute("a", new Artifact());
        return "insertArtifact";
    }

}
