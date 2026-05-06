//ODA Generated JavaScript Stub for OrganizationChangeVS.java.getAcn2s
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAcn2sStub.js"></script>
function getAcn2s(aac001,aaz001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cooperativemedicalcare/organizationchange/GetAcn2sAction.do?method=getAcn2s',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

