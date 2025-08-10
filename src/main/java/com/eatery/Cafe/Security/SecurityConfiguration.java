package com.eatery.Cafe.Security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
// import org.springframework.security.authentication.AuthenticationManager;
// import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
// import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
// import org.springframework.security.core.userdetails.User;
// import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
// import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import com.eatery.Cafe.Services.MyUserService;

@SuppressWarnings("deprecation")
@Configuration
@EnableWebSecurity
@EnableGlobalMethodSecurity(prePostEnabled = true)
public class SecurityConfiguration {
    

      @Autowired
    private MyUserService userDetailService;

      @Bean
      public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
          httpSecurity
              .csrf(AbstractHttpConfigurer::disable)
              .authorizeHttpRequests(registry -> {
                  registry.requestMatchers("/", "/home","/register/**","/login","/dishes/**","/css/**").permitAll() // Allow access to the home page
                          .requestMatchers("/owner/**","/chefs/**","/owners/**","/purchases/**","/suppliers/**").hasRole("OWNER")
                          .requestMatchers("/chef/**").hasRole("CHEF")
                          .requestMatchers("/waiter/**").hasRole("WAITER")
                          .requestMatchers("/user/**").hasRole("USER")
                          .anyRequest().authenticated(); // All other requests require authentication
              })
              .formLogin(form -> form
                  .loginPage("/login") // Specify your login page URL if needed
                  .successHandler(new Custom_Auth_SuccessHandler())
                  .permitAll() // Allow everyone to access the login page
              )
            //   .addFilter(new JsonAuthenticationFilter(authenticationManager(authConfig)))
              .logout(logout -> logout
                  .logoutUrl("/logout") // Specify your logout URL
                  .logoutSuccessUrl("/") // Redirect to home after logout
                  .invalidateHttpSession(true)
                  .deleteCookies("JSESSIONID")
                  .permitAll()
              );
      
          return httpSecurity.build(); // Build and return the SecurityFilterChain
      }
      

        // @Bean
        // public UserDetailsService userDetailsService() {
        //     UserDetails normalUser = User.builder()
        //             .username("abhi")
        //             .password("$2a$12$pLlEDlW7J3LJMLMl0Uv8Xu.NO1TYDvrMmIpoDhpHZ3So65XlsR.Vy")
        //             .roles("USER")
        //             .build();
        //     UserDetails adminUser = User.builder()
        //             .username("ani")
        //             .password("$2a$12$4MVGfzHJ2C370at3MTGHdeX6z/kon2X5KbVWZTGfqjWBhj.KnQBuC")
        //             .roles("OWNER", "USER")
        //             .build();
        //     return new InMemoryUserDetailsManager(normalUser, adminUser);
        // }


        @Bean
        public UserDetailsService userdetiaDetailsService(){
            return userDetailService;
        }

        @Bean
        public AuthenticationProvider authenticationProvider() {
            DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
            provider.setUserDetailsService(userDetailService);
            provider.setPasswordEncoder(passwordEncoder());
            return provider;
        }

        @Bean
        public PasswordEncoder passwordEncoder() {
            return new BCryptPasswordEncoder();
        }

    //    @Bean
    //     public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception {
    //         return authConfig.getAuthenticationManager();
    //     }

}
