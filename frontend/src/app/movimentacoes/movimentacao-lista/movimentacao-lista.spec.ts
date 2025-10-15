import { ComponentFixture, TestBed } from '@angular/core/testing';

import { MovimentacaoListaComponent } from './movimentacao-lista';

describe('MovimentacaoListaComponent', () => {
  let component: MovimentacaoListaComponent;
  let fixture: ComponentFixture<MovimentacaoListaComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [MovimentacaoListaComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(MovimentacaoListaComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
