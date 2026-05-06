//ODA Generated JavaScript Stub for OrganizationChangeVS.java.getAcn2sByAaz001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAcn2sByAaz001Stub.js"></script>
function getAcn2sByAaz001(aaz001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cooperativemedicalcare/organizationchange/GetAcn2sByAaz001Action.do?method=getAcn2sByAaz001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

