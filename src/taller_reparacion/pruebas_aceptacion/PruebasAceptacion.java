package taller_reparacion.pruebas_aceptacion;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;

import taller_reparacion.*;

public class PruebasAceptacion {

    public static void prueba1(){

        try {
            Taller taller = new Taller (); 

            Cliente cliente= taller.crearCliente(30, "Christian", "Christian@gmail.com");
            Tecnico tecnico = taller.crearTecnico(7492, "Lucas");
            Repuesto repuesto = taller.crearRepuesto(50, "Pantalla LED", new BigDecimal("7500"), 5);
            Equipo equipo = new Equipo(7000, "HP", "XCX-12");
            ReparacionEstandar modalidadEstandar = new ReparacionEstandar();

            Orden orden = taller.crearOrden(40 , cliente, tecnico, equipo, "La pantalla no se ve bien", modalidadEstandar);

            ArrayList<DetallePresupuesto> detalle = new ArrayList<>();
            detalle.add(new DetallePresupuesto(repuesto, 2));

            orden.emitirPresupuesto(50, detalle, LocalDate.of(2027, 12, 18));

            orden.aprobarOrden(LocalDate.of(2027, 12, 18));

            System.out.println("-------------REPUESTO---------------");
            System.out.println(repuesto.toString());
            System.out.println("--------------ORDEN--------------");
            System.out.println(orden.toString());
            System.out.println("-----------------------------");

            orden.entregarOrden(LocalDate.of(2027, 12, 18));

            System.out.println("------------REPUESTO-------------");
            System.out.println(repuesto.toString());
            System.out.println("-----------ORDEN------------");
            System.out.println(orden.toString());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void prueba2(){
        try {
            Taller taller = new Taller (); 

            Cliente cliente= taller.crearCliente(30, "Christian", "Christian@gmail.com");
            Tecnico tecnico = taller.crearTecnico(7492, "Lucas");
            Repuesto repuesto = taller.crearRepuesto(50, "Pantalla LED", new BigDecimal("7500"), 5);
            Equipo equipo = new Equipo(7000, "HP", "XCX-12");
            ReparacionGarantia modalidadGarantia = new ReparacionGarantia("XCB231-24");

            Orden orden = taller.crearOrden(40, cliente, tecnico, equipo, "La pantalla no se ve bien", modalidadGarantia);

            ArrayList<DetallePresupuesto> detalle = new ArrayList<>();
            detalle.add(new DetallePresupuesto(repuesto, 1));

            orden.emitirPresupuesto(50, detalle, LocalDate.of(2027, 12, 18));

            orden.aprobarOrden(LocalDate.of(2027, 12, 18));

            System.out.println("-------------REPUESTO---------------");
            System.out.println(repuesto.toString());
            System.out.println("--------------ORDEN--------------");
            System.out.println(orden.toString());
            System.out.println("-----------------------------");

            //CAPTURA ERROR DE REPARACION GARANTIA SIN COMPROBANTE
            System.out.println("VERIFICACION DE ERROR - GARANTIA SIN COMPROBANTE: ");
            ReparacionGarantia modalidadGarantia2 = new ReparacionGarantia("");
            Orden orden2 = taller.crearOrden(1, cliente, tecnico, equipo, "La pantalla no se ve bien", modalidadGarantia2);

            System.out.println("--------------ORDEN--------------");
            System.out.println(orden2.toString());
            System.out.println("-----------------------------");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        
    }

    public static void prueba3(){
        try {
            Taller taller = new Taller (); 

            Cliente cliente= taller.crearCliente(30, "Christian", "Christian@gmail.com");
            Tecnico tecnico = taller.crearTecnico(7492, "Lucas");
            Repuesto repuesto = taller.crearRepuesto(50, "Pantalla LED", new BigDecimal("7500"), 5);
            Equipo equipo = new Equipo(7000, "HP", "XCX-12");
            ReparacionEstandar modalidadEstandar = new ReparacionEstandar();

            Orden orden = taller.crearOrden(40, cliente, tecnico, equipo, "La pantalla no se ve bien", modalidadEstandar);

            ArrayList<DetallePresupuesto> detalle = new ArrayList<>();
            detalle.add(new DetallePresupuesto(repuesto, 1));

            orden.emitirPresupuesto(50, detalle, LocalDate.of(2027, 12, 18));

            //MOSTRAR ORDEN
            System.out.println("--------------ORDEN--------------");
            System.out.println(orden.toString());
            System.out.println("-----------------------------");

            //CAMBIO DE PRECIO - MANTIENE PRESUPUESTO ORIGINAL
            taller.modificarRepuesto(50, "Pantalla LED", new BigDecimal("9000"));

            System.out.println("Verificamos que el presupuesto mantiene su precio anterior despues del cambio.\n");
            System.out.println("-------------REPUESTO---------------");
            System.out.println(repuesto.toString());
            System.out.println("--------------ORDEN--------------");
            System.out.println(orden.toString());
            System.out.println("-----------------------------");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void prueba4(){
        try {
            Taller taller = new Taller (); 

            Cliente cliente= taller.crearCliente(30, "Christian", "Christian@gmail.com");
            Tecnico tecnico = taller.crearTecnico(7492, "Lucas");
            Repuesto repuesto = taller.crearRepuesto(50, "Pantalla LED", new BigDecimal("7500"), 5);
            Equipo equipo = new Equipo(7000, "HP", "XCX-12");
            ReparacionEstandar modalidadEstandar = new ReparacionEstandar();

            Orden orden = taller.crearOrden(40, cliente, tecnico, equipo, "La pantalla no se ve bien", modalidadEstandar);

            ArrayList<DetallePresupuesto> detalle = new ArrayList<>();
            detalle.add(new DetallePresupuesto(repuesto, 6));

            orden.emitirPresupuesto(1, detalle, LocalDate.of(2027, 12, 18));
            
            System.out.println("Verificamos que nos deje presupuestar aunque no nos alcance el stock \n");
            System.out.println("--------------ORDEN--------------");
            System.out.println(orden.toString());
            System.out.println("-----------------------------\n");

            System.out.println("Aprobamos orden para que nos tire el error de falta de stock: ");

            try {
                orden.aprobarOrden(LocalDate.of(2027, 12, 18));
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
            
            System.out.println("\nVerificamos que la orden siga con estado PRESUPUESTADA y el stock siga en 5: ");
            System.out.println("--------------ORDEN--------------");
            System.out.println(orden.toString());
            System.out.println("-------------REPUESTO-------------");
            System.out.println(repuesto.toString());
            System.out.println("-----------------------------");

            //VERIFICAMOS EL MISMO ERROR CON UN PRESUPUESTOS CON VARIAS LINEAS DE REPUESTO. 
            System.out.println("\n Verificamos el mismo error pero con varios repuestos: ");

            Equipo equipo2 = new Equipo(2450, "LENOVO", "MC5-S");
            Orden orden2 = taller.crearOrden(60, cliente, tecnico, equipo2, "La pantalla no se ve bien y fallas en los componentes", modalidadEstandar);
            Repuesto repuesto2 = taller.crearRepuesto(60, "CABLE", new BigDecimal("5000"), 2);
            Repuesto repuesto3 = taller.crearRepuesto(61, "PLACA MADRE", new BigDecimal("15000"), 1);
            ArrayList<DetallePresupuesto> detalle2 = new ArrayList<>();
            detalle2.add(new DetallePresupuesto(repuesto, 2));
            detalle2.add(new DetallePresupuesto(repuesto2, 2));
            detalle2.add(new DetallePresupuesto(repuesto3, 2));

            orden2.emitirPresupuesto(1, detalle2, LocalDate.of(2027, 12, 18));

            //CHEQUEAMOS QUE TIRA ERROR POR FALTA DE STOCK DE LA PLACA MADRE
            System.out.println("Chequeamos que se captura el error por falta de stock de la placa madre:");
            try {
                orden2.aprobarOrden(LocalDate.of(2027, 12, 18));
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }

            //VERIFICAMOS QUE LOS REPUESTOS MANTIENEN EL STOCK:
            System.out.println("\nVerificamos que no se aprobó la orden y el stock de todos los repuestos se mantiene: ");
            System.out.println("--------------ORDEN--------------");
            System.out.println(orden2.toString());
            System.out.println("-----------------------------\n");    
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }      
    }

    public static void prueba5(){
        try {
            Taller taller = new Taller (); 

            Cliente cliente= taller.crearCliente(30, "Christian", "Christian@gmail.com");
            Tecnico tecnico = taller.crearTecnico(7492, "Lucas");
            Repuesto repuesto = taller.crearRepuesto(50, "Pantalla LED", new BigDecimal("7500"), 5);
            Equipo equipo = new Equipo(7000, "HP", "XCX-12");
            ReparacionGarantia modalidadGarantia = new ReparacionGarantia("XCB231-24");

            Orden orden = taller.crearOrden(40, cliente, tecnico, equipo, "La pantalla no se ve bien", modalidadGarantia);

            ArrayList<DetallePresupuesto> detalle = new ArrayList<>();
            detalle.add(new DetallePresupuesto(repuesto, 2));

            orden.emitirPresupuesto(50, detalle, LocalDate.of(2027, 12, 18));

            orden.aprobarOrden(LocalDate.of(2027, 12, 18));

            //Verificar que se descontaron 2 pantallas del stock
            System.out.println("\n Verificamos que se descontó el stock y quedó en 3: \n");
            System.out.println("-------------REPUESTO-------------");
            System.out.println(repuesto.toString());
            System.out.println("-----------------------------");

            //Cancelamos una orden y verificamos que se renueve el stock:
            System.out.println("\nSe cancela la orden y el stock vuelve a ser 5: ");

            MotivoCancelacion motivoCancelacion = MotivoCancelacion.FALTA_PAGO;
            taller.cancelarOrden(40, motivoCancelacion, LocalDate.of(2027, 12, 18));

            System.out.println("-------------REPUESTO-------------");
            System.out.println(repuesto.toString());
            System.out.println("-----------------------------");
            
            System.out.println("\n Verificamos que no nos deje cancelar dos veces una misma orden: ");
            try {
                orden.cancelarOrden(motivoCancelacion, LocalDate.of(2027, 12, 18));
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }

            System.out.println("\n Volvemos a mostrar que el stock quedó en 5: ");
            System.out.println("-------------REPUESTO-------------");
            System.out.println(repuesto.toString());
            System.out.println("-----------------------------");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void prueba6(){
        try {
            Taller taller = new Taller (); 

            Cliente cliente= taller.crearCliente(30, "Christian", "Christian@gmail.com");
            Tecnico tecnico = taller.crearTecnico(7492, "Lucas");
            Equipo equipo = new Equipo(7000, "HP", "XCX-12");
            ReparacionEstandar modalidadEstandar = new ReparacionEstandar();

            System.out.println("\nCreamos la orden con un equipo: ");
            Orden orden = taller.crearOrden(50, cliente, tecnico, equipo, "La pantalla no se ve bien", modalidadEstandar);

            System.out.println("--------------ORDEN--------------");
            System.out.println(orden.toString());
            System.out.println("-----------------------------\n");    


            //CREAMOS UNA NUEVA ORDEN CON EL MISMO EQUIPO

            System.out.println("Capturamos el error de un equipo no puede estar en 2 órdenes abiertas: ");
            try {
                Orden orden2 = taller.crearOrden(51, cliente, tecnico, equipo, "La pantalla no se ve bien y fallas en los componentes", modalidadEstandar);
                 
                System.out.println("--------------ORDEN--------------");
                System.out.println(orden2.toString());
                System.out.println("-----------------------------\n");    
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }

            System.out.println("\n Cancelamos la primer orden e ingresamos nuevamente la segunda con el mismo equipo:");
            
            MotivoCancelacion motivoCancelacion = MotivoCancelacion.OTRO;
            taller.cancelarOrden(50, motivoCancelacion, LocalDate.of(2027, 12, 18));

            System.out.println("--------------ORDEN--------------");
            System.out.println(orden.toString());
            System.out.println("-----------------------------\n");    

            Orden orden2 = taller.crearOrden(51, cliente, tecnico, equipo, "La pantalla no se ve bien y fallas en los componentes", modalidadEstandar);

            //VERIFICAMOS QUE SE CREO
            System.out.println("En este caso si se crea la nueva orden con el equipo anterior: ");

            System.out.println("--------------ORDEN--------------");
            System.out.println(orden2.toString());
            System.out.println("-----------------------------\n");    
           
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void prueba7(){
        try {
            Taller taller = new Taller (); 

            Cliente cliente= taller.crearCliente(30, "Christian", "Christian@gmail.com");
            Tecnico tecnico = taller.crearTecnico(7492, "Lucas");
            Repuesto repuesto = taller.crearRepuesto(50, "Pantalla LED", new BigDecimal("7500"), 5);
            Equipo equipo = new Equipo(7000, "HP", "XCX-12");
            ReparacionGarantia modalidadGarantia = new ReparacionGarantia("XCB231-24");

            Orden orden = taller.crearOrden(50, cliente, tecnico, equipo, "La pantalla no se ve bien", modalidadGarantia);

            ArrayList<DetallePresupuesto> detalle = new ArrayList<>();
            detalle.add(new DetallePresupuesto(repuesto, 1));

            orden.emitirPresupuesto(50, detalle, LocalDate.of(2027, 12, 18));

            System.out.println("Presupuestamos una orden: ");

            System.out.println("--------------ORDEN--------------");
            System.out.println(orden.toString());
            System.out.println("-----------------------------\n"); 

            //ENTREGAMOS UNA ORDEN PRESUPUESTADA Y NO VA A DEJAR
            System.out.println("Capturamos error de entrega de una orden PRESUPUESTADA: ");
            try {
                orden.entregarOrden(LocalDate.of(2027,12, 18));
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }

            //VERIFICAMOS QUE LAS FECHAS NO SEAN ANTERIORES A SU FECHA DE ESTADO ACTUAL
            
            System.out.println("\n Capturamos error de orden aprobada con fecha anterior a la fecha de su estado actual: ");

            try {
                orden.aprobarOrden(LocalDate.of(2026, 11, 20));
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }

            System.out.println("\n Y verificamos que la orden mantenga su estado PRESUPUESTADA y su stock en 5: ");

            System.out.println("--------------ORDEN--------------");
            System.out.println(orden.toString());
            System.out.println("-----------------------------\n"); 
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void prueba8(){
        try {
            Taller taller = new Taller (); 

            Cliente cliente= taller.crearCliente(30, "Christian", "Christian@gmail.com");
            Tecnico tecnico = taller.crearTecnico(7492, "Lucas");
            Repuesto repuesto = taller.crearRepuesto(50, "Pantalla LED", new BigDecimal("7500"), 5);
            Equipo equipo = new Equipo(7000, "HP", "XCX-12");
            ReparacionGarantia modalidadGarantia = new ReparacionGarantia("XCB231-24");

            Orden orden = taller.crearOrden(50, cliente, tecnico, equipo, "La pantalla no se ve bien", modalidadGarantia);

            ArrayList<DetallePresupuesto> detalle = new ArrayList<>();
            detalle.add(new DetallePresupuesto(repuesto, 1));

            //PRESUPUESTAMOS ORDEN
            orden.emitirPresupuesto(50, detalle, LocalDate.of(2027, 12, 18));

            System.out.println("\n Presupuestamos una orden: \n");

            System.out.println("--------------ORDEN--------------");
            System.out.println(orden.toString());
            System.out.println("-----------------------------\n"); 

            System.out.println("Damos de baja el repuesto que incluye la orden: ");

            taller.eliminarRepuesto(50);

            System.out.println("-------------REPUESTO-------------");
            System.out.println(repuesto.toString());
            System.out.println("-----------------------------");

            System.out.println("\n Capturamos el error de aprobar una orden con un repuesto inactivo: \n");
            try {
                orden.aprobarOrden(LocalDate.of(2027, 12, 18));
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }

            //VERIFICAMOS QUE LA ORDEN SIGA CONSULTABLE
            System.out.println("\n La orden sigue en estado presupuestada con sus datos originales: ");

            System.out.println("--------------ORDEN--------------");
            System.out.println(orden.toString());
            System.out.println("-----------------------------\n"); 

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
