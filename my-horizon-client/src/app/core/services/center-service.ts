import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { environment } from '../../../environments/environment';
import { Constants } from '../../api/constant';

@Injectable({
  providedIn: 'root'
})
export class CenterService {
  private http = inject(HttpClient);

  baseOpportUrl = environment.serviceUrl;
  getAllCenters: string = Constants.GET_ALL_CENTERS;
  addCenter: string = Constants.ADD_CENTER;
  editCenter: string = Constants.EDIT_CENTER;
  getCenterById: string = Constants.GET_CENTER_BY_ID;
  postalCodeApi: string = Constants.POSTAL_CODE_API;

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

  getCenterDataById(centerId: any){
    const url = this.baseOpportUrl + this.getCenterById + '/' + centerId;
    return this.http.get<any>(url);
  }

  getPinCodeDetails(input: any) {
    const url = `${this.postalCodeApi}${input}`;
    return this.http.get<any>(url);
  }
}
