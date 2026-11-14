/*==============================================================*/
/* DBMS name:      Microsoft SQL Server 2008                    */
/* Created on:     3/11/2026 10:17:01                           */
/* Modificado:	   3/11/2026 12:46:00							*/
/*==============================================================*/

/*==============================================================*/
/* Table: Anticipo                                              */
/*==============================================================*/

create table Anticipo (
    id_anticipo       VARCHAR(10)   NOT NULL,
    id_empleado       VARCHAR(10)   NOT NULL,
    monto             DECIMAL(10,2) NOT NULL,
    fecha_solicitud   DATE          NOT NULL,
    estado            VARCHAR(30)   NOT NULL DEFAULT 'Pendiente',
    fecha_entregado   DATE          NULL,

    CONSTRAINT PK_ANTICIPO
        PRIMARY KEY NONCLUSTERED (id_anticipo),

    -- El monto debe ser mayor a $10.00
    CONSTRAINT CK_ANTICIPO_MONTO
        CHECK (monto > 10.00),

    -- La entrega puede ser el mismo dia o posterior a la solicitud
    CONSTRAINT CK_ANTICIPO_FECHAS
        CHECK (fecha_entregado >= fecha_solicitud),

    -- Estados permitidos
    CONSTRAINT CK_ANTICIPO_ESTADO
        CHECK (estado IN ('Pendiente', 'Aprobado',
                         'Rechazado', 'Entregado'))
)
go

/*==============================================================*/
/* Index: FK_ANTICIPO_EMPLEADO_FK                               */
/*==============================================================*/
create index FK_ANTICIPO_EMPLEADO_FK on Anticipo (
id_empleado ASC
)
go

/*==============================================================*/
/* Table: Asistencia                                            */
/*==============================================================*/

create table Asistencia (
   id_asistencia        varchar(10)          not null,
   id_empleado          varchar(10)          not null,
   id_tipo_jornada      varchar(10)          not null,
   hora_entrada         datetime             not null,
   hora_salida          datetime             not null,
   observacion          varchar(100)         null,

   constraint PK_ASISTENCIA
      primary key nonclustered (id_asistencia),

   -- La hora de salida debe ser posterior a la entrada
   constraint CK_ASISTENCIA_HORAS
      check (hora_salida > hora_entrada),

   -- La jornada no puede superar las 12 horas
   constraint CK_ASISTENCIA_DURACION
      check (datediff(minute, hora_entrada, hora_salida)
             between 1 and 720)
)

go

/*==============================================================*/
/* Index: FK_ASISTENCIA_EMPLEADO_FK                             */
/*==============================================================*/
create index FK_ASISTENCIA_EMPLEADO_FK on Asistencia (
id_empleado ASC
)
go

/*==============================================================*/
/* Index: FK_TIPOJORNADA_ASISTENCIA_FK                          */
/*==============================================================*/
create index FK_TIPOJORNADA_ASISTENCIA_FK on Asistencia (
id_tipo_jornada ASC
)
go

/*==============================================================*/
/* Table: Bitacora                                              */
/*==============================================================*/

create table Bitacora (
   id_bitacora          varchar(10)          not null,
   id_usuario           varchar(10)          not null,
   accion               varchar(10)          not null,
   objeto_afectado      varchar(100)         not null,
   id_registro_afectado varchar(50)          null,
   fecha_hora           datetime2            not null default sysdatetime(),
   resultado            varchar(20)          not null,
   descripcion          varchar(500)         not null,
   datos_anteriores     varchar(max)         null,
   datos_nuevos         varchar(max)         null,

   constraint PK_BITACORA
      primary key nonclustered (id_bitacora),

   -- Acciones permitidas
   constraint CK_BITACORA_ACCION
      check (accion in ('INSERT', 'UPDATE', 'DELETE')),

   -- Resultados permitidos
   constraint CK_BITACORA_RESULTADO
      check (resultado in ('EXITOSO', 'FALLIDO'))
)
go

/*==============================================================*/
/* Index: RELATIONSHIP_21_FK                                    */
/*==============================================================*/
create index RELATIONSHIP_21_FK on Bitacora (
id_usuario ASC
)
go

/*==============================================================*/
/* Table: Capacitacion                                          */
/*==============================================================*/

create table Capacitacion (
   id_capacitacion      varchar(10)          not null,
   nombre_capacitacion  varchar(150)         not null unique,
   descripcion          varchar(250)         null,
   duracion             int                  not null,
   institucion          varchar(150)         not null,

   constraint PK_CAPACITACION
      primary key nonclustered (id_capacitacion),

   -- La duración debe ser mayor a cero en meses
   constraint CK_CAPACITACION_DURACION
      check (duracion > 0)
)
go

/*==============================================================*/
/* Table: Cargo                                                 */
/*==============================================================*/

create table Cargo (
   id_cargo             varchar(10)          not null,
   Car_id_cargo         varchar(10)          null,
   nombre_cargo         varchar(100)         not null unique,
   salario_minimo       decimal(10,2)        not null,
   salario_maximo       decimal(10,2)        not null,

   constraint PK_CARGO
      primary key nonclustered (id_cargo),

   -- El salario mínimo debe ser positivo
   constraint CK_CARGO_SALARIO_MINIMO
      check (salario_minimo > 0),

   -- El salario máximo debe ser mayor o igual al mínimo
   constraint CK_CARGO_SALARIO_MAXIMO
      check (salario_maximo >= salario_minimo),

   -- Un cargo no puede ser su propio superior
   constraint CK_CARGO_SUPERIOR
      check (Car_id_cargo <> id_cargo)
)
go

/*==============================================================*/
/* Index: FK_CARGO_JEFE_FK                                      */
/*==============================================================*/
create index FK_CARGO_JEFE_FK on Cargo (
Car_id_cargo ASC
)
go

/*==============================================================*/
/* Table: Contrato                                              */
/*==============================================================*/

create table Contrato (
   id_contrato             varchar(10)  not null,
   id_empleado             varchar(10)  not null,
   tipo_contrato           varchar(30)  not null,
   fecha_inicio            date         not null,
   fecha_fin               date         null,
   estado_contrato         varchar(20)  not null default 'Activo',
   fecha_finalizacion_real date         null,

   constraint PK_CONTRATO
      primary key nonclustered (id_contrato),

   -- Tipos de contrato permitidos
   constraint CK_CONTRATO_TIPO
      check (tipo_contrato in ('Permanente', 'Temporal')),

   -- Estados permitidos
   constraint CK_CONTRATO_ESTADO
      check (estado_contrato in
         ('Activo', 'Suspendido', 'Finalizado', 'Despedido')),

   -- La fecha de fin puede ser igual o posterior al inicio
   constraint CK_CONTRATO_FECHA_FIN
      check (fecha_fin >= fecha_inicio),

   -- La finalización real puede ser el mismo dia o posterior al inicio
   constraint CK_CONTRATO_FECHA_REAL
      check (fecha_finalizacion_real >= fecha_inicio)
	  
)
go

/*==============================================================*/
/* Index: FK_CONTRATO_EMPLEADO_FK                               */
/*==============================================================*/
create index FK_CONTRATO_EMPLEADO_FK on Contrato (
id_empleado ASC
)
go

/*==============================================================*/
/* Table: Cuota_Prestamo                                        */
/*==============================================================*/

create table Cuota_Prestamo (
   id_cuota             varchar(10)          not null,
   id_prestamo          varchar(10)          not null,
   numero_cuota         int                  not null,
   monto_cuota          decimal(10,2)        not null,
   fecha_vencimiento    date                 not null,
   estado_cuota         varchar(30)          not null default 'Pendiente',
   fecha_pago           date                 null,
   monto_pagado         decimal(10,2)        not null default 0,

   constraint PK_CUOTA_PRESTAMO
      primary key nonclustered (id_cuota),

   -- El número de cuota debe ser positivo
   constraint CK_CUOTA_NUMERO
      check (numero_cuota > 0),

   -- El monto de la cuota debe ser positivo
   constraint CK_CUOTA_MONTO
      check (monto_cuota > 0),

   -- El monto pagado no puede ser negativo
   constraint CK_CUOTA_MONTO_PAGADO
      check (monto_pagado >= 0),

   -- Estados permitidos
   constraint CK_CUOTA_ESTADO
      check (estado_cuota in
         ('Pendiente', 'Parcial', 'Pagada', 'Vencida'))
)
go

/*==============================================================*/
/* Index: FK_CUOTA_PRESTAMO_FK                                  */
/*==============================================================*/
create index FK_CUOTA_PRESTAMO_FK on Cuota_Prestamo (
id_prestamo ASC
)
go

/*==============================================================*/
/* Table: Departamento                                          */
/*==============================================================*/
create table Departamento (
   id_departamento      varchar(10)          not null,
   nombre_departamento  varchar(100)         not null unique,
   descripcion          varchar(250)         null,
   constraint PK_DEPARTAMENTO primary key nonclustered (id_departamento)
)
go

/*==============================================================*/
/* Table: Detalle_Planilla                                      */
/*==============================================================*/

create table Detalle_Planilla (
   id_empleado          varchar(10)          not null,
   id_planilla          varchar(10)          not null,
   minutos_trabajados   int                  not null default 0,
   salario_devengado    decimal(10,2)        not null default 0,
   minutos_extra        int                  not null default 0,
   pago_horas_extra     decimal(10,2)        not null default 0,
   minutos_nocturnos    int                  not null default 0,
   pago_nocturnidad     decimal(10,2)        not null default 0,
   bonificaciones       decimal(10,2)        not null default 0,
   retencion_renta      decimal(10,2)        not null default 0,
   descuento_prestamo   decimal(10,2)        not null default 0,
   descuento_anticipo   decimal(10,2)        not null default 0,
   descuento_isss       decimal(10,2)        not null default 0,
   descuento_afp        decimal(10,2)        not null default 0,
   pago_incapacidad     decimal(10,2)        not null default 0,
   salario_neto         decimal(10,2)        not null default 0,

   constraint PK_DETALLE_PLANILLA
      primary key nonclustered (id_empleado, id_planilla),

   -- Los minutos no pueden ser negativos
   constraint CK_DETALLE_PLANILLA_MINUTOS
      check (
         minutos_trabajados >= 0 and
         minutos_extra >= 0 and
         minutos_nocturnos >= 0
      ),

   -- Los ingresos no pueden ser negativos
   constraint CK_DETALLE_PLANILLA_INGRESOS
      check (
         salario_devengado >= 0 and
         pago_horas_extra >= 0 and
         pago_nocturnidad >= 0 and
         bonificaciones >= 0 and
         pago_incapacidad >= 0
      ),

   -- Los descuentos no pueden ser negativos
   constraint CK_DETALLE_PLANILLA_DESCUENTOS
      check (
         retencion_renta >= 0 and
         descuento_prestamo >= 0 and
         descuento_anticipo >= 0 and
         descuento_isss >= 0 and
         descuento_afp >= 0
      ),

   -- El salario neto no puede ser negativo
   constraint CK_DETALLE_PLANILLA_SALARIO_NETO
      check (salario_neto >= 0)
)
go

/*==============================================================*/
/* Index: FK_DETALLE_PLANILLA_FK                                */
/*==============================================================*/
create index FK_DETALLE_PLANILLA_FK on Detalle_Planilla (
id_planilla ASC
)
go

/*==============================================================*/
/* Index: FK_DETALLE_EMPLEADO_FK                                */
/*==============================================================*/
create index FK_DETALLE_EMPLEADO_FK on Detalle_Planilla (
id_empleado ASC
)
go

/*==============================================================*/
/* Table: Empleado                                              */
/*==============================================================*/

create table Empleado (
   id_empleado          varchar(10)          not null,
   id_cargo             varchar(10)          not null,
   id_departamento      varchar(10)          not null,
   nombre               varchar(100)         not null,
   dui                  varchar(20)          not null unique,
   nit                  varchar(20)          null unique,
   numero_isss          varchar(30)          null unique,
   numero_afp           varchar(30)          null unique,
   direccion            varchar(250)         not null,
   municipio            varchar(100)         not null,
   fecha_nacimiento     date                 not null,
   salario_base         decimal(10,2)        not null,
   fecha_ingreso        date                 not null,

   constraint PK_EMPLEADO
      primary key nonclustered (id_empleado),

   -- El salario base debe ser positivo
   constraint CK_EMPLEADO_SALARIO
      check (salario_base > 0),

   -- El empleado debe tener al menos 18 años al ingresar
   constraint CK_EMPLEADO_EDAD
      check (
         dateadd(year, 18, fecha_nacimiento) <= fecha_ingreso
      ),

   -- La fecha de ingreso debe ser posterior al nacimiento
   constraint CK_EMPLEADO_FECHA_INGRESO
      check (fecha_ingreso > fecha_nacimiento)
)
go

/*==============================================================*/
/* Index: FK_EMPLEADO_CARGO_FK                                  */
/*==============================================================*/
create index FK_EMPLEADO_CARGO_FK on Empleado (
id_cargo ASC
)
go

/*==============================================================*/
/* Index: FK_EMPLEADO_DEPARTAMENTO_FK                           */
/*==============================================================*/
create index FK_EMPLEADO_DEPARTAMENTO_FK on Empleado (
id_departamento ASC
)
go

/*==============================================================*/
/* Table: EmpleadoCapacitacion                                  */
/*==============================================================*/

create table EmpleadoCapacitacion (
   id_empleado_capacitacion varchar(10)      not null,
   id_capacitacion      varchar(10)          not null,
   id_empleado          varchar(10)          not null,
   fecha_comienzo       date                 not null,
   fecha_finalizacion   date                 null,
   Calificacion         decimal(5,2)        null,
   Resultado            varchar(30)          not null default 'En curso',
   Observaciones        varchar(100)         null,

   constraint PK_EMPLEADOCAPACITACION
      primary key nonclustered (id_empleado_capacitacion),

   -- La fecha de finalización debe ser posterior al comienzo
   constraint CK_EMPLEADOCAPACITACION_FECHAS
      check (fecha_finalizacion >= fecha_comienzo),

   -- La calificación debe estar entre 0 y 10
   constraint CK_EMPLEADOCAPACITACION_CALIFICACION
      check (Calificacion between 0 and 10),

   -- Resultados permitidos
   constraint CK_EMPLEADOCAPACITACION_RESULTADO
      check (Resultado in ('Aprobado', 'Reprobado', 'En curso'))
)
go

/*==============================================================*/
/* Index: FK_EC_CAPACITACION_FK                                 */
/*==============================================================*/
create index FK_EC_CAPACITACION_FK on EmpleadoCapacitacion (
id_capacitacion ASC
)
go

/*==============================================================*/
/* Index: FK_EC_EMPLEADO_FK                                     */
/*==============================================================*/
create index FK_EC_EMPLEADO_FK on EmpleadoCapacitacion (
id_empleado ASC
)
go

/*==============================================================*/
/* Table: Permisos                                              */
/*==============================================================*/
create table Permisos (
   id_permiso           varchar(10)          not null,
   nombre_permiso       varchar(80)          not null unique,
   descripcion          varchar(200)         null,
   constraint PK_PERMISOS primary key nonclustered (id_permiso)
)
go

/*==============================================================*/
/* Table: Planilla                                              */
/*==============================================================*/

create table Planilla (
   id_planilla          varchar(10)          not null,
   fecha_inicio         date                 not null,
   fecha_fin            date                 not null,
   periodo              varchar(50)          not null,
   fecha_generacion     datetime2            not null default sysdatetime(),
   fecha_pago           date                 null,
   estado               varchar(30)          not null default 'Pendiente',

   constraint PK_PLANILLA
      primary key nonclustered (id_planilla),

   -- La fecha de fin debe ser posterior al inicio
   constraint CK_PLANILLA_FECHAS
      check (fecha_fin > fecha_inicio),

   -- La fecha de pago no puede ser anterior al fin del periodo
   constraint CK_PLANILLA_FECHA_PAGO
      check (fecha_pago >= fecha_fin),

   -- Estados permitidos
   constraint CK_PLANILLA_ESTADO
      check (estado in ('Pendiente', 'Generada', 'Pagada', 'Anulada')),

   -- Evitar planillas con el mismo rango de fechas
   constraint UQ_PLANILLA_PERIODO
      unique (fecha_inicio, fecha_fin)
)
go

/*==============================================================*/
/* Table: Prestamo                                              */
/*==============================================================*/

create table Prestamo (
   id_prestamo          varchar(10)          not null,
   id_empleado          varchar(10)          not null,
   monto_prestado       decimal(10,2)        not null,
   numero_cuotas        int                  not null,
   fecha_solicitud      date                 not null default getdate(),
   estado               varchar(30)          not null default 'Pendiente',
   fecha_aprobacion     date                 null,
   fecha_desembolso     date                 null,
   tasa_interes         decimal(5,2)         not null default 0,

   constraint PK_PRESTAMO
      primary key nonclustered (id_prestamo),

   -- El monto prestado debe ser positivo
   constraint CK_PRESTAMO_MONTO
      check (monto_prestado > 0),

   -- El número de cuotas debe ser positivo
   constraint CK_PRESTAMO_CUOTAS
      check (numero_cuotas > 0),

   -- Estados permitidos
   constraint CK_PRESTAMO_ESTADO
      check (estado in
         ('Pendiente', 'Aprobado', 'Rechazado',
          'Desembolsado', 'Pagado')),

   -- La aprobación no puede ser anterior a la solicitud
   constraint CK_PRESTAMO_FECHA_APROBACION
      check (fecha_aprobacion >= fecha_solicitud),

   -- El desembolso no puede ser anterior a la aprobación
   constraint CK_PRESTAMO_FECHA_DESEMBOLSO
      check (fecha_desembolso >= fecha_aprobacion),

   -- La tasa de interés debe estar entre 0 y 100%
   constraint CK_PRESTAMO_INTERES
      check (tasa_interes between 0 and 100)
)
go

/*==============================================================*/
/* Index: FK_PRESTAMO_EMPLEADO_FK                               */
/*==============================================================*/
create index FK_PRESTAMO_EMPLEADO_FK on Prestamo (
id_empleado ASC
)
go

/*==============================================================*/
/* Table: Roles                                                 */
/*==============================================================*/
create table Roles (
   id_rol               varchar(10)          not null,
   nombre_rol           varchar(50)          not null unique,
   descripcion          varchar(200)         null,
   constraint PK_ROLES primary key nonclustered (id_rol)
)
go

/*==============================================================*/
/* Table: SuspensionContrato                                    */
/*==============================================================*/

create table SuspensionContrato (
   id_suspension        varchar(10)          not null,
   id_contrato          varchar(10)          not null,
   id_tipo_suspension   varchar(10)          not null,
   fecha_inicio         date                 not null,
   fecha_fin            date                 null,
   observaciones        varchar(100)         null,

   constraint PK_SUSPENSIONCONTRATO
      primary key nonclustered (id_suspension),

   -- La fecha de finalización debe ser posterior al inicio
   constraint CK_SUSPENSIONCONTRATO_FECHAS
      check (fecha_fin >= fecha_inicio)
)
go

/*==============================================================*/
/* Index: FK_CONTRATO_SUSCON_FK                                 */
/*==============================================================*/
create index FK_CONTRATO_SUSCON_FK on SuspensionContrato (
id_contrato ASC
)
go

/*==============================================================*/
/* Index: FK_TIPOSUS_SUSCON_FK                                  */
/*==============================================================*/
create index FK_TIPOSUS_SUSCON_FK on SuspensionContrato (
id_tipo_suspension ASC
)
go

/*==============================================================*/
/* Table: Tasa_Cotizacion                                       */
/*==============================================================*/

create table Tasa_Cotizacion (
   id_tasa              int                  identity(1,1) not null,
   tipo_cotizacion      varchar(30)          not null,
   porcentaje           decimal(5,2)        not null,
   fecha_inicio_vigencia date                not null,
   fecha_fin_vigencia   date                 null,

   constraint PK_TASA_COTIZACION
      primary key nonclustered (id_tasa),

   -- Tipos de cotización permitidos
   constraint CK_TASA_COTIZACION_TIPO
      check (tipo_cotizacion in ('ISSS', 'AFP')),

   -- El porcentaje debe estar entre 0 y 100
   constraint CK_TASA_COTIZACION_PORCENTAJE
      check (porcentaje between 0 and 100),

   -- La fecha de finalización debe ser posterior al inicio
   constraint CK_TASA_COTIZACION_FECHAS
      check (fecha_fin_vigencia > fecha_inicio_vigencia),

   -- Evitar dos tasas del mismo tipo con igual fecha de inicio
   constraint UQ_TASA_COTIZACION_VIGENCIA
      unique (tipo_cotizacion, fecha_inicio_vigencia)
)
go

/*==============================================================*/
/* Table: Telefono                                              */
/*==============================================================*/
create table Telefono (
   numero_telefono      varchar(20)          not null,
   id_empleado          varchar(10)          not null,
   constraint PK_TELEFONO primary key nonclustered (numero_telefono)
)
go

/*==============================================================*/
/* Index: FK_TELEFONO_EMPLEADO_FK                               */
/*==============================================================*/
create index FK_TELEFONO_EMPLEADO_FK on Telefono (
id_empleado ASC
)
go

/*==============================================================*/
/* Table: TipoJornada                                           */
/*==============================================================*/
create table TipoJornada (
   id_tipo_jornada      varchar(10)          not null,
   nombre_jornada       varchar(30)          not null unique,
   descripcion          varchar(100)         null,
   constraint PK_TIPOJORNADA primary key nonclustered (id_tipo_jornada)
)
go

/*==============================================================*/
/* Table: TipoSuspension                                        */
/*==============================================================*/
create table TipoSuspension (
   id_tipo_suspension   varchar(10)          not null,
   nombre               varchar(50)          not null unique,
   constraint PK_TIPOSUSPENSION primary key nonclustered (id_tipo_suspension)
)
go

/*==============================================================*/
/* Table: Tramo_Renta                                           */
/*==============================================================*/

create table Tramo_Renta (
   id_tramo             int                  identity(1,1) not null,
   limite_inferior      decimal(10,2)        not null,
   limite_superior      decimal(10,2)        null,
   porcentaje           decimal(5,2)         not null,
   cuota_fija           decimal(10,2)        not null default 0,
   fecha_inicio_vigencia date                 not null,
   fecha_fin_vigencia   date                 null,

   constraint PK_TRAMO_RENTA
      primary key nonclustered (id_tramo),

   -- El límite inferior no puede ser negativo
   constraint CK_TRAMO_RENTA_LIMITE_INFERIOR
      check (limite_inferior >= 0),

   -- El límite superior debe ser mayor al inferior
   constraint CK_TRAMO_RENTA_LIMITES
      check (limite_superior > limite_inferior),

   -- El porcentaje debe estar entre 0 y 100
   constraint CK_TRAMO_RENTA_PORCENTAJE
      check (porcentaje between 0 and 100),

   -- La cuota fija no puede ser negativa
   constraint CK_TRAMO_RENTA_CUOTA
      check (cuota_fija >= 0),

   -- La fecha de fin debe ser posterior al inicio
   constraint CK_TRAMO_RENTA_FECHAS
      check (fecha_fin_vigencia > fecha_inicio_vigencia),

   -- Evitar tramos duplicados en una misma vigencia
   constraint UQ_TRAMO_RENTA
      unique (limite_inferior, fecha_inicio_vigencia)
)
go

/*==============================================================*/
/* Table: Usuarios                                              */
/*==============================================================*/


create table Usuarios (
   id_usuario           varchar(10)          not null,
   id_rol               varchar(10)          not null,
   nombre_usuario       varchar(50)          not null unique,
   contrasena_hash      varchar(255)         not null,
   estado               bit                  not null default 1,

   constraint PK_USUARIOS
      primary key nonclustered (id_usuario)
)
go

/*==============================================================*/
/* Index: FK_USUARIO_ROL_FK                                     */
/*==============================================================*/
create index FK_USUARIO_ROL_FK on Usuarios (
id_rol ASC
)
go

/*==============================================================*/
/* Table: rolpermiso                                            */
/*==============================================================*/
create table rolpermiso (
   id_permiso           varchar(10)          not null,
   id_rol               varchar(10)          not null,
   constraint PK_ROLPERMISO primary key nonclustered (id_permiso, id_rol)
)
go

/*==============================================================*/
/* Index: FK_ROL_ROLPERMISO_FK                                  */
/*==============================================================*/
create index FK_ROL_ROLPERMISO_FK on rolpermiso (
id_rol ASC
)
go

/*==============================================================*/
/* Index: FK_PERMISO_ROLPERMISO_FK                              */
/*==============================================================*/
create index FK_PERMISO_ROLPERMISO_FK on rolpermiso (
id_permiso ASC
)
go

alter table Anticipo
   add constraint FK_ANTICIPO_FK_ANTICI_EMPLEADO foreign key (id_empleado)
      references Empleado (id_empleado)
go

alter table Asistencia
   add constraint FK_ASISTENC_FK_ASISTE_EMPLEADO foreign key (id_empleado)
      references Empleado (id_empleado)
go

alter table Asistencia
   add constraint FK_ASISTENC_FK_TIPOJO_TIPOJORN foreign key (id_tipo_jornada)
      references TipoJornada (id_tipo_jornada)
go

alter table Bitacora
   add constraint FK_BITACORA_RELATIONS_USUARIOS foreign key (id_usuario)
      references Usuarios (id_usuario)
go

alter table Cargo
   add constraint FK_CARGO_FK_CARGO__CARGO foreign key (Car_id_cargo)
      references Cargo (id_cargo)
go

alter table Contrato
   add constraint FK_CONTRATO_FK_CONTRA_EMPLEADO foreign key (id_empleado)
      references Empleado (id_empleado)
go

alter table Cuota_Prestamo
   add constraint FK_CUOTA_PR_FK_CUOTA__PRESTAMO foreign key (id_prestamo)
      references Prestamo (id_prestamo)
go

alter table Detalle_Planilla
   add constraint FK_DETALLE__FK_DETALL_EMPLEADO foreign key (id_empleado)
      references Empleado (id_empleado)
go

alter table Detalle_Planilla
   add constraint FK_DETALLE__FK_DETALL_PLANILLA foreign key (id_planilla)
      references Planilla (id_planilla)
go

alter table Empleado
   add constraint FK_EMPLEADO_FK_EMPLEA_CARGO foreign key (id_cargo)
      references Cargo (id_cargo)
go

alter table Empleado
   add constraint FK_EMPLEADO_FK_EMPLEA_DEPARTAM foreign key (id_departamento)
      references Departamento (id_departamento)
go

alter table EmpleadoCapacitacion
   add constraint FK_EMPLEADO_FK_EC_CAP_CAPACITA foreign key (id_capacitacion)
      references Capacitacion (id_capacitacion)
go

alter table EmpleadoCapacitacion
   add constraint FK_EMPLEADO_FK_EC_EMP_EMPLEADO foreign key (id_empleado)
      references Empleado (id_empleado)
go

alter table Prestamo
   add constraint FK_PRESTAMO_FK_PRESTA_EMPLEADO foreign key (id_empleado)
      references Empleado (id_empleado)
go

alter table SuspensionContrato
   add constraint FK_SUSPENSI_FK_CONTRA_CONTRATO foreign key (id_contrato)
      references Contrato (id_contrato)
go

alter table SuspensionContrato
   add constraint FK_SUSPENSI_FK_TIPOSU_TIPOSUSP foreign key (id_tipo_suspension)
      references TipoSuspension (id_tipo_suspension)
go

alter table Telefono
   add constraint FK_TELEFONO_FK_TELEFO_EMPLEADO foreign key (id_empleado)
      references Empleado (id_empleado)
go

alter table Usuarios
   add constraint FK_USUARIOS_FK_USUARI_ROLES foreign key (id_rol)
      references Roles (id_rol)
go

alter table rolpermiso
   add constraint FK_ROLPERMI_FK_PERMIS_PERMISOS foreign key (id_permiso)
      references Permisos (id_permiso)
go

alter table rolpermiso
   add constraint FK_ROLPERMI_FK_ROL_RO_ROLES foreign key (id_rol)
      references Roles (id_rol)
go

