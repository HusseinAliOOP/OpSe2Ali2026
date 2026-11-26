package fileCreatorsAli;

import java.io.IOException;

public class ConcreteCsvReaderCreator extends ReaderCreatorAli {

	@Override
	public ReaderProductAli factoryMethod() throws IOException {
		return new ConcreteCsvReaderProduct();
	}
}
