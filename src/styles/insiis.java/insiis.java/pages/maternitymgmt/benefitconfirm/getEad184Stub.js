//ODA Generated JavaScript Stub for MaternityBenefitConfirmVS.java.getEad184
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getEad184Stub.js"></script>
function getEad184(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/maternitymgmt/benefitconfirm/GetEad184Action.do?method=getEad184',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

