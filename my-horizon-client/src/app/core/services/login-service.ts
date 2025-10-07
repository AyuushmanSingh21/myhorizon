import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { environment } from '../../../environments/environment';
import { Constants } from '../../api/constant';

@Injectable({
  providedIn: 'root'
})
export class LoginService {
  baseOpportUrl = environment.serviceUrl;
  token: string = Constants.TOKEN;

  constructor(private http: HttpClient){}

  getToken(data: any) {
    const url = this.baseOpportUrl + this.token;
    return this.http.post<any>(url, data);
  }
}
