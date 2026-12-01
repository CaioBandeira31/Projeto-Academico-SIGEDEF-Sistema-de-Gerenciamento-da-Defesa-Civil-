package edu.sistema.sigedef.denuncias;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import edu.sistema.sigedef.Adm.Usuario;
import edu.sistema.sigedef.Adm.UsuarioRepository;
import edu.sistema.sigedef.classesProprias.GeradorRelatorio;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.beans.factory.annotation.Autowired;






@Controller 
public class DenunciaController {
    @Autowired
    DenunciaRepository repoDenuncia;

    @Autowired
    UsuarioRepository repoUsuario;


    @GetMapping("gestao-denuncias")
        public String gestaoDenuncias(@RequestParam(required = false) String protocolo, @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dataInicio, @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dataFim, @RequestParam(required = false) String situacao, @RequestParam(required = false) String nivelRisco, @RequestParam(required = false) String tipoOcorrencia, Model container) {List<Denuncia> denuncias;
        if (protocolo != null && !protocolo.isBlank()){
        denuncias = repoDenuncia.buscarListaProtocolo(protocolo);
        } 
        else if (dataInicio != null ||dataFim != null ||(situacao != null && !situacao.isBlank())|| (nivelRisco != null && !nivelRisco.isBlank()) || (tipoOcorrencia != null && !tipoOcorrencia.isBlank())){
        LocalDateTime inicio = dataInicio != null ? dataInicio.atStartOfDay() : null;
        LocalDateTime fim = dataFim != null ? dataFim.plusDays(1).atStartOfDay() : null;
        denuncias = repoDenuncia.buscarPorFiltros(inicio, fim, situacao, nivelRisco, tipoOcorrencia);
        }
        else{
        denuncias = repoDenuncia.listarDenuncias();
        }

        container.addAttribute("total", repoDenuncia.Count());
        container.addAttribute("analise", repoDenuncia.countAnalise());
        container.addAttribute("andamento", repoDenuncia.countAndamento());
        container.addAttribute("resolvida", repoDenuncia.countResolvidas());
        container.addAttribute("denuncias", denuncias);
        container.addAttribute("paginaAtual", "denuncias");
    return "denuncia/pagina-gestao-denuncias.html";
    }

// salvando a denuncia
    @PostMapping("salvar-denuncia")
    public String salvarDenuncia(@RequestParam String endereco,@RequestParam String bairro,@RequestParam String cidade,@RequestParam String cep, @RequestParam String ponto_referencia,@RequestParam int anonimo, @RequestParam  String tipo_ocorrencia, @RequestParam String descricao_denuncia,@RequestParam String nome, @RequestParam String telefone, Model model ) {
        
        LocalDateTime data_hora = LocalDateTime.now(ZoneId.of("America/Sao_Paulo"));
        Denuncia novaDenuncia = new Denuncia();

        String protocolo= "#"+data_hora.getYear()+(repoDenuncia.Count()+1);
        protocolo.trim();

        novaDenuncia.setProtocolo(protocolo);
        novaDenuncia.setBairro(bairro);
        novaDenuncia.setCidade(cidade);
        novaDenuncia.setCep(cep);
        novaDenuncia.setPonto_referencia(ponto_referencia);
        novaDenuncia.setTipo_ocorrencia(tipo_ocorrencia);
        novaDenuncia.setDescricao_denuncia(descricao_denuncia);
        novaDenuncia.setAnonimo(anonimo);
        novaDenuncia.setNome(nome);
        novaDenuncia.setTelefone(telefone);
        novaDenuncia.setData_hora(data_hora);
        novaDenuncia.setEndereco(endereco);
        novaDenuncia.setSituacao("Em Análise");
        novaDenuncia.setNivel_risco("A Definir");
        novaDenuncia.setAgente(null);

        repoDenuncia.novaDenuncia(novaDenuncia);

        model.addAttribute("protocolo", protocolo);

        return "denuncia/tela-protocolo.html";
    }

    

    @GetMapping("denuncia/editar/{id}")
    public String detalhesDenuncia(@PathVariable("id") int id, Model container, Authentication Auth) {

        Denuncia denuncia = repoDenuncia.buscarUma(id);

        String matricula = Auth.getName();

        Usuario agente = repoUsuario.buscarUm(matricula);

        if (agente == null) {
            throw new RuntimeException("Agente não encontrado.");
        }

        denuncia.setAgente(agente);

        container.addAttribute("denuncia", denuncia);

        return "denuncia/detalhes-denuncia.html";
    }


    @PostMapping("denuncia/salvar")
    public String postMethodName(@RequestParam int id, @RequestParam(required = false) String nivel_risco, @RequestParam(required = false) String situacao, Authentication Auth) {
        String agente = "";
        Denuncia denuncia = repoDenuncia.buscarUma(id);

        if (situacao == null) {
            situacao = denuncia.getSituacao();
        }
        if(nivel_risco == null){
            nivel_risco = denuncia.getNivel_risco();
        }
        if(denuncia.getAgente() == null){
            agente = Auth.getName();
        }
        if(denuncia.getAgente() != null){
            agente = denuncia.getAgente().getMatricula();
        }

        repoDenuncia.editandoDenuncia(id, nivel_risco, situacao, agente);

        return "redirect:/gestao-denuncias";
    }
    
    @PostMapping("pesquisar-denuncia")
    public String postMethodName(@RequestParam String pesquisa, RedirectAttributes visao) {
        Denuncia denuncia = new Denuncia();

        System.out.println(denuncia.getAnonimo());

        denuncia = repoDenuncia.buscarUmaProtocolo(pesquisa);

        if (denuncia.getAnonimo() == 0) {
            denuncia.setDescricao_denuncia("Denuncia Anônima");
        }else{
            denuncia.setDescricao_denuncia(denuncia.getNome());
        }

        System.out.println(denuncia.getData_hora());

        visao.addFlashAttribute("denuncia",denuncia);

        return "redirect:/informacao-denuncia";
    }
    


    

    @GetMapping("denuncias/filtrado")
    public String denunciasFiltrado(Model container) {

        container.addAttribute("total", repoDenuncia.Count());
        container.addAttribute("analise", repoDenuncia.countAnalise());
        container.addAttribute("andamento", repoDenuncia.countAndamento());
        container.addAttribute("resolvida", repoDenuncia.countResolvidas());
        container.addAttribute("paginaAtual", "denuncias");

    return "denuncia/pagina-gestao-denuncias.html";
    }
    


    @Autowired
    GeradorRelatorio geradorPDF;

    @GetMapping("/denuncias/exportar-pdf")
    public ResponseEntity<byte[]> exportarPDF(
            @RequestParam LocalDate dataInicio,
            @RequestParam LocalDate dataFim) throws Exception {

        if (dataInicio.isAfter(dataFim)) {
            return ResponseEntity.badRequest().build();
        }

        List<Denuncia> denuncias =
            repoDenuncia.buscarPorPeriodo(dataInicio, dataFim);

        byte[] pdf = geradorPDF.gerarPDF(denuncias);

        System.out.println("Quantidade de denúncias: " + denuncias.size());
        
        return ResponseEntity.ok()
            .header(
                "Content-Disposition",
                "attachment; filename=relatorio-denuncias.pdf"
            )
            .contentType(MediaType.APPLICATION_PDF)
            .body(pdf);
    }

}
