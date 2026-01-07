package spring_7_DI.services;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Profile("uat")
@Service
public class DatasourceServiceUat implements DatasourceService {
    @Override
    public String getDatasource() {
        return "uat";
    }
}
