package hch.demo.pojo;

import lombok.Data;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@Configuration // 配置类
@Data
public class Common {

    private String name;

    private String sex;
}
