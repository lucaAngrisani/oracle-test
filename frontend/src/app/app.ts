import { Component, inject, OnInit, signal } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './app.html',
  styleUrl: './app.scss'
})
export class App implements OnInit {
  protected readonly title = signal('Oracle Cloud OCI Test');
  private http = inject(HttpClient);

  users = signal<any[]>([]);
  appointments = signal<any[]>([]);
  batchJobs = signal<any[]>([]);

  ngOnInit() {
    this.loadUsers();
    this.loadAppointments();
    this.loadBatchJobs();
  }

  loadUsers() {
    this.http.get<any[]>('http://localhost:8081/api/users').subscribe(res => this.users.set(res));
  }

  loadAppointments() {
    this.http.get<any[]>('http://localhost:8082/api/appointments').subscribe(res => this.appointments.set(res));
  }

  loadBatchJobs() {
    this.http.get<any[]>('http://localhost:8083/api/batch').subscribe(res => this.batchJobs.set(res));
  }

  createUser() {
    const user = { name: 'Test User ' + new Date().getTime(), email: 'test@oracle.com' };
    this.http.post('http://localhost:8081/api/users', user).subscribe(() => this.loadUsers());
  }

  createAppointment() {
    const appointment = { userId: 1, description: 'Cert Prep Meeting' };
    this.http.post('http://localhost:8082/api/appointments', appointment).subscribe(() => this.loadAppointments());
  }

  runBatchJob() {
    this.http.post('http://localhost:8083/api/batch/run/DailySync', {}).subscribe(() => this.loadBatchJobs());
  }
}
