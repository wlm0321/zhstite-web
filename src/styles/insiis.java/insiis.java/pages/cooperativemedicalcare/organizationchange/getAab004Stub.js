//ODA Generated JavaScript Stub for OrganizationChangeVS.java.getAab004
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAab004Stub.js"></script>
function getAab004(aab001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aab001 = aab001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cooperativemedicalcare/organizationchange/GetAab004Action.do?method=getAab004',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

