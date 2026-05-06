//ODA Generated JavaScript Stub for InsureTakeLandVS.java.getUnitsInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getUnitsInfoStub.js"></script>
function getUnitsInfo(eab014,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eab014 = eab014;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/insuresynthesize/GetUnitsInfoAction.do?method=getUnitsInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

