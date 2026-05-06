//ODA Generated JavaScript Stub for MedOrgMgmtRecordVS.java.findPersonTypeInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="findPersonTypeInfoStub.js"></script>
function findPersonTypeInfo(aaz106,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz106 = aaz106;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/medorgmgmtrecord/FindPersonTypeInfoAction.do?method=findPersonTypeInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

