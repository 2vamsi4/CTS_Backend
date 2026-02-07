package com.example.demo.service;

import com.example.demo.dto.AddressRequest;
import com.example.demo.entity.Address;
import com.example.demo.entity.User;
import com.example.demo.repo.AddressRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AddressService {

    private final AddressRepository addressRepository;

    public Address addAddress(AddressRequest request, User user) {
        Address address = new Address();
        address.setHouseNo(request.getHouseNo());
        address.setStreet(request.getStreet());
        address.setLandmark(request.getLandmark());
        address.setCity(request.getCity());
        address.setState(request.getState());
        address.setPincode(request.getPincode());
        address.setCountry(request.getCountry());
        address.setMobile(request.getMobile());
        address.setUser(user);
        address.setDefault(false);

        return addressRepository.save(address);
    }

    public List<Address> getUserAddresses(User user) {
        return addressRepository.findByUser(user);
    }

    public void deleteAddress(Long id) {
        addressRepository.deleteById(id);
    }

    public Address updateAddress(Long id, AddressRequest request) {
        Address address = addressRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Address not found"));

        address.setHouseNo(request.getHouseNo());
        address.setStreet(request.getStreet());
        address.setLandmark(request.getLandmark());
        address.setCity(request.getCity());
        address.setState(request.getState());
        address.setPincode(request.getPincode());
        address.setCountry(request.getCountry());
        address.setMobile(request.getMobile());

        return addressRepository.save(address);
    }

    public void setDefaultAddress(Long id, User user) {
        Address oldDefault = addressRepository.findByUserAndIsDefaultTrue(user);
        if (oldDefault != null) {
            oldDefault.setDefault(false);
            addressRepository.save(oldDefault);
        }

        Address newDefault = addressRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Address not found"));

        newDefault.setDefault(true);
        addressRepository.save(newDefault);
    }
}
