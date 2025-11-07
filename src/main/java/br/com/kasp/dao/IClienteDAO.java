package br.com.kasp.dao;

import br.com.kasp.domain.Cliente;

import java.util.List;

public interface IClienteDAO {

    public Integer cadastrar(Cliente cliente) throws  Exception;

    public Integer atualizar(Cliente cliente)  throws  Exception;

    public Cliente buscar(Long codigo) throws Exception;

    public List<Cliente> buscarTodos() throws Exception;

    public Integer excluir(Cliente cliente) throws Exception;
}
