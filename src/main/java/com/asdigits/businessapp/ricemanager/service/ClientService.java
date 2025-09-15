package com.asdigits.businessapp.ricemanager.service;

import com.asdigits.businessapp.ricemanager.model.CarteStatistique;
import com.asdigits.businessapp.ricemanager.model.Client;
import com.asdigits.businessapp.ricemanager.repo.ClientRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.YearMonth;
import java.time.ZoneId;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class ClientService {
    @Autowired
    ClientRepo clientRepo;

    public List<Client> findAll(){
        return clientRepo.findAll();
    }

    public Client save(Client cl){
        return clientRepo.save(cl);
    }

    public Client findById(UUID id){
        return clientRepo.findById(id).orElse(null);
    }

    public Boolean delete(UUID uuid){
        try {
            Client cl=findById(uuid);
            if(cl!=null) {
                clientRepo.delete(cl);
                return true;
            }
        }catch (Exception exception){

        }
        return false;
    }

    public void deleteById(UUID id) {
        clientRepo.deleteById(id);
    }

    public CarteStatistique getCarteStatistique(){
        List<Client> clients=clientRepo.findAll();
        Map<YearMonth, Long> clientsParMois = clients.stream()
                .collect(Collectors.groupingBy(
                        c -> YearMonth.from(c.getDateCreation()), // pas de toInstant()
                        Collectors.counting()
                ));

        YearMonth moisActuel = YearMonth.now();
        YearMonth moisPrecedent = moisActuel.minusMonths(1);

        long totalActuel = clientsParMois.getOrDefault(moisActuel, 0L);
        long totalPrecedent = clientsParMois.getOrDefault(moisPrecedent, 0L);

        double variation = (totalPrecedent == 0) ? 100.0
                : ((double) (totalActuel - totalPrecedent) / totalPrecedent) * 100;

        CarteStatistique carteStatistique=new CarteStatistique("Total des clients", String.valueOf(clients.size()),
                "bi-people-fill", "bg-primary text-primary", "+"+variation+"%", true);
        if (variation<0)
            carteStatistique=new CarteStatistique("Total des clients", String.valueOf(clients.size()),
                    "bi-people-fill", "bg-primary text-primary", "-"+variation+"%", false);

        return carteStatistique;
    }

}
