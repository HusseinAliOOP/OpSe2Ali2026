package business;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

import fileCreatorsAli.ConcreteCsvReaderCreator;
import fileCreatorsAli.ConcreteTxtReaderCreator;
import fileCreatorsAli.ReaderCreatorAli;
import fileCreatorsAli.ReaderProductAli;

public class VolkshochschulkursModel {
	Volkshochschulkurs volkshochschulkurs;


	public Volkshochschulkurs getVolkshochschulkurs() {
		return volkshochschulkurs;
	}

	public void setVolkshochschulkurs(Volkshochschulkurs volkshochschulkurs) {
		this.volkshochschulkurs = volkshochschulkurs;
	}

	public void leseVolkshochschulkursAusCsvDatei() throws IOException{
		ReaderCreatorAli readerCreator = new ConcreteCsvReaderCreator();
		ReaderProductAli reader = readerCreator.factoryMethod();
		String[] zeile = reader.leseAusDatei();
		this.volkshochschulkurs = new Volkshochschulkurs(zeile[0],
			Integer.parseInt(zeile[1]),
			zeile[2],
			Float.parseFloat(zeile[3]),
			zeile[4].split("_"));
		reader.schliesseDatei();
	}

	public void leseVolkshochschulkursAusTxtDatei() throws IOException{
		ReaderCreatorAli readerCreator = new ConcreteTxtReaderCreator();
		ReaderProductAli reader = readerCreator.factoryMethod();
		String[] zeile = reader.leseAusDatei();
		this.volkshochschulkurs = new Volkshochschulkurs(zeile[0],
			Integer.parseInt(zeile[1]),
			zeile[2],
			Float.parseFloat(zeile[3]),
			zeile[4].split("_"));
		reader.schliesseDatei();
	}

	public void schreibeVolkshochschulkursnInCsvDatei() throws IOException{
		BufferedWriter aus
			= new BufferedWriter(new FileWriter("VolkshochschulkurseAusgabe.csv", true));
		aus.write(volkshochschulkurs.gibVolkshochschulkursZurueck(';'));
		aus.close();

	}

}
