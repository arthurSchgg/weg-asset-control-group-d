package model.service;

import exception.*;
import exception.auth.AutenticacaoException;
import exception.entity.comum.EditarEntidadeException;
import exception.entity.comum.EntidadeNaoEncontradaException;
import model.entity.AtivoIndustrial;
import model.entity.Sensor;
import model.enums.StatusAtivo;
import model.enums.TipoIdentificador;
import model.repository.SensorRepository;

public class SensorService {

    SensorRepository sensorRepository = new SensorRepository();


    public void cadastrarSensor(Sensor sensor){
        try{
            validarSensor(sensor);
        }catch (SensorInvalidoException e){
            throw new AutenticacaoException();
        }
        sensorRepository.salvar(sensor);
    }

    public void atualizarValorSensor(TipoIdentificador tipo, int identificador, double valor) throws ValorInvalidoException{
        validarValor(valor);
        Sensor sensor;
        try {
            switch (tipo){
                case ID -> sensor = sensorRepository.buscarPorID(identificador);
                case CODIGO -> sensor = sensorRepository.buscarPorCodigo(identificador);
                default -> throw new IllegalArgumentException("Tipo de Identificador inválido.");
            }
        } catch (EntidadeNaoEncontradaException e) {
            throw new EditarEntidadeException("Valor de Sensor");
        }
        sensor.setValorAtual(valor);
    }


    public void inativarSensor(Sensor sensor){
        sensor.setStatusAtivo(StatusAtivo.INATIVO);
    }

    private void validarSensor(Sensor sensor) throws SensorInvalidoException{

        try {
            validarCodigo(sensor.getCodigo());
            validarTipo(sensor.getTipo());
            validarValor(sensor.getValorAtual());
            validarVinculoAtivo(sensor.getAtivoIndustrial());
        }catch (RuntimeException e){
            throw new SensorInvalidoException("Sensor possui campos inválidos");
        }
    }

    private void validarCodigo(int codigo){

        for (Sensor s : sensorRepository.listarTodos().values()){
            if (s.getCodigo() == codigo) throw new CodigoInvalidoException("este código ja pertence a um sensor.");
        }
    }

    private void validarTipo(String tipo){
        if (tipo.isBlank()) throw new TipoInvalidoException("campo Tipo vazio");
    }

    private void validarVinculoAtivo(AtivoIndustrial ativo){
        if (ativo.getStatusAtivo() == StatusAtivo.INATIVO) throw new VinculoEntidadeException("Ativo Industrial está 'Inativo'");
        // possíveis objetos "dummy" tem o id -1, então não passam aqui
        if (ativo.getId() < 0) throw new VinculoEntidadeException("Ativo inválido encontrado.");
    }

    private void validarValor(double valor){
        if (valor < 1) throw new ValorInvalidoException("valor negativo.");
    }



}
