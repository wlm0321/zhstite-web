//ODA Generated JavaScript Stub for OldageTransoutApplyVS.java.DBaccoutAlert
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="DBaccoutAlertStub.js"></script>
function DBaccoutAlert(aac001,eac040,aaz159,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.eac040 = eac040;
  ODA_TRANSMIT_OBJECT.aaz159 = aaz159;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/accoutmgmt/oldagetransoutapply/DBaccoutAlertAction.do?method=DBaccoutAlert',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

