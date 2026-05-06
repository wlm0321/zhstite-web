//ODA Generated JavaScript Stub for ArchiveQueryVS.java.findOrgInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="findOrgInfoStub.js"></script>
function findOrgInfo(aab001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aab001 = aab001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/archivequery/FindOrgInfoAction.do?method=findOrgInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

