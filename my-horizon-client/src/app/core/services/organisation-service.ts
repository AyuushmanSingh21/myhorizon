import { Injectable } from '@angular/core';
import { environment } from '../../../environments/environment';
import { Constants } from '../../api/constant';
import { HttpClient } from '@angular/common/http';

@Injectable({
  providedIn: 'root'
})
export class OrganisationService {
  baseOpportUrl = environment.serviceUrl;
  getAllOrganisations: string = Constants.GET_ALL_ORGANISATIONS;
  addOrganisation: string = Constants.ADD_ORGANISATION;
  getOrganisationById: string = Constants.GET_ORGANISATION_BY_ID;
  editOrganisation: string = Constants.EDIT_ORGANISATION;

  constructor(private http: HttpClient) { }

  getOrganisations() {
    const url = this.baseOpportUrl + this.getAllOrganisations;
    return this.http.get<any>(url);
  }

  addOrganisationData(value: any) {
    const url = this.baseOpportUrl + this.addOrganisation;
    return this.http.post<any>(url, value);
  }

  getOrganisationDataById(organisationId: any){
    const url = this.baseOpportUrl + this.getOrganisationById + '/' + organisationId;
    return this.http.get<any>(url);
  }

  editOrganisationData(organisationName: any, organisationId: any) {
    const url = this.baseOpportUrl + this.editOrganisation + '/' + organisationId;
    return this.http.put<any>(url, organisationName);
  }

}
