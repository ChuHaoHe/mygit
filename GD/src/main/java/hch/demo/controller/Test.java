package hch.demo.controller;

import hch.demo.base.result;
import hch.demo.pojo.Emp;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@RestController
public class Test {
    @RequestMapping("/simpleParam")
    public String simpleParam(@RequestParam(name = "name") String idname, Integer age) {
        System.out.println(idname + "=" + age);
        return "ok";
    }

    @RequestMapping("/simplepojo")
    public result simplepojo(Emp user) {
        System.out.println(user);
        return result.success(user);
    }

    @RequestMapping("/complexpojo")
    public result complexpojo(Emp user) {
        System.out.println(user);
        return result.success(user);
    }
    @RequestMapping("/arrayhobby")
    public result arrayhobby(String[] hobby){
        System.out.println(Arrays.toString(hobby));
        return result.success(hobby);
    }
    @RequestMapping("/listhobby")
    public result listhobby(@RequestParam List<String> hobby){
        System.out.println(hobby);
        return result.success(hobby);
    }

    @RequestMapping("/pathparam/{id}/{name}")
    public result pathparam(@PathVariable int id,@PathVariable String name){
        System.out.println(id);
        System.out.println(name);
        return result.success();
    }
}
