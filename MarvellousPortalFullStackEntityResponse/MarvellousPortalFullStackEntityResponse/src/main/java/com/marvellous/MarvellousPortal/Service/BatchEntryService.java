package com.marvellous.MarvellousPortal.Service;

import com.marvellous.MarvellousPortal.Repository.BatchEntryRepository;
import com.marvellous.MarvellousPortal.entity.BatchEntry;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Optional;

public class BatchEntryService
{
    @Autowired
    private BatchEntryRepository batchentryrepository;
    //c
    //Post

    public void save(BatchEntry batchentry)
    {
        BatchEntryRepository.save(batchentry);
    }

    public List<BatchEntry> getAll()
    {
        return repo.findAll();
    }

    public Optional<BatchEntry> getById(String id)
    {
        return repo.findById(id);
    }

    public BatchEntry update(String id, BatchEntry updated)
    {
        updated.setId(id);
                return repo.save(updated);
    }

    public void delete(String id)
    {
        repo.deleteById(id);
    }

}
