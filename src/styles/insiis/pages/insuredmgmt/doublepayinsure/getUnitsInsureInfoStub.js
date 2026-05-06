//ODA Generated JavaScript Stub for PayCutVS.java.getUnitsInsureInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getUnitsInsureInfoStub.js"></script>
function getUnitsInsureInfo(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/doublepayinsure/GetUnitsInsureInfoAction.do?method=getUnitsInsureInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

