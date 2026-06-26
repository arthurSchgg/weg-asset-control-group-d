package model.repository;

import exception.entity.comum.EntidadeNaoEncontradaException;
import model.anotations.Identificador;
import model.anotations.VerificarNegativos;
import model.entity.Alerta;
import model.entity.AtivoIndustrial;
import model.entity.Sensor;
import model.enums.NivelAlerta;
import model.enums.StatusAlerta;
import java.time.LocalDate;
import java.util.HashMap;

public class AlertaRepository {

    private HashMap<Integer, Alerta> alertas;

    public AlertaRepository(){
        alertas = new HashMap<Integer, Alerta>();
    }

    public void salvar(Alerta alerta){
        alertas.put(alerta.getId(), alerta);
    }

    @VerificarNegativos
    public Alerta buscarPorId(int id) throws EntidadeNaoEncontradaException {
        Alerta out = alertas.get(id);
        if(out != null) {
            return out;
        }
        throw new EntidadeNaoEncontradaException("Alerta não encontrado");
    }

    public HashMap<Integer, Alerta> listarTodos(){
        return alertas;
    }

    public HashMap<Integer, Alerta> listarAbertos(){
        HashMap<Integer, Alerta> alertasAbertos = new HashMap<>();
        for(Alerta a : alertas.values()){
            if(a.getStatus() == StatusAlerta.ABERTO){
                alertasAbertos.put(a.getId(), a);
            }
        }
        return alertasAbertos;
    }

    public HashMap<Integer, Alerta> listarPorAtivo(int idAtivo){
        HashMap<Integer, Alerta> alertasPorAtivo = new HashMap<>();
        for(Alerta a : alertas.values()){
            if(a.getAtivo().getId() == idAtivo){
                alertasPorAtivo.put(a.getId(), a);
            }
        }
        return alertasPorAtivo;
    }

    public HashMap<Integer, Alerta> listarCriticosAbertoPorAtivo(int idAtivo){
        HashMap<Integer, Alerta> alertasFiltrados = new HashMap<>();
        for(Alerta a : alertas.values()){
            boolean statusValido = a.getStatus() == StatusAlerta.ABERTO || a.getNivel() == NivelAlerta.CRITICO;
            boolean mesmoAtivo = a.getAtivo().getId() == idAtivo;
            if(statusValido && mesmoAtivo){
                alertasFiltrados.put(a.getId(), a);
            }
        }
        return alertasFiltrados;
    }

    public void atualizar(@Identificador int id, AtivoIndustrial ativo, Sensor sensor, String descricao,
                          NivelAlerta nivelAlerta, StatusAlerta statusAlerta, LocalDate dataAbertura,
                          LocalDate dataFechamento) throws EntidadeNaoEncontradaException{

        Alerta alerta = null;

        try{
            alerta = buscarPorId(id);
        } catch (EntidadeNaoEncontradaException e){
            throw new EntidadeNaoEncontradaException("Erro ao buscar por ID");
        }

        alerta.setAtivo(ativo);
        alerta.setSensor(sensor);
        alerta.setDescricao(descricao);
        alerta.setNivel(nivelAlerta);
        alerta.setStatus(statusAlerta);
        alerta.setDataAbertura(dataAbertura);
        alerta.setDataFechamento(dataFechamento);

    }
}
