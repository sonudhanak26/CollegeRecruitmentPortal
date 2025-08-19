# CollegeRecruitmentPortal (JSP/Servlets + MySQL)

A minimal working portal with: register/login (admin or student), post jobs (admin), list & apply (student).

## Quick Start (Eclipse + Tomcat)

1. Install JDK 8+ and MySQL 8+.
2. Create DB & tables:
   ```sql
   SOURCE schema.sql;
   ```
3. Import in Eclipse: **File → Import → Existing Maven Projects** → select this folder.
4. Open `src/main/webapp/WEB-INF/db.properties` and set your MySQL `db.user` and `db.password`.
5. Add to Tomcat (Right click project → Run As → Run on Server) or `mvn clean package` and deploy the generated `target/CollegeRecruitmentPortal.war` to Tomcat `webapps/`.

### Default URLs
- Home: `http://localhost:8080/CollegeRecruitmentPortal/`
- Login: `/login.jsp`
- Register: `/register.jsp`
- Admin Dashboard: `/admin/dashboard.jsp`
- Student Dashboard: `/student/dashboard.jsp`
- Jobs: `/jobs`

### Create first Admin
Register with role **Admin** from `/register.jsp`.

## Tech
- Java 8, JSP/Servlet 4.0
- JDBC (MySQL Connector/J)
- JSTL
- Pico.css for quick styling

## GitHub Upload (CLI)
```bash
cd CollegeRecruitmentPortal
git init
git add .
git commit -m "Initial commit: CollegeRecruitmentPortal JSP/Servlets"
git branch -M main
# create an empty repo on GitHub first, then:
git remote add origin https://github.com/<your-username>/CollegeRecruitmentPortal.git
git push -u origin main
```
