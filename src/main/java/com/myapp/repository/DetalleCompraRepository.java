package com.myapp.repository;

import com.myapp.domain.DetalleCompra;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the DetalleCompra entity.
 */
@Repository
public interface DetalleCompraRepository extends JpaRepository<DetalleCompra, Long> {
    default Optional<DetalleCompra> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<DetalleCompra> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<DetalleCompra> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select detalleCompra from DetalleCompra detalleCompra left join fetch detalleCompra.producto",
        countQuery = "select count(detalleCompra) from DetalleCompra detalleCompra"
    )
    Page<DetalleCompra> findAllWithToOneRelationships(Pageable pageable);

    @Query("select detalleCompra from DetalleCompra detalleCompra left join fetch detalleCompra.producto")
    List<DetalleCompra> findAllWithToOneRelationships();

    @Query("select detalleCompra from DetalleCompra detalleCompra left join fetch detalleCompra.producto where detalleCompra.id =:id")
    Optional<DetalleCompra> findOneWithToOneRelationships(@Param("id") Long id);
}
