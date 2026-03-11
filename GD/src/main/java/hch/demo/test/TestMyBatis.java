package hch.demo.test;

import hch.demo.mapper.UserMapper;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

import java.io.InputStream;
import java.io.IOException;

public class TestMyBatis {
    public static void main(String[] args) throws IOException {
        String resource = "mybatis-config.xml";
        InputStream inputStream = Resources.getResourceAsStream(resource);
        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);
        SqlSession sqlSession = sqlSessionFactory.openSession();
        UserMapper mapper = sqlSession.getMapper(UserMapper.class);
//        List<User> selectall = mapper.selectall();
//        System.out.println(selectall);
//        User s = mapper.selectInConfuse(32, "%四%");
//        System.out.println(s);
//        User user = mapper.selectById(17);
//        List<User> users = mapper.selectByCondition(10);
//        System.out.println(users);
//        System.out.println(user);
//        System.err.println(JSON.toJSONString(users, SerializerFeature.PrettyFormat));
//        List<User> userList = mapper.selectall();
//        System.out.println(userList);
//        User user = mapper.SelectById(110);
//        System.out.println(user);
//       String email="si";
//       String name = "四";
//
//       email = "%" + email +"%";
//       name = "%" + name +"%";
//        List<User> users = mapper.selectByCondition(email,name);
//        System.out.println(users);
//        User user = new User();
//        user.setEmail("jiangyun@qq.com");
//        user.setBirth_date(null);
//        user.setEmp_name("姜云升");
//        user.setPhone("19168083031");
//        user.setGender("男");
//
//
//        mapper.insert(user);
//        sqlSession.commit();
//        mapper.deleteById(4);
//        System.out.println("删除成功");
//        sqlSession.commit();
    }
}
