package net.journalappproject.journalApp.repository;

import net.journalappproject.journalApp.entity.ConfigJournalAppEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConfigJournalAppRepository extends JpaRepository<ConfigJournalAppEntity, String> {
}
