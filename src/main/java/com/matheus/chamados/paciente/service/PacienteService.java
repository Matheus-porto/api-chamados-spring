package com.matheus.chamados.paciente.service;

import com.matheus.chamados.paciente.dto.PacienteResponseDTO;
import com.matheus.chamados.paciente.dto.PacienteRequestDTO;
import com.matheus.chamados.paciente.repository.PacienteRepository;
import com.matheus.chamados.paciente.entity.Paciente;
import com.matheus.chamados.acervo.service.AcervoService;
import com.matheus.chamados.prontuario.service.AnalisetextService;
import com.matheus.chamados.usuario.entity.Usuario;
import com.matheus.chamados.usuario.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


@Service
public class PacienteService {

    private final PacienteRepository pacienteRepository;
    private final UsuarioRepository usuarioRepository;
    @Autowired
    private AnalisetextService analisetextService;
    @Autowired
    private AcervoService acervoService;

    public PacienteService(PacienteRepository pacienteRepository,
                           UsuarioRepository usuarioRepository, AnalisetextService analisetextService,
                           AcervoService acervoService) {
        this.pacienteRepository = pacienteRepository;
        this.usuarioRepository = usuarioRepository;
        this.analisetextService = analisetextService;
        this.acervoService = acervoService;
    }


    //  METODO criar

    public PacienteResponseDTO criar (PacienteRequestDTO dto) {

        Usuario psicologo = getUsuarioLogado();

        Paciente paciente = new Paciente();
        paciente.setNome(dto.getNome());
        paciente.setTelefone(dto.getTelefone());
        paciente.setObservacoes(dto.getObservacoes());
        paciente.setPsicologo(psicologo);

        List<String> categorias = definirCategorias(dto.getObservacoes());

        paciente.setCategorias(categorias);
        paciente.setPsicologo(psicologo);

        pacienteRepository.save(paciente);

        return new PacienteResponseDTO(
                paciente.getId(),
                paciente.getNome(),
                categorias
        );
    }
    public PacienteResponseDTO buscarPorId(Long id) {
        Paciente paciente = pacienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Paciente não encontrado"));

        List<String> artigos = buscarArtigosPorCategorias(paciente.getCategorias());

        return new PacienteResponseDTO(
                paciente.getId(),
                paciente.getNome(),
                paciente.getCategorias()

        );
    }

    public List<PacienteResponseDTO> listar() {

        Usuario usuarioLogado = getUsuarioLogado();

        return pacienteRepository.findByPsicologo(usuarioLogado).stream()
                .map(p -> {
                    List<String> artigos = buscarArtigosPorCategorias(p.getCategorias());

                    return new PacienteResponseDTO(
                            p.getId(),
                            p.getNome(),
                            p.getCategorias()

                    );
                })
                .toList();
    }


    public void deletar(Long id) {
        pacienteRepository.deleteById(id);
    }

    public PacienteResponseDTO atualizar(Long id, PacienteRequestDTO dto) {

        Paciente paciente = pacienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Paciente não encontrado"));

        Usuario psicologo = getUsuarioLogado();

        paciente.setNome(dto.getNome());
        paciente.setTelefone(dto.getTelefone());
        paciente.setObservacoes(dto.getObservacoes());

        List<String> categorias = definirCategorias(dto.getObservacoes());
        paciente.setCategorias(categorias);

        paciente.setPsicologo(psicologo);

        pacienteRepository.save(paciente);

        List<String> artigos = buscarArtigosPorCategorias(categorias);

        return new PacienteResponseDTO(
                paciente.getId(),
                paciente.getNome(),
                categorias
        );
    }


    //MEDOTO HELPER USUARIO LOGADO


    private static Usuario usuarioLogado;

    public static void setUsuarioLogado(Usuario usuario) {
        usuarioLogado = usuario;
    }

    private Usuario getUsuarioLogado() {
        if (usuarioLogado == null) {
            throw new RuntimeException("Nenhum usuário logado");
        }
        return usuarioLogado;
    }


    public List<PacienteResponseDTO> buscarInteligente(String termo) {

        String termoLower = termo.toLowerCase();

        Usuario usuarioLogado = getUsuarioLogado();

        List<Paciente> pacientes;


        List<String> palavras = analisetextService.extrairPalavras(termoLower);

        if (!palavras.isEmpty()) {

            pacientes = pacienteRepository.findByPsicologo(usuarioLogado).stream()
                    .filter(p -> p.getObservacoes() != null &&
                            palavras.stream().anyMatch(palavra ->
                                    p.getObservacoes().toLowerCase().contains(palavra)))
                    .toList();

        } else {

            pacientes = pacienteRepository.findByPsicologo(usuarioLogado).stream()
                    .filter(p -> p.getObservacoes() != null &&
                            p.getObservacoes().toLowerCase().contains(termoLower))
                    .toList();
        }


            return pacientes.stream()
                    .map(p -> new PacienteResponseDTO(
                            p.getId(),
                            p.getNome(),
                            p.getCategorias()
                    ))
                    .toList();


        //AQUI É SUGESTOES DE LIVROS DADO PELOS PSI
        // public List<PacienteResponseDTO> buscarPorCategoria(String categoria) {

        //  List<Paciente> pacientes = pacienteRepository.buscarPorCategoria(categoria);

        //  return pacientes.stream()      Ativar depois q o front estiver pronto.
        //      .map(p -> {
        //         List<String> artigos = buscarArtigosPorCategorias(p.getCategorias());

        //       return new PacienteResponseDTO(
        //              p.getId(),
        //                p.getNome(),
        //              p.getCategorias(),
        //               artigos
        //    );
        //     })
        //        .toList();
         }


// DEFINIÇÃO DE CATEGORIA


        private List<String> definirCategorias (String observacoes){
            return analisetextService.definirCategorias(observacoes);
        }

// CONTAR POR CATEGORIA

        public Map<String, Long> contarPorCategoria () {

            List<Paciente> pacientes = pacienteRepository.findAll();

            return pacientes.stream()
                    .flatMap(p ->
                            p.getCategorias() != null
                                    ? p.getCategorias().stream()
                                    : java.util.stream.Stream.empty()
                    )
                    .collect(Collectors.groupingBy(
                            categoria -> categoria,
                            Collectors.counting()
                    ));
        }

// DASHBOARD PRA GRÁFICO
        public List<Map<String, Object>> contagemParaGrafico () {

            Map<String, Long> contagem = contarPorCategoria();

            return contagem.entrySet().stream()
                    .map(entry -> {
                        Map<String, Object> item = new HashMap<>();
                        item.put("categoria", entry.getKey());
                        item.put("quantidade", entry.getValue());
                        return item;
                    })
                    .toList();
        }

// BUSCAR ARTIGOS POR CATEGORIA
        public List<String> buscarArtigosPorCategorias (List < String > categorias) {

            if (categorias == null || categorias.isEmpty()) {
                return List.of();
            }

            return acervoService.buscarArtigosPorCategorias(categorias);
        }
    }