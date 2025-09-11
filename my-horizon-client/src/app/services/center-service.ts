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
  editCenter: string = Constants.EDIT_CENTERS;
  postalCodeApi: string = Constants.POSTAL_CODE_API;

  constructor(private http: HttpClient){}

  getCenters() {
    const url = this.baseOpportUrl + this.getAllCenters;
    return this.http.get<any>(url);
  }

  addCenterData(value: any) {
    const url = this.baseOpportUrl + this.addCenter;
    return this.http.post<any>(url, value);
  }

  editCenterData(centerName: any, centerId: any) {
    const url = this.baseOpportUrl + this.editCenter + '/' + centerId;
    return this.http.put<any>(url, centerName);
  }

  getPinCodeDetails(input: any) {
    const url = `${this.postalCodeApi}${input}`;
    return this.http.get<any>(url);
  }
}
