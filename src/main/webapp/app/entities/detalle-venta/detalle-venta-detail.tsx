import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { Translate } from 'react-jhipster';
import { Link, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './detalle-venta.reducer';

export const DetalleVentaDetail = () => {
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id!));
  }, []);

  const detalleVentaEntity = useAppSelector(state => state.detalleVenta.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="detalleVentaDetailsHeading">
          <Translate contentKey="techWorldApp.detalleVenta.detail.title">DetalleVenta</Translate>
        </h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">
              <Translate contentKey="global.field.id">ID</Translate>
            </span>
          </dt>
          <dd>{detalleVentaEntity.id}</dd>
          <dt>
            <span id="cantidad">
              <Translate contentKey="techWorldApp.detalleVenta.cantidad">Cantidad</Translate>
            </span>
          </dt>
          <dd>{detalleVentaEntity.cantidad}</dd>
          <dt>
            <span id="precioUnitario">
              <Translate contentKey="techWorldApp.detalleVenta.precioUnitario">Precio Unitario</Translate>
            </span>
          </dt>
          <dd>{detalleVentaEntity.precioUnitario}</dd>
          <dt>
            <Translate contentKey="techWorldApp.detalleVenta.producto">Producto</Translate>
          </dt>
          <dd>{detalleVentaEntity.producto ? detalleVentaEntity.producto.nombre : ''}</dd>
          <dt>
            <Translate contentKey="techWorldApp.detalleVenta.venta">Venta</Translate>
          </dt>
          <dd>{detalleVentaEntity.venta ? detalleVentaEntity.venta.id : ''}</dd>
        </dl>
        <Button as={Link as any} to="/detalle-venta" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" />{' '}
          <span className="d-none d-md-inline">
            <Translate contentKey="entity.action.back">Back</Translate>
          </span>
        </Button>
        &nbsp;
        <Button as={Link as any} to={`/detalle-venta/${detalleVentaEntity.id}/edit`} replace variant="primary">
          <FontAwesomeIcon icon="pencil-alt" />{' '}
          <span className="d-none d-md-inline">
            <Translate contentKey="entity.action.edit">Edit</Translate>
          </span>
        </Button>
      </Col>
    </Row>
  );
};

export default DetalleVentaDetail;
