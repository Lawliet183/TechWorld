import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { TextFormat, Translate } from 'react-jhipster';
import { Link, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { APP_DATE_FORMAT } from 'app/config/constants';
import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './proveedor.reducer';

export const ProveedorDetail = () => {
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id!));
  }, []);

  const proveedorEntity = useAppSelector(state => state.proveedor.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="proveedorDetailsHeading">
          <Translate contentKey="techWorldApp.proveedor.detail.title">Proveedor</Translate>
        </h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">
              <Translate contentKey="global.field.id">ID</Translate>
            </span>
          </dt>
          <dd>{proveedorEntity.id}</dd>
          <dt>
            <span id="nombre">
              <Translate contentKey="techWorldApp.proveedor.nombre">Nombre</Translate>
            </span>
          </dt>
          <dd>{proveedorEntity.nombre}</dd>
          <dt>
            <span id="direccion">
              <Translate contentKey="techWorldApp.proveedor.direccion">Direccion</Translate>
            </span>
          </dt>
          <dd>{proveedorEntity.direccion}</dd>
          <dt>
            <span id="telefono">
              <Translate contentKey="techWorldApp.proveedor.telefono">Telefono</Translate>
            </span>
          </dt>
          <dd>{proveedorEntity.telefono}</dd>
          <dt>
            <span id="email">
              <Translate contentKey="techWorldApp.proveedor.email">Email</Translate>
            </span>
          </dt>
          <dd>{proveedorEntity.email}</dd>
          <dt>
            <span id="fechaRegistro">
              <Translate contentKey="techWorldApp.proveedor.fechaRegistro">Fecha Registro</Translate>
            </span>
          </dt>
          <dd>
            {proveedorEntity.fechaRegistro ? (
              <TextFormat value={proveedorEntity.fechaRegistro} type="date" format={APP_DATE_FORMAT} />
            ) : null}
          </dd>
        </dl>
        <Button as={Link as any} to="/proveedor" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" />{' '}
          <span className="d-none d-md-inline">
            <Translate contentKey="entity.action.back">Back</Translate>
          </span>
        </Button>
        &nbsp;
        <Button as={Link as any} to={`/proveedor/${proveedorEntity.id}/edit`} replace variant="primary">
          <FontAwesomeIcon icon="pencil-alt" />{' '}
          <span className="d-none d-md-inline">
            <Translate contentKey="entity.action.edit">Edit</Translate>
          </span>
        </Button>
      </Col>
    </Row>
  );
};

export default ProveedorDetail;
