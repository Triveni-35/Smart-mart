
import { Component, OnInit } from '@angular/core';
import { User } from 'src/app/models/user.model';
import { UserService } from 'src/app/services/user.service';

@Component({
  selector: 'app-adminviewuserdetails',
  templateUrl: './adminviewuserdetails.component.html',
  styleUrls: ['./adminviewuserdetails.component.css']
})
export class AdminviewuserdetailsComponent implements OnInit {
  users: User[] = [];
  currentPage: number = 1;
  itemsPerPage: number = 5;
  totalPages: number = 0;
  selectedUserId: number | null = null;
  mobileVisibility: { [key: number]: boolean } = {};
  isLoading = true;
  isConfirm = false;
  searchTerm: string = '';

  constructor(private userService: UserService) {}

  ngOnInit(): void {
    this.loadUsers();
  }

  loadUsers(): void {
    this.isLoading = true;
    this.userService.getUsers().subscribe(
      (data) => {
        this.users = data.filter(user => user.userRole === 'USER');
        this.totalPages = Math.ceil(this.users.length / this.itemsPerPage);
        this.isLoading = false;
      },
      (error) => {
        console.error('Error fetching users:', error);
        this.isLoading = false;
      }
    );
  }

  confirmDelete(userId: number): void {
    this.selectedUserId = userId;
    this.isConfirm = true;
  }

  cancelDelete(): void {
    this.selectedUserId = null;
    this.isConfirm = false;
  }

  deleteUser(): void {
    if (this.selectedUserId !== null) {
      this.userService.deleteUser(this.selectedUserId).subscribe(
        () => {
          this.loadUsers();
          this.cancelDelete();
        },
        (error) => {
          console.error('Error deleting user:', error);
        }
      );
    }
  }

  paginatedUsers(): User[] {
    const filteredUsers = this.users.filter(user =>
      user.username.toLowerCase().includes(this.searchTerm.toLowerCase()) ||
      user.email.toLowerCase().includes(this.searchTerm.toLowerCase())
    );

    const startIndex = (this.currentPage - 1) * this.itemsPerPage;
    return filteredUsers.slice(startIndex, startIndex + this.itemsPerPage);
  }

  changePage(page: number): void {
    if (page >= 1 && page <= this.totalPages) {
      this.currentPage = page;
    }
  }

  totalPagesArray(): number[] {
    return Array(this.totalPages).fill(0).map((_, i) => i + 1);
  }

  toggleMobileVisibility(userId: number): void {
    this.mobileVisibility[userId] = !this.mobileVisibility[userId];
  }
}
