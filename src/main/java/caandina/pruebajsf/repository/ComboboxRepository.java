package caandina.pruebajsf.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import caandina.pruebajsf.entity.Combobox;

@Repository
public interface ComboboxRepository extends JpaRepository<Combobox,Integer> {

}
