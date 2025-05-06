package com.av.libraryManagement.repositories;

import com.av.libraryManagement.entities.IssueRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface IssueRecordRepository extends JpaRepository<IssueRecord,Long> {
  Optional<IssueRecord> findById(IssueRecord issueRecord);
}
