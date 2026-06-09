package com.microservice1.user.security;

import com.microservice1.user.model.entity.User;
import com.microservice1.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private UserRepository userRepo;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
         return userRepo.findByEmail(email)
                 .map(user-> new org.springframework.security.core.userdetails.User(
                         user.getEmail(),
                         user.getPassword(),
                         user.isEnabled(),
                         true,
                         true,
                         user.isAccountNonLocked(),
                         List.of(new SimpleGrantedAuthority(user.getRole().name()))
                 )).orElseThrow( ()-> new UsernameNotFoundException("User Does not exists "+email ));
    }


}
