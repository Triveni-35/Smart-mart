import { Component, OnInit } from '@angular/core';

@Component({
  selector: 'app-about-us',
  templateUrl: './about-us.component.html',
  styleUrls: ['./about-us.component.css']
})
export class AboutUsComponent implements OnInit {
  
teamMembers: any[] = [
  { name: 'Hari'},
  { name: 'Deva'},
  { name: 'Triveni'},
  { name: 'Keerthana'},
  { name: 'Daksh'},
  { name: 'Shubhajit'}
];

  constructor() { }

  ngOnInit(): void {
  }

}
