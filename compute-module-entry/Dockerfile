FROM python:3.12-slim

WORKDIR /app
COPY compute_module_entry.py requirements.txt ./

RUN pip install --no-cache-dir -r requirements.txt

USER 5000
EXPOSE 5000
EXPOSE 8080
CMD ["python", "compute_module_entry.py"]
