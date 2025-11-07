package br.com.kasp;

import br.com.kasp.dao.ClienteDAO;
import br.com.kasp.dao.IClienteDAO;
import br.com.kasp.domain.Cliente;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.util.List;


public class ClienteTest {

    private IClienteDAO clienteDAO;

    @Before
    public void setup() throws Exception {
        clienteDAO = new ClienteDAO();
        limparBanco();
    }

    // remove todos os registros da tabela antes de cada teste
    private void limparBanco() throws Exception {
        List<Cliente> todos = clienteDAO.buscarTodos();
        if (todos != null) {
            for (Cliente c : todos) {
                clienteDAO.excluir(c);
            }
        }
    }

    @Test
    public void deveCadastrarBDTest() throws Exception {
        Cliente cliente = novoCliente(1L, "Kauan Almeida", "12345678900");
        Integer countCad = clienteDAO.cadastrar(cliente);
        Assert.assertEquals("Deve cadastrar 1 registro", Integer.valueOf(1), countCad);

        Cliente clienteBD = clienteDAO.buscar(Long.valueOf(String.valueOf(1L)));
        Assert.assertNotNull("Cliente buscado nao deve ser nulo", clienteBD);
        Assert.assertEquals("Codigo igual", cliente.getCodigo(), clienteBD.getCodigo());
        Assert.assertEquals("Nome igual", cliente.getNome(), clienteBD.getNome());
        Assert.assertEquals("CPF igual", cliente.getCpf(), clienteBD.getCpf());

        Integer countDel = clienteDAO.excluir(clienteBD);
        Assert.assertEquals("Deve excluir 1 registro", Integer.valueOf(1), countDel);
    }

    @Test
    public void deveBuscarClienteTest() throws Exception {
        Cliente cliente = novoCliente(2L, "João Silva", "22233344455");
        Integer countCad = clienteDAO.cadastrar(cliente);
        Assert.assertEquals(Integer.valueOf(1), countCad);

        Cliente clienteBD = clienteDAO.buscar(Long.valueOf(String.valueOf(2L)));
        Assert.assertNotNull(clienteBD);
        Assert.assertEquals(cliente.getCodigo(), clienteBD.getCodigo());
        Assert.assertEquals(cliente.getNome(), clienteBD.getNome());
        Assert.assertEquals(cliente.getCpf(), clienteBD.getCpf());

        clienteDAO.excluir(clienteBD);
    }

    @Test
    public void deveExcluirClienteTest() throws Exception {
        Cliente cliente = novoCliente(3L, "Maria Oliveira", "33344455566");
        Integer countCad = clienteDAO.cadastrar(cliente);
        Assert.assertEquals(Integer.valueOf(1), countCad);

        Cliente clienteBD = clienteDAO.buscar(Long.valueOf(String.valueOf(3L)));
        Assert.assertNotNull(clienteBD);

        Integer countDel = clienteDAO.excluir(clienteBD);
        Assert.assertEquals(Integer.valueOf(1), countDel);

        Cliente clienteDepois = clienteDAO.buscar(Long.valueOf(String.valueOf(3L)));
        Assert.assertNull("Após exclusão, busca deve retornar null", clienteDepois);
    }

    @Test
    public void deveRetornarTodosTest() throws Exception {
        // limpa já feita no @Before
        Cliente c1 = novoCliente(4L, "Cliente 4", "44455566677");
        Cliente c2 = novoCliente(5L, "Cliente 5", "55566677788");
        Assert.assertEquals(Integer.valueOf(1), clienteDAO.cadastrar(c1));
        Assert.assertEquals(Integer.valueOf(1), clienteDAO.cadastrar(c2));

        List<Cliente> lista = clienteDAO.buscarTodos();
        Assert.assertNotNull(lista);
        // pode retornar >=2 dependendo se houver dados; como limpamos antes, esperamos exatamente 2
        Assert.assertEquals(2, lista.size());

        int removidos = 0;
        for (Cliente cli : lista) {
            clienteDAO.excluir(cli);
            removidos++;
        }
        Assert.assertEquals("Todos removidos", 2, removidos);

        List<Cliente> listaDepois = clienteDAO.buscarTodos();
        Assert.assertTrue("Lista após remoção deve estar vazia", listaDepois == null || listaDepois.size() == 0);
    }

    @Test
    public void deveAtualizarClienteTest() throws Exception {
        Cliente cliente = novoCliente(6L, "Original Nome", "66677788899");
        Assert.assertEquals(Integer.valueOf(1), clienteDAO.cadastrar(cliente));

        Cliente clienteBD = clienteDAO.buscar(Long.valueOf(String.valueOf(6L)));
        Assert.assertNotNull(clienteBD);
        Assert.assertEquals("Original Nome", clienteBD.getNome());


        clienteBD.setCodigo(7L);
        clienteBD.setNome("Nome Atualizado");
        clienteBD.setCpf("77788899900");
        Integer countAtt = clienteDAO.atualizar(clienteBD);
        Assert.assertEquals(Integer.valueOf(1), countAtt);

        Cliente buscaAntigo = clienteDAO.buscar(Long.valueOf(String.valueOf(6L)));
        Assert.assertNull("Busca por codigo antigo deve retornar nulo", buscaAntigo);

        Cliente buscaNovo = clienteDAO.buscar(Long.valueOf(String.valueOf(7L)));
        Assert.assertNotNull(buscaNovo);
        Assert.assertEquals(Long.valueOf(7L), buscaNovo.getCodigo());
        Assert.assertEquals("Nome Atualizado", buscaNovo.getNome());
        Assert.assertEquals("77788899900", buscaNovo.getCpf());


        clienteDAO.excluir(buscaNovo);
    }

    private Cliente novoCliente(Long codigo, String nome, String cpf) {
        Cliente c = new Cliente();
        c.setCodigo(codigo);
        c.setNome(nome);
        c.setCpf(cpf);
        c.setTelefone("11999999999");
        c.setEndereco("Rua Teste, 123");
        c.setNumero(100);
        return c;
    }
}