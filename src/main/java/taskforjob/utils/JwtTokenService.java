package taskforjob.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import taskforjob.enums.ProfileRole;

import javax.crypto.SecretKey;
import java.security.Key;
import java.util.Date;
import java.util.function.Function;

@Service
public class JwtTokenService {
    @Value("${application.security.jwt.expiration}")
    private long accessTokenExpiration;
    @Value("${application.security.jwt.refresh-token.expiration}")
    private long refreshTokenLifeTime /*= 1000 * 3600 * 24 * 7*/;// 7-Days
    private long mailMsgLifeTime = 60 * 60 * 1000; // an hour
    @Value("${application.security.jwt.secret}")
    private String secretKey;

    public String generateAccessToken(String userName, ProfileRole role) {
        return buildJwtToken(userName,role,accessTokenExpiration);
    }
//    public String generateRefreshToken(String userName, List<ProfileRole> roles) {
//      return   buildJwtToken(userName,roles,refreshTokenLifeTime);
//    }
    public String generateEmailToken(String profileId) {
        return Jwts
                .builder()
                .subject(profileId)
                .claim("profileId", profileId)
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis()+ mailMsgLifeTime))
                .signWith(key())
                .compact();
    }

    private String buildJwtToken(String userName,ProfileRole role, long expiresIn) {
        return Jwts
                .builder()
                .subject(userName)
                .claim("userName", userName)
                .claim("roles", role)
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis() + expiresIn))
                .signWith(key())
                .compact();
    }

    public String decode(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    public boolean isValidateToken(String token, UserDetails userDetails) {
        final String username = decode(token);
        return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
    }

    private Boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    private Date extractExpiration(String token) {
        return extractAllClaims(token).getExpiration();
    }

    private <T> T extractClaim(String token, Function<Claims, T> claimResolver) {
        final Claims claims = extractAllClaims(token);
        return claimResolver.apply(claims);
    }

    private Claims extractAllClaims(String token) {
        return Jwts
                .parser()
                .verifyWith((SecretKey) key())
                .build()
                .parseSignedClaims(token)
                .getPayload();

    }

    private Key key() {
        return Keys.hmacShaKeyFor(Decoders.BASE64.decode(SHA256Util.sha256(secretKey)));
    }

//    public String decodeEmailToken(String token) {
//        return null;
//    }
}
