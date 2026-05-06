//ODA Generated JavaScript Stub for transactMedicinalRecordRegisterVS.java.getKc56
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getKc56Stub.js"></script>
function getKc56(prrdto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.prrdto = prrdto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/transactMedicinalRecordRegister/GetKc56Action.do?method=getKc56',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

