package org.test;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.entity.ItemCost;
import org.entity.ItemCostId;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class ItemCostTest {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("testPU");
        EntityManager em = emf.createEntityManager();

        em.getTransaction().begin();

        // Create a sample ItemCost object
        ItemCost item = new ItemCost();
        item.setCorpMiLoc("LOC1");
        item.setItemNo("ITEM123");
        item.setCostCode("A");
        item.setCostingGroupNo("001");
        item.setCostingSeqNo("SEQ1");
        item.setIc(new BigDecimal("123.456"));
        item.setItemUom("KG");
        item.setItemWeight(new BigDecimal("10.5"));
        item.setLaborCost(new BigDecimal("50.0"));
        item.setListPrice(new BigDecimal("200.0"));
        item.setMaterialCost(new BigDecimal("100.0"));
        item.setObsoleteFlag("N");
        item.setPopCodeCorp("PC");
        item.setPreCostChgDate(LocalDate.now());
        item.setPreIc(new BigDecimal("120.0"));
        item.setPreListPrice(new BigDecimal("190.0"));
        item.setPreMicost(new BigDecimal("110.0"));
        item.setPrepriceIn(new BigDecimal("115.0"));
        item.setPreVndCost(new BigDecimal("105.0"));
        item.setRealCostChgDate(LocalDate.now());
        item.setTransferUom("KG");
        item.setTransferWeight(new BigDecimal("10.0"));
        item.setTransferWtUom("KG");
        item.setVndCost(new BigDecimal("95.0"));
        item.setCreationUserid("admin");
        item.setCreationTmstmp(LocalDateTime.now());
        item.setLastUpdTmstmp(LocalDateTime.now());
        item.setObsoleteEffDate(LocalDate.now());
        item.setMarketPrice(new BigDecimal("210.0"));
        item.setMarketPriceUpd("Y");
        item.setOemPrice(new BigDecimal("220.0"));
        item.setPreOemPrice(new BigDecimal("215.0"));
        item.setExcludeFromTax("N");
        item.setZeroMicost("N");
        item.setPPifDimUom("CM");
        item.setPPifLength(new BigDecimal("100.0"));
        item.setPPifWidth(new BigDecimal("50.0"));
        item.setPPifHeight(new BigDecimal("30.0"));
        item.setMfrItemUom("KG");

        // Persist the object
        em.persist(item);

        em.getTransaction().commit();
        em.close();
        emf.close();

        System.out.println("ItemCost saved successfully!");
    }
}