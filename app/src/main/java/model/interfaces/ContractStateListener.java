package model.interfaces;

import model.Contract;

/**
 * ContractStateListener interface.
 */
public interface ContractStateListener {
  public void onContractStateChanged(Contract contract);

}
