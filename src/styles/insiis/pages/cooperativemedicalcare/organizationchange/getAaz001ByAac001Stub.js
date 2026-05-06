//ODA Generated JavaScript Stub for OrganizationChangeVS.java.getAaz001ByAac001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAaz001ByAac001Stub.js"></script>
function getAaz001ByAac001(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cooperativemedicalcare/organizationchange/GetAaz001ByAac001Action.do?method=getAaz001ByAac001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

