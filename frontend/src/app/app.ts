
import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { HttpClient } from '@angular/common/http';

@Component({
  selector: 'app-root',
  imports: [FormsModule],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App {
  private http = inject(HttpClient);

  username = '';
  password = '';
  message = '';

  login() {
    this.http.post<{ token: string }>(
      '/api/auth/login',
      {
        username: this.username,
        password: this.password
      }
    ).subscribe({
      next: (response) => {
        localStorage.setItem('token', response.token);
        this.message = 'Login realizado com sucesso!';
      },
      error: () => {
        this.message = 'Usuário ou senha incorretos.';
      }
    });
  }
}
