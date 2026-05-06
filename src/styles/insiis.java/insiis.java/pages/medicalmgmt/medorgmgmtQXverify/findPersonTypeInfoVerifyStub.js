//ODA Generated JavaScript Stub for MedOrgMgmtVerifyVS.java.findPersonTypeInfoVerify
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="findPersonTypeInfoVerifyStub.js"></script>
function findPersonTypeInfoVerify(aaz107,aaz106,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz107 = aaz107;
  ODA_TRANSMIT_OBJECT.aaz106 = aaz106;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/medorgmgmtverify/FindPersonTypeInfoVerifyAction.do?method=findPersonTypeInfoVerify',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

