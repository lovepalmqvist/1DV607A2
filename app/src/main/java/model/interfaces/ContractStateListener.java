package model.interfaces;

import model.Contract;

public interface ContractStateListener {
  public void onContractStateChanged(Contract contract);

}
