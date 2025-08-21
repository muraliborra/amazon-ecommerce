package com.muraliborra.amazon_ecommerce.mapper;

public interface GenericMapper<E, C, U, R> {
  E toEntity(C dto);
  void updateEntity(U dto, E entity);
  R toResponse(E entity);
}
