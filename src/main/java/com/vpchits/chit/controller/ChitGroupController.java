package com.vpchits.chit.controller;

import com.vpchits.chit.entity.ChitGroup;
import com.vpchits.chit.entity.GroupStatus;
import com.vpchits.chit.repository.ChitGroupRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/chit-group")
@CrossOrigin(origins = "*")
public class ChitGroupController {

    private final ChitGroupRepository repo;

    public ChitGroupController(ChitGroupRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<ChitGroup> getAll() {
        return repo.findAll();
    }

    @PostMapping
    public ChitGroup create(@RequestBody ChitGroup g) {
        applyRules(g);
        return repo.save(g);
    }

    @PutMapping("/{id}")
    public ChitGroup update(@PathVariable int id, @RequestBody ChitGroup g) {
        g.setId(id);
        applyRules(g);
        return repo.save(g);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id) {
        repo.deleteById(id);
    }

    // ✅ ONLY NEW LOGIC
    private void applyRules(ChitGroup g) {

        // ✅ CLOSED requires end date
        if (g.getStatus() == GroupStatus.CLOSED && g.getEndDate() == null) {
            throw new RuntimeException(
                    "End Date is mandatory when status is CLOSED"
            );
        }

        // ✅ ACTIVE / DEACTIVATED clears end date
        if (g.getStatus() != GroupStatus.CLOSED) {
            g.setEndDate(null);
        }
    }
}
