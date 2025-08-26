import { Component, OnInit } from '@angular/core';
import { FeedbackService } from 'src/app/services/feedback.service';
import { Feedback } from 'src/app/models/feedback.model';
import { User } from 'src/app/models/user.model';

@Component({
  selector: 'app-adminviewfeedback',
  templateUrl: './adminviewfeedback.component.html',
  styleUrls: ['./adminviewfeedback.component.css']
})
export class AdminviewfeedbackComponent implements OnInit {
  feedbackList: Feedback[] = [];
  filteredFeedbackList: Feedback[] = [];
  selectedUser: User | null = null;

  errorMessage = '';
  isLoading = true;
  isModalOpen = false;

  searchTerm = '';
  selectedRating: number | 'All' = 'All';
  readonly ratingOptions: (number | 'All')[] = ['All', 1, 2, 3, 4, 5];
  readonly emojiReactions: string[] = ['😢', '😡', '😐', '😊', '😍'];

  constructor(private readonly feedbackService: FeedbackService) { }

  ngOnInit(): void {
    if (!this.isAdminUser()) {
      this.errorMessage = 'Unauthorized access.';
      this.isLoading = false;
      return;
    }
    this.loadFeedback();
  }

  private isAdminUser(): boolean {
    return localStorage.getItem('userRole') === 'ADMIN';
  }
  private loadFeedback(): void {
    this.feedbackService.getAllFeedback().subscribe(
      (result) => {
        this.feedbackList = result;
        this.filteredFeedbackList = result;
        this.isLoading = false;
        this.errorMessage = result.length === 0 ? 'No users have posted any feedback yet.' : '';
      },
      (error) => {
        if (error.status === 404) {
          this.errorMessage = 'No users have posted any feedback yet.';
        } else {
          this.errorMessage = 'Failed to load feedback. Please try again later.';
        }
        this.isLoading = false;
      }
    );
  }
  
  

  applyFilters(): void {
    const term = this.searchTerm.trim().toLowerCase();
    const ratingFilter = this.selectedRating === 'All' ? null : Number(this.selectedRating);

    this.filteredFeedbackList = this.feedbackList.filter(fb => {
      const matchesSearch =
        fb.message?.toLowerCase().includes(term) ||
        fb.user?.username?.toLowerCase().includes(term);

      const matchesRating = ratingFilter === null || fb.rating === ratingFilter;

      return matchesSearch && matchesRating;
    });
  }

  openUserModal(user: User | undefined): void {
    this.selectedUser = user ?? null;
    this.isModalOpen = true;
  }

  closeUserModal(): void {
    this.isModalOpen = false;
    this.selectedUser = null;
  }

  getUsername(user: User | undefined): string {
    return user?.username ?? 'N/A';
  }

  getEmoji(rating: number): string {
    return this.emojiReactions[rating - 1] ?? '❓';
  }
}
