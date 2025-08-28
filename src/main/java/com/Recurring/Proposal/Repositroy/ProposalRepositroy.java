package com.Recurring.Proposal.Repositroy;

import com.Recurring.Proposal.Entity.ProposalEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProposalRepositroy extends JpaRepository<ProposalEntity,Integer> {
}
