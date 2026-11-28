package com.myapp.service;

import com.myapp.domain.DetalleCompra;
import com.myapp.repository.DetalleCompraRepository;
import com.myapp.service.dto.DetalleCompraDTO;
import com.myapp.service.mapper.DetalleCompraMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.myapp.domain.DetalleCompra}.
 */
@Service
@Transactional
public class DetalleCompraService {

    private static final Logger LOG = LoggerFactory.getLogger(DetalleCompraService.class);

    private final DetalleCompraRepository detalleCompraRepository;

    private final DetalleCompraMapper detalleCompraMapper;

    public DetalleCompraService(DetalleCompraRepository detalleCompraRepository, DetalleCompraMapper detalleCompraMapper) {
        this.detalleCompraRepository = detalleCompraRepository;
        this.detalleCompraMapper = detalleCompraMapper;
    }

    /**
     * Save a detalleCompra.
     *
     * @param detalleCompraDTO the entity to save.
     * @return the persisted entity.
     */
    public DetalleCompraDTO save(DetalleCompraDTO detalleCompraDTO) {
        LOG.debug("Request to save DetalleCompra : {}", detalleCompraDTO);
        DetalleCompra detalleCompra = detalleCompraMapper.toEntity(detalleCompraDTO);
        detalleCompra = detalleCompraRepository.save(detalleCompra);
        return detalleCompraMapper.toDto(detalleCompra);
    }

    /**
     * Update a detalleCompra.
     *
     * @param detalleCompraDTO the entity to save.
     * @return the persisted entity.
     */
    public DetalleCompraDTO update(DetalleCompraDTO detalleCompraDTO) {
        LOG.debug("Request to update DetalleCompra : {}", detalleCompraDTO);
        DetalleCompra detalleCompra = detalleCompraMapper.toEntity(detalleCompraDTO);
        detalleCompra = detalleCompraRepository.save(detalleCompra);
        return detalleCompraMapper.toDto(detalleCompra);
    }

    /**
     * Partially update a detalleCompra.
     *
     * @param detalleCompraDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<DetalleCompraDTO> partialUpdate(DetalleCompraDTO detalleCompraDTO) {
        LOG.debug("Request to partially update DetalleCompra : {}", detalleCompraDTO);

        return detalleCompraRepository
            .findById(detalleCompraDTO.getId())
            .map(existingDetalleCompra -> {
                detalleCompraMapper.partialUpdate(existingDetalleCompra, detalleCompraDTO);

                return existingDetalleCompra;
            })
            .map(detalleCompraRepository::save)
            .map(detalleCompraMapper::toDto);
    }

    /**
     * Get all the detalleCompras.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<DetalleCompraDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all DetalleCompras");
        return detalleCompraRepository.findAll(pageable).map(detalleCompraMapper::toDto);
    }

    /**
     * Get all the detalleCompras with eager load of many-to-many relationships.
     *
     * @return the list of entities.
     */
    public Page<DetalleCompraDTO> findAllWithEagerRelationships(Pageable pageable) {
        return detalleCompraRepository.findAllWithEagerRelationships(pageable).map(detalleCompraMapper::toDto);
    }

    /**
     * Get one detalleCompra by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<DetalleCompraDTO> findOne(Long id) {
        LOG.debug("Request to get DetalleCompra : {}", id);
        return detalleCompraRepository.findOneWithEagerRelationships(id).map(detalleCompraMapper::toDto);
    }

    /**
     * Delete the detalleCompra by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete DetalleCompra : {}", id);
        detalleCompraRepository.deleteById(id);
    }
}
