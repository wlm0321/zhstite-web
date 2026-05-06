//ODA Generated JavaScript Stub for MedOrgMgmtVS.java.findPersonTypeInfo
//Insert following javascript code to invoke this method: 
//<script type="text/javascript" src="findPersonTypeInfoStub.js"></script>
function findPersonTypeInfo(aaz107,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz107 = aaz107;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/medorgmgmt/FindPersonTypeInfoAction.do?method=findPersonTypeInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

