import { ComponentFixture, TestBed } from '@angular/core/testing';

import { MovimentacoesFormComponent } from './movimentacoes-form.component';

describe('MovimentacoesFormComponent', () => {
  let component: MovimentacoesFormComponent;
  let fixture: ComponentFixture<MovimentacoesFormComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [MovimentacoesFormComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(MovimentacoesFormComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
