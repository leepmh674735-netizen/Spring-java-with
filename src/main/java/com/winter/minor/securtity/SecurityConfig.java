package com.winter.minor.securtity;

import static org.springframework.security.config.Customizer.withDefaults;

import java.util.Arrays;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.RememberMeServices;
import org.springframework.security.web.authentication.rememberme.JdbcTokenRepositoryImpl;
import org.springframework.security.web.authentication.rememberme.PersistentTokenBasedRememberMeServices;
import org.springframework.security.web.authentication.rememberme.PersistentTokenRepository;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import com.winter.minor.model.Authority;
import com.winter.minor.model.Member;
import com.winter.minor.repository.AuthorityRepository;
import com.winter.minor.repository.MemberRepository;

@Configuration
public class SecurityConfig {
	
	//@Bean
	public SecurityFilterChain securityFilterChainDefault(HttpSecurity http) throws Exception {
        http
             .csrf(withDefaults())
             .authorizeHttpRequests(authorize -> authorize.anyRequest().authenticated())
             .formLogin(withDefaults())
             .logout(withDefaults())
             .httpBasic(withDefaults());
        return http.build();
	}
	
	//@Bean
	public SecurityFilterChain securityFilterChainCors(HttpSecurity http, CorsConfigurationSource corsConfigurationSource) throws Exception {
		http
		    .csrf(withDefaults())
		    .cors(cors -> cors.configurationSource(corsConfigurationSource))
		    .authorizeHttpRequests(authorize -> authorize.anyRequest().authenticated())
		    .formLogin(withDefaults())
		    .logout(withDefaults())
		    .httpBasic(withDefaults());
		return http.build();
	}
	
    //@Bean
	CorsConfigurationSource corsConfigurationSource() {
		CorsConfiguration configuration = new CorsConfiguration();
		configuration.setAllowedOrigins(Arrays.asList("https://hanbit.co.kr", "https://www.hanbit.co.kr"));
		configuration.setAllowedMethods(Arrays.asList("GET", "POST"));
		UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
		source.registerCorsConfiguration("/**", configuration);
		return source;
	}
	
	//@Bean
	public SecurityFilterChain securityFilterChainRememberMe(HttpSecurity http, RememberMeServices rememberMeServices) throws Exception {
		http
		    .csrf(withDefaults())
		    .authorizeHttpRequests(authorize -> authorize.anyRequest().authenticated())
	        .rememberMe(remember -> remember.rememberMeServices(rememberMeServices))
	        .formLogin(withDefaults())
	        .logout(withDefaults())
	        .httpBasic(withDefaults());
		return http.build();
	}
	
	@Bean
	RememberMeServices rememberMeServices(UserDetailsService userDetailsService, PersistentTokenRepository tokenRepository) {
		return new PersistentTokenBasedRememberMeServices("myRememberMekey", userDetailsService, tokenRepository);
	}
	
	@Bean
	PersistentTokenRepository persistentRepository(DataSource dataSource) {
		JdbcTokenRepositoryImpl repository = new JdbcTokenRepositoryImpl();
		repository.setDataSource(dataSource);
		return repository;
	}
	
	//@Bean
	public SecurityFilterChain securityFilterChainLoginLogout(HttpSecurity http) throws Exception {
		http
		       .authorizeHttpRequests(authorize -> authorize
		    		   .requestMatchers("/").permitAll()
		    		   .anyRequest().authenticated())
		       .rememberMe(withDefaults())
		       .formLogin(login -> login
		    		   .loginPage("/login")
		               .defaultSuccessUrl("/")
		               .usernameParameter("username")
		    		   .passwordParameter("password")
		    		   .permitAll())
		       .logout(logout -> logout
		    		   .logoutUrl("/logout")
		    		   .logoutSuccessUrl("/home")
		    		   .permitAll());
		return http.build();
	}
	
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http
		     .authorizeHttpRequests(authorize -> authorize
		               .requestMatchers("/", "/home").permitAll()
		               .requestMatchers("/member/**").hasAuthority("ROLE_ADMIN")
		               .anyRequest().authenticated())
		     .formLogin(withDefaults()) 
		     .logout(withDefaults());
		return http.build();
	}
	
	//@Bean
	public UserDetailsService userDetailsServiceInMemory() {
		UserDetails user = User.builder()
		         .username("user")
		         .password("{noop}password")
		         .roles("USER")
		         .build();
		UserDetails admin = User.builder()
				.username("admin")
				.password("{noop}password")
				.roles("USER", "ADMIN")
				.build();
		return new InMemoryUserDetailsManager(user, admin);
	}
	
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
	//@Bean
	UserDetailsManager userDetailsManagerJdbc(DataSource dataSource) {
		return new JdbcUserDetailsManager(dataSource);
	}
	
	@Bean
	public UserDetailsService userDetailsServiceCustom(MemberRepository memberRepository, AuthorityRepository authorityRepository) {
		return new UserDetailsService() {
			@Override
			public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
				Member member = memberRepository.findByEmail(username)
						.orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));
				List<Authority> authorities = authorityRepository.findByMember(member);
				return new MemberUserDetails(member, authorities);
			}
		};
	}
}