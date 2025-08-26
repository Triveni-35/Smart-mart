import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { Feedback } from 'src/app/models/feedback.model';
import { FeedbackService } from 'src/app/services/feedback.service';

@Component({
  selector: 'app-userviewfeedback',
  templateUrl: './userviewfeedback.component.html',
  styleUrls: ['./userviewfeedback.component.css']
})
export class UserviewfeedbackComponent implements OnInit {
  feedbackList: Feedback[] = [];
  filteredFeedbackList: Feedback[] = [];
  errorMessage = '';
  isLoading = true;
  isdelLoading=false;

  searchTerm = '';
  sortOption: 'none' | 'asc' | 'desc' = 'none';

  isDeleteModalOpen = false;
  selectedFeedbackId: number | null = null;

  readonly emojiReactions: string[] = ['😢', '😡', '😐', '😊', '😍'];

  constructor(
    private feedbackService: FeedbackService,
    private router: Router,
    private route: ActivatedRoute
  ) {}

  ngOnInit(): void {
    this.loadFeedback();
  }

  private loadFeedback(): void {
    const userId = localStorage.getItem('userId');
    if (!userId) {
      this.setError('Please log in again.');
      return;
    }
  
    this.feedbackService.getFeedbackByUserId(+userId).subscribe((result) => {
      this.isLoading = false;
  
      if (Array.isArray(result) && result.length > 0) {
        this.feedbackList = result;
        this.filteredFeedbackList = [...result];
        this.errorMessage = '';
        this.applyFilters();
      } else {
        this.feedbackList = [];
        this.filteredFeedbackList = [];
        this.errorMessage = 'Post feedback — we would love to hear from you! 😁';
      }
    }, (error) => {
      this.isLoading = false;
      if (error.status === 409) {
        this.feedbackList = [];
        this.filteredFeedbackList = [];
        this.errorMessage = 'Post feedback — we would love to hear from you! 😁';
      } else {
        this.setError('Failed to load feedback. Please try again later.');
      }
    });
  }
  

  private setError(message: string): void {
    this.errorMessage = message;
    this.feedbackList = [];
    this.filteredFeedbackList = [];
    this.isLoading = false;
  }

  navigateToAddFeedback(): void {
    this.router.navigate(['/user/add-feedback']);
  }

  confirmDelete(): void {
    if (this.selectedFeedbackId === null) return;
    this.isdelLoading=true;

    this.feedbackService.deleteFeedback(this.selectedFeedbackId).subscribe((result) => {
      if (result) {
        this.feedbackList = this.feedbackList.filter(
          feedback => feedback.feedbackId !== this.selectedFeedbackId
          );
        this.isdelLoading=false
        this.applyFilters();
      } else {
        this.errorMessage = 'Failed to delete feedback. Please try again.';
      }
      this.closeDeleteModal();
    }, () => {
      this.errorMessage = 'Error deleting feedback. Please try again.';
      this.closeDeleteModal();
    });
  }

  openDeleteModal(feedbackId: number): void {
    this.selectedFeedbackId = feedbackId;
    this.isDeleteModalOpen = true;
  }

  closeDeleteModal(): void {
    this.isDeleteModalOpen = false;
    this.selectedFeedbackId = null;
  }

  onSearch(): void {
    this.applyFilters();
  }

  onSortChange(): void {
    this.applyFilters();
  }

  private applyFilters(): void {
    const term = this.searchTerm.trim().toLowerCase();

    let filtered = this.feedbackList.filter(feedback =>
      feedback.message.toLowerCase().includes(term)
    );

    if (this.sortOption === 'asc') {
      filtered.sort((a, b) => a.rating - b.rating);
    } else if (this.sortOption === 'desc') {
      filtered.sort((a, b) => b.rating - a.rating);
    }

    this.filteredFeedbackList = filtered;
  }
}
