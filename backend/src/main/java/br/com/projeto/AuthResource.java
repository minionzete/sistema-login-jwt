
package br.com.projeto;

import io.smallrye.jwt.build.Jwt;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.Set;

@Path("/auth")
public class AuthResource {

    public record LoginRequest(String username, String password) {}

    @POST
    @Path("/login")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response login(LoginRequest request) {

        if ("admin".equals(request.username())
                && "123456".equals(request.password())) {

            String token = Jwt.issuer("login-jwt")
                    .upn("admin")
                    .groups(Set.of("USER"))
                    .sign();

            return Response.ok(
                    java.util.Map.of("token", token)
            ).build();
        }

        return Response.status(Response.Status.UNAUTHORIZED)
                .entity(java.util.Map.of("erro", "Usuário ou senha incorretos"))
                .build();
    }
}
