export type TipoMovimentacao = 'ENTRADA' | 'SAIDA';

export interface Movimentacao {
  id?: number;
  tipo: TipoMovimentacao;
  valor: number;
  dataHora?: string;
  clienteId?: number;
  clienteNome?: string;
  fornecedorNome?: string;
  produtoId?: number;
  produtoNome?: string;
  quantidade?: number;
  observacao?: string;
}
