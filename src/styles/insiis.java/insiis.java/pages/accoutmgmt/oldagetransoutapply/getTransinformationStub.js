//ODA Generated JavaScript Stub for OldageTransoutApplyVS.java.getTransinformation
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getTransinformationStub.js"></script>
function getTransinformation(aac078,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac078 = aac078;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/accoutmgmt/oldagetransoutapply/GetTransinformationAction.do?method=getTransinformation',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

