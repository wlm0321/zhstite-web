//ODA Generated JavaScript Stub for MedFeeReimburseVS.java.checkMedReiReg1
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkMedReiReg1Stub.js"></script>
function checkMedReiReg1(qemDTO,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.qemDTO = qemDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/injurymgmt/medfeereimburse/CheckMedReiReg1Action.do?method=checkMedReiReg1',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

