//ODA Generated JavaScript Stub for TerminateRegVS.java.getChargeNeedBackDetails
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getChargeNeedBackDetailsStub.js"></script>
function getChargeNeedBackDetails(aac001,aaz001,aae035,eac002,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.aae035 = aae035;
  ODA_TRANSMIT_OBJECT.eac002 = eac002;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/terminatereg/GetChargeNeedBackDetailsAction.do?method=getChargeNeedBackDetails',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

