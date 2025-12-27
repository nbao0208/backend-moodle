package com.self.moodlebackend.configs;

import com.self.moodlebackend.entities.UserAccountEntity;
import com.self.moodlebackend.entities.UserRoleEntity;
import com.self.moodlebackend.repositories.UserAccountRepository;
import com.self.moodlebackend.repositories.UserRoleRepository;
import java.util.ArrayList;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@RequiredArgsConstructor
public class ApplicationConfiguration {
  private final UserAccountRepository userAccountRepository;
  private final UserRoleRepository userRoleRepository;

  @Bean
  public UserDetailsService userDetailsService() {
    return username -> {
      UserAccountEntity userAccountEntity =
          userAccountRepository
              .findByUsername(username)
              .orElseThrow(
                  () -> new UsernameNotFoundException("User not found with username: " + username));
      List<UserRoleEntity> userRoleEntities =
          userRoleRepository.findAllByUser_Id(userAccountEntity.getUser().getId());
      List<GrantedAuthority> grantedAuthorities = new ArrayList<>();
      userRoleEntities.forEach(
          userRoleEntity ->
              grantedAuthorities.addAll(
                  userRoleEntity.getRole().getRole().getGrantedAuthorities()));

      return new User(
          userAccountEntity.getUsername(), userAccountEntity.getPassword(), grantedAuthorities);
    };
  }

  @Bean
  public AuthenticationProvider authenticationProvider() {
    // username password authentication provider
    DaoAuthenticationProvider daoAuthenticationProvider = new DaoAuthenticationProvider();
    daoAuthenticationProvider.setUserDetailsService(userDetailsService());
    daoAuthenticationProvider.setPasswordEncoder(passwordEncoder());
    return daoAuthenticationProvider;
  }

  @Bean
  public AuthenticationManager authenticationManager(
      AuthenticationConfiguration authenticationConfiguration) throws Exception {
    return authenticationConfiguration.getAuthenticationManager();
  }

  @Bean
  public PasswordEncoder passwordEncoder() {
    // one side hashing password encoder
    return new BCryptPasswordEncoder();
  }
}
