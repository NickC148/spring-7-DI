package spring_7_DI.services;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;
@Profile({"dev", "default"})
@Service
public class DatasourceServiceDev implements DatasourceService {
    @Override
    public String getDatasource() {
        return "dev";
    }
}
