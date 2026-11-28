import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { Translate } from 'react-jhipster';
import { Link, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './producto.reducer';

export const ProductoDetail = () => {
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id!));
  }, []);

  const productoEntity = useAppSelector(state => state.producto.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="productoDetailsHeading">
          <Translate contentKey="techWorldApp.producto.detail.title">Producto</Translate>
        </h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">
              <Translate contentKey="global.field.id">ID</Translate>
            </span>
          </dt>
          <dd>{productoEntity.id}</dd>
          <dt>
            <span id="nombre">
              <Translate contentKey="techWorldApp.producto.nombre">Nombre</Translate>
            </span>
          </dt>
          <dd>{productoEntity.nombre}</dd>
          <dt>
            <span id="descripcion">
              <Translate contentKey="techWorldApp.producto.descripcion">Descripcion</Translate>
            </span>
          </dt>
          <dd>{productoEntity.descripcion}</dd>
          <dt>
            <span id="precioCompra">
              <Translate contentKey="techWorldApp.producto.precioCompra">Precio Compra</Translate>
            </span>
          </dt>
          <dd>{productoEntity.precioCompra}</dd>
          <dt>
            <span id="porcentajeGanancia">
              <Translate contentKey="techWorldApp.producto.porcentajeGanancia">Porcentaje Ganancia</Translate>
            </span>
          </dt>
          <dd>{productoEntity.porcentajeGanancia}</dd>
          <dt>
            <span id="precioVenta">
              <Translate contentKey="techWorldApp.producto.precioVenta">Precio Venta</Translate>
            </span>
          </dt>
          <dd>{productoEntity.precioVenta}</dd>
          <dt>
            <span id="stock">
              <Translate contentKey="techWorldApp.producto.stock">Stock</Translate>
            </span>
          </dt>
          <dd>{productoEntity.stock}</dd>
          <dt>
            <span id="stockMinimo">
              <Translate contentKey="techWorldApp.producto.stockMinimo">Stock Minimo</Translate>
            </span>
          </dt>
          <dd>{productoEntity.stockMinimo}</dd>
          <dt>
            <Translate contentKey="techWorldApp.producto.proveedor">Proveedor</Translate>
          </dt>
          <dd>{productoEntity.proveedor ? productoEntity.proveedor.nombre : ''}</dd>
        </dl>
        <Button as={Link as any} to="/producto" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" />{' '}
          <span className="d-none d-md-inline">
            <Translate contentKey="entity.action.back">Back</Translate>
          </span>
        </Button>
        &nbsp;
        <Button as={Link as any} to={`/producto/${productoEntity.id}/edit`} replace variant="primary">
          <FontAwesomeIcon icon="pencil-alt" />{' '}
          <span className="d-none d-md-inline">
            <Translate contentKey="entity.action.edit">Edit</Translate>
          </span>
        </Button>
      </Col>
    </Row>
  );
};

export default ProductoDetail;
