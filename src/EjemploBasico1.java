import java.io.File;
import java.io.IOException;

public class EjemploBasico1
{
    static void main(String[] args)
    {
        File miFichero = new File("mi_archivo.txt");

        try {
            if (miFichero.createNewFile()) //indica si el archivo fue creado
            {
                System.out.println("Fichero creado: " + miFichero.getName());
            } else
                System.out.println("El fichero ya existe");
        }
        catch (IOException e)
        {
            System.out.println("Error al crear el fichero " + e.getMessage());
        }
    }
}