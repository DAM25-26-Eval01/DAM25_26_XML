package com.dam.ficheros;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.stream.Stream;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import com.dam.vo.Videojuego;

public class Fichero {

	public static ArrayList<Videojuego> leerCSV(String ruta) throws IOException {

		Path fichero = Paths.get(ruta);
		BufferedReader br = Files.newBufferedReader(fichero);
		ArrayList<Videojuego> videojuegos = new ArrayList<Videojuego>();

		Stream<String> lineas = br.lines();
		lineas.forEach(linea -> {
			String[] valores = linea.split(",");
			//valores[0] = título; valores[1] = compañía; valores[2] = año
			videojuegos.add(new Videojuego(valores[0], valores[1], Integer.parseInt(valores[2])));
		});

		return videojuegos;
	}

	public static void escribirXML(ArrayList<Videojuego> listaVideojuegos, String destino) throws ParserConfigurationException, TransformerException {

		DocumentBuilderFactory factoria = DocumentBuilderFactory.newInstance();
		DocumentBuilder db = factoria.newDocumentBuilder();
		Document documento = db.newDocument();

		Element videojuegos = documento.createElement("Videojuegos");
		documento.appendChild(videojuegos);

		for (Videojuego v: listaVideojuegos) {
			Element videojuego = documento.createElement("Videojuego");
			videojuegos.appendChild(videojuego);

			Element titulo = documento.createElement("Titulo");
			titulo.setTextContent(v.getTitulo());
			videojuego.appendChild(titulo);

			Element companhia = documento.createElement("Companhia");
			companhia.setTextContent(v.getCompanhia());
			videojuego.appendChild(companhia);

			Element anho = documento.createElement("Anho");
			anho.setTextContent(String.valueOf(v.getAnho()));
			videojuego.appendChild(anho);
		}

		TransformerFactory tf = TransformerFactory.newInstance();
		Transformer transformer = tf.newTransformer();
		DOMSource dom = new DOMSource(documento);
		StreamResult fichero = new StreamResult(new File(destino));
		transformer.transform(dom, fichero);


	}

	public static void leerXML(String rutaXML) throws ParserConfigurationException, FileNotFoundException, SAXException, IOException {

		DocumentBuilderFactory factoria = DocumentBuilderFactory.newInstance();
		DocumentBuilder db = factoria.newDocumentBuilder();
		Document documento = db.parse(new FileInputStream(rutaXML));

		NodeList titulos = documento.getElementsByTagName("Titulo");
		NodeList compañias = documento.getElementsByTagName("Companhia");
		NodeList años = documento.getElementsByTagName("Anho");

		for (int i=0; i<titulos.getLength(); i++) {
			System.out.println(titulos.item(i).getTextContent() + 
					"," + compañias.item(i).getTextContent() + 
					"," + años.item(i).getTextContent());
		}
	}

}
