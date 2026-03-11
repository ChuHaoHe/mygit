package hch.demo.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Dept {
  private int  dept_id;
  private String dept_name;
  private  int manager_id;
  private  String location;
  private int  budget;
  private LocalDate created_at;

}
