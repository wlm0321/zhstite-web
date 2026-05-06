//ODA Generated JavaScript Stub for OldageTransinApplyVS.java.checkPersonAae140
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkPersonAae140Stub.js"></script>
function checkPersonAae140(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/accoutmgmt/oldagetransinapply/CheckPersonAae140Action.do?method=checkPersonAae140',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

