import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Movimentacao } from '../models/movimentacao.model';

@Injectable({
  providedIn: 'root'
})
export class MovimentacaoService {
  private apiUrl = 'http://localhost:8080/movimentacao';

  constructor(private http: HttpClient) {}

  listar(): Observable<Movimentacao[]> {
    return this.http.get<Movimentacao[]>(this.apiUrl);
  }

  registrarEntrada(mov: Movimentacao): Observable<Movimentacao> {
    return this.http.post<Movimentacao>(`${this.apiUrl}/entrada`, mov);
  }

  registrarSaida(mov: Movimentacao): Observable<Movimentacao> {
    return this.http.post<Movimentacao>(`${this.apiUrl}/saida`, mov);
  }

  calcularSaldo(): Observable<number> {
    return this.http.get<number>(`${this.apiUrl}/saldo`);
  }

  listarPorCliente(clienteId: number): Observable<Movimentacao[]> {
    return this.http.get<Movimentacao[]>(`${this.apiUrl}/cliente/${clienteId}`);
  }
}
