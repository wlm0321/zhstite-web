//ODA Generated JavaScript Stub for DeferredContrApplyTownVS.java.getOrg
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getOrgStub.js"></script>
function getOrg(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/deferredcontrapplytown/GetOrgAction.do?method=getOrg',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

