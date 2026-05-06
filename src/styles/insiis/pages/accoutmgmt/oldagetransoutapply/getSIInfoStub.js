//ODA Generated JavaScript Stub for OldageTransoutApplyVS.java.getSIInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getSIInfoStub.js"></script>
function getSIInfo(aac079,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac079 = aac079;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/accoutmgmt/oldagetransoutapply/GetSIInfoAction.do?method=getSIInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

