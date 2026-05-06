//ODA Generated JavaScript Stub for OrganizationChangeVS.java.getAab001ByAaz001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAab001ByAaz001Stub.js"></script>
function getAab001ByAaz001(aaz001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cooperativemedicalcare/organizationchange/GetAab001ByAaz001Action.do?method=getAab001ByAaz001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

