package com.exploreindia.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.exploreindia.entity.Package;
import com.exploreindia.entity.UserReg;

import java.util.List;
import java.util.Optional;


public interface RegisterRepo extends JpaRepository<UserReg, Integer>{
	
	Optional<UserReg>  findByEmailAndPassword(String email, String password);
	List<UserReg> findByRole(String role);
	Optional<UserReg> findByUidAndRole(int uid, String role);
	Optional<Package> findByUid(int uid);

}
