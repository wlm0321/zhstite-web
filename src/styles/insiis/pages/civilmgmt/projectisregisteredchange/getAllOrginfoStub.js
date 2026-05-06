//ODA Generated JavaScript Stub for ProjectIsRegisteredChangeVS.java.getAllOrginfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAllOrginfoStub.js"></script>
function getAllOrginfo(aab001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aab001 = aab001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/projectisregisteredchange/GetAllOrginfoAction.do?method=getAllOrginfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

