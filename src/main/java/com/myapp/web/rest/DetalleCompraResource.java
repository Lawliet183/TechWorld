package com.myapp.web.rest;

import com.myapp.repository.DetalleCompraRepository;
import com.myapp.service.DetalleCompraService;
import com.myapp.service.dto.DetalleCompraDTO;
import com.myapp.web.rest.errors.BadRequestAlertException;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link com.myapp.domain.DetalleCompra}.
 */
@RestController
@RequestMapping("/api/detalle-compras")
public class DetalleCompraResource {

    private static final Logger LOG = LoggerFactory.getLogger(DetalleCompraResource.class);

    private static final String ENTITY_NAME = "detalleCompra";

    @Value("${jhipster.clientApp.name:techWorld}")
    private String applicationName;

    private final DetalleCompraService detalleCompraService;

    private final DetalleCompraRepository detalleCompraRepository;

    public DetalleCompraResource(DetalleCompraService detalleCompraService, DetalleCompraRepository detalleCompraRepository) {
        this.detalleCompraService = detalleCompraService;
        this.detalleCompraRepository = detalleCompraRepository;
    }

    /**
     * {@code POST  /detalle-compras} : Create a new detalleCompra.
     *
     * @param detalleCompraDTO the detalleCompraDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new detalleCompraDTO, or with status {@code 400 (Bad Request)} if the detalleCompra already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<DetalleCompraDTO> createDetalleCompra(@Valid @RequestBody DetalleCompraDTO detalleCompraDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save DetalleCompra : {}", detalleCompraDTO);
        if (detalleCompraDTO.getId() != null) {
            throw new BadRequestAlertException("A new detalleCompra cannot already have an ID", ENTITY_NAME, "idexists");
        }
        detalleCompraDTO = detalleCompraService.save(detalleCompraDTO);
        return ResponseEntity.created(new URI("/api/detalle-compras/" + detalleCompraDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, detalleCompraDTO.getId().toString()))
            .body(detalleCompraDTO);
    }

    /**
     * {@code PUT  /detalle-compras/:id} : Updates an existing detalleCompra.
     *
     * @param id the id of the detalleCompraDTO to save.
     * @param detalleCompraDTO the detalleCompraDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated detalleCompraDTO,
     * or with status {@code 400 (Bad Request)} if the detalleCompraDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the detalleCompraDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<DetalleCompraDTO> updateDetalleCompra(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody DetalleCompraDTO detalleCompraDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update DetalleCompra : {}, {}", id, detalleCompraDTO);
        if (detalleCompraDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, detalleCompraDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!detalleCompraRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        detalleCompraDTO = detalleCompraService.update(detalleCompraDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, detalleCompraDTO.getId().toString()))
            .body(detalleCompraDTO);
    }

    /**
     * {@code PATCH  /detalle-compras/:id} : Partial updates given fields of an existing detalleCompra, field will ignore if it is null
     *
     * @param id the id of the detalleCompraDTO to save.
     * @param detalleCompraDTO the detalleCompraDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated detalleCompraDTO,
     * or with status {@code 400 (Bad Request)} if the detalleCompraDTO is not valid,
     * or with status {@code 404 (Not Found)} if the detalleCompraDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the detalleCompraDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<DetalleCompraDTO> partialUpdateDetalleCompra(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody DetalleCompraDTO detalleCompraDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update DetalleCompra : {}, {}", id, detalleCompraDTO);
        if (detalleCompraDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, detalleCompraDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!detalleCompraRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<DetalleCompraDTO> result = detalleCompraService.partialUpdate(detalleCompraDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, detalleCompraDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /detalle-compras} : get all the Detalle Compras.
     *
     * @param pageable the pagination information.
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Detalle Compras in body.
     */
    @GetMapping("")
    public ResponseEntity<List<DetalleCompraDTO>> getAllDetalleCompras(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable,
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        LOG.debug("REST request to get a page of DetalleCompras");
        Page<DetalleCompraDTO> page;
        if (eagerload) {
            page = detalleCompraService.findAllWithEagerRelationships(pageable);
        } else {
            page = detalleCompraService.findAll(pageable);
        }
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /detalle-compras/:id} : get the "id" detalleCompra.
     *
     * @param id the id of the detalleCompraDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the detalleCompraDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<DetalleCompraDTO> getDetalleCompra(@PathVariable("id") Long id) {
        LOG.debug("REST request to get DetalleCompra : {}", id);
        Optional<DetalleCompraDTO> detalleCompraDTO = detalleCompraService.findOne(id);
        return ResponseUtil.wrapOrNotFound(detalleCompraDTO);
    }

    /**
     * {@code DELETE  /detalle-compras/:id} : delete the "id" detalleCompra.
     *
     * @param id the id of the detalleCompraDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDetalleCompra(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete DetalleCompra : {}", id);
        detalleCompraService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
