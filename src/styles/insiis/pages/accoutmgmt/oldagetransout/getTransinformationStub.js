//ODA Generated JavaScript Stub for OldageTransOutVS.java.getTransinformation
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getTransinformationStub.js"></script>
function getTransinformation(aac078,aae140,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac078 = aac078;
  ODA_TRANSMIT_OBJECT.aae140 = aae140;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/accoutmgmt/oldagetransout/GetTransinformationAction.do?method=getTransinformation',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

