import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { TextFormat, Translate } from 'react-jhipster';
import { Link, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { APP_LOCAL_DATE_FORMAT } from 'app/config/constants';
import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './compra.reducer';

export const CompraDetail = () => {
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id!));
  }, []);

  const compraEntity = useAppSelector(state => state.compra.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="compraDetailsHeading">
          <Translate contentKey="techWorldApp.compra.detail.title">Compra</Translate>
        </h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">
              <Translate contentKey="global.field.id">ID</Translate>
            </span>
          </dt>
          <dd>{compraEntity.id}</dd>
          <dt>
            <span id="fechaCompra">
              <Translate contentKey="techWorldApp.compra.fechaCompra">Fecha Compra</Translate>
            </span>
          </dt>
          <dd>
            {compraEntity.fechaCompra ? <TextFormat value={compraEntity.fechaCompra} type="date" format={APP_LOCAL_DATE_FORMAT} /> : null}
          </dd>
          <dt>
            <span id="total">
              <Translate contentKey="techWorldApp.compra.total">Total</Translate>
            </span>
          </dt>
          <dd>{compraEntity.total}</dd>
          <dt>
            <Translate contentKey="techWorldApp.compra.usuario">Usuario</Translate>
          </dt>
          <dd>{compraEntity.usuario ? compraEntity.usuario.login : ''}</dd>
          <dt>
            <Translate contentKey="techWorldApp.compra.proveedor">Proveedor</Translate>
          </dt>
          <dd>{compraEntity.proveedor ? compraEntity.proveedor.nombre : ''}</dd>
        </dl>
        <Button as={Link as any} to="/compra" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" />{' '}
          <span className="d-none d-md-inline">
            <Translate contentKey="entity.action.back">Back</Translate>
          </span>
        </Button>
        &nbsp;
        <Button as={Link as any} to={`/compra/${compraEntity.id}/edit`} replace variant="primary">
          <FontAwesomeIcon icon="pencil-alt" />{' '}
          <span className="d-none d-md-inline">
            <Translate contentKey="entity.action.edit">Edit</Translate>
          </span>
        </Button>
      </Col>
    </Row>
  );
};

export default CompraDetail;
