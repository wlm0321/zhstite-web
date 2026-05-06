//ODA Generated JavaScript Stub for OrganizationChangeVS.java.opinionOrganization
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="opinionOrganizationStub.js"></script>
function opinionOrganization(aaz001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cooperativemedicalcare/organizationchange/OpinionOrganizationAction.do?method=opinionOrganization',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

