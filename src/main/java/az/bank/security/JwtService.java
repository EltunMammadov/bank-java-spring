package az.bank.security;

import az.bank.dto.authDto.TokenResponseDto;
import az.bank.model.Authority;
import az.bank.model.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;

@Service
public class JwtService {
    @Value("${security.jwtProperties.secret}")
    private String secretKey;
    @Value("${security.jwtProperties.expiration}")
    private long jwtExpiration;

    private Key init() {
        byte[] keyBytes = Decoders.BASE64.decode(secretKey);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    //Isdifadeci adini tokenden goturme methodu
    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    //Tokenden xususi melumat cixarmag ucun method
    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    //Claims cixarmag
    private Claims extractAllClaims(String token) {
        return Jwts.parser()
                .setSigningKey(secretKey)
                .parseClaimsJws(token)
                .getBody();
    }

    //Token dogrulamag ucun method
    public boolean isTokenValid(String token, UserDetails userDetails) {
        final String username = extractUsername(token);
        return username.equals(userDetails.getUsername()) && isTokenExpired(token);
    }

    //Token etibarli olub olmamagina baxmag
    private boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    //Tokenin bitme tarixine baxmag
    public Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }

    //Token yaratma
    public TokenResponseDto generateToken(User user) {
        Map<String, Objects> claims = new HashMap<>();
        return createToken(claims, user);
    }

    //Token yaradilma prosesi
    public TokenResponseDto createToken(Map<String, Objects> claims, User user) {
        var token = Jwts.builder()
                .setClaims(claims)
                .setSubject(user.getUsername())
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + jwtExpiration))
                .signWith(init(), SignatureAlgorithm.HS256)
                .claim("role", user.getAuthorities().stream().map(Authority::getRole).toList())
                .claim("email", user.getEmail())
                .compact();
        return new TokenResponseDto(token);
    }
}
