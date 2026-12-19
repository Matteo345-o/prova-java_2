package database.Service;

import database.persistence.models.Servizio;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;

@ApplicationScoped
public class ExcelService {
    @Inject
    ServizioService servizioService;

    public byte[] esportaPresenti()throws IOException {
        //  XSSFWorkbook workbook crea una variabile chiamata workbook, che conterrà il file Excel
        //  new XSSFWorkbook() crea un file Excel nuovo e vuoto, in memoria.
        XSSFWorkbook workbook = new XSSFWorkbook();
        Sheet foglio = workbook.createSheet("Presenti");

    Row intestazione = foglio.createRow(0);
    intestazione.createCell(0).setCellValue("Targa");
    intestazione.createCell(1).setCellValue("Nome");
    intestazione.createCell(2).setCellValue("Cognome");
    intestazione.createCell(3).setCellValue("Ingresso");
    intestazione.createCell(4).setCellValue("Stato");
    intestazione.createCell(5).setCellValue("Inizio lavorazione");
    intestazione.createCell(6).setCellValue("Fine lavorazione");
    intestazione.createCell(7).setCellValue("Ritiro");

    List<Servizio> presenti = servizioService.getPresenti();
    int riga = 1;
    for (Servizio s : presenti) {
            Row r = foglio.createRow(riga);
            r.createCell(0).setCellValue(s.veicolo.targa);
            r.createCell(1).setCellValue(s.veicolo.proprietario.nome);
            r.createCell(2).setCellValue(s.veicolo.proprietario.cognome);
            r.createCell(3).setCellValue(s.dataIngresso.toString());
            r.createCell(4).setCellValue(s.stato);
            if (s.dataInizioLavorazione != null) {
                r.createCell(5).setCellValue(s.dataInizioLavorazione.toString());
            }
            if(s.dataFineLavorazione != null) {
                r.createCell(6).setCellValue(s.dataFineLavorazione.toString());
            }
            if(s.dataRitiro != null) {
                r.createCell(7).setCellValue(s.dataRitiro.toString());
            }
            riga++;
        }
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        workbook.write(out);
        workbook.close();
        return out.toByteArray();

    }
}
