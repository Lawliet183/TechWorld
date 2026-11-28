import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { Translate } from 'react-jhipster';
import { Link, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './detalle-compra.reducer';

export const DetalleCompraDetail = () => {
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id!));
  }, []);

  const detalleCompraEntity = useAppSelector(state => state.detalleCompra.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="detalleCompraDetailsHeading">
          <Translate contentKey="techWorldApp.detalleCompra.detail.title">DetalleCompra</Translate>
        </h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">
              <Translate contentKey="global.field.id">ID</Translate>
            </span>
          </dt>
          <dd>{detalleCompraEntity.id}</dd>
          <dt>
            <span id="cantidad">
              <Translate contentKey="techWorldApp.detalleCompra.cantidad">Cantidad</Translate>
            </span>
          </dt>
          <dd>{detalleCompraEntity.cantidad}</dd>
          <dt>
            <span id="precioCompra">
              <Translate contentKey="techWorldApp.detalleCompra.precioCompra">Precio Compra</Translate>
            </span>
          </dt>
          <dd>{detalleCompraEntity.precioCompra}</dd>
          <dt>
            <Translate contentKey="techWorldApp.detalleCompra.compra">Compra</Translate>
          </dt>
          <dd>{detalleCompraEntity.compra ? detalleCompraEntity.compra.id : ''}</dd>
          <dt>
            <Translate contentKey="techWorldApp.detalleCompra.producto">Producto</Translate>
          </dt>
          <dd>{detalleCompraEntity.producto ? detalleCompraEntity.producto.nombre : ''}</dd>
        </dl>
        <Button as={Link as any} to="/detalle-compra" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" />{' '}
          <span className="d-none d-md-inline">
            <Translate contentKey="entity.action.back">Back</Translate>
          </span>
        </Button>
        &nbsp;
        <Button as={Link as any} to={`/detalle-compra/${detalleCompraEntity.id}/edit`} replace variant="primary">
          <FontAwesomeIcon icon="pencil-alt" />{' '}
          <span className="d-none d-md-inline">
            <Translate contentKey="entity.action.edit">Edit</Translate>
          </span>
        </Button>
      </Col>
    </Row>
  );
};

export default DetalleCompraDetail;
