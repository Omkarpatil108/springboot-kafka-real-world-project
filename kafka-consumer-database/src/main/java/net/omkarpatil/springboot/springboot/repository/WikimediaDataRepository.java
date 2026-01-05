package net.omkarpatil.springboot.springboot.repository;

import net.omkarpatil.springboot.springboot.entity.WikimediaData;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WikimediaDataRepository extends JpaRepository<WikimediaData,Long> {
}
