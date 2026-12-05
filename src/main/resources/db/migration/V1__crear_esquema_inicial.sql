CREATE TABLE clientes (
 id BIGSERIAL PRIMARY KEY, nombre VARCHAR(180) NOT NULL, rfc VARCHAR(20), correo VARCHAR(160), telefono VARCHAR(40), direccion VARCHAR(300), activo BOOLEAN DEFAULT TRUE
);
CREATE TABLE proveedores (
 id BIGSERIAL PRIMARY KEY, razon_social VARCHAR(180) NOT NULL, rfc VARCHAR(20), contacto VARCHAR(160), correo VARCHAR(160), telefono VARCHAR(40), direccion VARCHAR(300), activo BOOLEAN DEFAULT TRUE
);
CREATE TABLE sucursales (
 id BIGSERIAL PRIMARY KEY, cliente_id BIGINT NOT NULL REFERENCES clientes(id), nombre VARCHAR(160) NOT NULL, direccion VARCHAR(300), contacto VARCHAR(160), telefono VARCHAR(40), activo BOOLEAN DEFAULT TRUE
);
CREATE TABLE areas (
 id BIGSERIAL PRIMARY KEY, sucursal_id BIGINT NOT NULL REFERENCES sucursales(id), nombre VARCHAR(160) NOT NULL, descripcion VARCHAR(300), activo BOOLEAN DEFAULT TRUE
);
CREATE TABLE extintores (
 id BIGSERIAL PRIMARY KEY, codigo VARCHAR(80) NOT NULL UNIQUE, numero_serie VARCHAR(100) UNIQUE, tipo VARCHAR(80) NOT NULL, capacidad_kg NUMERIC(10,2),
 marca VARCHAR(100), anio_fabricacion INTEGER, cliente_id BIGINT REFERENCES clientes(id), sucursal_id BIGINT REFERENCES sucursales(id), area_id BIGINT REFERENCES areas(id),
 fecha_alta DATE, ultima_inspeccion DATE, ultima_recarga DATE, proxima_recarga DATE, estado VARCHAR(40) NOT NULL, codigo_qr VARCHAR(120) UNIQUE, activo BOOLEAN DEFAULT TRUE
);
CREATE TABLE inspecciones (
 id BIGSERIAL PRIMARY KEY, extintor_id BIGINT NOT NULL REFERENCES extintores(id), tecnico VARCHAR(160) NOT NULL, fecha TIMESTAMP NOT NULL,
 ubicacion_correcta BOOLEAN, acceso_libre BOOLEAN, senalizacion BOOLEAN, manometro BOOLEAN, manguera BOOLEAN, seguro_y_sello BOOLEAN, cilindro BOOLEAN,
 resultado VARCHAR(40) NOT NULL, observaciones TEXT
);
CREATE TABLE productos (
 id BIGSERIAL PRIMARY KEY, sku VARCHAR(80) NOT NULL UNIQUE, nombre VARCHAR(180) NOT NULL, categoria VARCHAR(100), unidad_medida VARCHAR(40) NOT NULL,
 stock_actual NUMERIC(12,3) DEFAULT 0, stock_minimo NUMERIC(12,3) DEFAULT 0, costo_unitario NUMERIC(12,2), precio_venta NUMERIC(12,2),
 proveedor_id BIGINT REFERENCES proveedores(id), activo BOOLEAN DEFAULT TRUE
);
CREATE TABLE movimientos (
 id BIGSERIAL PRIMARY KEY, producto_id BIGINT NOT NULL REFERENCES productos(id), tipo VARCHAR(20) NOT NULL, cantidad NUMERIC(12,3) NOT NULL,
 motivo VARCHAR(250), referencia VARCHAR(100), fecha TIMESTAMP NOT NULL, usuario VARCHAR(120)
);
CREATE TABLE mantenimientos (
 id BIGSERIAL PRIMARY KEY, folio VARCHAR(80) NOT NULL UNIQUE, cliente_id BIGINT REFERENCES clientes(id), fecha_recepcion TIMESTAMP NOT NULL,
 fecha_entrega TIMESTAMP, estado VARCHAR(40) NOT NULL, observaciones TEXT, responsable VARCHAR(160)
);
CREATE TABLE detallesmantenimiento (
 id BIGSERIAL PRIMARY KEY, mantenimiento_id BIGINT NOT NULL REFERENCES mantenimientos(id), extintor_id BIGINT NOT NULL REFERENCES extintores(id),
 diagnostico TEXT, trabajo_realizado TEXT, resultado VARCHAR(80), observaciones TEXT
);
CREATE TABLE usuarios (
 id BIGSERIAL PRIMARY KEY, nombre VARCHAR(160) NOT NULL, correo VARCHAR(160) NOT NULL UNIQUE, nombre_usuario VARCHAR(80) NOT NULL UNIQUE,
 contrasena_hash VARCHAR(255) NOT NULL, rol VARCHAR(40) NOT NULL, activo BOOLEAN DEFAULT TRUE
);

CREATE TABLE notificaciones (
 id BIGSERIAL PRIMARY KEY, titulo VARCHAR(180) NOT NULL, mensaje VARCHAR(1000) NOT NULL, tipo VARCHAR(40) NOT NULL,
 referencia_id BIGINT, leida BOOLEAN NOT NULL DEFAULT FALSE, fecha_creacion TIMESTAMP NOT NULL
);
CREATE TABLE historial_estados_extintor (
 id BIGSERIAL PRIMARY KEY, extintor_id BIGINT NOT NULL REFERENCES extintores(id), estado_anterior VARCHAR(40) NOT NULL,
 estado_nuevo VARCHAR(40) NOT NULL, fecha_cambio TIMESTAMP NOT NULL, usuario VARCHAR(120), observaciones TEXT
);
