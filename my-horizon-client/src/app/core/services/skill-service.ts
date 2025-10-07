import { Injectable } from '@angular/core';
import { HttpClient,HttpHeaders } from '@angular/common/http';
import { environment } from '../../../environments/environment';
import { Constants } from '../../api/constant';

@Injectable({
  providedIn: 'root'
})
export class SkillService {
  baseOpportUrl = environment.serviceUrl;
  getAllSkills: string = Constants.GET_ALL_SKILLS;

  constructor(private http: HttpClient){}

  getAllSkillsList() {
    const url = this.baseOpportUrl + this.getAllSkills
    return this.http.get<any>(url);}
  
}
