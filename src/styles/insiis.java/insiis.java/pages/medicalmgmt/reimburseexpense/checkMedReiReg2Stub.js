//ODA Generated JavaScript Stub for ReiExpVS.java.checkMedReiReg2
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkMedReiReg2Stub.js"></script>
function checkMedReiReg2(qemDTO,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.qemDTO = qemDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/reimburseexpense/CheckMedReiReg2Action.do?method=checkMedReiReg2',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

