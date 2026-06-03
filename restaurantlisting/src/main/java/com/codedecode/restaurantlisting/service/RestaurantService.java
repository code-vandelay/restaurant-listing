package com.codedecode.restaurantlisting.service;

import com.codedecode.restaurantlisting.dto.RestaurantDTO;
import com.codedecode.restaurantlisting.entity.Restaurant;
import com.codedecode.restaurantlisting.mapper.RestaurantMapper;
import com.codedecode.restaurantlisting.repo.RestaurantRepo;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class RestaurantService {

    private final RestaurantRepo restaurantRepo;
    private final RestaurantMapper restaurantMapper;

    public RestaurantService(RestaurantRepo restaurantRepo,
                             RestaurantMapper restaurantMapper) {

        this.restaurantRepo = restaurantRepo;
        this.restaurantMapper = restaurantMapper;
    }

    public List<RestaurantDTO> findAllRestaurants() {

        List<Restaurant> restaurants = restaurantRepo.findAll();

        return restaurants.stream()
                .map(restaurantMapper::mapRestaurantToRestaurantDTO)
                .collect(Collectors.toList());
    }

    public RestaurantDTO addRestaurantInDB(RestaurantDTO restaurantDTO) {

        Restaurant restaurant =
                restaurantMapper.mapRestaurantDTOToRestaurant(restaurantDTO);

        Restaurant savedRestaurant = restaurantRepo.save(restaurant);

        return restaurantMapper
                .mapRestaurantToRestaurantDTO(savedRestaurant);
    }

    public ResponseEntity<RestaurantDTO> fetchRestaurantById(Integer id) {

        Optional<Restaurant> restaurant = restaurantRepo.findById(id);

        if (restaurant.isPresent()) {

            RestaurantDTO restaurantDTO =
                    restaurantMapper.mapRestaurantToRestaurantDTO(restaurant.get());

            return new ResponseEntity<>(restaurantDTO, HttpStatus.OK);
        }

        return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
    }
}