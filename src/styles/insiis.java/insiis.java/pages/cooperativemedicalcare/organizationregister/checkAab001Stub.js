//ODA Generated JavaScript Stub for OrganizationRegisterVS.java.checkAab001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkAab001Stub.js"></script>
function checkAab001(aab001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aab001 = aab001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cooperativemedicalcare/organizationregister/CheckAab001Action.do?method=checkAab001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

