package com.Recurring.Proposal.Controller;


import com.Recurring.Proposal.Entity.ProposalEntity;
import com.Recurring.Proposal.Service.ProposalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("save")
public class ProposalController {
    @Autowired

    private ProposalService proposalService;
    @PostMapping(value = "create")
    public String createNewProposal(@RequestBody ProposalEntity proposal){
        proposalService.createNewProposal(proposal);
        return "Proposal Successfully";
    }
    @GetMapping(value = "getProposal")
    public List<ProposalEntity> getAllProposal() {
        return proposalService.getAllProposal();
    }
    @GetMapping(value = "getById")
    public ResponseEntity<?>getAllById(@RequestParam int id){
        Optional<ProposalEntity> byId = proposalService.getAllById(id);
        if(byId.isPresent()){
            return ResponseEntity.ok(byId.get());
        }else{
            return  ResponseEntity.status(HttpStatus.NOT_FOUND).body("not found:"+ id);
        }

    }
    @PostMapping(value = "updateById")
    public ResponseEntity<String> updateProposalById (@RequestParam int id , @RequestBody ProposalEntity proposal){
        try {
            ProposalEntity updatedProposal = proposalService. updateProposalById(id, proposal);
            return ResponseEntity.ok("Updated successfully");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Update proposal error: " + e.getMessage());
        }
    }


}
