//ODA Generated JavaScript Stub for OldageTransinApplyVS.java.aae140check
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="aae140checkStub.js"></script>
function aae140check(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/accoutmgmt/oldagetransinapply/Aae140checkAction.do?method=aae140check',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

