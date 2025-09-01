//package com.master.service.auth.service;
//
//import com.master.service.auth.model.AppUserEntity;
//import com.master.service.auth.repository.AppUserRepository;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.core.authority.SimpleGrantedAuthority;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.security.core.userdetails.UsernameNotFoundException;
//import org.springframework.stereotype.Service;
//
//import java.util.Arrays;
//import java.util.List;
//
//@Service("userDetailsService")
//public class UserDetailServiceImpl implements UserDetailsService {
//
//
//    @Autowired
//    private AppUserRepository appUserRepository;
//
//    @Override
//    public UserDetails loadUserByUsername(String name) throws UsernameNotFoundException {
//
////        Optional<User> optionalUser = userDetailRepository.findByUsername(name);
////
////        optionalUser.orElseThrow(() -> new UsernameNotFoundException("Username or password wrong"));
////
////        UserDetails userDetails = new AuthUserDetail(optionalUser.get());
////       // new AccountStatusUserDetailsChecker().check(userDetails);
////        return userDetails;
//
//    	System.out.println("########### UserDetailServiceImpl loadUserByEmail ");
//		AppUserEntity appUserEntity = appUserRepository.getAppUserByEmail(name);
//		if (appUserEntity == null) {
//			throw new UsernameNotFoundException("Invalid username or password.");
//		}
//		return new org.springframework.security.core.userdetails.User(appUserEntity.getEmailId(),
//				appUserEntity.getPassword(), getAuthority());
//
//
//    }
//
//
//
//    private List<SimpleGrantedAuthority> getAuthority() {
//		System.out.println("########### UserServiceImpl getAuthority ");
//		return Arrays.asList(new SimpleGrantedAuthority("ROLE_ADMIN"));
//	}
//}
