package net.journalappproject.journalApp.service;

import lombok.extern.slf4j.Slf4j;
import net.journalappproject.journalApp.entity.JournalEntry;
import net.journalappproject.journalApp.entity.User;
import net.journalappproject.journalApp.repository.JournalEntryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Slf4j
@Component
public class JournalEntryService {

    @Autowired
    JournalEntryRepository journalEntryRepository;

    @Autowired
    private UserService userService;


    @Transactional
    public void saveJournalEntry(JournalEntry journalEntry, String username){
        try{
            User user = userService.findByUserName(username);
            journalEntry.setDate(LocalDateTime.now());
            JournalEntry saved = journalEntryRepository.save(journalEntry);
            user.getJournalEntries().add(saved);
//            user.setUserName(null);
            userService.saveUser(user);
        } catch (Exception e) {
            log.error("Exception occurred while saving journal entry: " + e.getMessage());
            throw new RuntimeException("An error occurred while saving the entry.",e);
        }
    }

    public void saveJournalEntry(JournalEntry journalEntry){
        journalEntryRepository.save(journalEntry);
    }

    public List<JournalEntry> getAllEntries(){
        return journalEntryRepository.findAll();
    }

    public Optional<JournalEntry> journalEntryFindById(Long id){
        return journalEntryRepository.findById(id);
    }

    @Transactional
    public boolean journalEntryDeleteById(Long deleteId, String userName){
        boolean removed = false;
        try{
            User user = userService.findByUserName(userName);
            removed = user.getJournalEntries().removeIf(x -> x.getId().equals(deleteId));
            if (removed){
                userService.saveUser(user);
                journalEntryRepository.deleteById(deleteId);
            }
        } catch (Exception e) {
            log.error("Exception occurred while deleting journal entry: " + e.getMessage());
            throw new RuntimeException("An error occurred while deleting the entry.",e);
        }
        return removed;
    }


}
