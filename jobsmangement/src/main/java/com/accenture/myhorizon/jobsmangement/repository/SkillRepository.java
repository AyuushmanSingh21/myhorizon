package com.accenture.myhorizon.jobsmangement.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.accenture.myhorizon.jobsmangement.entity.SkillEntity;

@Repository
public interface SkillRepository extends JpaRepository<SkillEntity, Integer> {
	
	@Query("from SkillEntity where deleteFlag = 'N' and skillId In (?1) ")
	List<SkillEntity> getSkillByIds(List<Integer> skillId);

}
