package hch.demo.pojo;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import javax.xml.crypto.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@lombok.Data
@AllArgsConstructor
@NoArgsConstructor
public class Emp {
  private int id;
  private String name;
  private String gender;
  private LocalDate birthday;
  private String email;
  private String phone;
  private String jwt;
}
