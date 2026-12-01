package edu.sistema.sigedef.classesProprias;

import java.io.ByteArrayOutputStream;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import com.lowagie.text.Document;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.Font;
import com.lowagie.text.Element;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

import edu.sistema.sigedef.denuncias.Denuncia;



@Component 
public class GeradorRelatorio {

    public byte[] gerarPDF(List<Denuncia> denuncias) throws Exception {

        ByteArrayOutputStream saida = new ByteArrayOutputStream();

        Document documento = new Document(PageSize.A3.rotate(), 20, 20, 25, 25);

        PdfWriter.getInstance(documento, saida);

        documento.open();

        // Título
        Font fonteTitulo = new Font(Font.HELVETICA, 18, Font.BOLD);

        Paragraph titulo = new Paragraph(
            "RELATÓRIO DE DENÚNCIAS - SIGEDEF",
            fonteTitulo
        );

        titulo.setAlignment(Element.ALIGN_CENTER);
        titulo.setSpacingAfter(20);

        documento.add(titulo);

        // Tabela com 16 colunas
        PdfPTable tabela = new PdfPTable(15);
        tabela.setWidthPercentage(100);

        // Cabeçalho
        String[] cabecalhos = {
            "Protocolo",
            "Bairro",
            "Cidade",
            "CEP",
            "Endereço",
            "Referência",
            "Tipo",
            "Descrição",
            "Anônimo",
            "Nome",
            "Telefone",
            "Data/Hora",
            "Situação",
            "Nível de risco",
            "Agente"
        };

        Font fonteCabecalho = new Font(Font.HELVETICA, 7, Font.BOLD);

        for (String cabecalho : cabecalhos) {
            PdfPCell celula = new PdfPCell(new Phrase(cabecalho, fonteCabecalho));
            celula.setHorizontalAlignment(Element.ALIGN_CENTER);
            celula.setPadding(4);
            tabela.addCell(celula);
        }

        // Dados das denúncias
        Font fonteDados = new Font(Font.HELVETICA, 6);

        DateTimeFormatter formatoData =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        for (Denuncia denuncia : denuncias) {


            String anonimo;

            if(denuncia.getAnonimo() == 0){
                anonimo = "Sim";
            }else{
                anonimo = "Não";
            }

            adicionarCelula(tabela, denuncia.getProtocolo(), fonteDados);
            adicionarCelula(tabela, denuncia.getBairro(), fonteDados);
            adicionarCelula(tabela, denuncia.getCidade(), fonteDados);
            adicionarCelula(tabela, denuncia.getCep(), fonteDados);
            adicionarCelula(tabela, denuncia.getEndereco(), fonteDados);
            adicionarCelula(tabela, denuncia.getPonto_referencia(), fonteDados);
            adicionarCelula(tabela, denuncia.getTipo_ocorrencia(), fonteDados);
            adicionarCelula(tabela, denuncia.getDescricao_denuncia(), fonteDados);
            adicionarCelula(tabela, anonimo, fonteDados);
            adicionarCelula(tabela, denuncia.getNome(), fonteDados);
            adicionarCelula(tabela, denuncia.getTelefone(), fonteDados);

            adicionarCelula(
                tabela,
                denuncia.getData_hora() == null
                    ? ""
                    : denuncia.getData_hora().format(formatoData),
                fonteDados
            );

            adicionarCelula(tabela, denuncia.getSituacao(), fonteDados);
            adicionarCelula(tabela, denuncia.getNivel_risco(), fonteDados);
            adicionarCelula(tabela, denuncia.getAgente() != null ? denuncia.getAgente().getNome() : "Não atribuído", fonteDados);
        }

        documento.add(tabela);

        documento.close();

        return saida.toByteArray();
    }

    private void adicionarCelula(
        PdfPTable tabela,
        Object valor,
        Font fonte
    ) {

        String texto = valor == null ? "-" : valor.toString();

        PdfPCell celula = new PdfPCell(new Phrase(texto, fonte));

        celula.setPadding(3);

        tabela.addCell(celula);
    }


}
