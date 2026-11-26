
package fileCreatorsAli;

import java.io.IOException;

public abstract class ReaderProductAli {

	public abstract String[] leseAusDatei() throws IOException;

	public abstract void schliesseDatei() throws IOException;
}
