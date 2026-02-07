package com.example.demo.controller;

import com.example.demo.dto.AddressRequest;
import com.example.demo.dto.AddressResponse;
import com.example.demo.entity.Address;
import com.example.demo.entity.User;
import com.example.demo.service.AddressService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user/address")
@RequiredArgsConstructor
@CrossOrigin("*")
public class AddressController {

    private final AddressService addressService;

    @PostMapping("/addAddress")
    public AddressResponse addAddress(@Valid @RequestBody AddressRequest request,
                                      @AuthenticationPrincipal User user) {
        Address address = addressService.addAddress(request, user);
        return mapToResponse(address);
    }

    @GetMapping
    public List<AddressResponse> getAddresses(@AuthenticationPrincipal User user) {
        return addressService.getUserAddresses(user)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private AddressResponse mapToResponse(Address address) {
        return AddressResponse.builder()
                .id(address.getId())
                .houseNo(address.getHouseNo())
                .street(address.getStreet())
                .landmark(address.getLandmark())
                .city(address.getCity())
                .state(address.getState())
                .pincode(address.getPincode())
                .country(address.getCountry())
                .mobile(address.getMobile())
                .isDefault(address.isDefault())
                .build();
    }


    @PutMapping("/{id}")
    public Address updateAddress(@PathVariable Long id,
                                 @RequestBody AddressRequest request) {
        return addressService.updateAddress(id, request);
    }

    @DeleteMapping("/{id}")
    public String deleteAddress(@PathVariable Long id) {
        addressService.deleteAddress(id);
        return "Address deleted successfully";
    }

    @PutMapping("/{id}/default")
    public String setDefault(@PathVariable Long id,
                             @AuthenticationPrincipal User user) {
        addressService.setDefaultAddress(id, user);
        return "Default address set";
    }
}
