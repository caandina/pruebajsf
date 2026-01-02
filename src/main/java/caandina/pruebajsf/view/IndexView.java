package caandina.pruebajsf.view;

import java.io.Serializable;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;
import lombok.Data;

@Data
@Named("indexView") 
@RequestScoped
public class IndexView implements Serializable {
	
	private String name;
    private String greeting;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGreeting() {
        return greeting;
    }

    public void submit() {
        if (name != null && !name.trim().isEmpty()) {
            this.greeting = "Hello, " + name.trim() + "!";
        } else {
            this.greeting = null;
        }
    }

}
