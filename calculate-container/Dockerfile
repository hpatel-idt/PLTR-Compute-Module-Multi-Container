FROM python:3.12-slim

WORKDIR /app
COPY containerCalculate.py requirements.txt ./

RUN pip install --no-cache-dir -r requirements.txt

USER 5000
EXPOSE 5000
CMD ["python", "containerCalculate.py"]
