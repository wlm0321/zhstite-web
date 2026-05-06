//ODA Generated JavaScript Stub for InsureRegVS.java.getUnitsLandInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getUnitsLandInfoStub.js"></script>
function getUnitsLandInfo(aab030,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aab030 = aab030;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/insurereg/GetUnitsLandInfoAction.do?method=getUnitsLandInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

