ARG BASE_IMAGE
FROM ${BASE_IMAGE}

ARG VERSION=0.0.1-SNAPSHOT
ENV VERSION=${VERSION}

RUN mkdir -p /kimprun/service/demo
COPY demo-api/build/libs/demo-api-${VERSIOn}.jar    /kimprun/service/demo/demo-api-${VERSION}.jar
COPY entrypoint.sh