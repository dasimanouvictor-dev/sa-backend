package paning.tech.sabackend.entites;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;

@Entity
@Table(name = "CLIENT")
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(unique = true)
    private String email;

    private String telephone;

    @CreationTimestamp
    private LocalDate creation;

    @Column(name = "mise_a_jour")
    @UpdateTimestamp
    private LocalDate miseAJour;

    public Client() {
    }

    public Client(Integer id, String email, String telephone, LocalDate creation, LocalDate miseAJour) {
        this.id = id;
        this.email = email;
        this.telephone = telephone;
        this.creation = creation;
        this.miseAJour = miseAJour;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public LocalDate getCreation() {
        return creation;
    }

    public void setCreation(LocalDate creation) {
        this.creation = creation;
    }

    public LocalDate getMiseAJour() {
        return miseAJour;
    }

    public void setMiseAJour(LocalDate miseAJour) {
        this.miseAJour = miseAJour;
    }
}
