package com.myapp.repository;

import com.myapp.domain.DetalleVenta;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the DetalleVenta entity.
 */
@Repository
public interface DetalleVentaRepository extends JpaRepository<DetalleVenta, Long> {
    default Optional<DetalleVenta> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<DetalleVenta> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<DetalleVenta> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select detalleVenta from DetalleVenta detalleVenta left join fetch detalleVenta.producto",
        countQuery = "select count(detalleVenta) from DetalleVenta detalleVenta"
    )
    Page<DetalleVenta> findAllWithToOneRelationships(Pageable pageable);

    @Query("select detalleVenta from DetalleVenta detalleVenta left join fetch detalleVenta.producto")
    List<DetalleVenta> findAllWithToOneRelationships();

    @Query("select detalleVenta from DetalleVenta detalleVenta left join fetch detalleVenta.producto where detalleVenta.id =:id")
    Optional<DetalleVenta> findOneWithToOneRelationships(@Param("id") Long id);
}
