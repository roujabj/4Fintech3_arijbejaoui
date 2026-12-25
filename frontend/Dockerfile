FROM node:24-alpine AS build
WORKDIR /app

COPY package.json package-lock.json ./
RUN npm ci --maxsockets=3 --fetch-retries=3 --no-audit --loglevel=http

COPY . .
RUN npm run build -- --configuration production --output-path=dist/frontend

FROM nginx:alpine
COPY --from=build /app/dist/frontend/browser/ /usr/share/nginx/html/
COPY nginx.conf /etc/nginx/conf.d/default.conf

EXPOSE 80
