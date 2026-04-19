FROM oraclelinux:8-slim

RUN microdnf install -y oracle-instantclient-release-el8 && \
    microdnf install -y oracle-instantclient-sqlplus && \
    microdnf clean all

COPY query.sh /usr/local/bin/query.sh
RUN chmod +x /usr/local/bin/query.sh

ENTRYPOINT ["query.sh"]
