//ODA Generated JavaScript Stub for TreatmentcoverVS.java.checkKk06
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkKk06Stub.js"></script>
function checkKk06(aaz001,ab01Data,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.ab01Data = ab01Data;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/treatmentcover/CheckKk06Action.do?method=checkKk06',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

