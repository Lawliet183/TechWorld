package com.myapp.web.rest;

import static com.myapp.domain.DetalleCompraAsserts.*;
import static com.myapp.web.rest.TestUtil.createUpdateProxyForBean;
import static com.myapp.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.myapp.IntegrationTest;
import com.myapp.domain.Compra;
import com.myapp.domain.DetalleCompra;
import com.myapp.domain.Producto;
import com.myapp.repository.DetalleCompraRepository;
import com.myapp.service.DetalleCompraService;
import com.myapp.service.dto.DetalleCompraDTO;
import com.myapp.service.mapper.DetalleCompraMapper;
import jakarta.persistence.EntityManager;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.ObjectMapper;

/**
 * Integration tests for the {@link DetalleCompraResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class DetalleCompraResourceIT {

    private static final Integer DEFAULT_CANTIDAD = 1;
    private static final Integer UPDATED_CANTIDAD = 2;

    private static final BigDecimal DEFAULT_PRECIO_COMPRA = new BigDecimal(0);
    private static final BigDecimal UPDATED_PRECIO_COMPRA = new BigDecimal(1);

    private static final String ENTITY_API_URL = "/api/detalle-compras";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private DetalleCompraRepository detalleCompraRepository;

    @Mock
    private DetalleCompraRepository detalleCompraRepositoryMock;

    @Autowired
    private DetalleCompraMapper detalleCompraMapper;

    @Mock
    private DetalleCompraService detalleCompraServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restDetalleCompraMockMvc;

    private DetalleCompra detalleCompra;

    private DetalleCompra insertedDetalleCompra;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static DetalleCompra createEntity(EntityManager em) {
        DetalleCompra detalleCompra = new DetalleCompra().cantidad(DEFAULT_CANTIDAD).precioCompra(DEFAULT_PRECIO_COMPRA);
        // Add required entity
        Compra compra;
        if (TestUtil.findAll(em, Compra.class).isEmpty()) {
            compra = CompraResourceIT.createEntity();
            em.persist(compra);
            em.flush();
        } else {
            compra = TestUtil.findAll(em, Compra.class).getFirst();
        }
        detalleCompra.setCompra(compra);
        // Add required entity
        Producto producto;
        if (TestUtil.findAll(em, Producto.class).isEmpty()) {
            producto = ProductoResourceIT.createEntity(em);
            em.persist(producto);
            em.flush();
        } else {
            producto = TestUtil.findAll(em, Producto.class).getFirst();
        }
        detalleCompra.setProducto(producto);
        return detalleCompra;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static DetalleCompra createUpdatedEntity(EntityManager em) {
        DetalleCompra updatedDetalleCompra = new DetalleCompra().cantidad(UPDATED_CANTIDAD).precioCompra(UPDATED_PRECIO_COMPRA);
        // Add required entity
        Compra compra;
        if (TestUtil.findAll(em, Compra.class).isEmpty()) {
            compra = CompraResourceIT.createUpdatedEntity();
            em.persist(compra);
            em.flush();
        } else {
            compra = TestUtil.findAll(em, Compra.class).getFirst();
        }
        updatedDetalleCompra.setCompra(compra);
        // Add required entity
        Producto producto;
        if (TestUtil.findAll(em, Producto.class).isEmpty()) {
            producto = ProductoResourceIT.createUpdatedEntity(em);
            em.persist(producto);
            em.flush();
        } else {
            producto = TestUtil.findAll(em, Producto.class).getFirst();
        }
        updatedDetalleCompra.setProducto(producto);
        return updatedDetalleCompra;
    }

    @BeforeEach
    void initTest() {
        detalleCompra = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedDetalleCompra != null) {
            detalleCompraRepository.delete(insertedDetalleCompra);
            insertedDetalleCompra = null;
        }
    }

    @Test
    @Transactional
    void createDetalleCompra() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the DetalleCompra
        DetalleCompraDTO detalleCompraDTO = detalleCompraMapper.toDto(detalleCompra);
        var returnedDetalleCompraDTO = om.readValue(
            restDetalleCompraMockMvc
                .perform(
                    post(ENTITY_API_URL)
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(om.writeValueAsBytes(detalleCompraDTO))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            DetalleCompraDTO.class
        );

        // Validate the DetalleCompra in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedDetalleCompra = detalleCompraMapper.toEntity(returnedDetalleCompraDTO);
        assertDetalleCompraUpdatableFieldsEquals(returnedDetalleCompra, getPersistedDetalleCompra(returnedDetalleCompra));

        insertedDetalleCompra = returnedDetalleCompra;
    }

    @Test
    @Transactional
    void createDetalleCompraWithExistingId() throws Exception {
        // Create the DetalleCompra with an existing ID
        detalleCompra.setId(1L);
        DetalleCompraDTO detalleCompraDTO = detalleCompraMapper.toDto(detalleCompra);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restDetalleCompraMockMvc
            .perform(
                post(ENTITY_API_URL).with(csrf()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(detalleCompraDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DetalleCompra in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkCantidadIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        detalleCompra.setCantidad(null);

        // Create the DetalleCompra, which fails.
        DetalleCompraDTO detalleCompraDTO = detalleCompraMapper.toDto(detalleCompra);

        restDetalleCompraMockMvc
            .perform(
                post(ENTITY_API_URL).with(csrf()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(detalleCompraDTO))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPrecioCompraIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        detalleCompra.setPrecioCompra(null);

        // Create the DetalleCompra, which fails.
        DetalleCompraDTO detalleCompraDTO = detalleCompraMapper.toDto(detalleCompra);

        restDetalleCompraMockMvc
            .perform(
                post(ENTITY_API_URL).with(csrf()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(detalleCompraDTO))
            )
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllDetalleCompras() throws Exception {
        // Initialize the database
        insertedDetalleCompra = detalleCompraRepository.saveAndFlush(detalleCompra);

        // Get all the detalleCompraList
        restDetalleCompraMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(detalleCompra.getId().intValue())))
            .andExpect(jsonPath("$.[*].cantidad").value(hasItem(DEFAULT_CANTIDAD)))
            .andExpect(jsonPath("$.[*].precioCompra").value(hasItem(sameNumber(DEFAULT_PRECIO_COMPRA))));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllDetalleComprasWithEagerRelationshipsIsEnabled() throws Exception {
        when(detalleCompraServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restDetalleCompraMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(detalleCompraServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllDetalleComprasWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(detalleCompraServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restDetalleCompraMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(detalleCompraRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getDetalleCompra() throws Exception {
        // Initialize the database
        insertedDetalleCompra = detalleCompraRepository.saveAndFlush(detalleCompra);

        // Get the detalleCompra
        restDetalleCompraMockMvc
            .perform(get(ENTITY_API_URL_ID, detalleCompra.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(detalleCompra.getId().intValue()))
            .andExpect(jsonPath("$.cantidad").value(DEFAULT_CANTIDAD))
            .andExpect(jsonPath("$.precioCompra").value(sameNumber(DEFAULT_PRECIO_COMPRA)));
    }

    @Test
    @Transactional
    void getNonExistingDetalleCompra() throws Exception {
        // Get the detalleCompra
        restDetalleCompraMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingDetalleCompra() throws Exception {
        // Initialize the database
        insertedDetalleCompra = detalleCompraRepository.saveAndFlush(detalleCompra);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the detalleCompra
        DetalleCompra updatedDetalleCompra = detalleCompraRepository.findById(detalleCompra.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedDetalleCompra are not directly saved in db
        em.detach(updatedDetalleCompra);
        updatedDetalleCompra.cantidad(UPDATED_CANTIDAD).precioCompra(UPDATED_PRECIO_COMPRA);
        DetalleCompraDTO detalleCompraDTO = detalleCompraMapper.toDto(updatedDetalleCompra);

        restDetalleCompraMockMvc
            .perform(
                put(ENTITY_API_URL_ID, detalleCompraDTO.getId())
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(detalleCompraDTO))
            )
            .andExpect(status().isOk());

        // Validate the DetalleCompra in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedDetalleCompraToMatchAllProperties(updatedDetalleCompra);
    }

    @Test
    @Transactional
    void putNonExistingDetalleCompra() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        detalleCompra.setId(longCount.incrementAndGet());

        // Create the DetalleCompra
        DetalleCompraDTO detalleCompraDTO = detalleCompraMapper.toDto(detalleCompra);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restDetalleCompraMockMvc
            .perform(
                put(ENTITY_API_URL_ID, detalleCompraDTO.getId())
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(detalleCompraDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DetalleCompra in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchDetalleCompra() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        detalleCompra.setId(longCount.incrementAndGet());

        // Create the DetalleCompra
        DetalleCompraDTO detalleCompraDTO = detalleCompraMapper.toDto(detalleCompra);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDetalleCompraMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .with(csrf())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(detalleCompraDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DetalleCompra in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamDetalleCompra() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        detalleCompra.setId(longCount.incrementAndGet());

        // Create the DetalleCompra
        DetalleCompraDTO detalleCompraDTO = detalleCompraMapper.toDto(detalleCompra);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDetalleCompraMockMvc
            .perform(
                put(ENTITY_API_URL).with(csrf()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(detalleCompraDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the DetalleCompra in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateDetalleCompraWithPatch() throws Exception {
        // Initialize the database
        insertedDetalleCompra = detalleCompraRepository.saveAndFlush(detalleCompra);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the detalleCompra using partial update
        DetalleCompra partialUpdatedDetalleCompra = new DetalleCompra();
        partialUpdatedDetalleCompra.setId(detalleCompra.getId());

        partialUpdatedDetalleCompra.cantidad(UPDATED_CANTIDAD).precioCompra(UPDATED_PRECIO_COMPRA);

        restDetalleCompraMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedDetalleCompra.getId())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedDetalleCompra))
            )
            .andExpect(status().isOk());

        // Validate the DetalleCompra in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertDetalleCompraUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedDetalleCompra, detalleCompra),
            getPersistedDetalleCompra(detalleCompra)
        );
    }

    @Test
    @Transactional
    void fullUpdateDetalleCompraWithPatch() throws Exception {
        // Initialize the database
        insertedDetalleCompra = detalleCompraRepository.saveAndFlush(detalleCompra);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the detalleCompra using partial update
        DetalleCompra partialUpdatedDetalleCompra = new DetalleCompra();
        partialUpdatedDetalleCompra.setId(detalleCompra.getId());

        partialUpdatedDetalleCompra.cantidad(UPDATED_CANTIDAD).precioCompra(UPDATED_PRECIO_COMPRA);

        restDetalleCompraMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedDetalleCompra.getId())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedDetalleCompra))
            )
            .andExpect(status().isOk());

        // Validate the DetalleCompra in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertDetalleCompraUpdatableFieldsEquals(partialUpdatedDetalleCompra, getPersistedDetalleCompra(partialUpdatedDetalleCompra));
    }

    @Test
    @Transactional
    void patchNonExistingDetalleCompra() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        detalleCompra.setId(longCount.incrementAndGet());

        // Create the DetalleCompra
        DetalleCompraDTO detalleCompraDTO = detalleCompraMapper.toDto(detalleCompra);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restDetalleCompraMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, detalleCompraDTO.getId())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(detalleCompraDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DetalleCompra in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchDetalleCompra() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        detalleCompra.setId(longCount.incrementAndGet());

        // Create the DetalleCompra
        DetalleCompraDTO detalleCompraDTO = detalleCompraMapper.toDto(detalleCompra);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDetalleCompraMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(detalleCompraDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DetalleCompra in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamDetalleCompra() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        detalleCompra.setId(longCount.incrementAndGet());

        // Create the DetalleCompra
        DetalleCompraDTO detalleCompraDTO = detalleCompraMapper.toDto(detalleCompra);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDetalleCompraMockMvc
            .perform(
                patch(ENTITY_API_URL)
                    .with(csrf())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(detalleCompraDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the DetalleCompra in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteDetalleCompra() throws Exception {
        // Initialize the database
        insertedDetalleCompra = detalleCompraRepository.saveAndFlush(detalleCompra);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the detalleCompra
        restDetalleCompraMockMvc
            .perform(delete(ENTITY_API_URL_ID, detalleCompra.getId()).with(csrf()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return detalleCompraRepository.count();
    }

    protected void assertIncrementedRepositoryCount(long countBefore) {
        assertThat(countBefore + 1).isEqualTo(getRepositoryCount());
    }

    protected void assertDecrementedRepositoryCount(long countBefore) {
        assertThat(countBefore - 1).isEqualTo(getRepositoryCount());
    }

    protected void assertSameRepositoryCount(long countBefore) {
        assertThat(countBefore).isEqualTo(getRepositoryCount());
    }

    protected DetalleCompra getPersistedDetalleCompra(DetalleCompra detalleCompra) {
        return detalleCompraRepository.findById(detalleCompra.getId()).orElseThrow();
    }

    protected void assertPersistedDetalleCompraToMatchAllProperties(DetalleCompra expectedDetalleCompra) {
        assertDetalleCompraAllPropertiesEquals(expectedDetalleCompra, getPersistedDetalleCompra(expectedDetalleCompra));
    }

    protected void assertPersistedDetalleCompraToMatchUpdatableProperties(DetalleCompra expectedDetalleCompra) {
        assertDetalleCompraAllUpdatablePropertiesEquals(expectedDetalleCompra, getPersistedDetalleCompra(expectedDetalleCompra));
    }
}
