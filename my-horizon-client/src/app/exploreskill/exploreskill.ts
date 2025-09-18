import { MatPaginator, MatPaginatorModule } from '@angular/material/paginator';
import { MatTableDataSource, MatTableModule } from '@angular/material/table';
import { MatButtonModule } from '@angular/material/button';
import { MatDialog } from '@angular/material/dialog';
import { Router } from '@angular/router';
import { HttpClient } from '@angular/common/http';
import { AfterViewInit, Component, OnInit, ViewChild, inject } from '@angular/core';

@Component({
  selector: 'app-exploreskill',
  imports: [MatTableModule, MatPaginatorModule, MatButtonModule],
  templateUrl: './exploreskill.html',
  styleUrl: './exploreskill.scss'
})
export class Exploreskill implements OnInit {
  constructor(private http: HttpClient,
              private router: Router) { 
                
              }
  // http= inject(HttpClient)
  // skillList: any[] = []
  ngOnInit(): void {
    this.getAllSkills()
  }

  getAllSkills() {
    // debugger;
    this.http.get(('http://127.0.0.1:8000/skills/')).subscribe((result: any) => {
      // debugger;
      // this.skillList = result
      this.dataSource.data = result
      console.log(this.dataSource.data);
    })
  }

  displayedColumns: string[] = ['sno', 'skill_code', 'skill_type', 'skill_name', 'actions'];
  // dataSource = new MatTableDataSource<PeriodicElement>(ELEMENT_DATA);
  dataSource = new MatTableDataSource<any>([]);  // start with empty data

  @ViewChild(MatPaginator) paginator!: MatPaginator;

  // ngAfterViewInit() {
  //   this.dataSource.paginator = this.paginator;
  // }

  navigateToAddSkill() {
    this.router.navigate(['exploreskill/add-skill']);
  }
}

export interface PeriodicElement {
  name: string;
  weight: number;
  symbol: string;
}


const ELEMENT_DATA: PeriodicElement[] = [
  { name: 'Hydrogen', weight: 1.0079, symbol: 'H' },
  { name: 'Helium', weight: 4.0026, symbol: 'He' },
  { name: 'Lithium', weight: 6.941, symbol: 'Li' },
  { name: 'Beryllium', weight: 9.0122, symbol: 'Be' },
  { name: 'Boron', weight: 10.811, symbol: 'B' },
  { name: 'Carbon', weight: 12.0107, symbol: 'C' },
  { name: 'Nitrogen', weight: 14.0067, symbol: 'N' },
  { name: 'Oxygen', weight: 15.9994, symbol: 'O' },
  { name: 'Fluorine', weight: 18.9984, symbol: 'F' },
  {  name: 'Neon', weight: 20.1797, symbol: 'Ne' },
  {  name: 'Sodium', weight: 22.9897, symbol: 'Na' },
  {  name: 'Magnesium', weight: 24.305, symbol: 'Mg' },
  {  name: 'Aluminum', weight: 26.9815, symbol: 'Al' },
  {  name: 'Silicon', weight: 28.0855, symbol: 'Si' },
  {  name: 'Phosphorus', weight: 30.9738, symbol: 'P' },
  {  name: 'Sulfur', weight: 32.065, symbol: 'S' },
  {  name: 'Chlorine', weight: 35.453, symbol: 'Cl' },
  {  name: 'Argon', weight: 39.948, symbol: 'Ar' },
  {  name: 'Potassium', weight: 39.0983, symbol: 'K' },
  {  name: 'Calcium', weight: 40.078, symbol: 'Ca' },
];