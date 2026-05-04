/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.delivert._00003_models._002_dao;

import com.delivert._00003_models._003_entities.FeedbackControl;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

/**
 *
 * @author victus
 */
@Stateless
public class FeedbackControlFacade extends AbstractFacade<FeedbackControl> {

    @PersistenceContext(unitName = "com.mycompany_onlinedelivery_war_1.0-SNAPSHOTPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public FeedbackControlFacade() {
        super(FeedbackControl.class);
    }
    
}
