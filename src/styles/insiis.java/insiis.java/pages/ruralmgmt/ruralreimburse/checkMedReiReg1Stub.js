//ODA Generated JavaScript Stub for ReiExpVS.java.checkMedReiReg1
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkMedReiReg1Stub.js"></script>
function checkMedReiReg1(qemDTO,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.qemDTO = qemDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/reimburseexpense/CheckMedReiReg1Action.do?method=checkMedReiReg1',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

