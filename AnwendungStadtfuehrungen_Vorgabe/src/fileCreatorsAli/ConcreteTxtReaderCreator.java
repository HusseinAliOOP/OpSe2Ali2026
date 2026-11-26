package fileCreatorsAli;

import java.io.IOException;

public class ConcreteTxtReaderCreator extends ReaderCreatorAli {

	@Override
	public ReaderProductAli factoryMethod() throws IOException {
		return new ConcreteTxtReaderProduct();
	}
}
