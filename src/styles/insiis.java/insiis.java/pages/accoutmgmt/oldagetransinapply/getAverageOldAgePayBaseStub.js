//ODA Generated JavaScript Stub for OldageTransinApplyVS.java.getAverageOldAgePayBase
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAverageOldAgePayBaseStub.js"></script>
function getAverageOldAgePayBase(aae058,eac003,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae058 = aae058;
  ODA_TRANSMIT_OBJECT.eac003 = eac003;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/accoutmgmt/oldagetransinapply/GetAverageOldAgePayBaseAction.do?method=getAverageOldAgePayBase',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

