import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { environment } from '../../environments/environment';
import { Constants } from '../api/constant';

@Injectable({
  providedIn: 'root'
})
export class CenterService {
  baseOpportUrl = environment.serviceUrl;
  getAllCenters: string = Constants.GET_ALL_CENTERS;
  addCenter: string = Constants.ADD_CENTERS;
  postalCodeApi: string = Constants.POSTAL_CODE_API;

  constructor(private http: HttpClient){}

  getCenters() {
    let header = new HttpHeaders()
      .append('Access-Control-Allow-Origin', '*')
      .append('Access-Control-Allow-Methods', '*')
      .append('Access-Control-Allow-Headers', '*')
      .append('Authorization', 'Bearer ' + '');
    const url = this.baseOpportUrl + this.getAllCenters;
    const httpHeaders = header;
    const options = {
      headers: httpHeaders
    };
    return this.http.get<any>(url, options);
  }

  addCenterData(value: any) {
    let header = new HttpHeaders()
      .append('Access-Control-Allow-Origin', '*')
      .append('Access-Control-Allow-Methods', '*')
      .append('Access-Control-Allow-Headers', '*')
      .append('Authorization', 'Bearer ' + '');
    const url = this.baseOpportUrl + this.addCenter;
    const httpHeaders = header;
    const options = {
      headers: httpHeaders
    };
    return this.http.post<any>(url, value,  options);
  }

  getPinCodeDetails(input: any) {
    const url = `${this.postalCodeApi}${input}`;
    return this.http.get<any>(url);
  }
}
