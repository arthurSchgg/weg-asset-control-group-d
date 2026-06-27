package model.repository;

import exception.FalhaBuscaException;

import exception.entity.comum.EntidadeNaoEncontradaException;

import model.entity.AtivoIndustrial;
import model.entity.Sensor;
import model.enums.StatusAtivo;
import model.enums.TipoIdentificador;

import java.util.HashMap;

public class SensorRepository {

    private static int geradorID = 0;

    private HashMap<Integer, Sensor> sensores;

    public SensorRepository(){ this.sensores = new HashMap<>(); }

    public void salvar(Sensor sensor){
        sensores.put(geradorID,sensor);
        sensor.setId(geradorID++);
    }

    public Sensor buscarPorID(int id) throws EntidadeNaoEncontradaException{
        Sensor out = sensores.get(id);
        if (out != null) return out;
        throw new EntidadeNaoEncontradaException("Sensor não encontrado.");
    }
    public Sensor buscarPorCodigo(int codigo) throws EntidadeNaoEncontradaException{
        Sensor out = null;
        for (Sensor s : sensores.values()){
            if(s.getCodigo() == codigo) out = s;
        }
        if (out != null) return out;
        throw new EntidadeNaoEncontradaException("Sensor não encontrado.");
    }

    public HashMap<Integer, Sensor> listarTodos() {
        return sensores;
    }

    public HashMap<Integer, Sensor> listarPorAtivo() throws FalhaBuscaException {
        HashMap<Integer, Sensor> ativos = new HashMap<>();
        for (Sensor s : sensores.values()) if (s.getStatusAtivo() == StatusAtivo.ATIVO)
                                            ativos.put(s.getId(), s);
        if (!ativos.isEmpty()) return ativos;
        throw new FalhaBuscaException("Nenhum sensor ativo encontrado.");
    }

    // mudei a forma de atualizar, eram 2 metodos agora condensei em um
    // TODO implementar esse mesmo método nos outros repositories
    public void atualizar(TipoIdentificador identificador,
                          int id,
                          int codigo,

                          String tipo,
                          AtivoIndustrial ativoIndustrial,
                          double valorAtual,
                          String unidadeMedida,
                          StatusAtivo statusAtivo
    ) throws EntidadeNaoEncontradaException {

        Sensor sensor = switch (identificador){
            case ID -> buscarPorID(id);
            case CODIGO -> buscarPorCodigo(codigo);
            default -> throw new IllegalArgumentException("Tipo de Identificador inválido.");
        };

        if (identificador == TipoIdentificador.ID) sensor.setCodigo(codigo);

        sensor.setTipo(tipo);
        sensor.setAtivoIndustrial(ativoIndustrial);
        sensor.setValorAtual(valorAtual);
        sensor.setUnidadeMedida(unidadeMedida);
        sensor.setStatusAtivo(statusAtivo);

    }



}