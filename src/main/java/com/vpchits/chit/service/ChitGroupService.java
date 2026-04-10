package com.vpchits.chit.service;

import com.vpchits.chit.entity.ChitGroup;
import com.vpchits.chit.repository.ChitGroupRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ChitGroupService {

    @Autowired
    private ChitGroupRepository chitGroupRepository;

    public ChitGroup saveGroup(ChitGroup group) {
        return chitGroupRepository.save(group);
    }
}