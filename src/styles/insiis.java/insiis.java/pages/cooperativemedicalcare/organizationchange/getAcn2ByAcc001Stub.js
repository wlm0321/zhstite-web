//ODA Generated JavaScript Stub for OrganizationChangeVS.java.getAcn2ByAcc001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAcn2ByAcc001Stub.js"></script>
function getAcn2ByAcc001(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cooperativemedicalcare/organizationchange/GetAcn2ByAcc001Action.do?method=getAcn2ByAcc001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

