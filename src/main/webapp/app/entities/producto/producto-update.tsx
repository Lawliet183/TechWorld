import React, { useState, useEffect, useMemo } from 'react';
import { Button, Col, FormText, Row } from 'react-bootstrap';
import { Translate, ValidatedField, ValidatedForm, isNumber, translate } from 'react-jhipster';
import { Link, useNavigate, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';
import { getEntities as getProveedors } from 'app/entities/proveedor/proveedor.reducer';

import { createEntity, getEntity, reset, updateEntity } from './producto.reducer';

export const ProductoUpdate = () => {
  const [precioCompra, setPrecioCompra] = useState<number>(0);
  const [porcentajeGanancia, setPorcentajeGanancia] = useState<number>(0);

  const dispatch = useAppDispatch();

  const navigate = useNavigate();

  const { id } = useParams<'id'>();
  const isNew = id === undefined;

  const proveedors = useAppSelector(state => state.proveedor.entities);
  const productoEntity = useAppSelector(state => state.producto.entity);
  const loading = useAppSelector(state => state.producto.loading);
  const updating = useAppSelector(state => state.producto.updating);
  const updateSuccess = useAppSelector(state => state.producto.updateSuccess);

  const handleClose = () => {
    navigate(`/producto${location.search}`);
  };

  useEffect(() => {
    if (!isNew && productoEntity) {
      setPrecioCompra(Number(productoEntity.precioCompra ?? 0));
      setPorcentajeGanancia(Number(productoEntity.porcentajeGanancia ?? 0));
    }
  }, [isNew, productoEntity]);

  useEffect(() => {
    if (isNew) {
      dispatch(reset());
    } else {
      dispatch(getEntity(id));
    }

    dispatch(getProveedors({}));
  }, []);

  useEffect(() => {
    if (updateSuccess) {
      handleClose();
    }
  }, [updateSuccess]);

  const saveEntity = values => {
    if (values.id !== undefined && typeof values.id !== 'number') {
      values.id = Number(values.id);
    }
    if (values.precioCompra !== undefined && typeof values.precioCompra !== 'number') {
      values.precioCompra = Number(values.precioCompra);
    }
    if (values.porcentajeGanancia !== undefined && typeof values.porcentajeGanancia !== 'number') {
      values.porcentajeGanancia = Number(values.porcentajeGanancia);
    }
    if (values.precioVenta !== undefined && typeof values.precioVenta !== 'number') {
      values.precioVenta = Number(values.precioVenta);
    }
    if (values.stock !== undefined && typeof values.stock !== 'number') {
      values.stock = Number(values.stock);
    }
    if (values.stockMinimo !== undefined && typeof values.stockMinimo !== 'number') {
      values.stockMinimo = Number(values.stockMinimo);
    }

    const entity = {
      ...productoEntity,
      ...values,
      precioVenta: calculatedPrecioVenta,
      proveedor: proveedors.find(it => it.id.toString() === values.proveedor?.toString()),
    };

    if (isNew) {
      dispatch(createEntity(entity));
    } else {
      dispatch(updateEntity(entity));
    }
  };

  const defaultValues = useMemo(
    () =>
      isNew
        ? {}
        : {
            ...productoEntity,
            proveedor: productoEntity?.proveedor?.id,
          },
    [isNew, productoEntity],
  );

  const calculatedPrecioVenta = Number((precioCompra * (1 + porcentajeGanancia / 100)).toFixed(2));

  return (
    <div>
      <Row className="justify-content-center">
        <Col md="8">
          <h2 id="techWorldApp.producto.home.createOrEditLabel" data-cy="ProductoCreateUpdateHeading">
            <Translate contentKey="techWorldApp.producto.home.createOrEditLabel">Create or edit a Producto</Translate>
          </h2>
        </Col>
      </Row>
      <Row className="justify-content-center">
        <Col md="8">
          {loading ? (
            <p>Loading...</p>
          ) : (
            <ValidatedForm mode="all" defaultValues={defaultValues} onSubmit={saveEntity}>
              {!isNew && (
                <ValidatedField
                  name="id"
                  required
                  readOnly
                  id="producto-id"
                  label={translate('global.field.id')}
                  validate={{ required: true }}
                />
              )}
              <ValidatedField
                label={translate('techWorldApp.producto.nombre')}
                id="producto-nombre"
                name="nombre"
                data-cy="nombre"
                type="text"
                validate={{
                  required: { value: true, message: translate('entity.validation.required') },
                  maxLength: { value: 100, message: translate('entity.validation.maxlength', { max: 100 }) },
                }}
              />
              <ValidatedField
                label={translate('techWorldApp.producto.descripcion')}
                id="producto-descripcion"
                name="descripcion"
                data-cy="descripcion"
                type="text"
              />
              <ValidatedField
                label={translate('techWorldApp.producto.precioCompra')}
                id="producto-precioCompra"
                name="precioCompra"
                data-cy="precioCompra"
                type="text"
                onInput={(e: React.FormEvent<HTMLInputElement>) => setPrecioCompra(parseFloat(e.currentTarget.value) || 0)}
                validate={{
                  required: { value: true, message: translate('entity.validation.required') },
                  min: { value: 0, message: translate('entity.validation.min', { min: 0 }) },
                  validate: v => isNumber(v) || translate('entity.validation.number'),
                }}
              />
              <ValidatedField
                label={translate('techWorldApp.producto.porcentajeGanancia')}
                id="producto-porcentajeGanancia"
                name="porcentajeGanancia"
                data-cy="porcentajeGanancia"
                type="text"
                onInput={(e: React.FormEvent<HTMLInputElement>) => setPorcentajeGanancia(parseFloat(e.currentTarget.value) || 0)}
                validate={{
                  required: { value: true, message: translate('entity.validation.required') },
                  min: { value: 0, message: translate('entity.validation.min', { min: 0 }) },
                  validate: v => isNumber(v) || translate('entity.validation.number'),
                }}
              />
              <ValidatedField
                label={translate('techWorldApp.producto.precioVenta')}
                id="producto-precioVenta"
                name="precioVenta"
                data-cy="precioVenta"
                type="text"
                value={calculatedPrecioVenta}
                readOnly
                validate={{
                  required: { value: true, message: translate('entity.validation.required') },
                  min: { value: 0, message: translate('entity.validation.min', { min: 0 }) },
                  validate: v => isNumber(v) || translate('entity.validation.number'),
                }}
              />
              <ValidatedField
                label={translate('techWorldApp.producto.stock')}
                id="producto-stock"
                name="stock"
                data-cy="stock"
                type="text"
                validate={{
                  required: { value: true, message: translate('entity.validation.required') },
                  min: { value: 0, message: translate('entity.validation.min', { min: 0 }) },
                  validate: v => isNumber(v) || translate('entity.validation.number'),
                }}
              />
              <ValidatedField
                label={translate('techWorldApp.producto.stockMinimo')}
                id="producto-stockMinimo"
                name="stockMinimo"
                data-cy="stockMinimo"
                type="text"
                validate={{
                  required: { value: true, message: translate('entity.validation.required') },
                  min: { value: 0, message: translate('entity.validation.min', { min: 0 }) },
                  validate: v => isNumber(v) || translate('entity.validation.number'),
                }}
              />
              <ValidatedField
                id="producto-proveedor"
                name="proveedor"
                data-cy="proveedor"
                label={translate('techWorldApp.producto.proveedor')}
                type="select"
                required
              >
                <option value="" key="0" />
                {proveedors
                  ? proveedors.map(otherEntity => (
                      <option value={otherEntity.id} key={otherEntity.id}>
                        {otherEntity.nombre}
                      </option>
                    ))
                  : null}
              </ValidatedField>
              <FormText>
                <Translate contentKey="entity.validation.required">This field is required.</Translate>
              </FormText>
              <Button as={Link as any} id="cancel-save" data-cy="entityCreateCancelButton" to="/producto" replace variant="info">
                <FontAwesomeIcon icon="arrow-left" />
                &nbsp;
                <span className="d-none d-md-inline">
                  <Translate contentKey="entity.action.back">Back</Translate>
                </span>
              </Button>
              &nbsp;
              <Button variant="primary" id="save-entity" data-cy="entityCreateSaveButton" type="submit" disabled={updating}>
                <FontAwesomeIcon icon="save" />
                &nbsp;
                <Translate contentKey="entity.action.save">Save</Translate>
              </Button>
            </ValidatedForm>
          )}
        </Col>
      </Row>
    </div>
  );
};

export default ProductoUpdate;
