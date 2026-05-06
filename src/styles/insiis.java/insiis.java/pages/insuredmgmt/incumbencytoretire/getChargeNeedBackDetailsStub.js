//ODA Generated JavaScript Stub for IncumbencyToRetireVS.java.getChargeNeedBackDetails
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getChargeNeedBackDetailsStub.js"></script>
function getChargeNeedBackDetails(aac001,aae035,eac002,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aae035 = aae035;
  ODA_TRANSMIT_OBJECT.eac002 = eac002;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/incumbencytoretire/GetChargeNeedBackDetailsAction.do?method=getChargeNeedBackDetails',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

