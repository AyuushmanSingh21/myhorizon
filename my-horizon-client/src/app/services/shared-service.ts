import { Injectable } from '@angular/core';
import { BehaviorSubject } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class SharedService {
  
private dataSource = new BehaviorSubject<any>(null);
  editCenterData = this.dataSource.asObservable();

  centerEditData(data: any) {
    this.dataSource.next(data);
  }

}
