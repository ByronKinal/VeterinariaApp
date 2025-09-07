drop database if exists veterinariaDB;
create database veterinariaDB;
use veterinariaDB;
-- -----------------------------------------------------
-- 1. cree las tablas
-- -----------------------------------------------------
create table Registros (
	id int auto_increment primary key,
    nombre varchar(50),
    
    contraseña varchar(50)
);
delimiter //
	create procedure sp_agregarregistro(
		in p_nombre varchar(50),
		in p_contraseña varchar(50)) 
		begin
			insert into registros (nombre, contraseña)
			values (p_nombre, p_contraseña);
		select 'registro agregado correctamente' as mensaje;
	end //
delimiter ;

delimiter //
	create procedure sp_editarregistro(
		in p_id int,
		in p_nombre varchar(50),
		in p_contraseña varchar(50))
		begin
			update registros
			set nombre = p_nombre,
				contraseña = p_contraseña
			where id = p_id;
			select 'registro actualizado correctamente' as mensaje;
	end //
delimiter ;

delimiter //
	create procedure sp_eliminarregistro(
		in p_id int)
		begin
			delete from registros
			where id = p_id;
			select 'registro eliminado correctamente' as mensaje;
	end //
delimiter ;
delimiter //
	create procedure sp_obtenerregistros()
		begin
			select * from registros;
		end //
delimiter ;
delimiter //
create procedure sp_obtenerregistroporusuario(
    in p_nombre varchar(50))
begin
    select * from registros
    where nombre = p_nombre;
end //
delimiter ;

create table Clientes (
  idCliente int auto_increment,
  nombreCliente varchar(50),
  apellidoCliente varchar(50),
  telefonoCliente varchar(20),
  direccionCliente varchar(255),
  emailCliente varchar(100),
  fechaRegistroCliente date,
  constraint pk_clientes primary key(idCliente)
);

create table Empleados (
  idEmpleado int auto_increment,
  nombreEmpleado varchar(50),
  apellidoEmpleado varchar(50),
  cargoEmpleado varchar(50),
  telefonoEmpleado varchar(20),
  correoEmpleado varchar(100),
  constraint pk_empleados primary key(idEmpleado)
);



create table Proveedores (
  idProveedor int auto_increment,
  nombreProveedor varchar(100),
  direccionProveedor varchar(255),
  telefonoProveedor varchar(20),
  correoProveedor varchar(100),
  constraint pk_proveedores primary key(idProveedor)
);

create table Veterinarios (
  idVeterinario int auto_increment,
  nombreVeterinario varchar(50),
  apellidoVeterinario varchar(50),
  especialidadVeterinario varchar(100),
  telefonoVeterinario varchar(20),
  correoVeterinario varchar(100),
  fechaIngresoVeterinario date,
  estadoVeterinario enum('activo','inactivo'),
  constraint pk_veterinarios primary key(idVeterinario)
);

create table Mascotas (
  idMascota int auto_increment,
  nombreMascota varchar(50),
  especieMascota varchar(30),
  razaMascota varchar(50),
  sexoMascota enum('Macho','Hembra'),
  fechaNacimientoMascota date,
  colorMascota varchar(30),
  pesoActualMascota decimal(5,2),
  clienteId int,
  constraint pk_mascotas primary key(idMascota),
  constraint fk_mascotas_clientes foreign key(clienteId)
    references Clientes(idCliente)
);

create table Consultas (
  idConsulta int auto_increment,
  fechaConsulta datetime,
  motivoConsulta varchar(255),
  diagnosticoConsulta varchar(255),
  observacionesConsulta varchar(255),
  mascotaId int,
  veterinarioId int,
  constraint pk_consultas primary key(idConsulta),
  constraint fk_consultas_mascotas foreign key(mascotaId)
    references Mascotas(idMascota),
  constraint fk_consultas_veterinarios foreign key(veterinarioId)
    references Veterinarios(idVeterinario)
);

create table Medicamentos (
  idMedicamento int auto_increment,
  nombreMedicamento varchar(100),
  descripcionMedicamento varchar(255),
  stockMedicamento int,
  precioUnitarioMedicamento decimal(10,2),
  fechaVencimientoMedicamento date,
  proveedorId int,
  constraint pk_medicamentos primary key(idMedicamento),
  constraint fk_medicamentos_proveedores foreign key(proveedorId)
    references Proveedores(idProveedor)
);

create table Recetas (
  idReceta int auto_increment,
  dosisReceta varchar(100),
  frecuenciaReceta varchar(100),
  duracionDiasReceta int,
  indicacionesReceta varchar(255),
  consultaId int,
  medicamentoId int,
  constraint pk_recetas primary key(idReceta),
  constraint fk_recetas_consultas foreign key(consultaId)
    references Consultas(idConsulta),
  constraint fk_recetas_medicamentos foreign key(medicamentoId)
    references Medicamentos(idMedicamento)
);

create table Tratamientos (
  idTratamiento int auto_increment,
  descripcionTratamiento varchar(255),
  fechaInicioTratamiento date,
  fechaFinTratamiento date,
  medicamentosIndicadosTratamiento varchar(255),
  consultaId int,
  constraint pk_tratamientos primary key(idTratamiento),
  constraint fk_tratamientos_consultas foreign key(consultaId)
    references Consultas(idConsulta)
);

create table Vacunas (
  idVacuna int auto_increment,
  nombreVacuna varchar(100),
  descripcionVacuna varchar(255),
  dosisVacuna varchar(100),
  frecuenciaMesesVacuna int,
  constraint pk_vacunas primary key(idVacuna)
);

create table Vacunaciones (
  idVacunacion int auto_increment,
  fechaAplicacionVacunacion date,
  observacionesVacunacion varchar(255),
  mascotaId int,
  vacunaId int,
  veterinarioId int,
  constraint pk_vacunaciones primary key(idVacunacion),
  constraint fk_vacunaciones_mascotas foreign key(mascotaId)
    references Mascotas(idMascota),
  constraint fk_vacunaciones_vacunas foreign key(vacunaId)
    references Vacunas(idVacuna),
  constraint fk_vacunaciones_veterinarios foreign key(veterinarioId)
    references Veterinarios(idVeterinario)
);

create table Compras (
  idCompra int auto_increment,
  fechaCompra date,
  totalCompra decimal(10,2),
  detalleCompra varchar(255),
  proveedorId int,
  constraint pk_compras primary key(idCompra),
  constraint fk_compras_proveedores foreign key(proveedorId)
    references Proveedores(idProveedor)
);

create table Facturas (
  idFactura int auto_increment,
  fechaEmisionFactura date,
  totalFactura decimal(10,2),
  metodoPagoFactura enum('efectivo','tarjeta','transferencia'),
  clienteId int,
  empleadoId int,
  constraint pk_facturas primary key(idFactura),
  constraint fk_facturas_clientes foreign key(clienteId)
    references Clientes(idCliente),
  constraint fk_facturas_empleados foreign key(empleadoId)
    references Empleados(idEmpleado)
);

create table Citas (
  idCita int auto_increment,
  fechaCita date,
  horaCita time,
  motivoCita varchar(255),
  mascotaId int,
  veterinarioId int,
  estadoCita enum('pendiente','confirmada','cancelada'),
  constraint pk_citas primary key(idCita),
  constraint fk_citas_mascotas foreign key(mascotaId)
    references Mascotas(idMascota),
  constraint fk_citas_veterinarios foreign key(veterinarioId)
    references Veterinarios(idVeterinario)
);

-- Tabla de auditoría específica para clientes
create table auditoria_clientes (
  idAuditoria int auto_increment,
  accion varchar(10) not null, -- INSERT, UPDATE, DELETE
  idCliente int not null,
  fecha date not null,
  usuario varchar(100) not null,
  primary key(idAuditoria)
);

-- Trigger para insertar clientes
delimiter //
create trigger tr_clientes_after_insert
after insert on Clientes
for each row
begin
  insert into auditoria_clientes(accion, idCliente, fecha, usuario)
  values('INSERT', NEW.idCliente, now(), current_user());
end //
delimiter ;

-- Trigger para actualizar clientes
delimiter //
create trigger tr_clientes_after_update
after update on Clientes
for each row
begin
  insert into auditoria_clientes(accion, idCliente, fecha, usuario)
  values('UPDATE', NEW.idCliente, now(), current_user());
end //
delimiter ;

-- Trigger para eliminar clientes
delimiter //
create trigger tr_clientes_after_delete
after delete on Clientes
for each row
begin
  insert into auditoria_clientes(accion, idCliente, fecha, usuario)
  values('DELETE', OLD.idCliente, now(), current_user());
end //
delimiter ;



-- procedimientos para Clientes -------------------------------------------
delimiter //
	create procedure sp_AgregarCliente(
		in pNombreCliente varchar(50),
		in pApellidoCliente varchar(50),
		in pTelefonoCliente varchar(20),
		in pDireccionCliente varchar(255),
		in pEmailCliente varchar(100),
		in pFechaRegistroCliente date
		)
		begin
			insert into Clientes(nombreCliente, apellidoCliente, telefonoCliente,
				direccionCliente, emailCliente, fechaRegistroCliente)
			values(pNombreCliente, pApellidoCliente, pTelefonoCliente,
				pDireccionCliente, pEmailCliente, pFechaRegistroCliente);
		end //
delimiter ;

delimiter //
	create procedure sp_ListarClientes()
		begin
		  select * from Clientes;
		end //
delimiter ;

delimiter //
	create procedure sp_ActualizarCliente(
		in pIdCliente int,
		in pNombreCliente varchar(50),
		in pApellidoCliente varchar(50),
		in pTelefonoCliente varchar(20),
		in pDireccionCliente varchar(255),
		in pEmailCliente varchar(100),
		in pFechaRegistroCliente date
		)
		begin
			update Clientes
			set nombreCliente        = pNombreCliente,
				apellidoCliente      = pApellidoCliente,
				telefonoCliente      = pTelefonoCliente,
				direccionCliente     = pDireccionCliente,
				emailCliente         = pEmailCliente,
				fechaRegistroCliente = pFechaRegistroCliente
			where idCliente = pIdCliente;
		end //
delimiter ;

delimiter //
	create procedure sp_EliminarCliente(
		in pIdCliente int
		)
		begin
			delete from Clientes where idCliente = pIdCliente;
		end //
delimiter ;

-- procedimientos para Empleados --------------------------------------------------------
delimiter //
	create procedure sp_AgregarEmpleado(
		in pNombreEmpleado varchar(50),
		in pApellidoEmpleado varchar(50),
		in pCargoEmpleado varchar(50),
		in pTelefonoEmpleado varchar(20),
		in pCorreoEmpleado varchar(100)
		)
		begin
			insert into Empleados(
			nombreEmpleado, apellidoEmpleado,
			cargoEmpleado, telefonoEmpleado, correoEmpleado
		)
		values(
			pNombreEmpleado, pApellidoEmpleado,
			pCargoEmpleado, pTelefonoEmpleado, pCorreoEmpleado
		);	
		end //
delimiter ;

delimiter //
	create procedure sp_ListarEmpleados()
		begin
			select * from Empleados;
		end //
delimiter ;

delimiter //
	create procedure sp_ActualizarEmpleado(
		in pIdEmpleado int,
		in pNombreEmpleado varchar(50),
		in pApellidoEmpleado varchar(50),
		in pCargoEmpleado varchar(50),
		in pTelefonoEmpleado varchar(20),
		in pCorreoEmpleado varchar(100)
		)
		begin
			update Empleados
			set nombreEmpleado   = pNombreEmpleado,
				apellidoEmpleado = pApellidoEmpleado,
				cargoEmpleado    = pCargoEmpleado,
				telefonoEmpleado = pTelefonoEmpleado,
				correoEmpleado   = pCorreoEmpleado
			where idEmpleado = pIdEmpleado;
	end //
delimiter ;

delimiter //
	create procedure sp_EliminarEmpleado(
		in pIdEmpleado int
	)
	begin
	  delete from Empleados where idEmpleado = pIdEmpleado;
	end //
delimiter ;

-- procedimientos para Proveedores -------------------------------------------------
delimiter //
	create procedure sp_AgregarProveedor(
	  in pNombreProveedor varchar(100),
	  in pDireccionProveedor varchar(255),
	  in pTelefonoProveedor varchar(20),
	  in pCorreoProveedor varchar(100)
		)
		begin
			insert into Proveedores(
				nombreProveedor, direccionProveedor,
				telefonoProveedor, correoProveedor
				)
			values(
			pNombreProveedor, pDireccionProveedor,
			pTelefonoProveedor, pCorreoProveedor);
		end //
delimiter ;

delimiter //
	create procedure sp_ListarProveedores()
		begin
		  select * from Proveedores;
		end //
delimiter ;

delimiter //
	create procedure sp_ActualizarProveedor(
	  in pIdProveedor int,
	  in pNombreProveedor varchar(100),
	  in pDireccionProveedor varchar(255),
	  in pTelefonoProveedor varchar(20),
	  in pCorreoProveedor varchar(100)
		)
		begin
		  update Proveedores
			set nombreProveedor    = pNombreProveedor,
				direccionProveedor = pDireccionProveedor,
				telefonoProveedor  = pTelefonoProveedor,
				correoProveedor    = pCorreoProveedor
		  where idProveedor = pIdProveedor;
		end //
delimiter ;

delimiter //
	create procedure sp_EliminarProveedor(
		in pIdProveedor int
		)
		begin
			delete from Proveedores where idProveedor = pIdProveedor;
		end //
delimiter ;


-- procedimientos para Veterinarios
delimiter //
	create procedure sp_AgregarVeterinario(
		in pNombreVeterinario varchar(50),
		in pApellidoVeterinario varchar(50),
		in pEspecialidadVeterinario varchar(100),
		in pTelefonoVeterinario varchar(20),
		in pCorreoVeterinario varchar(100),
		in pFechaIngresoVeterinario date,
		in pEstadoVeterinario enum('activo','inactivo')
		)
		begin
			insert into Veterinarios(
				nombreVeterinario, apellidoVeterinario,
				especialidadVeterinario, telefonoVeterinario,
				correoVeterinario, fechaIngresoVeterinario,
				estadoVeterinario
			)
			values(
				pNombreVeterinario, pApellidoVeterinario,
				pEspecialidadVeterinario, pTelefonoVeterinario,
				pCorreoVeterinario, pFechaIngresoVeterinario,
				pEstadoVeterinario
			);
		end //
delimiter ;

delimiter //
	create procedure sp_ListarVeterinarios()
		begin
			select * from Veterinarios;
		end //
delimiter ;

delimiter //
	create procedure sp_ActualizarVeterinario(
		in pIdVeterinario int,
		in pNombreVeterinario varchar(50),
		in pApellidoVeterinario varchar(50),
		in pEspecialidadVeterinario varchar(100),
		in pTelefonoVeterinario varchar(20),
		in pCorreoVeterinario varchar(100),
		in pFechaIngresoVeterinario date,
		in pEstadoVeterinario enum('activo','inactivo')
		)
		begin
			update Veterinarios
				set nombreVeterinario       = pNombreVeterinario,
					apellidoVeterinario     = pApellidoVeterinario,
					especialidadVeterinario = pEspecialidadVeterinario,
					telefonoVeterinario     = pTelefonoVeterinario,
					correoVeterinario       = pCorreoVeterinario,
					fechaIngresoVeterinario = pFechaIngresoVeterinario,
					estadoVeterinario       = pEstadoVeterinario
			where idVeterinario = pIdVeterinario;
		end //
delimiter ;

delimiter //
	create procedure sp_EliminarVeterinario(
		in pIdVeterinario int
		)
		begin
			delete from Veterinarios where idVeterinario = pIdVeterinario;
		end //
delimiter ;

-- procedimientos para Mascotas
delimiter //
	create procedure sp_AgregarMascota(
		in pNombreMascota varchar(50),
		in pEspecieMascota varchar(30),
		in pRazaMascota varchar(50),
		in pSexoMascota enum('Macho','Hembra'),
		in pFechaNacimientoMascota date,
		in pColorMascota varchar(30),
		in pPesoActualMascota decimal(5,2),
		in pClienteId int
		)
		begin
			insert into Mascotas(
				nombreMascota, especieMascota, razaMascota,
				sexoMascota, fechaNacimientoMascota, colorMascota,
				pesoActualMascota, clienteId
			)
			values(
				pNombreMascota, pEspecieMascota, pRazaMascota,
				pSexoMascota, pFechaNacimientoMascota, pColorMascota,
				pPesoActualMascota, pClienteId
			);
		end //
delimiter ;

delimiter //
	create procedure sp_ListarMascotas()
	begin
		select * from Mascotas;
	end //
delimiter ;

delimiter //
	create procedure sp_ActualizarMascota(
		in pIdMascota int,
		in pNombreMascota varchar(50),
		in pEspecieMascota varchar(30),
		in pRazaMascota varchar(50),
		in pSexoMascota enum('Macho','Hembra'),
		in pFechaNacimientoMascota date,
		in pColorMascota varchar(30),
		in pPesoActualMascota decimal(5,2),
		in pClienteId int
		)
		begin
			update Mascotas
				set nombreMascota           = pNombreMascota,
					especieMascota          = pEspecieMascota,
					razaMascota             = pRazaMascota,
					sexoMascota             = pSexoMascota,
					fechaNacimientoMascota  = pFechaNacimientoMascota,
					colorMascota            = pColorMascota,
					pesoActualMascota       = pPesoActualMascota,
					clienteId               = pClienteId
			where idMascota = pIdMascota;
		end //
delimiter ;

delimiter //
	create procedure sp_EliminarMascota(
		in pIdMascota int
		)
		begin
			delete from Mascotas where idMascota = pIdMascota;
		end //
delimiter ;

-- procedimientos para Consultas
delimiter //
	create procedure sp_AgregarConsulta(
		in pFechaConsulta datetime,
		in pMotivoConsulta varchar(255),
		in pDiagnosticoConsulta varchar(255),
		in pObservacionesConsulta varchar(255),
		in pMascotaId int,
		in pVeterinarioId int
		)
		begin
			insert into Consultas(
				fechaConsulta, motivoConsulta, diagnosticoConsulta,
				observacionesConsulta, mascotaId, veterinarioId
			)
			values(
				pFechaConsulta, pMotivoConsulta, pDiagnosticoConsulta,
				pObservacionesConsulta, pMascotaId, pVeterinarioId
			);
		end //
delimiter ;

delimiter //
	create procedure sp_ListarConsultas()
		begin
			select * from Consultas;
		end //
delimiter ;

delimiter //
	create procedure sp_ActualizarConsulta(
		in pIdConsulta int,
		in pFechaConsulta datetime,
		in pMotivoConsulta varchar(255),
		in pDiagnosticoConsulta varchar(255),
		in pObservacionesConsulta varchar(255),
		in pMascotaId int,
		in pVeterinarioId int
		)
		begin
			update Consultas
				set fechaConsulta         = pFechaConsulta,
					motivoConsulta        = pMotivoConsulta,
					diagnosticoConsulta   = pDiagnosticoConsulta,
					observacionesConsulta = pObservacionesConsulta,
					mascotaId             = pMascotaId,
					veterinarioId         = pVeterinarioId
			where idConsulta = pIdConsulta;
		end //
delimiter ;

delimiter //
	create procedure sp_EliminarConsulta(
		in pIdConsulta int
		)
		begin
			delete from Consultas where idConsulta = pIdConsulta;
		end //
delimiter ;

-- procedimientos para Medicamentos
delimiter //
	create procedure sp_AgregarMedicamento(
		in pNombreMedicamento varchar(100),
		in pDescripcionMedicamento varchar(255),
		in pStockMedicamento int,
		in pPrecioUnitarioMedicamento decimal(10,2),
		in pFechaVencimientoMedicamento date,
		in pProveedorId int
		)
		begin
			insert into Medicamentos(
				nombreMedicamento, descripcionMedicamento,
				stockMedicamento, precioUnitarioMedicamento,
				fechaVencimientoMedicamento, proveedorId
			)
			values(
				pNombreMedicamento, pDescripcionMedicamento,
				pStockMedicamento, pPrecioUnitarioMedicamento,
				pFechaVencimientoMedicamento, pProveedorId
			);
		end //
delimiter ;

delimiter //
	create procedure sp_ListarMedicamentos()
		begin
			select * from Medicamentos;
		end //
delimiter ;

delimiter //
	create procedure sp_ActualizarMedicamento(
		in pIdMedicamento int,
		in pNombreMedicamento varchar(100),
		in pDescripcionMedicamento varchar(255),
		in pStockMedicamento int,
		in pPrecioUnitarioMedicamento decimal(10,2),
		in pFechaVencimientoMedicamento date,
		in pProveedorId int
		)
		begin
			update Medicamentos
				set nombreMedicamento         = pNombreMedicamento,
					descripcionMedicamento    = pDescripcionMedicamento,
					stockMedicamento          = pStockMedicamento,
					precioUnitarioMedicamento = pPrecioUnitarioMedicamento,
					fechaVencimientoMedicamento = pFechaVencimientoMedicamento,
					proveedorId               = pProveedorId
			where idMedicamento = pIdMedicamento;
		end //
delimiter ;

delimiter //
	create procedure sp_EliminarMedicamento(
		in pIdMedicamento int
		)
		begin
			delete from Medicamentos where idMedicamento = pIdMedicamento;
		end //
delimiter ;

-- procedimientos para Recetas
delimiter //
	create procedure sp_AgregarReceta(
		in pDosisReceta varchar(100),
		in pFrecuenciaReceta varchar(100),
		in pDuracionDiasReceta int,
		in pIndicacionesReceta varchar(255),
		in pConsultaId int,
		in pMedicamentoId int
		)
		begin
			insert into Recetas(
				dosisReceta, frecuenciaReceta, duracionDiasReceta,
				indicacionesReceta, consultaId, medicamentoId
			)
			values(
				pDosisReceta, pFrecuenciaReceta, pDuracionDiasReceta,
				pIndicacionesReceta, pConsultaId, pMedicamentoId
			);
		end //
delimiter ;

delimiter //
	create procedure sp_ListarRecetas()
		begin
			select * from Recetas;
		end //
delimiter ;

delimiter //
	create procedure sp_ActualizarReceta(
		in pIdReceta int,
		in pDosisReceta varchar(100),
		in pFrecuenciaReceta varchar(100),
		in pDuracionDiasReceta int,
		in pIndicacionesReceta varchar(255),
		in pConsultaId int,
		in pMedicamentoId int
		)
		begin
			update Recetas
				set dosisReceta         = pDosisReceta,
					frecuenciaReceta     = pFrecuenciaReceta,
					duracionDiasReceta   = pDuracionDiasReceta,
					indicacionesReceta   = pIndicacionesReceta,
					consultaId           = pConsultaId,
					medicamentoId        = pMedicamentoId
			where idReceta = pIdReceta;
		end //
delimiter ;

delimiter //
	create procedure sp_EliminarReceta(
		in pIdReceta int
		)
		begin
			delete from Recetas where idReceta = pIdReceta;
		end //
delimiter ;

-- procedimientos para Tratamientos
delimiter //
	create procedure sp_AgregarTratamiento	(
		in pDescripcionTratamiento varchar(255),
		in pFechaInicioTratamiento date,
		in pFechaFinTratamiento date,
		in pMedicamentosIndicadosTratamiento varchar(255),
		in pConsultaId int
		)
		begin
			insert into Tratamientos(
				descripcionTratamiento, fechaInicioTratamiento,
				fechaFinTratamiento, medicamentosIndicadosTratamiento, consultaId
			)
			values(
				pDescripcionTratamiento, pFechaInicioTratamiento,
				pFechaFinTratamiento, pMedicamentosIndicadosTratamiento, pConsultaId
			);
		end //
delimiter ;

delimiter //
	create procedure sp_ListarTratamientos()
		begin
			select * from Tratamientos;
		end //
delimiter ;

delimiter //
	create procedure sp_ActualizarTratamiento(
		in pIdTratamiento int,
		in pDescripcionTratamiento varchar(255),
		in pFechaInicioTratamiento date,
		in pFechaFinTratamiento date,
		in pMedicamentosIndicadosTratamiento varchar(255),
		in pConsultaId int
		)
		begin
			update Tratamientos
				set descripcionTratamiento = pDescripcionTratamiento,
					fechaInicioTratamiento = pFechaInicioTratamiento,
					fechaFinTratamiento = pFechaFinTratamiento,
					medicamentosIndicadosTratamiento = pMedicamentosIndicadosTratamiento,
					consultaId = pConsultaId
			where idTratamiento = pIdTratamiento;
		end //
delimiter ;

delimiter //
	create procedure sp_EliminarTratamiento(
		in pIdTratamiento int
		)
		begin
			delete from Tratamientos where idTratamiento = pIdTratamiento;
		end //
delimiter ;

-- procedimientos para Vacunas
delimiter //
	create procedure sp_AgregarVacuna(
		in pNombreVacuna varchar(100),
		in pDescripcionVacuna varchar(255),
		in pDosisVacuna varchar(100),
		in pFrecuenciaMesesVacuna int
		)
		begin
			insert into Vacunas(
				nombreVacuna, descripcionVacuna, dosisVacuna, frecuenciaMesesVacuna
			)
			values(
				pNombreVacuna, pDescripcionVacuna, pDosisVacuna, pFrecuenciaMesesVacuna
			);
		end //
delimiter ;

delimiter //
	create procedure sp_ListarVacunas()
		begin
			select * from Vacunas;
		end //
delimiter ;

delimiter //
	create procedure sp_ActualizarVacuna(
		in pIdVacuna int,
		in pNombreVacuna varchar(100),
		in pDescripcionVacuna varchar(255),
		in pDosisVacuna varchar(100),
		in pFrecuenciaMesesVacuna int
		)
		begin
			update Vacunas
				set nombreVacuna          = pNombreVacuna,
					descripcionVacuna     = pDescripcionVacuna,
					dosisVacuna           = pDosisVacuna,
					frecuenciaMesesVacuna = pFrecuenciaMesesVacuna
			where idVacuna = pIdVacuna;
		end //
delimiter ;

delimiter //
	create procedure sp_EliminarVacuna(
		in pIdVacuna int
		)
		begin
			delete from Vacunas where idVacuna = pIdVacuna;
		end //
delimiter ;

-- procedimientos para Vacunaciones
delimiter //
	create procedure sp_AgregarVacunacion(
		in pFechaAplicacionVacunacion date,
		in pObservacionesVacunacion varchar(255),
		in pMascotaId int,
		in pVacunaId int,
		in pVeterinarioId int
		)
		begin
			insert into Vacunaciones(
				fechaAplicacionVacunacion, observacionesVacunacion,
				mascotaId, vacunaId, veterinarioId
			)
			values(
				pFechaAplicacionVacunacion, pObservacionesVacunacion,
				pMascotaId, pVacunaId, pVeterinarioId
			);
		end //
delimiter ;

delimiter //
	create procedure sp_ListarVacunaciones()
		begin
			select * from Vacunaciones;
		end //
delimiter ;

delimiter //
	create procedure sp_ActualizarVacunacion(
		in pIdVacunacion int,
		in pFechaAplicacionVacunacion date,
		in pObservacionesVacunacion varchar(255),
		in pMascotaId int,
		in pVacunaId int,
		in pVeterinarioId int
		)
		begin
			update Vacunaciones
				set fechaAplicacionVacunacion = pFechaAplicacionVacunacion,
					observacionesVacunacion   = pObservacionesVacunacion,
					mascotaId                 = pMascotaId,
					vacunaId                  = pVacunaId,
					veterinarioId             = pVeterinarioId
			where idVacunacion = pIdVacunacion;
		end //
delimiter ;

delimiter //
	create procedure sp_EliminarVacunacion(
		in pIdVacunacion int
		)
		begin
			delete from Vacunaciones where idVacunacion = pIdVacunacion;
		end //
delimiter ;

-- procedimientos para Compras
delimiter //
	create procedure sp_AgregarCompra(
		in pFechaCompra date,
		in pTotalCompra decimal(10,2),
		in pDetalleCompra varchar(255),
		in pProveedorId int
		)
		begin
			insert into Compras(
				fechaCompra, totalCompra, detalleCompra, proveedorId
			)
			values(
				pFechaCompra, pTotalCompra, pDetalleCompra, pProveedorId
			);
		end //
delimiter ;

delimiter //
	create procedure sp_ListarCompras()
		begin
			select * from Compras;
		end //
delimiter ;

delimiter //
	create procedure sp_ActualizarCompra(
		in pIdCompra int,
		in pFechaCompra date,
		in pTotalCompra decimal(10,2),
		in pDetalleCompra varchar(255),
		in pProveedorId int
		)
		begin
			update Compras
				set fechaCompra   = pFechaCompra,
					totalCompra   = pTotalCompra,
					detalleCompra = pDetalleCompra,
					proveedorId   = pProveedorId
			where idCompra = pIdCompra;
		end //
delimiter ;

delimiter //
	create procedure sp_EliminarCompra(
		in pIdCompra int
		)
		begin
			delete from Compras where idCompra = pIdCompra;
		end //
delimiter ;

-- procedimientos para Facturas
delimiter //
	create procedure sp_AgregarFactura(
		in pFechaEmisionFactura date,
		in pTotalFactura decimal(10,2),
		in pMetodoPagoFactura enum('efectivo','tarjeta','transferencia'),
		in pClienteId int,
		in pEmpleadoId int
		)
		begin
			insert into Facturas(
				fechaEmisionFactura, totalFactura, metodoPagoFactura,
				clienteId, empleadoId
			)
			values(
				pFechaEmisionFactura, pTotalFactura, pMetodoPagoFactura,
				pClienteId, pEmpleadoId
			);
		end //
delimiter ;

delimiter //
	create procedure sp_ListarFacturas()
		begin
			select * from Facturas;
		end //
delimiter ;

delimiter //
	create procedure sp_ActualizarFactura(
		in pIdFactura int,
		in pFechaEmisionFactura date,
		in pTotalFactura decimal(10,2),
		in pMetodoPagoFactura enum('efectivo','tarjeta','transferencia'),
		in pClienteId int,
		in pEmpleadoId int
		)
		begin
			update Facturas
				set fechaEmisionFactura = pFechaEmisionFactura,
					totalFactura        = pTotalFactura,
					metodoPagoFactura   = pMetodoPagoFactura,
					clienteId           = pClienteId,
					empleadoId          = pEmpleadoId
			where idFactura = pIdFactura;
		end //
delimiter ;

delimiter //
	create procedure sp_EliminarFactura(
		in pIdFactura int
		)
		begin
			delete from Facturas where idFactura = pIdFactura;
		end //
delimiter ;

-- procedimientos para Citas
delimiter //
	create procedure sp_AgregarCita(
        in Fechacita date,
        in horacita time,
        in pMotivoCita varchar(255),
		in pMascotaId int,
		in pVeterinarioId int,
		in pEstadoCita enum('pendiente','confirmada','cancelada')
		)
		begin
			insert into Citas(
				fechaCita, horaCita, motivoCita,
				mascotaId, veterinarioId, estadoCita
			)
			values(
				Fechacita, horacita, pMotivoCita,
				pMascotaId, pVeterinarioId, pEstadoCita
			);
		end //
delimiter ;

delimiter //
	create procedure sp_ListarCitas()
		begin
			select * from Citas;
		end //
delimiter ;

delimiter //
	create procedure sp_ActualizarCita(
		in pIdCita int,
		in pFechaCita date,
		in pHoraCita time,
		in pMotivoCita varchar(255),
		in pMascotaId int,
		in pVeterinarioId int,
		in pEstadoCita enum('pendiente','confirmada','cancelada')
		)
		begin
			update Citas
				set fechaCita = pFechaCita,
					horaCita = pHoraCita,
					motivoCita = pMotivoCita,
					mascotaId = pMascotaId,
					veterinarioId = pVeterinarioId,
					estadoCita = pEstadoCita
			where idCita = pIdCita;
		end //
delimiter ;

delimiter //
	create procedure sp_EliminarCita(
		in pIdCita int)
		begin
			delete from Citas where idCita = pIdCita;
		end //
delimiter ;
-- Tabla de auditoría específica para clientes

delimiter ;
CALL sp_AgregarCliente('Carlos', 'López', '55551234', 'Zona 1', 'carlos@mail.com', '2024-06-01');
CALL sp_AgregarCliente('Ana', 'Martínez', '55552345', 'Zona 10', 'ana@mail.com', '2024-06-02');
CALL sp_AgregarCliente('Luis', 'Gómez', '55553456', 'Zona 5', 'luis@mail.com', '2024-06-03');
CALL sp_AgregarCliente('Sofía', 'Ramírez', '55554567', 'Zona 12', 'sofia@mail.com', '2024-06-04');
CALL sp_AgregarCliente('Diego', 'Hernández', '55555678', 'Zona 7', 'diego@mail.com', '2024-06-05');

CALL sp_AgregarEmpleado('Mario', 'Reyes', 'Administrador', '55556789', 'mario@empresa.com');
CALL sp_AgregarEmpleado('Lucía', 'Pérez', 'Recepcionista', '55557890', 'lucia@empresa.com');
CALL sp_AgregarEmpleado('Andrés', 'Cano', 'Asistente', '55558901', 'andres@empresa.com');
CALL sp_AgregarEmpleado('Camila', 'Ortiz', 'Veterinaria', '55559012', 'camila@empresa.com');
CALL sp_AgregarEmpleado('Pedro', 'Jiménez', 'Auxiliar', '55550123', 'pedro@empresa.com');

CALL sp_AgregarProveedor('VetDistribuciones', 'Zona 1', '55550234', 'contacto@vetd.com');
CALL sp_AgregarProveedor('MedicAnimal', 'Zona 4', '55550345', 'ventas@medicanimal.com');
CALL sp_AgregarProveedor('BioPet', 'Zona 9', '55550456', 'info@biopet.com');
CALL sp_AgregarProveedor('DistribuVet', 'Zona 11', '55550567', 'admin@distribuvet.com');
CALL sp_AgregarProveedor('AnimalFarm', 'Zona 6', '55550678', 'soporte@animalfarm.com');

CALL sp_AgregarVeterinario('Diana', 'Cruz', 'Cirugía', '55550789', 'diana@vet.com', '2024-04-01', 'activo');
CALL sp_AgregarVeterinario('José', 'Morales', 'Dermatología', '55550890', 'jose@vet.com', '2024-04-02', 'activo');
CALL sp_AgregarVeterinario('Claudia', 'Méndez', 'Oncología', '55550901', 'claudia@vet.com', '2024-04-03', 'activo');
CALL sp_AgregarVeterinario('Fernando', 'León', 'General', '55551012', 'fernando@vet.com', '2024-04-04', 'activo');
CALL sp_AgregarVeterinario('Rosa', 'Navarro', 'Oftalmología', '55551123', 'rosa@vet.com', '2024-04-05', 'activo');

CALL sp_AgregarMascota('Toby', 'Perro', 'Labrador', 'Macho', '2020-01-01', 'Negro', 25.0, 1);
CALL sp_AgregarMascota('Mia', 'Gato', 'Siamés', 'Hembra', '2021-02-02', 'Blanco', 5.5, 2);
CALL sp_AgregarMascota('Rocky', 'Perro', 'Pitbull', 'Macho', '2019-03-03', 'Gris', 30.0, 3);
CALL sp_AgregarMascota('Luna', 'Gato', 'Angora', 'Hembra', '2022-04-04', 'Café', 4.8, 4);
CALL sp_AgregarMascota('Max', 'Perro', 'Pastor Alemán', 'Macho', '2018-05-05', 'Marrón', 35.0, 5);

CALL sp_AgregarConsulta('2024-06-01 10:00:00', 'Dolor estomacal', 'Gastritis', 'Revisar dieta', 1, 1);
CALL sp_AgregarConsulta('2024-06-02 11:00:00', 'Herida en pata', 'Corte superficial', 'Aplicar antibiótico', 2, 2);
CALL sp_AgregarConsulta('2024-06-03 12:00:00', 'Vómitos', 'Indigestión', 'Evitar grasas', 3, 3);
CALL sp_AgregarConsulta('2024-06-04 13:00:00', 'Alergia', 'Dermatitis', 'Baño especial', 4, 4);
CALL sp_AgregarConsulta('2024-06-05 14:00:00', 'Ojos rojos', 'Conjuntivitis', 'Colirio', 5, 5);

CALL sp_AgregarMedicamento('Amoxicilina', 'Antibiótico de amplio espectro', 50, 12.50, '2025-12-31', 1);
CALL sp_AgregarMedicamento('Metronidazol', 'Antiparasitario', 40, 10.00, '2025-11-30', 2);
CALL sp_AgregarMedicamento('Prednisolona', 'Antiinflamatorio', 30, 8.00, '2025-10-31', 3);
CALL sp_AgregarMedicamento('Ketoprofeno', 'Analgésico', 60, 15.00, '2025-09-30', 4);
CALL sp_AgregarMedicamento('Enrofloxacina', 'Antibiótico', 25, 20.00, '2025-08-31', 5);

CALL sp_AgregarReceta('1 tableta', 'cada 12h', 5, 'Con comida', 1, 1);
CALL sp_AgregarReceta('2 ml', 'cada 24h', 3, 'Vía oral', 2, 2);
CALL sp_AgregarReceta('1 dosis', 'cada 8h', 7, 'No en ayunas', 3, 3);
CALL sp_AgregarReceta('5 gotas', 'cada 6h', 10, 'En ambos ojos', 4, 4);
CALL sp_AgregarReceta('1 inyección', 'cada 48h', 2, 'Vía subcutánea', 5, 5);

CALL sp_AgregarTratamiento('Tratamiento para gastritis', '2024-06-01', '2024-06-05', 'Amoxicilina, dieta blanda', 1);
CALL sp_AgregarTratamiento('Tratamiento herida', '2024-06-02', '2024-06-06', 'Antibióticos tópicos', 2);
CALL sp_AgregarTratamiento('Tratamiento digestivo', '2024-06-03', '2024-06-07', 'Evitar comida chatarra', 3);
CALL sp_AgregarTratamiento('Tratamiento dermatitis', '2024-06-04', '2024-06-08', 'Baños con shampoo especial', 4);
CALL sp_AgregarTratamiento('Tratamiento ocular', '2024-06-05', '2024-06-09', 'Aplicar gotas', 5);

CALL sp_AgregarVacuna('Rabia', 'Previene la rabia', '1 dosis', 12);
CALL sp_AgregarVacuna('Parvovirus', 'Previene parvovirus canino', '1 dosis', 6);
CALL sp_AgregarVacuna('Moquillo', 'Previene moquillo canino', '1 dosis', 12);
CALL sp_AgregarVacuna('Hepatitis', 'Previene hepatitis infecciosa', '1 dosis', 12);
CALL sp_AgregarVacuna('Leptospirosis', 'Previene leptospirosis', '1 dosis', 12);

CALL sp_AgregarVacunacion('2024-06-01', 'Sin reacciones adversas', 1, 1,1);
CALL sp_AgregarVacunacion('2024-06-02', 'Ligera fiebre', 2, 2,2);
CALL sp_AgregarVacunacion('2024-06-03', 'Normal', 3, 3,3);
CALL sp_AgregarVacunacion('2024-06-04', 'Inflamación leve', 4, 4,4);
CALL sp_AgregarVacunacion('2024-06-05', 'Todo bien', 5, 5,5);

CALL sp_AgregarCompra('2024-05-01', 150.00,"asma", 1);
CALL sp_AgregarCompra('2024-05-02', 200.00,"asma", 2);
CALL sp_AgregarCompra('2024-05-03', 175.50,"asma", 3);
CALL sp_AgregarCompra('2024-05-04', 220.75,"asma", 4);
CALL sp_AgregarCompra('2024-05-05', 185.25,"asma", 5);

CALL sp_AgregarFactura('2024-06-01',100.00, 'efectivo', 1, 1);
CALL sp_AgregarFactura('2024-06-02', 80.00, 'efectivo', 2, 2);
CALL sp_AgregarFactura('2024-06-03',90.50, 'efectivo', 3, 3);
CALL sp_AgregarFactura('2024-06-04', 120.00, 'efectivo', 4, 4);
CALL sp_AgregarFactura('2024-06-05', 110.25, 'efectivo', 5, 5);

CALL sp_AgregarCita(
    '2025-06-01',
    '10:00:00',
    'Vacunación anual',
    1,
    2,
    'pendiente'
);

CALL sp_AgregarCita(
    '2025-06-02',
    '11:30:00',
        'Revisión por tos',
    2,
    1,
    'confirmada'
);

CALL sp_AgregarCita(
    '2025-06-03',
    '09:00:00',
        'Chequeo post-operatorio',
    3,
    3,
    'pendiente'
);

CALL sp_AgregarCita(
    '2025-06-04',
    '15:00:00',
        'Consulta dermatológica',
    4,
    2,
    'cancelada'
);

CALL sp_AgregarCita(
    '2025-06-05',
    '13:45:00',
        'Control de peso',
    5,
    1,
    'confirmada'
);

select * from auditoria_clientes;
call sp_ListarCitas();
call sp_ListarClientes();
call sp_ListarCompras();
call sp_ListarConsultas();
call sp_ListarEmpleados();
call sp_ListarFacturas();
call sp_ListarMascotas();
call sp_ListarMedicamentos();
call sp_ListarProveedores();
call sp_ListarRecetas();
call sp_ListarTratamientos();
call sp_ListarVacunaciones();
call sp_ListarVacunas();
call sp_ListarVeterinarios();