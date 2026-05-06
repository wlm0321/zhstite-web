//ODA Generated JavaScript Stub for OldageTransoutApplyVS.java.getPersonJbInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPersonJbInfoStub.js"></script>
function getPersonJbInfo(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/accoutmgmt/oldagetransoutapply/GetPersonJbInfoAction.do?method=getPersonJbInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

