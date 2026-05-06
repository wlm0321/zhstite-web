//ODA Generated JavaScript Stub for OrgInsRelationMaintainVS.java.getOrgInsRelation
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getOrgInsRelationStub.js"></script>
function getOrgInsRelation(aab019,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aab019 = aab019;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/orginsrelationmaintain/GetOrgInsRelationAction.do?method=getOrgInsRelation',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

