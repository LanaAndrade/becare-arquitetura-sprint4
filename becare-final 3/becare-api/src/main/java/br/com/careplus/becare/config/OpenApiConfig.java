package br.com.careplus.becare.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuração do Springdoc OpenAPI (Swagger UI) com suporte a JWT Bearer.
 */
@Configuration
public class OpenApiConfig {

    private static final String SECURITY_SCHEME_NAME = "bearerAuth";

    @Bean
    public OpenAPI becareOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("BeCare API")
                        .description("""
                                **BeCare** é o módulo social e gamificado do app Care Plus.
                                
                                Beneficiários publicam microações saudáveis, acumulam insígnias e participam
                                de desafios colaborativos alinhados aos 7 Pilares de bem-estar:
                                Prevenção, Alimentação, Hidratação, Atividade Física, Saúde Mental,
                                Engajamento Social e Sono.
                                
                                **Sprint 4 – SOA e WebServices | Autenticação JWT** | FIAP 2025
                                
                                > Para testar endpoints protegidos: faça POST /api/v1/auth/login,
                                > copie o token retornado e clique em **Authorize** acima.
                                """)
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Grupo BeCare – FIAP")
                                .email("rm553190@fiap.com.br"))
                        .license(new License()
                                .name("MIT")
                                .url("https://opensource.org/licenses/MIT")))
                .addSecurityItem(new SecurityRequirement().addList(SECURITY_SCHEME_NAME))
                .components(new Components()
                        .addSecuritySchemes(SECURITY_SCHEME_NAME,
                                new SecurityScheme()
                                        .name(SECURITY_SCHEME_NAME)
                                        .type(SecurityScheme.Type.HTTP)
                                        .scheme("bearer")
                                        .bearerFormat("JWT")
                                        .description("Cole o token JWT obtido em /api/v1/auth/login")));
    }
}
