package com.Recurring.Proposal.Service;

import com.Recurring.Proposal.Entity.ProposalEntity;
import com.Recurring.Proposal.Repositroy.ProposalRepositroy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.Optional;

@Service
public class ProposalService {
    @Autowired
    private ProposalRepositroy proposalRepositroy;

    public ProposalEntity createNewProposal(ProposalEntity proposal) {

        return proposalRepositroy.save(proposal);
    }
    public List<ProposalEntity>getAllProposal() {
        return proposalRepositroy.findAll();

    }
    public Optional<ProposalEntity>getAllById(int id){
        return proposalRepositroy.findById(id);
    }
    public ProposalEntity updateProposalById(int id ,ProposalEntity proposal){
        Optional<ProposalEntity> byId = proposalRepositroy.findById(id);
        if(byId.isPresent()){
            ProposalEntity proposal1 = byId.get();
            proposal1.setTotal_population_of_state_ut(proposal.getTotal_population_of_state_ut());
            proposal1.setTotal_rural_population_of_state_ut(proposal.getTotal_rural_population_of_state_ut());
            proposal1.setPercent_of_rural_population_state_ut(proposal.getPercent_of_rural_population_state_ut());
            proposal1.setName_of_etc(proposal.getName_of_etc());
            proposal1.setFinancial_year(proposal.getFinancial_year());
            proposal1.setName_of_director_principal(proposal.getName_of_director_principal());
            proposal1.setAddress(proposal.getAddress());
            proposal1.setMobile_number(proposal.getMobile_number());
            proposal1.setE_mail(proposal.getE_mail());
            proposal1.setFunctional(proposal.getFunctional());
            proposal1.setBuilding(proposal.getBuilding());
            proposal1.setNumber_of_faculty_permanent(proposal.getNumber_of_faculty_permanent());
            proposal1.setNumber_of_faculty_contract(proposal.getNumber_of_faculty_contract());
            proposal1.setNumber_of_other_staff(proposal.getNumber_of_other_staff());
            proposal1.setHostel_faculty(proposal.getHostel_faculty());
            proposal1.setNumber_of_seat_in_hostel(proposal.getNumber_of_seat_in_hostel());
            proposal1.setTraining_halls_number(proposal.getTraining_halls_number());
            proposal1.setTraining_halls_capacity(proposal.getTraining_halls_capacity());
            proposal1.setComputer_lab_number(proposal.getComputer_lab_number());
            proposal1.setComputer_lab_capacity(proposal.getComputer_lab_capacity());
            proposal1.setDining_halls_number(proposal.getDining_halls_number());
            proposal1.setDining_halls_capacity(proposal.getDining_halls_capacity());
            proposal1.setNumber_of_kitchens(proposal.getNumber_of_kitchens());
            proposal1.setAuditorium_committee_room_number(proposal.getAuditorium_committee_room_number());
            proposal1.setAuditorium_committee_room_capacity(proposal.getAuditorium_committee_room_capacity());
            proposal1.setRemarks(proposal.getRemarks());
            proposal1.setType_of_grant_requested(proposal.getType_of_grant_requested());
            proposal1.setFrom_funds_released_by_mord_including_state_share(proposal.getFrom_funds_released_by_mord_including_state_share());
            proposal1.setRun_from_mord_state_share_funds(proposal.getRun_from_mord_state_share_funds());
            proposal1.setRun_from_mord_state_share_funds(proposal.getRun_from_mord_state_share_funds());
            proposal1.setRun_from_funds_from_various_source(proposal.getRun_from_funds_from_various_source());
            proposal1.setInstallment_number(proposal.getInstallment_number());
            proposal1.setName(proposal.getName());
            proposal1.setFinancial_year(proposal.getFinancial_year());
            proposal1.setInstallment_type(proposal.getInstallment_type());
            proposal1.setType_of_faculty(proposal.getType_of_faculty());
            proposal1.setPay_scale(proposal.getPay_scale());
            proposal1.setPost(proposal.getPost());
            proposal1.setFaculty(proposal.getFaculty());
            proposal1.setProposal(proposal.getProposal());
            proposal1.setEnd_date(proposal.getEnd_date());
            proposal1.setTotal_duration(proposal.getTotal_duration());
            proposal1.setTarget_group(proposal.getTarget_group());
            proposal1.setTraining_group(proposal.getTraining_group());
            proposal1.setTraining_subject(proposal.getTraining_subject());
            proposal1.setNumber_of_trainees(proposal.getNumber_of_trainees());
            proposal1.setExpenditure_on_training(proposal.getExpenditure_on_training());
            proposal1.setProvision_of_meal(proposal.getProvision_of_meal());
            proposal1.setTravel_expenses(proposal.getTravel_expenses());
            proposal1.setPurchase_of_books(proposal.getPurchase_of_books());
            proposal1.setWater_supply_electricity(proposal.getWater_supply_electricity());
            proposal1.setOffice_contingency(proposal.getOffice_contingency());
            proposal1.setSalary_to_non_teaching(proposal.getSalary_to_non_teaching());
            proposal1.setSalary_of_core_faculty(proposal.getSalary_of_core_faculty());
            proposal1.setUndertaking_from_head(proposal.getUndertaking_from_head());
            proposal1.setDetails_of_participants_trained(proposal.getDetails_of_participants_trained());
            proposal1.setAttendance_sheet(proposal.getAttendance_sheet());
            proposal1.setAudit_Report(proposal.getAudit_Report());
            proposal1.setCertificate_from_auditor(proposal.getCertificate_from_auditor());
            proposal1.setUndertaking_from_head(proposal.getUndertaking_from_head());
            proposal1.setNo_embezzlement(proposal.getNo_embezzlement());
            proposal1.setContinuation_order(proposal.getContinuation_order());
            proposal1.setProof_of_remittance(proposal.getProof_of_remittance());
            proposal1.setStatement_of_expenditure(proposal.getStatement_of_expenditure());
            return proposalRepositroy.save(proposal1);
        }else {
            throw new RuntimeException("Proposal not found");
        }
    }


}
