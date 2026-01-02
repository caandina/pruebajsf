package caandina.pruebajsf.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import caandina.pruebajsf.entity.Combobox;
import caandina.pruebajsf.repository.ComboboxRepository;

@Service
public class ComboboxService {
	
	@Autowired
	private ComboboxRepository comboboxRepository;
		
	public List<Combobox> findAll() {
		return comboboxRepository.findAll();
	}

}
