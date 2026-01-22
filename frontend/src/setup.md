# Quick Setup Guide

## Step-by-Step Instructions

### 1. Setup Frontend Structure

First, make sure you're in the `frontend` directory of your project:

```bash
cd gen-alpha-platform/frontend
```

### 2. Create All Files

Copy all the provided files into their respective locations:

**Root Level Files:**

* `package.json`
* `tsconfig.json`
* `tsconfig.node.json`
* `vite.config.ts`
* `tailwind.config.js`
* `postcss.config.js`
* `index.html`
* `.gitignore`
* `README.md`

**Source Files (src/):**

* `src/main.tsx`
* `src/App.tsx`
* `src/index.css`

**Types (src/types/):**

* `src/types/index.ts`

**Services (src/services/):**

* `src/services/api.ts`
* `src/services/authService.ts`
* `src/services/lessonService.ts`
* `src/services/conceptService.ts`
* `src/services/quizService.ts`
* `src/services/progressService.ts`
* `src/services/achievementService.ts`

**Contexts (src/contexts/):**

* `src/contexts/AuthContext.tsx`

**Common Components (src/components/common/):**

* `src/components/common/Button.tsx`
* `src/components/common/Card.tsx`
* `src/components/common/Input.tsx`
* `src/components/common/Textarea.tsx`
* `src/components/common/Loader.tsx`

**Layout Components (src/components/layout/):**

* `src/components/layout/Navbar.tsx`
* `src/components/layout/Layout.tsx`

**Pages (src/pages/):**

* `src/pages/HomePage.tsx`
* `src/pages/LoginPage.tsx`
* `src/pages/RegisterPage.tsx`
* `src/pages/LessonsPage.tsx`
* `src/pages/LessonDetailPage.tsx`
* `src/pages/ConceptsPage.tsx`
* `src/pages/AchievementsPage.tsx`
* `src/pages/ContributePage.tsx`

### 3. Install Dependencies

```bash
npm install
```

This will install all required packages including React, TypeScript, Vite, Tailwind CSS, and other dependencies.

### 4. Start Your Backend

Make sure your Spring Boot backend is running first:

```bash
cd ../backend
./mvnw spring-boot:run
```

The backend should be accessible at `http://localhost:8080`

### 5. Start the Frontend

In a new terminal, from the frontend directory:

```bash
npm run dev
```

The frontend will start at `http://localhost:3000`

### 6. Test the Application

1. Open your browser to `http://localhost:3000`
2. Register a new account (choose "Contributor" role to create content)
3. Login with your credentials
4. Try creating a concept or lesson
5. Browse lessons and concepts

## Verifying Backend Connection

Test if the backend is running:

```bash
curl http://localhost:8080/api/hello
```

Should return: `Hello, Gen-Alpha!`

## Troubleshooting

### Port Already in Use

If port 3000 is already in use, Vite will automatically try the next available port (3001, 3002, etc.).

### Backend Connection Issues

1. Check backend is running: `http://localhost:8080/api/hello`
2. Check CORS settings in `application.properties`
3. Check browser console for error messages

### Build Errors

If you get TypeScript errors:

```bash
npm run build
```

This will show you exactly what needs to be fixed.

## What You Should See

### Home Page

* Welcome message
* Feature cards
* "How It Works" section

### After Login

* Navbar with your username
* Links to Lessons, Concepts, Contribute, Achievements
* Logout button

### Lessons Page

* Grid of published lessons
* Click to view details

### Lesson Detail Page

* Lesson title and description
* Learning objectives
* Concepts content
* Quiz (if available)
* Enroll button

### Contribute Page

* Forms to create concepts
* Forms to create lessons
* Success/error messages

## Next Steps

1. **Create Sample Data** : Use the Contribute page to create some concepts and lessons
2. **Test Moderation** : If you're a moderator/admin, approve the content
3. **Test Learning** : Enroll in lessons and take quizzes
4. **Check Achievements** : View your unlocked achievements

## Database Setup

Make sure your backend has:

* Flyway migrations run (creates all tables)
* Supabase PostgreSQL connection working
* Sample data seeded (optional)

## Common Backend Issues to Check

1. **JWT Secret** : Make sure `app.jwt.secret` is set in `application.properties`
2. **Database Connection** : Verify Supabase credentials are correct
3. **Roles** : Ensure user roles are created in database (LEARNER, CONTRIBUTOR, MODERATOR, ADMIN)
4. **CORS** : Verify CORS allows `http://localhost:3000`

## Production Deployment

When ready to deploy:

1. Update API URL in `vite.config.ts` or create `.env` file
2. Build the frontend: `npm run build`
3. Deploy the `dist` folder to your hosting service
4. Make sure backend CORS allows your production domain

## Support

If you encounter issues:

1. Check browser console for errors
2. Check backend logs
3. Verify all files are in correct locations
4. Ensure all dependencies are installed
