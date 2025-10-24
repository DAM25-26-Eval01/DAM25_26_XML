import java.io.IOException;
import java.util.ArrayList;

import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.TransformerException;

import org.xml.sax.SAXException;

import com.dam.ficheros.Fichero;
import com.dam.vo.Videojuego;

public class Principal {
	
	public static void main(String[] args) throws IOException, ParserConfigurationException, TransformerException, SAXException {
		
		//Leer CSV
		ArrayList<Videojuego> listaJuegos = Fichero.leerCSV("D:\\PRUEBAS\\videojuegos.csv");
		//Escribir XML
		Fichero.escribirXML(listaJuegos, "D:\\PRUEBAS\\videojuegos.xml");
		//Leer el XML para mostrar por pantalla
		Fichero.leerXML("D:\\PRUEBAS\\videojuegos.xml");
		
	}
	
	

}
