SELECT project.NAME,
       DATEDIFF('MONTH', project.START_DATE, project.FINISH_DATE)
       * SUM(worker.SALARY) AS PRICE
FROM project
JOIN project_worker ON project.ID = project_worker.PROJECT_ID
JOIN worker ON project_worker.WORKER_ID = worker.ID
GROUP BY project.ID, project.NAME, project.START_DATE, project.FINISH_DATE
ORDER BY PRICE DESC;
