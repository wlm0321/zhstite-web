//ODA Generated JavaScript Stub for MedOrgMgmtVS.java.getPersonTypeInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPersonTypeInfoStub.js"></script>
function getPersonTypeInfo(succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/medorgmgmt/GetPersonTypeInfoAction.do?method=getPersonTypeInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

