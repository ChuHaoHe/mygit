package hch.demo;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class Demo {
    @Test
    public void testGenJWT(){


        Map<String, Object> claims= new HashMap<>();
        claims.put("id","1");
        claims.put("name","tom");
        String jwt = Jwts.builder()
                .signWith(SignatureAlgorithm.HS256, "hechuhao")
                .addClaims(claims)
                .setExpiration(new Date(System.currentTimeMillis() + 3600 * 1000))
                .compact();
        System.out.println(jwt);
    }

    @Test
    public void testParseJWT(){
        Claims cla = Jwts.parser().setSigningKey("hechuhao")
                .parseClaimsJws("eyJhbGciOiJIUzI1NiJ9.eyJuYW1lIjoidG9tIiwiaWQiOiIxIiwiZXhwIjoxNzcwMDI2Mzg3fQ.ctUs1xP7yBtyyymaYI8ejJGW0YMtVe-X4FzUeppdgp0")
                .getBody();
        System.out.println(cla);

    }
}
