package io.github.mfthfzn.repository;

import io.github.mfthfzn.entity.Brand;
import io.github.mfthfzn.entity.RefreshToken;

import java.util.Optional;

public interface BrandRepository {

  void insert(Brand brand);

  Optional<Brand> findByName(String name);

  void removeById(Integer id);

}
