import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { Router } from '@angular/router';
import { FeedbackService } from 'src/app/services/feedback.service';
import { Feedback } from 'src/app/models/feedback.model';

@Component({
  selector: 'app-useraddfeedback',
  templateUrl: './useraddfeedback.component.html',
  styleUrls: ['./useraddfeedback.component.css']
})
export class UseraddfeedbackComponent implements OnInit {
  feedbackForm: FormGroup;
  errorMessage = '';
  isUserLoggedIn = false;
  isLoading:boolean=false;
  readonly emojiReactions: { rating: number; emoji: string; label: string }[] = [
    { rating: 1, emoji: '😢', label: 'Crying' },
    { rating: 2, emoji: '😡', label: 'Angry' },
    { rating: 3, emoji: '😐', label: 'Neutral' },
    { rating: 4, emoji: '😊', label: 'Happy' },
    { rating: 5, emoji: '😍', label: 'Love it' }
  ];

  constructor(
    private fb: FormBuilder,
    private feedbackService: FeedbackService,
    private router: Router
  ) {
    this.feedbackForm = this.fb.group({
      message: ['', Validators.required],
      rating: [null, [Validators.required, Validators.min(1), Validators.max(5)]]
    });
  }

  ngOnInit(): void {
    const userId = localStorage.getItem('userId');
    const userRole = localStorage.getItem('userRole');

    this.isUserLoggedIn = !!userId && userRole === 'USER';

    if (!this.isUserLoggedIn) {
      this.errorMessage = 'Unauthorized access. Only users can submit feedback.';
    }
  }


  onSubmit(): void{
    if (!this.isUserLoggedIn || this.feedbackForm.invalid) return;
    this.isLoading=true;
  
    const userId = localStorage.getItem('userId');
    if (!userId) {
      this.errorMessage = 'User ID not found. Please log in again.';
      return;
    }
  
    const feedback: Feedback = {
      ...this.feedbackForm.value,
      user: { userId: +userId }
    };
  
    this.feedbackService.createFeedback(feedback).subscribe((result) => {
      if (result) {
        this.router.navigate(['/user/feedbacks']);
      } else {
        this.errorMessage = 'Failed to submit feedback. Please try again.';
        this.isLoading=false;
      }
    });
  }
  
  onReset(): void {
    this.feedbackForm.reset();
    this.errorMessage = '';
  }

  selectRating(rating: number): void {
    this.feedbackForm.get('rating')?.setValue(rating);
  }

  isSelected(rating: number): boolean {
    return this.feedbackForm.get('rating')?.value === rating;
  }
}
