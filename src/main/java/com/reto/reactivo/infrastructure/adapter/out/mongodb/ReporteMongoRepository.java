package com.reto.reactivo.infrastructure.adapter.out.mongodb;

import com.reto.reactivo.domain.model.ReporteBootcamp;
import com.reto.reactivo.domain.port.out.ReportePersistencePort;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.ReactiveMongoTemplate;
import org.springframework.data.mongodb.core.aggregation.Aggregation;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
public class ReporteMongoRepository implements ReportePersistencePort {

    private final ReactiveMongoTemplate mongoTemplate;

    public ReporteMongoRepository(ReactiveMongoTemplate mongoTemplate) {
        this.mongoTemplate = mongoTemplate;
    }

    @Override
    public Mono<ReporteBootcamp> save(ReporteBootcamp reporte) {
        return mongoTemplate.save(reporte);
    }

    @Override
    public Mono<ReporteBootcamp> findTopByOrderByCantidadPersonasInscritasDesc() {
        Aggregation aggregation = Aggregation.newAggregation(
                Aggregation.sort(Sort.Direction.DESC, "cantidadPersonasInscritas"),
                Aggregation.limit(1)
        );

        return mongoTemplate.aggregate(aggregation, ReporteBootcamp.class, ReporteBootcamp.class)
                .next()
                .defaultIfEmpty(new ReporteBootcamp()); // o manejar vacío según necesites
    }
}
