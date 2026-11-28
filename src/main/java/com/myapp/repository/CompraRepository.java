package com.myapp.repository;

import com.myapp.domain.Compra;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the Compra entity.
 */
@Repository
public interface CompraRepository extends JpaRepository<Compra, Long> {
    @Query("select compra from Compra compra where compra.usuario.login = ?#{authentication.name}")
    List<Compra> findByUsuarioIsCurrentUser();

    default Optional<Compra> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<Compra> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<Compra> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select compra from Compra compra left join fetch compra.usuario left join fetch compra.proveedor",
        countQuery = "select count(compra) from Compra compra"
    )
    Page<Compra> findAllWithToOneRelationships(Pageable pageable);

    @Query("select compra from Compra compra left join fetch compra.usuario left join fetch compra.proveedor")
    List<Compra> findAllWithToOneRelationships();

    @Query("select compra from Compra compra left join fetch compra.usuario left join fetch compra.proveedor where compra.id =:id")
    Optional<Compra> findOneWithToOneRelationships(@Param("id") Long id);
}
