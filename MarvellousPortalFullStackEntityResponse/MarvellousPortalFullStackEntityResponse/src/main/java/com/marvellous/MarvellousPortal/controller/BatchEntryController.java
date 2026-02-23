package com.marvellous.MarvellousPortal.controller;

import com.marvellous.MarvellousPortal.Service.BatchEntryService;
import com.marvellous.MarvellousPortal.entity.BatchEntry;
import org.apache.el.stream.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

public class BatchEntryController
{

    @Autowired
    private BatchEntryService batchentryservice;

    @PostMapping
    public BatchEntry add(@RequestBody BatchEntry batch)
    {
        return service.save(batch);
    }

    @GetMapping
    public ResponseEntity<?> getAll()
    {
        List <BatchEntry> allData = batchentryservice.getAll();

        if((allData != null)&& !allData.isEmpty())
        {
            return new ResponseEntity<>(allData, HttpStatus.OK);
        }
        else
        {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/{id}")
    public Optional getById(@PathVariable String id)
    {
        return service.getById(id);
    }

    @PutMapping
    public BatchEntry update(@PathVariable String id, @RequestBody BatchEntry batchEntry)
    {
        return service.update(id,batchEntry);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable String id)
    {
        service.delete(id);
        return "Deleted batch with Id" + id;
    }


}
