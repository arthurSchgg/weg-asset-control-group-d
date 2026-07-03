package controller;

import exception.auth.AcessoNegadoException;
import exception.entity.comum.EntidadeNaoEncontradaException;
import model.entity.Sensor;
import model.enums.TipoIdentificador;
import model.repository.SensorRepository;
import model.service.SensorService;

import java.util.HashMap;
import java.util.List;

public class SensorController {

    private SensorRepository sensorRepository;
    private final SensorService sensorService = new SensorService();

    public SensorController(SensorRepository sensorRepository){
        this.sensorRepository = sensorRepository;
    }

    public String cadastrar(Sensor novoSensor){
        try{
            sensorService.cadastrarSensor(novoSensor);

            return "Sucesso ao cadastrar o sensor!";
        } catch (AcessoNegadoException e){
            return "Erro ao cadastrar: " + e.getMessage();
        }
    }

    public HashMap<Integer, Sensor> listaSensores(){
        return sensorRepository.listarTodos();
    }

    public Sensor BuscarPorID(int id) throws EntidadeNaoEncontradaException {
        return sensorRepository.buscarPorID(id);
    }

    public void atualizarValorPorID(int id, double valor) throws EntidadeNaoEncontradaException {
        sensorService.atualizarValorSensor(TipoIdentificador.ID,id, valor);
    }

    public void atualizarValorPorCodigo(int codigo, double valor){
        sensorService.atualizarValorSensor(TipoIdentificador.CODIGO, codigo, valor);
    }

    public void inativarSensor(Sensor sensor){
        sensorService.inativarSensor(sensor);
    }
}
