import { inject, Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Entreprise } from '../models/entreprise.model';

@Injectable({ providedIn: 'root' })
export class EntrepriseService {
  private http = inject(HttpClient);
  private api = 'http://localhost:8081/entreprise';

  getAll() {
    return this.http.get<Entreprise[]>(`${this.api}/all`);
  }

  getById(id: number) {
    return this.http.get<Entreprise>(`${this.api}/get/${id}`);
  }

  add(e: Entreprise) {
    return this.http.post<Entreprise>(`${this.api}/add`, {
      nom: e.nom,
      adresse: e.adresse
    });
  }

  update(e: Entreprise) {
    if (e.id == null) {
      throw new Error('L’identifiant de l’entreprise est obligatoire pour la modification.');
    }

    return this.http.put<Entreprise>(`${this.api}/update/${e.id}`, {
      nom: e.nom,
      adresse: e.adresse
    });
  }

  delete(id: number) {
    return this.http.delete<void>(`${this.api}/delete/${id}`);
  }
}
