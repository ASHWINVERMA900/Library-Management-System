package com.av.libraryManagement.controllers;

import com.av.libraryManagement.entities.IssueRecord;
import com.av.libraryManagement.services.IssueRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/issue-records")
public class IssueRecordController {
    @Autowired
    private IssueRecordService issueRecordService;

    @PostMapping("/issue-book/{bookId}")
    public ResponseEntity<IssueRecord> issueTheBook(@PathVariable("bookId") Long id){
       return ResponseEntity.ok(issueRecordService.issueTheBook(id));
    }
    public ResponseEntity<IssueRecord> returnTheBook(@PathVariable Long issuedRecordId){
        return  ResponseEntity.ok(issueRecordService.returnTheBook(issuedRecordId));
    }
}
