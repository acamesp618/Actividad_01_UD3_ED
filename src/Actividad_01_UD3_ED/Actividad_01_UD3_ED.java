/*
 * 09/12/2025. Primera ejecución del proyecto. Satisfactoria.
 * Lee correctamente los carácteres del archivo
 * 09/12/2025. Segunda ejecución del proyecto. Satisfactoria.
 * Lee correctamente los carácteres del archivo tras el cambio de las variables.
 */
package Actividad_01_UD3_ED;

import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

/**
 *
 * @author ana
 */
public class Actividad_01_UD3_ED 
{
    private static byte[] intermedio = new byte[1000];
    private static String nombreArchivo = "fichero.dat"; /* Es el archivo que usará para leer */
    private static FileInputStream entradaArchivo = null;
    private static BufferedInputStream entradaIntermedio = null;

    public static void inicializateFiles() throws FileNotFoundException
    {
        entradaArchivo = new FileInputStream(nombreArchivo);
        entradaIntermedio = new BufferedInputStream(entradaArchivo);
    }
    
    public static int showFileText() throws IOException
    {
        int totalLeido = 0;
        int vecesLeido = 0;
        while((vecesLeido = entradaArchivo.read(intermedio)) != -1) 
        {
            System.out.println(new String(intermedio));
            totalLeido += vecesLeido;
        }
        
        return totalLeido;
    }
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) 
    {        
        try 
        {
            inicializateFiles();
            
            int total = showFileText();           

            System.out.println("\nLeídos " + total + " bytes");
        }
        catch(IOException ex) 
        {
            System.out.println("Error -> " + ex.toString());                
        }
        finally 
        {
            try 
            {
                if( entradaIntermedio != null && entradaArchivo != null )
                {
                    entradaArchivo.close();
                    entradaIntermedio.close();
                }                
            } 
            catch (IOException ex) 
            {
                System.out.println("Error al cerrar el fichero -> " + ex.toString());
            }
        }
    }
    
}
