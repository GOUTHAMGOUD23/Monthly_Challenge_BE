package com.embarkx.ChallengeApp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
@RequestMapping("/ch")
@CrossOrigin(origins = "http://localhost:3000")
public class ChallengeController {
    @Autowired
    private ChallengeService challengeService;

    public ChallengeController(ChallengeService challengeService) {
        this.challengeService = challengeService;
    }

    @GetMapping

    public ResponseEntity<List<Challenge>> getAllChallenge(){
        return new ResponseEntity<>(challengeService.getAllChallenge(),HttpStatus.OK);

    }
    @PostMapping

    public ResponseEntity<String>  addChallenge(@RequestBody Challenge ch1){
        boolean isChallengeAdded= challengeService.addChallenge(ch1);
        if(isChallengeAdded) {
            return new ResponseEntity<>("Challenge added successfully", HttpStatus.OK);
        }else {
            return  new ResponseEntity<>("Challenge added not successfully",HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/{month}")
    public ResponseEntity<Challenge> getChallenge(@PathVariable String month ){
        Challenge ch=challengeService.getChallenge(month);
        if(ch!=null){
            return new ResponseEntity<>(ch,HttpStatus.OK);
        }
        else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

    }
    @PutMapping("/{id}")
    public ResponseEntity<String> updateChallenge( @PathVariable Long id, @RequestBody Challenge updateChallenge){
        boolean isupdateChallenge= challengeService.updateChallenge(id, updateChallenge);
        if(isupdateChallenge) {
            return new ResponseEntity<>("Challenge update successfully", HttpStatus.OK);
        }else {
            return  new ResponseEntity<>("Challenge update not successfully",HttpStatus.NOT_FOUND);
        }
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteChallenge(@PathVariable Long id){
        boolean isdeleteChallenge= challengeService.deleteChallenge(id);
        if(isdeleteChallenge) {
            return new ResponseEntity<>("Challenge deleted successfully", HttpStatus.OK);
        }else {
            return  new ResponseEntity<>("Challenge daleted not successfully",HttpStatus.NOT_FOUND);
        }
    }

}