//ODA Generated JavaScript Stub for ArchiveQueryVS.java.getOrgArchiveQuery
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getOrgArchiveQueryStub.js"></script>
function getOrgArchiveQuery(aaz001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/archivequery/GetOrgArchiveQueryAction.do?method=getOrgArchiveQuery',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

