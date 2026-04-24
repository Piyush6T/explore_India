package com.exploreindia.service;

import java.util.List;

import com.exploreindia.entity.Package;

public interface PackageService {
    Package createPackage(int destinationId, Package pkg);
    Package updatePackage(int pid, Package pkg);
    void deletePackage(int pid);
    List<Package> getPackagesByDestination(int destinationId);
    Package getPackageById(int pid);
	List<Package> getAllPackages();
}
