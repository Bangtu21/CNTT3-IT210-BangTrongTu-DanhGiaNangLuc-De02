package spring_boot.dgnlde02.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Entity
@Table(name = "artifacts")
public class Artifact {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "arifact_id")
    private Long id;

    @NotBlank(message = "Tên hiện vật không được để trống")
    @Size(min = 5, max = 150, message = "Tên hiện vật phải từ 5 đến 150 ký tự")
    @Column(name = "arifact_name", nullable = false, length = 150)
    private String name;

    @NotBlank(message = "Nguồn gốc không được để trống hoặc chỉ chứa khoảng trắng")
    @Column(name = "arifact_origin", nullable = false)
    private String origin;

    @NotNull(message = "Ngày tiếp nhận không được để trống")
    @PastOrPresent(message = "Ngày tiếp nhận không được là ngày trong tương lai")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(name = "arifact_date", nullable = false)
    private LocalDate date;

    public Artifact() {
    }

    public Artifact(String name, String origin, LocalDate date) {
        this.name = name;
        this.origin = origin;
        this.date = date;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getOrigin() {
        return origin;
    }

    public void setOrigin(String origin) {
        this.origin = origin;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }
}
