//ODA Generated JavaScript Stub for ArchiveAlterVS.java.findOrgInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="OrgIntelligentSearch.js"></script>
function orgIntelligentSearch(searchText,start,limit,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.searchText = searchText;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/common/OrgIntelligentSearchAction.do?method=searchOrg',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

