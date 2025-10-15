import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators, ReactiveFormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import { ClienteService } from './services/cliente.service';
import { ProdutoService } from './services/produto.service';
import { MovimentacaoService } from './services/movimentacao.service';
import { Cliente } from './models/cliente.model';
import { Produto } from './models/produto.model';
import { Movimentacao } from './models/movimentacao.model';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [ReactiveFormsModule, CommonModule],
  templateUrl: './app.html'
})
export class AppComponent implements OnInit {
  // Propriedades
  saldo = 0;
  message = '';
  tipoMensagem: 'sucesso' | 'erro' = 'sucesso';
  
  // Arrays de dados
  clientes: Cliente[] = [];
  produtos: Produto[] = [];
  movimentacoes: Movimentacao[] = [];
  
  // Formulários
  clienteForm!: FormGroup;
  produtoForm!: FormGroup;
  movimentacaoForm!: FormGroup;
  
  // Estados removidos - funcionalidade básica

  constructor(
    private fb: FormBuilder,
    private http: HttpClient,
    private clienteService: ClienteService,
    private produtoService: ProdutoService,
    private movimentacaoService: MovimentacaoService
  ) {}

  ngOnInit() {
    this.initForms();
    this.carregarDados();
  }

  initForms() {
    this.clienteForm = this.fb.group({
      nome: ['', [Validators.required]],
      email: ['', [Validators.required, Validators.email]],
      telefone: ['']
    });

    this.produtoForm = this.fb.group({
      nome: ['', [Validators.required, Validators.minLength(2)]],
      preco: ['', [Validators.required, Validators.min(0.01)]],
      quantidade: ['', [Validators.required, Validators.min(0)]]
    });

    this.movimentacaoForm = this.fb.group({
      tipo: ['ENTRADA', Validators.required],
      valor: ['', [Validators.required, Validators.min(0.01)]],
      clienteId: [''],
      fornecedorNome: [''],
      produtoId: [''],
      quantidade: [''],
      observacao: ['']
    });
  }

  carregarDados() {
    console.log('AppComponent: Iniciando carregamento de todos os dados...');
    this.carregarClientes();
    this.carregarProdutos();
    this.carregarMovimentacoes();
    this.atualizarSaldo();
  }

  // ====================== CLIENTES ======================
  carregarClientes() {
    this.clienteService.listar().subscribe({
      next: (clientes) => {
        this.clientes = clientes;
      },
      error: (error) => {
        this.showMessage('Erro ao carregar clientes: ' + error.message);
      }
    });
  }

  cadastrarCliente() {
    if (this.clienteForm.valid) {
      const cliente: Cliente = this.clienteForm.value;
      
      this.clienteService.cadastrar(cliente).subscribe({
        next: (response) => {
          this.showMessage('Cliente cadastrado com sucesso!');
          this.clienteForm.reset();
          this.carregarClientes();
        },
        error: (error) => {
          this.showMessage('Erro ao cadastrar cliente: ' + error.message);
        }
      });
    }
  }

  excluirCliente(id: number) {
    if (confirm('Tem certeza que deseja excluir este cliente?')) {
      this.clienteService.excluir(id).subscribe({
        next: () => {
          this.showMessage('Cliente excluído com sucesso!');
          this.carregarClientes();
        },
        error: (error) => {
          this.showMessage('Erro ao excluir cliente: ' + error.message);
        }
      });
    }
  }

  // ====================== PRODUTOS ======================
  carregarProdutos() {
    this.produtoService.listar().subscribe({
      next: (produtos) => {
        this.produtos = produtos;
      },
      error: (error) => {
        this.showMessage('Erro ao carregar produtos: ' + error.message);
      }
    });
  }

  cadastrarProduto() {
    if (this.produtoForm.valid) {
      const produto: Produto = this.produtoForm.value;
      
      this.produtoService.cadastrar(produto).subscribe({
        next: (response) => {
          this.showMessage('Produto cadastrado com sucesso!');
          this.produtoForm.reset();
          this.carregarProdutos();
        },
        error: (error) => {
          this.showMessage('Erro ao cadastrar produto: ' + error.message);
        }
      });
    }
  }

  excluirProduto(id: number) {
    if (confirm('Tem certeza que deseja excluir este produto?')) {
      this.produtoService.excluir(id).subscribe({
        next: () => {
          this.showMessage('Produto excluído com sucesso!');
          this.carregarProdutos();
        },
        error: (error) => {
          this.showMessage('Erro ao excluir produto: ' + error.message);
        }
      });
    }
  }

  // ====================== MOVIMENTAÇÕES ======================
  carregarMovimentacoes() {
    this.movimentacaoService.listar().subscribe({
      next: (movimentacoes) => {
        this.movimentacoes = movimentacoes.sort((a, b) => 
          new Date(b.dataHora || '').getTime() - new Date(a.dataHora || '').getTime()
        );
        // Debug: verifica os tipos das movimentações
        console.log('Movimentações carregadas:', movimentacoes.map(m => ({ tipo: m.tipo, valor: m.valor })));
      },
      error: (error) => {
        this.showMessage('Erro ao carregar movimentações: ' + error.message);
      }
    });
  }

  registrarMovimentacao() {
    if (this.movimentacaoForm.valid) {
      const formValue = this.movimentacaoForm.value;
      
      // Preparando dados completos para o backend
      const movimentacao: Movimentacao = {
        tipo: formValue.tipo,
        valor: formValue.valor,
        clienteId: formValue.clienteId || null,
        fornecedorNome: formValue.fornecedorNome || null,
        produtoId: formValue.produtoId || (this.produtos.length > 0 ? this.produtos[0].id : 2), // Usa primeiro produto ou ID 2 como padrão
        quantidade: formValue.quantidade || 1, // Default 1 se não informado
        observacao: formValue.observacao || null
      };

      console.log('Enviando movimentação:', movimentacao); // Debug
      
      const serviceMethod = movimentacao.tipo === 'ENTRADA' 
        ? this.movimentacaoService.registrarEntrada(movimentacao)
        : this.movimentacaoService.registrarSaida(movimentacao);

      serviceMethod.subscribe({
        next: (response) => {
          this.showMessage('Movimentação registrada com sucesso!');
          this.movimentacaoForm.reset();
          this.movimentacaoForm.patchValue({ tipo: 'ENTRADA' });
          this.carregarMovimentacoes();
          this.atualizarSaldo();
        },
        error: (error) => {
          console.error('Erro detalhado:', error); // Debug
          this.showMessage('Erro ao registrar movimentação: ' + (error.error?.message || error.message));
        }
      });
    }
  }

  atualizarSaldo() {
    this.movimentacaoService.calcularSaldo().subscribe({
      next: (saldo) => {
        this.saldo = Number(saldo);
      },
      error: (error) => {
        this.showMessage('Erro ao calcular saldo: ' + error.message);
      }
    });
  }

  // ====================== UTILITÁRIOS ======================
  showMessage(msg: string) {
    this.message = msg;
    // Determinar tipo da mensagem
    this.tipoMensagem = msg.toLowerCase().includes('sucesso') ? 'sucesso' : 'erro';
    setTimeout(() => {
      this.message = '';
    }, 5000);
  }

  scrollTo(sectionId: string) {
    const element = document.getElementById(sectionId);
    if (element) {
      element.scrollIntoView({ behavior: 'smooth', block: 'start' });
    }
  }
}
