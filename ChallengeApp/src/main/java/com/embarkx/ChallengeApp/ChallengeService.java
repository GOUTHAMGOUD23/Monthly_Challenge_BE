package com.embarkx.ChallengeApp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.Optional;

@Service
public class ChallengeService  {
    private Long nextId=2L;
    @Autowired
    ChallengeRepository challengeRepository;

    public List<Challenge> getAllChallenge(){
        return challengeRepository.findAll();
    }
    public Boolean addChallenge(Challenge ch){
        if(ch!=null){
            ch.setId(nextId++);
            challengeRepository.save(ch);
           return true;
        }else{
            return false;
        }

    }
    public Challenge getChallenge(String month){
        Optional<Challenge> ch=challengeRepository.findByMonthIgnoreCase(month);
        return ch.orElse(null);
    }
    public  boolean updateChallenge(Long id,Challenge updateChallenge) {
        Optional<Challenge> ch =challengeRepository.findById(id);
        if(ch.isPresent()){
            Challenge challengeToUpdate=ch.get();
            challengeToUpdate.setMonth(updateChallenge.getMonth());
            challengeToUpdate.setDescription(updateChallenge.getDescription());
            challengeRepository.save(challengeToUpdate);
            return true;
        }
        return false;

    }
    public boolean deleteChallenge(Long id){
       Optional<Challenge> ch=challengeRepository.findById(id);
       if(ch.isPresent()){
           challengeRepository.deleteById(id);
           return true;
       }
        return false;
    }
}
