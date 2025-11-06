import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.InputMismatchException;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class TheClinicDriver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int choice = 0;
		int yN = 0;	
		int average = 0;
		int count=0;
		HeapPriQ<Integer> listaPrioridad = new HeapPriQ<Integer>(100);
		HeapPriQ<Integer> listaSalida = new HeapPriQ<Integer>(100);
		Scanner input = new Scanner(System.in);
		
		try
		{
			Scanner file = new Scanner(new File("C:\\Users\\Elianny\\Documents\\Eclipse Java\\TheClinic\\src\\WaitList"));				
			while (file.hasNextLine())
			{
				String stringRead = file.nextLine();			
				Scanner parse = new Scanner ( stringRead );							
				parse.useDelimiter("\\s+");				
				try
				{		
					String name = parse.next();
					String lastName = parse.next();
					String fullName = name + " " + lastName; // full name ya todo junto en una variable
					int year = parse.nextInt();
					int month = parse.nextInt();
					int day = parse.nextInt();
					 // fecha de nacimiento
					String phoneNum = parse.next();
					String address = parse.next();
					String reazonOfVisit = parse.next();
					String iD = parse.next();
																
					Patient tempPatient = new Patient(fullName, LocalDate.of(year, month, day), phoneNum, address, reazonOfVisit, iD, LocalDate.now(), LocalTime.now(), LocalTime.of(0, 0) );
					listaPrioridad.enqueue(tempPatient);
				}
				catch ( InputMismatchException ime)
				{
						System.err.println("Error in record: " + stringRead + "; record ignored");
				}
				catch (NoSuchElementException nsee) 
				{		           
		            System.err.println("Faltan datos en el registro: " + stringRead + "; registro ignorado");
		        }
				finally 
				{
		            parse.close();
		        }				
			}
			
			file.close();
		}			
		catch ( FileNotFoundException fnfe )
		{
			System.err.println("Unable to find the file.");
		}			
		catch ( Exception ioe )
		{
			ioe.printStackTrace();
		}
		
		do
		{
			
			System.out.println("Bienvenidos al sistema tecnologico de control de pacientes de la clinica K.");
			System.out.println("Menu:");						
			System.out.println("1. Ver la lista de espera de los pacientes en lista. ");//con su edad y toda su info y hora de llegada
			System.out.println("2. Ver la lista de pacientes atendidos.");//nombre y hora 
			System.out.println("3. Buscar paciente por ID.");
			System.out.println("4. Procesar paciente."); //agregar paciente a la cola, agregar a lista
			System.out.println("5. Marcar paciente como atendido."); // hacer dequeue al que siga en la fila
			System.out.println("6. Reportes: Promedio de tiempo de esperas y lista de pacientes atendidos.");
			//lista de el orden en que se atendieron los pacientes 
			//incluyendo un promedio del tiempo de espera.
			System.out.println("*Para elegir alguna opcion del menu debe escribir el numero de la opcion*");
			choice = input.nextInt();
			
			switch(choice)
			{
			case 1:
			{
				System.out.println("Lista de espera:\n");
				System.out.println(listaPrioridad.toString());
			}
				break;
			case 2:
			{
				System.out.println("Lista de pacientes atendidos:\n");
				System.out.println(listaSalida.toString());
			}
				break;
			case 3:
			{
				System.out.println("Ingrese el ID del paciente que desea encontrar:");
				String id = input.next();
				System.out.println(listaPrioridad.foundID(id));     
			}
				break;
			case 4:
			{
				System.out.println("Incerte el nombre:");
				String name = input.next();
				System.out.println("Incerte el apellido:");
				String lastName = input.next();
				String fullName = name + " " + lastName;
				System.out.println("Incerte el año de nacimiento:");
				int year = input.nextInt();
				System.out.println("Incerte el mes de nacimiento:");
				int month = input.nextInt();
				System.out.println("Incerte el dia de nacimiento:");
				int day = input.nextInt();
				System.out.println("Incerte el numero de telefono:");
				String phoneNum = input.next();
				System.out.println("Incerte la direccion postal:");
				String adres = input.next();
				System.out.println("Incerte el motivo de su visita:");
				String motivo = input.next();
				System.out.println("Incerte su ID:");
				String id = input.next();
				Patient tempPatient = new Patient(fullName, LocalDate.of(year, month, day), phoneNum, adres, motivo, id, LocalDate.now(), LocalTime.now(), LocalTime.of(0, 0));
				listaPrioridad.enqueue(tempPatient);
				System.out.println("Paciente agregado a la fila efectivamente.");
				System.out.println("");
				
				String rutaArchivo = "C:\\Users\\Elianny\\Documents\\Eclipse Java\\TheClinic\\src\\WaitList";
		        
		        // Contenido para archivo
		        String contenido = name + " "+fullName + " "+year+ " "+ month+ " "+ day+ " "+ phoneNum+ " "+ adres+ " "+ motivo+ " "+ id+ " Fecha: "+LocalDate.now()+ " Hora:"+LocalTime.now();

		        try {
		            // Crear FileWriter en modo append (agregar) o sobrescribir
		            FileWriter escritorArchivo = new FileWriter(rutaArchivo, true); // true para agregar, false para sobrescribir
		            BufferedWriter buffer = new BufferedWriter(escritorArchivo);

		            // Escribir en el archivo
		            buffer.write(contenido);
		            buffer.newLine(); // Agregar una nueva línea si deseas que el siguiente contenido esté en otra línea

		            // Cerrar los recursos
		            buffer.close();
		            escritorArchivo.close();

		            System.out.println("Información escrita en el archivo con éxito.");
		        } catch (IOException e) {
		            System.out.println("Ocurrió un error al escribir en el archivo.");
		            e.printStackTrace();
		        }
				
				
				
			}
				break;
			case 5:
			{
				
				String rutaArchivo = "C:\\Users\\Elianny\\Documents\\Eclipse Java\\TheClinic\\src\\PacientesAtendidos";
		        
		        // Contenido para archivo
				Patient tempPatient = new Patient(listaPrioridad.dequeue());
				tempPatient.setLeaveTime(LocalTime.now());
				listaSalida.enqueue(tempPatient);
				int hour = tempPatient.getArrivalTime().getHour() - tempPatient.getLeaveTime().getHour();
				int minute = tempPatient.getArrivalTime().getMinute() - tempPatient.getLeaveTime().getMinute();
				if (hour <0)
				{
					hour = hour*-1;
				}
				if (minute <0)
				{
					minute = minute*-1;
				}
				
				average =(hour * 60)+ minute + average;
				count = count +1;
				average = average / count;
		        String contenido = tempPatient.toString(); 
		        String contenido2 = "Tiempo de espera " + LocalTime.of(hour, minute) + ". Average time at the moment is: " + average + " minutes.";
		        try {
		            // Crear FileWriter en modo append (agregar) o sobrescribir
		            FileWriter escritorArchivo = new FileWriter(rutaArchivo, true); // true para agregar, false para sobrescribir
		            BufferedWriter buffer = new BufferedWriter(escritorArchivo);

		            // Escribir en el archivo
		            buffer.write(contenido);
		            buffer.newLine(); 
		            buffer.write(contenido2);
		            buffer.newLine(); 
		            
		            // cerrar
		            buffer.close();
		            escritorArchivo.close();

		            System.out.println("Paciente agregado a la lista de salida con éxito.");
		        } catch (IOException e) {
		            System.out.println("Ocurrió un error al escribir en el archivo.");
		            e.printStackTrace();
		        }
			}
				break;
			case 6:
			{
				String rutaArchivo = "C:\\Users\\Elianny\\Documents\\Eclipse Java\\TheClinic\\src\\PacientesAtendidos";

		        try {
		            // Crear Scanner para leer el archivo
		            File archivo = new File(rutaArchivo);
		            Scanner lector = new Scanner(archivo);

		            // Leer el archivo línea por línea e imprimir
		            while (lector.hasNextLine()) {
		                String linea = lector.nextLine();
		                System.out.println(linea);
		            }

		            // Cerrar el Scanner
		            lector.close();
		        } catch (IOException e) {
		            System.out.println("Ocurrió un error al leer el archivo.");
		            e.printStackTrace();
		        }
			}
				break;
				
			default:	
			{
				System.out.println("Debe elegir una categoria del 1 al 6.");
				System.out.println();
			}
			}
			System.out.println("Si desea volver al inicio presione '1', para cerrar presione '0'");
			yN = input.nextInt();
		}while (yN == 1 );
	}

}
