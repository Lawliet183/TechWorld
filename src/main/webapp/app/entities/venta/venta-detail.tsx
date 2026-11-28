import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { TextFormat, Translate } from 'react-jhipster';
import { Link, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { APP_LOCAL_DATE_FORMAT } from 'app/config/constants';
import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './venta.reducer';

export const VentaDetail = () => {
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id!));
  }, []);

  const ventaEntity = useAppSelector(state => state.venta.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="ventaDetailsHeading">
          <Translate contentKey="techWorldApp.venta.detail.title">Venta</Translate>
        </h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">
              <Translate contentKey="global.field.id">ID</Translate>
            </span>
          </dt>
          <dd>{ventaEntity.id}</dd>
          <dt>
            <span id="fechaVenta">
              <Translate contentKey="techWorldApp.venta.fechaVenta">Fecha Venta</Translate>
            </span>
          </dt>
          <dd>
            {ventaEntity.fechaVenta ? <TextFormat value={ventaEntity.fechaVenta} type="date" format={APP_LOCAL_DATE_FORMAT} /> : null}
          </dd>
          <dt>
            <span id="total">
              <Translate contentKey="techWorldApp.venta.total">Total</Translate>
            </span>
          </dt>
          <dd>{ventaEntity.total}</dd>
          <dt>
            <Translate contentKey="techWorldApp.venta.usuario">Usuario</Translate>
          </dt>
          <dd>{ventaEntity.usuario ? ventaEntity.usuario.login : ''}</dd>
          <dt>
            <Translate contentKey="techWorldApp.venta.cliente">Cliente</Translate>
          </dt>
          <dd>{ventaEntity.cliente ? ventaEntity.cliente.nombre : ''}</dd>
        </dl>
        <Button as={Link as any} to="/venta" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" />{' '}
          <span className="d-none d-md-inline">
            <Translate contentKey="entity.action.back">Back</Translate>
          </span>
        </Button>
        &nbsp;
        <Button as={Link as any} to={`/venta/${ventaEntity.id}/edit`} replace variant="primary">
          <FontAwesomeIcon icon="pencil-alt" />{' '}
          <span className="d-none d-md-inline">
            <Translate contentKey="entity.action.edit">Edit</Translate>
          </span>
        </Button>
      </Col>
    </Row>
  );
};

export default VentaDetail;
