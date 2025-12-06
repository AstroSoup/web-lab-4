FROM nginx:latest

COPY config/nginx/nginx.conf /etc/nginx/nginx.conf
COPY config/nginx/certs /etc/nginx/certs
# COPY frontend/host/dist usr/share/nginx/html

EXPOSE 80 443

ENTRYPOINT ["nginx", "-c", "/etc/nginx/nginx.conf"]
CMD ["-g", "daemon off;"]